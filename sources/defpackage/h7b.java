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
public final class h7b {
    public static volatile h7b[][] S = (h7b[][]) Array.newInstance(h7b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance(Object.class, 2, 4);
    public boolean A;
    public f7b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public c7b N;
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

    public h7b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static ule F() {
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            return T2.getResourceProvider();
        }
        return null;
    }

    public static h7b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, uk ukVar) {
        if (ukVar == null || u(i, ukVar.a).p().b >= ukVar.b) {
            return true;
        }
        return false;
    }

    public static void c(String str) {
        v41 Y;
        e R = LaunchActivity.R();
        if (R != null && R.visibleDialog == null) {
            Y = v41.b0(R);
        } else {
            Y = v41.Y();
        }
        Y.Q(2131624012, 36, v41.W(str)).j();
    }

    public static void d0(Context context, ule uleVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        String M0 = fj6.M0(2131744480, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131744481, null);
        h50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public static boolean h(voc vocVar, voc vocVar2) {
        int i = vocVar.flags;
        if ((i & 2048) == 0 || (vocVar2.flags & 2048) == 0 || vocVar.saved_id != vocVar2.saved_id) {
            if ((i & 8) != 0 && (vocVar2.flags & 8) != 0 && vocVar.msg_id == vocVar2.msg_id) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static xrc i(ArrayList arrayList, Class cls) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xrc xrcVar = (xrc) obj;
                if (cls.isInstance(xrcVar)) {
                    return (xrc) cls.cast(xrcVar);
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
            xrc xrcVar = (xrc) obj;
            if (cls.isInstance(xrcVar)) {
                arrayList2.add((xrc) cls.cast(xrcVar));
            }
        }
        return arrayList2;
    }

    public static long l(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
            return ((TLRPC.TL_messages_sendMessage) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof v5e) {
            return ((v5e) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof u5e) {
            return ((u5e) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof b0e) {
            b0e b0eVar = (b0e) tLObject;
            return b0eVar.allow_paid_stars / b0eVar.id.size();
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

    public static h7b t(int i) {
        return v(i, false);
    }

    public static h7b u(int i, vk vkVar) {
        boolean z;
        if (vkVar == vk.b) {
            z = true;
        } else {
            z = false;
        }
        return v(i, z);
    }

    public static h7b v(int i, boolean z) {
        h7b h7bVar;
        h7b h7bVar2 = S[z ? 1 : 0][i];
        if (h7bVar2 == null) {
            synchronized (T[z ? 1 : 0][i]) {
                h7bVar = S[z ? 1 : 0][i];
                if (h7bVar == null) {
                    h7b[] h7bVarArr = S[z ? 1 : 0];
                    h7b h7bVar3 = new h7b(i, z);
                    h7bVarArr[i] = h7bVar3;
                    h7bVar = h7bVar3;
                }
            }
            return h7bVar;
        }
        return h7bVar2;
    }

    public final long A(int i, long j) {
        f7b f7bVar = this.B;
        if (f7bVar != null) {
            a7b a7bVar = f7bVar.a;
            if (a7bVar.a == j && a7bVar.b == i && f7bVar.l) {
                return f7bVar.h;
            }
            return 0L;
        }
        return 0L;
    }

    public final long B(dc7 dc7Var) {
        TLRPC.Message message;
        if (dc7Var != null && (message = dc7Var.k) != null) {
            if ((message.isThreadMessage || dc7Var.y3()) && dc7Var.k.fwd_from != null) {
                return A(dc7Var.k.fwd_from.saved_from_msg_id, dc7Var.d1());
            }
            return A(dc7Var.j1(), dc7.E0(dc7Var.k));
        }
        return 0L;
    }

    public final x6b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        x6b x6bVar = (x6b) longSparseArray.get(j);
        if (x6bVar == null && z) {
            x6b x6bVar2 = new x6b(this.a, j);
            longSparseArray.put(j, x6bVar2);
            return x6bVar2;
        }
        return x6bVar;
    }

    public final y6b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        y6b y6bVar = (y6b) longSparseArray.get(j);
        if (y6bVar == null && z) {
            y6b y6bVar2 = new y6b(this.a, j, true);
            longSparseArray.put(j, y6bVar2);
            return y6bVar2;
        }
        return y6bVar;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ubf ubfVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        ule F = F();
        if (starGift != null && context != null) {
            if (!this.e) {
                o(new mu0(this, ubfVar, starGift, j, tL_textWithEntities, z, (byte) 8));
                return;
            }
            ?? tLObject = new TLObject();
            tLObject.slug = starGift.slug;
            tLObject.to_id = mk7.w1(this.a).n1(j);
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
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new sua(this, ubfVar, (byte) 7));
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

    public final void H(long j, ubf ubfVar) {
        sid sidVar = (sid) this.M.get(Long.valueOf(j));
        if (sidVar != null) {
            ubfVar.a(sidVar);
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new eg7(this, j, ubfVar, (byte) 17));
    }

    public final void J(w9c w9cVar, ubf ubfVar) {
        ze zeVar = new ze(3, null, a.b);
        zeVar.r(200L);
        s8e s8eVar = new s8e();
        s8eVar.stargift.add(w9cVar);
        ConnectionsManager.getInstance(this.a).sendRequest(s8eVar, new rv0(this, zeVar, w9cVar, ubfVar, (byte) 22));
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
        y6b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        x6b x6bVar = (x6b) this.K.get(j);
        if (x6bVar != null) {
            x6bVar.g();
        }
    }

    public final void N(l2d l2dVar) {
        if (l2dVar != null) {
            long j = l2dVar.id;
            y6b D = D(j, false);
            if (D != null && D.n != l2dVar.stargifts_count) {
                D.k(false);
            }
            x6b x6bVar = (x6b) this.K.get(j);
            if (x6bVar != null) {
                x6bVar.g();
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
                if (((y6b) longSparseArray.valueAt(i)).j(str)) {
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
                x6b x6bVar = (x6b) longSparseArray2.valueAt(i2);
                y6b y6bVar = x6bVar.g;
                if (y6bVar != null && y6bVar.j(str)) {
                    z = true;
                } else {
                    z = false;
                }
                for (y6b y6bVar2 : x6bVar.h.values()) {
                    if (!z && !y6bVar2.j(str)) {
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
        mk7.w1(i).o4(arrayList2, true);
        mk7.w1(i).h4(arrayList3, true);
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
        ex7.f(i).k(ex7.L3, new Object[0]);
        U();
    }

    public final void T(uid uidVar) {
        this.C = false;
        this.D = true;
        boolean z = uidVar instanceof vid;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (z) {
            vid vidVar = (vid) uidVar;
            mk7.w1(i).o4(vidVar.users, false);
            mk7.w1(i).h4(vidVar.chats, false);
            cn7.c0(i).s1(vidVar.users, vidVar.chats, true, true);
            arrayList.clear();
            arrayList.addAll(vidVar.gifts);
            ArrayList arrayList2 = this.J;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            Collections.sort(arrayList2, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new tn((byte) 17)), new tn((byte) 18)));
            ArrayList arrayList3 = this.I;
            arrayList3.clear();
            arrayList3.addAll(arrayList);
            Collections.sort(arrayList3, Comparator$CC.comparingInt(new tn((byte) 19)));
            this.F = vidVar.hash;
            this.G = System.currentTimeMillis();
            ex7.f(i).k(ex7.L3, new Object[0]);
            ArrayList<TL_stars.StarGift> arrayList4 = vidVar.gifts;
            int i2 = this.F;
            long j = this.G;
            cn7 c0 = cn7.c0(i);
            c0.a.b(new rl7(c0, arrayList4, i2, j));
        } else if (uidVar instanceof wid) {
            int i3 = this.F;
            long currentTimeMillis = System.currentTimeMillis();
            this.G = currentTimeMillis;
            cn7 c02 = cn7.c0(i);
            c02.a.b(new rl7(c02, arrayList, i3, currentTimeMillis));
        }
    }

    public final void U() {
        if (!this.C) {
            if (!this.D || System.currentTimeMillis() - this.G >= 60000) {
                this.C = true;
                boolean z = this.E;
                int i = this.a;
                if (!z) {
                    w6a w6aVar = new w6a(this, (byte) 16);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    cn7 c0 = cn7.c0(i);
                    c0.a.b(new g6b(c0, arrayList3, arrayList2, arrayList, w6aVar, (byte) 1));
                    return;
                }
                int i2 = this.F;
                fq9 fq9Var = new fq9(this, (byte) 14);
                ?? tLMethod = new TLMethod();
                tLMethod.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new dra(fq9Var, (byte) 1));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new m6b(this, (byte) 0));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new j32(this, i, (byte) 6));
        }
    }

    public final void X(defpackage.dc7 r38, defpackage.c7c r39, defpackage.vhd r40, java.lang.Runnable r41, defpackage.ubf r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7b.X(dc7, c7c, vhd, java.lang.Runnable, ubf):void");
    }

    public final void Y(final dc7 dc7Var, final c7c c7cVar, final vhd vhdVar, final ubf ubfVar) {
        long j;
        String str;
        k2d b2;
        zhc zhcVar;
        ukc ukcVar;
        if (vhdVar != null) {
            final Context context = a.b;
            final ule F = F();
            if (context == null) {
                return;
            }
            ArrayList<ddc> arrayList = vhdVar.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                ddc ddcVar = arrayList.get(i);
                i++;
                j2 += ddcVar.amount;
            }
            if (dc7Var != null) {
                TLRPC.Message message = dc7Var.k;
                if (message != null && (zhcVar = message.fwd_from) != null && (ukcVar = zhcVar.from_id) != null) {
                    j = gj3.n(ukcVar);
                } else {
                    j = dc7.E0(message);
                }
                if (j < 0 && dc7Var.d1() > 0 && (b2 = mk7.w1(this.a).b2(Long.valueOf(dc7Var.d1()))) != null && b2.bot) {
                    j = b2.id;
                }
            } else {
                j = vhdVar.bot_id;
            }
            final long j3 = j;
            int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            int i3 = this.a;
            if (i2 >= 0) {
                str = faf.r(mk7.w1(i3).b2(Long.valueOf(j3)));
            } else {
                bxb O0 = mk7.w1(i3).O0(Long.valueOf(-j3));
                if (O0 == null) {
                    str = "";
                } else {
                    str = O0.title;
                }
            }
            final String str2 = str;
            final String str3 = vhdVar.title;
            final int i4 = vhdVar.invoice.subscription_period;
            ?? tLMethod = new TLMethod();
            tLMethod.form_id = vhdVar.form_id;
            tLMethod.invoice = c7cVar;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final h7b h7bVar = h7b.this;
                    final ubf ubfVar2 = ubfVar;
                    final dc7 dc7Var2 = dc7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i5 = i4;
                    final String str5 = str3;
                    final c7c c7cVar2 = c7cVar;
                    final long j5 = j3;
                    final ule uleVar = F;
                    final vhd vhdVar2 = vhdVar;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.a6b.run():void");
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, lyb lybVar, nbf nbfVar) {
        if (lybVar != null && lybVar.subscription_pricing != null) {
            Context context = a.b;
            ule F = F();
            if (context != null) {
                long j = lybVar.subscription_pricing.amount;
                String str2 = lybVar.title;
                ?? tLObject = new TLObject();
                tLObject.hash = str;
                ?? tLMethod = new TLMethod();
                tLMethod.form_id = lybVar.subscription_form_id;
                tLMethod.invoice = tLObject;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ch7(this, nbfVar, j, str2, context, F, lybVar, str));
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
            int j1 = ((dc7) obj).j1();
            hashSet.add(Integer.valueOf(j1));
            if (this.Q.remove(Integer.valueOf(j1))) {
                this.R.put(Integer.valueOf(j1), new uka(this, hashSet, runnable, (byte) 22));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        wwe wweVar = mk7.w1(i).m4;
        TLRPC.TL_forumTopic g = wweVar.g(j, j2);
        if (g != null) {
            g.nopaid_messages_exception = z;
            sp6 sp6Var = wweVar.a;
            if (((ArrayList) sp6Var.f(j)) != null) {
                wweVar.getMessagesStorage().I1(wweVar.getConnectionsManager().getCurrentTime(), -j, (List) sp6Var.f(j), true);
            }
            ex7.f(i).k(ex7.U3, Long.valueOf(j2));
        }
    }

    public final void b(defpackage.dc7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7b.b(dc7):void");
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
                ((y6b) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
                i2++;
            }
            while (true) {
                LongSparseArray longSparseArray2 = this.K;
                if (i < longSparseArray2.size()) {
                    x6b x6bVar = (x6b) longSparseArray2.valueAt(i);
                    y6b y6bVar = x6bVar.g;
                    if (y6bVar != null) {
                        y6bVar.p(tL_starGiftUnique);
                    }
                    for (y6b y6bVar2 : x6bVar.h.values()) {
                        y6bVar2.p(tL_starGiftUnique);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final defpackage.f7b c0(final defpackage.dc7 r20, final defpackage.yv1 r21, final long r22, boolean r24, boolean r25, final java.lang.Long r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7b.c0(dc7, yv1, long, boolean, boolean, java.lang.Long):f7b");
    }

    public final void d(Activity activity, mtc mtcVar, nbf nbfVar, g8c g8cVar) {
        boolean z;
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!mk7.w1(i).n5()) {
            e R = LaunchActivity.R();
            if (R != null && R.getContext() != null) {
                d0(R.getContext(), R.getResourceProvider());
                return;
            } else {
                d0(activity, null);
                return;
            }
        }
        if (mk7.w1(this.a).r4.B0.f && g8cVar != null) {
            z = true;
        } else {
            z = false;
        }
        if ((z21.b() || !ck0.h().j()) && !z) {
            ?? tLObject = new TLObject();
            tLObject.stars = mtcVar.stars;
            tLObject.amount = mtcVar.amount;
            tLObject.currency = mtcVar.currency;
            tLObject.spend_purpose_peer = g8cVar;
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
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new pc8(this, nbfVar, (Object) tLObject2, (byte) 23));
        } else if (!ck0.h().j()) {
            nbfVar.a(Boolean.FALSE, "INVOICE DISABLED");
        } else {
            ?? tLObject4 = new TLObject();
            tLObject4.stars = mtcVar.stars;
            tLObject4.currency = mtcVar.currency;
            tLObject4.amount = mtcVar.amount;
            ?? obj = new Object();
            obj.b = "inapp";
            obj.a = mtcVar.store_product;
            ta9 a = obj.a();
            ug4.b("StarsController.buy starts queryProductDetails");
            ck0.h().o(Arrays.asList(a), new yu(nbfVar, (Object) tLObject4, mtcVar, activity, (byte) 25));
        }
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final nbf nbfVar) {
        int i;
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final ule F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof umc)) && context2 != null) {
            if (!this.e) {
                o(new sh7(this, nbfVar, j, tLObject, tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (tLObject instanceof umc) {
                i = ((umc) tLObject).months;
            } else {
                return;
            }
            final String k = gj3.k(this.a, j);
            final ?? tLObject2 = new TLObject();
            tLObject2.user_id = mk7.w1(this.a).s1(j);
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
                    final h7b h7bVar = h7b.this;
                    final nbf nbfVar2 = nbfVar;
                    final h7c h7cVar = tLObject2;
                    final Context context3 = context2;
                    final ule uleVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject5 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject6 = tLObject4;
                            boolean z2 = tLObject6 instanceof vhd;
                            final nbf nbfVar3 = nbfVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                h7b.c(str2);
                                nbfVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            vhd vhdVar = (vhd) tLObject6;
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.form_id = vhdVar.form_id;
                            tLMethod2.invoice = h7cVar;
                            ArrayList<ddc> arrayList = vhdVar.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                ddc ddcVar = arrayList.get(i2);
                                i2++;
                                j3 += ddcVar.amount;
                            }
                            final h7b h7bVar2 = h7b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(h7bVar2.a);
                            final Context context4 = context3;
                            final ule uleVar2 = uleVar;
                            final String str3 = str;
                            final long j4 = j2;
                            final TLObject tLObject7 = tLObject5;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tLMethod2, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject8, final TLRPC.TL_error tL_error3) {
                                    final h7b h7bVar3 = h7b.this;
                                    final nbf nbfVar4 = nbfVar3;
                                    final Context context5 = context4;
                                    final ule uleVar3 = uleVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final long j6 = j4;
                                    final TLObject tLObject9 = tLObject7;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            v41 Y;
                                            x86 x86Var;
                                            String str5;
                                            h7b h7bVar4 = h7b.this;
                                            TLObject tLObject10 = tLObject8;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            nbf nbfVar5 = nbfVar4;
                                            Context context6 = context5;
                                            ule uleVar4 = uleVar3;
                                            long j7 = j5;
                                            String str6 = str4;
                                            long j8 = j6;
                                            TLObject tLObject11 = tLObject9;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            if (R != null && R.visibleDialog == null) {
                                                Y = v41.b0(R);
                                            } else {
                                                Y = v41.Y();
                                            }
                                            if (!(tLObject10 instanceof aid)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!mk7.w1(h7bVar4.a).n5()) {
                                                            nbfVar5.a(Boolean.FALSE, null);
                                                            h7b.d0(context6, uleVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        a9b a9bVar = new a9b(context6, uleVar4, j7, 6, str6, new yn1(h7bVar4, zArr, j8, tLObject11, tL_textWithEntities5, nbfVar5, (byte) 5), 0L);
                                                        a9bVar.setOnDismissListener(new z5b((byte) 2, nbfVar5, zArr));
                                                        a9bVar.show();
                                                        return;
                                                    } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        nbfVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                nbfVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str5 = tL_error4.text;
                                                } else {
                                                    str5 = "FAILED_SEND_STARS";
                                                }
                                                Y.Q(2131624012, 36, fj6.a0(null, null, 2131743293, str5)).j();
                                                return;
                                            }
                                            Utilities.d.b(new f6b(h7bVar4, (aid) tLObject10, (byte) 4));
                                            h7bVar4.Q(true);
                                            nbfVar5.a(Boolean.TRUE, null);
                                            zzf b = ml0.a(h7bVar4.a).b();
                                            if (b != null && b.e(j8)) {
                                                SharedPreferences.Editor edit = mk7.w1(h7bVar4.a).d4.edit();
                                                edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            SharedPreferences.Editor edit2 = mk7.w1(h7bVar4.a).d4.edit();
                                            SharedPreferences.Editor putBoolean = edit2.putBoolean("show_gift_for_" + j8, true);
                                            putBoolean.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity != null && (x86Var = launchActivity.z0) != null) {
                                                x86Var.c(true);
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
            dc7 dc7Var = (dc7) list.get(0);
            long E0 = dc7.E0(dc7Var.k);
            int i = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
            int i2 = this.a;
            if (i >= 0) {
                mk7.w1(i2).i3(mk7.w1(i2).b2(Long.valueOf(E0)), 0, true, null);
            } else {
                mk7.w1(i2).h3(0, -E0, true);
            }
            v41.b0(LaunchActivity.T()).Q(2131624012, 36, l9b.b1(TextUtils.concat(fj6.G((int) dc7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", fj6.G((int) dc7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
        }
    }

    public final void f(final uhd uhdVar, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final nbf nbfVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final ule F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new ku0(this, nbfVar, uhdVar, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = gj3.k(this.a, j);
        ?? tLObject = new TLObject();
        tLObject.slug = starGift.slug;
        tLObject.to_id = mk7.w1(this.a).n1(j);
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
        tLMethod2.form_id = uhdVar.form_id;
        tLMethod2.invoice = tLObject;
        ArrayList<ddc> arrayList = uhdVar.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            ddc ddcVar = arrayList.get(i);
            j2 += ddcVar.amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error) {
                final h7b h7bVar = h7b.this;
                final nbf nbfVar2 = nbfVar;
                final Context context3 = context2;
                final ule uleVar = F;
                final long j4 = j3;
                final String str = k;
                final uhd uhdVar2 = uhdVar;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        v41 Y;
                        x86 x86Var;
                        char c;
                        String str2;
                        final h7b h7bVar2 = h7b.this;
                        TLObject tLObject4 = tLObject3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final nbf nbfVar3 = nbfVar2;
                        Context context4 = context3;
                        ule uleVar2 = uleVar;
                        long j6 = j4;
                        String str3 = str;
                        final uhd uhdVar3 = uhdVar2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e R = LaunchActivity.R();
                        if (R != null && R.visibleDialog == null) {
                            Y = v41.b0(R);
                        } else {
                            Y = v41.Y();
                        }
                        if (!(tLObject4 instanceof aid)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!mk7.w1(h7bVar2.a).n5()) {
                                        nbfVar3.a(Boolean.FALSE, null);
                                        h7b.d0(context4, uleVar2);
                                        return;
                                    }
                                    final boolean[] zArr = {false};
                                    a9b a9bVar = new a9b(context4, uleVar2, j6, 6, str3, new Runnable() {
                                        @Override
                                        public final void run() {
                                            zArr[0] = true;
                                            h7b.this.f(uhdVar3, starGift3, j7, tL_textWithEntities3, z3, nbfVar3);
                                        }
                                    }, 0L);
                                    a9bVar.setOnDismissListener(new z5b((byte) 0, nbfVar3, zArr));
                                    a9bVar.show();
                                    return;
                                }
                                c = 0;
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    nbfVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            } else {
                                c = 0;
                            }
                            nbfVar3.a(Boolean.FALSE, null);
                            if (tL_error2 != null) {
                                str2 = tL_error2.text;
                            } else {
                                str2 = "FAILED_SEND_STARS";
                            }
                            Object[] objArr = new Object[1];
                            objArr[c] = str2;
                            Y.Q(2131624012, 36, fj6.a0(null, null, 2131743293, objArr)).j();
                            return;
                        }
                        Utilities.d.b(new f6b(h7bVar2, (aid) tLObject4, (byte) 0));
                        h7bVar2.D = false;
                        h7bVar2.E = true;
                        h7bVar2.G = 0L;
                        h7bVar2.U();
                        h7bVar2.M(j7);
                        h7bVar2.Q(true);
                        nbfVar3.a(Boolean.TRUE, null);
                        zzf b = ml0.a(h7bVar2.a).b();
                        if (b != null && b.e(j7)) {
                            mk7.w1(h7bVar2.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        mk7.w1(h7bVar2.a).d4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null && (x86Var = launchActivity.z0) != null) {
                            x86Var.c(true);
                        }
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (!this.e) {
            o(new hb9(this, launchActivity, j, str, (byte) 8));
        } else {
            g0(launchActivity, j, str);
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final mea meaVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final ule F = F();
        if (starGift != null && context2 != null) {
            if (!this.e) {
                o(new Runnable() {
                    @Override
                    public final void run() {
                        h7b h7bVar = h7b.this;
                        boolean z3 = h7bVar.e;
                        mea meaVar2 = meaVar;
                        if (!z3) {
                            h7b.c("NO_BALANCE");
                            meaVar2.a(Boolean.FALSE, null);
                            return;
                        }
                        h7bVar.g(starGift, z, z2, j, tL_textWithEntities, meaVar2);
                    }
                });
                return;
            }
            final String k = gj3.k(this.a, j);
            final ?? tLObject = new TLObject();
            tLObject.hide_name = z;
            tLObject.peer = mk7.w1(this.a).n1(j);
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
                    final h7b h7bVar = h7b.this;
                    final mea meaVar2 = meaVar;
                    final j7c j7cVar = tLObject;
                    final Context context3 = context2;
                    final ule uleVar = F;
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
                            boolean z5 = tLObject4 instanceof uhd;
                            final mea meaVar3 = meaVar2;
                            if (!z5) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                h7b.c(str2);
                                meaVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            uhd uhdVar = (uhd) tLObject4;
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.form_id = uhdVar.form_id;
                            tLMethod2.invoice = j7cVar;
                            ArrayList<ddc> arrayList = uhdVar.invoice.prices;
                            int size = arrayList.size();
                            int i = 0;
                            final long j3 = 0;
                            while (i < size) {
                                ddc ddcVar = arrayList.get(i);
                                i++;
                                j3 += ddcVar.amount;
                            }
                            final h7b h7bVar2 = h7b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(h7bVar2.a);
                            final Context context4 = context3;
                            final ule uleVar2 = uleVar;
                            final String str3 = str;
                            final TL_stars.StarGift starGift3 = starGift2;
                            final boolean z6 = z3;
                            final boolean z7 = z4;
                            final long j4 = j2;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tLMethod2, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject5, final TLRPC.TL_error tL_error3) {
                                    final h7b h7bVar3 = h7b.this;
                                    final mea meaVar4 = meaVar3;
                                    final Context context5 = context4;
                                    final ule uleVar3 = uleVar2;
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
                                            v41 Y;
                                            String str5;
                                            SpannableStringBuilder spannableStringBuilder;
                                            x86 x86Var;
                                            ?? r9;
                                            String str6;
                                            h7b h7bVar4 = h7b.this;
                                            TLObject tLObject6 = tLObject5;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            mea meaVar5 = meaVar4;
                                            Context context6 = context5;
                                            ule uleVar4 = uleVar3;
                                            long j7 = j5;
                                            String str7 = str4;
                                            TL_stars.StarGift starGift5 = starGift4;
                                            boolean z10 = z8;
                                            boolean z11 = z9;
                                            long j8 = j6;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            if (R != null && R.visibleDialog == null) {
                                                Y = v41.b0(R);
                                            } else {
                                                Y = v41.Y();
                                            }
                                            if (!(tLObject6 instanceof aid)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!mk7.w1(h7bVar4.a).n5()) {
                                                            meaVar5.a(Boolean.FALSE, null);
                                                            h7b.d0(context6, uleVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        a9b a9bVar = new a9b(context6, uleVar4, j7, 6, str7, new k6b(h7bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, meaVar5), 0L);
                                                        a9bVar.setOnDismissListener(new yg(meaVar5, zArr, (byte) 16));
                                                        a9bVar.show();
                                                        return;
                                                    } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        meaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        meaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                meaVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str6 = tL_error4.text;
                                                } else {
                                                    str6 = "FAILED_SEND_STARS";
                                                }
                                                Y.Q(2131624012, 36, fj6.a0(null, null, 2131743293, str6)).j();
                                                return;
                                            }
                                            Utilities.d.b(new f6b(h7bVar4, (aid) tLObject6, (byte) 3));
                                            h7bVar4.D = false;
                                            h7bVar4.E = true;
                                            h7bVar4.G = 0L;
                                            h7bVar4.U();
                                            h7bVar4.M(j8);
                                            h7bVar4.Q(true);
                                            meaVar5.a(Boolean.TRUE, null);
                                            zzf b = ml0.a(h7bVar4.a).b();
                                            if (b != null && b.e(j8)) {
                                                mk7.w1(h7bVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            if (starGift5 != null && starGift5.limited_per_user) {
                                                int i2 = starGift5.per_user_remains - 1;
                                                starGift5.per_user_remains = i2;
                                                spannableStringBuilder = nm.X2(fj6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                                str5 = str7;
                                            } else {
                                                str5 = str7;
                                                spannableStringBuilder = null;
                                            }
                                            if (j8 < 0) {
                                                long j9 = -j8;
                                                dxb P0 = mk7.w1(h7bVar4.a).P0(j9);
                                                if (P0 != null) {
                                                    P0.stargifts_count++;
                                                    P0.flags2 |= 262144;
                                                    mk7.w1(h7bVar4.a).g4(P0);
                                                }
                                                if (R instanceof ProfileActivity) {
                                                    ProfileActivity profileActivity = (ProfileActivity) R;
                                                    if (profileActivity.a() == j8) {
                                                        e09 e09Var = profileActivity.R;
                                                        if (e09Var != null) {
                                                            e09Var.T1(true);
                                                            profileActivity.R.m1(14);
                                                            r9 = 0;
                                                            profileActivity.H3(false);
                                                        } else {
                                                            r9 = 0;
                                                        }
                                                        v41 b0 = v41.b0(R);
                                                        TLRPC.Document document = starGift5.sticker;
                                                        String M0 = fj6.M0(2131744529, null);
                                                        if (spannableStringBuilder == null) {
                                                            Object[] objArr = new Object[1];
                                                            objArr[r9] = str5;
                                                            spannableStringBuilder = nm.X2(fj6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                        }
                                                        b0.s(document, M0, spannableStringBuilder).k(r9);
                                                    }
                                                }
                                                Bundle bundle = new Bundle();
                                                bundle.putLong("chat_id", j9);
                                                bundle.putBoolean("open_gifts", true);
                                                ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                                profileActivity2.whenFullyVisible(new sh7(profileActivity2, starGift5, spannableStringBuilder, j7, str5, (byte) 19));
                                                R.presentFragment(profileActivity2);
                                            } else if ((R instanceof yv1) && ((yv1) R).a() == j8) {
                                                v41 b02 = v41.b0(R);
                                                TLRPC.Document document2 = starGift5.sticker;
                                                String M02 = fj6.M0(2131744529, null);
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = nm.X2(fj6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                                }
                                                b02.s(document2, M02, spannableStringBuilder).k(true);
                                            } else {
                                                ex7 f = ex7.f(h7bVar4.a);
                                                int i3 = ex7.u;
                                                Long valueOf = Long.valueOf(j8);
                                                Boolean bool = Boolean.FALSE;
                                                f.k(i3, valueOf, bool);
                                                ex7.f(h7bVar4.a).k(ex7.t, Long.valueOf(j8), bool);
                                                yv1 ra = yv1.ra(j8);
                                                ra.whenFullyVisible(new hb9(ra, starGift5, spannableStringBuilder, j7, (byte) 7));
                                                R.presentFragment(ra);
                                            }
                                            mk7.w1(h7bVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity != null && (x86Var = launchActivity.z0) != null) {
                                                x86Var.c(true);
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
            new a9b(launchActivity, null, j, 4, str, new sd((byte) 10), 0L).show();
            return;
        }
        e T2 = LaunchActivity.T();
        if (T2 == null) {
            return;
        }
        o41 K = v41.b0(T2).K(2131624238, fj6.M0(2131744384, null), fj6.M0(2131744383, null), new uua((byte) 6));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.user_id = mk7.w1(i).s1(j);
        if (j2 != 0) {
            tLMethod.parent_peer = mk7.w1(i).n1(j2);
        }
        tLMethod.refund_charged = z;
        tLMethod.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                nm.h3(new tl7(h7b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, lyb lybVar, nbf nbfVar) {
        String str2;
        if (lybVar != null && lybVar.subscription_pricing != null) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            Context context2 = context;
            ule F = F();
            long j = lybVar.subscription_pricing.amount;
            if (context2 != null) {
                int i = t9f.w0;
                boolean[] zArr = {false};
                t6b t6bVar = new t6b(this, j, i, zArr, nbfVar, context2, F, lybVar, str);
                o1b o1bVar = new o1b(this, zArr, nbfVar);
                dz0 h = y69.h(1, F, context2, false);
                LinearLayout j2 = y69.j(context2, 1);
                j2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(8.0f));
                FrameLayout frameLayout = new FrameLayout(context2);
                frameLayout.addView(new r8b(context2, 40, 0), euh.c(-1.0f, -1));
                cg0 cg0Var = new cg0(context2);
                cg0Var.setRoundRadius(nm.M(80.0f));
                sd0 sd0Var = new sd0((ule) null);
                sd0Var.r(lybVar.color);
                String str3 = lybVar.title;
                sd0Var.A = true;
                sd0Var.n = (byte) 0;
                sd0Var.m = false;
                sd0.a(str3, null, null, sd0Var.q);
                TLRPC.Photo photo = lybVar.photo;
                if (photo != null) {
                    cg0Var.m(au5.i(pg4.y(photo.sizes, nm.M(80.0f), false, null, false), lybVar.photo), "80_80", sd0Var, lybVar);
                } else {
                    cg0Var.setImageDrawable(sd0Var);
                }
                frameLayout.addView(cg0Var, euh.e(80, 80, 17));
                Drawable drawable = context2.getResources().getDrawable(2131232792);
                int i2 = yle.b5;
                ane.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
                Drawable drawable2 = context2.getResources().getDrawable(2131232791);
                ImageView imageView = new ImageView(context2);
                imageView.setImageDrawable(drawable);
                frameLayout.addView(imageView, euh.e(26, 26, 17));
                imageView.setTranslationX(nm.M(26.0f));
                imageView.setTranslationY(nm.M(26.0f));
                imageView.setScaleX(1.2f);
                imageView.setScaleY(1.2f);
                ImageView imageView2 = new ImageView(context2);
                imageView2.setImageDrawable(drawable2);
                frameLayout.addView(imageView2, euh.e(26, 26, 17));
                imageView2.setTranslationX(nm.M(26.0f));
                imageView2.setTranslationY(nm.M(26.0f));
                z8b z8bVar = new z8b(i, F, context2);
                u0i.a(z8bVar);
                z8bVar.setOnClickListener(new g8b(z8bVar, (byte) 0));
                frameLayout.addView(z8bVar, euh.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                j2.addView(frameLayout, euh.r(-1, 117, 7));
                TextView k = y69.k(context2, 1, 20.0f);
                k.setTypeface(nm.o());
                int i3 = yle.d5;
                nu8.y(k, i3, F, null, 2131744432);
                k.setGravity(17);
                TextView l = y69.l(j2, k, euh.t(-2, -2, 1, 0, 8, 0, 0), context2);
                l.setTextSize(1, 14.0f);
                ane.X(l, i3, F);
                jtc jtcVar = lybVar.subscription_pricing;
                int i4 = jtcVar.period;
                if (i4 == 2592000) {
                    l.setText(nm.X2(fj6.G((int) jtcVar.amount, "StarsSubscribeText", lybVar.title)));
                } else {
                    if (i4 == 300) {
                        str2 = "5 minutes";
                    } else {
                        str2 = "a minute";
                    }
                    l.setText(nm.X2(fj6.G((int) jtcVar.amount, "StarsSubscribeTextTest", lybVar.title, str2)));
                }
                l.setMaxWidth(an5.a(l.getText(), l.getPaint()));
                l.setGravity(17);
                j2.addView(l, euh.t(-2, -2, 1, 0, 6, 0, 22));
                if (!TextUtils.isEmpty(lybVar.about)) {
                    TextView textView = new TextView(context2);
                    textView.setTextSize(1, 14.0f);
                    ane.X(textView, i3, F);
                    textView.setText(oz3.m(lybVar.about, textView.getPaint().getFontMetricsInt(), false, null, 0));
                    textView.setGravity(17);
                    j2.addView(textView, euh.t(-2, -2, 1, 0, 6, 0, 22));
                }
                w61 w61Var = new w61(F, context2, true);
                w61Var.i(fj6.M0(2131744441, null), false, true);
                j2.addView(w61Var, euh.o(-1, 48));
                od6 od6Var = new od6(context2, F);
                od6Var.setText(nm.S2(fj6.M0(2131744440, null), -1, 0, new rh1(context2, (byte) 19), null));
                od6Var.setGravity(17);
                od6Var.setTextSize(1, 13.0f);
                ane.X(od6Var, yle.v6, F);
                ane.G(od6Var, yle.Rc, F);
                j2.addView(od6Var, euh.t(-1, -2, 49, 14, 14, 14, 6));
                h.Q = j2;
                w61Var.setOnClickListener(new l35(t6bVar, h, w61Var, (byte) 22));
                h.setOnDismissListener(new jk8(o1bVar, (byte) 9));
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
        int i = ex7.E3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            ex7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            ex7.f(i2).k(i, new Object[0]);
        }
    }

    public final voc k(long j) {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i < longSparseArray.size()) {
                y6b y6bVar = (y6b) longSparseArray.valueAt(i);
                for (int i2 = 0; i2 < y6bVar.l.size(); i2++) {
                    voc vocVar = (voc) y6bVar.l.get(i2);
                    if (vocVar != null && (starGift = vocVar.gift) != null && starGift.id == j) {
                        return vocVar;
                    }
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final void k0(final dc7 dc7Var, final long j, final Runnable runnable, final boolean z) {
        int i;
        if (dc7Var == null) {
            runnable.run();
            return;
        }
        final long E0 = dc7.E0(dc7Var.k);
        final int j1 = dc7Var.j1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) dc7Var.k.media;
        xzd xzdVar = new xzd();
        int i2 = this.a;
        xzdVar.peer = mk7.w1(i2).n1(E0);
        xzdVar.flags |= 32768;
        xzdVar.schedule_date = dc7Var.k.date;
        xzdVar.id = j1;
        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = new TLRPC.TL_inputMediaPaidMedia();
        tL_inputMediaPaidMedia.stars_amount = j;
        byte b = 0;
        int i3 = 0;
        while (i3 < tL_messageMediaPaidMedia.extended_media.size()) {
            whc whcVar = tL_messageMediaPaidMedia.extended_media.get(i3);
            if (!(whcVar instanceof xhc)) {
                runnable.run();
                return;
            }
            TLRPC.MessageMedia messageMedia = ((xhc) whcVar).media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                w8c w8cVar = new w8c(b);
                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia).photo;
                i = i3;
                w8cVar.id = photo.id;
                w8cVar.access_hash = photo.access_hash;
                w8cVar.file_reference = photo.file_reference;
                tL_inputMediaPhoto.id = w8cVar;
                tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaPhoto);
            } else {
                i = i3;
                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                    z5c z5cVar = new z5c((byte) 0);
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) messageMedia).document;
                    z5cVar.id = document.id;
                    z5cVar.access_hash = document.access_hash;
                    z5cVar.file_reference = document.file_reference;
                    tL_inputMediaDocument.id = z5cVar;
                    tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaDocument);
                }
            }
            i3 = i + 1;
            b = 0;
        }
        xzdVar.media = tL_inputMediaPaidMedia;
        ConnectionsManager.getInstance(i2).sendRequest(xzdVar, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                nm.h3(new sm7(h7b.this, tLObject, runnable, tL_error, z, E0, j1, dc7Var, j));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new sua(this, runnable, (byte) 6));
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
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new m6b(this, (byte) 3));
            return this.m;
        }
        return this.m;
    }

    public final ArrayList s() {
        if (!this.n && !this.o) {
            this.n = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new m6b(this, (byte) 4));
            return this.p;
        }
        return this.p;
    }

    public final ArrayList w() {
        if (!this.h && !this.i) {
            this.h = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new m6b(this, (byte) 1));
            return this.j;
        }
        return this.j;
    }

    public final long x(dc7 dc7Var) {
        Long E1;
        Long l;
        f7b f7bVar = this.B;
        if (f7bVar != null && f7bVar.a.equals(a7b.b(dc7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        if (dc7Var == null) {
            E1 = null;
        } else {
            E1 = dc7Var.E1();
        }
        if (E1 != null) {
            return E1.longValue();
        }
        Long B1 = mk7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final long y(a7b a7bVar, iic iicVar) {
        ArrayList<lic> arrayList;
        Long l;
        f7b f7bVar = this.B;
        if (f7bVar != null && f7bVar.a.equals(a7bVar) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long l2 = null;
        if (iicVar != null && (arrayList = iicVar.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                lic licVar = arrayList.get(i);
                i++;
                lic licVar2 = licVar;
                if (licVar2 != null && licVar2.my) {
                    if (licVar2.anonymous) {
                        l2 = 2666000L;
                        break;
                    }
                    ukc ukcVar = licVar2.peer_id;
                    if (ukcVar != null) {
                        l2 = Long.valueOf(gj3.n(ukcVar));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long B1 = mk7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, ubf ubfVar) {
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.user_id = mk7.w1(i).s1(j);
        if (j2 != 0) {
            tLMethod.parent_peer = mk7.w1(i).n1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ii1(ubfVar, (byte) 2));
    }
}
