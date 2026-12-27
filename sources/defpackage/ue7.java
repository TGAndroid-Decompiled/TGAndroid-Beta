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
public final class ue7 extends no9 implements a38 {
    public TLRPC.User A0;
    public boolean B0;
    public ne7 C0;
    public Location D0;
    public ArrayList E0;
    public HashMap F0;
    public fv6 H;
    public String H0;
    public qe7 I;
    public int I0;
    public String J;
    public p47 J0;
    public se7 K;
    public rx1 K0;
    public se7 L;
    public final krd L0;
    public ArrayList M;
    public ArrayList N;
    public final t5f N0;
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
    public n3c X;
    public o3c Y;
    public final ze7 Z;
    public fv6 a0;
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
    public d74 r0;
    public final boolean s;
    public boolean s0;
    public rt6 t0;
    public String u0;
    public String v0;
    public TLRPC.ChatFull w;
    public String w0;
    public final oda x;
    public int x0;
    public ArrayList y;
    public int y0;
    public boolean z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = mfe.w0;
    public boolean i0 = true;
    public boolean j0 = true;
    public boolean l0 = true;
    public boolean q0 = false;
    public final ArrayList G0 = new ArrayList();
    public final me7 M0 = new me7(this, new le7(this));
    public boolean P0 = false;
    public int Q0 = -1;

    public ue7(Context context, long j, long j2, ze7 ze7Var, krd krdVar, boolean z) {
        this.L0 = krdVar;
        this.h = context;
        this.Z = ze7Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        oda odaVar = new oda(true);
        this.x = odaVar;
        odaVar.a = new zo4(this, (byte) 19);
        t5f t5fVar = (t5f) new fx0(e38.f(this.f), this).b;
        t5fVar.b(e38.Z0);
        t5fVar.b(e38.z0);
        this.N0 = t5fVar;
        t5fVar.b(e38.a2);
        t5fVar.b(e38.b2);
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
    public final boolean D(pp9 pp9Var) {
        if ((this.A0 == null || this.l0) && this.E0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.F0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (mfe.h(this.f).p() || !vh7.i4(document)) {
                if (this.E0 == null) {
                    this.E0 = new ArrayList();
                    this.F0 = new HashMap();
                }
                this.E0.add(new te7(str, document));
                this.F0.put(str2, document);
                d74 d74Var = this.r0;
                if (d74Var != null) {
                    d74Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (mfe.h(this.f).p() || !vh7.i4(document))) {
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
                    this.E0.add(new te7(obj, document));
                    this.F0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        rx1 rx1Var = this.K0;
        if (rx1Var != null && rx1Var.getParentActivity() != null) {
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
            te7 te7Var = (te7) this.E0.get(i);
            TLRPC.PhotoSize y = hk4.y(te7Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                hk4.I(this.f);
                if (!hk4.M(y, "webp", true, true).exists()) {
                    arrayList.add(hk4.t("webp", y));
                    hk4.I(this.f).Y(oz5.c(y, te7Var.a), te7Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final n3c I() {
        TLRPC.User user = this.A0;
        if (user != null && user.id != this.W) {
            return null;
        }
        return this.X;
    }

    public final java.lang.Object J(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue7.J(int):java.lang.Object");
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
        return ((te7) this.E0.get(i)).b;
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
        me7 me7Var = this.M0;
        if (me7Var != null) {
            me7Var.o();
        }
        ne7 ne7Var = this.C0;
        if (ne7Var != null) {
            an.r(ne7Var);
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
        ue7 ue7Var;
        rx1 rx1Var;
        TLRPC.Chat chat;
        this.x0 = 0;
        this.M0.o();
        ze7 ze7Var = this.Z;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.A0 = user;
            long j = user.id;
            if (j != this.W) {
                this.X = null;
                this.W = j;
            }
            rx1 rx1Var2 = this.K0;
            if (rx1Var2 != null && (chat = rx1Var2.e) != null) {
                boolean t = yg2.t(chat);
                this.l0 = t;
                if (!t) {
                    f();
                    ze7Var.a(true);
                    return;
                }
            }
            if (this.A0.bot_inline_geo) {
                SharedPreferences sharedPreferences = kq7.w1(this.f).c4;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.A0.id, false) && (rx1Var = this.K0) != null && rx1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.A0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.K0.getParentActivity());
                    String M0 = qo6.M0(2131744979, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(2131744980, null);
                    boolean[] zArr = new boolean[1];
                    ue7Var = this;
                    alertDialog$Builder.j(qo6.M0(2131747396, null), new wy2(ue7Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), new tt6(ue7Var, zArr, (byte) 12));
                    ue7Var.K0.showDialog(dfVar, new bh(ue7Var, zArr, (byte) 11));
                } else {
                    ue7Var = this;
                    ue7Var.G();
                }
            } else {
                ue7Var = this;
            }
        } else {
            ue7Var = this;
            ue7Var.A0 = null;
            ue7Var.X = null;
            ue7Var.l0 = true;
        }
        if (ue7Var.A0 == null) {
            ue7Var.z0 = true;
            ue7Var.X = null;
            return;
        }
        if (ze7Var != null) {
            ze7Var.b(true);
        }
        ue7Var.T(true, ue7Var.A0, ue7Var.v0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.A0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.v0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.A0;
            ze7 ze7Var = this.Z;
            if (user2 != null) {
                if (!this.l0 && str != null && str2 != null) {
                    return;
                }
                ze7Var.a(false);
            }
            ne7 ne7Var = this.C0;
            if (ne7Var != null) {
                an.r(ne7Var);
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
                if (ze7Var != null) {
                    ze7Var.b(false);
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
                if (ze7Var != null) {
                    ze7Var.b(false);
                    return;
                }
                return;
            }
            if (ze7Var != null) {
                if (this.A0 != null) {
                    ze7Var.b(true);
                } else if (str.equals("gif")) {
                    this.u0 = "gif";
                    ze7Var.b(false);
                }
            }
            kq7 w1 = kq7.w1(this.f);
            at7 b0 = at7.b0(this.f);
            this.v0 = str2;
            ne7 ne7Var2 = new ne7(this, str2, str, w1, b0);
            this.C0 = ne7Var2;
            an.i3(ne7Var2, 400L);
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
                    g19.A("_", str2, "_", sb);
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
                    at7 b0 = at7.b0(this.f);
                    qt6 qt6Var = new qt6(this, str, z, user, str2, b0, sb2);
                    long j = user.id;
                    if (j != this.W) {
                        this.X = null;
                        this.W = j;
                    }
                    if (z) {
                        b0.O(sb2, qt6Var);
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = kq7.w1(this.f).u1(user);
                    tLMethod.query = str;
                    tLMethod.offset = str2;
                    if (user.bot_inline_geo && (location = this.D0) != null && location.getLatitude() != -1000.0d) {
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tLMethod.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = an.c0(this.D0.getLatitude());
                        tLMethod.geo_point._long = an.c0(this.D0.getLongitude());
                    }
                    if (dm3.B(this.n)) {
                        tLMethod.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tLMethod.peer = kq7.w1(this.f).n1(this.n);
                    }
                    this.y0 = ConnectionsManager.getInstance(this.f).sendRequest(tLMethod, qt6Var, 2);
                    return;
                }
                return;
            }
            this.v0 = null;
            return;
        }
        ze7 ze7Var = this.Z;
        if (ze7Var != null) {
            ze7Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r29, int r30, java.util.ArrayList r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue7.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        rx1 rx1Var;
        TLRPC.Chat chat;
        this.f = mfe.w0;
        this.w = chatFull;
        if (!this.l0 && this.A0 != null && (rx1Var = this.K0) != null && (chat = rx1Var.e) != null) {
            boolean t = yg2.t(chat);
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

    public final void W(fv6 fv6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || zfe.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.H = fv6Var;
        rt6 rt6Var = this.t0;
        if (rt6Var != null) {
            an.r(rt6Var);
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
        p47 p47Var;
        boolean z = false;
        if (i != e38.a2 && i != e38.b2) {
            if (i == e38.Z0) {
                p47 p47Var2 = this.J0;
                if (p47Var2 != null) {
                    an.h3(p47Var2);
                    this.J0 = null;
                    return;
                }
                return;
            } else if (i == e38.z0 && ((Integer) objArr[0]).intValue() == 0 && (p47Var = this.J0) != null) {
                an.h3(p47Var);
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
        m57 m57Var;
        String str;
        String str2;
        int i = this.Q0;
        ze7 ze7Var = this.Z;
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
                        if (!(obj instanceof oi9)) {
                            if (obj != obj2 && ((!(obj instanceof te7) || !(obj2 instanceof te7) || ((te7) obj).a != ((te7) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof m57) && (obj2 instanceof m57) && (str = (m57Var = (m57) obj).b) != null) {
                                    m57 m57Var2 = (m57) obj2;
                                    if (str.equals(m57Var2.b) && (str2 = m57Var.a) != null && str2.equals(m57Var2.a)) {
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
            if (z && ze7Var != null) {
                ze7Var.c();
            }
            this.O0 = objArr;
            return;
        }
        if (ze7Var != null) {
            this.Q0 = K();
            ze7Var.c();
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
    public final void t(pp9 pp9Var, int i) {
        int i2;
        String str;
        TLRPC.User user;
        Boolean bool;
        rx1 rx1Var;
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
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        if (i3 == 4) {
            cmb cmbVar = (cmb) view;
            if (i2 >= 0 && i2 < this.E0.size()) {
                te7 te7Var = (te7) this.E0.get(i2);
                TLRPC.Document document = te7Var.a;
                Object obj = te7Var.b;
                b29 b29Var = cmbVar.n;
                vg0 vg0Var = cmbVar.a;
                cmbVar.c = obj;
                boolean i4 = vh7.i4(document);
                cmbVar.s = i4;
                if (i4) {
                    b29Var.setColor(ord.v0(null, ord.X5, false));
                    b29Var.L = true;
                    b29Var.M = false;
                    b29Var.invalidate();
                }
                TLRPC.PhotoSize y = hk4.y(document.thumbs, 90, false, null, false);
                j0c f2 = bw3.f(document, ord.U6, 1.0f, cmbVar.w);
                if (vh7.p(document)) {
                    if (f2 != null) {
                        vg0Var.o(oz5.b(document), "80_80", null, f2, cmbVar.c);
                        f = 1.0f;
                    } else if (y != null) {
                        f = 1.0f;
                        vg0Var.j(oz5.b(document), "80_80", oz5.c(y, document), null, 0, cmbVar.c);
                    } else {
                        f = 1.0f;
                        vg0Var.o(oz5.b(document), "80_80", null, null, cmbVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (y != null) {
                            vg0Var.o(oz5.c(y, document), null, "webp", f2, cmbVar.c);
                        } else {
                            vg0Var.o(oz5.b(document), null, "webp", f2, cmbVar.c);
                        }
                    } else {
                        vg0Var.o(oz5.c(y, document), null, "webp", null, cmbVar.c);
                    }
                }
                cmbVar.b = document;
                Drawable background = cmbVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    qsd.x(cmbVar, background, ord.nf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (cmbVar.s) {
                    cmbVar.r = true;
                } else {
                    cmbVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) b29Var.getLayoutParams();
                if (!mfe.h(mfe.w0).p()) {
                    int M = an.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    b29Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
                } else {
                    int M2 = an.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = an.M(8.0f);
                    layoutParams.rightMargin = an.M(8.0f);
                    b29Var.setPadding(an.M(f), an.M(f), an.M(f), an.M(f));
                }
                b29Var.setLocked(!mfe.h(mfe.w0).p());
                an.Y3(b29Var, cmbVar.r, 0.9f, true, false);
                cmbVar.invalidate();
                cmbVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.K0.e;
            if (chat != null) {
                if (!yg2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(qo6.M0(2131749203, null));
                } else if (an.F1(chat.banned_rights)) {
                    textView.setText(qo6.M0(2131753920, null));
                } else {
                    textView.setText(qo6.a0("AttachInlineRestricted", null, 2131753921, qo6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            ki9 ki9Var = (ki9) view;
            ArrayList arrayList = this.Q;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                ki9Var.a((oi9) this.Q.get(i2), this.P, false);
            }
        } else {
            ArrayList arrayList2 = this.V;
            if (arrayList2 != null) {
                n3c n3cVar = this.X;
                if (n3cVar == null && this.Y == null) {
                    z = false;
                } else {
                    z = true;
                }
                if (i3 == 2) {
                    if (z) {
                        gw0 gw0Var = (gw0) view;
                        if (n3cVar != null) {
                            str2 = n3cVar.text;
                        } else {
                            str2 = this.Y.text;
                        }
                        gw0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    l13 l13Var = (l13) view;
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
                    l13Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.u0));
                }
            } else if (i3 == 6) {
                se7 se7Var = (se7) view;
                int i5 = i2 + 2;
                if (i5 == 0) {
                    this.K = se7Var;
                } else {
                    this.L = se7Var;
                }
                TLRPC.Chat chat2 = this.p0;
                if (chat2 == null && (rx1Var = this.K0) != null) {
                    chat2 = rx1Var.e;
                }
                se7Var.a(i5, str3, chat2);
            } else if (i3 == 7) {
            } else {
                je7 je7Var = (je7) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        je7Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        je7Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.M;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        je7Var.setText((String) this.M.get(i2));
                    } else {
                        ArrayList arrayList5 = this.R;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            je7Var.setEmojiSuggestion((m57) this.R.get(i2));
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
                                ac acVar = je7Var.b;
                                TextView textView2 = je7Var.c;
                                je0 je0Var = je7Var.d;
                                je7Var.a();
                                vg0 vg0Var2 = je7Var.a;
                                if (user != null) {
                                    vg0Var2.setVisibility(0);
                                    je0Var.q(user);
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        vg0Var2.g(user, je0Var);
                                    } else {
                                        vg0Var2.setImageDrawable(je0Var);
                                    }
                                } else {
                                    vg0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    hr2 hr2Var = new hr2(2131231955, 0);
                                    hr2Var.a(ord.u6);
                                    hr2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    acVar.setText(spannableStringBuilder);
                                } else {
                                    acVar.setText(str4);
                                }
                                textView2.setText(p24.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                je7Var.setDivider(false);
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        l13 l13Var;
        int i2;
        int u0;
        krd krdVar = this.L0;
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
                                    frameLayout.w = krdVar;
                                    vg0 vg0Var = new vg0(context);
                                    frameLayout.a = vg0Var;
                                    vg0Var.setAspectFit(true);
                                    vg0Var.setLayerNum(1);
                                    frameLayout.addView(vg0Var, tzg.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    b29 b29Var = new b29(1, null, context);
                                    frameLayout.n = b29Var;
                                    b29Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
                                    b29Var.setImageReceiver(vg0Var.getImageReceiver());
                                    frameLayout.addView(b29Var, tzg.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View ga2Var = new ga2(context, (byte) 13);
                                    if (z) {
                                        u0 = ord.q1(0.15f, -1);
                                    } else {
                                        u0 = ord.u0(ord.U6, krdVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(u0);
                                    if (!z) {
                                        qsd.x(ga2Var, colorDrawable, ord.U6, krdVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    kr2 kr2Var = new kr2(colorDrawable, ord.X0(context, 2131231238, ord.u0(ord.V6, krdVar)), 0, 0);
                                    kr2Var.x = true;
                                    ga2Var.setBackground(kr2Var);
                                    textView = ga2Var;
                                }
                            } else {
                                l13Var = new se7(krdVar, context, z);
                            }
                        } else {
                            textView = new ki9(krdVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        qsd.X(textView2, ord.t6, krdVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    qsd.X(textView3, ord.of, null);
                    textView3.setTypeface(an.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (qo6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!qo6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, tzg.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                l13 l13Var2 = new l13(context);
                l13Var2.setDelegate(new ke7(this));
                l13Var = l13Var2;
            }
            textView = l13Var;
        } else {
            je7 je7Var = new je7(context, krdVar);
            je7Var.setIsDarkTheme(false);
            textView = je7Var;
        }
        return new pp9(textView);
    }
}
