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
public final class g67 extends be9 implements ut7 {
    public Location A0;
    public ArrayList B0;
    public HashMap C0;
    public qm6 E;
    public String E0;
    public c67 F;
    public int F0;
    public String G;
    public aw6 G0;
    public e67 H;
    public gw1 H0;
    public e67 I;
    public final nvb I0;
    public ArrayList J;
    public ArrayList K;
    public final zfa K0;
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
    public final l67 W;
    public qm6 X;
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
    public p24 o0;
    public boolean p0;
    public ql6 q0;
    public final long r;
    public String r0;
    public final boolean s;
    public String s0;
    public String t0;
    public int u0;
    public int v0;
    public TLRPC.ChatFull w;
    public boolean w0;
    public final u2a x;
    public TLRPC.User x0;
    public ArrayList y;
    public boolean y0;
    public z57 z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = uic.t0;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean i0 = true;
    public boolean n0 = false;
    public final ArrayList D0 = new ArrayList();
    public final y57 J0 = new y57(this, new x57(this));
    public boolean M0 = false;
    public int N0 = -1;

    public g67(Context context, long j, long j2, l67 l67Var, nvb nvbVar, boolean z) {
        this.I0 = nvbVar;
        this.h = context;
        this.W = l67Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        u2a u2aVar = new u2a(true);
        this.x = u2aVar;
        u2aVar.a = new kt4(this, (byte) 16);
        zfa zfaVar = (zfa) new sv0(yt7.f(this.f), this).b;
        zfaVar.b(yt7.Z0);
        zfaVar.b(yt7.z0);
        this.K0 = zfaVar;
        zfaVar.b(yt7.a2);
        zfaVar.b(yt7.b2);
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
    public final boolean D(ef9 ef9Var) {
        if ((this.x0 == null || this.i0) && this.B0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.C0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (uic.h(this.f).p() || !k97.X3(document)) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new f67(str, document));
                this.C0.put(str2, document);
                p24 p24Var = this.o0;
                if (p24Var != null) {
                    p24Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (uic.h(this.f).p() || !k97.X3(document))) {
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
                    this.B0.add(new f67(obj, document));
                    this.C0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        gw1 gw1Var = this.H0;
        if (gw1Var != null && gw1Var.getParentActivity() != null) {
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
            f67 f67Var = (f67) this.B0.get(i);
            TLRPC.PhotoSize x = df4.x(f67Var.a.thumbs, 90, false, null, false);
            if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
                df4.H(this.f);
                if (!df4.L(x, "webp", true, true).exists()) {
                    arrayList.add(df4.s("webp", x));
                    df4.H(this.f).X(sr5.c(x, f67Var.a), f67Var.b, "webp", 1, 1);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g67.J(int):java.lang.Object");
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
        return ((f67) this.B0.get(i)).b;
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
        y57 y57Var = this.J0;
        if (y57Var != null) {
            y57Var.o();
        }
        z57 z57Var = this.z0;
        if (z57Var != null) {
            ul.r(z57Var);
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
        g67 g67Var;
        gw1 gw1Var;
        TLRPC.Chat chat;
        this.u0 = 0;
        this.J0.o();
        l67 l67Var = this.W;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.x0 = user;
            long j = user.id;
            if (j != this.T) {
                this.U = null;
                this.T = j;
            }
            gw1 gw1Var2 = this.H0;
            if (gw1Var2 != null && (chat = gw1Var2.e) != null) {
                boolean t = se2.t(chat);
                this.i0 = t;
                if (!t) {
                    f();
                    l67Var.a(true);
                    return;
                }
            }
            if (this.x0.bot_inline_geo) {
                SharedPreferences sharedPreferences = qh7.s1(this.f).Z3;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.x0.id, false) && (gw1Var = this.H0) != null && gw1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.x0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.H0.getParentActivity());
                    String M0 = fg6.M0(2131745096, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(2131745097, null);
                    boolean[] zArr = new boolean[1];
                    g67Var = this;
                    alertDialog$Builder.j(fg6.M0(2131747506, null), new gw2(g67Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), new ir6(g67Var, zArr, (byte) 8));
                    g67Var.H0.showDialog(wdVar, new vf(g67Var, zArr, (byte) 11));
                } else {
                    g67Var = this;
                    g67Var.G();
                }
            } else {
                g67Var = this;
            }
        } else {
            g67Var = this;
            g67Var.x0 = null;
            g67Var.U = null;
            g67Var.i0 = true;
        }
        if (g67Var.x0 == null) {
            g67Var.w0 = true;
            g67Var.U = null;
            return;
        }
        if (l67Var != null) {
            l67Var.b(true);
        }
        g67Var.T(true, g67Var.x0, g67Var.s0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.x0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.s0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.x0;
            l67 l67Var = this.W;
            if (user2 != null) {
                if (!this.i0 && str != null && str2 != null) {
                    return;
                }
                l67Var.a(false);
            }
            z57 z57Var = this.z0;
            if (z57Var != null) {
                ul.r(z57Var);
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
                if (l67Var != null) {
                    l67Var.b(false);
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
                if (l67Var != null) {
                    l67Var.b(false);
                    return;
                }
                return;
            }
            if (l67Var != null) {
                if (this.x0 != null) {
                    l67Var.b(true);
                } else if (str.equals("gif")) {
                    this.r0 = "gif";
                    l67Var.b(false);
                }
            }
            qh7 s1 = qh7.s1(this.f);
            gk7 a0 = gk7.a0(this.f);
            this.s0 = str2;
            z57 z57Var2 = new z57(this, str2, str, s1, a0);
            this.z0 = z57Var2;
            ul.f3(z57Var2, 400L);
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
                    er8.z("_", str2, "_", sb);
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
                    gk7 a0 = gk7.a0(this.f);
                    w57 w57Var = new w57(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.T) {
                        this.U = null;
                        this.T = j;
                    }
                    if (z) {
                        a0.N(sb2, w57Var);
                        return;
                    }
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = qh7.s1(this.f).q1(user);
                    tL_messages_getInlineBotResults.query = str;
                    tL_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.A0) != null && location.getLatitude() != -1000.0d) {
                        tL_messages_getInlineBotResults.flags |= 1;
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = ul.c0(this.A0.getLatitude());
                        tL_messages_getInlineBotResults.geo_point._long = ul.c0(this.A0.getLongitude());
                    }
                    if (ai3.B(this.n)) {
                        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tL_messages_getInlineBotResults.peer = qh7.s1(this.f).j1(this.n);
                    }
                    this.v0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getInlineBotResults, w57Var, 2);
                    return;
                }
                return;
            }
            this.s0 = null;
            return;
        }
        l67 l67Var = this.W;
        if (l67Var != null) {
            l67Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r27, int r28, java.util.ArrayList r29, boolean r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g67.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        gw1 gw1Var;
        TLRPC.Chat chat;
        this.f = uic.t0;
        this.w = chatFull;
        if (!this.i0 && this.x0 != null && (gw1Var = this.H0) != null && (chat = gw1Var.e) != null) {
            boolean t = se2.t(chat);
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

    public final void W(qm6 qm6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || ijc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.E = qm6Var;
        ql6 ql6Var = this.q0;
        if (ql6Var != null) {
            ul.r(ql6Var);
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
        aw6 aw6Var;
        boolean z = false;
        if (i != yt7.a2 && i != yt7.b2) {
            if (i == yt7.Z0) {
                aw6 aw6Var2 = this.G0;
                if (aw6Var2 != null) {
                    ul.e3(aw6Var2);
                    this.G0 = null;
                    return;
                }
                return;
            } else if (i == yt7.z0 && ((Integer) objArr[0]).intValue() == 0 && (aw6Var = this.G0) != null) {
                ul.e3(aw6Var);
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
        uw6 uw6Var;
        String str;
        String str2;
        int i = this.N0;
        l67 l67Var = this.W;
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
                        if (!(obj instanceof c89)) {
                            if (obj != obj2 && ((!(obj instanceof f67) || !(obj2 instanceof f67) || ((f67) obj).a != ((f67) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof uw6) && (obj2 instanceof uw6) && (str = (uw6Var = (uw6) obj).b) != null) {
                                    uw6 uw6Var2 = (uw6) obj2;
                                    if (str.equals(uw6Var2.b) && (str2 = uw6Var.a) != null && str2.equals(uw6Var2.a)) {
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
            if (z && l67Var != null) {
                l67Var.c();
            }
            this.L0 = objArr;
            return;
        }
        if (l67Var != null) {
            this.N0 = K();
            l67Var.c();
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
    public final void t(ef9 ef9Var, int i) {
        int i2;
        String str;
        TLRPC.User user;
        Boolean bool;
        gw1 gw1Var;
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
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        if (i3 == 4) {
            kab kabVar = (kab) view;
            if (i2 >= 0 && i2 < this.B0.size()) {
                f67 f67Var = (f67) this.B0.get(i2);
                TLRPC.Document document = f67Var.a;
                Object obj = f67Var.b;
                yr8 yr8Var = kabVar.n;
                gf0 gf0Var = kabVar.a;
                kabVar.c = obj;
                boolean X3 = k97.X3(document);
                kabVar.s = X3;
                if (X3) {
                    yr8Var.setColor(svb.x0(null, svb.d6, false));
                    yr8Var.I = true;
                    yr8Var.J = false;
                    yr8Var.invalidate();
                }
                TLRPC.PhotoSize x = df4.x(document.thumbs, 90, false, null, false);
                xnb f2 = sr3.f(document, svb.a7, 1.0f, kabVar.w);
                if (k97.p(document)) {
                    if (f2 != null) {
                        gf0Var.o(sr5.b(document), "80_80", null, f2, kabVar.c);
                        f = 1.0f;
                    } else if (x != null) {
                        f = 1.0f;
                        gf0Var.j(sr5.b(document), "80_80", sr5.c(x, document), null, 0, kabVar.c);
                    } else {
                        f = 1.0f;
                        gf0Var.o(sr5.b(document), "80_80", null, null, kabVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (x != null) {
                            gf0Var.o(sr5.c(x, document), null, "webp", f2, kabVar.c);
                        } else {
                            gf0Var.o(sr5.b(document), null, "webp", f2, kabVar.c);
                        }
                    } else {
                        gf0Var.o(sr5.c(x, document), null, "webp", null, kabVar.c);
                    }
                }
                kabVar.b = document;
                Drawable background = kabVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    qwb.x(kabVar, background, svb.tf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (kabVar.s) {
                    kabVar.r = true;
                } else {
                    kabVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yr8Var.getLayoutParams();
                if (!uic.h(uic.t0).p()) {
                    int M = ul.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    yr8Var.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
                } else {
                    int M2 = ul.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = ul.M(8.0f);
                    layoutParams.rightMargin = ul.M(8.0f);
                    yr8Var.setPadding(ul.M(f), ul.M(f), ul.M(f), ul.M(f));
                }
                yr8Var.setLocked(!uic.h(uic.t0).p());
                ul.V3(yr8Var, kabVar.r, 0.9f, true, false);
                kabVar.invalidate();
                kabVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.H0.e;
            if (chat != null) {
                if (!se2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(fg6.M0(2131749308, null));
                } else if (ul.D1(chat.banned_rights)) {
                    textView.setText(fg6.M0(2131753952, null));
                } else {
                    textView.setText(fg6.a0("AttachInlineRestricted", null, 2131753953, fg6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            y79 y79Var = (y79) view;
            ArrayList arrayList = this.N;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                y79Var.a((c89) this.N.get(i2), this.M, false);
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
                        tu0 tu0Var = (tu0) view;
                        if (tL_inlineBotSwitchPM != null) {
                            str2 = tL_inlineBotSwitchPM.text;
                        } else {
                            str2 = this.V.text;
                        }
                        tu0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    xy2 xy2Var = (xy2) view;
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
                    xy2Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.r0));
                }
            } else if (i3 == 6) {
                e67 e67Var = (e67) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.H = e67Var;
                } else {
                    this.I = e67Var;
                }
                TLRPC.Chat chat2 = this.m0;
                if (chat2 == null && (gw1Var = this.H0) != null) {
                    chat2 = gw1Var.e;
                }
                e67Var.a(i4, str3, chat2);
            } else if (i3 == 7) {
            } else {
                u57 u57Var = (u57) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        u57Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        u57Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.J;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        u57Var.setText((String) this.J.get(i2));
                    } else {
                        ArrayList arrayList5 = this.O;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            u57Var.setEmojiSuggestion((uw6) this.O.get(i2));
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
                                zb zbVar = u57Var.b;
                                TextView textView2 = u57Var.c;
                                uc0 uc0Var = u57Var.d;
                                u57Var.a();
                                gf0 gf0Var2 = u57Var.a;
                                if (user != null) {
                                    gf0Var2.setVisibility(0);
                                    uc0Var.q(user);
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        gf0Var2.g(user, uc0Var);
                                    } else {
                                        gf0Var2.setImageDrawable(uc0Var);
                                    }
                                } else {
                                    gf0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    ro2 ro2Var = new ro2(2131231949, 0);
                                    ro2Var.a(svb.A6);
                                    ro2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    zbVar.setText(spannableStringBuilder);
                                } else {
                                    zbVar.setText(str4);
                                }
                                textView2.setText(yx3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                u57Var.setDivider(false);
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        xy2 xy2Var;
        int i2;
        int w0;
        nvb nvbVar = this.I0;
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
                                    frameLayout.w = nvbVar;
                                    gf0 gf0Var = new gf0(context);
                                    frameLayout.a = gf0Var;
                                    gf0Var.setAspectFit(true);
                                    gf0Var.setLayerNum(1);
                                    frameLayout.addView(gf0Var, n0f.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    yr8 yr8Var = new yr8(1, null, context);
                                    frameLayout.n = yr8Var;
                                    yr8Var.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
                                    yr8Var.setImageReceiver(gf0Var.getImageReceiver());
                                    frameLayout.addView(yr8Var, n0f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View m82Var = new m82(context, (byte) 13);
                                    if (z) {
                                        w0 = svb.r1(0.15f, -1);
                                    } else {
                                        w0 = svb.w0(svb.a7, nvbVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(w0);
                                    if (!z) {
                                        qwb.x(m82Var, colorDrawable, svb.a7, nvbVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    uo2 uo2Var = new uo2(colorDrawable, svb.W0(context, 2131231235, svb.w0(svb.b7, nvbVar)), 0, 0);
                                    uo2Var.x = true;
                                    m82Var.setBackground(uo2Var);
                                    textView = m82Var;
                                }
                            } else {
                                xy2Var = new e67(nvbVar, context, z);
                            }
                        } else {
                            textView = new y79(nvbVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        qwb.X(textView2, svb.z6, nvbVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    qwb.X(textView3, svb.uf, null);
                    textView3.setTypeface(ul.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (fg6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!fg6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, n0f.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                xy2 xy2Var2 = new xy2(context);
                xy2Var2.setDelegate(new v57(this));
                xy2Var = xy2Var2;
            }
            textView = xy2Var;
        } else {
            u57 u57Var = new u57(context, nvbVar);
            u57Var.setIsDarkTheme(false);
            textView = u57Var;
        }
        return new ef9(textView);
    }
}
