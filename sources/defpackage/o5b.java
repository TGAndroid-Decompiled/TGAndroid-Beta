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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class o5b {
    public static volatile o5b[][] S = (o5b[][]) Array.newInstance(o5b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance(Object.class, 2, 4);
    public boolean A;
    public m5b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public j5b N;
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
    public TL_stars.StarsAmount f = TL_stars.StarsAmount.ofStars(0);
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

    public o5b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static wie F() {
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            return T2.getResourceProvider();
        }
        return null;
    }

    public static o5b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, uk ukVar) {
        if (ukVar == null || u(i, ukVar.a).p().b >= ukVar.b) {
            return true;
        }
        return false;
    }

    public static void c(String str) {
        u41 Y;
        e R = LaunchActivity.R();
        if (R != null && R.visibleDialog == null) {
            Y = u41.b0(R);
        } else {
            Y = u41.Y();
        }
        Y.Q(2131624012, 36, u41.W(str)).j();
    }

    public static void d0(Context context, wie wieVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        String M0 = ki6.M0(2131744513, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131744514, null);
        h50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public static boolean h(dmc dmcVar, dmc dmcVar2) {
        int i = dmcVar.flags;
        if ((i & 2048) == 0 || (dmcVar2.flags & 2048) == 0 || dmcVar.saved_id != dmcVar2.saved_id) {
            if ((i & 8) != 0 && (dmcVar2.flags & 8) != 0 && dmcVar.msg_id == dmcVar2.msg_id) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static fpc i(ArrayList arrayList, Class cls) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                fpc fpcVar = (fpc) obj;
                if (cls.isInstance(fpcVar)) {
                    return (fpc) cls.cast(fpcVar);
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
            fpc fpcVar = (fpc) obj;
            if (cls.isInstance(fpcVar)) {
                arrayList2.add((fpc) cls.cast(fpcVar));
            }
        }
        return arrayList2;
    }

    public static long l(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
            return ((TLRPC.TL_messages_sendMessage) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof y2e) {
            return ((y2e) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof x2e) {
            return ((x2e) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof gxd) {
            gxd gxdVar = (gxd) tLObject;
            return gxdVar.allow_paid_stars / gxdVar.id.size();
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

    public static o5b t(int i) {
        return v(i, false);
    }

    public static o5b u(int i, vk vkVar) {
        boolean z;
        if (vkVar == vk.b) {
            z = true;
        } else {
            z = false;
        }
        return v(i, z);
    }

    public static o5b v(int i, boolean z) {
        o5b o5bVar;
        o5b o5bVar2 = S[z ? 1 : 0][i];
        if (o5bVar2 == null) {
            synchronized (T[z ? 1 : 0][i]) {
                o5bVar = S[z ? 1 : 0][i];
                if (o5bVar == null) {
                    o5b[] o5bVarArr = S[z ? 1 : 0];
                    o5b o5bVar3 = new o5b(i, z);
                    o5bVarArr[i] = o5bVar3;
                    o5bVar = o5bVar3;
                }
            }
            return o5bVar;
        }
        return o5bVar2;
    }

    public final long A(int i, long j) {
        m5b m5bVar = this.B;
        if (m5bVar != null) {
            h5b h5bVar = m5bVar.a;
            if (h5bVar.a == j && h5bVar.b == i && m5bVar.l) {
                return m5bVar.h;
            }
            return 0L;
        }
        return 0L;
    }

    public final long B(xa7 xa7Var) {
        TLRPC.Message message;
        if (xa7Var != null && (message = xa7Var.k) != null) {
            if ((message.isThreadMessage || xa7Var.x3()) && xa7Var.k.fwd_from != null) {
                return A(xa7Var.k.fwd_from.saved_from_msg_id, xa7Var.d1());
            }
            return A(xa7Var.j1(), xa7.E0(xa7Var.k));
        }
        return 0L;
    }

    public final e5b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        e5b e5bVar = (e5b) longSparseArray.get(j);
        if (e5bVar == null && z) {
            e5b e5bVar2 = new e5b(this.a, j);
            longSparseArray.put(j, e5bVar2);
            return e5bVar2;
        }
        return e5bVar;
    }

    public final f5b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        f5b f5bVar = (f5b) longSparseArray.get(j);
        if (f5bVar == null && z) {
            f5b f5bVar2 = new f5b(this.a, j, true);
            longSparseArray.put(j, f5bVar2);
            return f5bVar2;
        }
        return f5bVar;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, d8f d8fVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        wie F = F();
        if (starGift != null && context != null) {
            if (!this.e) {
                o(new mu0(this, d8fVar, starGift, j, tL_textWithEntities, z, (byte) 8));
                return;
            }
            ?? tLObject = new TLObject();
            tLObject.slug = starGift.slug;
            tLObject.to_id = gj7.w1(this.a).n1(j);
            tLObject.ton = this.b;
            tLObject.message = tL_textWithEntities;
            tLObject.show_name = !z;
            ?? tLMethod = new TLMethod();
            JSONObject u = ny0.u(F, false);
            if (u != null) {
                ?? tLObject2 = new TLObject();
                tLMethod.theme_params = tLObject2;
                tLObject2.data = u.toString();
            }
            tLMethod.invoice = tLObject;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ata(this, d8fVar, (byte) 6));
        }
    }

    public final TL_stars.StarGift G(long j) {
        U();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList.get(i);
                if (starGift.id == j) {
                    return starGift;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final void H(long j, d8f d8fVar) {
        yfd yfdVar = (yfd) this.M.get(Long.valueOf(j));
        if (yfdVar != null) {
            d8fVar.a(yfdVar);
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new xe7(this, j, d8fVar, (byte) 17));
    }

    public final void J(f7c f7cVar, d8f d8fVar) {
        ze zeVar = new ze(3, null, a.b);
        zeVar.r(200L);
        v5e v5eVar = new v5e();
        v5eVar.stargift.add(f7cVar);
        ConnectionsManager.getInstance(this.a).sendRequest(v5eVar, new rv0(this, zeVar, f7cVar, d8fVar, (byte) 22));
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
        f5b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        e5b e5bVar = (e5b) this.K.get(j);
        if (e5bVar != null) {
            e5bVar.g();
        }
    }

    public final void N(rzc rzcVar) {
        if (rzcVar != null) {
            long j = rzcVar.id;
            f5b D = D(j, false);
            if (D != null && D.n != rzcVar.stargifts_count) {
                D.k(false);
            }
            e5b e5bVar = (e5b) this.K.get(j);
            if (e5bVar != null) {
                e5bVar.g();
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
                if (((f5b) longSparseArray.valueAt(i)).j(str)) {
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
                e5b e5bVar = (e5b) longSparseArray2.valueAt(i2);
                f5b f5bVar = e5bVar.g;
                if (f5bVar != null && f5bVar.j(str)) {
                    z = true;
                } else {
                    z = false;
                }
                for (f5b f5bVar2 : e5bVar.h.values()) {
                    if (!z && !f5bVar2.j(str)) {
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
        gj7.w1(i).q4(arrayList2, true);
        gj7.w1(i).j4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new tn((byte) 14)), new tn((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$CC.comparingInt(new tn((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        yv7.f(i).k(yv7.L3, new Object[0]);
        U();
    }

    public final void T(agd agdVar) {
        this.C = false;
        this.D = true;
        boolean z = agdVar instanceof bgd;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (z) {
            bgd bgdVar = (bgd) agdVar;
            gj7.w1(i).q4(bgdVar.users, false);
            gj7.w1(i).j4(bgdVar.chats, false);
            xl7.b0(i).r1(bgdVar.users, bgdVar.chats, true, true);
            arrayList.clear();
            arrayList.addAll(bgdVar.gifts);
            ArrayList arrayList2 = this.J;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            Collections.sort(arrayList2, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new tn((byte) 17)), new tn((byte) 18)));
            ArrayList arrayList3 = this.I;
            arrayList3.clear();
            arrayList3.addAll(arrayList);
            Collections.sort(arrayList3, Comparator$CC.comparingInt(new tn((byte) 19)));
            this.F = bgdVar.hash;
            this.G = System.currentTimeMillis();
            yv7.f(i).k(yv7.L3, new Object[0]);
            ArrayList<TL_stars.StarGift> arrayList4 = bgdVar.gifts;
            int i2 = this.F;
            long j = this.G;
            xl7 b0 = xl7.b0(i);
            b0.a.b(new kk7(b0, arrayList4, i2, j));
        } else if (agdVar instanceof cgd) {
            int i3 = this.F;
            long currentTimeMillis = System.currentTimeMillis();
            this.G = currentTimeMillis;
            xl7 b02 = xl7.b0(i);
            b02.a.b(new kk7(b02, arrayList, i3, currentTimeMillis));
        }
    }

    public final void U() {
        if (!this.C) {
            if (!this.D || System.currentTimeMillis() - this.G >= 60000) {
                this.C = true;
                boolean z = this.E;
                int i = this.a;
                if (!z) {
                    saa saaVar = new saa(this, (byte) 12);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    xl7 b0 = xl7.b0(i);
                    b0.a.b(new n4b(b0, arrayList3, arrayList2, arrayList, saaVar, (byte) 1));
                    return;
                }
                int i2 = this.F;
                mo9 mo9Var = new mo9(this, (byte) 14);
                ?? tLMethod = new TLMethod();
                tLMethod.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new kpa(mo9Var, (byte) 1));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new t4b(this, (byte) 0));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new i32(this, i, (byte) 6));
        }
    }

    public final void X(defpackage.xa7 r38, defpackage.l4c r39, defpackage.bfd r40, java.lang.Runnable r41, defpackage.d8f r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o5b.X(xa7, l4c, bfd, java.lang.Runnable, d8f):void");
    }

    public final void Y(final xa7 xa7Var, final l4c l4cVar, final bfd bfdVar, final d8f d8fVar) {
        long j;
        String str;
        qzc b2;
        hfc hfcVar;
        cic cicVar;
        if (bfdVar != null) {
            final Context context = a.b;
            final wie F = F();
            if (context == null) {
                return;
            }
            ArrayList<mac> arrayList = bfdVar.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                mac macVar = arrayList.get(i);
                i++;
                j2 += macVar.amount;
            }
            if (xa7Var != null) {
                TLRPC.Message message = xa7Var.k;
                if (message != null && (hfcVar = message.fwd_from) != null && (cicVar = hfcVar.from_id) != null) {
                    j = fj3.n(cicVar);
                } else {
                    j = xa7.E0(message);
                }
                if (j < 0 && xa7Var.d1() > 0 && (b2 = gj7.w1(this.a).b2(Long.valueOf(xa7Var.d1()))) != null && b2.bot) {
                    j = b2.id;
                }
            } else {
                j = bfdVar.bot_id;
            }
            final long j3 = j;
            int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            int i3 = this.a;
            if (i2 >= 0) {
                str = n6f.r(gj7.w1(i3).b2(Long.valueOf(j3)));
            } else {
                tub O0 = gj7.w1(i3).O0(Long.valueOf(-j3));
                if (O0 == null) {
                    str = "";
                } else {
                    str = O0.title;
                }
            }
            final String str2 = str;
            final String str3 = bfdVar.title;
            final int i4 = bfdVar.invoice.subscription_period;
            ?? tLMethod = new TLMethod();
            tLMethod.form_id = bfdVar.form_id;
            tLMethod.invoice = l4cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final o5b o5bVar = o5b.this;
                    final d8f d8fVar2 = d8fVar;
                    final xa7 xa7Var2 = xa7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i5 = i4;
                    final String str5 = str3;
                    final l4c l4cVar2 = l4cVar;
                    final long j5 = j3;
                    final wie wieVar = F;
                    final bfd bfdVar2 = bfdVar;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.h4b.run():void");
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, dwb dwbVar, w7f w7fVar) {
        if (dwbVar != null && dwbVar.subscription_pricing != null) {
            Context context = a.b;
            wie F = F();
            if (context != null) {
                long j = dwbVar.subscription_pricing.amount;
                String str2 = dwbVar.title;
                ?? tLObject = new TLObject();
                tLObject.hash = str;
                ?? tLMethod = new TLMethod();
                tLMethod.form_id = dwbVar.subscription_form_id;
                tLMethod.invoice = tLObject;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new vf7(this, w7fVar, j, str2, context, F, dwbVar, str));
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
            int j1 = ((xa7) obj).j1();
            hashSet.add(Integer.valueOf(j1));
            if (this.Q.remove(Integer.valueOf(j1))) {
                this.R.put(Integer.valueOf(j1), new xna(this, hashSet, runnable, (byte) 20));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        tte tteVar = gj7.w1(i).m4;
        TLRPC.TL_forumTopic g = tteVar.g(j, j2);
        if (g != null) {
            g.nopaid_messages_exception = z;
            xo6 xo6Var = tteVar.a;
            if (((ArrayList) xo6Var.f(j)) != null) {
                tteVar.getMessagesStorage().H1(tteVar.getConnectionsManager().getCurrentTime(), -j, (List) xo6Var.f(j), true);
            }
            yv7.f(i).k(yv7.U3, Long.valueOf(j2));
        }
    }

    public final void b(defpackage.xa7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o5b.b(xa7):void");
    }

    public final void b0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            int i = 0;
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = this.L;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((f5b) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
                i2++;
            }
            while (true) {
                LongSparseArray longSparseArray2 = this.K;
                if (i < longSparseArray2.size()) {
                    e5b e5bVar = (e5b) longSparseArray2.valueAt(i);
                    f5b f5bVar = e5bVar.g;
                    if (f5bVar != null) {
                        f5bVar.p(tL_starGiftUnique);
                    }
                    for (f5b f5bVar2 : e5bVar.h.values()) {
                        f5bVar2.p(tL_starGiftUnique);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final defpackage.m5b c0(final defpackage.xa7 r20, final defpackage.yv1 r21, final long r22, boolean r24, boolean r25, final java.lang.Long r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o5b.c0(xa7, yv1, long, boolean, boolean, java.lang.Long):m5b");
    }

    public final void d(Activity activity, uqc uqcVar, w7f w7fVar, p5c p5cVar) {
        boolean z;
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!gj7.w1(i).p5()) {
            e R = LaunchActivity.R();
            if (R != null && R.getContext() != null) {
                d0(R.getContext(), R.getResourceProvider());
                return;
            } else {
                d0(activity, null);
                return;
            }
        }
        if (gj7.w1(this.a).r4.A0.f && p5cVar != null) {
            z = true;
        } else {
            z = false;
        }
        if ((y21.b() || !ck0.h().j()) && !z) {
            ?? tLObject = new TLObject();
            tLObject.stars = uqcVar.stars;
            tLObject.amount = uqcVar.amount;
            tLObject.currency = uqcVar.currency;
            tLObject.spend_purpose_peer = p5cVar;
            ?? tLObject2 = new TLObject();
            tLObject2.purpose = tLObject;
            ?? tLMethod = new TLMethod();
            JSONObject u = ny0.u(F(), false);
            if (u != null) {
                ?? tLObject3 = new TLObject();
                tLMethod.theme_params = tLObject3;
                tLObject3.data = u.toString();
            }
            tLMethod.invoice = tLObject2;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new zv8(this, w7fVar, tLObject2, (byte) 20));
        } else if (!ck0.h().j()) {
            w7fVar.a(Boolean.FALSE, "INVOICE DISABLED");
        } else {
            ?? tLObject4 = new TLObject();
            tLObject4.stars = uqcVar.stars;
            tLObject4.currency = uqcVar.currency;
            tLObject4.amount = uqcVar.amount;
            ?? obj = new Object();
            obj.b = "inapp";
            obj.a = uqcVar.store_product;
            a99 a = obj.a();
            tg4.b("StarsController.buy starts queryProductDetails");
            ck0.h().o(Arrays.asList(a), new yu(w7fVar, (Object) tLObject4, uqcVar, activity, (byte) 25));
        }
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final w7f w7fVar) {
        int i;
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wie F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof ckc)) && context2 != null) {
            if (!this.e) {
                o(new mg7(this, w7fVar, j, tLObject, tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (tLObject instanceof ckc) {
                i = ((ckc) tLObject).months;
            } else {
                return;
            }
            final String k = fj3.k(this.a, j);
            final ?? tLObject2 = new TLObject();
            tLObject2.user_id = gj7.w1(this.a).s1(j);
            tLObject2.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tLObject2.flags |= 1;
                tLObject2.message = tL_textWithEntities;
            }
            ?? tLMethod = new TLMethod();
            JSONObject u = ny0.u(F, false);
            if (u != null) {
                ?? tLObject3 = new TLObject();
                tLMethod.theme_params = tLObject3;
                tLObject3.data = u.toString();
            }
            tLMethod.invoice = tLObject2;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject4, final TLRPC.TL_error tL_error) {
                    final o5b o5bVar = o5b.this;
                    final w7f w7fVar2 = w7fVar;
                    final q4c q4cVar = tLObject2;
                    final Context context3 = context2;
                    final wie wieVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject5 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject6 = tLObject4;
                            boolean z2 = tLObject6 instanceof bfd;
                            final w7f w7fVar3 = w7fVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                o5b.c(str2);
                                w7fVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            bfd bfdVar = (bfd) tLObject6;
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.form_id = bfdVar.form_id;
                            tLMethod2.invoice = q4cVar;
                            ArrayList<mac> arrayList = bfdVar.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                mac macVar = arrayList.get(i2);
                                i2++;
                                j3 += macVar.amount;
                            }
                            final o5b o5bVar2 = o5b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o5bVar2.a);
                            final Context context4 = context3;
                            final wie wieVar2 = wieVar;
                            final String str3 = str;
                            final long j4 = j2;
                            final TLObject tLObject7 = tLObject5;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tLMethod2, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject8, final TLRPC.TL_error tL_error3) {
                                    final o5b o5bVar3 = o5b.this;
                                    final w7f w7fVar4 = w7fVar3;
                                    final Context context5 = context4;
                                    final wie wieVar3 = wieVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final long j6 = j4;
                                    final TLObject tLObject9 = tLObject7;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            u41 Y;
                                            u86 u86Var;
                                            String str5;
                                            o5b o5bVar4 = o5b.this;
                                            TLObject tLObject10 = tLObject8;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            w7f w7fVar5 = w7fVar4;
                                            Context context6 = context5;
                                            wie wieVar4 = wieVar3;
                                            long j7 = j5;
                                            String str6 = str4;
                                            long j8 = j6;
                                            TLObject tLObject11 = tLObject9;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            if (R != null && R.visibleDialog == null) {
                                                Y = u41.b0(R);
                                            } else {
                                                Y = u41.Y();
                                            }
                                            if (!(tLObject10 instanceof gfd)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!gj7.w1(o5bVar4.a).p5()) {
                                                            w7fVar5.a(Boolean.FALSE, null);
                                                            o5b.d0(context6, wieVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        h7b h7bVar = new h7b(context6, wieVar4, j7, 6, str6, new xn1(o5bVar4, zArr, j8, tLObject11, tL_textWithEntities5, w7fVar5, (byte) 5), 0L);
                                                        h7bVar.setOnDismissListener(new g4b((byte) 2, w7fVar5, zArr));
                                                        h7bVar.show();
                                                        return;
                                                    } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        w7fVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                w7fVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str5 = tL_error4.text;
                                                } else {
                                                    str5 = "FAILED_SEND_STARS";
                                                }
                                                Y.Q(2131624012, 36, ki6.a0(null, null, 2131743327, str5)).j();
                                                return;
                                            }
                                            Utilities.d.b(new m4b(o5bVar4, (gfd) tLObject10, (byte) 4));
                                            o5bVar4.Q(true);
                                            w7fVar5.a(Boolean.TRUE, null);
                                            ewf b = ml0.a(o5bVar4.a).b();
                                            if (b != null && b.e(j8)) {
                                                SharedPreferences.Editor edit = gj7.w1(o5bVar4.a).d4.edit();
                                                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            SharedPreferences.Editor edit2 = gj7.w1(o5bVar4.a).d4.edit();
                                            SharedPreferences.Editor putBoolean = edit2.putBoolean("show_gift_for_" + j8, true);
                                            putBoolean.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity != null && (u86Var = launchActivity.z0) != null) {
                                                u86Var.c(true);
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
            xa7 xa7Var = (xa7) list.get(0);
            long E0 = xa7.E0(xa7Var.k);
            int i = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
            int i2 = this.a;
            if (i >= 0) {
                gj7.w1(i2).k3(gj7.w1(i2).b2(Long.valueOf(E0)), 0, true, null);
            } else {
                gj7.w1(i2).j3(0, -E0, true);
            }
            u41.b0(LaunchActivity.T()).Q(2131624012, 36, s7b.b1(TextUtils.concat(ki6.G((int) xa7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", ki6.G((int) xa7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
        }
    }

    public final void f(final afd afdVar, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final w7f w7fVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wie F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new ku0(this, w7fVar, afdVar, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = fj3.k(this.a, j);
        ?? tLObject = new TLObject();
        tLObject.slug = starGift.slug;
        tLObject.to_id = gj7.w1(this.a).n1(j);
        tLObject.ton = this.b;
        tLObject.message = tL_textWithEntities;
        tLObject.show_name = !z;
        ?? tLMethod = new TLMethod();
        JSONObject u = ny0.u(F, false);
        if (u != null) {
            ?? tLObject2 = new TLObject();
            tLMethod.theme_params = tLObject2;
            tLObject2.data = u.toString();
        }
        tLMethod.invoice = tLObject;
        ?? tLMethod2 = new TLMethod();
        tLMethod2.form_id = afdVar.form_id;
        tLMethod2.invoice = tLObject;
        ArrayList<mac> arrayList = afdVar.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            mac macVar = arrayList.get(i);
            j2 += macVar.amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error) {
                final o5b o5bVar = o5b.this;
                final w7f w7fVar2 = w7fVar;
                final Context context3 = context2;
                final wie wieVar = F;
                final long j4 = j3;
                final String str = k;
                final afd afdVar2 = afdVar;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        u41 Y;
                        u86 u86Var;
                        char c;
                        String str2;
                        final o5b o5bVar2 = o5b.this;
                        TLObject tLObject4 = tLObject3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final w7f w7fVar3 = w7fVar2;
                        Context context4 = context3;
                        wie wieVar2 = wieVar;
                        long j6 = j4;
                        String str3 = str;
                        final afd afdVar3 = afdVar2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e R = LaunchActivity.R();
                        if (R != null && R.visibleDialog == null) {
                            Y = u41.b0(R);
                        } else {
                            Y = u41.Y();
                        }
                        if (!(tLObject4 instanceof gfd)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!gj7.w1(o5bVar2.a).p5()) {
                                        w7fVar3.a(Boolean.FALSE, null);
                                        o5b.d0(context4, wieVar2);
                                        return;
                                    }
                                    final boolean[] zArr = {false};
                                    h7b h7bVar = new h7b(context4, wieVar2, j6, 6, str3, new Runnable() {
                                        @Override
                                        public final void run() {
                                            zArr[0] = true;
                                            o5b.this.f(afdVar3, starGift3, j7, tL_textWithEntities3, z3, w7fVar3);
                                        }
                                    }, 0L);
                                    h7bVar.setOnDismissListener(new g4b((byte) 0, w7fVar3, zArr));
                                    h7bVar.show();
                                    return;
                                }
                                c = 0;
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    w7fVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            } else {
                                c = 0;
                            }
                            w7fVar3.a(Boolean.FALSE, null);
                            if (tL_error2 != null) {
                                str2 = tL_error2.text;
                            } else {
                                str2 = "FAILED_SEND_STARS";
                            }
                            Object[] objArr = new Object[1];
                            objArr[c] = str2;
                            Y.Q(2131624012, 36, ki6.a0(null, null, 2131743327, objArr)).j();
                            return;
                        }
                        Utilities.d.b(new m4b(o5bVar2, (gfd) tLObject4, (byte) 0));
                        o5bVar2.D = false;
                        o5bVar2.E = true;
                        o5bVar2.G = 0L;
                        o5bVar2.U();
                        o5bVar2.M(j7);
                        o5bVar2.Q(true);
                        w7fVar3.a(Boolean.TRUE, null);
                        ewf b = ml0.a(o5bVar2.a).b();
                        if (b != null && b.e(j7)) {
                            gj7.w1(o5bVar2.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        gj7.w1(o5bVar2.a).d4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null && (u86Var = launchActivity.z0) != null) {
                            u86Var.c(true);
                        }
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (!this.e) {
            o(new o99(this, launchActivity, j, str, (byte) 8));
        } else {
            g0(launchActivity, j, str);
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final sca scaVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wie F = F();
        if (starGift != null && context2 != null) {
            if (!this.e) {
                o(new Runnable() {
                    @Override
                    public final void run() {
                        o5b o5bVar = o5b.this;
                        boolean z3 = o5bVar.e;
                        sca scaVar2 = scaVar;
                        if (!z3) {
                            o5b.c("NO_BALANCE");
                            scaVar2.a(Boolean.FALSE, null);
                            return;
                        }
                        o5bVar.g(starGift, z, z2, j, tL_textWithEntities, scaVar2);
                    }
                });
                return;
            }
            final String k = fj3.k(this.a, j);
            final ?? tLObject = new TLObject();
            tLObject.hide_name = z;
            tLObject.peer = gj7.w1(this.a).n1(j);
            tLObject.gift_id = starGift.id;
            tLObject.include_upgrade = z2;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tLObject.flags |= 2;
                tLObject.message = tL_textWithEntities;
            }
            ?? tLMethod = new TLMethod();
            JSONObject u = ny0.u(F, false);
            if (u != null) {
                ?? tLObject2 = new TLObject();
                tLMethod.theme_params = tLObject2;
                tLObject2.data = u.toString();
            }
            tLMethod.invoice = tLObject;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error) {
                    final o5b o5bVar = o5b.this;
                    final sca scaVar2 = scaVar;
                    final s4c s4cVar = tLObject;
                    final Context context3 = context2;
                    final wie wieVar = F;
                    final String str = k;
                    final TL_stars.StarGift starGift2 = starGift;
                    final boolean z3 = z;
                    final boolean z4 = z2;
                    final long j2 = j;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject4 = tLObject3;
                            boolean z5 = tLObject4 instanceof afd;
                            final sca scaVar3 = scaVar2;
                            if (!z5) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                o5b.c(str2);
                                scaVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            afd afdVar = (afd) tLObject4;
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.form_id = afdVar.form_id;
                            tLMethod2.invoice = s4cVar;
                            ArrayList<mac> arrayList = afdVar.invoice.prices;
                            int size = arrayList.size();
                            int i = 0;
                            final long j3 = 0;
                            while (i < size) {
                                mac macVar = arrayList.get(i);
                                i++;
                                j3 += macVar.amount;
                            }
                            final o5b o5bVar2 = o5b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o5bVar2.a);
                            final Context context4 = context3;
                            final wie wieVar2 = wieVar;
                            final String str3 = str;
                            final TL_stars.StarGift starGift3 = starGift2;
                            final boolean z6 = z3;
                            final boolean z7 = z4;
                            final long j4 = j2;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tLMethod2, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject5, final TLRPC.TL_error tL_error3) {
                                    final o5b o5bVar3 = o5b.this;
                                    final sca scaVar4 = scaVar3;
                                    final Context context5 = context4;
                                    final wie wieVar3 = wieVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final TL_stars.StarGift starGift4 = starGift3;
                                    final boolean z8 = z6;
                                    final boolean z9 = z7;
                                    final long j6 = j4;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            u41 Y;
                                            String str5;
                                            SpannableStringBuilder spannableStringBuilder;
                                            u86 u86Var;
                                            ?? r9;
                                            String str6;
                                            o5b o5bVar4 = o5b.this;
                                            TLObject tLObject6 = tLObject5;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            sca scaVar5 = scaVar4;
                                            Context context6 = context5;
                                            wie wieVar4 = wieVar3;
                                            long j7 = j5;
                                            String str7 = str4;
                                            TL_stars.StarGift starGift5 = starGift4;
                                            boolean z10 = z8;
                                            boolean z11 = z9;
                                            long j8 = j6;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            if (R != null && R.visibleDialog == null) {
                                                Y = u41.b0(R);
                                            } else {
                                                Y = u41.Y();
                                            }
                                            if (!(tLObject6 instanceof gfd)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!gj7.w1(o5bVar4.a).p5()) {
                                                            scaVar5.a(Boolean.FALSE, null);
                                                            o5b.d0(context6, wieVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        h7b h7bVar = new h7b(context6, wieVar4, j7, 6, str7, new r4b(o5bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, scaVar5), 0L);
                                                        h7bVar.setOnDismissListener(new yg(scaVar5, zArr, (byte) 16));
                                                        h7bVar.show();
                                                        return;
                                                    } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        scaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        scaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                scaVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str6 = tL_error4.text;
                                                } else {
                                                    str6 = "FAILED_SEND_STARS";
                                                }
                                                Y.Q(2131624012, 36, ki6.a0(null, null, 2131743327, str6)).j();
                                                return;
                                            }
                                            Utilities.d.b(new m4b(o5bVar4, (gfd) tLObject6, (byte) 3));
                                            o5bVar4.D = false;
                                            o5bVar4.E = true;
                                            o5bVar4.G = 0L;
                                            o5bVar4.U();
                                            o5bVar4.M(j8);
                                            o5bVar4.Q(true);
                                            scaVar5.a(Boolean.TRUE, null);
                                            ewf b = ml0.a(o5bVar4.a).b();
                                            if (b != null && b.e(j8)) {
                                                gj7.w1(o5bVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            if (starGift5 != null && starGift5.limited_per_user) {
                                                int i2 = starGift5.per_user_remains - 1;
                                                starGift5.per_user_remains = i2;
                                                spannableStringBuilder = nm.X2(ki6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                                str5 = str7;
                                            } else {
                                                str5 = str7;
                                                spannableStringBuilder = null;
                                            }
                                            if (j8 < 0) {
                                                long j9 = -j8;
                                                vub P0 = gj7.w1(o5bVar4.a).P0(j9);
                                                if (P0 != null) {
                                                    P0.stargifts_count++;
                                                    P0.flags2 |= 262144;
                                                    gj7.w1(o5bVar4.a).i4(P0);
                                                }
                                                if (R instanceof ProfileActivity) {
                                                    ProfileActivity profileActivity = (ProfileActivity) R;
                                                    if (profileActivity.a() == j8) {
                                                        my8 my8Var = profileActivity.R;
                                                        if (my8Var != null) {
                                                            my8Var.T1(true);
                                                            profileActivity.R.m1(14);
                                                            r9 = 0;
                                                            profileActivity.H3(false);
                                                        } else {
                                                            r9 = 0;
                                                        }
                                                        u41 b0 = u41.b0(R);
                                                        TLRPC.Document document = starGift5.sticker;
                                                        String M0 = ki6.M0(2131744562, null);
                                                        if (spannableStringBuilder == null) {
                                                            Object[] objArr = new Object[1];
                                                            objArr[r9] = str5;
                                                            spannableStringBuilder = nm.X2(ki6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                        }
                                                        b0.s(document, M0, spannableStringBuilder).k(r9);
                                                    }
                                                }
                                                Bundle bundle = new Bundle();
                                                bundle.putLong("chat_id", j9);
                                                bundle.putBoolean("open_gifts", true);
                                                ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                                profileActivity2.whenFullyVisible(new mg7(profileActivity2, starGift5, spannableStringBuilder, j7, str5, (byte) 19));
                                                R.presentFragment(profileActivity2);
                                            } else if ((R instanceof yv1) && ((yv1) R).a() == j8) {
                                                u41 b02 = u41.b0(R);
                                                TLRPC.Document document2 = starGift5.sticker;
                                                String M02 = ki6.M0(2131744562, null);
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = nm.X2(ki6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                                }
                                                b02.s(document2, M02, spannableStringBuilder).k(true);
                                            } else {
                                                yv7 f = yv7.f(o5bVar4.a);
                                                int i3 = yv7.u;
                                                Long valueOf = Long.valueOf(j8);
                                                Boolean bool = Boolean.FALSE;
                                                f.k(i3, valueOf, bool);
                                                yv7.f(o5bVar4.a).k(yv7.t, Long.valueOf(j8), bool);
                                                yv1 ra = yv1.ra(j8);
                                                ra.whenFullyVisible(new o99(ra, starGift5, spannableStringBuilder, j7, (byte) 7));
                                                R.presentFragment(ra);
                                            }
                                            gj7.w1(o5bVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity != null && (u86Var = launchActivity.z0) != null) {
                                                u86Var.c(true);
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
            new h7b(launchActivity, null, j, 4, str, new sd((byte) 10), 0L).show();
            return;
        }
        e T2 = LaunchActivity.T();
        if (T2 == null) {
            return;
        }
        n41 K = u41.b0(T2).K(2131624238, ki6.M0(2131744417, null), ki6.M0(2131744416, null), new u0b((byte) 2));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.user_id = gj7.w1(i).s1(j);
        if (j2 != 0) {
            tLMethod.parent_peer = gj7.w1(i).n1(j2);
        }
        tLMethod.refund_charged = z;
        tLMethod.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                nm.h3(new nk7(o5b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, dwb dwbVar, w7f w7fVar) {
        String str2;
        if (dwbVar != null && dwbVar.subscription_pricing != null) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            Context context2 = context;
            wie F = F();
            long j = dwbVar.subscription_pricing.amount;
            if (context2 != null) {
                int i = b6f.w0;
                boolean[] zArr = {false};
                a5b a5bVar = new a5b(this, j, i, zArr, w7fVar, context2, F, dwbVar, str);
                r0b r0bVar = new r0b(this, zArr, w7fVar);
                dz0 h = g59.h(1, F, context2, false);
                LinearLayout j2 = g59.j(context2, 1);
                j2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(8.0f));
                FrameLayout frameLayout = new FrameLayout(context2);
                frameLayout.addView(new y6b(context2, 40, 0), nqh.c(-1.0f, -1));
                cg0 cg0Var = new cg0(context2);
                cg0Var.setRoundRadius(nm.M(80.0f));
                sd0 sd0Var = new sd0((wie) null);
                sd0Var.r(dwbVar.color);
                String str3 = dwbVar.title;
                sd0Var.A = true;
                sd0Var.n = (byte) 0;
                sd0Var.m = false;
                sd0.a(str3, null, null, sd0Var.q);
                TLRPC.Photo photo = dwbVar.photo;
                if (photo != null) {
                    cg0Var.m(yt5.i(og4.y(photo.sizes, nm.M(80.0f), false, null, false), dwbVar.photo), "80_80", sd0Var, dwbVar);
                } else {
                    cg0Var.setImageDrawable(sd0Var);
                }
                frameLayout.addView(cg0Var, nqh.e(80, 80, 17));
                Drawable drawable = context2.getResources().getDrawable(2131232792);
                int i2 = aje.b5;
                cke.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
                Drawable drawable2 = context2.getResources().getDrawable(2131232791);
                ImageView imageView = new ImageView(context2);
                imageView.setImageDrawable(drawable);
                frameLayout.addView(imageView, nqh.e(26, 26, 17));
                imageView.setTranslationX(nm.M(26.0f));
                imageView.setTranslationY(nm.M(26.0f));
                imageView.setScaleX(1.2f);
                imageView.setScaleY(1.2f);
                ImageView imageView2 = new ImageView(context2);
                imageView2.setImageDrawable(drawable2);
                frameLayout.addView(imageView2, nqh.e(26, 26, 17));
                imageView2.setTranslationX(nm.M(26.0f));
                imageView2.setTranslationY(nm.M(26.0f));
                g7b g7bVar = new g7b(i, F, context2);
                cxh.a(g7bVar);
                g7bVar.setOnClickListener(new n6b(g7bVar, (byte) 0));
                frameLayout.addView(g7bVar, nqh.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                j2.addView(frameLayout, nqh.r(-1, 117, 7));
                TextView k = g59.k(context2, 1, 20.0f);
                k.setTypeface(nm.o());
                int i3 = aje.d5;
                vs8.y(k, i3, F, null, 2131744465);
                k.setGravity(17);
                TextView l = g59.l(j2, k, nqh.t(-2, -2, 1, 0, 8, 0, 0), context2);
                l.setTextSize(1, 14.0f);
                cke.X(l, i3, F);
                rqc rqcVar = dwbVar.subscription_pricing;
                int i4 = rqcVar.period;
                if (i4 == 2592000) {
                    l.setText(nm.X2(ki6.G((int) rqcVar.amount, "StarsSubscribeText", dwbVar.title)));
                } else {
                    if (i4 == 300) {
                        str2 = "5 minutes";
                    } else {
                        str2 = "a minute";
                    }
                    l.setText(nm.X2(ki6.G((int) rqcVar.amount, "StarsSubscribeTextTest", dwbVar.title, str2)));
                }
                l.setMaxWidth(ym5.a(l.getText(), l.getPaint()));
                l.setGravity(17);
                j2.addView(l, nqh.t(-2, -2, 1, 0, 6, 0, 22));
                if (!TextUtils.isEmpty(dwbVar.about)) {
                    TextView textView = new TextView(context2);
                    textView.setTextSize(1, 14.0f);
                    cke.X(textView, i3, F);
                    textView.setText(nz3.m(dwbVar.about, textView.getPaint().getFontMetricsInt(), false, null, 0));
                    textView.setGravity(17);
                    j2.addView(textView, nqh.t(-2, -2, 1, 0, 6, 0, 22));
                }
                v61 v61Var = new v61(F, context2, true);
                v61Var.i(ki6.M0(2131744474, null), false, true);
                j2.addView(v61Var, nqh.o(-1, 48));
                kd6 kd6Var = new kd6(context2, F);
                kd6Var.setText(nm.S2(ki6.M0(2131744473, null), -1, 0, new qh1(context2, (byte) 19), null));
                kd6Var.setGravity(17);
                kd6Var.setTextSize(1, 13.0f);
                cke.X(kd6Var, aje.v6, F);
                cke.G(kd6Var, aje.Rc, F);
                j2.addView(kd6Var, nqh.t(-1, -2, 49, 14, 14, 14, 6));
                h.Q = j2;
                v61Var.setOnClickListener(new k35(a5bVar, h, v61Var, (byte) 22));
                h.setOnDismissListener(new ri8(r0bVar, (byte) 9));
                h.F(i2);
                e T2 = LaunchActivity.T();
                if (!nm.S1() && T2 != null && !nm.w1(T2)) {
                    h.U(T2);
                }
                h.show();
            }
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = yv7.E3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            yv7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            yv7.f(i2).k(i, new Object[0]);
        }
    }

    public final dmc k(long j) {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i < longSparseArray.size()) {
                f5b f5bVar = (f5b) longSparseArray.valueAt(i);
                for (int i2 = 0; i2 < f5bVar.l.size(); i2++) {
                    dmc dmcVar = (dmc) f5bVar.l.get(i2);
                    if (dmcVar != null && (starGift = dmcVar.gift) != null && starGift.id == j) {
                        return dmcVar;
                    }
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final void k0(final xa7 xa7Var, final long j, final Runnable runnable, final boolean z) {
        int i;
        if (xa7Var == null) {
            runnable.run();
            return;
        }
        final long E0 = xa7.E0(xa7Var.k);
        final int j1 = xa7Var.j1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) xa7Var.k.media;
        cxd cxdVar = new cxd();
        int i2 = this.a;
        cxdVar.peer = gj7.w1(i2).n1(E0);
        cxdVar.flags |= 32768;
        cxdVar.schedule_date = xa7Var.k.date;
        cxdVar.id = j1;
        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = new TLRPC.TL_inputMediaPaidMedia();
        tL_inputMediaPaidMedia.stars_amount = j;
        byte b = 0;
        int i3 = 0;
        while (i3 < tL_messageMediaPaidMedia.extended_media.size()) {
            efc efcVar = tL_messageMediaPaidMedia.extended_media.get(i3);
            if (!(efcVar instanceof ffc)) {
                runnable.run();
                return;
            }
            TLRPC.MessageMedia messageMedia = ((ffc) efcVar).media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                f6c f6cVar = new f6c(b);
                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia).photo;
                i = i3;
                f6cVar.id = photo.id;
                f6cVar.access_hash = photo.access_hash;
                f6cVar.file_reference = photo.file_reference;
                tL_inputMediaPhoto.id = f6cVar;
                tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaPhoto);
            } else {
                i = i3;
                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                    i3c i3cVar = new i3c((byte) 0);
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) messageMedia).document;
                    i3cVar.id = document.id;
                    i3cVar.access_hash = document.access_hash;
                    i3cVar.file_reference = document.file_reference;
                    tL_inputMediaDocument.id = i3cVar;
                    tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaDocument);
                }
            }
            i3 = i + 1;
            b = 0;
        }
        cxdVar.media = tL_inputMediaPaidMedia;
        ConnectionsManager.getInstance(i2).sendRequest(cxdVar, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                nm.h3(new nl7(o5b.this, tLObject, runnable, tL_error, z, E0, j1, xa7Var, j));
            }
        });
    }

    public final TL_stars.StarsAmount m() {
        return n(null, true, false);
    }

    public final TL_stars.StarsAmount n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            ?? tLMethod = new TLMethod();
            tLMethod.ton = this.b;
            tLMethod.peer = new TLObject();
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ata(this, runnable, (byte) 5));
        }
        if (z && this.g > 0) {
            uk n = uk.n(this.f);
            return uk.h(Math.max(0L, n.a() - this.g), n.a).q();
        }
        return this.f;
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final uk p() {
        vk vkVar;
        uk m = uk.m(m());
        if (m == null) {
            if (this.b) {
                vkVar = vk.b;
            } else {
                vkVar = vk.a;
            }
            return uk.j(0L, vkVar);
        }
        return m;
    }

    public final ArrayList r() {
        if (!this.k && !this.l) {
            this.k = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new t4b(this, (byte) 3));
            return this.m;
        }
        return this.m;
    }

    public final ArrayList s() {
        if (!this.n && !this.o) {
            this.n = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new t4b(this, (byte) 4));
            return this.p;
        }
        return this.p;
    }

    public final ArrayList w() {
        if (!this.h && !this.i) {
            this.h = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new t4b(this, (byte) 1));
            return this.j;
        }
        return this.j;
    }

    public final long x(xa7 xa7Var) {
        Long E1;
        Long l;
        m5b m5bVar = this.B;
        if (m5bVar != null && m5bVar.a.equals(h5b.b(xa7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        if (xa7Var == null) {
            E1 = null;
        } else {
            E1 = xa7Var.E1();
        }
        if (E1 != null) {
            return E1.longValue();
        }
        Long B1 = gj7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final long y(h5b h5bVar, qfc qfcVar) {
        ArrayList<tfc> arrayList;
        Long l;
        m5b m5bVar = this.B;
        if (m5bVar != null && m5bVar.a.equals(h5bVar) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long l2 = null;
        if (qfcVar != null && (arrayList = qfcVar.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                tfc tfcVar = arrayList.get(i);
                i++;
                tfc tfcVar2 = tfcVar;
                if (tfcVar2 != null && tfcVar2.my) {
                    if (tfcVar2.anonymous) {
                        l2 = 2666000L;
                        break;
                    }
                    cic cicVar = tfcVar2.peer_id;
                    if (cicVar != null) {
                        l2 = Long.valueOf(fj3.n(cicVar));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long B1 = gj7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, d8f d8fVar) {
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.user_id = gj7.w1(i).s1(j);
        if (j2 != 0) {
            tLMethod.parent_peer = gj7.w1(i).n1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new hi1(d8fVar, (byte) 2));
    }
}
