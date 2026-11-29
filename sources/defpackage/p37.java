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
public final class p37 extends t99 implements kp7 {
    public Location A0;
    public ArrayList B0;
    public HashMap C0;
    public zj6 E;
    public String E0;
    public l37 F;
    public int F0;
    public String G;
    public kt6 G0;
    public n37 H;
    public zv1 H0;
    public n37 I;
    public final wqb I0;
    public ArrayList J;
    public ArrayList K;
    public final nba K0;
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
    public final u37 W;
    public zj6 X;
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
    public m14 o0;
    public boolean p0;
    public aj6 q0;
    public final long r;
    public String r0;
    public final boolean s;
    public String s0;
    public String t0;
    public int u0;
    public int v0;
    public TLRPC.ChatFull w;
    public boolean w0;
    public final ky9 x;
    public TLRPC.User x0;
    public ArrayList y;
    public boolean y0;
    public i37 z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = aec.t0;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean i0 = true;
    public boolean n0 = false;
    public final ArrayList D0 = new ArrayList();
    public final h37 J0 = new h37(this, new g37(this));
    public boolean M0 = false;
    public int N0 = -1;

    public p37(Context context, long j, long j2, u37 u37Var, wqb wqbVar, boolean z) {
        this.I0 = wqbVar;
        this.h = context;
        this.W = u37Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        ky9 ky9Var = new ky9(true);
        this.x = ky9Var;
        ky9Var.a = new dj4(this, (byte) 18);
        nba nbaVar = (nba) new ov0(op7.f(this.f), this).b;
        nbaVar.b(op7.X0);
        nbaVar.b(op7.x0);
        this.K0 = nbaVar;
        nbaVar.b(op7.Y1);
        nbaVar.b(op7.Z1);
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
    public final boolean D(xa9 xa9Var) {
        if ((this.x0 == null || this.i0) && this.B0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.C0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (aec.h(this.f).p() || !s67.W3(document)) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new o37(str, document));
                this.C0.put(str2, document);
                m14 m14Var = this.o0;
                if (m14Var != null) {
                    m14Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (aec.h(this.f).p() || !s67.W3(document))) {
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
                    this.B0.add(new o37(obj, document));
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
            o37 o37Var = (o37) this.B0.get(i);
            TLRPC.PhotoSize w = ad4.w(o37Var.a.thumbs, 90, false, null, false);
            if ((w instanceof TLRPC.TL_photoSize) || (w instanceof TLRPC.TL_photoSizeProgressive)) {
                ad4.G(this.f);
                if (!ad4.J(w, "webp", true, true).exists()) {
                    arrayList.add(ad4.r("webp", w));
                    ad4.G(this.f).V(ep5.c(w, o37Var.a), o37Var.b, "webp", 1, 1);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p37.J(int):java.lang.Object");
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
        return ((o37) this.B0.get(i)).b;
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
        h37 h37Var = this.J0;
        if (h37Var != null) {
            h37Var.o();
        }
        i37 i37Var = this.z0;
        if (i37Var != null) {
            hm.r(i37Var);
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
        p37 p37Var;
        zv1 zv1Var;
        TLRPC.Chat chat;
        this.u0 = 0;
        this.J0.o();
        u37 u37Var = this.W;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.x0 = user;
            long j = user.id;
            if (j != this.T) {
                this.U = null;
                this.T = j;
            }
            zv1 zv1Var2 = this.H0;
            if (zv1Var2 != null && (chat = zv1Var2.e) != null) {
                boolean t = de2.t(chat);
                this.i0 = t;
                if (!t) {
                    f();
                    u37Var.a(true);
                    return;
                }
            }
            if (this.x0.bot_inline_geo) {
                SharedPreferences sharedPreferences = ye7.t1(this.f).X3;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.x0.id, false) && (zv1Var = this.H0) != null && zv1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.x0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.H0.getParentActivity());
                    String M0 = nd6.M0(2131745119, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(2131745120, null);
                    boolean[] zArr = new boolean[1];
                    p37Var = this;
                    alertDialog$Builder.j(nd6.M0(2131747526, null), new kv2(p37Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), new qo6(p37Var, zArr, (byte) 8));
                    p37Var.H0.showDialog(ieVar, new hg(p37Var, zArr, (byte) 11));
                } else {
                    p37Var = this;
                    p37Var.G();
                }
            } else {
                p37Var = this;
            }
        } else {
            p37Var = this;
            p37Var.x0 = null;
            p37Var.U = null;
            p37Var.i0 = true;
        }
        if (p37Var.x0 == null) {
            p37Var.w0 = true;
            p37Var.U = null;
            return;
        }
        if (u37Var != null) {
            u37Var.b(true);
        }
        p37Var.T(true, p37Var.x0, p37Var.s0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.x0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.s0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.x0;
            u37 u37Var = this.W;
            if (user2 != null) {
                if (!this.i0 && str != null && str2 != null) {
                    return;
                }
                u37Var.a(false);
            }
            i37 i37Var = this.z0;
            if (i37Var != null) {
                hm.r(i37Var);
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
                if (u37Var != null) {
                    u37Var.b(false);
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
                if (u37Var != null) {
                    u37Var.b(false);
                    return;
                }
                return;
            }
            if (u37Var != null) {
                if (this.x0 != null) {
                    u37Var.b(true);
                } else if (str.equals("gif")) {
                    this.r0 = "gif";
                    u37Var.b(false);
                }
            }
            ye7 t1 = ye7.t1(this.f);
            nh7 a0 = nh7.a0(this.f);
            this.s0 = str2;
            i37 i37Var2 = new i37(this, str2, str, t1, a0);
            this.z0 = i37Var2;
            hm.d3(i37Var2, 400L);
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
                    um8.z("_", str2, "_", sb);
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
                    nh7 a0 = nh7.a0(this.f);
                    f37 f37Var = new f37(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.T) {
                        this.U = null;
                        this.T = j;
                    }
                    if (z) {
                        a0.N(sb2, f37Var);
                        return;
                    }
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = ye7.t1(this.f).r1(user);
                    tL_messages_getInlineBotResults.query = str;
                    tL_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.A0) != null && location.getLatitude() != -1000.0d) {
                        tL_messages_getInlineBotResults.flags |= 1;
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = hm.b0(this.A0.getLatitude());
                        tL_messages_getInlineBotResults.geo_point._long = hm.b0(this.A0.getLongitude());
                    }
                    if (fh3.B(this.n)) {
                        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tL_messages_getInlineBotResults.peer = ye7.t1(this.f).k1(this.n);
                    }
                    this.v0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getInlineBotResults, f37Var, 2);
                    return;
                }
                return;
            }
            this.s0 = null;
            return;
        }
        u37 u37Var = this.W;
        if (u37Var != null) {
            u37Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r27, int r28, java.util.ArrayList r29, boolean r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p37.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        zv1 zv1Var;
        TLRPC.Chat chat;
        this.f = aec.t0;
        this.w = chatFull;
        if (!this.i0 && this.x0 != null && (zv1Var = this.H0) != null && (chat = zv1Var.e) != null) {
            boolean t = de2.t(chat);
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

    public final void W(zj6 zj6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || nec.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.E = zj6Var;
        aj6 aj6Var = this.q0;
        if (aj6Var != null) {
            hm.r(aj6Var);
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
        kt6 kt6Var;
        boolean z = false;
        if (i != op7.Y1 && i != op7.Z1) {
            if (i == op7.X0) {
                kt6 kt6Var2 = this.G0;
                if (kt6Var2 != null) {
                    hm.c3(kt6Var2);
                    this.G0 = null;
                    return;
                }
                return;
            } else if (i == op7.x0 && ((Integer) objArr[0]).intValue() == 0 && (kt6Var = this.G0) != null) {
                hm.c3(kt6Var);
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
        eu6 eu6Var;
        String str;
        String str2;
        int i = this.N0;
        u37 u37Var = this.W;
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
                        if (!(obj instanceof p39)) {
                            if (obj != obj2 && ((!(obj instanceof o37) || !(obj2 instanceof o37) || ((o37) obj).a != ((o37) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof eu6) && (obj2 instanceof eu6) && (str = (eu6Var = (eu6) obj).b) != null) {
                                    eu6 eu6Var2 = (eu6) obj2;
                                    if (str.equals(eu6Var2.b) && (str2 = eu6Var.a) != null && str2.equals(eu6Var2.a)) {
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
            if (z && u37Var != null) {
                u37Var.c();
            }
            this.L0 = objArr;
            return;
        }
        if (u37Var != null) {
            this.N0 = K();
            u37Var.c();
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
    public final void t(xa9 xa9Var, int i) {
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
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        if (i3 == 4) {
            q5b q5bVar = (q5b) view;
            if (i2 >= 0 && i2 < this.B0.size()) {
                o37 o37Var = (o37) this.B0.get(i2);
                TLRPC.Document document = o37Var.a;
                Object obj = o37Var.b;
                on8 on8Var = q5bVar.n;
                df0 df0Var = q5bVar.a;
                q5bVar.c = obj;
                boolean W3 = s67.W3(document);
                q5bVar.s = W3;
                if (W3) {
                    on8Var.setColor(brb.w0(null, brb.d6, false));
                    on8Var.I = true;
                    on8Var.J = false;
                    on8Var.invalidate();
                }
                TLRPC.PhotoSize w = ad4.w(document.thumbs, 90, false, null, false);
                gjb f2 = sq3.f(document, brb.a7, 1.0f, q5bVar.w);
                if (s67.p(document)) {
                    if (f2 != null) {
                        df0Var.o(ep5.b(document), "80_80", null, f2, q5bVar.c);
                        f = 1.0f;
                    } else if (w != null) {
                        f = 1.0f;
                        df0Var.j(ep5.b(document), "80_80", ep5.c(w, document), null, 0, q5bVar.c);
                    } else {
                        f = 1.0f;
                        df0Var.o(ep5.b(document), "80_80", null, null, q5bVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (w != null) {
                            df0Var.o(ep5.c(w, document), null, "webp", f2, q5bVar.c);
                        } else {
                            df0Var.o(ep5.b(document), null, "webp", f2, q5bVar.c);
                        }
                    } else {
                        df0Var.o(ep5.c(w, document), null, "webp", null, q5bVar.c);
                    }
                }
                q5bVar.b = document;
                Drawable background = q5bVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    asb.x(q5bVar, background, brb.tf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (q5bVar.s) {
                    q5bVar.r = true;
                } else {
                    q5bVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) on8Var.getLayoutParams();
                if (!aec.h(aec.t0).p()) {
                    int L = hm.L(24.0f);
                    layoutParams.width = L;
                    layoutParams.height = L;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    on8Var.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
                } else {
                    int L2 = hm.L(16.0f);
                    layoutParams.width = L2;
                    layoutParams.height = L2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = hm.L(8.0f);
                    layoutParams.rightMargin = hm.L(8.0f);
                    on8Var.setPadding(hm.L(f), hm.L(f), hm.L(f), hm.L(f));
                }
                on8Var.setLocked(!aec.h(aec.t0).p());
                hm.T3(on8Var, q5bVar.r, 0.9f, true, false);
                q5bVar.invalidate();
                q5bVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.H0.e;
            if (chat != null) {
                if (!de2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(nd6.M0(2131749283, null));
                } else if (hm.B1(chat.banned_rights)) {
                    textView.setText(nd6.M0(2131753928, null));
                } else {
                    textView.setText(nd6.a0("AttachInlineRestricted", null, 2131753929, nd6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            l39 l39Var = (l39) view;
            ArrayList arrayList = this.N;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                l39Var.a((p39) this.N.get(i2), this.M, false);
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
                        pu0 pu0Var = (pu0) view;
                        if (tL_inlineBotSwitchPM != null) {
                            str2 = tL_inlineBotSwitchPM.text;
                        } else {
                            str2 = this.V.text;
                        }
                        pu0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    by2 by2Var = (by2) view;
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
                    by2Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.r0));
                }
            } else if (i3 == 6) {
                n37 n37Var = (n37) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.H = n37Var;
                } else {
                    this.I = n37Var;
                }
                TLRPC.Chat chat2 = this.m0;
                if (chat2 == null && (zv1Var = this.H0) != null) {
                    chat2 = zv1Var.e;
                }
                n37Var.a(i4, str3, chat2);
            } else if (i3 == 7) {
            } else {
                d37 d37Var = (d37) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        d37Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        d37Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.J;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        d37Var.setText((String) this.J.get(i2));
                    } else {
                        ArrayList arrayList5 = this.O;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            d37Var.setEmojiSuggestion((eu6) this.O.get(i2));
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
                                xb xbVar = d37Var.b;
                                TextView textView2 = d37Var.c;
                                rc0 rc0Var = d37Var.d;
                                d37Var.a();
                                df0 df0Var2 = d37Var.a;
                                if (user != null) {
                                    df0Var2.setVisibility(0);
                                    rc0Var.q(user);
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        df0Var2.g(user, rc0Var);
                                    } else {
                                        df0Var2.setImageDrawable(rc0Var);
                                    }
                                } else {
                                    df0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    do2 do2Var = new do2(2131231947, 0);
                                    do2Var.a(brb.A6);
                                    do2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    xbVar.setText(spannableStringBuilder);
                                } else {
                                    xbVar.setText(str4);
                                }
                                textView2.setText(uw3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                d37Var.setDivider(false);
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        by2 by2Var;
        int i2;
        int v0;
        wqb wqbVar = this.I0;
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
                                    frameLayout.w = wqbVar;
                                    df0 df0Var = new df0(context);
                                    frameLayout.a = df0Var;
                                    df0Var.setAspectFit(true);
                                    df0Var.setLayerNum(1);
                                    frameLayout.addView(df0Var, dve.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    on8 on8Var = new on8(1, null, context);
                                    frameLayout.n = on8Var;
                                    on8Var.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
                                    on8Var.setImageReceiver(df0Var.getImageReceiver());
                                    frameLayout.addView(on8Var, dve.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View w72Var = new w72(context, (byte) 13);
                                    if (z) {
                                        v0 = brb.p1(0.15f, -1);
                                    } else {
                                        v0 = brb.v0(brb.a7, wqbVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(v0);
                                    if (!z) {
                                        asb.x(w72Var, colorDrawable, brb.a7, wqbVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    go2 go2Var = new go2(colorDrawable, brb.V0(context, 2131231233, brb.v0(brb.b7, wqbVar)), 0, 0);
                                    go2Var.x = true;
                                    w72Var.setBackground(go2Var);
                                    textView = w72Var;
                                }
                            } else {
                                by2Var = new n37(wqbVar, context, z);
                            }
                        } else {
                            textView = new l39(wqbVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        asb.X(textView2, brb.z6, wqbVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    asb.X(textView3, brb.uf, null);
                    textView3.setTypeface(hm.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (nd6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!nd6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, dve.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                by2 by2Var2 = new by2(context);
                by2Var2.setDelegate(new e37(this));
                by2Var = by2Var2;
            }
            textView = by2Var;
        } else {
            d37 d37Var = new d37(context, wqbVar);
            d37Var.setIsDarkTheme(false);
            textView = d37Var;
        }
        return new xa9(textView);
    }
}
