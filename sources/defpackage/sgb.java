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
public final class sgb {
    public static volatile sgb[][] S = (sgb[][]) Array.newInstance(sgb.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance(Object.class, 2, 4);
    public boolean A;
    public qgb B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public ngb N;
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

    public sgb(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static krd F() {
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            return T2.getResourceProvider();
        }
        return null;
    }

    public static sgb I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, hl hlVar) {
        if (hlVar == null || u(i, hlVar.a).p().b >= hlVar.b) {
            return true;
        }
        return false;
    }

    public static void c(String str) {
        x51 Y;
        e R = LaunchActivity.R();
        if (R != null && R.visibleDialog == null) {
            Y = x51.b0(R);
        } else {
            Y = x51.Y();
        }
        Y.Q(2131624012, 36, x51.W(str)).j();
    }

    public static void d0(Context context, krd krdVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        String M0 = qo6.M0(2131744513, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131744514, null);
        w50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public static boolean h(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
        int i = savedStarGift.flags;
        if ((i & 2048) == 0 || (savedStarGift2.flags & 2048) == 0 || savedStarGift.saved_id != savedStarGift2.saved_id) {
            if ((i & 8) != 0 && (savedStarGift2.flags & 8) != 0 && savedStarGift.msg_id == savedStarGift2.msg_id) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static TL_stars.StarGiftAttribute i(ArrayList arrayList, Class cls) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj;
                if (cls.isInstance(starGiftAttribute)) {
                    return (TL_stars.StarGiftAttribute) cls.cast(starGiftAttribute);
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
            TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj;
            if (cls.isInstance(starGiftAttribute)) {
                arrayList2.add((TL_stars.StarGiftAttribute) cls.cast(starGiftAttribute));
            }
        }
        return arrayList2;
    }

    public static long l(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
            return ((TLRPC.TL_messages_sendMessage) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof abd) {
            return ((abd) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof zad) {
            return ((zad) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof e5d) {
            e5d e5dVar = (e5d) tLObject;
            return e5dVar.allow_paid_stars / e5dVar.id.size();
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

    public static sgb t(int i) {
        return v(i, false);
    }

    public static sgb u(int i, il ilVar) {
        boolean z;
        if (ilVar == il.b) {
            z = true;
        } else {
            z = false;
        }
        return v(i, z);
    }

    public static sgb v(int i, boolean z) {
        sgb sgbVar;
        sgb sgbVar2 = S[z ? 1 : 0][i];
        if (sgbVar2 == null) {
            synchronized (T[z ? 1 : 0][i]) {
                sgbVar = S[z ? 1 : 0][i];
                if (sgbVar == null) {
                    sgb[] sgbVarArr = S[z ? 1 : 0];
                    sgb sgbVar3 = new sgb(i, z);
                    sgbVarArr[i] = sgbVar3;
                    sgbVar = sgbVar3;
                }
            }
            return sgbVar;
        }
        return sgbVar2;
    }

    public final long A(int i, long j) {
        qgb qgbVar = this.B;
        if (qgbVar != null) {
            lgb lgbVar = qgbVar.a;
            if (lgbVar.a == j && lgbVar.b == i && qgbVar.l) {
                return qgbVar.h;
            }
            return 0L;
        }
        return 0L;
    }

    public final long B(vh7 vh7Var) {
        TLRPC.Message message;
        if (vh7Var != null && (message = vh7Var.k) != null) {
            if ((message.isThreadMessage || vh7Var.w3()) && vh7Var.k.fwd_from != null) {
                return A(vh7Var.k.fwd_from.saved_from_msg_id, vh7Var.d1());
            }
            return A(vh7Var.i1(), vh7.E0(vh7Var.k));
        }
        return 0L;
    }

    public final igb C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        igb igbVar = (igb) longSparseArray.get(j);
        if (igbVar == null && z) {
            igb igbVar2 = new igb(this.a, j);
            longSparseArray.put(j, igbVar2);
            return igbVar2;
        }
        return igbVar;
    }

    public final jgb D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        jgb jgbVar = (jgb) longSparseArray.get(j);
        if (jgbVar == null && z) {
            jgb jgbVar2 = new jgb(this.a, j, true);
            longSparseArray.put(j, jgbVar2);
            return jgbVar2;
        }
        return jgbVar;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, qhe qheVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        krd F = F();
        if (starGift != null && context != null) {
            if (!this.e) {
                o(new mv0(this, qheVar, starGift, j, tL_textWithEntities, z, (byte) 8));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
            tL_inputInvoiceStarGiftResale.slug = starGift.slug;
            tL_inputInvoiceStarGiftResale.to_id = kq7.w1(this.a).n1(j);
            tL_inputInvoiceStarGiftResale.ton = this.b;
            tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
            tL_inputInvoiceStarGiftResale.show_name = !z;
            ?? tLMethod = new TLMethod();
            JSONObject u = nz0.u(F, false);
            if (u != null) {
                ?? tLObject = new TLObject();
                tLMethod.theme_params = tLObject;
                tLObject.data = u.toString();
            }
            tLMethod.invoice = tL_inputInvoiceStarGiftResale;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new x3b(this, qheVar, (byte) 7));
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

    public final void H(long j, qhe qheVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            qheVar.a(stargiftupgradepreview);
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new zl7(this, j, qheVar, (byte) 17));
    }

    public final void J(t4c t4cVar, qhe qheVar) {
        df dfVar = new df(3, null, a.b);
        dfVar.r(200L);
        xdd xddVar = new xdd();
        xddVar.stargift.add(t4cVar);
        ConnectionsManager.getInstance(this.a).sendRequest(xddVar, new rw0(this, dfVar, t4cVar, qheVar, (byte) 22));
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
        jgb D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        igb igbVar = (igb) this.K.get(j);
        if (igbVar != null) {
            igbVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            jgb D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            igb igbVar = (igb) this.K.get(j);
            if (igbVar != null) {
                igbVar.g();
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
                if (((jgb) longSparseArray.valueAt(i)).j(str)) {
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
                igb igbVar = (igb) longSparseArray2.valueAt(i2);
                jgb jgbVar = igbVar.g;
                if (jgbVar != null && jgbVar.j(str)) {
                    z = true;
                } else {
                    z = false;
                }
                for (jgb jgbVar2 : igbVar.h.values()) {
                    if (!z && !jgbVar2.j(str)) {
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
        kq7.w1(i).q4(arrayList2, true);
        kq7.w1(i).j4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new ho((byte) 14)), new ho((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$CC.comparingInt(new ho((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        e38.f(i).k(e38.L3, new Object[0]);
        U();
    }

    public final void T(yoc yocVar) {
        this.C = false;
        this.D = true;
        boolean z = yocVar instanceof zoc;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (z) {
            zoc zocVar = (zoc) yocVar;
            kq7.w1(i).q4(zocVar.users, false);
            kq7.w1(i).j4(zocVar.chats, false);
            at7.b0(i).r1(zocVar.users, zocVar.chats, true, true);
            arrayList.clear();
            arrayList.addAll(zocVar.gifts);
            ArrayList arrayList2 = this.J;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            Collections.sort(arrayList2, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new ho((byte) 17)), new ho((byte) 18)));
            ArrayList arrayList3 = this.I;
            arrayList3.clear();
            arrayList3.addAll(arrayList);
            Collections.sort(arrayList3, Comparator$CC.comparingInt(new ho((byte) 19)));
            this.F = zocVar.hash;
            this.G = System.currentTimeMillis();
            e38.f(i).k(e38.L3, new Object[0]);
            ArrayList<TL_stars.StarGift> arrayList4 = zocVar.gifts;
            int i2 = this.F;
            long j = this.G;
            at7 b0 = at7.b0(i);
            b0.a.b(new pr7(b0, arrayList4, i2, j));
        } else if (yocVar instanceof apc) {
            int i3 = this.F;
            long currentTimeMillis = System.currentTimeMillis();
            this.G = currentTimeMillis;
            at7 b02 = at7.b0(i);
            b02.a.b(new pr7(b02, arrayList, i3, currentTimeMillis));
        }
    }

    public final void U() {
        if (!this.C) {
            if (!this.D || System.currentTimeMillis() - this.G >= 60000) {
                this.C = true;
                boolean z = this.E;
                int i = this.a;
                if (!z) {
                    qha qhaVar = new qha(this, (byte) 14);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    at7 b0 = at7.b0(i);
                    b0.a.b(new pfb(b0, arrayList3, arrayList2, arrayList, qhaVar, (byte) 1));
                    return;
                }
                int i2 = this.F;
                rx9 rx9Var = new rx9(this, (byte) 14);
                ?? tLMethod = new TLMethod();
                tLMethod.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sja(rx9Var, (byte) 2));
            }
        }
    }

    public final void V() {
        if (!this.b && !this.x && !this.y) {
            this.x = true;
            ?? tLMethod = new TLMethod();
            tLMethod.peer = new TLRPC.TL_inputPeerSelf();
            String str = this.w;
            tLMethod.offset = str;
            if (str == null) {
                tLMethod.offset = "";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new wfb(this, (byte) 0));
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
            tLMethod.peer = new TLRPC.TL_inputPeerSelf();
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
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new g52(this, i, (byte) 6));
        }
    }

    public final void X(defpackage.vh7 r38, org.telegram.tgnet.TLRPC.InputInvoice r39, org.telegram.tgnet.TLRPC.TL_payments_paymentFormStars r40, java.lang.Runnable r41, defpackage.qhe r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sgb.X(vh7, org.telegram.tgnet.TLRPC$InputInvoice, org.telegram.tgnet.TLRPC$TL_payments_paymentFormStars, java.lang.Runnable, qhe):void");
    }

    public final void Y(final vh7 vh7Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final qhe qheVar) {
        long j;
        String str;
        TLRPC.User b2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final krd F = F();
            if (context == null) {
                return;
            }
            ArrayList<u5c> arrayList = tL_payments_paymentFormStars.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                u5c u5cVar = arrayList.get(i);
                i++;
                j2 += u5cVar.amount;
            }
            if (vh7Var != null) {
                TLRPC.Message message = vh7Var.k;
                if (message != null && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    j = dm3.n(peer);
                } else {
                    j = vh7.E0(message);
                }
                if (j < 0 && vh7Var.d1() > 0 && (b2 = kq7.w1(this.a).b2(Long.valueOf(vh7Var.d1()))) != null && b2.bot) {
                    j = b2.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            int i3 = this.a;
            if (i2 >= 0) {
                str = zfe.r(kq7.w1(i3).b2(Long.valueOf(j3)));
            } else {
                TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-j3));
                if (O0 == null) {
                    str = "";
                } else {
                    str = O0.title;
                }
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i4 = tL_payments_paymentFormStars.invoice.subscription_period;
            ?? tLMethod = new TLMethod();
            tLMethod.form_id = tL_payments_paymentFormStars.form_id;
            tLMethod.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final sgb sgbVar = sgb.this;
                    final qhe qheVar2 = qheVar;
                    final vh7 vh7Var2 = vh7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i5 = i4;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final krd krdVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.hfb.run():void");
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, jhe jheVar) {
        if (chatInvite != null && chatInvite.subscription_pricing != null) {
            Context context = a.b;
            krd F = F();
            if (context != null) {
                long j = chatInvite.subscription_pricing.amount;
                String str2 = chatInvite.title;
                TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
                tL_inputInvoiceChatInviteSubscription.hash = str;
                ?? tLMethod = new TLMethod();
                tLMethod.form_id = chatInvite.subscription_form_id;
                tLMethod.invoice = tL_inputInvoiceChatInviteSubscription;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ym7(this, jheVar, j, str2, context, F, chatInvite, str));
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
            int i1 = ((vh7) obj).i1();
            hashSet.add(Integer.valueOf(i1));
            if (this.Q.remove(Integer.valueOf(i1))) {
                this.R.put(Integer.valueOf(i1), new kta(this, hashSet, runnable, (byte) 21));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        u2e u2eVar = kq7.w1(i).m4;
        TLRPC.TL_forumTopic g = u2eVar.g(j, j2);
        if (g != null) {
            g.nopaid_messages_exception = z;
            fv6 fv6Var = u2eVar.a;
            if (((ArrayList) fv6Var.f(j)) != null) {
                u2eVar.getMessagesStorage().H1(u2eVar.getConnectionsManager().getCurrentTime(), -j, (List) fv6Var.f(j), true);
            }
            e38.f(i).k(e38.U3, Long.valueOf(j2));
        }
    }

    public final void b(defpackage.vh7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sgb.b(vh7):void");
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
                ((jgb) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
                i2++;
            }
            while (true) {
                LongSparseArray longSparseArray2 = this.K;
                if (i < longSparseArray2.size()) {
                    igb igbVar = (igb) longSparseArray2.valueAt(i);
                    jgb jgbVar = igbVar.g;
                    if (jgbVar != null) {
                        jgbVar.p(tL_starGiftUnique);
                    }
                    for (jgb jgbVar2 : igbVar.h.values()) {
                        jgbVar2.p(tL_starGiftUnique);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final defpackage.qgb c0(final defpackage.vh7 r20, final defpackage.rx1 r21, final long r22, boolean r24, boolean r25, final java.lang.Long r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sgb.c0(vh7, rx1, long, boolean, boolean, java.lang.Long):qgb");
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, jhe jheVar, TLRPC.InputPeer inputPeer) {
        boolean z;
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!kq7.w1(i).p5()) {
            e R = LaunchActivity.R();
            if (R != null && R.getContext() != null) {
                d0(R.getContext(), R.getResourceProvider());
                return;
            } else {
                d0(activity, null);
                return;
            }
        }
        if (kq7.w1(this.a).r4.B0.f && inputPeer != null) {
            z = true;
        } else {
            z = false;
        }
        if ((a41.b() || !vk0.h().j()) && !z) {
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.spend_purpose_peer = inputPeer;
            TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
            tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsTopup;
            ?? tLMethod = new TLMethod();
            JSONObject u = nz0.u(F(), false);
            if (u != null) {
                ?? tLObject = new TLObject();
                tLMethod.theme_params = tLObject;
                tLObject.data = u.toString();
            }
            tLMethod.invoice = tL_inputInvoiceStars;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ui8(this, jheVar, tL_inputInvoiceStars, (byte) 22));
        } else if (!vk0.h().j()) {
            jheVar.a(Boolean.FALSE, "INVOICE DISABLED");
        } else {
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup2 = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup2.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup2.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup2.amount = tL_starsTopupOption.amount;
            r53 r53Var = new r53();
            r53Var.c = "inapp";
            r53Var.b = tL_starsTopupOption.store_product;
            zh9 a = r53Var.a();
            mk4.b("StarsController.buy starts queryProductDetails");
            vk0.h().o(Arrays.asList(a), new mv(jheVar, tL_inputStorePaymentStarsTopup2, tL_starsTopupOption, activity, (byte) 25));
        }
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final jhe jheVar) {
        int i;
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final krd F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new un7(this, jheVar, j, tLObject, tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (tLObject instanceof TLRPC.TL_premiumGiftCodeOption) {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            } else {
                return;
            }
            final String k = dm3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = kq7.w1(this.a).s1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            ?? tLMethod = new TLMethod();
            JSONObject u = nz0.u(F, false);
            if (u != null) {
                ?? tLObject2 = new TLObject();
                tLMethod.theme_params = tLObject2;
                tLObject2.data = u.toString();
            }
            tLMethod.invoice = tL_inputInvoicePremiumGiftStars;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error) {
                    final sgb sgbVar = sgb.this;
                    final jhe jheVar2 = jheVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final krd krdVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject4 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject5 = tLObject3;
                            boolean z2 = tLObject5 instanceof TLRPC.TL_payments_paymentFormStars;
                            final jhe jheVar3 = jheVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                sgb.c(str2);
                                jheVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) tLObject5;
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.form_id = tL_payments_paymentFormStars.form_id;
                            tLMethod2.invoice = tL_inputInvoicePremiumGiftStars2;
                            ArrayList<u5c> arrayList = tL_payments_paymentFormStars.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                u5c u5cVar = arrayList.get(i2);
                                i2++;
                                j3 += u5cVar.amount;
                            }
                            final sgb sgbVar2 = sgb.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(sgbVar2.a);
                            final Context context4 = context3;
                            final krd krdVar2 = krdVar;
                            final String str3 = str;
                            final long j4 = j2;
                            final TLObject tLObject6 = tLObject4;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tLMethod2, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject7, final TLRPC.TL_error tL_error3) {
                                    final sgb sgbVar3 = sgb.this;
                                    final jhe jheVar4 = jheVar3;
                                    final Context context5 = context4;
                                    final krd krdVar3 = krdVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final long j6 = j4;
                                    final TLObject tLObject8 = tLObject6;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    an.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            x51 Y;
                                            ve6 ve6Var;
                                            int i3;
                                            String str5;
                                            sgb sgbVar4 = sgb.this;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            jhe jheVar5 = jheVar4;
                                            Context context6 = context5;
                                            krd krdVar4 = krdVar3;
                                            long j7 = j5;
                                            String str6 = str4;
                                            long j8 = j6;
                                            TLObject tLObject10 = tLObject8;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            if (R != null && R.visibleDialog == null) {
                                                Y = x51.b0(R);
                                            } else {
                                                Y = x51.Y();
                                            }
                                            if (!(tLObject9 instanceof hoc)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!kq7.w1(sgbVar4.a).p5()) {
                                                            jheVar5.a(Boolean.FALSE, null);
                                                            sgb.d0(context6, krdVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        lib libVar = new lib(context6, krdVar4, j7, 6, str6, new ip1(sgbVar4, zArr, j8, tLObject10, tL_textWithEntities5, jheVar5, (byte) 5), 0L);
                                                        libVar.setOnDismissListener(new qfb((byte) 1, jheVar5, zArr));
                                                        libVar.show();
                                                        return;
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        jheVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                } else {
                                                    i3 = 1;
                                                }
                                                jheVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str5 = tL_error4.text;
                                                } else {
                                                    str5 = "FAILED_SEND_STARS";
                                                }
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = str5;
                                                Y.Q(2131624012, 36, qo6.a0(null, null, 2131743327, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.b(new ofb(sgbVar4, (hoc) tLObject9, (byte) 3));
                                            sgbVar4.Q(true);
                                            jheVar5.a(Boolean.TRUE, null);
                                            fm0 b = hm0.a(sgbVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                kq7.w1(sgbVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            kq7.w1(sgbVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity != null && (ve6Var = launchActivity.z0) != null) {
                                                ve6Var.c(true);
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
            vh7 vh7Var = (vh7) list.get(0);
            long E0 = vh7.E0(vh7Var.k);
            int i = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
            int i2 = this.a;
            if (i >= 0) {
                kq7.w1(i2).k3(kq7.w1(i2).b2(Long.valueOf(E0)), 0, true, null);
            } else {
                kq7.w1(i2).j3(0, -E0, true);
            }
            x51.b0(LaunchActivity.T()).Q(2131624012, 36, wib.b1(TextUtils.concat(qo6.G((int) vh7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", qo6.G((int) vh7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
        }
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final jhe jheVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final krd F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new kv0(this, jheVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = dm3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = kq7.w1(this.a).n1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        ?? tLMethod = new TLMethod();
        JSONObject u = nz0.u(F, false);
        if (u != null) {
            ?? tLObject = new TLObject();
            tLMethod.theme_params = tLObject;
            tLObject.data = u.toString();
        }
        tLMethod.invoice = tL_inputInvoiceStarGiftResale;
        ?? tLMethod2 = new TLMethod();
        tLMethod2.form_id = tL_payments_paymentFormStarGift.form_id;
        tLMethod2.invoice = tL_inputInvoiceStarGiftResale;
        ArrayList<u5c> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            u5c u5cVar = arrayList.get(i);
            j2 += u5cVar.amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                final sgb sgbVar = sgb.this;
                final jhe jheVar2 = jheVar;
                final Context context3 = context2;
                final krd krdVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        x51 Y;
                        ve6 ve6Var;
                        String str2;
                        final sgb sgbVar2 = sgb.this;
                        TLObject tLObject3 = tLObject2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final jhe jheVar3 = jheVar2;
                        Context context4 = context3;
                        krd krdVar2 = krdVar;
                        long j6 = j4;
                        String str3 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e R = LaunchActivity.R();
                        if (R != null && R.visibleDialog == null) {
                            Y = x51.b0(R);
                        } else {
                            Y = x51.Y();
                        }
                        if (!(tLObject3 instanceof hoc)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!kq7.w1(sgbVar2.a).p5()) {
                                        jheVar3.a(Boolean.FALSE, null);
                                        sgb.d0(context4, krdVar2);
                                        return;
                                    }
                                    final boolean[] zArr = {false};
                                    lib libVar = new lib(context4, krdVar2, j6, 6, str3, new Runnable() {
                                        @Override
                                        public final void run() {
                                            zArr[0] = true;
                                            sgb.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, jheVar3);
                                        }
                                    }, 0L);
                                    libVar.setOnDismissListener(new qfb((byte) 2, jheVar3, zArr));
                                    libVar.show();
                                    return;
                                } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    jheVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            jheVar3.a(Boolean.FALSE, null);
                            if (tL_error2 != null) {
                                str2 = tL_error2.text;
                            } else {
                                str2 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, qo6.a0(null, null, 2131743327, str2)).j();
                            return;
                        }
                        Utilities.d.b(new ofb(sgbVar2, (hoc) tLObject3, (byte) 4));
                        sgbVar2.D = false;
                        sgbVar2.E = true;
                        sgbVar2.G = 0L;
                        sgbVar2.U();
                        sgbVar2.M(j7);
                        sgbVar2.Q(true);
                        jheVar3.a(Boolean.TRUE, null);
                        fm0 b = hm0.a(sgbVar2.a).b();
                        if (b != null && b.a(j7)) {
                            SharedPreferences.Editor edit = kq7.w1(sgbVar2.a).d4.edit();
                            edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        SharedPreferences.Editor edit2 = kq7.w1(sgbVar2.a).d4.edit();
                        SharedPreferences.Editor putBoolean = edit2.putBoolean("show_gift_for_" + j7, true);
                        putBoolean.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null && (ve6Var = launchActivity.z0) != null) {
                            ve6Var.c(true);
                        }
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (!this.e) {
            o(new ni9(this, launchActivity, j, str, (byte) 8));
        } else {
            g0(launchActivity, j, str);
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final uma umaVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final krd F = F();
        if (starGift != null && context2 != null) {
            if (!this.e) {
                o(new Runnable() {
                    @Override
                    public final void run() {
                        sgb sgbVar = sgb.this;
                        boolean z3 = sgbVar.e;
                        uma umaVar2 = umaVar;
                        if (!z3) {
                            sgb.c("NO_BALANCE");
                            umaVar2.a(Boolean.FALSE, null);
                            return;
                        }
                        sgbVar.g(starGift, z, z2, j, tL_textWithEntities, umaVar2);
                    }
                });
                return;
            }
            final String k = dm3.k(this.a, j);
            final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
            tL_inputInvoiceStarGift.hide_name = z;
            tL_inputInvoiceStarGift.peer = kq7.w1(this.a).n1(j);
            tL_inputInvoiceStarGift.gift_id = starGift.id;
            tL_inputInvoiceStarGift.include_upgrade = z2;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoiceStarGift.flags |= 2;
                tL_inputInvoiceStarGift.message = tL_textWithEntities;
            }
            ?? tLMethod = new TLMethod();
            JSONObject u = nz0.u(F, false);
            if (u != null) {
                ?? tLObject = new TLObject();
                tLMethod.theme_params = tLObject;
                tLObject.data = u.toString();
            }
            tLMethod.invoice = tL_inputInvoiceStarGift;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final sgb sgbVar = sgb.this;
                    final uma umaVar2 = umaVar;
                    final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                    final Context context3 = context2;
                    final krd krdVar = F;
                    final String str = k;
                    final TL_stars.StarGift starGift2 = starGift;
                    final boolean z3 = z;
                    final boolean z4 = z2;
                    final long j2 = j;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject3 = tLObject2;
                            boolean z5 = tLObject3 instanceof TLRPC.TL_payments_paymentFormStarGift;
                            final uma umaVar3 = umaVar2;
                            if (!z5) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                sgb.c(str2);
                                umaVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) tLObject3;
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.form_id = tL_payments_paymentFormStarGift.form_id;
                            tLMethod2.invoice = tL_inputInvoiceStarGift2;
                            ArrayList<u5c> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
                            int size = arrayList.size();
                            int i = 0;
                            final long j3 = 0;
                            while (i < size) {
                                u5c u5cVar = arrayList.get(i);
                                i++;
                                j3 += u5cVar.amount;
                            }
                            final sgb sgbVar2 = sgb.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(sgbVar2.a);
                            final Context context4 = context3;
                            final krd krdVar2 = krdVar;
                            final String str3 = str;
                            final TL_stars.StarGift starGift3 = starGift2;
                            final boolean z6 = z3;
                            final boolean z7 = z4;
                            final long j4 = j2;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tLMethod2, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject4, final TLRPC.TL_error tL_error3) {
                                    final sgb sgbVar3 = sgb.this;
                                    final uma umaVar4 = umaVar3;
                                    final Context context5 = context4;
                                    final krd krdVar3 = krdVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final TL_stars.StarGift starGift4 = starGift3;
                                    final boolean z8 = z6;
                                    final boolean z9 = z7;
                                    final long j6 = j4;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    an.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            x51 Y;
                                            String str5;
                                            SpannableStringBuilder spannableStringBuilder;
                                            ve6 ve6Var;
                                            ?? r10;
                                            String str6;
                                            sgb sgbVar4 = sgb.this;
                                            TLObject tLObject5 = tLObject4;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            uma umaVar5 = umaVar4;
                                            Context context6 = context5;
                                            krd krdVar4 = krdVar3;
                                            long j7 = j5;
                                            String str7 = str4;
                                            TL_stars.StarGift starGift5 = starGift4;
                                            boolean z10 = z8;
                                            boolean z11 = z9;
                                            long j8 = j6;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            if (R != null && R.visibleDialog == null) {
                                                Y = x51.b0(R);
                                            } else {
                                                Y = x51.Y();
                                            }
                                            if (!(tLObject5 instanceof hoc)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!kq7.w1(sgbVar4.a).p5()) {
                                                            umaVar5.a(Boolean.FALSE, null);
                                                            sgb.d0(context6, krdVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        lib libVar = new lib(context6, krdVar4, j7, 6, str7, new ufb(sgbVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, umaVar5), 0L);
                                                        libVar.setOnDismissListener(new bh(umaVar5, zArr, (byte) 16));
                                                        libVar.show();
                                                        return;
                                                    } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        umaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        umaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                umaVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str6 = tL_error4.text;
                                                } else {
                                                    str6 = "FAILED_SEND_STARS";
                                                }
                                                Y.Q(2131624012, 36, qo6.a0(null, null, 2131743327, str6)).j();
                                                return;
                                            }
                                            Utilities.d.b(new ofb(sgbVar4, (hoc) tLObject5, (byte) 2));
                                            sgbVar4.D = false;
                                            sgbVar4.E = true;
                                            sgbVar4.G = 0L;
                                            sgbVar4.U();
                                            sgbVar4.M(j8);
                                            sgbVar4.Q(true);
                                            umaVar5.a(Boolean.TRUE, null);
                                            fm0 b = hm0.a(sgbVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                kq7.w1(sgbVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            if (starGift5 != null && starGift5.limited_per_user) {
                                                int i2 = starGift5.per_user_remains - 1;
                                                starGift5.per_user_remains = i2;
                                                spannableStringBuilder = an.X2(qo6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                                str5 = str7;
                                            } else {
                                                str5 = str7;
                                                spannableStringBuilder = null;
                                            }
                                            if (j8 < 0) {
                                                long j9 = -j8;
                                                TLRPC.ChatFull P0 = kq7.w1(sgbVar4.a).P0(j9);
                                                if (P0 != null) {
                                                    P0.stargifts_count++;
                                                    P0.flags2 |= 262144;
                                                    kq7.w1(sgbVar4.a).i4(P0);
                                                }
                                                if (R instanceof ProfileActivity) {
                                                    ProfileActivity profileActivity = (ProfileActivity) R;
                                                    if (profileActivity.a() == j8) {
                                                        a79 a79Var = profileActivity.R;
                                                        if (a79Var != null) {
                                                            a79Var.S1(true);
                                                            profileActivity.R.l1(14);
                                                            r10 = 0;
                                                            profileActivity.H3(false);
                                                        } else {
                                                            r10 = 0;
                                                        }
                                                        x51 b0 = x51.b0(R);
                                                        TLRPC.Document document = starGift5.sticker;
                                                        String M0 = qo6.M0(2131744562, null);
                                                        if (spannableStringBuilder == null) {
                                                            Object[] objArr = new Object[1];
                                                            objArr[r10] = str5;
                                                            spannableStringBuilder = an.X2(qo6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                        }
                                                        b0.s(document, M0, spannableStringBuilder).k(r10);
                                                    }
                                                }
                                                Bundle bundle = new Bundle();
                                                bundle.putLong("chat_id", j9);
                                                bundle.putBoolean("open_gifts", true);
                                                ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                                profileActivity2.whenFullyVisible(new un7(profileActivity2, starGift5, spannableStringBuilder, j7, str5, (byte) 19));
                                                R.presentFragment(profileActivity2);
                                            } else if ((R instanceof rx1) && ((rx1) R).a() == j8) {
                                                x51 b02 = x51.b0(R);
                                                TLRPC.Document document2 = starGift5.sticker;
                                                String M02 = qo6.M0(2131744562, null);
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = an.X2(qo6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                                }
                                                b02.s(document2, M02, spannableStringBuilder).k(true);
                                            } else {
                                                e38 f = e38.f(sgbVar4.a);
                                                int i3 = e38.u;
                                                Long valueOf = Long.valueOf(j8);
                                                Boolean bool = Boolean.FALSE;
                                                f.k(i3, valueOf, bool);
                                                e38.f(sgbVar4.a).k(e38.t, Long.valueOf(j8), bool);
                                                rx1 ra = rx1.ra(j8);
                                                ra.whenFullyVisible(new ni9(ra, starGift5, spannableStringBuilder, j7, (byte) 7));
                                                R.presentFragment(ra);
                                            }
                                            kq7.w1(sgbVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity != null && (ve6Var = launchActivity.z0) != null) {
                                                ve6Var.c(true);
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
            new lib(launchActivity, null, j, 4, str, new wd((byte) 10), 0L).show();
            return;
        }
        e T2 = LaunchActivity.T();
        if (T2 == null) {
            return;
        }
        q51 K = x51.b0(T2).K(2131624238, qo6.M0(2131744417, null), qo6.M0(2131744416, null), new wbb((byte) 2));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.user_id = kq7.w1(i).s1(j);
        if (j2 != 0) {
            tLMethod.parent_peer = kq7.w1(i).n1(j2);
        }
        tLMethod.refund_charged = z;
        tLMethod.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                an.h3(new sr7(sgb.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, jhe jheVar) {
        String str2;
        if (chatInvite != null && chatInvite.subscription_pricing != null) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            Context context2 = context;
            krd F = F();
            long j = chatInvite.subscription_pricing.amount;
            if (context2 != null) {
                int i = mfe.w0;
                boolean[] zArr = {false};
                fgb fgbVar = new fgb(this, j, i, zArr, jheVar, context2, F, chatInvite, str);
                jbb jbbVar = new jbb(this, zArr, jheVar);
                d01 h = de9.h(1, F, context2, false);
                LinearLayout j2 = de9.j(context2, 1);
                j2.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(8.0f));
                FrameLayout frameLayout = new FrameLayout(context2);
                frameLayout.addView(new cib(context2, 40, 0), tzg.c(-1.0f, -1));
                vg0 vg0Var = new vg0(context2);
                vg0Var.setRoundRadius(an.M(80.0f));
                je0 je0Var = new je0((krd) null);
                je0Var.r(chatInvite.color);
                String str3 = chatInvite.title;
                je0Var.A = true;
                je0Var.n = (byte) 0;
                je0Var.m = false;
                je0.a(str3, null, null, je0Var.q);
                TLRPC.Photo photo = chatInvite.photo;
                if (photo != null) {
                    vg0Var.m(oz5.i(hk4.y(photo.sizes, an.M(80.0f), false, null, false), chatInvite.photo), "80_80", je0Var, chatInvite);
                } else {
                    vg0Var.setImageDrawable(je0Var);
                }
                frameLayout.addView(vg0Var, tzg.e(80, 80, 17));
                Drawable drawable = context2.getResources().getDrawable(2131232792);
                int i2 = ord.b5;
                qsd.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
                Drawable drawable2 = context2.getResources().getDrawable(2131232791);
                ImageView imageView = new ImageView(context2);
                imageView.setImageDrawable(drawable);
                frameLayout.addView(imageView, tzg.e(26, 26, 17));
                imageView.setTranslationX(an.M(26.0f));
                imageView.setTranslationY(an.M(26.0f));
                imageView.setScaleX(1.2f);
                imageView.setScaleY(1.2f);
                ImageView imageView2 = new ImageView(context2);
                imageView2.setImageDrawable(drawable2);
                frameLayout.addView(imageView2, tzg.e(26, 26, 17));
                imageView2.setTranslationX(an.M(26.0f));
                imageView2.setTranslationY(an.M(26.0f));
                kib kibVar = new kib(i, F, context2);
                m6h.a(kibVar);
                kibVar.setOnClickListener(new rhb(kibVar, (byte) 0));
                frameLayout.addView(kibVar, tzg.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                j2.addView(frameLayout, tzg.r(-1, 117, 7));
                TextView k = de9.k(context2, 1, 20.0f);
                k.setTypeface(an.o());
                int i3 = ord.d5;
                g19.y(k, i3, F, null, 2131744465);
                k.setGravity(17);
                TextView l = de9.l(j2, k, tzg.t(-2, -2, 1, 0, 8, 0, 0), context2);
                l.setTextSize(1, 14.0f);
                qsd.X(l, i3, F);
                i9c i9cVar = chatInvite.subscription_pricing;
                int i4 = i9cVar.period;
                if (i4 == 2592000) {
                    l.setText(an.X2(qo6.G((int) i9cVar.amount, "StarsSubscribeText", chatInvite.title)));
                } else {
                    if (i4 == 300) {
                        str2 = "5 minutes";
                    } else {
                        str2 = "a minute";
                    }
                    l.setText(an.X2(qo6.G((int) i9cVar.amount, "StarsSubscribeTextTest", chatInvite.title, str2)));
                }
                l.setMaxWidth(ns5.a(l.getText(), l.getPaint()));
                l.setGravity(17);
                j2.addView(l, tzg.t(-2, -2, 1, 0, 6, 0, 22));
                if (!TextUtils.isEmpty(chatInvite.about)) {
                    TextView textView = new TextView(context2);
                    textView.setTextSize(1, 14.0f);
                    qsd.X(textView, i3, F);
                    textView.setText(p24.m(chatInvite.about, textView.getPaint().getFontMetricsInt(), false, null, 0));
                    textView.setGravity(17);
                    j2.addView(textView, tzg.t(-2, -2, 1, 0, 6, 0, 22));
                }
                z71 z71Var = new z71(F, context2, true);
                z71Var.i(qo6.M0(2131744474, null), false, true);
                j2.addView(z71Var, tzg.o(-1, 48));
                pj6 pj6Var = new pj6(context2, F);
                pj6Var.setText(an.S2(qo6.M0(2131744473, null), -1, 0, new cj1(context2, (byte) 19), null));
                pj6Var.setGravity(17);
                pj6Var.setTextSize(1, 13.0f);
                qsd.X(pj6Var, ord.v6, F);
                qsd.G(pj6Var, ord.Rc, F);
                j2.addView(pj6Var, tzg.t(-1, -2, 49, 14, 14, 14, 6));
                h.Q = j2;
                z71Var.setOnClickListener(new l75(fgbVar, h, z71Var, (byte) 22));
                h.setOnDismissListener(new ar8(jbbVar, (byte) 9));
                h.G(i2);
                e T2 = LaunchActivity.T();
                if (!an.S1() && T2 != null && !an.w1(T2)) {
                    h.U(T2);
                }
                h.show();
            }
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = e38.E3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            e38.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            e38.f(i2).k(i, new Object[0]);
        }
    }

    public final TL_stars.SavedStarGift k(long j) {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i < longSparseArray.size()) {
                jgb jgbVar = (jgb) longSparseArray.valueAt(i);
                for (int i2 = 0; i2 < jgbVar.l.size(); i2++) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) jgbVar.l.get(i2);
                    if (savedStarGift != null && (starGift = savedStarGift.gift) != null && starGift.id == j) {
                        return savedStarGift;
                    }
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final void k0(final vh7 vh7Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (vh7Var == null) {
            runnable.run();
            return;
        }
        final long E0 = vh7.E0(vh7Var.k);
        final int i1 = vh7Var.i1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) vh7Var.k.media;
        a5d a5dVar = new a5d();
        int i = this.a;
        a5dVar.peer = kq7.w1(i).n1(E0);
        a5dVar.flags |= 32768;
        a5dVar.schedule_date = vh7Var.k.date;
        a5dVar.id = i1;
        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = new TLRPC.TL_inputMediaPaidMedia();
        tL_inputMediaPaidMedia.stars_amount = j;
        int i2 = 0;
        while (i2 < tL_messageMediaPaidMedia2.extended_media.size()) {
            TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia2.extended_media.get(i2);
            if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia)) {
                runnable.run();
                return;
            }
            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia).photo;
                tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.access_hash = photo.access_hash;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputMediaPhoto.id = tL_inputPhoto;
                tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaPhoto);
            } else {
                tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) messageMedia).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    tL_inputMediaDocument.id = tL_inputDocument;
                    tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaDocument);
                }
            }
            i2++;
            tL_messageMediaPaidMedia2 = tL_messageMediaPaidMedia;
        }
        a5dVar.media = tL_inputMediaPaidMedia;
        ConnectionsManager.getInstance(i).sendRequest(a5dVar, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                an.h3(new pq7(sgb.this, tLObject, runnable, tL_error, z, E0, i1, vh7Var, j));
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
            tLMethod.peer = new TLRPC.TL_inputPeerSelf();
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new x3b(this, runnable, (byte) 6));
        }
        if (z && this.g > 0) {
            hl n = hl.n(this.f);
            return hl.h(Math.max(0L, n.a() - this.g), n.a).q();
        }
        return this.f;
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final hl p() {
        il ilVar;
        hl m = hl.m(m());
        if (m == null) {
            if (this.b) {
                ilVar = il.b;
            } else {
                ilVar = il.a;
            }
            return hl.j(0L, ilVar);
        }
        return m;
    }

    public final ArrayList r() {
        if (!this.k && !this.l) {
            this.k = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new wfb(this, (byte) 3));
            return this.m;
        }
        return this.m;
    }

    public final ArrayList s() {
        if (!this.n && !this.o) {
            this.n = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new wfb(this, (byte) 4));
            return this.p;
        }
        return this.p;
    }

    public final ArrayList w() {
        if (!this.h && !this.i) {
            this.h = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod<>(), new wfb(this, (byte) 1));
            return this.j;
        }
        return this.j;
    }

    public final long x(vh7 vh7Var) {
        Long D1;
        Long l;
        qgb qgbVar = this.B;
        if (qgbVar != null && qgbVar.a.equals(lgb.b(vh7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        if (vh7Var == null) {
            D1 = null;
        } else {
            D1 = vh7Var.D1();
        }
        if (D1 != null) {
            return D1.longValue();
        }
        Long B1 = kq7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final long y(lgb lgbVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        qgb qgbVar = this.B;
        if (qgbVar != null && qgbVar.a.equals(lgbVar) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long l2 = null;
        if (tL_messageReactions != null && (arrayList = tL_messageReactions.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                TLRPC.MessageReactor messageReactor = arrayList.get(i);
                i++;
                TLRPC.MessageReactor messageReactor2 = messageReactor;
                if (messageReactor2 != null && messageReactor2.my) {
                    if (messageReactor2.anonymous) {
                        l2 = 2666000L;
                        break;
                    }
                    TLRPC.Peer peer = messageReactor2.peer_id;
                    if (peer != null) {
                        l2 = Long.valueOf(dm3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long B1 = kq7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, qhe qheVar) {
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.user_id = kq7.w1(i).s1(j);
        if (j2 != 0) {
            tLMethod.parent_peer = kq7.w1(i).n1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sj1(qheVar, (byte) 2));
    }
}
