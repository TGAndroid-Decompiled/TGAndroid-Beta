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
public final class d97 extends bh9 implements ax7 {
    public k2d A0;
    public boolean B0;
    public w87 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public sp6 H;
    public String H0;
    public z87 I;
    public int I0;
    public String J;
    public zy6 J0;
    public b97 K;
    public yv1 K0;
    public b97 L;
    public final ule L0;
    public ArrayList M;
    public ArrayList N;
    public final zia N0;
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
    public e4c X;
    public f4c Y;
    public final kf4 Z;
    public sp6 a0;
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
    public bxb p0;
    public final long r;
    public t34 r0;
    public final boolean s;
    public boolean s0;
    public un6 t0;
    public String u0;
    public String v0;
    public dxb w;
    public String w0;
    public final q5a x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = t9f.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final u87 M0 = new u87(this, new cf3(this, (byte) 23));
    public boolean P0 = false;
    public int Q0 = -1;

    public d97(Context context, long j, long j2, kf4 kf4Var, ule uleVar, boolean z) {
        this.L0 = uleVar;
        this.h = context;
        this.Z = kf4Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        q5a q5aVar = new q5a(true);
        this.x = q5aVar;
        q5aVar.a = new v87(this, (byte) 0);
        zia ziaVar = (zia) new fw0(ex7.f(this.f), this).b;
        ziaVar.b(ex7.Z0);
        ziaVar.b(ex7.z0);
        this.N0 = ziaVar;
        ziaVar.b(ex7.a2);
        ziaVar.b(ex7.b2);
    }

    public static boolean O(TLRPC.Document document, String str) {
        int size = document.attributes.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            u0c u0cVar = document.attributes.get(i);
            if (u0cVar instanceof a1c) {
                String str2 = u0cVar.alt;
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
    public final boolean D(ci9 ci9Var) {
        if ((this.A0 == null || this.l0) && this.E0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (t9f.h(this.f).p() || !dc7.k4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new c97(str, document));
                this.F0.put(str2, document);
                t34 t34Var = this.r0;
                if (t34Var != null) {
                    t34Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (t9f.h(this.f).p() || !dc7.k4(document))) {
                    int size2 = document.attributes.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size2) {
                            break;
                        }
                        u0c u0cVar = document.attributes.get(i2);
                        if (u0cVar instanceof a1c) {
                            obj = u0cVar.stickerset;
                            break;
                        }
                        i2++;
                    }
                    if (this.E0 == null) {
                        this.E0 = new ArrayList();
                        this.F0 = new HashMap();
                    }
                    this.E0.add(new c97(obj, document));
                    this.F0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        yv1 yv1Var = this.K0;
        if (yv1Var != null && yv1Var.getParentActivity() != null) {
            if (this.K0.getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                this.K0.getParentActivity().requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                return;
            }
            k2d k2dVar = this.A0;
            if (k2dVar != null && k2dVar.bot_inline_geo) {
                this.M0.p();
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
            c97 c97Var = (c97) this.E0.get(i);
            TLRPC.PhotoSize y = pg4.y(c97Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                pg4.I(this.f);
                if (!pg4.M(y, "webp", true, true).exists()) {
                    arrayList.add(pg4.t("webp", y));
                    pg4.I(this.f).Y(au5.c(y, c97Var.a), c97Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final e4c I() {
        k2d k2dVar = this.A0;
        if (k2dVar != null && k2dVar.id != this.W) {
            return null;
        }
        return this.X;
    }

    public final java.lang.Object J(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d97.J(int):java.lang.Object");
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
        return ((c97) this.E0.get(i)).b;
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
        u87 u87Var = this.M0;
        if (u87Var != null) {
            u87Var.q();
        }
        w87 w87Var = this.C0;
        if (w87Var != null) {
            nm.r(w87Var);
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
        k2d k2dVar = this.A0;
        if (k2dVar != null && k2dVar.bot_inline_geo) {
            Location location = new Location("network");
            this.D0 = location;
            location.setLatitude(-1000.0d);
            this.D0.setLongitude(-1000.0d);
            T(true, this.A0, this.v0, "");
        }
    }

    public final void R(k2d k2dVar) {
        d97 d97Var;
        yv1 yv1Var;
        bxb bxbVar;
        this.x0 = 0;
        this.M0.q();
        kf4 kf4Var = this.Z;
        if (k2dVar != null && k2dVar.bot && k2dVar.bot_inline_placeholder != null) {
            this.A0 = k2dVar;
            long j = k2dVar.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            yv1 yv1Var2 = this.K0;
            if (yv1Var2 != null && (bxbVar = yv1Var2.e) != null) {
                boolean t = qe2.t(bxbVar);
                this.l0 = t;
                if (!t) {
                    f();
                    kf4Var.O(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                SharedPreferences sharedPreferences = mk7.w1(this.f).c4;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.A0.id, false) && (yv1Var = this.K0) != null && yv1Var.getParentActivity() != null) {
                    k2d k2dVar2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = fj6.M0(2131744946, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.M0(2131744947, null);
                    boolean[] zArr = new boolean[1];
                    d97Var = this;
                    alertDialog$Builder.j(fj6.M0(2131747363, null), new fw2(d97Var, zArr, k2dVar2, false, (byte) 19));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), new ao6(d97Var, zArr, (byte) 13));
                    d97Var.K0.showDialog(zeVar, new yg(d97Var, zArr, (byte) 11));
                } else {
                    d97Var = this;
                    d97Var.G();
                }
            } else {
                d97Var = this;
            }
        } else {
            d97Var = this;
            d97Var.A0 = null;
            d97Var.X = null;
            d97Var.l0 = true;
        }
        if (d97Var.A0 == null) {
            d97Var.z0 = true;
            d97Var.X = null;
            return;
        }
        if (kf4Var != null) {
            kf4Var.P(true);
        }
        d97Var.T(true, d97Var.A0, d97Var.v0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        k2d k2dVar = this.A0;
        if (k2dVar == null || (str4 = k2dVar.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            k2d k2dVar2 = this.A0;
            kf4 kf4Var = this.Z;
            if (k2dVar2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                }
                kf4Var.O(false);
            }
            w87 w87Var = this.C0;
            if (w87Var != null) {
                nm.r(w87Var);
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
                this.M0.q();
                this.z0 = false;
                if (kf4Var != null) {
                    kf4Var.P(false);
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
                if (kf4Var != null) {
                    kf4Var.P(false);
                    return;
                }
                return;
            }
            if (kf4Var != null) {
                if (this.A0 != null) {
                    kf4Var.P(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    kf4Var.P(false);
                }
            }
            mk7 w1 = mk7.w1(this.f);
            cn7 c0 = cn7.c0(this.f);
            this.v0 = str2;
            w87 w87Var2 = new w87(this, str2, str, w1, c0);
            this.C0 = w87Var2;
            nm.i3(w87Var2, 400L);
        }
    }

    public final void T(boolean z, k2d k2dVar, String str, String str2) {
        Object obj;
        Location location;
        if (this.y0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.y0, true);
            this.y0 = 0;
        }
        if (this.l0 && this.d) {
            if (str != null && k2dVar != null) {
                if (!k2dVar.bot_inline_geo || this.D0 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.n);
                    sb.append("_");
                    sb.append(str);
                    nu8.A("_", str2, "_", sb);
                    sb.append(this.n);
                    sb.append("_");
                    sb.append(k2dVar.id);
                    sb.append("_");
                    if (k2dVar.bot_inline_geo && this.D0.getLatitude() != -1000.0d) {
                        obj = Double.valueOf(this.D0.getLongitude() + this.D0.getLatitude());
                    } else {
                        obj = "";
                    }
                    sb.append(obj);
                    String sb2 = sb.toString();
                    cn7 c0 = cn7.c0(this.f);
                    fo6 fo6Var = new fo6(this, str, z, k2dVar, str2, c0, sb2);
                    long j = k2dVar.id;
                    if (j != this.W) {
                        this.X = null;
                        this.W = j;
                    }
                    if (z) {
                        c0.P(sb2, fo6Var);
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = mk7.w1(this.f).u1(k2dVar);
                    tLMethod.query = str;
                    tLMethod.offset = str2;
                    if (k2dVar.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
                        x6c x6cVar = new x6c((byte) 0);
                        tLMethod.geo_point = x6cVar;
                        x6cVar.lat = nm.c0(this.D0.getLatitude());
                        tLMethod.geo_point._long = nm.c0(this.D0.getLongitude());
                    }
                    if (gj3.B(this.n)) {
                        tLMethod.peer = new TLObject();
                    } else {
                        tLMethod.peer = mk7.w1(this.f).n1(this.n);
                    }
                    this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(tLMethod, fo6Var, 2);
                    return;
                }
                return;
            }
            this.v0 = null;
            return;
        }
        kf4 kf4Var = this.Z;
        if (kf4Var != null) {
            kf4Var.P(false);
        }
    }

    public final void U(java.lang.CharSequence r29, int r30, java.util.ArrayList r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d97.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(dxb dxbVar) {
        yv1 yv1Var;
        bxb bxbVar;
        this.f = t9f.w0;
        this.w = dxbVar;
        if (!this.l0 && this.A0 != null && (yv1Var = this.K0) != null && (bxbVar = yv1Var.e) != null) {
            boolean t = qe2.t(bxbVar);
            this.l0 = t;
            if (t) {
                this.y = null;
                f();
                this.Z.O(false);
                R(this.A0);
            }
        }
        String str = this.d0;
        if (str != null) {
            U(str, this.g0, this.h0, this.f0, this.e0);
        }
    }

    public final void W(sp6 sp6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof bxb) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof k2d) {
                    k2d k2dVar = (k2d) tLObject;
                    if (k2dVar.bot || faf.C(k2dVar.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = sp6Var;
        un6 un6Var = this.t0;
        if (un6Var != null) {
            nm.r(un6Var);
            this.t0 = null;
        }
        this.V = null;
        this.E0 = null;
        if (z) {
            f();
            this.Z.O(!this.y.isEmpty());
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
        zy6 zy6Var;
        boolean z = false;
        if (i != ex7.a2 && i != ex7.b2) {
            if (i == ex7.Z0) {
                zy6 zy6Var2 = this.J0;
                if (zy6Var2 != null) {
                    nm.h3(zy6Var2);
                    this.J0 = null;
                    return;
                }
                return;
            } else if (i == ex7.z0 && ((Integer) objArr[0]).intValue() == 0 && (zy6Var = this.J0) != null) {
                nm.h3(zy6Var);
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
                    this.Z.O(z);
                }
            }
        }
    }

    @Override
    public final void f() {
        boolean z;
        vz6 vz6Var;
        String str;
        String str2;
        int i = this.Q0;
        kf4 kf4Var = this.Z;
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
                        if (!(obj instanceof ib9)) {
                            if (obj != obj2 && ((!(obj instanceof c97) || !(obj2 instanceof c97) || ((c97) obj).a != ((c97) obj2).a) && ((!(obj instanceof k2d) || !(obj2 instanceof k2d) || ((k2d) obj).id != ((k2d) obj2).id) && ((!(obj instanceof bxb) || !(obj2 instanceof bxb) || ((bxb) obj).id != ((bxb) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof vz6) && (obj2 instanceof vz6) && (str = (vz6Var = (vz6) obj).b) != null) {
                                    vz6 vz6Var2 = (vz6) obj2;
                                    if (str.equals(vz6Var2.b) && (str2 = vz6Var.a) != null && str2.equals(vz6Var2.a)) {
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
            if (z && kf4Var != null) {
                kf4Var.R();
            }
            this.O0 = objArr;
            return;
        }
        if (kf4Var != null) {
            this.Q0 = K();
            kf4Var.R();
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
    public final void t(ci9 ci9Var, int i) {
        int i2;
        String str;
        k2d k2dVar;
        Boolean bool;
        yv1 yv1Var;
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
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        if (i3 == 4) {
            ncb ncbVar = (ncb) view;
            if (i2 >= 0 && i2 < this.E0.size()) {
                c97 c97Var = (c97) this.E0.get(i2);
                TLRPC.Document document = c97Var.a;
                Object obj = c97Var.b;
                iv8 iv8Var = ncbVar.n;
                cg0 cg0Var = ncbVar.a;
                ncbVar.c = obj;
                boolean k4 = dc7.k4(document);
                ncbVar.s = k4;
                if (k4) {
                    iv8Var.setColor(yle.v0(null, yle.X5, false));
                    iv8Var.L = true;
                    iv8Var.M = false;
                    iv8Var.invalidate();
                }
                TLRPC.PhotoSize y = pg4.y(document.thumbs, 90, false, null, false);
                tqb f2 = bt3.f(document, yle.U6, 1.0f, ncbVar.w);
                if (dc7.p(document)) {
                    if (f2 != null) {
                        cg0Var.o(au5.b(document), "80_80", null, f2, ncbVar.c);
                        f = 1.0f;
                    } else if (y != null) {
                        f = 1.0f;
                        cg0Var.i(au5.b(document), "80_80", au5.c(y, document), null, 0, ncbVar.c);
                    } else {
                        f = 1.0f;
                        cg0Var.o(au5.b(document), "80_80", null, null, ncbVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (y != null) {
                            cg0Var.o(au5.c(y, document), null, "webp", f2, ncbVar.c);
                        } else {
                            cg0Var.o(au5.b(document), null, "webp", f2, ncbVar.c);
                        }
                    } else {
                        cg0Var.o(au5.c(y, document), null, "webp", null, ncbVar.c);
                    }
                }
                ncbVar.b = document;
                Drawable background = ncbVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    ane.x(ncbVar, background, yle.nf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (ncbVar.s) {
                    ncbVar.r = true;
                } else {
                    ncbVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iv8Var.getLayoutParams();
                if (!t9f.h(t9f.w0).p()) {
                    int M = nm.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    iv8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                } else {
                    int M2 = nm.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = nm.M(8.0f);
                    layoutParams.rightMargin = nm.M(8.0f);
                    iv8Var.setPadding(nm.M(f), nm.M(f), nm.M(f), nm.M(f));
                }
                iv8Var.setLocked(!t9f.h(t9f.w0).p());
                nm.Y3(iv8Var, ncbVar.r, 0.9f, true, false);
                ncbVar.invalidate();
                ncbVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            bxb bxbVar = this.K0.e;
            if (bxbVar != null) {
                if (!qe2.N(bxbVar) && (tL_chatBannedRights = bxbVar.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(fj6.M0(2131749203, null));
                } else if (nm.F1(bxbVar.banned_rights)) {
                    textView.setText(fj6.M0(2131753920, null));
                } else {
                    textView.setText(fj6.a0("AttachInlineRestricted", null, 2131753921, fj6.v(bxbVar.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            eb9 eb9Var = (eb9) view;
            ArrayList arrayList = this.Q;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                eb9Var.a((ib9) this.Q.get(i2), this.P, false);
            }
        } else {
            ArrayList arrayList2 = this.V;
            if (arrayList2 != null) {
                e4c e4cVar = this.X;
                if (e4cVar == null && this.Y == null) {
                    z = false;
                } else {
                    z = true;
                }
                if (i3 == 2) {
                    if (z) {
                        gv0 gv0Var = (gv0) view;
                        if (e4cVar != null) {
                            str2 = e4cVar.text;
                        } else {
                            str2 = this.Y.text;
                        }
                        gv0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    sy2 sy2Var = (sy2) view;
                    ntb ntbVar = (ntb) this.V.get(i2);
                    k2d k2dVar2 = this.A0;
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
                    sy2Var.e(ntbVar, k2dVar2, z4, z2, z3, "gif".equals(this.u0));
                }
            } else if (i3 == 6) {
                b97 b97Var = (b97) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.K = b97Var;
                } else {
                    this.L = b97Var;
                }
                bxb bxbVar2 = this.p0;
                if (bxbVar2 == null && (yv1Var = this.K0) != null) {
                    bxbVar2 = yv1Var.e;
                }
                b97Var.a(i4, str3, bxbVar2);
            } else if (i3 == 7) {
            } else {
                s87 s87Var = (s87) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof k2d) {
                        s87Var.setUser((k2d) tLObject);
                    } else if (tLObject instanceof bxb) {
                        s87Var.setChat((bxb) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.M;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        s87Var.setText((String) this.M.get(i2));
                    } else {
                        ArrayList arrayList5 = this.R;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            s87Var.setEmojiSuggestion((vz6) this.R.get(i2));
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
                                    k2dVar = (k2d) this.T.get(i2);
                                } else {
                                    k2dVar = null;
                                }
                                ArrayList arrayList9 = this.U;
                                if (arrayList9 != null && i2 >= 0 && i2 < arrayList9.size()) {
                                    bool = (Boolean) this.U.get(i2);
                                } else {
                                    bool = null;
                                }
                                boolean booleanValue = bool.booleanValue();
                                String str4 = (String) this.N.get(i2);
                                r87 r87Var = s87Var.b;
                                TextView textView2 = s87Var.c;
                                sd0 sd0Var = s87Var.d;
                                s87Var.a();
                                cg0 cg0Var2 = s87Var.a;
                                if (k2dVar != null) {
                                    cg0Var2.setVisibility(0);
                                    sd0Var.p(k2dVar);
                                    TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        cg0Var2.g(k2dVar, sd0Var);
                                    } else {
                                        cg0Var2.setImageDrawable(sd0Var);
                                    }
                                } else {
                                    cg0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    to2 to2Var = new to2(2131231955, 0);
                                    to2Var.a(yle.u6);
                                    to2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    r87Var.setText(spannableStringBuilder);
                                } else {
                                    r87Var.setText(str4);
                                }
                                textView2.setText(oz3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                s87Var.setDivider(false);
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        sy2 sy2Var;
        int i2;
        int u0;
        ule uleVar = this.L0;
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
                                    frameLayout.w = uleVar;
                                    cg0 cg0Var = new cg0(context);
                                    frameLayout.a = cg0Var;
                                    cg0Var.setAspectFit(true);
                                    cg0Var.setLayerNum(1);
                                    frameLayout.addView(cg0Var, euh.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    iv8 iv8Var = new iv8(1, null, context);
                                    frameLayout.n = iv8Var;
                                    iv8Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                                    iv8Var.setImageReceiver(cg0Var.getImageReceiver());
                                    frameLayout.addView(iv8Var, euh.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View h82Var = new h82(context, (byte) 14);
                                    if (z) {
                                        u0 = yle.q1(0.15f, -1);
                                    } else {
                                        u0 = yle.u0(yle.U6, uleVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(u0);
                                    if (!z) {
                                        ane.x(h82Var, colorDrawable, yle.U6, uleVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    wo2 wo2Var = new wo2(colorDrawable, yle.X0(context, 2131231238, yle.u0(yle.V6, uleVar)), 0, 0);
                                    wo2Var.x = true;
                                    h82Var.setBackground(wo2Var);
                                    textView = h82Var;
                                }
                            } else {
                                sy2Var = new b97(uleVar, context, z);
                            }
                        } else {
                            textView = new eb9(uleVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        ane.X(textView2, yle.t6, uleVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    ane.X(textView3, yle.of, null);
                    textView3.setTypeface(nm.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (fj6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!fj6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, euh.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                sy2 sy2Var2 = new sy2(context);
                sy2Var2.setDelegate(new t87(this));
                sy2Var = sy2Var2;
            }
            textView = sy2Var;
        } else {
            s87 s87Var = new s87(context, uleVar);
            s87Var.setIsDarkTheme(false);
            textView = s87Var;
        }
        return new ci9(textView);
    }
}
