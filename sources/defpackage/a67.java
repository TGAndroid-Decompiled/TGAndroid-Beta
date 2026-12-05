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
public final class a67 extends sd9 implements nt7 {
    public Location A0;
    public ArrayList B0;
    public HashMap C0;
    public lm6 E;
    public String E0;
    public w57 F;
    public int F0;
    public String G;
    public uv6 G0;
    public y57 H;
    public bw1 H0;
    public y57 I;
    public final hvb I0;
    public ArrayList J;
    public ArrayList K;
    public final ofa K0;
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
    public final f67 W;
    public lm6 X;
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
    public l24 o0;
    public boolean p0;
    public ll6 q0;
    public final long r;
    public String r0;
    public final boolean s;
    public String s0;
    public String t0;
    public int u0;
    public int v0;
    public TLRPC.ChatFull w;
    public boolean w0;
    public final j2a x;
    public TLRPC.User x0;
    public ArrayList y;
    public boolean y0;
    public t57 z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = nic.t0;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean i0 = true;
    public boolean n0 = false;
    public final ArrayList D0 = new ArrayList();
    public final s57 J0 = new s57(this, new r57(this));
    public boolean M0 = false;
    public int N0 = -1;

    public a67(Context context, long j, long j2, f67 f67Var, hvb hvbVar, boolean z) {
        this.I0 = hvbVar;
        this.h = context;
        this.W = f67Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        j2a j2aVar = new j2a(true);
        this.x = j2aVar;
        j2aVar.a = new yi4(this, (byte) 20);
        ofa ofaVar = (ofa) new nv0(rt7.f(this.f), this).b;
        ofaVar.b(rt7.Z0);
        ofaVar.b(rt7.z0);
        this.K0 = ofaVar;
        ofaVar.b(rt7.a2);
        ofaVar.b(rt7.b2);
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
    public final boolean D(ue9 ue9Var) {
        if ((this.x0 == null || this.i0) && this.B0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.C0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (nic.h(this.f).p() || !e97.X3(document)) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new z57(str, document));
                this.C0.put(str2, document);
                l24 l24Var = this.o0;
                if (l24Var != null) {
                    l24Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (nic.h(this.f).p() || !e97.X3(document))) {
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
                    this.B0.add(new z57(obj, document));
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
            z57 z57Var = (z57) this.B0.get(i);
            TLRPC.PhotoSize x = ze4.x(z57Var.a.thumbs, 90, false, null, false);
            if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
                ze4.H(this.f);
                if (!ze4.L(x, "webp", true, true).exists()) {
                    arrayList.add(ze4.s("webp", x));
                    ze4.H(this.f).X(lr5.c(x, z57Var.a), z57Var.b, "webp", 1, 1);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a67.J(int):java.lang.Object");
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
        return ((z57) this.B0.get(i)).b;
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
        s57 s57Var = this.J0;
        if (s57Var != null) {
            s57Var.o();
        }
        t57 t57Var = this.z0;
        if (t57Var != null) {
            pl.r(t57Var);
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
        a67 a67Var;
        bw1 bw1Var;
        TLRPC.Chat chat;
        this.u0 = 0;
        this.J0.o();
        f67 f67Var = this.W;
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
                    f67Var.a(true);
                    return;
                }
            }
            if (this.x0.bot_inline_geo) {
                SharedPreferences sharedPreferences = kh7.s1(this.f).Z3;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.x0.id, false) && (bw1Var = this.H0) != null && bw1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.x0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.H0.getParentActivity());
                    String M0 = ag6.M0(2131745095, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = ag6.M0(2131745096, null);
                    boolean[] zArr = new boolean[1];
                    a67Var = this;
                    alertDialog$Builder.j(ag6.M0(2131747505, null), new bw2(a67Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), new cr6(a67Var, zArr, (byte) 8));
                    a67Var.H0.showDialog(qdVar, new pf(a67Var, zArr, (byte) 11));
                } else {
                    a67Var = this;
                    a67Var.G();
                }
            } else {
                a67Var = this;
            }
        } else {
            a67Var = this;
            a67Var.x0 = null;
            a67Var.U = null;
            a67Var.i0 = true;
        }
        if (a67Var.x0 == null) {
            a67Var.w0 = true;
            a67Var.U = null;
            return;
        }
        if (f67Var != null) {
            f67Var.b(true);
        }
        a67Var.T(true, a67Var.x0, a67Var.s0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.x0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.s0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.x0;
            f67 f67Var = this.W;
            if (user2 != null) {
                if (!this.i0 && str != null && str2 != null) {
                    return;
                }
                f67Var.a(false);
            }
            t57 t57Var = this.z0;
            if (t57Var != null) {
                pl.r(t57Var);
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
                if (f67Var != null) {
                    f67Var.b(false);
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
                if (f67Var != null) {
                    f67Var.b(false);
                    return;
                }
                return;
            }
            if (f67Var != null) {
                if (this.x0 != null) {
                    f67Var.b(true);
                } else if (str.equals("gif")) {
                    this.r0 = "gif";
                    f67Var.b(false);
                }
            }
            kh7 s1 = kh7.s1(this.f);
            ak7 a0 = ak7.a0(this.f);
            this.s0 = str2;
            t57 t57Var2 = new t57(this, str2, str, s1, a0);
            this.z0 = t57Var2;
            pl.f3(t57Var2, 400L);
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
                    xq8.z("_", str2, "_", sb);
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
                    ak7 a0 = ak7.a0(this.f);
                    q57 q57Var = new q57(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.T) {
                        this.U = null;
                        this.T = j;
                    }
                    if (z) {
                        a0.N(sb2, q57Var);
                        return;
                    }
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = kh7.s1(this.f).q1(user);
                    tL_messages_getInlineBotResults.query = str;
                    tL_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.A0) != null && location.getLatitude() != -1000.0d) {
                        tL_messages_getInlineBotResults.flags |= 1;
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = pl.c0(this.A0.getLatitude());
                        tL_messages_getInlineBotResults.geo_point._long = pl.c0(this.A0.getLongitude());
                    }
                    if (uh3.B(this.n)) {
                        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tL_messages_getInlineBotResults.peer = kh7.s1(this.f).j1(this.n);
                    }
                    this.v0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getInlineBotResults, q57Var, 2);
                    return;
                }
                return;
            }
            this.s0 = null;
            return;
        }
        f67 f67Var = this.W;
        if (f67Var != null) {
            f67Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r27, int r28, java.util.ArrayList r29, boolean r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a67.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        bw1 bw1Var;
        TLRPC.Chat chat;
        this.f = nic.t0;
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

    public final void W(lm6 lm6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || bjc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.E = lm6Var;
        ll6 ll6Var = this.q0;
        if (ll6Var != null) {
            pl.r(ll6Var);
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
        uv6 uv6Var;
        boolean z = false;
        if (i != rt7.a2 && i != rt7.b2) {
            if (i == rt7.Z0) {
                uv6 uv6Var2 = this.G0;
                if (uv6Var2 != null) {
                    pl.e3(uv6Var2);
                    this.G0 = null;
                    return;
                }
                return;
            } else if (i == rt7.z0 && ((Integer) objArr[0]).intValue() == 0 && (uv6Var = this.G0) != null) {
                pl.e3(uv6Var);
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
        ow6 ow6Var;
        String str;
        String str2;
        int i = this.N0;
        f67 f67Var = this.W;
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
                        if (!(obj instanceof t79)) {
                            if (obj != obj2 && ((!(obj instanceof z57) || !(obj2 instanceof z57) || ((z57) obj).a != ((z57) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof ow6) && (obj2 instanceof ow6) && (str = (ow6Var = (ow6) obj).b) != null) {
                                    ow6 ow6Var2 = (ow6) obj2;
                                    if (str.equals(ow6Var2.b) && (str2 = ow6Var.a) != null && str2.equals(ow6Var2.a)) {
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
            if (z && f67Var != null) {
                f67Var.c();
            }
            this.L0 = objArr;
            return;
        }
        if (f67Var != null) {
            this.N0 = K();
            f67Var.c();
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
    public final void t(ue9 ue9Var, int i) {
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
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        if (i3 == 4) {
            bab babVar = (bab) view;
            if (i2 >= 0 && i2 < this.B0.size()) {
                z57 z57Var = (z57) this.B0.get(i2);
                TLRPC.Document document = z57Var.a;
                Object obj = z57Var.b;
                rr8 rr8Var = babVar.n;
                bf0 bf0Var = babVar.a;
                babVar.c = obj;
                boolean X3 = e97.X3(document);
                babVar.s = X3;
                if (X3) {
                    rr8Var.setColor(lvb.w0(null, lvb.d6, false));
                    rr8Var.I = true;
                    rr8Var.J = false;
                    rr8Var.invalidate();
                }
                TLRPC.PhotoSize x = ze4.x(document.thumbs, 90, false, null, false);
                pnb f2 = nr3.f(document, lvb.a7, 1.0f, babVar.w);
                if (e97.p(document)) {
                    if (f2 != null) {
                        bf0Var.o(lr5.b(document), "80_80", null, f2, babVar.c);
                        f = 1.0f;
                    } else if (x != null) {
                        f = 1.0f;
                        bf0Var.j(lr5.b(document), "80_80", lr5.c(x, document), null, 0, babVar.c);
                    } else {
                        f = 1.0f;
                        bf0Var.o(lr5.b(document), "80_80", null, null, babVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (x != null) {
                            bf0Var.o(lr5.c(x, document), null, "webp", f2, babVar.c);
                        } else {
                            bf0Var.o(lr5.b(document), null, "webp", f2, babVar.c);
                        }
                    } else {
                        bf0Var.o(lr5.c(x, document), null, "webp", null, babVar.c);
                    }
                }
                babVar.b = document;
                Drawable background = babVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    jwb.x(babVar, background, lvb.tf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (babVar.s) {
                    babVar.r = true;
                } else {
                    babVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rr8Var.getLayoutParams();
                if (!nic.h(nic.t0).p()) {
                    int M = pl.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    rr8Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
                } else {
                    int M2 = pl.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = pl.M(8.0f);
                    layoutParams.rightMargin = pl.M(8.0f);
                    rr8Var.setPadding(pl.M(f), pl.M(f), pl.M(f), pl.M(f));
                }
                rr8Var.setLocked(!nic.h(nic.t0).p());
                pl.V3(rr8Var, babVar.r, 0.9f, true, false);
                babVar.invalidate();
                babVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.H0.e;
            if (chat != null) {
                if (!ne2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(ag6.M0(2131749307, null));
                } else if (pl.D1(chat.banned_rights)) {
                    textView.setText(ag6.M0(2131753952, null));
                } else {
                    textView.setText(ag6.a0("AttachInlineRestricted", null, 2131753953, ag6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            p79 p79Var = (p79) view;
            ArrayList arrayList = this.N;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                p79Var.a((t79) this.N.get(i2), this.M, false);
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
                        ou0 ou0Var = (ou0) view;
                        if (tL_inlineBotSwitchPM != null) {
                            str2 = tL_inlineBotSwitchPM.text;
                        } else {
                            str2 = this.V.text;
                        }
                        ou0Var.setText(str2);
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
                y57 y57Var = (y57) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.H = y57Var;
                } else {
                    this.I = y57Var;
                }
                TLRPC.Chat chat2 = this.m0;
                if (chat2 == null && (bw1Var = this.H0) != null) {
                    chat2 = bw1Var.e;
                }
                y57Var.a(i4, str3, chat2);
            } else if (i3 == 7) {
            } else {
                o57 o57Var = (o57) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        o57Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        o57Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.J;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        o57Var.setText((String) this.J.get(i2));
                    } else {
                        ArrayList arrayList5 = this.O;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            o57Var.setEmojiSuggestion((ow6) this.O.get(i2));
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
                                xb xbVar = o57Var.b;
                                TextView textView2 = o57Var.c;
                                pc0 pc0Var = o57Var.d;
                                o57Var.a();
                                bf0 bf0Var2 = o57Var.a;
                                if (user != null) {
                                    bf0Var2.setVisibility(0);
                                    pc0Var.q(user);
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        bf0Var2.g(user, pc0Var);
                                    } else {
                                        bf0Var2.setImageDrawable(pc0Var);
                                    }
                                } else {
                                    bf0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    no2 no2Var = new no2(2131231949, 0);
                                    no2Var.a(lvb.A6);
                                    no2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    xbVar.setText(spannableStringBuilder);
                                } else {
                                    xbVar.setText(str4);
                                }
                                textView2.setText(ux3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                o57Var.setDivider(false);
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        sy2 sy2Var;
        int i2;
        int v0;
        hvb hvbVar = this.I0;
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
                                    frameLayout.w = hvbVar;
                                    bf0 bf0Var = new bf0(context);
                                    frameLayout.a = bf0Var;
                                    bf0Var.setAspectFit(true);
                                    bf0Var.setLayerNum(1);
                                    frameLayout.addView(bf0Var, j0f.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    rr8 rr8Var = new rr8(1, null, context);
                                    frameLayout.n = rr8Var;
                                    rr8Var.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
                                    rr8Var.setImageReceiver(bf0Var.getImageReceiver());
                                    frameLayout.addView(rr8Var, j0f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View h82Var = new h82(context, (byte) 13);
                                    if (z) {
                                        v0 = lvb.p1(0.15f, -1);
                                    } else {
                                        v0 = lvb.v0(lvb.a7, hvbVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(v0);
                                    if (!z) {
                                        jwb.x(h82Var, colorDrawable, lvb.a7, hvbVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    qo2 qo2Var = new qo2(colorDrawable, lvb.V0(context, 2131231235, lvb.v0(lvb.b7, hvbVar)), 0, 0);
                                    qo2Var.x = true;
                                    h82Var.setBackground(qo2Var);
                                    textView = h82Var;
                                }
                            } else {
                                sy2Var = new y57(hvbVar, context, z);
                            }
                        } else {
                            textView = new p79(hvbVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        jwb.X(textView2, lvb.z6, hvbVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    jwb.X(textView3, lvb.uf, null);
                    textView3.setTypeface(pl.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (ag6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!ag6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, j0f.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                sy2 sy2Var2 = new sy2(context);
                sy2Var2.setDelegate(new p57(this));
                sy2Var = sy2Var2;
            }
            textView = sy2Var;
        } else {
            o57 o57Var = new o57(context, hvbVar);
            o57Var.setIsDarkTheme(false);
            textView = o57Var;
        }
        return new ue9(textView);
    }
}
