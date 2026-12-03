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
public final class o57 extends kc9 implements zr7 {
    public Location A0;
    public ArrayList B0;
    public HashMap C0;
    public zl6 E;
    public String E0;
    public k57 F;
    public int F0;
    public String G;
    public iv6 G0;
    public m57 H;
    public bw1 H0;
    public m57 I;
    public final rtb I0;
    public ArrayList J;
    public ArrayList K;
    public final gea K0;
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
    public final t57 W;
    public zl6 X;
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
    public k24 o0;
    public boolean p0;
    public il6 q0;
    public final long r;
    public String r0;
    public final boolean s;
    public String s0;
    public String t0;
    public int u0;
    public int v0;
    public TLRPC.ChatFull w;
    public boolean w0;
    public final b1a x;
    public TLRPC.User x0;
    public ArrayList y;
    public boolean y0;
    public h57 z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = xgc.t0;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean i0 = true;
    public boolean n0 = false;
    public final ArrayList D0 = new ArrayList();
    public final g57 J0 = new g57(this, new f57(this));
    public boolean M0 = false;
    public int N0 = -1;

    public o57(Context context, long j, long j2, t57 t57Var, rtb rtbVar, boolean z) {
        this.I0 = rtbVar;
        this.h = context;
        this.W = t57Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        b1a b1aVar = new b1a(true);
        this.x = b1aVar;
        b1aVar.a = new bo4(this, (byte) 18);
        gea geaVar = (gea) new mv0(ds7.f(this.f), this).b;
        geaVar.b(ds7.X0);
        geaVar.b(ds7.x0);
        this.K0 = geaVar;
        geaVar.b(ds7.Y1);
        geaVar.b(ds7.Z1);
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
    public final boolean D(od9 od9Var) {
        if ((this.x0 == null || this.i0) && this.B0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.C0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (xgc.h(this.f).p() || !s87.W3(document)) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new n57(str, document));
                this.C0.put(str2, document);
                k24 k24Var = this.o0;
                if (k24Var != null) {
                    k24Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (xgc.h(this.f).p() || !s87.W3(document))) {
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
                    this.B0.add(new n57(obj, document));
                    this.C0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        bw1 bw1Var = this.H0;
        if (bw1Var != null && bw1Var.getParentActivity() != null) {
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
            n57 n57Var = (n57) this.B0.get(i);
            TLRPC.PhotoSize x = pe4.x(n57Var.a.thumbs, 90, false, null, false);
            if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
                pe4.H(this.f);
                if (!pe4.L(x, "webp", true, true).exists()) {
                    arrayList.add(pe4.s("webp", x));
                    pe4.H(this.f).X(cr5.c(x, n57Var.a), n57Var.b, "webp", 1, 1);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o57.J(int):java.lang.Object");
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
        return ((n57) this.B0.get(i)).b;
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
        g57 g57Var = this.J0;
        if (g57Var != null) {
            g57Var.o();
        }
        h57 h57Var = this.z0;
        if (h57Var != null) {
            ol.r(h57Var);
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
        o57 o57Var;
        bw1 bw1Var;
        TLRPC.Chat chat;
        this.u0 = 0;
        this.J0.o();
        t57 t57Var = this.W;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.x0 = user;
            long j = user.id;
            if (j != this.T) {
                this.U = null;
                this.T = j;
            }
            bw1 bw1Var2 = this.H0;
            if (bw1Var2 != null && (chat = bw1Var2.e) != null) {
                boolean t = ne2.t(chat);
                this.i0 = t;
                if (!t) {
                    f();
                    t57Var.a(true);
                    return;
                }
            }
            if (this.x0.bot_inline_geo) {
                SharedPreferences sharedPreferences = yg7.s1(this.f).X3;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.x0.id, false) && (bw1Var = this.H0) != null && bw1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.x0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.H0.getParentActivity());
                    String M0 = of6.M0(2131745138, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = of6.M0(2131745139, null);
                    boolean[] zArr = new boolean[1];
                    o57Var = this;
                    alertDialog$Builder.j(of6.M0(2131747545, null), new bw2(o57Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(of6.M0(2131752562, null), new pq6(o57Var, zArr, (byte) 8));
                    o57Var.H0.showDialog(pdVar, new of(o57Var, zArr, (byte) 11));
                } else {
                    o57Var = this;
                    o57Var.G();
                }
            } else {
                o57Var = this;
            }
        } else {
            o57Var = this;
            o57Var.x0 = null;
            o57Var.U = null;
            o57Var.i0 = true;
        }
        if (o57Var.x0 == null) {
            o57Var.w0 = true;
            o57Var.U = null;
            return;
        }
        if (t57Var != null) {
            t57Var.b(true);
        }
        o57Var.T(true, o57Var.x0, o57Var.s0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.x0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.s0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.x0;
            t57 t57Var = this.W;
            if (user2 != null) {
                if (!this.i0 && str != null && str2 != null) {
                    return;
                }
                t57Var.a(false);
            }
            h57 h57Var = this.z0;
            if (h57Var != null) {
                ol.r(h57Var);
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
                if (t57Var != null) {
                    t57Var.b(false);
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
                if (t57Var != null) {
                    t57Var.b(false);
                    return;
                }
                return;
            }
            if (t57Var != null) {
                if (this.x0 != null) {
                    t57Var.b(true);
                } else if (str.equals("gif")) {
                    this.r0 = "gif";
                    t57Var.b(false);
                }
            }
            yg7 s1 = yg7.s1(this.f);
            oj7 a0 = oj7.a0(this.f);
            this.s0 = str2;
            h57 h57Var2 = new h57(this, str2, str, s1, a0);
            this.z0 = h57Var2;
            ol.e3(h57Var2, 400L);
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
                    np8.z("_", str2, "_", sb);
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
                    oj7 a0 = oj7.a0(this.f);
                    e57 e57Var = new e57(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.T) {
                        this.U = null;
                        this.T = j;
                    }
                    if (z) {
                        a0.N(sb2, e57Var);
                        return;
                    }
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = yg7.s1(this.f).q1(user);
                    tL_messages_getInlineBotResults.query = str;
                    tL_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.A0) != null && location.getLatitude() != -1000.0d) {
                        tL_messages_getInlineBotResults.flags |= 1;
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = ol.c0(this.A0.getLatitude());
                        tL_messages_getInlineBotResults.geo_point._long = ol.c0(this.A0.getLongitude());
                    }
                    if (uh3.B(this.n)) {
                        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tL_messages_getInlineBotResults.peer = yg7.s1(this.f).j1(this.n);
                    }
                    this.v0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getInlineBotResults, e57Var, 2);
                    return;
                }
                return;
            }
            this.s0 = null;
            return;
        }
        t57 t57Var = this.W;
        if (t57Var != null) {
            t57Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r27, int r28, java.util.ArrayList r29, boolean r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o57.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        bw1 bw1Var;
        TLRPC.Chat chat;
        this.f = xgc.t0;
        this.w = chatFull;
        if (!this.i0 && this.x0 != null && (bw1Var = this.H0) != null && (chat = bw1Var.e) != null) {
            boolean t = ne2.t(chat);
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

    public final void W(zl6 zl6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || lhc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.E = zl6Var;
        il6 il6Var = this.q0;
        if (il6Var != null) {
            ol.r(il6Var);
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
        iv6 iv6Var;
        boolean z = false;
        if (i != ds7.Y1 && i != ds7.Z1) {
            if (i == ds7.X0) {
                iv6 iv6Var2 = this.G0;
                if (iv6Var2 != null) {
                    ol.d3(iv6Var2);
                    this.G0 = null;
                    return;
                }
                return;
            } else if (i == ds7.x0 && ((Integer) objArr[0]).intValue() == 0 && (iv6Var = this.G0) != null) {
                ol.d3(iv6Var);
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
        cw6 cw6Var;
        String str;
        String str2;
        int i = this.N0;
        t57 t57Var = this.W;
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
                        if (!(obj instanceof j69)) {
                            if (obj != obj2 && ((!(obj instanceof n57) || !(obj2 instanceof n57) || ((n57) obj).a != ((n57) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof cw6) && (obj2 instanceof cw6) && (str = (cw6Var = (cw6) obj).b) != null) {
                                    cw6 cw6Var2 = (cw6) obj2;
                                    if (str.equals(cw6Var2.b) && (str2 = cw6Var.a) != null && str2.equals(cw6Var2.a)) {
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
            if (z && t57Var != null) {
                t57Var.c();
            }
            this.L0 = objArr;
            return;
        }
        if (t57Var != null) {
            this.N0 = K();
            t57Var.c();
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
    public final void t(od9 od9Var, int i) {
        int i2;
        String str;
        TLRPC.User user;
        Boolean bool;
        bw1 bw1Var;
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
        int i3 = od9Var.f;
        View view = od9Var.a;
        if (i3 == 4) {
            n8b n8bVar = (n8b) view;
            if (i2 >= 0 && i2 < this.B0.size()) {
                n57 n57Var = (n57) this.B0.get(i2);
                TLRPC.Document document = n57Var.a;
                Object obj = n57Var.b;
                hq8 hq8Var = n8bVar.n;
                af0 af0Var = n8bVar.a;
                n8bVar.c = obj;
                boolean W3 = s87.W3(document);
                n8bVar.s = W3;
                if (W3) {
                    hq8Var.setColor(wtb.w0(null, wtb.d6, false));
                    hq8Var.I = true;
                    hq8Var.J = false;
                    hq8Var.invalidate();
                }
                TLRPC.PhotoSize x = pe4.x(document.thumbs, 90, false, null, false);
                bmb f2 = mr3.f(document, wtb.a7, 1.0f, n8bVar.w);
                if (s87.p(document)) {
                    if (f2 != null) {
                        af0Var.o(cr5.b(document), "80_80", null, f2, n8bVar.c);
                        f = 1.0f;
                    } else if (x != null) {
                        f = 1.0f;
                        af0Var.j(cr5.b(document), "80_80", cr5.c(x, document), null, 0, n8bVar.c);
                    } else {
                        f = 1.0f;
                        af0Var.o(cr5.b(document), "80_80", null, null, n8bVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (x != null) {
                            af0Var.o(cr5.c(x, document), null, "webp", f2, n8bVar.c);
                        } else {
                            af0Var.o(cr5.b(document), null, "webp", f2, n8bVar.c);
                        }
                    } else {
                        af0Var.o(cr5.c(x, document), null, "webp", null, n8bVar.c);
                    }
                }
                n8bVar.b = document;
                Drawable background = n8bVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    uub.x(n8bVar, background, wtb.tf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (n8bVar.s) {
                    n8bVar.r = true;
                } else {
                    n8bVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hq8Var.getLayoutParams();
                if (!xgc.h(xgc.t0).p()) {
                    int M = ol.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    hq8Var.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
                } else {
                    int M2 = ol.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = ol.M(8.0f);
                    layoutParams.rightMargin = ol.M(8.0f);
                    hq8Var.setPadding(ol.M(f), ol.M(f), ol.M(f), ol.M(f));
                }
                hq8Var.setLocked(!xgc.h(xgc.t0).p());
                ol.U3(hq8Var, n8bVar.r, 0.9f, true, false);
                n8bVar.invalidate();
                n8bVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.H0.e;
            if (chat != null) {
                if (!ne2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(of6.M0(2131749307, null));
                } else if (ol.C1(chat.banned_rights)) {
                    textView.setText(of6.M0(2131753952, null));
                } else {
                    textView.setText(of6.a0("AttachInlineRestricted", null, 2131753953, of6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            f69 f69Var = (f69) view;
            ArrayList arrayList = this.N;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                f69Var.a((j69) this.N.get(i2), this.M, false);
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
                        nu0 nu0Var = (nu0) view;
                        if (tL_inlineBotSwitchPM != null) {
                            str2 = tL_inlineBotSwitchPM.text;
                        } else {
                            str2 = this.V.text;
                        }
                        nu0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    sy2 sy2Var = (sy2) view;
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
                    sy2Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.r0));
                }
            } else if (i3 == 6) {
                m57 m57Var = (m57) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.H = m57Var;
                } else {
                    this.I = m57Var;
                }
                TLRPC.Chat chat2 = this.m0;
                if (chat2 == null && (bw1Var = this.H0) != null) {
                    chat2 = bw1Var.e;
                }
                m57Var.a(i4, str3, chat2);
            } else if (i3 == 7) {
            } else {
                c57 c57Var = (c57) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        c57Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        c57Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.J;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        c57Var.setText((String) this.J.get(i2));
                    } else {
                        ArrayList arrayList5 = this.O;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            c57Var.setEmojiSuggestion((cw6) this.O.get(i2));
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
                                xb xbVar = c57Var.b;
                                TextView textView2 = c57Var.c;
                                oc0 oc0Var = c57Var.d;
                                c57Var.a();
                                af0 af0Var2 = c57Var.a;
                                if (user != null) {
                                    af0Var2.setVisibility(0);
                                    oc0Var.q(user);
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        af0Var2.g(user, oc0Var);
                                    } else {
                                        af0Var2.setImageDrawable(oc0Var);
                                    }
                                } else {
                                    af0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    mo2 mo2Var = new mo2(2131231949, 0);
                                    mo2Var.a(wtb.A6);
                                    mo2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(mo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    xbVar.setText(spannableStringBuilder);
                                } else {
                                    xbVar.setText(str4);
                                }
                                textView2.setText(sx3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                c57Var.setDivider(false);
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        sy2 sy2Var;
        int i2;
        int v0;
        rtb rtbVar = this.I0;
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
                                    frameLayout.w = rtbVar;
                                    af0 af0Var = new af0(context);
                                    frameLayout.a = af0Var;
                                    af0Var.setAspectFit(true);
                                    af0Var.setLayerNum(1);
                                    frameLayout.addView(af0Var, sye.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    hq8 hq8Var = new hq8(1, null, context);
                                    frameLayout.n = hq8Var;
                                    hq8Var.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
                                    hq8Var.setImageReceiver(af0Var.getImageReceiver());
                                    frameLayout.addView(hq8Var, sye.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View h82Var = new h82(context, (byte) 13);
                                    if (z) {
                                        v0 = wtb.p1(0.15f, -1);
                                    } else {
                                        v0 = wtb.v0(wtb.a7, rtbVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(v0);
                                    if (!z) {
                                        uub.x(h82Var, colorDrawable, wtb.a7, rtbVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    po2 po2Var = new po2(colorDrawable, wtb.V0(context, 2131231235, wtb.v0(wtb.b7, rtbVar)), 0, 0);
                                    po2Var.x = true;
                                    h82Var.setBackground(po2Var);
                                    textView = h82Var;
                                }
                            } else {
                                sy2Var = new m57(rtbVar, context, z);
                            }
                        } else {
                            textView = new f69(rtbVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        uub.X(textView2, wtb.z6, rtbVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    uub.X(textView3, wtb.uf, null);
                    textView3.setTypeface(ol.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (of6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!of6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, sye.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                sy2 sy2Var2 = new sy2(context);
                sy2Var2.setDelegate(new d57(this));
                sy2Var = sy2Var2;
            }
            textView = sy2Var;
        } else {
            c57 c57Var = new c57(context, rtbVar);
            c57Var.setIsDarkTheme(false);
            textView = c57Var;
        }
        return new od9(textView);
    }
}
