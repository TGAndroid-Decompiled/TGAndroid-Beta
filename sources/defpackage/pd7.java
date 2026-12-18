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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pd7 extends an9 implements r18 {
    public TLRPC.User A0;
    public boolean B0;
    public id7 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public cu6 H;
    public String H0;
    public ld7 I;
    public int I0;
    public String J;
    public n37 J0;
    public nd7 K;
    public zw1 K0;
    public nd7 L;
    public final f6c L0;
    public ArrayList M;
    public ArrayList N;
    public final zpa N0;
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
    public final ud7 Z;
    public cu6 a0;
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
    public c64 r0;
    public final boolean s;
    public boolean s0;
    public qs6 t0;
    public String u0;
    public String v0;
    public TLRPC.ChatFull w;
    public String w0;
    public final ica x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = ztc.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final hd7 M0 = new hd7(this, new gd7(this));
    public boolean P0 = false;
    public int Q0 = -1;

    public pd7(Context context, long j, long j2, ud7 ud7Var, f6c f6cVar, boolean z) {
        this.L0 = f6cVar;
        this.h = context;
        this.Z = ud7Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        ica icaVar = new ica(true);
        this.x = icaVar;
        icaVar.a = new br4(this, (byte) 18);
        zpa zpaVar = (zpa) new lw0(v18.f(this.f), this).b;
        zpaVar.c(v18.Z0);
        zpaVar.c(v18.z0);
        this.N0 = zpaVar;
        zpaVar.c(v18.a2);
        zpaVar.c(v18.b2);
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
    public final boolean D(co9 co9Var) {
        if ((this.A0 == null || this.l0) && this.E0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (ztc.h(this.f).p() || !ug7.b4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new od7(str, document));
                this.F0.put(str2, document);
                c64 c64Var = this.r0;
                if (c64Var != null) {
                    c64Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (ztc.h(this.f).p() || !ug7.b4(document))) {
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
                    this.E0.add(new od7(obj, document));
                    this.F0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        zw1 zw1Var = this.K0;
        if (zw1Var != null && zw1Var.getParentActivity() != null) {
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
            od7 od7Var = (od7) this.E0.get(i);
            TLRPC.PhotoSize x = kj4.x(od7Var.a.thumbs, 90, false, null, false);
            if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
                kj4.H(this.f);
                if (!kj4.L(x, "webp", true, true).exists()) {
                    arrayList.add(kj4.s("webp", x));
                    kj4.H(this.f).X(qy5.c(x, od7Var.a), od7Var.b, "webp", 1, 1);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd7.J(int):java.lang.Object");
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
        return ((od7) this.E0.get(i)).b;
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
        hd7 hd7Var = this.M0;
        if (hd7Var != null) {
            hd7Var.o();
        }
        id7 id7Var = this.C0;
        if (id7Var != null) {
            cm.r(id7Var);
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
        pd7 pd7Var;
        zw1 zw1Var;
        TLRPC.Chat chat;
        this.x0 = 0;
        this.M0.o();
        ud7 ud7Var = this.Z;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.A0 = user;
            long j = user.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            zw1 zw1Var2 = this.K0;
            if (zw1Var2 != null && (chat = zw1Var2.e) != null) {
                boolean t = dg2.t(chat);
                this.l0 = t;
                if (!t) {
                    f();
                    ud7Var.a(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                SharedPreferences sharedPreferences = ep7.s1(this.f).c4;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.A0.id, false) && (zw1Var = this.K0) != null && zw1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = on6.M0(2131745021, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131745022, null);
                    boolean[] zArr = new boolean[1];
                    pd7Var = this;
                    alertDialog$Builder.j(on6.M0(2131747437, null), new by2(pd7Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(on6.M0(2131752564, null), new mt6(pd7Var, zArr, (byte) 10));
                    pd7Var.K0.showDialog(eeVar, new cg(pd7Var, zArr, (byte) 11));
                } else {
                    pd7Var = this;
                    pd7Var.G();
                }
            } else {
                pd7Var = this;
            }
        } else {
            pd7Var = this;
            pd7Var.A0 = null;
            pd7Var.X = null;
            pd7Var.l0 = true;
        }
        if (pd7Var.A0 == null) {
            pd7Var.z0 = true;
            pd7Var.X = null;
            return;
        }
        if (ud7Var != null) {
            ud7Var.b(true);
        }
        pd7Var.T(true, pd7Var.A0, pd7Var.v0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.A0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.A0;
            ud7 ud7Var = this.Z;
            if (user2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                }
                ud7Var.a(false);
            }
            id7 id7Var = this.C0;
            if (id7Var != null) {
                cm.r(id7Var);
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
                if (ud7Var != null) {
                    ud7Var.b(false);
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
                if (ud7Var != null) {
                    ud7Var.b(false);
                    return;
                }
                return;
            }
            if (ud7Var != null) {
                if (this.A0 != null) {
                    ud7Var.b(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    ud7Var.b(false);
                }
            }
            ep7 s1 = ep7.s1(this.f);
            sr7 a0 = sr7.a0(this.f);
            this.v0 = str2;
            id7 id7Var2 = new id7(this, str2, str, s1, a0);
            this.C0 = id7Var2;
            cm.g3(id7Var2, 400L);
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
                    wz8.A("_", str2, "_", sb);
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
                    sr7 a0 = sr7.a0(this.f);
                    fd7 fd7Var = new fd7(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.W) {
                        this.X = null;
                        this.W = j;
                    }
                    if (z) {
                        a0.N(sb2, fd7Var);
                        return;
                    }
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = ep7.s1(this.f).q1(user);
                    tL_messages_getInlineBotResults.query = str;
                    tL_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
                        tL_messages_getInlineBotResults.flags |= 1;
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = cm.c0(this.D0.getLatitude());
                        tL_messages_getInlineBotResults.geo_point._long = cm.c0(this.D0.getLongitude());
                    }
                    if (gl3.B(this.n)) {
                        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tL_messages_getInlineBotResults.peer = ep7.s1(this.f).j1(this.n);
                    }
                    this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getInlineBotResults, fd7Var, 2);
                    return;
                }
                return;
            }
            this.v0 = null;
            return;
        }
        ud7 ud7Var = this.Z;
        if (ud7Var != null) {
            ud7Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r29, int r30, java.util.ArrayList r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd7.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        zw1 zw1Var;
        TLRPC.Chat chat;
        this.f = ztc.w0;
        this.w = chatFull;
        if (!this.l0 && this.A0 != null && (zw1Var = this.K0) != null && (chat = zw1Var.e) != null) {
            boolean t = dg2.t(chat);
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

    public final void W(cu6 cu6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || muc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = cu6Var;
        qs6 qs6Var = this.t0;
        if (qs6Var != null) {
            cm.r(qs6Var);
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
        n37 n37Var;
        boolean z = false;
        if (i != v18.a2 && i != v18.b2) {
            if (i == v18.Z0) {
                n37 n37Var2 = this.J0;
                if (n37Var2 != null) {
                    cm.f3(n37Var2);
                    this.J0 = null;
                    return;
                }
                return;
            } else if (i == v18.z0 && ((Integer) objArr[0]).intValue() == 0 && (n37Var = this.J0) != null) {
                cm.f3(n37Var);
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
        h47 h47Var;
        String str;
        String str2;
        int i = this.Q0;
        ud7 ud7Var = this.Z;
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
                        if (!(obj instanceof ah9)) {
                            if (obj != obj2 && ((!(obj instanceof od7) || !(obj2 instanceof od7) || ((od7) obj).a != ((od7) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof h47) && (obj2 instanceof h47) && (str = (h47Var = (h47) obj).b) != null) {
                                    h47 h47Var2 = (h47) obj2;
                                    if (str.equals(h47Var2.b) && (str2 = h47Var.a) != null && str2.equals(h47Var2.a)) {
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
            if (z && ud7Var != null) {
                ud7Var.c();
            }
            this.O0 = objArr;
            return;
        }
        if (ud7Var != null) {
            this.Q0 = K();
            ud7Var.c();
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
    public final void t(co9 co9Var, int i) {
        int i2;
        String str;
        TLRPC.User user;
        Boolean bool;
        zw1 zw1Var;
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
        int i3 = co9Var.f;
        View view = co9Var.a;
        if (i3 == 4) {
            mkb mkbVar = (mkb) view;
            if (i2 >= 0 && i2 < this.E0.size()) {
                od7 od7Var = (od7) this.E0.get(i2);
                TLRPC.Document document = od7Var.a;
                Object obj = od7Var.b;
                r09 r09Var = mkbVar.n;
                xf0 xf0Var = mkbVar.a;
                mkbVar.c = obj;
                boolean b4 = ug7.b4(document);
                mkbVar.s = b4;
                if (b4) {
                    r09Var.setColor(j6c.v0(null, j6c.X5, false));
                    r09Var.L = true;
                    r09Var.M = false;
                    r09Var.invalidate();
                }
                TLRPC.PhotoSize x = kj4.x(document.thumbs, 90, false, null, false);
                oyb f2 = av3.f(document, j6c.U6, 1.0f, mkbVar.w);
                if (ug7.p(document)) {
                    if (f2 != null) {
                        xf0Var.o(qy5.b(document), "80_80", null, f2, mkbVar.c);
                        f = 1.0f;
                    } else if (x != null) {
                        f = 1.0f;
                        xf0Var.j(qy5.b(document), "80_80", qy5.c(x, document), null, 0, mkbVar.c);
                    } else {
                        f = 1.0f;
                        xf0Var.o(qy5.b(document), "80_80", null, null, mkbVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (x != null) {
                            xf0Var.o(qy5.c(x, document), null, "webp", f2, mkbVar.c);
                        } else {
                            xf0Var.o(qy5.b(document), null, "webp", f2, mkbVar.c);
                        }
                    } else {
                        xf0Var.o(qy5.c(x, document), null, "webp", null, mkbVar.c);
                    }
                }
                mkbVar.b = document;
                Drawable background = mkbVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    m7c.x(mkbVar, background, j6c.nf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (mkbVar.s) {
                    mkbVar.r = true;
                } else {
                    mkbVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r09Var.getLayoutParams();
                if (!ztc.h(ztc.w0).p()) {
                    int M = cm.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    r09Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
                } else {
                    int M2 = cm.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = cm.M(8.0f);
                    layoutParams.rightMargin = cm.M(8.0f);
                    r09Var.setPadding(cm.M(f), cm.M(f), cm.M(f), cm.M(f));
                }
                r09Var.setLocked(!ztc.h(ztc.w0).p());
                cm.W3(r09Var, mkbVar.r, 0.9f, true, false);
                mkbVar.invalidate();
                mkbVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.K0.e;
            if (chat != null) {
                if (!dg2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(on6.M0(2131749246, null));
                } else if (cm.E1(chat.banned_rights)) {
                    textView.setText(on6.M0(2131753952, null));
                } else {
                    textView.setText(on6.a0("AttachInlineRestricted", null, 2131753953, on6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            wg9 wg9Var = (wg9) view;
            ArrayList arrayList = this.Q;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                wg9Var.a((ah9) this.Q.get(i2), this.P, false);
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
                        mv0 mv0Var = (mv0) view;
                        if (tL_inlineBotSwitchPM != null) {
                            str2 = tL_inlineBotSwitchPM.text;
                        } else {
                            str2 = this.Y.text;
                        }
                        mv0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    r03 r03Var = (r03) view;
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
                    r03Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.u0));
                }
            } else if (i3 == 6) {
                nd7 nd7Var = (nd7) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.K = nd7Var;
                } else {
                    this.L = nd7Var;
                }
                TLRPC.Chat chat2 = this.p0;
                if (chat2 == null && (zw1Var = this.K0) != null) {
                    chat2 = zw1Var.e;
                }
                nd7Var.a(i4, str3, chat2);
            } else if (i3 == 7) {
            } else {
                dd7 dd7Var = (dd7) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        dd7Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        dd7Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.M;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        dd7Var.setText((String) this.M.get(i2));
                    } else {
                        ArrayList arrayList5 = this.R;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            dd7Var.setEmojiSuggestion((h47) this.R.get(i2));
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
                                ac acVar = dd7Var.b;
                                TextView textView2 = dd7Var.c;
                                ld0 ld0Var = dd7Var.d;
                                dd7Var.a();
                                xf0 xf0Var2 = dd7Var.a;
                                if (user != null) {
                                    xf0Var2.setVisibility(0);
                                    ld0Var.q(user);
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        xf0Var2.g(user, ld0Var);
                                    } else {
                                        xf0Var2.setImageDrawable(ld0Var);
                                    }
                                } else {
                                    xf0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    mq2 mq2Var = new mq2(2131231954, 0);
                                    mq2Var.a(j6c.u6);
                                    mq2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    acVar.setText(spannableStringBuilder);
                                } else {
                                    acVar.setText(str4);
                                }
                                textView2.setText(m14.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                dd7Var.setDivider(false);
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        r03 r03Var;
        int i2;
        int u0;
        f6c f6cVar = this.L0;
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
                                    frameLayout.w = f6cVar;
                                    xf0 xf0Var = new xf0(context);
                                    frameLayout.a = xf0Var;
                                    xf0Var.setAspectFit(true);
                                    xf0Var.setLayerNum(1);
                                    frameLayout.addView(xf0Var, zdf.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    r09 r09Var = new r09(1, null, context);
                                    frameLayout.n = r09Var;
                                    r09Var.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
                                    r09Var.setImageReceiver(xf0Var.getImageReceiver());
                                    frameLayout.addView(r09Var, zdf.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View q92Var = new q92(context, (byte) 13);
                                    if (z) {
                                        u0 = j6c.p1(0.15f, -1);
                                    } else {
                                        u0 = j6c.u0(j6c.U6, f6cVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(u0);
                                    if (!z) {
                                        m7c.x(q92Var, colorDrawable, j6c.U6, f6cVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    pq2 pq2Var = new pq2(colorDrawable, j6c.V0(context, 2131231237, j6c.u0(j6c.V6, f6cVar)), 0, 0);
                                    pq2Var.x = true;
                                    q92Var.setBackground(pq2Var);
                                    textView = q92Var;
                                }
                            } else {
                                r03Var = new nd7(f6cVar, context, z);
                            }
                        } else {
                            textView = new wg9(f6cVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        m7c.X(textView2, j6c.t6, f6cVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    m7c.X(textView3, j6c.of, null);
                    textView3.setTypeface(cm.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (on6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!on6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, zdf.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                r03 r03Var2 = new r03(context);
                r03Var2.setDelegate(new ed7(this));
                r03Var = r03Var2;
            }
            textView = r03Var;
        } else {
            dd7 dd7Var = new dd7(context, f6cVar);
            dd7Var.setIsDarkTheme(false);
            textView = dd7Var;
        }
        return new co9(textView);
    }
}
