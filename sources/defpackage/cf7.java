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
public final class cf7 extends to9 implements f38 {
    public TLRPC.User A0;
    public boolean B0;
    public ve7 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public mv6 H;
    public String H0;
    public ye7 I;
    public int I0;
    public String J;
    public w47 J0;
    public af7 K;
    public yx1 K0;
    public af7 L;
    public final h8c L0;
    public ArrayList M;
    public ArrayList N;
    public final qra N0;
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
    public final hf7 Z;
    public mv6 a0;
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
    public j74 r0;
    public final boolean s;
    public boolean s0;
    public yt6 t0;
    public String u0;
    public String v0;
    public TLRPC.ChatFull w;
    public String w0;
    public final wda x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = hwc.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final ue7 M0 = new ue7(this, new te7(this));
    public boolean P0 = false;
    public int Q0 = -1;

    public cf7(Context context, long j, long j2, hf7 hf7Var, h8c h8cVar, boolean z) {
        this.L0 = h8cVar;
        this.h = context;
        this.Z = hf7Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        wda wdaVar = new wda(true);
        this.x = wdaVar;
        wdaVar.a = new up4(this, (byte) 21);
        qra qraVar = (qra) new kx0(j38.f(this.f), this).b;
        qraVar.b(j38.Z0);
        qraVar.b(j38.z0);
        this.N0 = qraVar;
        qraVar.b(j38.a2);
        qraVar.b(j38.b2);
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
    public final boolean D(vp9 vp9Var) {
        if ((this.A0 == null || this.l0) && this.E0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (hwc.h(this.f).p() || !fi7.i4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new bf7(str, document));
                this.F0.put(str2, document);
                j74 j74Var = this.r0;
                if (j74Var != null) {
                    j74Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (hwc.h(this.f).p() || !fi7.i4(document))) {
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
                    this.E0.add(new bf7(obj, document));
                    this.F0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        yx1 yx1Var = this.K0;
        if (yx1Var != null && yx1Var.getParentActivity() != null) {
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
            bf7 bf7Var = (bf7) this.E0.get(i);
            TLRPC.PhotoSize y = ok4.y(bf7Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                ok4.I(this.f);
                if (!ok4.M(y, "webp", true, true).exists()) {
                    arrayList.add(ok4.t("webp", y));
                    ok4.I(this.f).Y(xz5.c(y, bf7Var.a), bf7Var.b, "webp", 1, 1);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf7.J(int):java.lang.Object");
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
        return ((bf7) this.E0.get(i)).b;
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
        ue7 ue7Var = this.M0;
        if (ue7Var != null) {
            ue7Var.o();
        }
        ve7 ve7Var = this.C0;
        if (ve7Var != null) {
            cn.r(ve7Var);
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
        cf7 cf7Var;
        yx1 yx1Var;
        TLRPC.Chat chat;
        this.x0 = 0;
        this.M0.o();
        hf7 hf7Var = this.Z;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.A0 = user;
            long j = user.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            yx1 yx1Var2 = this.K0;
            if (yx1Var2 != null && (chat = yx1Var2.e) != null) {
                boolean t = hh2.t(chat);
                this.l0 = t;
                if (!t) {
                    f();
                    hf7Var.a(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                SharedPreferences sharedPreferences = pq7.v1(this.f).c4;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.A0.id, false) && (yx1Var = this.K0) != null && yx1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = xo6.M0(2131744976, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131744977, null);
                    boolean[] zArr = new boolean[1];
                    cf7Var = this;
                    alertDialog$Builder.j(xo6.M0(2131747393, null), new ez2(cf7Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), new wu6(cf7Var, zArr, (byte) 11));
                    cf7Var.K0.showDialog(efVar, new ch(cf7Var, zArr, (byte) 11));
                } else {
                    cf7Var = this;
                    cf7Var.G();
                }
            } else {
                cf7Var = this;
            }
        } else {
            cf7Var = this;
            cf7Var.A0 = null;
            cf7Var.X = null;
            cf7Var.l0 = true;
        }
        if (cf7Var.A0 == null) {
            cf7Var.z0 = true;
            cf7Var.X = null;
            return;
        }
        if (hf7Var != null) {
            hf7Var.b(true);
        }
        cf7Var.T(true, cf7Var.A0, cf7Var.v0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.A0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.A0;
            hf7 hf7Var = this.Z;
            if (user2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                }
                hf7Var.a(false);
            }
            ve7 ve7Var = this.C0;
            if (ve7Var != null) {
                cn.r(ve7Var);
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
                if (hf7Var != null) {
                    hf7Var.b(false);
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
                if (hf7Var != null) {
                    hf7Var.b(false);
                    return;
                }
                return;
            }
            if (hf7Var != null) {
                if (this.A0 != null) {
                    hf7Var.b(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    hf7Var.b(false);
                }
            }
            pq7 v1 = pq7.v1(this.f);
            et7 a0 = et7.a0(this.f);
            this.v0 = str2;
            ve7 ve7Var2 = new ve7(this, str2, str, v1, a0);
            this.C0 = ve7Var2;
            cn.h3(ve7Var2, 400L);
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
                    j19.A("_", str2, "_", sb);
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
                    et7 a0 = et7.a0(this.f);
                    xt6 xt6Var = new xt6(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.W) {
                        this.X = null;
                        this.W = j;
                    }
                    if (z) {
                        a0.N(sb2, xt6Var);
                        return;
                    }
                    TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
                    tLMethod_messages_getInlineBotResults.bot = pq7.v1(this.f).t1(user);
                    tLMethod_messages_getInlineBotResults.query = str;
                    tLMethod_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tLMethod_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = cn.c0(this.D0.getLatitude());
                        tLMethod_messages_getInlineBotResults.geo_point._long = cn.c0(this.D0.getLongitude());
                    }
                    if (km3.B(this.n)) {
                        tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tLMethod_messages_getInlineBotResults.peer = pq7.v1(this.f).m1(this.n);
                    }
                    this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(tLMethod_messages_getInlineBotResults, xt6Var, 2);
                    return;
                }
                return;
            }
            this.v0 = null;
            return;
        }
        hf7 hf7Var = this.Z;
        if (hf7Var != null) {
            hf7Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r29, int r30, java.util.ArrayList r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf7.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        yx1 yx1Var;
        TLRPC.Chat chat;
        this.f = hwc.w0;
        this.w = chatFull;
        if (!this.l0 && this.A0 != null && (yx1Var = this.K0) != null && (chat = yx1Var.e) != null) {
            boolean t = hh2.t(chat);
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

    public final void W(mv6 mv6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || uwc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = mv6Var;
        yt6 yt6Var = this.t0;
        if (yt6Var != null) {
            cn.r(yt6Var);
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
        w47 w47Var;
        boolean z = false;
        if (i != j38.a2 && i != j38.b2) {
            if (i == j38.Z0) {
                w47 w47Var2 = this.J0;
                if (w47Var2 != null) {
                    cn.g3(w47Var2);
                    this.J0 = null;
                    return;
                }
                return;
            } else if (i == j38.z0 && ((Integer) objArr[0]).intValue() == 0 && (w47Var = this.J0) != null) {
                cn.g3(w47Var);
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
        t57 t57Var;
        String str;
        String str2;
        int i = this.Q0;
        hf7 hf7Var = this.Z;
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
                        if (!(obj instanceof ui9)) {
                            if (obj != obj2 && ((!(obj instanceof bf7) || !(obj2 instanceof bf7) || ((bf7) obj).a != ((bf7) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof t57) && (obj2 instanceof t57) && (str = (t57Var = (t57) obj).b) != null) {
                                    t57 t57Var2 = (t57) obj2;
                                    if (str.equals(t57Var2.b) && (str2 = t57Var.a) != null && str2.equals(t57Var2.a)) {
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
            if (z && hf7Var != null) {
                hf7Var.c();
            }
            this.O0 = objArr;
            return;
        }
        if (hf7Var != null) {
            this.Q0 = K();
            hf7Var.c();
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
    public final void t(vp9 vp9Var, int i) {
        int i2;
        String str;
        TLRPC.User user;
        Boolean bool;
        yx1 yx1Var;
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
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        if (i3 == 4) {
            jmb jmbVar = (jmb) view;
            if (i2 >= 0 && i2 < this.E0.size()) {
                bf7 bf7Var = (bf7) this.E0.get(i2);
                TLRPC.Document document = bf7Var.a;
                Object obj = bf7Var.b;
                e29 e29Var = jmbVar.n;
                yg0 yg0Var = jmbVar.a;
                jmbVar.c = obj;
                boolean i4 = fi7.i4(document);
                jmbVar.s = i4;
                if (i4) {
                    e29Var.setColor(l8c.v0(null, l8c.X5, false));
                    e29Var.L = true;
                    e29Var.M = false;
                    e29Var.invalidate();
                }
                TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
                q0c f2 = hw3.f(document, l8c.U6, 1.0f, jmbVar.w);
                if (fi7.p(document)) {
                    if (f2 != null) {
                        yg0Var.o(xz5.b(document), "80_80", null, f2, jmbVar.c);
                        f = 1.0f;
                    } else if (y != null) {
                        f = 1.0f;
                        yg0Var.j(xz5.b(document), "80_80", xz5.c(y, document), null, 0, jmbVar.c);
                    } else {
                        f = 1.0f;
                        yg0Var.o(xz5.b(document), "80_80", null, null, jmbVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (y != null) {
                            yg0Var.o(xz5.c(y, document), null, "webp", f2, jmbVar.c);
                        } else {
                            yg0Var.o(xz5.b(document), null, "webp", f2, jmbVar.c);
                        }
                    } else {
                        yg0Var.o(xz5.c(y, document), null, "webp", null, jmbVar.c);
                    }
                }
                jmbVar.b = document;
                Drawable background = jmbVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    n9c.x(jmbVar, background, l8c.nf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (jmbVar.s) {
                    jmbVar.r = true;
                } else {
                    jmbVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) e29Var.getLayoutParams();
                if (!hwc.h(hwc.w0).p()) {
                    int M = cn.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    e29Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                } else {
                    int M2 = cn.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = cn.M(8.0f);
                    layoutParams.rightMargin = cn.M(8.0f);
                    e29Var.setPadding(cn.M(f), cn.M(f), cn.M(f), cn.M(f));
                }
                e29Var.setLocked(!hwc.h(hwc.w0).p());
                cn.X3(e29Var, jmbVar.r, 0.9f, true, false);
                jmbVar.invalidate();
                jmbVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.K0.e;
            if (chat != null) {
                if (!hh2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(xo6.M0(2131749200, null));
                } else if (cn.F1(chat.banned_rights)) {
                    textView.setText(xo6.M0(2131753920, null));
                } else {
                    textView.setText(xo6.a0("AttachInlineRestricted", null, 2131753921, xo6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            qi9 qi9Var = (qi9) view;
            ArrayList arrayList = this.Q;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                qi9Var.a((ui9) this.Q.get(i2), this.P, false);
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
                        lw0 lw0Var = (lw0) view;
                        if (tL_inlineBotSwitchPM != null) {
                            str2 = tL_inlineBotSwitchPM.text;
                        } else {
                            str2 = this.Y.text;
                        }
                        lw0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    t13 t13Var = (t13) view;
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
                    t13Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.u0));
                }
            } else if (i3 == 6) {
                af7 af7Var = (af7) view;
                int i5 = i2 + 2;
                if (i5 == 0) {
                    this.K = af7Var;
                } else {
                    this.L = af7Var;
                }
                TLRPC.Chat chat2 = this.p0;
                if (chat2 == null && (yx1Var = this.K0) != null) {
                    chat2 = yx1Var.e;
                }
                af7Var.a(i5, str3, chat2);
            } else if (i3 == 7) {
            } else {
                re7 re7Var = (re7) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        re7Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        re7Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.M;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        re7Var.setText((String) this.M.get(i2));
                    } else {
                        ArrayList arrayList5 = this.R;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            re7Var.setEmojiSuggestion((t57) this.R.get(i2));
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
                                ac acVar = re7Var.b;
                                TextView textView2 = re7Var.c;
                                le0 le0Var = re7Var.d;
                                re7Var.a();
                                yg0 yg0Var2 = re7Var.a;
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
                                    pr2 pr2Var = new pr2(2131231955, 0);
                                    pr2Var.a(l8c.u6);
                                    pr2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(pr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    acVar.setText(spannableStringBuilder);
                                } else {
                                    acVar.setText(str4);
                                }
                                textView2.setText(u24.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                re7Var.setDivider(false);
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        t13 t13Var;
        int i2;
        int u0;
        h8c h8cVar = this.L0;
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
                                    frameLayout.w = h8cVar;
                                    yg0 yg0Var = new yg0(context);
                                    frameLayout.a = yg0Var;
                                    yg0Var.setAspectFit(true);
                                    yg0Var.setLayerNum(1);
                                    frameLayout.addView(yg0Var, mgf.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    e29 e29Var = new e29(1, null, context);
                                    frameLayout.n = e29Var;
                                    e29Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                                    e29Var.setImageReceiver(yg0Var.getImageReceiver());
                                    frameLayout.addView(e29Var, mgf.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View na2Var = new na2(context, (byte) 13);
                                    if (z) {
                                        u0 = l8c.q1(0.15f, -1);
                                    } else {
                                        u0 = l8c.u0(l8c.U6, h8cVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(u0);
                                    if (!z) {
                                        n9c.x(na2Var, colorDrawable, l8c.U6, h8cVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    sr2 sr2Var = new sr2(colorDrawable, l8c.X0(context, 2131231238, l8c.u0(l8c.V6, h8cVar)), 0, 0);
                                    sr2Var.x = true;
                                    na2Var.setBackground(sr2Var);
                                    textView = na2Var;
                                }
                            } else {
                                t13Var = new af7(h8cVar, context, z);
                            }
                        } else {
                            textView = new qi9(h8cVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        n9c.X(textView2, l8c.t6, h8cVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    n9c.X(textView3, l8c.of, null);
                    textView3.setTypeface(cn.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (xo6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!xo6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, mgf.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                t13 t13Var2 = new t13(context);
                t13Var2.setDelegate(new se7(this));
                t13Var = t13Var2;
            }
            textView = t13Var;
        } else {
            re7 re7Var = new re7(context, h8cVar);
            re7Var.setIsDarkTheme(false);
            textView = re7Var;
        }
        return new vp9(textView);
    }
}
