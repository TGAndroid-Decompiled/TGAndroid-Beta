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
public final class b97 extends ai9 implements tw7 {
    public Location A0;
    public ArrayList B0;
    public HashMap C0;
    public kp6 E;
    public String E0;
    public x87 F;
    public int F0;
    public String G;
    public uy6 G0;
    public z87 H;
    public zv1 H0;
    public z87 I;
    public final k0c I0;
    public ArrayList J;
    public ArrayList K;
    public final xcd K0;
    public ArrayList L;
    public Object[] L0;
    public String M;
    public ArrayList N;
    public ArrayList O;
    public String[] P;
    public ArrayList Q;
    public ArrayList R;
    public ArrayList S;
    public long T;
    public TLRPC.TL_inlineBotSwitchPM U;
    public TLRPC.TL_inlineBotWebView V;
    public final g97 W;
    public kp6 X;
    public int Y;
    public int Z;
    public String a0;
    public boolean b0;
    public boolean c0;
    public int d0;
    public ArrayList e0;
    public final Context h;
    public int h0;
    public int j0;
    public int k0;
    public boolean l0;
    public TLRPC.Chat m0;
    public long n;
    public h34 o0;
    public boolean p0;
    public vn6 q0;
    public final long r;
    public String r0;
    public final boolean s;
    public String s0;
    public String t0;
    public int u0;
    public int v0;
    public TLRPC.ChatFull w;
    public boolean w0;
    public final m6a x;
    public TLRPC.User x0;
    public ArrayList y;
    public boolean y0;
    public u87 z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = znc.t0;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean i0 = true;
    public boolean n0 = false;
    public final ArrayList D0 = new ArrayList();
    public final t87 J0 = new t87(this, new s87(this));
    public boolean M0 = false;
    public int N0 = -1;

    public b97(Context context, long j, long j2, g97 g97Var, k0c k0cVar, boolean z) {
        this.I0 = k0cVar;
        this.h = context;
        this.W = g97Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        m6a m6aVar = new m6a(true);
        this.x = m6aVar;
        m6aVar.a = new pr4(this, (byte) 18);
        xcd xcdVar = (xcd) new tv0(xw7.f(this.f), this).b;
        xcdVar.b(xw7.Z0);
        xcdVar.b(xw7.z0);
        this.K0 = xcdVar;
        xcdVar.b(xw7.a2);
        xcdVar.b(xw7.b2);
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
    public final boolean D(cj9 cj9Var) {
        if ((this.x0 == null || this.i0) && this.B0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.C0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (znc.h(this.f).p() || !fc7.g4(document)) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new a97(str, document));
                this.C0.put(str2, document);
                h34 h34Var = this.o0;
                if (h34Var != null) {
                    h34Var.a();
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
                HashMap hashMap = this.C0;
                if ((hashMap == null || !hashMap.containsKey(str2)) && (znc.h(this.f).p() || !fc7.g4(document))) {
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
                    if (this.B0 == null) {
                        this.B0 = new ArrayList();
                        this.C0 = new HashMap();
                    }
                    this.B0.add(new a97(obj, document));
                    this.C0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        zv1 zv1Var = this.H0;
        if (zv1Var != null && zv1Var.getParentActivity() != null) {
            if (this.H0.getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                this.H0.getParentActivity().requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                return;
            }
            TLRPC.User user = this.x0;
            if (user != null && user.bot_inline_geo) {
                this.J0.n();
            }
        }
    }

    public final void H() {
        if (this.B0 == null) {
            return;
        }
        ArrayList arrayList = this.D0;
        arrayList.clear();
        int min = Math.min(6, this.B0.size());
        for (int i = 0; i < min; i++) {
            a97 a97Var = (a97) this.B0.get(i);
            TLRPC.PhotoSize y = uf4.y(a97Var.a.thumbs, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive)) {
                uf4.I(this.f);
                if (!uf4.M(y, "webp", true, true).exists()) {
                    arrayList.add(uf4.t("webp", y));
                    uf4.I(this.f).Y(gu5.c(y, a97Var.a), a97Var.b, "webp", 1, 1);
                }
            }
        }
        arrayList.isEmpty();
    }

    public final TLRPC.TL_inlineBotSwitchPM I() {
        TLRPC.User user = this.x0;
        if (user != null && user.id != this.T) {
            return null;
        }
        return this.U;
    }

    public final java.lang.Object J(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b97.J(int):java.lang.Object");
    }

    public final int K() {
        int i;
        int size;
        int size2;
        int i2 = 1;
        if (this.x0 != null && !this.i0) {
            return 1;
        }
        int i3 = 0;
        if (this.G != null) {
            i = 2;
        } else {
            i = 0;
        }
        ArrayList arrayList = this.B0;
        if (arrayList != null) {
            size2 = arrayList.size();
        } else {
            ArrayList arrayList2 = this.S;
            if (arrayList2 != null) {
                int size3 = arrayList2.size();
                if (this.U == null && this.V == null) {
                    i2 = 0;
                }
                return size3 + i2 + i;
            }
            ArrayList arrayList3 = this.y;
            if (arrayList3 != null) {
                size2 = arrayList3.size();
            } else {
                ArrayList arrayList4 = this.J;
                if (arrayList4 != null) {
                    size2 = arrayList4.size();
                } else if (this.K == null && this.N == null) {
                    ArrayList arrayList5 = this.O;
                    if (arrayList5 != null) {
                        size2 = arrayList5.size();
                    } else {
                        return i;
                    }
                } else {
                    ArrayList arrayList6 = this.N;
                    if (arrayList6 == null) {
                        size = 0;
                    } else {
                        size = arrayList6.size();
                    }
                    ArrayList arrayList7 = this.K;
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
        if (this.G != null) {
            if (i < 2) {
                return null;
            }
            i -= 2;
        }
        ArrayList arrayList = this.B0;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return null;
        }
        return ((a97) this.B0.get(i)).b;
    }

    public final int M(int i) {
        if (this.G != null) {
            if (i < 2) {
                return 0;
            }
            i -= 2;
        }
        if (this.S != null) {
            if (this.U != null || this.V != null) {
                return i - 1;
            }
            return i;
        }
        return i;
    }

    public final boolean N() {
        if (this.B0 != null) {
            return true;
        }
        return false;
    }

    public final void P() {
        t87 t87Var = this.J0;
        if (t87Var != null) {
            t87Var.o();
        }
        u87 u87Var = this.z0;
        if (u87Var != null) {
            bm.r(u87Var);
            this.z0 = null;
        }
        if (this.u0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.u0, true);
            this.u0 = 0;
        }
        if (this.v0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.v0, true);
            this.v0 = 0;
        }
        this.x0 = null;
        this.U = null;
        this.i0 = true;
        this.r0 = null;
        this.s0 = null;
        this.w0 = false;
        this.K0.a();
    }

    public final void Q() {
        TLRPC.User user = this.x0;
        if (user != null && user.bot_inline_geo) {
            Location location = new Location("network");
            this.A0 = location;
            location.setLatitude(-1000.0d);
            this.A0.setLongitude(-1000.0d);
            T(true, this.x0, this.s0, "");
        }
    }

    public final void R(TLRPC.User user) {
        b97 b97Var;
        zv1 zv1Var;
        TLRPC.Chat chat;
        this.u0 = 0;
        this.J0.o();
        g97 g97Var = this.W;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.x0 = user;
            long j = user.id;
            if (j != this.T) {
                this.U = null;
                this.T = j;
            }
            zv1 zv1Var2 = this.H0;
            if (zv1Var2 != null && (chat = zv1Var2.e) != null) {
                boolean t = bf2.t(chat);
                this.i0 = t;
                if (!t) {
                    f();
                    g97Var.a(true);
                    return;
                }
            }
            if (this.x0.bot_inline_geo) {
                SharedPreferences sharedPreferences = pk7.u1(this.f).Z3;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.x0.id, false) && (zv1Var = this.H0) != null && zv1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.x0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.H0.getParentActivity());
                    String M0 = wi6.M0(2131745007, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131745008, null);
                    boolean[] zArr = new boolean[1];
                    b97Var = this;
                    alertDialog$Builder.j(wi6.M0(2131747424, null), new tw2(b97Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), new yo6(b97Var, zArr, (byte) 10));
                    b97Var.H0.showDialog(deVar, new bg(b97Var, zArr, (byte) 11));
                } else {
                    b97Var = this;
                    b97Var.G();
                }
            } else {
                b97Var = this;
            }
        } else {
            b97Var = this;
            b97Var.x0 = null;
            b97Var.U = null;
            b97Var.i0 = true;
        }
        if (b97Var.x0 == null) {
            b97Var.w0 = true;
            b97Var.U = null;
            return;
        }
        if (g97Var != null) {
            g97Var.b(true);
        }
        b97Var.T(true, b97Var.x0, b97Var.s0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.x0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.s0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.x0;
            g97 g97Var = this.W;
            if (user2 != null) {
                if (!this.i0 && str != null && str2 != null) {
                    return;
                }
                g97Var.a(false);
            }
            u87 u87Var = this.z0;
            if (u87Var != null) {
                bm.r(u87Var);
                this.z0 = null;
            }
            if (TextUtils.isEmpty(str) || ((str3 = this.r0) != null && !str3.equals(str))) {
                if (this.u0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.u0, true);
                    this.u0 = 0;
                }
                if (this.v0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.v0, true);
                    this.v0 = 0;
                }
                this.x0 = null;
                this.U = null;
                this.i0 = true;
                this.r0 = null;
                this.s0 = null;
                this.J0.o();
                this.w0 = false;
                if (g97Var != null) {
                    g97Var.b(false);
                }
                if (str == null || str.length() == 0) {
                    return;
                }
            }
            if (str2 == null) {
                if (this.v0 != 0) {
                    ConnectionsManager.getInstance(this.f).cancelRequest(this.v0, true);
                    this.v0 = 0;
                }
                this.s0 = null;
                if (g97Var != null) {
                    g97Var.b(false);
                    return;
                }
                return;
            }
            if (g97Var != null) {
                if (this.x0 != null) {
                    g97Var.b(true);
                } else if (str.equals("gif")) {
                    this.r0 = "gif";
                    g97Var.b(false);
                }
            }
            pk7 u1 = pk7.u1(this.f);
            en7 a0 = en7.a0(this.f);
            this.s0 = str2;
            u87 u87Var2 = new u87(this, str2, str, u1, a0);
            this.z0 = u87Var2;
            bm.h3(u87Var2, 400L);
        }
    }

    public final void T(boolean z, TLRPC.User user, String str, String str2) {
        Object obj;
        Location location;
        if (this.v0 != 0) {
            ConnectionsManager.getInstance(this.f).cancelRequest(this.v0, true);
            this.v0 = 0;
        }
        if (this.i0 && this.d) {
            if (str != null && user != null) {
                if (!user.bot_inline_geo || this.A0 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.n);
                    sb.append("_");
                    sb.append(str);
                    vu8.A("_", str2, "_", sb);
                    sb.append(this.n);
                    sb.append("_");
                    sb.append(user.id);
                    sb.append("_");
                    if (user.bot_inline_geo && this.A0.getLatitude() != -1000.0d) {
                        obj = Double.valueOf(this.A0.getLongitude() + this.A0.getLatitude());
                    } else {
                        obj = "";
                    }
                    sb.append(obj);
                    String sb2 = sb.toString();
                    en7 a0 = en7.a0(this.f);
                    un6 un6Var = new un6(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.T) {
                        this.U = null;
                        this.T = j;
                    }
                    if (z) {
                        a0.N(sb2, un6Var);
                        return;
                    }
                    TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
                    tLMethod_messages_getInlineBotResults.bot = pk7.u1(this.f).s1(user);
                    tLMethod_messages_getInlineBotResults.query = str;
                    tLMethod_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.A0) != null && location.getLatitude() != -1000.0d) {
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tLMethod_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = bm.c0(this.A0.getLatitude());
                        tLMethod_messages_getInlineBotResults.geo_point._long = bm.c0(this.A0.getLongitude());
                    }
                    if (qi3.B(this.n)) {
                        tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tLMethod_messages_getInlineBotResults.peer = pk7.u1(this.f).l1(this.n);
                    }
                    this.v0 = ConnectionsManager.getInstance(this.f).sendRequest(tLMethod_messages_getInlineBotResults, un6Var, 2);
                    return;
                }
                return;
            }
            this.s0 = null;
            return;
        }
        g97 g97Var = this.W;
        if (g97Var != null) {
            g97Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r28, int r29, java.util.ArrayList r30, boolean r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b97.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        zv1 zv1Var;
        TLRPC.Chat chat;
        this.f = znc.t0;
        this.w = chatFull;
        if (!this.i0 && this.x0 != null && (zv1Var = this.H0) != null && (chat = zv1Var.e) != null) {
            boolean t = bf2.t(chat);
            this.i0 = t;
            if (t) {
                this.y = null;
                f();
                this.W.a(false);
                R(this.x0);
            }
        }
        String str = this.a0;
        if (str != null) {
            U(str, this.d0, this.e0, this.c0, this.b0);
        }
    }

    public final void W(kp6 kp6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || moc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.E = kp6Var;
        vn6 vn6Var = this.q0;
        if (vn6Var != null) {
            bm.r(vn6Var);
            this.q0 = null;
        }
        this.S = null;
        this.B0 = null;
        if (z) {
            f();
            this.W.a(!this.y.isEmpty());
        }
    }

    @Override
    public final int b() {
        int K = K();
        this.N0 = K;
        return K;
    }

    @Override
    public final int d(int i) {
        if (this.G != null) {
            if (i < 2) {
                return 6;
            }
            i -= 2;
        }
        if (this.B0 != null) {
            return 4;
        }
        if (this.x0 != null && !this.i0) {
            return 3;
        }
        if (this.S != null) {
            if (i == 0) {
                if (this.U != null || this.V != null) {
                    return 2;
                }
                return 1;
            }
            return 1;
        }
        ArrayList arrayList = this.N;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uy6 uy6Var;
        boolean z = false;
        if (i != xw7.a2 && i != xw7.b2) {
            if (i == xw7.Z0) {
                uy6 uy6Var2 = this.G0;
                if (uy6Var2 != null) {
                    bm.g3(uy6Var2);
                    this.G0 = null;
                    return;
                }
                return;
            } else if (i == xw7.z0 && ((Integer) objArr[0]).intValue() == 0 && (uy6Var = this.G0) != null) {
                bm.g3(uy6Var);
                this.G0 = null;
                return;
            } else {
                return;
            }
        }
        ArrayList arrayList = this.B0;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = this.D0;
            if (!arrayList2.isEmpty() && this.p0) {
                arrayList2.remove((String) objArr[0]);
                if (arrayList2.isEmpty()) {
                    if (K() > 0) {
                        z = true;
                    }
                    this.W.a(z);
                }
            }
        }
    }

    @Override
    public final void f() {
        boolean z;
        qz6 qz6Var;
        String str;
        String str2;
        int i = this.N0;
        g97 g97Var = this.W;
        int i2 = 0;
        if (i != -1 && this.L0 != null) {
            int K = K();
            this.N0 = K;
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
                    Object[] objArr2 = this.L0;
                    if (i2 < objArr2.length && i2 < K) {
                        Object obj = objArr2[i2];
                        Object obj2 = objArr[i2];
                        if (!(obj instanceof ac9)) {
                            if (obj != obj2 && ((!(obj instanceof a97) || !(obj2 instanceof a97) || ((a97) obj).a != ((a97) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof qz6) && (obj2 instanceof qz6) && (str = (qz6Var = (qz6) obj).b) != null) {
                                    qz6 qz6Var2 = (qz6) obj2;
                                    if (str.equals(qz6Var2.b) && (str2 = qz6Var.a) != null && str2.equals(qz6Var2.a)) {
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
            if (z && g97Var != null) {
                g97Var.c();
            }
            this.L0 = objArr;
            return;
        }
        if (g97Var != null) {
            this.N0 = K();
            g97Var.c();
        }
        super.f();
        int K2 = K();
        this.N0 = K2;
        this.L0 = new Object[K2];
        while (true) {
            Object[] objArr3 = this.L0;
            if (i2 < objArr3.length) {
                objArr3[i2] = J(i2);
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        int i2;
        String str;
        TLRPC.User user;
        Boolean bool;
        zv1 zv1Var;
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        float f;
        String str3 = this.G;
        if (str3 != null) {
            i2 = i - 2;
        } else {
            i2 = i;
        }
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        if (i3 == 4) {
            oeb oebVar = (oeb) view;
            if (i2 >= 0 && i2 < this.B0.size()) {
                a97 a97Var = (a97) this.B0.get(i2);
                TLRPC.Document document = a97Var.a;
                Object obj = a97Var.b;
                qv8 qv8Var = oebVar.n;
                mf0 mf0Var = oebVar.a;
                oebVar.c = obj;
                boolean g4 = fc7.g4(document);
                oebVar.s = g4;
                if (g4) {
                    qv8Var.setColor(p0c.v0(null, p0c.X5, false));
                    qv8Var.I = true;
                    qv8Var.J = false;
                    qv8Var.invalidate();
                }
                TLRPC.PhotoSize y = uf4.y(document.thumbs, 90, false, null, false);
                tsb f2 = os3.f(document, p0c.U6, 1.0f, oebVar.w);
                if (fc7.p(document)) {
                    if (f2 != null) {
                        mf0Var.o(gu5.b(document), "80_80", null, f2, oebVar.c);
                        f = 1.0f;
                    } else if (y != null) {
                        f = 1.0f;
                        mf0Var.j(gu5.b(document), "80_80", gu5.c(y, document), null, 0, oebVar.c);
                    } else {
                        f = 1.0f;
                        mf0Var.o(gu5.b(document), "80_80", null, null, oebVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (y != null) {
                            mf0Var.o(gu5.c(y, document), null, "webp", f2, oebVar.c);
                        } else {
                            mf0Var.o(gu5.b(document), null, "webp", f2, oebVar.c);
                        }
                    } else {
                        mf0Var.o(gu5.c(y, document), null, "webp", null, oebVar.c);
                    }
                }
                oebVar.b = document;
                Drawable background = oebVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    r1c.x(oebVar, background, p0c.nf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (oebVar.s) {
                    oebVar.r = true;
                } else {
                    oebVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qv8Var.getLayoutParams();
                if (!znc.h(znc.t0).p()) {
                    int M = bm.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    qv8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                } else {
                    int M2 = bm.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = bm.M(8.0f);
                    layoutParams.rightMargin = bm.M(8.0f);
                    qv8Var.setPadding(bm.M(f), bm.M(f), bm.M(f), bm.M(f));
                }
                qv8Var.setLocked(!znc.h(znc.t0).p());
                bm.X3(qv8Var, oebVar.r, 0.9f, true, false);
                oebVar.invalidate();
                oebVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.H0.e;
            if (chat != null) {
                if (!bf2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(wi6.M0(2131749233, null));
                } else if (bm.F1(chat.banned_rights)) {
                    textView.setText(wi6.M0(2131753952, null));
                } else {
                    textView.setText(wi6.a0("AttachInlineRestricted", null, 2131753953, wi6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            wb9 wb9Var = (wb9) view;
            ArrayList arrayList = this.N;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                wb9Var.a((ac9) this.N.get(i2), this.M, false);
            }
        } else {
            ArrayList arrayList2 = this.S;
            if (arrayList2 != null) {
                TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = this.U;
                if (tL_inlineBotSwitchPM == null && this.V == null) {
                    z = false;
                } else {
                    z = true;
                }
                if (i3 == 2) {
                    if (z) {
                        uu0 uu0Var = (uu0) view;
                        if (tL_inlineBotSwitchPM != null) {
                            str2 = tL_inlineBotSwitchPM.text;
                        } else {
                            str2 = this.V.text;
                        }
                        uu0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    jz2 jz2Var = (jz2) view;
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) this.S.get(i2);
                    TLRPC.User user2 = this.x0;
                    boolean z4 = this.y0;
                    if (i2 != this.S.size() - 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z && i2 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    jz2Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.r0));
                }
            } else if (i3 == 6) {
                z87 z87Var = (z87) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.H = z87Var;
                } else {
                    this.I = z87Var;
                }
                TLRPC.Chat chat2 = this.m0;
                if (chat2 == null && (zv1Var = this.H0) != null) {
                    chat2 = zv1Var.e;
                }
                z87Var.a(i4, str3, chat2);
            } else if (i3 == 7) {
            } else {
                q87 q87Var = (q87) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        q87Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        q87Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.J;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        q87Var.setText((String) this.J.get(i2));
                    } else {
                        ArrayList arrayList5 = this.O;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            q87Var.setEmojiSuggestion((qz6) this.O.get(i2));
                        } else {
                            ArrayList arrayList6 = this.K;
                            if (arrayList6 != null && i2 >= 0 && i2 < arrayList6.size()) {
                                ArrayList arrayList7 = this.L;
                                if (arrayList7 != null && i2 >= 0 && i2 < arrayList7.size()) {
                                    str = (String) this.L.get(i2);
                                } else {
                                    str = null;
                                }
                                ArrayList arrayList8 = this.Q;
                                if (arrayList8 != null && i2 >= 0 && i2 < arrayList8.size()) {
                                    user = (TLRPC.User) this.Q.get(i2);
                                } else {
                                    user = null;
                                }
                                ArrayList arrayList9 = this.R;
                                if (arrayList9 != null && i2 >= 0 && i2 < arrayList9.size()) {
                                    bool = (Boolean) this.R.get(i2);
                                } else {
                                    bool = null;
                                }
                                boolean booleanValue = bool.booleanValue();
                                String str4 = (String) this.K.get(i2);
                                ac acVar = q87Var.b;
                                TextView textView2 = q87Var.c;
                                ad0 ad0Var = q87Var.d;
                                q87Var.a();
                                mf0 mf0Var2 = q87Var.a;
                                if (user != null) {
                                    mf0Var2.setVisibility(0);
                                    ad0Var.q(user);
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        mf0Var2.g(user, ad0Var);
                                    } else {
                                        mf0Var2.setImageDrawable(ad0Var);
                                    }
                                } else {
                                    mf0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    gp2 gp2Var = new gp2(2131231954, 0);
                                    gp2Var.a(p0c.u6);
                                    gp2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    acVar.setText(spannableStringBuilder);
                                } else {
                                    acVar.setText(str4);
                                }
                                textView2.setText(sy3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                q87Var.setDivider(false);
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        jz2 jz2Var;
        int i2;
        int u0;
        k0c k0cVar = this.I0;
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
                                    frameLayout.w = k0cVar;
                                    mf0 mf0Var = new mf0(context);
                                    frameLayout.a = mf0Var;
                                    mf0Var.setAspectFit(true);
                                    mf0Var.setLayerNum(1);
                                    frameLayout.addView(mf0Var, o6f.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    qv8 qv8Var = new qv8(1, null, context);
                                    frameLayout.n = qv8Var;
                                    qv8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                                    qv8Var.setImageReceiver(mf0Var.getImageReceiver());
                                    frameLayout.addView(qv8Var, o6f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View i82Var = new i82(context, (byte) 13);
                                    if (z) {
                                        u0 = p0c.p1(0.15f, -1);
                                    } else {
                                        u0 = p0c.u0(p0c.U6, k0cVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(u0);
                                    if (!z) {
                                        r1c.x(i82Var, colorDrawable, p0c.U6, k0cVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    jp2 jp2Var = new jp2(colorDrawable, p0c.W0(context, 2131231237, p0c.u0(p0c.V6, k0cVar)), 0, 0);
                                    jp2Var.x = true;
                                    i82Var.setBackground(jp2Var);
                                    textView = i82Var;
                                }
                            } else {
                                jz2Var = new z87(k0cVar, context, z);
                            }
                        } else {
                            textView = new wb9(k0cVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        r1c.X(textView2, p0c.t6, k0cVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    r1c.X(textView3, p0c.of, null);
                    textView3.setTypeface(bm.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (wi6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!wi6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, o6f.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                jz2 jz2Var2 = new jz2(context);
                jz2Var2.setDelegate(new r87(this));
                jz2Var = jz2Var2;
            }
            textView = jz2Var;
        } else {
            q87 q87Var = new q87(context, k0cVar);
            q87Var.setIsDarkTheme(false);
            textView = q87Var;
        }
        return new cj9(textView);
    }
}
