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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class d57 extends qb9 implements ss7 {
    public s8d A0;
    public boolean B0;
    public w47 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public bm6 H;
    public String H0;
    public z47 I;
    public int I0;
    public String J;
    public mv6 J0;
    public b57 K;
    public wu1 K0;
    public b57 L;
    public final wue L0;
    public ArrayList M;
    public ArrayList N;
    public final r7g N0;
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
    public hzb X;
    public izb Y;
    public final nw3 Z;
    public bm6 a0;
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
    public iqb p0;
    public final long r;
    public z14 r0;
    public final boolean s;
    public boolean s0;
    public dk6 t0;
    public String u0;
    public String v0;
    public lqb w;
    public String w0;
    public final sz9 x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = zhf.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final v47 M0 = new v47(this, new bn3(this, (byte) 23));
    public boolean P0 = false;
    public int Q0 = -1;

    public d57(Context context, long j, long j2, nw3 nw3Var, wue wueVar, boolean z) {
        this.L0 = wueVar;
        this.h = context;
        this.Z = nw3Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        sz9 sz9Var = new sz9(true);
        this.x = sz9Var;
        sz9Var.a = new lh3(this, (byte) 25);
        r7g r7gVar = (r7g) new uv0(ws7.f(this.f), this).b;
        r7gVar.b(ws7.Z0);
        r7gVar.b(ws7.z0);
        this.N0 = r7gVar;
        r7gVar.b(ws7.a2);
        r7gVar.b(ws7.b2);
    }

    public static boolean O(TLRPC.Document document, String str) {
        int size = document.attributes.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            jvb jvbVar = document.attributes.get(i);
            if (jvbVar instanceof pvb) {
                String str2 = jvbVar.alt;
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
    public final boolean D(rc9 rc9Var) {
        if ((this.A0 == null || this.l0) && this.E0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (zhf.h(this.f).p() || !z77.k4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new c57(str, document));
                this.F0.put(str2, document);
                z14 z14Var = this.r0;
                if (z14Var != null) {
                    z14Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (zhf.h(this.f).p() || !z77.k4(document))) {
                    int size2 = document.attributes.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size2) {
                            break;
                        }
                        jvb jvbVar = document.attributes.get(i2);
                        if (jvbVar instanceof pvb) {
                            obj = jvbVar.stickerset;
                            break;
                        }
                        i2++;
                    }
                    if (this.E0 == null) {
                        this.E0 = new ArrayList();
                        this.F0 = new HashMap();
                    }
                    this.E0.add(new c57(obj, document));
                    this.F0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        wu1 wu1Var = this.K0;
        if (wu1Var != null && wu1Var.getParentActivity() != null) {
            if (this.K0.getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                this.K0.getParentActivity().requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                return;
            }
            s8d s8dVar = this.A0;
            if (s8dVar != null && s8dVar.bot_inline_geo) {
                this.M0.q();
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
            c57 c57Var = (c57) this.E0.get(i);
            TLRPC.PhotoSize y = le4.y(c57Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                le4.I(this.f);
                if (!le4.M(y, "webp", true, true).exists()) {
                    arrayList.add(le4.t("webp", y));
                    le4.I(this.f).Y(tq5.d(y, c57Var.a), c57Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final hzb I() {
        s8d s8dVar = this.A0;
        if (s8dVar != null && s8dVar.id != this.W) {
            return null;
        }
        return this.X;
    }

    public final java.lang.Object J(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d57.J(int):java.lang.Object");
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
        return ((c57) this.E0.get(i)).b;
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
        v47 v47Var = this.M0;
        if (v47Var != null) {
            v47Var.r();
        }
        w47 w47Var = this.C0;
        if (w47Var != null) {
            pm.r(w47Var);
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
        s8d s8dVar = this.A0;
        if (s8dVar != null && s8dVar.bot_inline_geo) {
            Location location = new Location("network");
            this.D0 = location;
            location.setLatitude(-1000.0d);
            this.D0.setLongitude(-1000.0d);
            T(true, this.A0, this.v0, "");
        }
    }

    public final void R(s8d s8dVar) {
        d57 d57Var;
        wu1 wu1Var;
        iqb iqbVar;
        this.x0 = 0;
        this.M0.r();
        nw3 nw3Var = this.Z;
        if (s8dVar != null && s8dVar.bot && s8dVar.bot_inline_placeholder != null) {
            this.A0 = s8dVar;
            long j = s8dVar.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            wu1 wu1Var2 = this.K0;
            if (wu1Var2 != null && (iqbVar = wu1Var2.e) != null) {
                boolean t = gd2.t(iqbVar);
                this.l0 = t;
                if (!t) {
                    f();
                    nw3Var.T(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                SharedPreferences sharedPreferences = gg7.w1(this.f).c4;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.A0.id, false) && (wu1Var = this.K0) != null && wu1Var.getParentActivity() != null) {
                    s8d s8dVar2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = rf6.M0(2131744946, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131744947, null);
                    boolean[] zArr = new boolean[1];
                    d57Var = this;
                    alertDialog$Builder.j(rf6.M0(2131747363, null), new qu2(d57Var, zArr, s8dVar2, false, (byte) 19));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), new jk6(d57Var, zArr, (byte) 12));
                    d57Var.K0.showDialog(bfVar, new ah(d57Var, zArr, (byte) 11));
                } else {
                    d57Var = this;
                    d57Var.G();
                }
            } else {
                d57Var = this;
            }
        } else {
            d57Var = this;
            d57Var.A0 = null;
            d57Var.X = null;
            d57Var.l0 = true;
        }
        if (d57Var.A0 == null) {
            d57Var.z0 = true;
            d57Var.X = null;
            return;
        }
        if (nw3Var != null) {
            nw3Var.U(true);
        }
        d57Var.T(true, d57Var.A0, d57Var.v0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        s8d s8dVar = this.A0;
        if (s8dVar == null || (str4 = s8dVar.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            s8d s8dVar2 = this.A0;
            nw3 nw3Var = this.Z;
            if (s8dVar2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                }
                nw3Var.T(false);
            }
            w47 w47Var = this.C0;
            if (w47Var != null) {
                pm.r(w47Var);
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
                this.M0.r();
                this.z0 = false;
                if (nw3Var != null) {
                    nw3Var.U(false);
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
                if (nw3Var != null) {
                    nw3Var.U(false);
                    return;
                }
                return;
            }
            if (nw3Var != null) {
                if (this.A0 != null) {
                    nw3Var.U(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    nw3Var.U(false);
                }
            }
            gg7 w1 = gg7.w1(this.f);
            wi7 c0 = wi7.c0(this.f);
            this.v0 = str2;
            w47 w47Var2 = new w47(this, str2, str, w1, c0);
            this.C0 = w47Var2;
            pm.i3(w47Var2, 400L);
        }
    }

    public final void T(boolean z, s8d s8dVar, String str, String str2) {
        Object obj;
        Location location;
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        if (this.l0 && this.d) {
            if (str != null && s8dVar != null) {
                if (!s8dVar.bot_inline_geo || this.D0 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.n);
                    sb.append("_");
                    sb.append(str);
                    qp8.A("_", str2, "_", sb);
                    sb.append(this.n);
                    sb.append("_");
                    sb.append(s8dVar.id);
                    sb.append("_");
                    if (s8dVar.bot_inline_geo && this.D0.getLatitude() != -1000.0d) {
                        obj = Double.valueOf(this.D0.getLongitude() + this.D0.getLatitude());
                    } else {
                        obj = "";
                    }
                    sb.append(obj);
                    String sb2 = sb.toString();
                    wi7 c0 = wi7.c0(this.f);
                    pk6 pk6Var = new pk6(this, str, z, s8dVar, str2, c0, sb2);
                    long j = s8dVar.id;
                    if (j != this.W) {
                        this.X = null;
                        this.W = j;
                    }
                    if (z) {
                        c0.P(sb2, pk6Var);
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = gg7.w1(this.f).u1(s8dVar);
                    tLMethod.query = str;
                    tLMethod.offset = str2;
                    if (s8dVar.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
                        b2c b2cVar = new b2c((byte) 0);
                        tLMethod.geo_point = b2cVar;
                        b2cVar.lat = pm.c0(this.D0.getLatitude());
                        tLMethod.geo_point._long = pm.c0(this.D0.getLongitude());
                    }
                    if (nth.B(this.n)) {
                        tLMethod.peer = new TLObject();
                    } else {
                        tLMethod.peer = gg7.w1(this.f).n1(this.n);
                    }
                    this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(tLMethod, pk6Var, 2);
                    return;
                }
                return;
            }
            this.v0 = null;
            return;
        }
        nw3 nw3Var = this.Z;
        if (nw3Var != null) {
            nw3Var.U(false);
        }
    }

    public final void U(java.lang.CharSequence r29, int r30, java.util.ArrayList r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d57.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(lqb lqbVar) {
        wu1 wu1Var;
        iqb iqbVar;
        this.f = zhf.w0;
        this.w = lqbVar;
        if (!this.l0 && this.A0 != null && (wu1Var = this.K0) != null && (iqbVar = wu1Var.e) != null) {
            boolean t = gd2.t(iqbVar);
            this.l0 = t;
            if (t) {
                this.y = null;
                f();
                this.Z.T(false);
                R(this.A0);
            }
        }
        String str = this.d0;
        if (str != null) {
            U(str, this.g0, this.h0, this.f0, this.e0);
        }
    }

    public final void W(bm6 bm6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof iqb) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof s8d) {
                    s8d s8dVar = (s8d) tLObject;
                    if (s8dVar.bot || iif.C(s8dVar.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = bm6Var;
        dk6 dk6Var = this.t0;
        if (dk6Var != null) {
            pm.r(dk6Var);
            this.t0 = null;
        }
        this.V = null;
        this.E0 = null;
        if (z) {
            f();
            this.Z.T(!this.y.isEmpty());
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
        mv6 mv6Var;
        boolean z = false;
        if (i != ws7.a2 && i != ws7.b2) {
            if (i == ws7.Z0) {
                mv6 mv6Var2 = this.J0;
                if (mv6Var2 != null) {
                    pm.h3(mv6Var2);
                    this.J0 = null;
                    return;
                }
                return;
            } else if (i == ws7.z0 && ((Integer) objArr[0]).intValue() == 0 && (mv6Var = this.J0) != null) {
                pm.h3(mv6Var);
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
                    this.Z.T(z);
                }
            }
        }
    }

    @Override
    public final void f() {
        boolean z;
        yv6 yv6Var;
        String str;
        String str2;
        int i = this.Q0;
        nw3 nw3Var = this.Z;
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
                        if (!(obj instanceof b69)) {
                            if (obj != obj2 && ((!(obj instanceof c57) || !(obj2 instanceof c57) || ((c57) obj).a != ((c57) obj2).a) && ((!(obj instanceof s8d) || !(obj2 instanceof s8d) || ((s8d) obj).id != ((s8d) obj2).id) && ((!(obj instanceof iqb) || !(obj2 instanceof iqb) || ((iqb) obj).id != ((iqb) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof yv6) && (obj2 instanceof yv6) && (str = (yv6Var = (yv6) obj).b) != null) {
                                    yv6 yv6Var2 = (yv6) obj2;
                                    if (str.equals(yv6Var2.b) && (str2 = yv6Var.a) != null && str2.equals(yv6Var2.a)) {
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
            if (z && nw3Var != null) {
                nw3Var.X();
            }
            this.O0 = objArr;
            return;
        }
        if (nw3Var != null) {
            this.Q0 = K();
            nw3Var.X();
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
    public final void t(rc9 rc9Var, int i) {
        int i2;
        String str;
        s8d s8dVar;
        Boolean bool;
        wu1 wu1Var;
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
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        if (i3 == 4) {
            m5b m5bVar = (m5b) view;
            if (i2 >= 0 && i2 < this.E0.size()) {
                c57 c57Var = (c57) this.E0.get(i2);
                TLRPC.Document document = c57Var.a;
                Object obj = c57Var.b;
                lq8 lq8Var = m5bVar.n;
                wf0 wf0Var = m5bVar.a;
                m5bVar.c = obj;
                boolean k4 = z77.k4(document);
                m5bVar.s = k4;
                if (k4) {
                    lq8Var.setColor(ave.v0(null, ave.X5, false));
                    lq8Var.L = true;
                    lq8Var.M = false;
                    lq8Var.invalidate();
                }
                TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
                ijb f2 = lr3.f(document, ave.U6, 1.0f, m5bVar.w);
                if (z77.p(document)) {
                    if (f2 != null) {
                        wf0Var.o(tq5.c(document), "80_80", null, f2, m5bVar.c);
                        f = 1.0f;
                    } else if (y != null) {
                        f = 1.0f;
                        wf0Var.j(tq5.c(document), "80_80", tq5.d(y, document), null, 0, m5bVar.c);
                    } else {
                        f = 1.0f;
                        wf0Var.o(tq5.c(document), "80_80", null, null, m5bVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (y != null) {
                            wf0Var.o(tq5.d(y, document), null, "webp", f2, m5bVar.c);
                        } else {
                            wf0Var.o(tq5.c(document), null, "webp", f2, m5bVar.c);
                        }
                    } else {
                        wf0Var.o(tq5.d(y, document), null, "webp", null, m5bVar.c);
                    }
                }
                m5bVar.b = document;
                Drawable background = m5bVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    bwe.x(m5bVar, background, ave.nf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (m5bVar.s) {
                    m5bVar.r = true;
                } else {
                    m5bVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lq8Var.getLayoutParams();
                if (!zhf.h(zhf.w0).p()) {
                    int M = pm.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    lq8Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                } else {
                    int M2 = pm.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = pm.M(8.0f);
                    layoutParams.rightMargin = pm.M(8.0f);
                    lq8Var.setPadding(pm.M(f), pm.M(f), pm.M(f), pm.M(f));
                }
                lq8Var.setLocked(!zhf.h(zhf.w0).p());
                pm.Y3(lq8Var, m5bVar.r, 0.9f, true, false);
                m5bVar.invalidate();
                m5bVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            iqb iqbVar = this.K0.e;
            if (iqbVar != null) {
                if (!gd2.N(iqbVar) && (tL_chatBannedRights = iqbVar.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(rf6.M0(2131749203, null));
                } else if (pm.F1(iqbVar.banned_rights)) {
                    textView.setText(rf6.M0(2131753920, null));
                } else {
                    textView.setText(rf6.a0("AttachInlineRestricted", null, 2131753921, rf6.v(iqbVar.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            x59 x59Var = (x59) view;
            ArrayList arrayList = this.Q;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                x59Var.a((b69) this.Q.get(i2), this.P, false);
            }
        } else {
            ArrayList arrayList2 = this.V;
            if (arrayList2 != null) {
                hzb hzbVar = this.X;
                if (hzbVar == null && this.Y == null) {
                    z = false;
                } else {
                    z = true;
                }
                if (i3 == 2) {
                    if (z) {
                        vu0 vu0Var = (vu0) view;
                        if (hzbVar != null) {
                            str2 = hzbVar.text;
                        } else {
                            str2 = this.Y.text;
                        }
                        vu0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    dx2 dx2Var = (dx2) view;
                    pmb pmbVar = (pmb) this.V.get(i2);
                    s8d s8dVar2 = this.A0;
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
                    dx2Var.e(pmbVar, s8dVar2, z4, z2, z3, "gif".equals(this.u0));
                }
            } else if (i3 == 6) {
                b57 b57Var = (b57) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.K = b57Var;
                } else {
                    this.L = b57Var;
                }
                iqb iqbVar2 = this.p0;
                if (iqbVar2 == null && (wu1Var = this.K0) != null) {
                    iqbVar2 = wu1Var.e;
                }
                b57Var.a(i4, str3, iqbVar2);
            } else if (i3 == 7) {
            } else {
                t47 t47Var = (t47) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof s8d) {
                        t47Var.setUser((s8d) tLObject);
                    } else if (tLObject instanceof iqb) {
                        t47Var.setChat((iqb) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.M;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        t47Var.setText((String) this.M.get(i2));
                    } else {
                        ArrayList arrayList5 = this.R;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            t47Var.setEmojiSuggestion((yv6) this.R.get(i2));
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
                                    s8dVar = (s8d) this.T.get(i2);
                                } else {
                                    s8dVar = null;
                                }
                                ArrayList arrayList9 = this.U;
                                if (arrayList9 != null && i2 >= 0 && i2 < arrayList9.size()) {
                                    bool = (Boolean) this.U.get(i2);
                                } else {
                                    bool = null;
                                }
                                boolean booleanValue = bool.booleanValue();
                                String str4 = (String) this.N.get(i2);
                                s47 s47Var = t47Var.b;
                                TextView textView2 = t47Var.c;
                                nd0 nd0Var = t47Var.d;
                                t47Var.a();
                                wf0 wf0Var2 = t47Var.a;
                                if (s8dVar != null) {
                                    wf0Var2.setVisibility(0);
                                    nd0Var.p(s8dVar);
                                    q9d q9dVar = s8dVar.photo;
                                    if (q9dVar != null && q9dVar.photo_small != null) {
                                        wf0Var2.g(s8dVar, nd0Var);
                                    } else {
                                        wf0Var2.setImageDrawable(nd0Var);
                                    }
                                } else {
                                    wf0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    fn2 fn2Var = new fn2(2131231955, 0);
                                    fn2Var.a(ave.u6);
                                    fn2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    s47Var.setText(spannableStringBuilder);
                                } else {
                                    s47Var.setText(str4);
                                }
                                textView2.setText(wx3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                t47Var.setDivider(false);
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        dx2 dx2Var;
        int i2;
        int u0;
        wue wueVar = this.L0;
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
                                    frameLayout.w = wueVar;
                                    wf0 wf0Var = new wf0(context);
                                    frameLayout.a = wf0Var;
                                    wf0Var.setAspectFit(true);
                                    wf0Var.setLayerNum(1);
                                    frameLayout.addView(wf0Var, g2i.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    lq8 lq8Var = new lq8(1, null, context);
                                    frameLayout.n = lq8Var;
                                    lq8Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                                    lq8Var.setImageReceiver(wf0Var.getImageReceiver());
                                    frameLayout.addView(lq8Var, g2i.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View b72Var = new b72(context, (byte) 14);
                                    if (z) {
                                        u0 = ave.q1(0.15f, -1);
                                    } else {
                                        u0 = ave.u0(ave.U6, wueVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(u0);
                                    if (!z) {
                                        bwe.x(b72Var, colorDrawable, ave.U6, wueVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    in2 in2Var = new in2(colorDrawable, ave.X0(context, 2131231238, ave.u0(ave.V6, wueVar)), 0, 0);
                                    in2Var.x = true;
                                    b72Var.setBackground(in2Var);
                                    textView = b72Var;
                                }
                            } else {
                                dx2Var = new b57(wueVar, context, z);
                            }
                        } else {
                            textView = new x59(wueVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        bwe.X(textView2, ave.t6, wueVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    bwe.X(textView3, ave.of, null);
                    textView3.setTypeface(pm.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (rf6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!rf6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, g2i.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                dx2 dx2Var2 = new dx2(context);
                dx2Var2.setDelegate(new u47(this));
                dx2Var = dx2Var2;
            }
            textView = dx2Var;
        } else {
            t47 t47Var = new t47(context, wueVar);
            t47Var.setIsDarkTheme(false);
            textView = t47Var;
        }
        return new rc9(textView);
    }
}
