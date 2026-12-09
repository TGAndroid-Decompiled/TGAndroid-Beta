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
public final class k77 extends gf9 implements zu7 {
    public Location A0;
    public ArrayList B0;
    public HashMap C0;
    public wn6 E;
    public String E0;
    public g77 F;
    public int F0;
    public String G;
    public fx6 G0;
    public i77 H;
    public kw1 H0;
    public i77 I;
    public final iwb I0;
    public ArrayList J;
    public ArrayList K;
    public final t7d K0;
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
    public final p77 W;
    public wn6 X;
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
    public t24 o0;
    public boolean p0;
    public fn6 q0;
    public final long r;
    public String r0;
    public final boolean s;
    public String s0;
    public String t0;
    public int u0;
    public int v0;
    public TLRPC.ChatFull w;
    public boolean w0;
    public final p3a x;
    public TLRPC.User x0;
    public ArrayList y;
    public boolean y0;
    public d77 z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = njc.t0;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean i0 = true;
    public boolean n0 = false;
    public final ArrayList D0 = new ArrayList();
    public final c77 J0 = new c77(this, new b77(this));
    public boolean M0 = false;
    public int N0 = -1;

    public k77(Context context, long j, long j2, p77 p77Var, iwb iwbVar, boolean z) {
        this.I0 = iwbVar;
        this.h = context;
        this.W = p77Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        p3a p3aVar = new p3a(true);
        this.x = p3aVar;
        p3aVar.a = new wr3(this, (byte) 21);
        t7d t7dVar = (t7d) new xv0(dv7.f(this.f), this).b;
        t7dVar.b(dv7.Z0);
        t7dVar.b(dv7.z0);
        this.K0 = t7dVar;
        t7dVar.b(dv7.a2);
        t7dVar.b(dv7.b2);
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
    public final boolean D(ig9 ig9Var) {
        if ((this.x0 == null || this.i0) && this.B0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.C0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (njc.h(this.f).p() || !pa7.X3(document)) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new j77(str, document));
                this.C0.put(str2, document);
                t24 t24Var = this.o0;
                if (t24Var != null) {
                    t24Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (njc.h(this.f).p() || !pa7.X3(document))) {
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
                    this.B0.add(new j77(obj, document));
                    this.C0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        kw1 kw1Var = this.H0;
        if (kw1Var != null && kw1Var.getParentActivity() != null) {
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
            j77 j77Var = (j77) this.B0.get(i);
            TLRPC.PhotoSize x = hf4.x(j77Var.a.thumbs, 90, false, null, false);
            if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
                hf4.H(this.f);
                if (!hf4.L(x, "webp", true, true).exists()) {
                    arrayList.add(hf4.s("webp", x));
                    hf4.H(this.f).X(ws5.c(x, j77Var.a), j77Var.b, "webp", 1, 1);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k77.J(int):java.lang.Object");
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
        return ((j77) this.B0.get(i)).b;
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
        c77 c77Var = this.J0;
        if (c77Var != null) {
            c77Var.o();
        }
        d77 d77Var = this.z0;
        if (d77Var != null) {
            bm.r(d77Var);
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
        k77 k77Var;
        kw1 kw1Var;
        TLRPC.Chat chat;
        this.u0 = 0;
        this.J0.o();
        p77 p77Var = this.W;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.x0 = user;
            long j = user.id;
            if (j != this.T) {
                this.U = null;
                this.T = j;
            }
            kw1 kw1Var2 = this.H0;
            if (kw1Var2 != null && (chat = kw1Var2.e) != null) {
                boolean t = we2.t(chat);
                this.i0 = t;
                if (!t) {
                    f();
                    p77Var.a(true);
                    return;
                }
            }
            if (this.x0.bot_inline_geo) {
                SharedPreferences sharedPreferences = xi7.s1(this.f).Z3;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.x0.id, false) && (kw1Var = this.H0) != null && kw1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.x0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.H0.getParentActivity());
                    String M0 = kh6.M0(2131745087, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = kh6.M0(2131745088, null);
                    boolean[] zArr = new boolean[1];
                    k77Var = this;
                    alertDialog$Builder.j(kh6.M0(2131747497, null), new lw2(k77Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), new ns6(k77Var, zArr, (byte) 8));
                    k77Var.H0.showDialog(deVar, new bg(k77Var, zArr, (byte) 11));
                } else {
                    k77Var = this;
                    k77Var.G();
                }
            } else {
                k77Var = this;
            }
        } else {
            k77Var = this;
            k77Var.x0 = null;
            k77Var.U = null;
            k77Var.i0 = true;
        }
        if (k77Var.x0 == null) {
            k77Var.w0 = true;
            k77Var.U = null;
            return;
        }
        if (p77Var != null) {
            p77Var.b(true);
        }
        k77Var.T(true, k77Var.x0, k77Var.s0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.x0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.s0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.x0;
            p77 p77Var = this.W;
            if (user2 != null) {
                if (!this.i0 && str != null && str2 != null) {
                    return;
                }
                p77Var.a(false);
            }
            d77 d77Var = this.z0;
            if (d77Var != null) {
                bm.r(d77Var);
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
                if (p77Var != null) {
                    p77Var.b(false);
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
                if (p77Var != null) {
                    p77Var.b(false);
                    return;
                }
                return;
            }
            if (p77Var != null) {
                if (this.x0 != null) {
                    p77Var.b(true);
                } else if (str.equals("gif")) {
                    this.r0 = "gif";
                    p77Var.b(false);
                }
            }
            xi7 s1 = xi7.s1(this.f);
            ml7 a0 = ml7.a0(this.f);
            this.s0 = str2;
            d77 d77Var2 = new d77(this, str2, str, s1, a0);
            this.z0 = d77Var2;
            bm.g3(d77Var2, 400L);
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
                    js8.z("_", str2, "_", sb);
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
                    ml7 a0 = ml7.a0(this.f);
                    a77 a77Var = new a77(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.T) {
                        this.U = null;
                        this.T = j;
                    }
                    if (z) {
                        a0.N(sb2, a77Var);
                        return;
                    }
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = xi7.s1(this.f).q1(user);
                    tL_messages_getInlineBotResults.query = str;
                    tL_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.A0) != null && location.getLatitude() != -1000.0d) {
                        tL_messages_getInlineBotResults.flags |= 1;
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = bm.c0(this.A0.getLatitude());
                        tL_messages_getInlineBotResults.geo_point._long = bm.c0(this.A0.getLongitude());
                    }
                    if (gi3.B(this.n)) {
                        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tL_messages_getInlineBotResults.peer = xi7.s1(this.f).j1(this.n);
                    }
                    this.v0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getInlineBotResults, a77Var, 2);
                    return;
                }
                return;
            }
            this.s0 = null;
            return;
        }
        p77 p77Var = this.W;
        if (p77Var != null) {
            p77Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r29, int r30, java.util.ArrayList r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k77.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        kw1 kw1Var;
        TLRPC.Chat chat;
        this.f = njc.t0;
        this.w = chatFull;
        if (!this.i0 && this.x0 != null && (kw1Var = this.H0) != null && (chat = kw1Var.e) != null) {
            boolean t = we2.t(chat);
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

    public final void W(wn6 wn6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || bkc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.E = wn6Var;
        fn6 fn6Var = this.q0;
        if (fn6Var != null) {
            bm.r(fn6Var);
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
        fx6 fx6Var;
        boolean z = false;
        if (i != dv7.a2 && i != dv7.b2) {
            if (i == dv7.Z0) {
                fx6 fx6Var2 = this.G0;
                if (fx6Var2 != null) {
                    bm.f3(fx6Var2);
                    this.G0 = null;
                    return;
                }
                return;
            } else if (i == dv7.z0 && ((Integer) objArr[0]).intValue() == 0 && (fx6Var = this.G0) != null) {
                bm.f3(fx6Var);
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
        zx6 zx6Var;
        String str;
        String str2;
        int i = this.N0;
        p77 p77Var = this.W;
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
                        if (!(obj instanceof h99)) {
                            if (obj != obj2 && ((!(obj instanceof j77) || !(obj2 instanceof j77) || ((j77) obj).a != ((j77) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof zx6) && (obj2 instanceof zx6) && (str = (zx6Var = (zx6) obj).b) != null) {
                                    zx6 zx6Var2 = (zx6) obj2;
                                    if (str.equals(zx6Var2.b) && (str2 = zx6Var.a) != null && str2.equals(zx6Var2.a)) {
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
            if (z && p77Var != null) {
                p77Var.c();
            }
            this.L0 = objArr;
            return;
        }
        if (p77Var != null) {
            this.N0 = K();
            p77Var.c();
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
    public final void t(ig9 ig9Var, int i) {
        int i2;
        String str;
        TLRPC.User user;
        Boolean bool;
        kw1 kw1Var;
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
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        if (i3 == 4) {
            fbb fbbVar = (fbb) view;
            if (i2 >= 0 && i2 < this.B0.size()) {
                j77 j77Var = (j77) this.B0.get(i2);
                TLRPC.Document document = j77Var.a;
                Object obj = j77Var.b;
                dt8 dt8Var = fbbVar.n;
                lf0 lf0Var = fbbVar.a;
                fbbVar.c = obj;
                boolean X3 = pa7.X3(document);
                fbbVar.s = X3;
                if (X3) {
                    dt8Var.setColor(nwb.x0(null, nwb.d6, false));
                    dt8Var.I = true;
                    dt8Var.J = false;
                    dt8Var.invalidate();
                }
                TLRPC.PhotoSize x = hf4.x(document.thumbs, 90, false, null, false);
                tob f2 = vr3.f(document, nwb.a7, 1.0f, fbbVar.w);
                if (pa7.p(document)) {
                    if (f2 != null) {
                        lf0Var.o(ws5.b(document), "80_80", null, f2, fbbVar.c);
                        f = 1.0f;
                    } else if (x != null) {
                        f = 1.0f;
                        lf0Var.j(ws5.b(document), "80_80", ws5.c(x, document), null, 0, fbbVar.c);
                    } else {
                        f = 1.0f;
                        lf0Var.o(ws5.b(document), "80_80", null, null, fbbVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (x != null) {
                            lf0Var.o(ws5.c(x, document), null, "webp", f2, fbbVar.c);
                        } else {
                            lf0Var.o(ws5.b(document), null, "webp", f2, fbbVar.c);
                        }
                    } else {
                        lf0Var.o(ws5.c(x, document), null, "webp", null, fbbVar.c);
                    }
                }
                fbbVar.b = document;
                Drawable background = fbbVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    lxb.x(fbbVar, background, nwb.tf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (fbbVar.s) {
                    fbbVar.r = true;
                } else {
                    fbbVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dt8Var.getLayoutParams();
                if (!njc.h(njc.t0).p()) {
                    int M = bm.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    dt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                } else {
                    int M2 = bm.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = bm.M(8.0f);
                    layoutParams.rightMargin = bm.M(8.0f);
                    dt8Var.setPadding(bm.M(f), bm.M(f), bm.M(f), bm.M(f));
                }
                dt8Var.setLocked(!njc.h(njc.t0).p());
                bm.W3(dt8Var, fbbVar.r, 0.9f, true, false);
                fbbVar.invalidate();
                fbbVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.H0.e;
            if (chat != null) {
                if (!we2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(kh6.M0(2131749299, null));
                } else if (bm.E1(chat.banned_rights)) {
                    textView.setText(kh6.M0(2131753952, null));
                } else {
                    textView.setText(kh6.a0("AttachInlineRestricted", null, 2131753953, kh6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            d99 d99Var = (d99) view;
            ArrayList arrayList = this.N;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                d99Var.a((h99) this.N.get(i2), this.M, false);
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
                        yu0 yu0Var = (yu0) view;
                        if (tL_inlineBotSwitchPM != null) {
                            str2 = tL_inlineBotSwitchPM.text;
                        } else {
                            str2 = this.V.text;
                        }
                        yu0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    cz2 cz2Var = (cz2) view;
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
                    cz2Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.r0));
                }
            } else if (i3 == 6) {
                i77 i77Var = (i77) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.H = i77Var;
                } else {
                    this.I = i77Var;
                }
                TLRPC.Chat chat2 = this.m0;
                if (chat2 == null && (kw1Var = this.H0) != null) {
                    chat2 = kw1Var.e;
                }
                i77Var.a(i4, str3, chat2);
            } else if (i3 == 7) {
            } else {
                y67 y67Var = (y67) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        y67Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        y67Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.J;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        y67Var.setText((String) this.J.get(i2));
                    } else {
                        ArrayList arrayList5 = this.O;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            y67Var.setEmojiSuggestion((zx6) this.O.get(i2));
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
                                ac acVar = y67Var.b;
                                TextView textView2 = y67Var.c;
                                zc0 zc0Var = y67Var.d;
                                y67Var.a();
                                lf0 lf0Var2 = y67Var.a;
                                if (user != null) {
                                    lf0Var2.setVisibility(0);
                                    zc0Var.q(user);
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        lf0Var2.g(user, zc0Var);
                                    } else {
                                        lf0Var2.setImageDrawable(zc0Var);
                                    }
                                } else {
                                    lf0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    wo2 wo2Var = new wo2(2131231950, 0);
                                    wo2Var.a(nwb.A6);
                                    wo2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    acVar.setText(spannableStringBuilder);
                                } else {
                                    acVar.setText(str4);
                                }
                                textView2.setText(dy3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                y67Var.setDivider(false);
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        cz2 cz2Var;
        int i2;
        int w0;
        iwb iwbVar = this.I0;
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
                                    frameLayout.w = iwbVar;
                                    lf0 lf0Var = new lf0(context);
                                    frameLayout.a = lf0Var;
                                    lf0Var.setAspectFit(true);
                                    lf0Var.setLayerNum(1);
                                    frameLayout.addView(lf0Var, k1f.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    dt8 dt8Var = new dt8(1, null, context);
                                    frameLayout.n = dt8Var;
                                    dt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                                    dt8Var.setImageReceiver(lf0Var.getImageReceiver());
                                    frameLayout.addView(dt8Var, k1f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View q82Var = new q82(context, (byte) 13);
                                    if (z) {
                                        w0 = nwb.r1(0.15f, -1);
                                    } else {
                                        w0 = nwb.w0(nwb.a7, iwbVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(w0);
                                    if (!z) {
                                        lxb.x(q82Var, colorDrawable, nwb.a7, iwbVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    zo2 zo2Var = new zo2(colorDrawable, nwb.W0(context, 2131231235, nwb.w0(nwb.b7, iwbVar)), 0, 0);
                                    zo2Var.x = true;
                                    q82Var.setBackground(zo2Var);
                                    textView = q82Var;
                                }
                            } else {
                                cz2Var = new i77(iwbVar, context, z);
                            }
                        } else {
                            textView = new d99(iwbVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        lxb.X(textView2, nwb.z6, iwbVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    lxb.X(textView3, nwb.uf, null);
                    textView3.setTypeface(bm.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (kh6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!kh6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, k1f.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                cz2 cz2Var2 = new cz2(context);
                cz2Var2.setDelegate(new z67(this));
                cz2Var = cz2Var2;
            }
            textView = cz2Var;
        } else {
            y67 y67Var = new y67(context, iwbVar);
            y67Var.setIsDarkTheme(false);
            textView = y67Var;
        }
        return new ig9(textView);
    }
}
