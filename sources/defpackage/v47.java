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
public final class v47 extends pb9 implements gr7 {
    public Location A0;
    public ArrayList B0;
    public HashMap C0;
    public fl6 E;
    public String E0;
    public r47 F;
    public int F0;
    public String G;
    public pu6 G0;
    public t47 H;
    public ov1 H0;
    public t47 I;
    public final vsb I0;
    public ArrayList J;
    public ArrayList K;
    public final oda K0;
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
    public final a57 W;
    public fl6 X;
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
    public p14 o0;
    public boolean p0;
    public ok6 q0;
    public final long r;
    public String r0;
    public final boolean s;
    public String s0;
    public String t0;
    public int u0;
    public int v0;
    public TLRPC.ChatFull w;
    public boolean w0;
    public final i0a x;
    public TLRPC.User x0;
    public ArrayList y;
    public boolean y0;
    public o47 z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = yfc.t0;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean i0 = true;
    public boolean n0 = false;
    public final ArrayList D0 = new ArrayList();
    public final n47 J0 = new n47(this, new m47(this));
    public boolean M0 = false;
    public int N0 = -1;

    public v47(Context context, long j, long j2, a57 a57Var, vsb vsbVar, boolean z) {
        this.I0 = vsbVar;
        this.h = context;
        this.W = a57Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        i0a i0aVar = new i0a(true);
        this.x = i0aVar;
        i0aVar.a = new th4(this, (byte) 20);
        oda odaVar = (oda) new av0(kr7.f(this.f), this).b;
        odaVar.b(kr7.X0);
        odaVar.b(kr7.x0);
        this.K0 = odaVar;
        odaVar.b(kr7.Y1);
        odaVar.b(kr7.Z1);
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
    public final boolean D(vc9 vc9Var) {
        if ((this.x0 == null || this.i0) && this.B0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.C0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (yfc.h(this.f).p() || !z77.W3(document)) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new u47(str, document));
                this.C0.put(str2, document);
                p14 p14Var = this.o0;
                if (p14Var != null) {
                    p14Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (yfc.h(this.f).p() || !z77.W3(document))) {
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
                    this.B0.add(new u47(obj, document));
                    this.C0.put(str2, document);
                }
                i++;
                obj = obj;
            }
        }
    }

    public final void G() {
        ov1 ov1Var = this.H0;
        if (ov1Var != null && ov1Var.getParentActivity() != null) {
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
            u47 u47Var = (u47) this.B0.get(i);
            TLRPC.PhotoSize x = ud4.x(u47Var.a.thumbs, 90, false, null, false);
            if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
                ud4.H(this.f);
                if (!ud4.L(x, "webp", true, true).exists()) {
                    arrayList.add(ud4.s("webp", x));
                    ud4.H(this.f).X(iq5.c(x, u47Var.a), u47Var.b, "webp", 1, 1);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v47.J(int):java.lang.Object");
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
        return ((u47) this.B0.get(i)).b;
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
        n47 n47Var = this.J0;
        if (n47Var != null) {
            n47Var.o();
        }
        o47 o47Var = this.z0;
        if (o47Var != null) {
            gl.r(o47Var);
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
        v47 v47Var;
        ov1 ov1Var;
        TLRPC.Chat chat;
        this.u0 = 0;
        this.J0.o();
        a57 a57Var = this.W;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.x0 = user;
            long j = user.id;
            if (j != this.T) {
                this.U = null;
                this.T = j;
            }
            ov1 ov1Var2 = this.H0;
            if (ov1Var2 != null && (chat = ov1Var2.e) != null) {
                boolean t = ae2.t(chat);
                this.i0 = t;
                if (!t) {
                    f();
                    a57Var.a(true);
                    return;
                }
            }
            if (this.x0.bot_inline_geo) {
                SharedPreferences sharedPreferences = fg7.s1(this.f).X3;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.x0.id, false) && (ov1Var = this.H0) != null && ov1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.x0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.H0.getParentActivity());
                    String M0 = ue6.M0(2131745143, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ue6.M0(2131745144, null);
                    boolean[] zArr = new boolean[1];
                    v47Var = this;
                    alertDialog$Builder.j(ue6.M0(2131747550, null), new iv2(v47Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), new wp6(v47Var, zArr, (byte) 8));
                    v47Var.H0.showDialog(hdVar, new ff(v47Var, zArr, (byte) 11));
                } else {
                    v47Var = this;
                    v47Var.G();
                }
            } else {
                v47Var = this;
            }
        } else {
            v47Var = this;
            v47Var.x0 = null;
            v47Var.U = null;
            v47Var.i0 = true;
        }
        if (v47Var.x0 == null) {
            v47Var.w0 = true;
            v47Var.U = null;
            return;
        }
        if (a57Var != null) {
            a57Var.b(true);
        }
        v47Var.T(true, v47Var.x0, v47Var.s0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.x0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.s0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.x0;
            a57 a57Var = this.W;
            if (user2 != null) {
                if (!this.i0 && str != null && str2 != null) {
                    return;
                }
                a57Var.a(false);
            }
            o47 o47Var = this.z0;
            if (o47Var != null) {
                gl.r(o47Var);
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
                if (a57Var != null) {
                    a57Var.b(false);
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
                if (a57Var != null) {
                    a57Var.b(false);
                    return;
                }
                return;
            }
            if (a57Var != null) {
                if (this.x0 != null) {
                    a57Var.b(true);
                } else if (str.equals("gif")) {
                    this.r0 = "gif";
                    a57Var.b(false);
                }
            }
            fg7 s1 = fg7.s1(this.f);
            ui7 a0 = ui7.a0(this.f);
            this.s0 = str2;
            o47 o47Var2 = new o47(this, str2, str, s1, a0);
            this.z0 = o47Var2;
            gl.e3(o47Var2, 400L);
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
                    vo8.z("_", str2, "_", sb);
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
                    ui7 a0 = ui7.a0(this.f);
                    l47 l47Var = new l47(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.T) {
                        this.U = null;
                        this.T = j;
                    }
                    if (z) {
                        a0.N(sb2, l47Var);
                        return;
                    }
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = fg7.s1(this.f).q1(user);
                    tL_messages_getInlineBotResults.query = str;
                    tL_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.A0) != null && location.getLatitude() != -1000.0d) {
                        tL_messages_getInlineBotResults.flags |= 1;
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = gl.c0(this.A0.getLatitude());
                        tL_messages_getInlineBotResults.geo_point._long = gl.c0(this.A0.getLongitude());
                    }
                    if (bh3.B(this.n)) {
                        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tL_messages_getInlineBotResults.peer = fg7.s1(this.f).j1(this.n);
                    }
                    this.v0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getInlineBotResults, l47Var, 2);
                    return;
                }
                return;
            }
            this.s0 = null;
            return;
        }
        a57 a57Var = this.W;
        if (a57Var != null) {
            a57Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r27, int r28, java.util.ArrayList r29, boolean r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v47.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        ov1 ov1Var;
        TLRPC.Chat chat;
        this.f = yfc.t0;
        this.w = chatFull;
        if (!this.i0 && this.x0 != null && (ov1Var = this.H0) != null && (chat = ov1Var.e) != null) {
            boolean t = ae2.t(chat);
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

    public final void W(fl6 fl6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || lgc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.E = fl6Var;
        ok6 ok6Var = this.q0;
        if (ok6Var != null) {
            gl.r(ok6Var);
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
        pu6 pu6Var;
        boolean z = false;
        if (i != kr7.Y1 && i != kr7.Z1) {
            if (i == kr7.X0) {
                pu6 pu6Var2 = this.G0;
                if (pu6Var2 != null) {
                    gl.d3(pu6Var2);
                    this.G0 = null;
                    return;
                }
                return;
            } else if (i == kr7.x0 && ((Integer) objArr[0]).intValue() == 0 && (pu6Var = this.G0) != null) {
                gl.d3(pu6Var);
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
        jv6 jv6Var;
        String str;
        String str2;
        int i = this.N0;
        a57 a57Var = this.W;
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
                        if (!(obj instanceof n59)) {
                            if (obj != obj2 && ((!(obj instanceof u47) || !(obj2 instanceof u47) || ((u47) obj).a != ((u47) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof jv6) && (obj2 instanceof jv6) && (str = (jv6Var = (jv6) obj).b) != null) {
                                    jv6 jv6Var2 = (jv6) obj2;
                                    if (str.equals(jv6Var2.b) && (str2 = jv6Var.a) != null && str2.equals(jv6Var2.a)) {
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
            if (z && a57Var != null) {
                a57Var.c();
            }
            this.L0 = objArr;
            return;
        }
        if (a57Var != null) {
            this.N0 = K();
            a57Var.c();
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
    public final void t(vc9 vc9Var, int i) {
        int i2;
        String str;
        TLRPC.User user;
        Boolean bool;
        ov1 ov1Var;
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
        int i3 = vc9Var.f;
        View view = vc9Var.a;
        if (i3 == 4) {
            r7b r7bVar = (r7b) view;
            if (i2 >= 0 && i2 < this.B0.size()) {
                u47 u47Var = (u47) this.B0.get(i2);
                TLRPC.Document document = u47Var.a;
                Object obj = u47Var.b;
                pp8 pp8Var = r7bVar.n;
                ne0 ne0Var = r7bVar.a;
                r7bVar.c = obj;
                boolean W3 = z77.W3(document);
                r7bVar.s = W3;
                if (W3) {
                    pp8Var.setColor(zsb.w0(null, zsb.d6, false));
                    pp8Var.I = true;
                    pp8Var.J = false;
                    pp8Var.invalidate();
                }
                TLRPC.PhotoSize x = ud4.x(document.thumbs, 90, false, null, false);
                flb f2 = rq3.f(document, zsb.a7, 1.0f, r7bVar.w);
                if (z77.p(document)) {
                    if (f2 != null) {
                        ne0Var.o(iq5.b(document), "80_80", null, f2, r7bVar.c);
                        f = 1.0f;
                    } else if (x != null) {
                        f = 1.0f;
                        ne0Var.j(iq5.b(document), "80_80", iq5.c(x, document), null, 0, r7bVar.c);
                    } else {
                        f = 1.0f;
                        ne0Var.o(iq5.b(document), "80_80", null, null, r7bVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (x != null) {
                            ne0Var.o(iq5.c(x, document), null, "webp", f2, r7bVar.c);
                        } else {
                            ne0Var.o(iq5.b(document), null, "webp", f2, r7bVar.c);
                        }
                    } else {
                        ne0Var.o(iq5.c(x, document), null, "webp", null, r7bVar.c);
                    }
                }
                r7bVar.b = document;
                Drawable background = r7bVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    xtb.x(r7bVar, background, zsb.tf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (r7bVar.s) {
                    r7bVar.r = true;
                } else {
                    r7bVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pp8Var.getLayoutParams();
                if (!yfc.h(yfc.t0).p()) {
                    int M = gl.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    pp8Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                } else {
                    int M2 = gl.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = gl.M(8.0f);
                    layoutParams.rightMargin = gl.M(8.0f);
                    pp8Var.setPadding(gl.M(f), gl.M(f), gl.M(f), gl.M(f));
                }
                pp8Var.setLocked(!yfc.h(yfc.t0).p());
                gl.U3(pp8Var, r7bVar.r, 0.9f, true, false);
                r7bVar.invalidate();
                r7bVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.H0.e;
            if (chat != null) {
                if (!ae2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(ue6.M0(2131749307, null));
                } else if (gl.C1(chat.banned_rights)) {
                    textView.setText(ue6.M0(2131753952, null));
                } else {
                    textView.setText(ue6.a0("AttachInlineRestricted", null, 2131753953, ue6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            j59 j59Var = (j59) view;
            ArrayList arrayList = this.N;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                j59Var.a((n59) this.N.get(i2), this.M, false);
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
                        bu0 bu0Var = (bu0) view;
                        if (tL_inlineBotSwitchPM != null) {
                            str2 = tL_inlineBotSwitchPM.text;
                        } else {
                            str2 = this.V.text;
                        }
                        bu0Var.setText(str2);
                        return;
                    }
                    return;
                }
                if (z) {
                    i2--;
                }
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    zx2 zx2Var = (zx2) view;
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
                    zx2Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.r0));
                }
            } else if (i3 == 6) {
                t47 t47Var = (t47) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.H = t47Var;
                } else {
                    this.I = t47Var;
                }
                TLRPC.Chat chat2 = this.m0;
                if (chat2 == null && (ov1Var = this.H0) != null) {
                    chat2 = ov1Var.e;
                }
                t47Var.a(i4, str3, chat2);
            } else if (i3 == 7) {
            } else {
                j47 j47Var = (j47) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        j47Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        j47Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.J;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        j47Var.setText((String) this.J.get(i2));
                    } else {
                        ArrayList arrayList5 = this.O;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            j47Var.setEmojiSuggestion((jv6) this.O.get(i2));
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
                                wb wbVar = j47Var.b;
                                TextView textView2 = j47Var.c;
                                bc0 bc0Var = j47Var.d;
                                j47Var.a();
                                ne0 ne0Var2 = j47Var.a;
                                if (user != null) {
                                    ne0Var2.setVisibility(0);
                                    bc0Var.q(user);
                                    TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
                                        ne0Var2.g(user, bc0Var);
                                    } else {
                                        ne0Var2.setImageDrawable(bc0Var);
                                    }
                                } else {
                                    ne0Var2.setVisibility(4);
                                }
                                textView2.setVisibility(0);
                                if (booleanValue) {
                                    zn2 zn2Var = new zn2(2131231949, 0);
                                    zn2Var.a(zsb.A6);
                                    zn2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    wbVar.setText(spannableStringBuilder);
                                } else {
                                    wbVar.setText(str4);
                                }
                                textView2.setText(yw3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                j47Var.setDivider(false);
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        zx2 zx2Var;
        int i2;
        int v0;
        vsb vsbVar = this.I0;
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
                                    frameLayout.w = vsbVar;
                                    ne0 ne0Var = new ne0(context);
                                    frameLayout.a = ne0Var;
                                    ne0Var.setAspectFit(true);
                                    ne0Var.setLayerNum(1);
                                    frameLayout.addView(ne0Var, rxe.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    pp8 pp8Var = new pp8(1, null, context);
                                    frameLayout.n = pp8Var;
                                    pp8Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                                    pp8Var.setImageReceiver(ne0Var.getImageReceiver());
                                    frameLayout.addView(pp8Var, rxe.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View u72Var = new u72(context, (byte) 13);
                                    if (z) {
                                        v0 = zsb.p1(0.15f, -1);
                                    } else {
                                        v0 = zsb.v0(zsb.a7, vsbVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(v0);
                                    if (!z) {
                                        xtb.x(u72Var, colorDrawable, zsb.a7, vsbVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    co2 co2Var = new co2(colorDrawable, zsb.V0(context, 2131231235, zsb.v0(zsb.b7, vsbVar)), 0, 0);
                                    co2Var.x = true;
                                    u72Var.setBackground(co2Var);
                                    textView = u72Var;
                                }
                            } else {
                                zx2Var = new t47(vsbVar, context, z);
                            }
                        } else {
                            textView = new j59(vsbVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        xtb.X(textView2, zsb.z6, vsbVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    xtb.X(textView3, zsb.uf, null);
                    textView3.setTypeface(gl.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (ue6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!ue6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, rxe.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                zx2 zx2Var2 = new zx2(context);
                zx2Var2.setDelegate(new k47(this));
                zx2Var = zx2Var2;
            }
            textView = zx2Var;
        } else {
            j47 j47Var = new j47(context, vsbVar);
            j47Var.setIsDarkTheme(false);
            textView = j47Var;
        }
        return new vc9(textView);
    }
}
