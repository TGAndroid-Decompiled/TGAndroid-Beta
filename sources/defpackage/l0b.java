package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$CC;
import j$.util.Comparator$EL;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class l0b {
    public static volatile l0b[][] S = (l0b[][]) Array.newInstance(l0b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance(Object.class, 2, 4);
    public boolean A;
    public j0b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public g0b N;
    public final int a;
    public final boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public long g;
    public boolean h;
    public boolean i;
    public ArrayList j;
    public boolean k;
    public boolean l;
    public ArrayList m;
    public boolean n;
    public boolean o;
    public ArrayList p;
    public String w;
    public boolean x;
    public boolean y;
    public xxc f = zbi.b(0);
    public final ArrayList[] q = {new ArrayList(), new ArrayList(), new ArrayList()};
    public final boolean[] r = new boolean[3];
    public final String[] s = new String[3];
    public final boolean[] t = new boolean[3];
    public final boolean[] u = new boolean[3];
    public final ArrayList v = new ArrayList();
    public final ArrayList z = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ArrayList J = new ArrayList();
    public final LongSparseArray K = new LongSparseArray();
    public final LongSparseArray L = new LongSparseArray();
    public final ConcurrentHashMap M = new ConcurrentHashMap();
    public final ConcurrentHashMap O = new ConcurrentHashMap();
    public final ConcurrentHashMap P = new ConcurrentHashMap();
    public final Set Q = Collections.newSetFromMap(new ConcurrentHashMap());
    public final ConcurrentHashMap R = new ConcurrentHashMap();

    static {
        for (int i = 0; i < 2; i++) {
            for (int i2 = 0; i2 < 4; i2++) {
                T[i][i2] = new Object();
            }
        }
    }

    public l0b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static wue F() {
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            return T2.getResourceProvider();
        }
        return null;
    }

    public static l0b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, wk wkVar) {
        if (wkVar == null || u(i, wkVar.a).p().b >= wkVar.b) {
            return true;
        }
        return false;
    }

    public static void c(String str) {
        j41 Y;
        e R = LaunchActivity.R();
        if (R != null && R.visibleDialog == null) {
            Y = j41.b0(R);
        } else {
            Y = j41.Y();
        }
        Y.Q(2131624012, 36, j41.W(str)).j();
    }

    public static void d0(Context context, wue wueVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        String M0 = rf6.M0(2131744478, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131744479, null);
        c50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public static boolean h(etc etcVar, etc etcVar2) {
        int i = etcVar.flags;
        if ((i & 2048) == 0 || (etcVar2.flags & 2048) == 0 || etcVar.saved_id != etcVar2.saved_id) {
            if ((i & 8) != 0 && (etcVar2.flags & 8) != 0 && etcVar.msg_id == etcVar2.msg_id) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static hwc i(ArrayList arrayList, Class cls) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hwc hwcVar = (hwc) obj;
                if (cls.isInstance(hwcVar)) {
                    return (hwc) cls.cast(hwcVar);
                }
            }
            return null;
        }
        return null;
    }

    public static ArrayList j(ArrayList arrayList, Class cls) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hwc hwcVar = (hwc) obj;
            if (cls.isInstance(hwcVar)) {
                arrayList2.add((hwc) cls.cast(hwcVar));
            }
        }
        return arrayList2;
    }

    public static long l(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
            return ((TLRPC.TL_messages_sendMessage) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof wee) {
            return ((wee) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof vee) {
            return ((vee) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof c9e) {
            c9e c9eVar = (c9e) tLObject;
            return c9eVar.allow_paid_stars / c9eVar.id.size();
        } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            return ((TLRPC.TL_messages_sendMedia) tLObject).allow_paid_stars;
        } else {
            return 0L;
        }
    }

    public static Context q(e eVar) {
        if (eVar != null && eVar.getContext() != null) {
            return eVar.getContext();
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && !launchActivity.isFinishing()) {
            return LaunchActivity.N1;
        }
        if (a.b != null) {
            return a.b;
        }
        return null;
    }

    public static l0b t(int i) {
        return v(i, false);
    }

    public static l0b u(int i, xk xkVar) {
        boolean z;
        if (xkVar == xk.b) {
            z = true;
        } else {
            z = false;
        }
        return v(i, z);
    }

    public static l0b v(int i, boolean z) {
        l0b l0bVar;
        l0b l0bVar2 = S[z ? 1 : 0][i];
        if (l0bVar2 == null) {
            synchronized (T[z ? 1 : 0][i]) {
                l0bVar = S[z ? 1 : 0][i];
                if (l0bVar == null) {
                    l0b[] l0bVarArr = S[z ? 1 : 0];
                    l0b l0bVar3 = new l0b(i, z);
                    l0bVarArr[i] = l0bVar3;
                    l0bVar = l0bVar3;
                }
            }
            return l0bVar;
        }
        return l0bVar2;
    }

    public final long A(int i, long j) {
        j0b j0bVar = this.B;
        if (j0bVar != null) {
            e0b e0bVar = j0bVar.a;
            if (e0bVar.a == j && e0bVar.b == i && j0bVar.l) {
                return j0bVar.h;
            }
            return 0L;
        }
        return 0L;
    }

    public final long B(z77 z77Var) {
        fac facVar;
        if (z77Var != null && (facVar = z77Var.k) != null) {
            if ((facVar.isThreadMessage || z77Var.y3()) && z77Var.k.fwd_from != null) {
                return A(z77Var.k.fwd_from.saved_from_msg_id, z77Var.d1());
            }
            return A(z77Var.j1(), z77.E0(z77Var.k));
        }
        return 0L;
    }

    public final b0b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        b0b b0bVar = (b0b) longSparseArray.get(j);
        if (b0bVar == null && z) {
            b0b b0bVar2 = new b0b(this.a, j);
            longSparseArray.put(j, b0bVar2);
            return b0bVar2;
        }
        return b0bVar;
    }

    public final c0b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        c0b c0bVar = (c0b) longSparseArray.get(j);
        if (c0bVar == null && z) {
            c0b c0bVar2 = new c0b(this.a, j, true);
            longSparseArray.put(j, c0bVar2);
            return c0bVar2;
        }
        return c0bVar;
    }

    public final void E(fwc fwcVar, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, yjf yjfVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        wue F = F();
        if (fwcVar != null && context != null) {
            if (!this.e) {
                o(new bu0(this, yjfVar, fwcVar, j, tL_textWithEntities, z, (byte) 8));
                return;
            }
            ?? tLObject = new TLObject();
            tLObject.slug = fwcVar.slug;
            tLObject.to_id = gg7.w1(this.a).n1(j);
            tLObject.ton = this.b;
            tLObject.message = tL_textWithEntities;
            tLObject.show_name = !z;
            ?? tLMethod = new TLMethod();
            JSONObject u = cy0.u(F, false);
            if (u != null) {
                ?? tLObject2 = new TLObject();
                tLMethod.theme_params = tLObject2;
                tLObject2.data = u.toString();
            }
            tLMethod.invoice = tLObject;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new boa(this, yjfVar, (byte) 7));
        }
    }

    public final fwc G(long j) {
        U();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                fwc fwcVar = (fwc) arrayList.get(i);
                if (fwcVar.id == j) {
                    return fwcVar;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final void H(long j, yjf yjfVar) {
        lrd lrdVar = (lrd) this.M.get(Long.valueOf(j));
        if (lrdVar != null) {
            yjfVar.a(lrdVar);
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ec7(this, j, yjfVar, (byte) 17));
    }

    public final void J(y5c y5cVar, yjf yjfVar) {
        bf bfVar = new bf(3, null, a.b);
        bfVar.r(200L);
        the theVar = new the();
        theVar.stargift.add(y5cVar);
        ConnectionsManager.getInstance(this.a).sendRequest(theVar, new gv0(this, bfVar, y5cVar, yjfVar, (byte) 22));
    }

    public final boolean K(int i) {
        if (this.e && !this.q[i].isEmpty()) {
            return true;
        }
        return false;
    }

    public final void L() {
        this.e = false;
        m();
        this.e = true;
    }

    public final void M(long j) {
        c0b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        b0b b0bVar = (b0b) this.K.get(j);
        if (b0bVar != null) {
            b0bVar.g();
        }
    }

    public final void N(t8d t8dVar) {
        if (t8dVar != null) {
            long j = t8dVar.id;
            c0b D = D(j, false);
            if (D != null && D.n != t8dVar.stargifts_count) {
                D.k(false);
            }
            b0b b0bVar = (b0b) this.K.get(j);
            if (b0bVar != null) {
                b0bVar.g();
            }
        }
    }

    public final void O(String str) {
        boolean z;
        if (!TextUtils.isEmpty(str)) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.L;
                if (i >= longSparseArray.size()) {
                    break;
                }
                if (((c0b) longSparseArray.valueAt(i)).j(str)) {
                    arrayList.add(Long.valueOf(longSparseArray.keyAt(i)));
                }
                i++;
            }
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray2 = this.K;
                if (i2 >= longSparseArray2.size()) {
                    break;
                }
                b0b b0bVar = (b0b) longSparseArray2.valueAt(i2);
                c0b c0bVar = b0bVar.g;
                if (c0bVar != null && c0bVar.j(str)) {
                    z = true;
                } else {
                    z = false;
                }
                for (c0b c0bVar2 : b0bVar.h.values()) {
                    if (!z && !c0bVar2.j(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                if (z && !arrayList.contains(Long.valueOf(longSparseArray2.keyAt(i2)))) {
                    arrayList.add(Long.valueOf(longSparseArray2.keyAt(i2)));
                }
                i2++;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                M(((Long) arrayList.get(i3)).longValue());
            }
        }
    }

    public final void P() {
        if (this.x) {
            return;
        }
        this.v.clear();
        this.w = null;
        this.x = false;
        this.y = false;
        V();
    }

    public final void Q(boolean z) {
        for (int i = 0; i < 3; i++) {
            boolean[] zArr = this.t;
            if (!zArr[i]) {
                this.q[i].clear();
                this.s[i] = null;
                zArr[i] = false;
                this.u[i] = false;
                if (z) {
                    W(i);
                }
            }
        }
    }

    public final void S(ArrayList arrayList, Integer num, Long l, ArrayList arrayList2, ArrayList arrayList3) {
        int i = this.a;
        gg7.w1(i).o4(arrayList2, true);
        gg7.w1(i).h4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new vn((byte) 14)), new vn((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$CC.comparingInt(new vn((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        ws7.f(i).k(ws7.L3, new Object[0]);
        U();
    }

    public final void T(nrd nrdVar) {
        this.C = false;
        this.D = true;
        boolean z = nrdVar instanceof ord;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (z) {
            ord ordVar = (ord) nrdVar;
            gg7.w1(i).o4(ordVar.users, false);
            gg7.w1(i).h4(ordVar.chats, false);
            wi7.c0(i).s1(ordVar.users, ordVar.chats, true, true);
            arrayList.clear();
            arrayList.addAll(ordVar.gifts);
            ArrayList arrayList2 = this.J;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            Collections.sort(arrayList2, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new vn((byte) 17)), new vn((byte) 18)));
            ArrayList arrayList3 = this.I;
            arrayList3.clear();
            arrayList3.addAll(arrayList);
            Collections.sort(arrayList3, Comparator$CC.comparingInt(new vn((byte) 19)));
            this.F = ordVar.hash;
            this.G = System.currentTimeMillis();
            ws7.f(i).k(ws7.L3, new Object[0]);
            ArrayList<fwc> arrayList4 = ordVar.gifts;
            int i2 = this.F;
            long j = this.G;
            wi7 c0 = wi7.c0(i);
            c0.a.b(new lh7(c0, arrayList4, i2, j));
        } else if (nrdVar instanceof prd) {
            int i3 = this.F;
            long currentTimeMillis = System.currentTimeMillis();
            this.G = currentTimeMillis;
            wi7 c02 = wi7.c0(i);
            c02.a.b(new lh7(c02, arrayList, i3, currentTimeMillis));
        }
    }

    public final void U() {
        if (!this.C) {
            if (!this.D || System.currentTimeMillis() - this.G >= 60000) {
                this.C = true;
                boolean z = this.E;
                int i = this.a;
                if (!z) {
                    uv9 uv9Var = new uv9(this, (byte) 19);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    wi7 c0 = wi7.c0(i);
                    c0.a.b(new iza(c0, arrayList3, arrayList2, arrayList, uv9Var, (byte) 1));
                    return;
                }
                int i2 = this.F;
                pk9 pk9Var = new pk9(this, (byte) 14);
                ?? tLMethod = new TLMethod();
                tLMethod.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new oka(pk9Var, (byte) 1));
            }
        }
    }

    public final void V() {
        if (!this.b && !this.x && !this.y) {
            this.x = true;
            ?? tLMethod = new TLMethod();
            tLMethod.peer = new TLObject();
            String str = this.w;
            tLMethod.offset = str;
            if (str == null) {
                tLMethod.offset = "";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new oza(this, (byte) 0));
        }
    }

    public final void W(int i) {
        boolean z;
        boolean[] zArr = this.t;
        if (!zArr[i] && !this.u[i]) {
            boolean z2 = true;
            zArr[i] = true;
            ?? tLMethod = new TLMethod();
            tLMethod.ton = this.b;
            tLMethod.peer = new TLObject();
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            tLMethod.inbound = z;
            if (i != 2) {
                z2 = false;
            }
            tLMethod.outbound = z2;
            String str = this.s[i];
            tLMethod.offset = str;
            if (str == null) {
                tLMethod.offset = "";
            }
            tLMethod.limit = 50;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new f22(this, i, (byte) 6));
        }
    }

    public final void X(defpackage.z77 r38, defpackage.g2c r39, defpackage.kqd r40, java.lang.Runnable r41, defpackage.yjf r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0b.X(z77, g2c, kqd, java.lang.Runnable, yjf):void");
    }

    public final void Y(final z77 z77Var, final g2c g2cVar, final kqd kqdVar, final yjf yjfVar) {
        long j;
        String str;
        s8d b2;
        jfc jfcVar;
        bnc bncVar;
        if (kqdVar != null) {
            final Context context = a.b;
            final wue F = F();
            if (context == null) {
                return;
            }
            ArrayList<i9c> arrayList = kqdVar.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                i9c i9cVar = arrayList.get(i);
                i++;
                j2 += i9cVar.amount;
            }
            if (z77Var != null) {
                fac facVar = z77Var.k;
                if (facVar != null && (jfcVar = facVar.fwd_from) != null && (bncVar = jfcVar.from_id) != null) {
                    j = nth.n(bncVar);
                } else {
                    j = z77.E0(facVar);
                }
                if (j < 0 && z77Var.d1() > 0 && (b2 = gg7.w1(this.a).b2(Long.valueOf(z77Var.d1()))) != null && b2.bot) {
                    j = b2.id;
                }
            } else {
                j = kqdVar.bot_id;
            }
            final long j3 = j;
            int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            int i3 = this.a;
            if (i2 >= 0) {
                str = iif.r(gg7.w1(i3).b2(Long.valueOf(j3)));
            } else {
                iqb O0 = gg7.w1(i3).O0(Long.valueOf(-j3));
                if (O0 == null) {
                    str = "";
                } else {
                    str = O0.title;
                }
            }
            final String str2 = str;
            final String str3 = kqdVar.title;
            final int i4 = kqdVar.invoice.subscription_period;
            ?? tLMethod = new TLMethod();
            tLMethod.form_id = kqdVar.form_id;
            tLMethod.invoice = g2cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final jxb jxbVar) {
                    final l0b l0bVar = l0b.this;
                    final yjf yjfVar2 = yjfVar;
                    final z77 z77Var2 = z77Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i5 = i4;
                    final String str5 = str3;
                    final g2c g2cVar2 = g2cVar;
                    final long j5 = j3;
                    final wue wueVar = F;
                    final kqd kqdVar2 = kqdVar;
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.cza.run():void");
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, bsb bsbVar, rjf rjfVar) {
        if (bsbVar != null && bsbVar.subscription_pricing != null) {
            Context context = a.b;
            wue F = F();
            if (context != null) {
                long j = bsbVar.subscription_pricing.amount;
                String str2 = bsbVar.title;
                ?? tLObject = new TLObject();
                tLObject.hash = str;
                ?? tLMethod = new TLMethod();
                tLMethod.form_id = bsbVar.subscription_form_id;
                tLMethod.invoice = tLObject;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new zc7(this, rjfVar, j, str2, context, F, bsbVar, str));
            }
        }
    }

    public final boolean a(TLMethod tLMethod, ArrayList arrayList, Runnable runnable) {
        if (arrayList == null || arrayList.isEmpty() || l(tLMethod) <= 0) {
            return true;
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int j1 = ((z77) obj).j1();
            hashSet.add(Integer.valueOf(j1));
            if (this.Q.remove(Integer.valueOf(j1))) {
                this.R.put(Integer.valueOf(j1), new lea(this, hashSet, runnable, (byte) 22));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        r5f r5fVar = gg7.w1(i).m4;
        fyb g = r5fVar.g(j, j2);
        if (g != null) {
            g.nopaid_messages_exception = z;
            bm6 bm6Var = r5fVar.a;
            if (((ArrayList) bm6Var.f(j)) != null) {
                r5fVar.getMessagesStorage().I1(r5fVar.getConnectionsManager().getCurrentTime(), -j, (List) bm6Var.f(j), true);
            }
            ws7.f(i).k(ws7.U3, Long.valueOf(j2));
        }
    }

    public final void b(defpackage.z77 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0b.b(z77):void");
    }

    public final void b0(nxc nxcVar) {
        if (nxcVar != null && !TextUtils.isEmpty(nxcVar.slug)) {
            int i = 0;
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = this.L;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((c0b) longSparseArray.valueAt(i2)).p(nxcVar);
                i2++;
            }
            while (true) {
                LongSparseArray longSparseArray2 = this.K;
                if (i < longSparseArray2.size()) {
                    b0b b0bVar = (b0b) longSparseArray2.valueAt(i);
                    c0b c0bVar = b0bVar.g;
                    if (c0bVar != null) {
                        c0bVar.p(nxcVar);
                    }
                    for (c0b c0bVar2 : b0bVar.h.values()) {
                        c0bVar2.p(nxcVar);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final defpackage.j0b c0(final defpackage.z77 r20, final defpackage.wu1 r21, final long r22, boolean r24, boolean r25, final java.lang.Long r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0b.c0(z77, wu1, long, boolean, boolean, java.lang.Long):j0b");
    }

    public final void d(Activity activity, jyc jycVar, rjf rjfVar, h4c h4cVar) {
        boolean z;
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!gg7.w1(i).n5()) {
            e R = LaunchActivity.R();
            if (R != null && R.getContext() != null) {
                d0(R.getContext(), R.getResourceProvider());
                return;
            } else {
                d0(activity, null);
                return;
            }
        }
        if (gg7.w1(this.a).r4.B0.f && h4cVar != null) {
            z = true;
        } else {
            z = false;
        }
        if ((n21.b() || !wj0.h().j()) && !z) {
            ?? tLObject = new TLObject();
            tLObject.stars = jycVar.stars;
            tLObject.amount = jycVar.amount;
            tLObject.currency = jycVar.currency;
            tLObject.spend_purpose_peer = h4cVar;
            ?? tLObject2 = new TLObject();
            tLObject2.purpose = tLObject;
            ?? tLMethod = new TLMethod();
            JSONObject u = cy0.u(F(), false);
            if (u != null) {
                ?? tLObject3 = new TLObject();
                tLMethod.theme_params = tLObject3;
                tLObject3.data = u.toString();
            }
            tLMethod.invoice = tLObject2;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new z78(this, rjfVar, (Object) tLObject2, (byte) 23));
        } else if (!wj0.h().j()) {
            rjfVar.a(Boolean.FALSE, "INVOICE DISABLED");
        } else {
            ?? tLObject4 = new TLObject();
            tLObject4.stars = jycVar.stars;
            tLObject4.currency = jycVar.currency;
            tLObject4.amount = jycVar.amount;
            ?? obj = new Object();
            obj.b = "inapp";
            obj.a = jycVar.store_product;
            l59 a = obj.a();
            qe4.b("StarsController.buy starts queryProductDetails");
            wj0.h().o(Arrays.asList(a), new zu(rjfVar, (Object) tLObject4, jycVar, activity, (byte) 25));
        }
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final rjf rjfVar) {
        int i;
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wue F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof qpc)) && context2 != null) {
            if (!this.e) {
                o(new fd7(this, rjfVar, j, tLObject, tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (tLObject instanceof qpc) {
                i = ((qpc) tLObject).months;
            } else {
                return;
            }
            final String k = nth.k(this.a, j);
            final ?? tLObject2 = new TLObject();
            tLObject2.user_id = gg7.w1(this.a).s1(j);
            tLObject2.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tLObject2.flags |= 1;
                tLObject2.message = tL_textWithEntities;
            }
            ?? tLMethod = new TLMethod();
            JSONObject u = cy0.u(F, false);
            if (u != null) {
                ?? tLObject3 = new TLObject();
                tLMethod.theme_params = tLObject3;
                tLObject3.data = u.toString();
            }
            tLMethod.invoice = tLObject2;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject4, final jxb jxbVar) {
                    final l0b l0bVar = l0b.this;
                    final rjf rjfVar2 = rjfVar;
                    final l2c l2cVar = tLObject2;
                    final Context context3 = context2;
                    final wue wueVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject5 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject6 = tLObject4;
                            boolean z2 = tLObject6 instanceof kqd;
                            final rjf rjfVar3 = rjfVar2;
                            if (!z2) {
                                jxb jxbVar2 = jxbVar;
                                if (jxbVar2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = jxbVar2.text;
                                }
                                l0b.c(str2);
                                rjfVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            kqd kqdVar = (kqd) tLObject6;
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.form_id = kqdVar.form_id;
                            tLMethod2.invoice = l2cVar;
                            ArrayList<i9c> arrayList = kqdVar.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                i9c i9cVar = arrayList.get(i2);
                                i2++;
                                j3 += i9cVar.amount;
                            }
                            final l0b l0bVar2 = l0b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(l0bVar2.a);
                            final Context context4 = context3;
                            final wue wueVar2 = wueVar;
                            final String str3 = str;
                            final long j4 = j2;
                            final TLObject tLObject7 = tLObject5;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tLMethod2, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject8, final jxb jxbVar3) {
                                    final l0b l0bVar3 = l0b.this;
                                    final rjf rjfVar4 = rjfVar3;
                                    final Context context5 = context4;
                                    final wue wueVar3 = wueVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final long j6 = j4;
                                    final TLObject tLObject9 = tLObject7;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    pm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            j41 Y;
                                            m56 m56Var;
                                            String str5;
                                            l0b l0bVar4 = l0b.this;
                                            TLObject tLObject10 = tLObject8;
                                            jxb jxbVar4 = jxbVar3;
                                            rjf rjfVar5 = rjfVar4;
                                            Context context6 = context5;
                                            wue wueVar4 = wueVar3;
                                            long j7 = j5;
                                            String str6 = str4;
                                            long j8 = j6;
                                            TLObject tLObject11 = tLObject9;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            if (R != null && R.visibleDialog == null) {
                                                Y = j41.b0(R);
                                            } else {
                                                Y = j41.Y();
                                            }
                                            if (!(tLObject10 instanceof pqd)) {
                                                if (jxbVar4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(jxbVar4.text)) {
                                                        if (!gg7.w1(l0bVar4.a).n5()) {
                                                            rjfVar5.a(Boolean.FALSE, null);
                                                            l0b.d0(context6, wueVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        c2b c2bVar = new c2b(context6, wueVar4, j7, 6, str6, new xn1(l0bVar4, zArr, j8, tLObject11, tL_textWithEntities5, rjfVar5, (byte) 5), 0L);
                                                        c2bVar.setOnDismissListener(new wya((byte) 2, rjfVar5, zArr));
                                                        c2bVar.show();
                                                        return;
                                                    } else if ("STARGIFT_USAGE_LIMITED".equals(jxbVar4.text)) {
                                                        rjfVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                rjfVar5.a(Boolean.FALSE, null);
                                                if (jxbVar4 != null) {
                                                    str5 = jxbVar4.text;
                                                } else {
                                                    str5 = "FAILED_SEND_STARS";
                                                }
                                                Y.Q(2131624012, 36, rf6.a0(null, null, 2131743291, str5)).j();
                                                return;
                                            }
                                            Utilities.d.b(new bza(l0bVar4, (pqd) tLObject10, (byte) 4));
                                            l0bVar4.Q(true);
                                            rjfVar5.a(Boolean.TRUE, null);
                                            r7g b = gl0.a(l0bVar4.a).b();
                                            if (b != null && b.j(j8)) {
                                                SharedPreferences.Editor edit = gg7.w1(l0bVar4.a).d4.edit();
                                                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            SharedPreferences.Editor edit2 = gg7.w1(l0bVar4.a).d4.edit();
                                            SharedPreferences.Editor putBoolean = edit2.putBoolean("show_gift_for_" + j8, true);
                                            putBoolean.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity != null && (m56Var = launchActivity.z0) != null) {
                                                m56Var.c(true);
                                            }
                                        }
                                    });
                                }
                            });
                        }
                    });
                }
            });
        }
    }

    public final void e0(List list) {
        if (list != null && !list.isEmpty()) {
            z77 z77Var = (z77) list.get(0);
            long E0 = z77.E0(z77Var.k);
            int i = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
            int i2 = this.a;
            if (i >= 0) {
                gg7.w1(i2).i3(gg7.w1(i2).b2(Long.valueOf(E0)), 0, true, null);
            } else {
                gg7.w1(i2).h3(0, -E0, true);
            }
            j41.b0(LaunchActivity.T()).Q(2131624012, 36, n2b.c1(TextUtils.concat(rf6.G((int) z77Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", rf6.G((int) z77Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
        }
    }

    public final void f(final jqd jqdVar, final fwc fwcVar, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final rjf rjfVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wue F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new zt0(this, rjfVar, jqdVar, fwcVar, j, tL_textWithEntities, z));
            return;
        }
        final String k = nth.k(this.a, j);
        ?? tLObject = new TLObject();
        tLObject.slug = fwcVar.slug;
        tLObject.to_id = gg7.w1(this.a).n1(j);
        tLObject.ton = this.b;
        tLObject.message = tL_textWithEntities;
        tLObject.show_name = !z;
        ?? tLMethod = new TLMethod();
        JSONObject u = cy0.u(F, false);
        if (u != null) {
            ?? tLObject2 = new TLObject();
            tLMethod.theme_params = tLObject2;
            tLObject2.data = u.toString();
        }
        tLMethod.invoice = tLObject;
        ?? tLMethod2 = new TLMethod();
        tLMethod2.form_id = jqdVar.form_id;
        tLMethod2.invoice = tLObject;
        ArrayList<i9c> arrayList = jqdVar.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            i9c i9cVar = arrayList.get(i);
            j2 += i9cVar.amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject3, final jxb jxbVar) {
                final l0b l0bVar = l0b.this;
                final rjf rjfVar2 = rjfVar;
                final Context context3 = context2;
                final wue wueVar = F;
                final long j4 = j3;
                final String str = k;
                final jqd jqdVar2 = jqdVar;
                final fwc fwcVar2 = fwcVar;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        j41 Y;
                        m56 m56Var;
                        char c;
                        String str2;
                        final l0b l0bVar2 = l0b.this;
                        TLObject tLObject4 = tLObject3;
                        jxb jxbVar2 = jxbVar;
                        final rjf rjfVar3 = rjfVar2;
                        Context context4 = context3;
                        wue wueVar2 = wueVar;
                        long j6 = j4;
                        String str3 = str;
                        final jqd jqdVar3 = jqdVar2;
                        final fwc fwcVar3 = fwcVar2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e R = LaunchActivity.R();
                        if (R != null && R.visibleDialog == null) {
                            Y = j41.b0(R);
                        } else {
                            Y = j41.Y();
                        }
                        if (!(tLObject4 instanceof pqd)) {
                            if (jxbVar2 != null) {
                                if ("BALANCE_TOO_LOW".equals(jxbVar2.text)) {
                                    if (!gg7.w1(l0bVar2.a).n5()) {
                                        rjfVar3.a(Boolean.FALSE, null);
                                        l0b.d0(context4, wueVar2);
                                        return;
                                    }
                                    final boolean[] zArr = {false};
                                    c2b c2bVar = new c2b(context4, wueVar2, j6, 6, str3, new Runnable() {
                                        @Override
                                        public final void run() {
                                            zArr[0] = true;
                                            l0b.this.f(jqdVar3, fwcVar3, j7, tL_textWithEntities3, z3, rjfVar3);
                                        }
                                    }, 0L);
                                    c2bVar.setOnDismissListener(new wya((byte) 0, rjfVar3, zArr));
                                    c2bVar.show();
                                    return;
                                }
                                c = 0;
                                if ("STARGIFT_USAGE_LIMITED".equals(jxbVar2.text)) {
                                    rjfVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            } else {
                                c = 0;
                            }
                            rjfVar3.a(Boolean.FALSE, null);
                            if (jxbVar2 != null) {
                                str2 = jxbVar2.text;
                            } else {
                                str2 = "FAILED_SEND_STARS";
                            }
                            Object[] objArr = new Object[1];
                            objArr[c] = str2;
                            Y.Q(2131624012, 36, rf6.a0(null, null, 2131743291, objArr)).j();
                            return;
                        }
                        Utilities.d.b(new bza(l0bVar2, (pqd) tLObject4, (byte) 0));
                        l0bVar2.D = false;
                        l0bVar2.E = true;
                        l0bVar2.G = 0L;
                        l0bVar2.U();
                        l0bVar2.M(j7);
                        l0bVar2.Q(true);
                        rjfVar3.a(Boolean.TRUE, null);
                        r7g b = gl0.a(l0bVar2.a).b();
                        if (b != null && b.j(j7)) {
                            gg7.w1(l0bVar2.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        gg7.w1(l0bVar2.a).d4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null && (m56Var = launchActivity.z0) != null) {
                            m56Var.c(true);
                        }
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (!this.e) {
            o(new a69(this, launchActivity, j, str, (byte) 8));
        } else {
            g0(launchActivity, j, str);
        }
    }

    public final void g(final fwc fwcVar, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final k8a k8aVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wue F = F();
        if (fwcVar != null && context2 != null) {
            if (!this.e) {
                o(new Runnable() {
                    @Override
                    public final void run() {
                        l0b l0bVar = l0b.this;
                        boolean z3 = l0bVar.e;
                        k8a k8aVar2 = k8aVar;
                        if (!z3) {
                            l0b.c("NO_BALANCE");
                            k8aVar2.a(Boolean.FALSE, null);
                            return;
                        }
                        l0bVar.g(fwcVar, z, z2, j, tL_textWithEntities, k8aVar2);
                    }
                });
                return;
            }
            final String k = nth.k(this.a, j);
            final ?? tLObject = new TLObject();
            tLObject.hide_name = z;
            tLObject.peer = gg7.w1(this.a).n1(j);
            tLObject.gift_id = fwcVar.id;
            tLObject.include_upgrade = z2;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tLObject.flags |= 2;
                tLObject.message = tL_textWithEntities;
            }
            ?? tLMethod = new TLMethod();
            JSONObject u = cy0.u(F, false);
            if (u != null) {
                ?? tLObject2 = new TLObject();
                tLMethod.theme_params = tLObject2;
                tLObject2.data = u.toString();
            }
            tLMethod.invoice = tLObject;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject3, final jxb jxbVar) {
                    final l0b l0bVar = l0b.this;
                    final k8a k8aVar2 = k8aVar;
                    final n2c n2cVar = tLObject;
                    final Context context3 = context2;
                    final wue wueVar = F;
                    final String str = k;
                    final fwc fwcVar2 = fwcVar;
                    final boolean z3 = z;
                    final boolean z4 = z2;
                    final long j2 = j;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject4 = tLObject3;
                            boolean z5 = tLObject4 instanceof jqd;
                            final k8a k8aVar3 = k8aVar2;
                            if (!z5) {
                                jxb jxbVar2 = jxbVar;
                                if (jxbVar2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = jxbVar2.text;
                                }
                                l0b.c(str2);
                                k8aVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            jqd jqdVar = (jqd) tLObject4;
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.form_id = jqdVar.form_id;
                            tLMethod2.invoice = n2cVar;
                            ArrayList<i9c> arrayList = jqdVar.invoice.prices;
                            int size = arrayList.size();
                            int i = 0;
                            final long j3 = 0;
                            while (i < size) {
                                i9c i9cVar = arrayList.get(i);
                                i++;
                                j3 += i9cVar.amount;
                            }
                            final l0b l0bVar2 = l0b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(l0bVar2.a);
                            final Context context4 = context3;
                            final wue wueVar2 = wueVar;
                            final String str3 = str;
                            final fwc fwcVar3 = fwcVar2;
                            final boolean z6 = z3;
                            final boolean z7 = z4;
                            final long j4 = j2;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tLMethod2, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject5, final jxb jxbVar3) {
                                    final l0b l0bVar3 = l0b.this;
                                    final k8a k8aVar4 = k8aVar3;
                                    final Context context5 = context4;
                                    final wue wueVar3 = wueVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final fwc fwcVar4 = fwcVar3;
                                    final boolean z8 = z6;
                                    final boolean z9 = z7;
                                    final long j6 = j4;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    pm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            j41 Y;
                                            String str5;
                                            SpannableStringBuilder spannableStringBuilder;
                                            m56 m56Var;
                                            ?? r9;
                                            String str6;
                                            l0b l0bVar4 = l0b.this;
                                            TLObject tLObject6 = tLObject5;
                                            jxb jxbVar4 = jxbVar3;
                                            k8a k8aVar5 = k8aVar4;
                                            Context context6 = context5;
                                            wue wueVar4 = wueVar3;
                                            long j7 = j5;
                                            String str7 = str4;
                                            fwc fwcVar5 = fwcVar4;
                                            boolean z10 = z8;
                                            boolean z11 = z9;
                                            long j8 = j6;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            if (R != null && R.visibleDialog == null) {
                                                Y = j41.b0(R);
                                            } else {
                                                Y = j41.Y();
                                            }
                                            if (!(tLObject6 instanceof pqd)) {
                                                if (jxbVar4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(jxbVar4.text)) {
                                                        if (!gg7.w1(l0bVar4.a).n5()) {
                                                            k8aVar5.a(Boolean.FALSE, null);
                                                            l0b.d0(context6, wueVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        c2b c2bVar = new c2b(context6, wueVar4, j7, 6, str7, new mza(l0bVar4, zArr, fwcVar5, z10, z11, j8, tL_textWithEntities5, k8aVar5), 0L);
                                                        c2bVar.setOnDismissListener(new ah(k8aVar5, zArr, (byte) 16));
                                                        c2bVar.show();
                                                        return;
                                                    } else if ("STARGIFT_USAGE_LIMITED".equals(jxbVar4.text)) {
                                                        k8aVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    } else if ("STARGIFT_USER_USAGE_LIMITED".equals(jxbVar4.text)) {
                                                        k8aVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                k8aVar5.a(Boolean.FALSE, null);
                                                if (jxbVar4 != null) {
                                                    str6 = jxbVar4.text;
                                                } else {
                                                    str6 = "FAILED_SEND_STARS";
                                                }
                                                Y.Q(2131624012, 36, rf6.a0(null, null, 2131743291, str6)).j();
                                                return;
                                            }
                                            Utilities.d.b(new bza(l0bVar4, (pqd) tLObject6, (byte) 3));
                                            l0bVar4.D = false;
                                            l0bVar4.E = true;
                                            l0bVar4.G = 0L;
                                            l0bVar4.U();
                                            l0bVar4.M(j8);
                                            l0bVar4.Q(true);
                                            k8aVar5.a(Boolean.TRUE, null);
                                            r7g b = gl0.a(l0bVar4.a).b();
                                            if (b != null && b.j(j8)) {
                                                gg7.w1(l0bVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            if (fwcVar5 != null && fwcVar5.limited_per_user) {
                                                int i2 = fwcVar5.per_user_remains - 1;
                                                fwcVar5.per_user_remains = i2;
                                                spannableStringBuilder = pm.X2(rf6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                                str5 = str7;
                                            } else {
                                                str5 = str7;
                                                spannableStringBuilder = null;
                                            }
                                            if (j8 < 0) {
                                                long j9 = -j8;
                                                lqb P0 = gg7.w1(l0bVar4.a).P0(j9);
                                                if (P0 != null) {
                                                    P0.stargifts_count++;
                                                    P0.flags2 |= 262144;
                                                    gg7.w1(l0bVar4.a).g4(P0);
                                                }
                                                if (R instanceof ProfileActivity) {
                                                    ProfileActivity profileActivity = (ProfileActivity) R;
                                                    if (profileActivity.a() == j8) {
                                                        dv8 dv8Var = profileActivity.R;
                                                        if (dv8Var != null) {
                                                            dv8Var.T1(true);
                                                            profileActivity.R.m1(14);
                                                            r9 = 0;
                                                            profileActivity.H3(false);
                                                        } else {
                                                            r9 = 0;
                                                        }
                                                        j41 b0 = j41.b0(R);
                                                        TLRPC.Document document = fwcVar5.sticker;
                                                        String M0 = rf6.M0(2131744527, null);
                                                        if (spannableStringBuilder == null) {
                                                            Object[] objArr = new Object[1];
                                                            objArr[r9] = str5;
                                                            spannableStringBuilder = pm.X2(rf6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                        }
                                                        b0.s(document, M0, spannableStringBuilder).k(r9);
                                                    }
                                                }
                                                Bundle bundle = new Bundle();
                                                bundle.putLong("chat_id", j9);
                                                bundle.putBoolean("open_gifts", true);
                                                ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                                profileActivity2.whenFullyVisible(new fd7(profileActivity2, fwcVar5, spannableStringBuilder, j7, str5, (byte) 19));
                                                R.presentFragment(profileActivity2);
                                            } else if ((R instanceof wu1) && ((wu1) R).a() == j8) {
                                                j41 b02 = j41.b0(R);
                                                TLRPC.Document document2 = fwcVar5.sticker;
                                                String M02 = rf6.M0(2131744527, null);
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = pm.X2(rf6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                                }
                                                b02.s(document2, M02, spannableStringBuilder).k(true);
                                            } else {
                                                ws7 f = ws7.f(l0bVar4.a);
                                                int i3 = ws7.u;
                                                Long valueOf = Long.valueOf(j8);
                                                Boolean bool = Boolean.FALSE;
                                                f.k(i3, valueOf, bool);
                                                ws7.f(l0bVar4.a).k(ws7.t, Long.valueOf(j8), bool);
                                                wu1 ra = wu1.ra(j8);
                                                ra.whenFullyVisible(new a69(ra, fwcVar5, spannableStringBuilder, j7, (byte) 7));
                                                R.presentFragment(ra);
                                            }
                                            gg7.w1(l0bVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity != null && (m56Var = launchActivity.z0) != null) {
                                                m56Var.c(true);
                                            }
                                        }
                                    });
                                }
                            });
                        }
                    });
                }
            });
        }
    }

    public final void g0(LaunchActivity launchActivity, long j, String str) {
        if (m().amount < j && j > 0) {
            new c2b(launchActivity, null, j, 4, str, new ud((byte) 10), 0L).show();
            return;
        }
        e T2 = LaunchActivity.T();
        if (T2 == null) {
            return;
        }
        c41 K = j41.b0(T2).K(2131624238, rf6.M0(2131744382, null), rf6.M0(2131744381, null), new doa((byte) 6));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.user_id = gg7.w1(i).s1(j);
        if (j2 != 0) {
            tLMethod.parent_peer = gg7.w1(i).n1(j2);
        }
        tLMethod.refund_charged = z;
        tLMethod.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, jxb jxbVar) {
                pm.h3(new oh7(l0b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, bsb bsbVar, rjf rjfVar) {
        String str2;
        if (bsbVar != null && bsbVar.subscription_pricing != null) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            Context context2 = context;
            wue F = F();
            long j = bsbVar.subscription_pricing.amount;
            if (context2 != null) {
                int i = zhf.w0;
                boolean[] zArr = {false};
                wza wzaVar = new wza(this, j, i, zArr, rjfVar, context2, F, bsbVar, str);
                jua juaVar = new jua(this, zArr, rjfVar);
                sy0 g = dd8.g(1, F, context2, false);
                LinearLayout j2 = dd8.j(context2, 1);
                j2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(8.0f));
                FrameLayout frameLayout = new FrameLayout(context2);
                frameLayout.addView(new t1b(context2, 40, 0), g2i.c(-1.0f, -1));
                wf0 wf0Var = new wf0(context2);
                wf0Var.setRoundRadius(pm.M(80.0f));
                nd0 nd0Var = new nd0((wue) null);
                nd0Var.r(bsbVar.color);
                String str3 = bsbVar.title;
                nd0Var.A = true;
                nd0Var.n = (byte) 0;
                nd0Var.m = false;
                nd0.a(str3, null, null, nd0Var.q);
                TLRPC.Photo photo = bsbVar.photo;
                if (photo != null) {
                    wf0Var.n(tq5.j(le4.y(photo.sizes, pm.M(80.0f), false, null, false), bsbVar.photo), "80_80", nd0Var, bsbVar);
                } else {
                    wf0Var.setImageDrawable(nd0Var);
                }
                frameLayout.addView(wf0Var, g2i.e(80, 80, 17));
                Drawable drawable = context2.getResources().getDrawable(2131232792);
                int i2 = ave.b5;
                bwe.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
                Drawable drawable2 = context2.getResources().getDrawable(2131232791);
                ImageView imageView = new ImageView(context2);
                imageView.setImageDrawable(drawable);
                frameLayout.addView(imageView, g2i.e(26, 26, 17));
                imageView.setTranslationX(pm.M(26.0f));
                imageView.setTranslationY(pm.M(26.0f));
                imageView.setScaleX(1.2f);
                imageView.setScaleY(1.2f);
                ImageView imageView2 = new ImageView(context2);
                imageView2.setImageDrawable(drawable2);
                frameLayout.addView(imageView2, g2i.e(26, 26, 17));
                imageView2.setTranslationX(pm.M(26.0f));
                imageView2.setTranslationY(pm.M(26.0f));
                b2b b2bVar = new b2b(i, F, context2);
                u8i.a(b2bVar);
                b2bVar.setOnClickListener(new k1b(b2bVar, (byte) 0));
                frameLayout.addView(b2bVar, g2i.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                j2.addView(frameLayout, g2i.r(-1, 117, 7));
                TextView k = dd8.k(context2, 1, 20.0f);
                k.setTypeface(pm.o());
                int i3 = ave.d5;
                qp8.y(k, i3, F, null, 2131744430);
                k.setGravity(17);
                TextView l = dd8.l(j2, k, g2i.t(-2, -2, 1, 0, 8, 0, 0), context2);
                l.setTextSize(1, 14.0f);
                bwe.X(l, i3, F);
                gyc gycVar = bsbVar.subscription_pricing;
                int i4 = gycVar.period;
                if (i4 == 2592000) {
                    l.setText(pm.X2(rf6.G((int) gycVar.amount, "StarsSubscribeText", bsbVar.title)));
                } else {
                    if (i4 == 300) {
                        str2 = "5 minutes";
                    } else {
                        str2 = "a minute";
                    }
                    l.setText(pm.X2(rf6.G((int) gycVar.amount, "StarsSubscribeTextTest", bsbVar.title, str2)));
                }
                l.setMaxWidth(wj5.a(l.getText(), l.getPaint()));
                l.setGravity(17);
                j2.addView(l, g2i.t(-2, -2, 1, 0, 6, 0, 22));
                if (!TextUtils.isEmpty(bsbVar.about)) {
                    TextView textView = new TextView(context2);
                    textView.setTextSize(1, 14.0f);
                    bwe.X(textView, i3, F);
                    textView.setText(wx3.m(bsbVar.about, textView.getPaint().getFontMetricsInt(), false, null, 0));
                    textView.setGravity(17);
                    j2.addView(textView, g2i.t(-2, -2, 1, 0, 6, 0, 22));
                }
                k61 k61Var = new k61(F, context2, true);
                k61Var.i(rf6.M0(2131744439, null), false, true);
                j2.addView(k61Var, g2i.o(-1, 48));
                aa6 aa6Var = new aa6(context2, F);
                aa6Var.setText(pm.S2(rf6.M0(2131744438, null), -1, 0, new ch1(context2, (byte) 19), null));
                aa6Var.setGravity(17);
                aa6Var.setTextSize(1, 13.0f);
                bwe.X(aa6Var, ave.v6, F);
                bwe.G(aa6Var, ave.Rc, F);
                j2.addView(aa6Var, g2i.t(-1, -2, 49, 14, 14, 14, 6));
                g.Q = j2;
                k61Var.setOnClickListener(new v05(wzaVar, g, k61Var, (byte) 22));
                g.setOnDismissListener(new of8(juaVar, (byte) 9));
                g.F(i2);
                e T2 = LaunchActivity.T();
                if (!pm.S1() && T2 != null && !pm.w1(T2)) {
                    g.U(T2);
                }
                g.show();
            }
        }
    }

    public final void j0(xxc xxcVar) {
        xxc xxcVar2 = this.f;
        xxcVar2.getClass();
        int i = ws7.E3;
        int i2 = this.a;
        if (xxcVar != null && xxcVar2.amount == xxcVar.amount && xxcVar2.nanos == xxcVar.nanos) {
            if (this.g != 0) {
                this.g = 0L;
                ws7.f(i2).k(i, new Object[0]);
                return;
            }
            return;
        }
        this.f = xxcVar;
        this.g = 0L;
        ws7.f(i2).k(i, new Object[0]);
    }

    public final etc k(long j) {
        fwc fwcVar;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i < longSparseArray.size()) {
                c0b c0bVar = (c0b) longSparseArray.valueAt(i);
                for (int i2 = 0; i2 < c0bVar.l.size(); i2++) {
                    etc etcVar = (etc) c0bVar.l.get(i2);
                    if (etcVar != null && (fwcVar = etcVar.gift) != null && fwcVar.id == j) {
                        return etcVar;
                    }
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final void k0(final z77 z77Var, final long j, final Runnable runnable, final boolean z) {
        int i;
        if (z77Var == null) {
            runnable.run();
            return;
        }
        final long E0 = z77.E0(z77Var.k);
        final int j1 = z77Var.j1();
        egc egcVar = (egc) z77Var.k.media;
        y8e y8eVar = new y8e();
        int i2 = this.a;
        y8eVar.peer = gg7.w1(i2).n1(E0);
        y8eVar.flags |= 32768;
        y8eVar.schedule_date = z77Var.k.date;
        y8eVar.id = j1;
        d3c d3cVar = new d3c();
        d3cVar.stars_amount = j;
        byte b = 0;
        int i3 = 0;
        while (i3 < egcVar.extended_media.size()) {
            gfc gfcVar = egcVar.extended_media.get(i3);
            if (!(gfcVar instanceof hfc)) {
                runnable.run();
                return;
            }
            mfc mfcVar = ((hfc) gfcVar).media;
            if (mfcVar instanceof fgc) {
                ?? v2cVar = new v2c();
                x4c x4cVar = new x4c(b);
                TLRPC.Photo photo = ((fgc) mfcVar).photo;
                i = i3;
                x4cVar.id = photo.id;
                x4cVar.access_hash = photo.access_hash;
                x4cVar.file_reference = photo.file_reference;
                v2cVar.id = x4cVar;
                d3cVar.extended_media.add(v2cVar);
            } else {
                i = i3;
                if (mfcVar instanceof rfc) {
                    ?? v2cVar2 = new v2c();
                    d1c d1cVar = new d1c((byte) 0);
                    TLRPC.Document document = ((rfc) mfcVar).document;
                    d1cVar.id = document.id;
                    d1cVar.access_hash = document.access_hash;
                    d1cVar.file_reference = document.file_reference;
                    v2cVar2.id = d1cVar;
                    d3cVar.extended_media.add(v2cVar2);
                }
            }
            i3 = i + 1;
            b = 0;
        }
        y8eVar.media = d3cVar;
        ConnectionsManager.getInstance(i2).sendRequest(y8eVar, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, jxb jxbVar) {
                pm.h3(new mi7(l0b.this, tLObject, runnable, jxbVar, z, E0, j1, z77Var, j));
            }
        });
    }

    public final xxc m() {
        return n(null, true, false);
    }

    public final xxc n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            ?? tLMethod = new TLMethod();
            tLMethod.ton = this.b;
            tLMethod.peer = new TLObject();
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new boa(this, runnable, (byte) 6));
        }
        if (z && this.g > 0) {
            wk n = wk.n(this.f);
            return wk.h(Math.max(0L, n.a() - this.g), n.a).q();
        }
        return this.f;
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final wk p() {
        xk xkVar;
        wk m = wk.m(m());
        if (m == null) {
            if (this.b) {
                xkVar = xk.b;
            } else {
                xkVar = xk.a;
            }
            return wk.j(0L, xkVar);
        }
        return m;
    }

    public final ArrayList r() {
        if (!this.k && !this.l) {
            this.k = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new oza(this, (byte) 3));
            return this.m;
        }
        return this.m;
    }

    public final ArrayList s() {
        if (!this.n && !this.o) {
            this.n = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new oza(this, (byte) 4));
            return this.p;
        }
        return this.p;
    }

    public final ArrayList w() {
        if (!this.h && !this.i) {
            this.h = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new oza(this, (byte) 1));
            return this.j;
        }
        return this.j;
    }

    public final long x(z77 z77Var) {
        Long E1;
        Long l;
        j0b j0bVar = this.B;
        if (j0bVar != null && j0bVar.a.equals(e0b.b(z77Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        if (z77Var == null) {
            E1 = null;
        } else {
            E1 = z77Var.E1();
        }
        if (E1 != null) {
            return E1.longValue();
        }
        Long B1 = gg7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final long y(e0b e0bVar, ygc ygcVar) {
        ArrayList<dhc> arrayList;
        Long l;
        j0b j0bVar = this.B;
        if (j0bVar != null && j0bVar.a.equals(e0bVar) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long l2 = null;
        if (ygcVar != null && (arrayList = ygcVar.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                dhc dhcVar = arrayList.get(i);
                i++;
                dhc dhcVar2 = dhcVar;
                if (dhcVar2 != null && dhcVar2.my) {
                    if (dhcVar2.anonymous) {
                        l2 = 2666000L;
                        break;
                    }
                    bnc bncVar = dhcVar2.peer_id;
                    if (bncVar != null) {
                        l2 = Long.valueOf(nth.n(bncVar));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long B1 = gg7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, yjf yjfVar) {
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.user_id = gg7.w1(i).s1(j);
        if (j2 != 0) {
            tLMethod.parent_peer = gg7.w1(i).n1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new th1(yjfVar, (byte) 2));
    }
}
