package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ne7 extends tn9 implements r28 {
    public TLRPC.User A0;
    public boolean B0;
    public ge7 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public jv6 H;
    public String H0;
    public je7 I;
    public int I0;
    public String J;
    public i47 J0;
    public le7 K;
    public wx1 K0;
    public le7 L;
    public final z6c L0;
    public ArrayList M;
    public ArrayList N;
    public final qqa N0;
    public ArrayList O;
    public Object[] O0;
    public String P;
    public ArrayList Q;
    public ArrayList R;
    public String[] S;
    public ArrayList T;
    public ArrayList U;
    public ArrayList V;
    public long W;
    public TLRPC.TL_inlineBotSwitchPM X;
    public TLRPC.TL_inlineBotWebView Y;
    public final se7 Z;
    public jv6 a0;
    public int b0;
    public int c0;
    public String d0;
    public boolean e0;
    public boolean f0;
    public int g0;
    public final Context h;
    public ArrayList h0;
    public int k0;
    public int m0;
    public long n;
    public int n0;
    public boolean o0;
    public TLRPC.Chat p0;
    public final long r;
    public h74 r0;
    public final boolean s;
    public boolean s0;
    public vt6 t0;
    public String u0;
    public String v0;
    public TLRPC.ChatFull w;
    public String w0;
    public final wca x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = yuc.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final fe7 M0 = new fe7(this, new ee7(this));
    public boolean P0 = false;
    public int Q0 = -1;

    public ne7(Context context, long j, long j2, se7 se7Var, z6c z6cVar, boolean z) {
        this.L0 = z6cVar;
        this.h = context;
        this.Z = se7Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        wca wcaVar = new wca(true);
        this.x = wcaVar;
        wcaVar.a = new sp4(this, (byte) 21);
        qqa qqaVar = (qqa) new jx0(v28.f(this.f), this).b;
        qqaVar.b(v28.Z0);
        qqaVar.b(v28.z0);
        this.N0 = qqaVar;
        qqaVar.b(v28.a2);
        qqaVar.b(v28.b2);
    }

    public static boolean O(TLRPC.Document document, String str) {
        int size = document.attributes.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                String str2 = documentAttribute.alt;
                if (str2 == null || !str2.contains(str)) {
                    break;
                }
                return true;
            }
            i++;
        }
        return false;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if ((this.A0 == null || this.l0) && this.E0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (yuc.h(this.f).p() || !qh7.i4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new me7(str, document));
                this.F0.put(str2, document);
                h74 h74Var = this.r0;
                if (h74Var != null) {
                    h74Var.a();
                }
            }
        }
    }

    public final void F(String str, ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            Object obj = str;
            while (i < size) {
                TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
                String str2 = document.dc_id + "_" + document.id;
                HashMap hashMap = this.F0;
                if ((hashMap == null || !hashMap.containsKey(str2)) && (yuc.h(this.f).p() || !qh7.i4(document))) {
                    int size2 = document.attributes.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size2) {
                            break;
                        }
                        TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            obj = documentAttribute.stickerset;
                            break;
                        }
                        i2++;
                    }
                    if (this.E0 == null) {
                        this.E0 = new ArrayList();
                        this.F0 = new HashMap();
                    }
                    this.E0.add(new me7(obj, document));
                    this.F0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        wx1 wx1Var = this.K0;
        if (wx1Var != null && wx1Var.getParentActivity() != null) {
            if (this.K0.getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                this.K0.getParentActivity().requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                return;
            }
            TLRPC.User user = this.A0;
            if (user != null && user.bot_inline_geo) {
                this.M0.n();
            }
        }
    }

    public final void H() {
        if (this.E0 == null) {
            return;
        }
        ArrayList arrayList = this.G0;
        arrayList.clear();
        int min = Math.min(6, this.E0.size());
        for (int i = 0; i < min; i++) {
            me7 me7Var = (me7) this.E0.get(i);
            TLRPC.PhotoSize y = mk4.y(me7Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                mk4.I(this.f);
                if (!mk4.M(y, "webp", true, true).exists()) {
                    arrayList.add(mk4.t("webp", y));
                    mk4.I(this.f).Y(tz5.c(y, me7Var.a), me7Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final TLRPC.TL_inlineBotSwitchPM I() {
        TLRPC.User user = this.A0;
        if (user != null && user.id != this.W) {
            return null;
        }
        return this.X;
    }

    public final java.lang.Object J(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne7.J(int):java.lang.Object");
    }

    public final int K() {
        int i;
        int size;
        int size2;
        int i2 = 1;
        if (this.A0 != null && !this.l0) {
            return 1;
        }
        int i3 = 0;
        if (this.J != null) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList arrayList = this.E0;
        if (arrayList != null) {
            size2 = arrayList.size();
        } else {
            ArrayList arrayList2 = this.V;
            if (arrayList2 != null) {
                int size3 = arrayList2.size();
                if (this.X == null && this.Y == null) {
                    i2 = 0;
                }
                return size3 + i2 + i;
            }
            ArrayList arrayList3 = this.y;
            if (arrayList3 != null) {
                size2 = arrayList3.size();
            } else {
                ArrayList arrayList4 = this.M;
                if (arrayList4 != null) {
                    size2 = arrayList4.size();
                } else if (this.N == null && this.Q == null) {
                    ArrayList arrayList5 = this.R;
                    if (arrayList5 != null) {
                        size2 = arrayList5.size();
                    } else {
                        return i;
                    }
                } else {
                    ArrayList arrayList6 = this.Q;
                    if (arrayList6 == null) {
                        size = 0;
                    } else {
                        size = arrayList6.size();
                    }
                    ArrayList arrayList7 = this.N;
                    if (arrayList7 != null) {
                        i3 = arrayList7.size();
                    }
                    return size + i3 + i;
                }
            }
        }
        return size2 + i;
    }

    public final Object L(int i) {
        if (this.J != null) {
            if (i < 2) {
                return null;
            }
            i -= 2;
        }
        ArrayList arrayList = this.E0;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return null;
        }
        return ((me7) this.E0.get(i)).b;
    }

    public final int M(int i) {
        if (this.J != null) {
            if (i < 2) {
                return 0;
            }
            i -= 2;
        }
        if (this.V != null) {
            if (this.X != null || this.Y != null) {
                return i - 1;
            }
            return i;
        }
        return i;
    }

    public final boolean N() {
        if (this.E0 != null) {
            return true;
        }
        return false;
    }

    public final void P() {
        fe7 fe7Var = this.M0;
        if (fe7Var != null) {
            fe7Var.o();
        }
        ge7 ge7Var = this.C0;
        if (ge7Var != null) {
            cn.r(ge7Var);
            this.C0 = null;
        }
        if (this.x0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.x0, true);
            this.x0 = 0;
        }
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        this.A0 = null;
        this.X = null;
        this.l0 = true;
        this.u0 = null;
        this.v0 = null;
        this.z0 = false;
        this.N0.a();
    }

    public final void Q() {
        TLRPC.User user = this.A0;
        if (user != null && user.bot_inline_geo) {
            Location location = new Location("network");
            this.D0 = location;
            location.setLatitude(-1000.0d);
            this.D0.setLongitude(-1000.0d);
            T(true, this.A0, this.v0, "");
        }
    }

    public final void R(TLRPC.User user) {
        ne7 ne7Var;
        wx1 wx1Var;
        TLRPC.Chat chat;
        this.x0 = 0;
        this.M0.o();
        se7 se7Var = this.Z;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.A0 = user;
            long j = user.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            wx1 wx1Var2 = this.K0;
            if (wx1Var2 != null && (chat = wx1Var2.e) != null) {
                boolean t = fh2.t(chat);
                this.l0 = t;
                if (!t) {
                    f();
                    se7Var.a(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                SharedPreferences sharedPreferences = cq7.w1(this.f).c4;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.A0.id, false) && (wx1Var = this.K0) != null && wx1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = uo6.M0(2131744979, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131744980, null);
                    boolean[] zArr = new boolean[1];
                    ne7Var = this;
                    alertDialog$Builder.j(uo6.M0(2131747396, null), new cz2(ne7Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), new tu6(ne7Var, zArr, (byte) 11));
                    ne7Var.K0.showDialog(efVar, new ch(ne7Var, zArr, (byte) 11));
                } else {
                    ne7Var = this;
                    ne7Var.G();
                }
            } else {
                ne7Var = this;
            }
        } else {
            ne7Var = this;
            ne7Var.A0 = null;
            ne7Var.X = null;
            ne7Var.l0 = true;
        }
        if (ne7Var.A0 == null) {
            ne7Var.z0 = true;
            ne7Var.X = null;
            return;
        }
        if (se7Var != null) {
            se7Var.b(true);
        }
        ne7Var.T(true, ne7Var.A0, ne7Var.v0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.A0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.A0;
            se7 se7Var = this.Z;
            if (user2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                }
                se7Var.a(false);
            }
            ge7 ge7Var = this.C0;
            if (ge7Var != null) {
                cn.r(ge7Var);
                this.C0 = null;
            }
            if (TextUtils.isEmpty(str) || ((str3 = this.u0) != null && !str3.equals(str))) {
                if (this.x0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.x0, true);
                    this.x0 = 0;
                }
                if (this.y0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
                    this.y0 = 0;
                }
                this.A0 = null;
                this.X = null;
                this.l0 = true;
                this.u0 = null;
                this.v0 = null;
                this.M0.o();
                this.z0 = false;
                if (se7Var != null) {
                    se7Var.b(false);
                }
                if (str == null || str.length() == 0) {
                    return;
                }
            }
            if (str2 == null) {
                if (this.y0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
                    this.y0 = 0;
                }
                this.v0 = null;
                if (se7Var != null) {
                    se7Var.b(false);
                    return;
                }
                return;
            }
            if (se7Var != null) {
                if (this.A0 != null) {
                    se7Var.b(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    se7Var.b(false);
                }
            }
            cq7 w1 = cq7.w1(this.f);
            qs7 a0 = qs7.a0(this.f);
            this.v0 = str2;
            ge7 ge7Var2 = new ge7(this, str2, str, w1, a0);
            this.C0 = ge7Var2;
            cn.h3(ge7Var2, 400L);
        }
    }

    public final void T(boolean z, TLRPC.User user, String str, String str2) {
        Object obj;
        Location location;
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        if (this.l0 && this.d) {
            if (str != null && user != null) {
                if (!user.bot_inline_geo || this.D0 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.n);
                    sb.append("_");
                    sb.append(str);
                    k09.A("_", str2, "_", sb);
                    sb.append(this.n);
                    sb.append("_");
                    sb.append(user.id);
                    sb.append("_");
                    if (user.bot_inline_geo && this.D0.getLatitude() != -1000.0d) {
                        obj = Double.valueOf(this.D0.getLongitude() + this.D0.getLatitude());
                    } else {
                        obj = "";
                    }
                    sb.append(obj);
                    String sb2 = sb.toString();
                    qs7 a0 = qs7.a0(this.f);
                    ut6 ut6Var = new ut6(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.W) {
                        this.X = null;
                        this.W = j;
                    }
                    if (z) {
                        a0.N(sb2, ut6Var);
                        return;
                    }
                    TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
                    tLMethod_messages_getInlineBotResults.bot = cq7.w1(this.f).u1(user);
                    tLMethod_messages_getInlineBotResults.query = str;
                    tLMethod_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tLMethod_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = cn.c0(this.D0.getLatitude());
                        tLMethod_messages_getInlineBotResults.geo_point._long = cn.c0(this.D0.getLongitude());
                    }
                    if (im3.B(this.n)) {
                        tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tLMethod_messages_getInlineBotResults.peer = cq7.w1(this.f).n1(this.n);
                    }
                    this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(tLMethod_messages_getInlineBotResults, ut6Var, 2);
                    return;
                }
                return;
            }
            this.v0 = null;
            return;
        }
        se7 se7Var = this.Z;
        if (se7Var != null) {
            se7Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r29, int r30, java.util.ArrayList r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne7.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        wx1 wx1Var;
        TLRPC.Chat chat;
        this.f = yuc.w0;
        this.w = chatFull;
        if (!this.l0 && this.A0 != null && (wx1Var = this.K0) != null && (chat = wx1Var.e) != null) {
            boolean t = fh2.t(chat);
            this.l0 = t;
            if (t) {
                this.y = null;
                f();
                this.Z.a(false);
                R(this.A0);
            }
        }
        String str = this.d0;
        if (str != null) {
            U(str, this.g0, this.h0, this.f0, this.e0);
        }
    }

    public final void W(jv6 jv6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || lvc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = jv6Var;
        vt6 vt6Var = this.t0;
        if (vt6Var != null) {
            cn.r(vt6Var);
            this.t0 = null;
        }
        this.V = null;
        this.E0 = null;
        if (z) {
            f();
            this.Z.a(!this.y.isEmpty());
        }
    }

    @Override
    public final int b() {
        int K = K();
        this.Q0 = K;
        return K;
    }

    @Override
    public final int d(int i) {
        if (this.J != null) {
            if (i < 2) {
                return 6;
            }
            i -= 2;
        }
        if (this.E0 != null) {
            return 4;
        }
        if (this.A0 != null && !this.l0) {
            return 3;
        }
        if (this.V != null) {
            if (i == 0) {
                if (this.X != null || this.Y != null) {
                    return 2;
                }
                return 1;
            }
            return 1;
        }
        ArrayList arrayList = this.Q;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        i47 i47Var;
        boolean z = false;
        if (i != v28.a2 && i != v28.b2) {
            if (i == v28.Z0) {
                i47 i47Var2 = this.J0;
                if (i47Var2 != null) {
                    cn.g3(i47Var2);
                    this.J0 = null;
                    return;
                }
                return;
            } else if (i == v28.z0 && ((Integer) objArr[0]).intValue() == 0 && (i47Var = this.J0) != null) {
                cn.g3(i47Var);
                this.J0 = null;
                return;
            } else {
                return;
            }
        }
        ArrayList arrayList = this.E0;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = this.G0;
            if (!arrayList2.isEmpty() && this.s0) {
                arrayList2.remove((String) objArr[0]);
                if (arrayList2.isEmpty()) {
                    if (K() > 0) {
                        z = true;
                    }
                    this.Z.a(z);
                }
            }
        }
    }

    @Override
    public final void f() {
        boolean z;
        e57 e57Var;
        String str;
        String str2;
        int i = this.Q0;
        se7 se7Var = this.Z;
        int i2 = 0;
        if (i != -1 && this.O0 != null) {
            int K = K();
            this.Q0 = K;
            if (i != K) {
                z = true;
            } else {
                z = false;
            }
            int min = Math.min(i, K);
            Object[] objArr = new Object[K];
            for (int i3 = 0; i3 < K; i3++) {
                objArr[i3] = J(i3);
            }
            while (i2 < min) {
                if (i2 >= 0) {
                    Object[] objArr2 = this.O0;
                    if (i2 < objArr2.length && i2 < K) {
                        Object obj = objArr2[i2];
                        Object obj2 = objArr[i2];
                        if (!(obj instanceof uh9)) {
                            if (obj != obj2 && ((!(obj instanceof me7) || !(obj2 instanceof me7) || ((me7) obj).a != ((me7) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof e57) && (obj2 instanceof e57) && (str = (e57Var = (e57) obj).b) != null) {
                                    e57 e57Var2 = (e57) obj2;
                                    if (str.equals(e57Var2.b) && (str2 = e57Var.a) != null && str2.equals(e57Var2.a)) {
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                }
                g(i2);
                z = true;
                i2++;
            }
            q(min, i - min);
            p(min, K - min);
            if (z && se7Var != null) {
                se7Var.c();
            }
            this.O0 = objArr;
            return;
        }
        if (se7Var != null) {
            this.Q0 = K();
            se7Var.c();
        }
        super.f();
        int K2 = K();
        this.Q0 = K2;
        this.O0 = new Object[K2];
        while (true) {
            Object[] objArr3 = this.O0;
            if (i2 < objArr3.length) {
                objArr3[i2] = J(i2);
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        int i2;
        String str;
        TLRPC.User user;
        Boolean bool;
        wx1 wx1Var;
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        float f;
        String str3 = this.J;
        if (str3 != null) {
            i2 = i - 2;
        } else {
            i2 = i;
        }
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        if (i3 == 4) {
            klb klbVar = (klb) view;
            if (i2 >= 0 && i2 < this.E0.size()) {
                me7 me7Var = (me7) this.E0.get(i2);
                TLRPC.Document document = me7Var.a;
                Object obj = me7Var.b;
                f19 f19Var = klbVar.n;
                yg0 yg0Var = klbVar.a;
                klbVar.c = obj;
                boolean i4 = qh7.i4(document);
                klbVar.s = i4;
                if (i4) {
                    f19Var.setColor(d7c.v0(null, d7c.X5, false));
                    f19Var.L = true;
                    f19Var.M = false;
                    f19Var.invalidate();
                }
                TLRPC.PhotoSize y = mk4.y(document.thumbs, 90, false, null, false);
                jzb f2 = fw3.f(document, d7c.U6, 1.0f, klbVar.w);
                if (qh7.p(document)) {
                    if (f2 != null) {
                        yg0Var.o(tz5.b(document), "80_80", null, f2, klbVar.c);
                        f = 1.0f;
                    } else if (y != null) {
                        f = 1.0f;
                        yg0Var.j(tz5.b(document), "80_80", tz5.c(y, document), null, 0, klbVar.c);
                    } else {
                        f = 1.0f;
                        yg0Var.o(tz5.b(document), "80_80", null, null, klbVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (y != null) {
                            yg0Var.o(tz5.c(y, document), null, "webp", f2, klbVar.c);
                        } else {
                            yg0Var.o(tz5.b(document), null, "webp", f2, klbVar.c);
                        }
                    } else {
                        yg0Var.o(tz5.c(y, document), null, "webp", null, klbVar.c);
                    }
                }
                klbVar.b = document;
                Drawable background = klbVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    f8c.x(klbVar, background, d7c.nf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (klbVar.s) {
                    klbVar.r = true;
                } else {
                    klbVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) f19Var.getLayoutParams();
                if (!yuc.h(yuc.w0).p()) {
                    int M = cn.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    f19Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                } else {
                    int M2 = cn.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = cn.M(8.0f);
                    layoutParams.rightMargin = cn.M(8.0f);
                    f19Var.setPadding(cn.M(f), cn.M(f), cn.M(f), cn.M(f));
                }
                f19Var.setLocked(!yuc.h(yuc.w0).p());
                cn.X3(f19Var, klbVar.r, 0.9f, true, false);
                klbVar.invalidate();
                klbVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.K0.e;
            if (chat != null) {
                if (!fh2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(uo6.M0(2131749203, null));
                } else if (cn.F1(chat.banned_rights)) {
                    textView.setText(uo6.M0(2131753920, null));
                } else {
                    textView.setText(uo6.a0("AttachInlineRestricted", null, 2131753921, uo6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            qh9 qh9Var = (qh9) view;
            ArrayList arrayList = this.Q;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                qh9Var.a((uh9) this.Q.get(i2), this.P, false);
            }
        } else {
            ArrayList arrayList2 = this.V;
            if (arrayList2 != null) {
                TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = this.X;
                if (tL_inlineBotSwitchPM == null && this.Y == null) {
                    z = false;
                } else {
                    z = true;
                }
                if (i3 == 2) {
                    if (z) {
                        kw0 kw0Var = (kw0) view;
                        if (tL_inlineBotSwitchPM != null) {
                            str2 = tL_inlineBotSwitchPM.text;
                        } else {
                            str2 = this.Y.text;
                        }
                        kw0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    r13 r13Var = (r13) view;
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) this.V.get(i2);
                    TLRPC.User user2 = this.A0;
                    boolean z4 = this.B0;
                    if (i2 != this.V.size() - 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z && i2 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    r13Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.u0));
                }
            } else if (i3 == 6) {
                le7 le7Var = (le7) view;
                int i5 = i2 + 2;
                if (i5 == 0) {
                    this.K = le7Var;
                } else {
                    this.L = le7Var;
                }
                TLRPC.Chat chat2 = this.p0;
                if (chat2 == null && (wx1Var = this.K0) != null) {
                    chat2 = wx1Var.e;
                }
                le7Var.a(i5, str3, chat2);
            } else if (i3 == 7) {
            } else {
                ce7 ce7Var = (ce7) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        ce7Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        ce7Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.M;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        ce7Var.setText((String) this.M.get(i2));
                    } else {
                        ArrayList arrayList5 = this.R;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            ce7Var.setEmojiSuggestion((e57) this.R.get(i2));
                        } else {
                            ArrayList arrayList6 = this.N;
                            if (arrayList6 != null && i2 >= 0 && i2 < arrayList6.size()) {
                                ArrayList arrayList7 = this.O;
                                if (arrayList7 != null && i2 >= 0 && i2 < arrayList7.size()) {
                                    str = (String) this.O.get(i2);
                                } else {
                                    str = null;
                                }
                                ArrayList arrayList8 = this.T;
                                if (arrayList8 != null && i2 >= 0 && i2 < arrayList8.size()) {
                                    user = (TLRPC.User) this.T.get(i2);
                                } else {
                                    user = null;
                                }
                                ArrayList arrayList9 = this.U;
                                if (arrayList9 != null && i2 >= 0 && i2 < arrayList9.size()) {
                                    bool = (Boolean) this.U.get(i2);
                                } else {
                                    bool = null;
                                }
                                boolean booleanValue = bool.booleanValue();
                                String str4 = (String) this.N.get(i2);
                                ac acVar = ce7Var.b;
                                TextView textView2 = ce7Var.c;
                                le0 le0Var = ce7Var.d;
                                ce7Var.a();
                                yg0 yg0Var2 = ce7Var.a;
                                if (user != null) {
                                    yg0Var2.setVisibility(0);
                                    le0Var.q(user);
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        yg0Var2.g(user, le0Var);
                                    } else {
                                        yg0Var2.setImageDrawable(le0Var);
                                    }
                                } else {
                                    yg0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    nr2 nr2Var = new nr2(2131231955, 0);
                                    nr2Var.a(d7c.u6);
                                    nr2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    acVar.setText(spannableStringBuilder);
                                } else {
                                    acVar.setText(str4);
                                }
                                textView2.setText(s24.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                ce7Var.setDivider(false);
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        r13 r13Var;
        int i2;
        int u0;
        z6c z6cVar = this.L0;
        Context context = this.h;
        if (i != 0) {
            if (i != 1) {
                int i3 = 5;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            boolean z = this.s;
                            if (i != 6) {
                                if (i != 7) {
                                    ?? frameLayout = new FrameLayout(context);
                                    frameLayout.w = z6cVar;
                                    yg0 yg0Var = new yg0(context);
                                    frameLayout.a = yg0Var;
                                    yg0Var.setAspectFit(true);
                                    yg0Var.setLayerNum(1);
                                    frameLayout.addView(yg0Var, eff.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    f19 f19Var = new f19(1, null, context);
                                    frameLayout.n = f19Var;
                                    f19Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                                    f19Var.setImageReceiver(yg0Var.getImageReceiver());
                                    frameLayout.addView(f19Var, eff.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View la2Var = new la2(context, (byte) 13);
                                    if (z) {
                                        u0 = d7c.q1(0.15f, -1);
                                    } else {
                                        u0 = d7c.u0(d7c.U6, z6cVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(u0);
                                    if (!z) {
                                        f8c.x(la2Var, colorDrawable, d7c.U6, z6cVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    qr2 qr2Var = new qr2(colorDrawable, d7c.X0(context, 2131231238, d7c.u0(d7c.V6, z6cVar)), 0, 0);
                                    qr2Var.x = true;
                                    la2Var.setBackground(qr2Var);
                                    textView = la2Var;
                                }
                            } else {
                                r13Var = new le7(z6cVar, context, z);
                            }
                        } else {
                            textView = new qh9(z6cVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        f8c.X(textView2, d7c.t6, z6cVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    f8c.X(textView3, d7c.of, null);
                    textView3.setTypeface(cn.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (uo6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!uo6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, eff.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                r13 r13Var2 = new r13(context);
                r13Var2.setDelegate(new de7(this));
                r13Var = r13Var2;
            }
            textView = r13Var;
        } else {
            ce7 ce7Var = new ce7(context, z6cVar);
            ce7Var.setIsDarkTheme(false);
            textView = ce7Var;
        }
        return new vo9(textView);
    }
}
