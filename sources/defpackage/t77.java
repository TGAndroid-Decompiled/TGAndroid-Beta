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
public final class t77 extends zf9 implements kv7 {
    public Location A0;
    public ArrayList B0;
    public HashMap C0;
    public ro6 E;
    public String E0;
    public p77 F;
    public int F0;
    public String G;
    public ox6 G0;
    public r77 H;
    public gw1 H0;
    public r77 I;
    public final rxb I0;
    public ArrayList J;
    public ArrayList K;
    public final f9d K0;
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
    public final y77 W;
    public ro6 X;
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
    public f34 o0;
    public boolean p0;
    public rn6 q0;
    public final long r;
    public String r0;
    public final boolean s;
    public String s0;
    public String t0;
    public int u0;
    public int v0;
    public TLRPC.ChatFull w;
    public boolean w0;
    public final m4a x;
    public TLRPC.User x0;
    public ArrayList y;
    public boolean y0;
    public m77 z0;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public int f = wkc.t0;
    public boolean f0 = true;
    public boolean g0 = true;
    public boolean i0 = true;
    public boolean n0 = false;
    public final ArrayList D0 = new ArrayList();
    public final l77 J0 = new l77(this, new k77(this));
    public boolean M0 = false;
    public int N0 = -1;

    public t77(Context context, long j, long j2, y77 y77Var, rxb rxbVar, boolean z) {
        this.I0 = rxbVar;
        this.h = context;
        this.W = y77Var;
        this.n = j;
        this.s = z;
        this.r = j2;
        m4a m4aVar = new m4a(true);
        this.x = m4aVar;
        m4aVar.a = new ul4(this, (byte) 20);
        f9d f9dVar = (f9d) new xv0(ov7.f(this.f), this).b;
        f9dVar.b(ov7.Z0);
        f9dVar.b(ov7.z0);
        this.K0 = f9dVar;
        f9dVar.b(ov7.a2);
        f9dVar.b(ov7.b2);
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
    public final boolean D(bh9 bh9Var) {
        if ((this.x0 == null || this.i0) && this.B0 == null) {
            return true;
        }
        return false;
    }

    public final void E(TLRPC.Document document, String str) {
        String str2 = document.dc_id + "_" + document.id;
        HashMap hashMap = this.C0;
        if (hashMap == null || !hashMap.containsKey(str2)) {
            if (wkc.h(this.f).p() || !xa7.Y3(document)) {
                if (this.B0 == null) {
                    this.B0 = new ArrayList();
                    this.C0 = new HashMap();
                }
                this.B0.add(new s77(str, document));
                this.C0.put(str2, document);
                f34 f34Var = this.o0;
                if (f34Var != null) {
                    f34Var.a();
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
                if ((hashMap == null || !hashMap.containsKey(str2)) && (wkc.h(this.f).p() || !xa7.Y3(document))) {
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
                    this.B0.add(new s77(obj, document));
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
            s77 s77Var = (s77) this.B0.get(i);
            TLRPC.PhotoSize x = uf4.x(s77Var.a.thumbs, 90, false, null, false);
            if ((x instanceof TLRPC.TL_photoSize) || (x instanceof TLRPC.TL_photoSizeProgressive)) {
                uf4.H(this.f);
                if (!uf4.L(x, "webp", true, true).exists()) {
                    arrayList.add(uf4.s("webp", x));
                    uf4.H(this.f).X(qt5.c(x, s77Var.a), s77Var.b, "webp", 1, 1);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t77.J(int):java.lang.Object");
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
        return ((s77) this.B0.get(i)).b;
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
        l77 l77Var = this.J0;
        if (l77Var != null) {
            l77Var.o();
        }
        m77 m77Var = this.z0;
        if (m77Var != null) {
            bm.r(m77Var);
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
        t77 t77Var;
        gw1 gw1Var;
        TLRPC.Chat chat;
        this.u0 = 0;
        this.J0.o();
        y77 y77Var = this.W;
        if (user != null && user.bot && user.bot_inline_placeholder != null) {
            this.x0 = user;
            long j = user.id;
            if (j != this.T) {
                this.U = null;
                this.T = j;
            }
            gw1 gw1Var2 = this.H0;
            if (gw1Var2 != null && (chat = gw1Var2.e) != null) {
                boolean t = bf2.t(chat);
                this.i0 = t;
                if (!t) {
                    f();
                    y77Var.a(true);
                    return;
                }
            }
            if (this.x0.bot_inline_geo) {
                SharedPreferences sharedPreferences = ij7.s1(this.f).Z3;
                if (!sharedPreferences.getBoolean("inlinegeo_" + this.x0.id, false) && (gw1Var = this.H0) != null && gw1Var.getParentActivity() != null) {
                    TLRPC.User user2 = this.x0;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.H0.getParentActivity());
                    String M0 = fi6.M0(2131745057, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = fi6.M0(2131745058, null);
                    boolean[] zArr = new boolean[1];
                    t77Var = this;
                    alertDialog$Builder.j(fi6.M0(2131747473, null), new ww2(t77Var, zArr, user2, false, (byte) 19));
                    alertDialog$Builder.g(fi6.M0(2131752564, null), new et6(t77Var, zArr, (byte) 9));
                    t77Var.H0.showDialog(deVar, new bg(t77Var, zArr, (byte) 11));
                } else {
                    t77Var = this;
                    t77Var.G();
                }
            } else {
                t77Var = this;
            }
        } else {
            t77Var = this;
            t77Var.x0 = null;
            t77Var.U = null;
            t77Var.i0 = true;
        }
        if (t77Var.x0 == null) {
            t77Var.w0 = true;
            t77Var.U = null;
            return;
        }
        if (y77Var != null) {
            y77Var.b(true);
        }
        t77Var.T(true, t77Var.x0, t77Var.s0, "");
    }

    public final void S(String str, String str2) {
        String str3;
        String str4;
        String str5;
        TLRPC.User user = this.x0;
        if (user == null || (str4 = user.username) == null || !str4.equals(str) || (str5 = this.s0) == null || !str5.equals(str2)) {
            TLRPC.User user2 = this.x0;
            y77 y77Var = this.W;
            if (user2 != null) {
                if (!this.i0 && str != null && str2 != null) {
                    return;
                }
                y77Var.a(false);
            }
            m77 m77Var = this.z0;
            if (m77Var != null) {
                bm.r(m77Var);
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
                if (y77Var != null) {
                    y77Var.b(false);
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
                if (y77Var != null) {
                    y77Var.b(false);
                    return;
                }
                return;
            }
            if (y77Var != null) {
                if (this.x0 != null) {
                    y77Var.b(true);
                } else if (str.equals("gif")) {
                    this.r0 = "gif";
                    y77Var.b(false);
                }
            }
            ij7 s1 = ij7.s1(this.f);
            wl7 a0 = wl7.a0(this.f);
            this.s0 = str2;
            m77 m77Var2 = new m77(this, str2, str, s1, a0);
            this.z0 = m77Var2;
            bm.g3(m77Var2, 400L);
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
                    zs8.A("_", str2, "_", sb);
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
                    wl7 a0 = wl7.a0(this.f);
                    j77 j77Var = new j77(this, str, z, user, str2, a0, sb2);
                    long j = user.id;
                    if (j != this.T) {
                        this.U = null;
                        this.T = j;
                    }
                    if (z) {
                        a0.N(sb2, j77Var);
                        return;
                    }
                    TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                    tL_messages_getInlineBotResults.bot = ij7.s1(this.f).q1(user);
                    tL_messages_getInlineBotResults.query = str;
                    tL_messages_getInlineBotResults.offset = str2;
                    if (user.bot_inline_geo && (location = this.A0) != null && location.getLatitude() != -1000.0d) {
                        tL_messages_getInlineBotResults.flags |= 1;
                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                        tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                        tL_inputGeoPoint.lat = bm.c0(this.A0.getLatitude());
                        tL_messages_getInlineBotResults.geo_point._long = bm.c0(this.A0.getLongitude());
                    }
                    if (ri3.B(this.n)) {
                        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        tL_messages_getInlineBotResults.peer = ij7.s1(this.f).j1(this.n);
                    }
                    this.v0 = ConnectionsManager.getInstance(this.f).sendRequest(tL_messages_getInlineBotResults, j77Var, 2);
                    return;
                }
                return;
            }
            this.s0 = null;
            return;
        }
        y77 y77Var = this.W;
        if (y77Var != null) {
            y77Var.b(false);
        }
    }

    public final void U(java.lang.CharSequence r29, int r30, java.util.ArrayList r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t77.U(java.lang.CharSequence, int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void V(TLRPC.ChatFull chatFull) {
        gw1 gw1Var;
        TLRPC.Chat chat;
        this.f = wkc.t0;
        this.w = chatFull;
        if (!this.i0 && this.x0 != null && (gw1Var = this.H0) != null && (chat = gw1Var.e) != null) {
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

    public final void W(ro6 ro6Var, ArrayList arrayList, boolean z) {
        this.y = arrayList;
        if (!this.d || !this.e) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TLObject tLObject = (TLObject) it.next();
                if ((tLObject instanceof TLRPC.Chat) && !this.e) {
                    it.remove();
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (user.bot || klc.C(user.id)) {
                        it.remove();
                    }
                }
            }
        }
        this.E = ro6Var;
        rn6 rn6Var = this.q0;
        if (rn6Var != null) {
            bm.r(rn6Var);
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
        ox6 ox6Var;
        boolean z = false;
        if (i != ov7.a2 && i != ov7.b2) {
            if (i == ov7.Z0) {
                ox6 ox6Var2 = this.G0;
                if (ox6Var2 != null) {
                    bm.f3(ox6Var2);
                    this.G0 = null;
                    return;
                }
                return;
            } else if (i == ov7.z0 && ((Integer) objArr[0]).intValue() == 0 && (ox6Var = this.G0) != null) {
                bm.f3(ox6Var);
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
        iy6 iy6Var;
        String str;
        String str2;
        int i = this.N0;
        y77 y77Var = this.W;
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
                        if (!(obj instanceof z99)) {
                            if (obj != obj2 && ((!(obj instanceof s77) || !(obj2 instanceof s77) || ((s77) obj).a != ((s77) obj2).a) && ((!(obj instanceof TLRPC.User) || !(obj2 instanceof TLRPC.User) || ((TLRPC.User) obj).id != ((TLRPC.User) obj2).id) && ((!(obj instanceof TLRPC.Chat) || !(obj2 instanceof TLRPC.Chat) || ((TLRPC.Chat) obj).id != ((TLRPC.Chat) obj2).id) && (!(obj instanceof String) || !(obj2 instanceof String) || !obj.equals(obj2)))))) {
                                if ((obj instanceof iy6) && (obj2 instanceof iy6) && (str = (iy6Var = (iy6) obj).b) != null) {
                                    iy6 iy6Var2 = (iy6) obj2;
                                    if (str.equals(iy6Var2.b) && (str2 = iy6Var.a) != null && str2.equals(iy6Var2.a)) {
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
            if (z && y77Var != null) {
                y77Var.c();
            }
            this.L0 = objArr;
            return;
        }
        if (y77Var != null) {
            this.N0 = K();
            y77Var.c();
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
    public final void t(bh9 bh9Var, int i) {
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
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        if (i3 == 4) {
            ocb ocbVar = (ocb) view;
            if (i2 >= 0 && i2 < this.B0.size()) {
                s77 s77Var = (s77) this.B0.get(i2);
                TLRPC.Document document = s77Var.a;
                Object obj = s77Var.b;
                tt8 tt8Var = ocbVar.n;
                mf0 mf0Var = ocbVar.a;
                ocbVar.c = obj;
                boolean Y3 = xa7.Y3(document);
                ocbVar.s = Y3;
                if (Y3) {
                    tt8Var.setColor(vxb.v0(null, vxb.X5, false));
                    tt8Var.I = true;
                    tt8Var.J = false;
                    tt8Var.invalidate();
                }
                TLRPC.PhotoSize x = uf4.x(document.thumbs, 90, false, null, false);
                aqb f2 = is3.f(document, vxb.U6, 1.0f, ocbVar.w);
                if (xa7.p(document)) {
                    if (f2 != null) {
                        mf0Var.o(qt5.b(document), "80_80", null, f2, ocbVar.c);
                        f = 1.0f;
                    } else if (x != null) {
                        f = 1.0f;
                        mf0Var.j(qt5.b(document), "80_80", qt5.c(x, document), null, 0, ocbVar.c);
                    } else {
                        f = 1.0f;
                        mf0Var.o(qt5.b(document), "80_80", null, null, ocbVar.c);
                    }
                } else {
                    f = 1.0f;
                    if (f2 != null) {
                        if (x != null) {
                            mf0Var.o(qt5.c(x, document), null, "webp", f2, ocbVar.c);
                        } else {
                            mf0Var.o(qt5.b(document), null, "webp", f2, ocbVar.c);
                        }
                    } else {
                        mf0Var.o(qt5.c(x, document), null, "webp", null, ocbVar.c);
                    }
                }
                ocbVar.b = document;
                Drawable background = ocbVar.getBackground();
                if (background != null) {
                    background.setAlpha(230);
                    xyb.x(ocbVar, background, vxb.nf, null, PorterDuff.Mode.MULTIPLY);
                }
                if (ocbVar.s) {
                    ocbVar.r = true;
                } else {
                    ocbVar.r = false;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tt8Var.getLayoutParams();
                if (!wkc.h(wkc.t0).p()) {
                    int M = bm.M(24.0f);
                    layoutParams.width = M;
                    layoutParams.height = M;
                    layoutParams.gravity = 81;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    tt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                } else {
                    int M2 = bm.M(16.0f);
                    layoutParams.width = M2;
                    layoutParams.height = M2;
                    layoutParams.gravity = 85;
                    layoutParams.bottomMargin = bm.M(8.0f);
                    layoutParams.rightMargin = bm.M(8.0f);
                    tt8Var.setPadding(bm.M(f), bm.M(f), bm.M(f), bm.M(f));
                }
                tt8Var.setLocked(!wkc.h(wkc.t0).p());
                bm.W3(tt8Var, ocbVar.r, 0.9f, true, false);
                ocbVar.invalidate();
                ocbVar.setClearsInputField(true);
            }
        } else if (i3 == 3) {
            TextView textView = (TextView) view;
            TLRPC.Chat chat = this.H0.e;
            if (chat != null) {
                if (!bf2.N(chat) && (tL_chatBannedRights = chat.default_banned_rights) != null && tL_chatBannedRights.send_inline) {
                    textView.setText(fi6.M0(2131749282, null));
                } else if (bm.E1(chat.banned_rights)) {
                    textView.setText(fi6.M0(2131753952, null));
                } else {
                    textView.setText(fi6.a0("AttachInlineRestricted", null, 2131753953, fi6.v(chat.banned_rights.until_date)));
                }
            }
        } else if (i3 == 5) {
            v99 v99Var = (v99) view;
            ArrayList arrayList = this.N;
            if (arrayList != null && i2 >= 0 && i2 < arrayList.size()) {
                v99Var.a((z99) this.N.get(i2), this.M, false);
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
                    mz2 mz2Var = (mz2) view;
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
                    mz2Var.e(botInlineResult, user2, z4, z2, z3, "gif".equals(this.r0));
                }
            } else if (i3 == 6) {
                r77 r77Var = (r77) view;
                int i4 = i2 + 2;
                if (i4 == 0) {
                    this.H = r77Var;
                } else {
                    this.I = r77Var;
                }
                TLRPC.Chat chat2 = this.m0;
                if (chat2 == null && (gw1Var = this.H0) != null) {
                    chat2 = gw1Var.e;
                }
                r77Var.a(i4, str3, chat2);
            } else if (i3 == 7) {
            } else {
                h77 h77Var = (h77) view;
                ArrayList arrayList3 = this.y;
                if (arrayList3 != null) {
                    TLObject tLObject = (TLObject) arrayList3.get(i2);
                    if (tLObject instanceof TLRPC.User) {
                        h77Var.setUser((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        h77Var.setChat((TLRPC.Chat) tLObject);
                    }
                } else {
                    ArrayList arrayList4 = this.J;
                    if (arrayList4 != null && i2 >= 0 && i2 < arrayList4.size()) {
                        h77Var.setText((String) this.J.get(i2));
                    } else {
                        ArrayList arrayList5 = this.O;
                        if (arrayList5 != null && i2 >= 0 && i2 < arrayList5.size()) {
                            h77Var.setEmojiSuggestion((iy6) this.O.get(i2));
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
                                ac acVar = h77Var.b;
                                TextView textView2 = h77Var.c;
                                ad0 ad0Var = h77Var.d;
                                h77Var.a();
                                mf0 mf0Var2 = h77Var.a;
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
                                    ip2 ip2Var = new ip2(2131231950, 0);
                                    ip2Var.a(vxb.u6);
                                    ip2Var.n = 1;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
                                    spannableStringBuilder.append((CharSequence) " *");
                                    spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    acVar.setText(spannableStringBuilder);
                                } else {
                                    acVar.setText(str4);
                                }
                                textView2.setText(oy3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        }
                    }
                }
                h77Var.setDivider(false);
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        mz2 mz2Var;
        int i2;
        int u0;
        rxb rxbVar = this.I0;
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
                                    frameLayout.w = rxbVar;
                                    mf0 mf0Var = new mf0(context);
                                    frameLayout.a = mf0Var;
                                    mf0Var.setAspectFit(true);
                                    mf0Var.setLayerNum(1);
                                    frameLayout.addView(mf0Var, x2f.d(66, 66.0f, 1, 0.0f, 5.0f, 0.0f, 0.0f));
                                    frameLayout.setFocusable(true);
                                    tt8 tt8Var = new tt8(1, null, context);
                                    frameLayout.n = tt8Var;
                                    tt8Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                                    tt8Var.setImageReceiver(mf0Var.getImageReceiver());
                                    frameLayout.addView(tt8Var, x2f.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
                                    textView = frameLayout;
                                } else {
                                    View n82Var = new n82(context, (byte) 13);
                                    if (z) {
                                        u0 = vxb.p1(0.15f, -1);
                                    } else {
                                        u0 = vxb.u0(vxb.U6, rxbVar);
                                    }
                                    ColorDrawable colorDrawable = new ColorDrawable(u0);
                                    if (!z) {
                                        xyb.x(n82Var, colorDrawable, vxb.U6, rxbVar, PorterDuff.Mode.SRC_IN);
                                    }
                                    lp2 lp2Var = new lp2(colorDrawable, vxb.V0(context, 2131231235, vxb.u0(vxb.V6, rxbVar)), 0, 0);
                                    lp2Var.x = true;
                                    n82Var.setBackground(lp2Var);
                                    textView = n82Var;
                                }
                            } else {
                                mz2Var = new r77(rxbVar, context, z);
                            }
                        } else {
                            textView = new v99(rxbVar, context, false);
                        }
                    } else {
                        TextView textView2 = new TextView(context);
                        textView2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                        textView2.setTextSize(1, 14.0f);
                        xyb.X(textView2, vxb.t6, rxbVar);
                        textView = textView2;
                    }
                } else {
                    ?? frameLayout2 = new FrameLayout(context);
                    TextView textView3 = new TextView(context);
                    frameLayout2.a = textView3;
                    textView3.setTextSize(1, 15.0f);
                    xyb.X(textView3, vxb.of, null);
                    textView3.setTypeface(bm.o());
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setMaxLines(1);
                    if (fi6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView3.setGravity(i2);
                    if (!fi6.a0) {
                        i3 = 3;
                    }
                    frameLayout2.addView(textView3, x2f.d(-2, -2.0f, i3 | 16, 14.0f, 0.0f, 14.0f, 0.0f));
                    textView = frameLayout2;
                }
            } else {
                mz2 mz2Var2 = new mz2(context);
                mz2Var2.setDelegate(new i77(this));
                mz2Var = mz2Var2;
            }
            textView = mz2Var;
        } else {
            h77 h77Var = new h77(context, rxbVar);
            h77Var.setIsDarkTheme(false);
            textView = h77Var;
        }
        return new bh9(textView);
    }
}
