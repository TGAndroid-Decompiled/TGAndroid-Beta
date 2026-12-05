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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class o4b {
    public static volatile o4b[][] S = (o4b[][]) Array.newInstance(o4b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance(Object.class, 2, 4);
    public boolean A;
    public m4b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public j4b N;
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

    public o4b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static hvb F() {
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            return S2.getResourceProvider();
        }
        return null;
    }

    public static o4b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, wj wjVar) {
        if (wjVar == null || u(i, wjVar.a).p().b >= wjVar.b) {
            return true;
        }
        return false;
    }

    public static void c(String str) {
        c41 Y;
        e Q = LaunchActivity.Q();
        if (Q != null && Q.visibleDialog == null) {
            Y = c41.b0(Q);
        } else {
            Y = c41.Y();
        }
        Y.Q(2131624012, 36, c41.W(str)).j();
    }

    public static void d0(Context context, hvb hvbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
        String M0 = ag6.M0(2131744658, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(2131744659, null);
        a10.u(null, 2131747505, alertDialog$Builder, null);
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
        if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
            return ((TLRPC.TL_messages_sendMultiMedia) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) {
            return ((TLRPC.TL_messages_sendInlineBotResult) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLRPC.TL_messages_forwardMessages) {
            TLRPC.TL_messages_forwardMessages tL_messages_forwardMessages = (TLRPC.TL_messages_forwardMessages) tLObject;
            return tL_messages_forwardMessages.allow_paid_stars / tL_messages_forwardMessages.id.size();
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
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && !launchActivity.isFinishing()) {
            return LaunchActivity.H1;
        }
        if (a.b != null) {
            return a.b;
        }
        return null;
    }

    public static o4b t(int i) {
        return v(i, false);
    }

    public static o4b u(int i, xj xjVar) {
        boolean z;
        if (xjVar == xj.b) {
            z = true;
        } else {
            z = false;
        }
        return v(i, z);
    }

    public static o4b v(int i, boolean z) {
        o4b o4bVar;
        o4b o4bVar2 = S[z ? 1 : 0][i];
        if (o4bVar2 == null) {
            synchronized (T[z ? 1 : 0][i]) {
                o4bVar = S[z ? 1 : 0][i];
                if (o4bVar == null) {
                    o4b[] o4bVarArr = S[z ? 1 : 0];
                    o4b o4bVar3 = new o4b(i, z);
                    o4bVarArr[i] = o4bVar3;
                    o4bVar = o4bVar3;
                }
            }
            return o4bVar;
        }
        return o4bVar2;
    }

    public final long A(int i, long j) {
        m4b m4bVar = this.B;
        if (m4bVar != null) {
            h4b h4bVar = m4bVar.a;
            if (h4bVar.a == j && h4bVar.b == i && m4bVar.l) {
                return m4bVar.h;
            }
            return 0L;
        }
        return 0L;
    }

    public final long B(e97 e97Var) {
        TLRPC.Message message;
        if (e97Var != null && (message = e97Var.k) != null) {
            if ((message.isThreadMessage || e97Var.l3()) && e97Var.k.fwd_from != null) {
                return A(e97Var.k.fwd_from.saved_from_msg_id, e97Var.a1());
            }
            return A(e97Var.f1(), e97.B0(e97Var.k));
        }
        return 0L;
    }

    public final e4b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        e4b e4bVar = (e4b) longSparseArray.get(j);
        if (e4bVar == null && z) {
            e4b e4bVar2 = new e4b(this.a, j);
            longSparseArray.put(j, e4bVar2);
            return e4bVar2;
        }
        return e4bVar;
    }

    public final f4b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        f4b f4bVar = (f4b) longSparseArray.get(j);
        if (f4bVar == null && z) {
            f4b f4bVar2 = new f4b(this.a, j, true);
            longSparseArray.put(j, f4bVar2);
            return f4bVar2;
        }
        return f4bVar;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, fkc fkcVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        hvb F = F();
        if (starGift != null && context != null) {
            if (!this.e) {
                o(new tt0(this, fkcVar, starGift, j, tL_textWithEntities, z, (byte) 8));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
            tL_inputInvoiceStarGiftResale.slug = starGift.slug;
            tL_inputInvoiceStarGiftResale.to_id = kh7.s1(this.a).j1(j);
            tL_inputInvoiceStarGiftResale.ton = this.b;
            tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
            tL_inputInvoiceStarGiftResale.show_name = !z;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = vx0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new oza(this, fkcVar, (byte) 3));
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

    public final void H(long j, fkc fkcVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            fkcVar.a(stargiftupgradepreview);
            return;
        }
        TL_stars.getStarGiftUpgradePreview getstargiftupgradepreview = new TL_stars.getStarGiftUpgradePreview();
        getstargiftupgradepreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftupgradepreview, new gd7(this, j, fkcVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, fkc fkcVar) {
        qd qdVar = new qd(3, null, a.b);
        qdVar.q(200L);
        TL_stars.getSavedStarGift getsavedstargift = new TL_stars.getSavedStarGift();
        getsavedstargift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(getsavedstargift, new zu0(this, qdVar, inputSavedStarGift, fkcVar, (byte) 22));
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
        f4b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        e4b e4bVar = (e4b) this.K.get(j);
        if (e4bVar != null) {
            e4bVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            f4b D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            e4b e4bVar = (e4b) this.K.get(j);
            if (e4bVar != null) {
                e4bVar.g();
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
                if (((f4b) longSparseArray.valueAt(i)).j(str)) {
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
                e4b e4bVar = (e4b) longSparseArray2.valueAt(i2);
                f4b f4bVar = e4bVar.g;
                if (f4bVar != null && f4bVar.j(str)) {
                    z = true;
                } else {
                    z = false;
                }
                for (f4b f4bVar2 : e4bVar.h.values()) {
                    if (!z && !f4bVar2.j(str)) {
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
        kh7.s1(i).k4(arrayList2, true);
        kh7.s1(i).d4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new vm((byte) 14)), new vm((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$CC.comparingInt(new vm((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        rt7.f(i).k(rt7.I3, new Object[0]);
        U();
    }

    public final void T(TL_stars.StarGifts starGifts) {
        this.C = false;
        this.D = true;
        boolean z = starGifts instanceof TL_stars.TL_starGifts;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (z) {
            TL_stars.TL_starGifts tL_starGifts = (TL_stars.TL_starGifts) starGifts;
            kh7.s1(i).k4(tL_starGifts.users, false);
            kh7.s1(i).d4(tL_starGifts.chats, false);
            ak7.a0(i).o1(tL_starGifts.users, tL_starGifts.chats, true, true);
            arrayList.clear();
            arrayList.addAll(tL_starGifts.gifts);
            ArrayList arrayList2 = this.J;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            Collections.sort(arrayList2, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new vm((byte) 17)), new vm((byte) 18)));
            ArrayList arrayList3 = this.I;
            arrayList3.clear();
            arrayList3.addAll(arrayList);
            Collections.sort(arrayList3, Comparator$CC.comparingInt(new vm((byte) 19)));
            this.F = tL_starGifts.hash;
            this.G = System.currentTimeMillis();
            rt7.f(i).k(rt7.I3, new Object[0]);
            ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
            int i2 = this.F;
            long j = this.G;
            ak7 a0 = ak7.a0(i);
            a0.a.b(new mi7(a0, arrayList4, i2, j));
        } else if (starGifts instanceof TL_stars.TL_starGiftsNotModified) {
            int i3 = this.F;
            long currentTimeMillis = System.currentTimeMillis();
            this.G = currentTimeMillis;
            ak7 a02 = ak7.a0(i);
            a02.a.b(new mi7(a02, arrayList, i3, currentTimeMillis));
        }
    }

    public final void U() {
        if (!this.C) {
            if (!this.D || System.currentTimeMillis() - this.G >= 60000) {
                this.C = true;
                boolean z = this.E;
                int i = this.a;
                if (!z) {
                    eqa eqaVar = new eqa(this, (byte) 6);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ak7 a0 = ak7.a0(i);
                    a0.a.b(new kv7(a0, arrayList3, arrayList2, arrayList, eqaVar, (byte) 29));
                    return;
                }
                int i2 = this.F;
                pw9 pw9Var = new pw9(this, (byte) 9);
                TL_stars.getStarGifts getstargifts = new TL_stars.getStarGifts();
                getstargifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(getstargifts, new lt9(pw9Var, (byte) 5));
            }
        }
    }

    public final void V() {
        if (!this.b && !this.x && !this.y) {
            this.x = true;
            TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
            tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
            String str = this.w;
            tL_getStarsSubscriptions.offset = str;
            if (str == null) {
                tL_getStarsSubscriptions.offset = "";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_getStarsSubscriptions, new r3b(this, (byte) 0));
        }
    }

    public final void W(int i) {
        boolean z;
        boolean[] zArr = this.t;
        if (!zArr[i] && !this.u[i]) {
            boolean z2 = true;
            zArr[i] = true;
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions.ton = this.b;
            tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            tL_payments_getStarsTransactions.inbound = z;
            if (i != 2) {
                z2 = false;
            }
            tL_payments_getStarsTransactions.outbound = z2;
            String str = this.s[i];
            tL_payments_getStarsTransactions.offset = str;
            if (str == null) {
                tL_payments_getStarsTransactions.offset = "";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsTransactions, new j32(this, i, (byte) 6));
        }
    }

    public final void X(defpackage.e97 r38, org.telegram.tgnet.TLRPC.InputInvoice r39, org.telegram.tgnet.TLRPC.TL_payments_paymentFormStars r40, java.lang.Runnable r41, defpackage.fkc r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o4b.X(e97, org.telegram.tgnet.TLRPC$InputInvoice, org.telegram.tgnet.TLRPC$TL_payments_paymentFormStars, java.lang.Runnable, fkc):void");
    }

    public final void Y(final e97 e97Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final fkc fkcVar) {
        long j;
        String str;
        TLRPC.User X1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final hvb F = F();
            if (context == null) {
                return;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStars.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            if (e97Var != null) {
                TLRPC.Message message = e97Var.k;
                if (message != null && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    j = uh3.n(peer);
                } else {
                    j = e97.B0(message);
                }
                if (j < 0 && e97Var.a1() > 0 && (X1 = kh7.s1(this.a).X1(Long.valueOf(e97Var.a1()))) != null && X1.bot) {
                    j = X1.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            int i3 = this.a;
            if (i2 >= 0) {
                str = bjc.r(kh7.s1(i3).X1(Long.valueOf(j3)));
            } else {
                TLRPC.Chat M0 = kh7.s1(i3).M0(Long.valueOf(-j3));
                if (M0 == null) {
                    str = "";
                } else {
                    str = M0.title;
                }
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i4 = tL_payments_paymentFormStars.invoice.subscription_period;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
            tL_payments_sendStarsForm.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final o4b o4bVar = o4b.this;
                    final fkc fkcVar2 = fkcVar;
                    final e97 e97Var2 = e97Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i5 = i4;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final hvb hvbVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    pl.e3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.e3b.run():void");
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, yjc yjcVar) {
        if (chatInvite != null && chatInvite.subscription_pricing != null) {
            Context context = a.b;
            hvb F = F();
            if (context != null) {
                long j = chatInvite.subscription_pricing.amount;
                String str2 = chatInvite.title;
                TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
                tL_inputInvoiceChatInviteSubscription.hash = str;
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new ce7(this, yjcVar, j, str2, context, F, chatInvite, str));
            }
        }
    }

    public final boolean a(TLObject tLObject, ArrayList arrayList, Runnable runnable) {
        if (arrayList == null || arrayList.isEmpty() || l(tLObject) <= 0) {
            return true;
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int f1 = ((e97) obj).f1();
            hashSet.add(Integer.valueOf(f1));
            if (this.Q.remove(Integer.valueOf(f1))) {
                this.R.put(Integer.valueOf(f1), new mza(this, hashSet, runnable, (byte) 8));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        e6c e6cVar = kh7.s1(i).j4;
        TLRPC.TL_forumTopic f = e6cVar.f(j, j2);
        if (f != null) {
            f.nopaid_messages_exception = z;
            lm6 lm6Var = e6cVar.a;
            if (((ArrayList) lm6Var.f(j)) != null) {
                e6cVar.getMessagesStorage().E1(e6cVar.getConnectionsManager().getCurrentTime(), -j, (List) lm6Var.f(j), true);
            }
            rt7.f(i).k(rt7.R3, Long.valueOf(j2));
        }
    }

    public final void b(defpackage.e97 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o4b.b(e97):void");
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
                ((f4b) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
                i2++;
            }
            while (true) {
                LongSparseArray longSparseArray2 = this.K;
                if (i < longSparseArray2.size()) {
                    e4b e4bVar = (e4b) longSparseArray2.valueAt(i);
                    f4b f4bVar = e4bVar.g;
                    if (f4bVar != null) {
                        f4bVar.p(tL_starGiftUnique);
                    }
                    for (f4b f4bVar2 : e4bVar.h.values()) {
                        f4bVar2.p(tL_starGiftUnique);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final defpackage.m4b c0(final defpackage.e97 r20, final defpackage.bw1 r21, final long r22, boolean r24, boolean r25, final java.lang.Long r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o4b.c0(e97, bw1, long, boolean, boolean, java.lang.Long):m4b");
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, yjc yjcVar, TLRPC.InputPeer inputPeer) {
        boolean z;
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!kh7.s1(i).j5()) {
            e Q = LaunchActivity.Q();
            if (Q != null && Q.getContext() != null) {
                d0(Q.getContext(), Q.getResourceProvider());
                return;
            } else {
                d0(activity, null);
                return;
            }
        }
        if (kh7.s1(this.a).n4.v0.f && inputPeer != null) {
            z = true;
        } else {
            z = false;
        }
        if ((e21.b() || !bj0.h().j()) && !z) {
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.spend_purpose_peer = inputPeer;
            TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
            tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsTopup;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = vx0.u(F(), false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getPaymentForm, new du8(this, yjcVar, tL_inputInvoiceStars, (byte) 19));
        } else if (!bj0.h().j()) {
            yjcVar.a(Boolean.FALSE, "INVOICE DISABLED");
        } else {
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup2 = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup2.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup2.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup2.amount = tL_starsTopupOption.amount;
            ?? obj = new Object();
            obj.b = "inapp";
            obj.a = tL_starsTopupOption.store_product;
            d79 a = obj.a();
            ef4.b("StarsController.buy starts queryProductDetails");
            bj0.h().o(Arrays.asList(a), new bu(yjcVar, tL_inputStorePaymentStarsTopup2, tL_starsTopupOption, activity, (byte) 25));
        }
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final yjc yjcVar) {
        int i;
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final hvb F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new me7(this, yjcVar, j, tLObject, tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (tLObject instanceof TLRPC.TL_premiumGiftCodeOption) {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            } else {
                return;
            }
            final String k = uh3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = kh7.s1(this.a).o1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = vx0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftStars;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final o4b o4bVar = o4b.this;
                    final yjc yjcVar2 = yjcVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final hvb hvbVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    pl.e3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final yjc yjcVar3 = yjcVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                o4b.c(str2);
                                yjcVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) tLObject4;
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoicePremiumGiftStars2;
                            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStars.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                                i2++;
                                j3 += tL_labeledPrice.amount;
                            }
                            final o4b o4bVar2 = o4b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o4bVar2.a);
                            final Context context4 = context3;
                            final hvb hvbVar2 = hvbVar;
                            final String str3 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final o4b o4bVar3 = o4b.this;
                                    final yjc yjcVar4 = yjcVar3;
                                    final Context context5 = context4;
                                    final hvb hvbVar3 = hvbVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    pl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            c41 Y;
                                            f66 f66Var;
                                            int i3;
                                            String str5;
                                            o4b o4bVar4 = o4b.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            yjc yjcVar5 = yjcVar4;
                                            Context context6 = context5;
                                            hvb hvbVar4 = hvbVar3;
                                            long j7 = j5;
                                            String str6 = str4;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            if (Q != null && Q.visibleDialog == null) {
                                                Y = c41.b0(Q);
                                            } else {
                                                Y = c41.Y();
                                            }
                                            if (!(tLObject8 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!kh7.s1(o4bVar4.a).j5()) {
                                                            yjcVar5.a(Boolean.FALSE, null);
                                                            o4b.d0(context6, hvbVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        h6b h6bVar = new h6b(context6, hvbVar4, j7, 6, str6, new on1(o4bVar4, zArr, j8, tLObject9, tL_textWithEntities5, yjcVar5, (byte) 5), 0L);
                                                        h6bVar.setOnDismissListener(new m3b((byte) 1, yjcVar5, zArr));
                                                        h6bVar.show();
                                                        return;
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        yjcVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                } else {
                                                    i3 = 1;
                                                }
                                                yjcVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str5 = tL_error4.text;
                                                } else {
                                                    str5 = "FAILED_SEND_STARS";
                                                }
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = str5;
                                                Y.Q(2131624012, 36, ag6.a0(null, null, 2131743474, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.b(new l3b(o4bVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            o4bVar4.Q(true);
                                            yjcVar5.a(Boolean.TRUE, null);
                                            mk0 b = ok0.a(o4bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                kh7.s1(o4bVar4.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            kh7.s1(o4bVar4.a).a4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.H1;
                                            if (launchActivity != null && (f66Var = launchActivity.w0) != null) {
                                                f66Var.c(true);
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
            e97 e97Var = (e97) list.get(0);
            long B0 = e97.B0(e97Var.k);
            int i = (B0 > 0L ? 1 : (B0 == 0L ? 0 : -1));
            int i2 = this.a;
            if (i >= 0) {
                kh7.s1(i2).f3(kh7.s1(i2).X1(Long.valueOf(B0)), 0, true, null);
            } else {
                kh7.s1(i2).e3(0, -B0, true);
            }
            c41.b0(LaunchActivity.S()).Q(2131624012, 36, t6b.T0(TextUtils.concat(ag6.G((int) e97Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", ag6.G((int) e97Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
        }
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final yjc yjcVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final hvb F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new rt0(this, yjcVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = uh3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = kh7.s1(this.a).j1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = vx0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
        tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStarGift.form_id;
        tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftResale;
        ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            j2 += arrayList.get(i).amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final o4b o4bVar = o4b.this;
                final yjc yjcVar2 = yjcVar;
                final Context context3 = context2;
                final hvb hvbVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        c41 Y;
                        f66 f66Var;
                        String str2;
                        final o4b o4bVar2 = o4b.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final yjc yjcVar3 = yjcVar2;
                        Context context4 = context3;
                        hvb hvbVar2 = hvbVar;
                        long j6 = j4;
                        String str3 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e Q = LaunchActivity.Q();
                        if (Q != null && Q.visibleDialog == null) {
                            Y = c41.b0(Q);
                        } else {
                            Y = c41.Y();
                        }
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!kh7.s1(o4bVar2.a).j5()) {
                                        yjcVar3.a(Boolean.FALSE, null);
                                        o4b.d0(context4, hvbVar2);
                                        return;
                                    }
                                    final boolean[] zArr = {false};
                                    h6b h6bVar = new h6b(context4, hvbVar2, j6, 6, str3, new Runnable() {
                                        @Override
                                        public final void run() {
                                            zArr[0] = true;
                                            o4b.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, yjcVar3);
                                        }
                                    }, 0L);
                                    h6bVar.setOnDismissListener(new m3b((byte) 2, yjcVar3, zArr));
                                    h6bVar.show();
                                    return;
                                } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    yjcVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            yjcVar3.a(Boolean.FALSE, null);
                            if (tL_error2 != null) {
                                str2 = tL_error2.text;
                            } else {
                                str2 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, ag6.a0(null, null, 2131743474, str2)).j();
                            return;
                        }
                        Utilities.d.b(new l3b(o4bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        o4bVar2.D = false;
                        o4bVar2.E = true;
                        o4bVar2.G = 0L;
                        o4bVar2.U();
                        o4bVar2.M(j7);
                        o4bVar2.Q(true);
                        yjcVar3.a(Boolean.TRUE, null);
                        mk0 b = ok0.a(o4bVar2.a).b();
                        if (b != null && b.a(j7)) {
                            SharedPreferences.Editor edit = kh7.s1(o4bVar2.a).a4.edit();
                            edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        SharedPreferences.Editor edit2 = kh7.s1(o4bVar2.a).a4.edit();
                        SharedPreferences.Editor putBoolean = edit2.putBoolean("show_gift_for_" + j7, true);
                        putBoolean.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null && (f66Var = launchActivity.w0) != null) {
                            f66Var.c(true);
                        }
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (!this.e) {
            o(new s79(this, launchActivity, j, str, (byte) 8));
        } else {
            g0(launchActivity, j, str);
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final iba ibaVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final hvb F = F();
        if (starGift != null && context2 != null) {
            if (!this.e) {
                o(new Runnable() {
                    @Override
                    public final void run() {
                        o4b o4bVar = o4b.this;
                        boolean z3 = o4bVar.e;
                        iba ibaVar2 = ibaVar;
                        if (!z3) {
                            o4b.c("NO_BALANCE");
                            ibaVar2.a(Boolean.FALSE, null);
                            return;
                        }
                        o4bVar.g(starGift, z, z2, j, tL_textWithEntities, ibaVar2);
                    }
                });
                return;
            }
            final String k = uh3.k(this.a, j);
            final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
            tL_inputInvoiceStarGift.hide_name = z;
            tL_inputInvoiceStarGift.peer = kh7.s1(this.a).j1(j);
            tL_inputInvoiceStarGift.gift_id = starGift.id;
            tL_inputInvoiceStarGift.include_upgrade = z2;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoiceStarGift.flags |= 2;
                tL_inputInvoiceStarGift.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = vx0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGift;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final o4b o4bVar = o4b.this;
                    final iba ibaVar2 = ibaVar;
                    final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                    final Context context3 = context2;
                    final hvb hvbVar = F;
                    final String str = k;
                    final TL_stars.StarGift starGift2 = starGift;
                    final boolean z3 = z;
                    final boolean z4 = z2;
                    final long j2 = j;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    pl.e3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject2 = tLObject;
                            boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                            final iba ibaVar3 = ibaVar2;
                            if (!z5) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                o4b.c(str2);
                                ibaVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) tLObject2;
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStarGift.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGift2;
                            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
                            int size = arrayList.size();
                            int i = 0;
                            final long j3 = 0;
                            while (i < size) {
                                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                                i++;
                                j3 += tL_labeledPrice.amount;
                            }
                            final o4b o4bVar2 = o4b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o4bVar2.a);
                            final Context context4 = context3;
                            final hvb hvbVar2 = hvbVar;
                            final String str3 = str;
                            final TL_stars.StarGift starGift3 = starGift2;
                            final boolean z6 = z3;
                            final boolean z7 = z4;
                            final long j4 = j2;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                    final o4b o4bVar3 = o4b.this;
                                    final iba ibaVar4 = ibaVar3;
                                    final Context context5 = context4;
                                    final hvb hvbVar3 = hvbVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final TL_stars.StarGift starGift4 = starGift3;
                                    final boolean z8 = z6;
                                    final boolean z9 = z7;
                                    final long j6 = j4;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    pl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            c41 Y;
                                            String str5;
                                            SpannableStringBuilder spannableStringBuilder;
                                            f66 f66Var;
                                            ?? r10;
                                            String str6;
                                            o4b o4bVar4 = o4b.this;
                                            TLObject tLObject4 = tLObject3;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            iba ibaVar5 = ibaVar4;
                                            Context context6 = context5;
                                            hvb hvbVar4 = hvbVar3;
                                            long j7 = j5;
                                            String str7 = str4;
                                            TL_stars.StarGift starGift5 = starGift4;
                                            boolean z10 = z8;
                                            boolean z11 = z9;
                                            long j8 = j6;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            if (Q != null && Q.visibleDialog == null) {
                                                Y = c41.b0(Q);
                                            } else {
                                                Y = c41.Y();
                                            }
                                            if (!(tLObject4 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!kh7.s1(o4bVar4.a).j5()) {
                                                            ibaVar5.a(Boolean.FALSE, null);
                                                            o4b.d0(context6, hvbVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        h6b h6bVar = new h6b(context6, hvbVar4, j7, 6, str7, new q3b(o4bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, ibaVar5), 0L);
                                                        h6bVar.setOnDismissListener(new pf(ibaVar5, zArr, (byte) 16));
                                                        h6bVar.show();
                                                        return;
                                                    } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        ibaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        ibaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                ibaVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str6 = tL_error4.text;
                                                } else {
                                                    str6 = "FAILED_SEND_STARS";
                                                }
                                                Y.Q(2131624012, 36, ag6.a0(null, null, 2131743474, str6)).j();
                                                return;
                                            }
                                            Utilities.d.b(new l3b(o4bVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                            o4bVar4.D = false;
                                            o4bVar4.E = true;
                                            o4bVar4.G = 0L;
                                            o4bVar4.U();
                                            o4bVar4.M(j8);
                                            o4bVar4.Q(true);
                                            ibaVar5.a(Boolean.TRUE, null);
                                            mk0 b = ok0.a(o4bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                kh7.s1(o4bVar4.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            if (starGift5 != null && starGift5.limited_per_user) {
                                                int i2 = starGift5.per_user_remains - 1;
                                                starGift5.per_user_remains = i2;
                                                spannableStringBuilder = pl.U2(ag6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                                str5 = str7;
                                            } else {
                                                str5 = str7;
                                                spannableStringBuilder = null;
                                            }
                                            if (j8 < 0) {
                                                long j9 = -j8;
                                                TLRPC.ChatFull N0 = kh7.s1(o4bVar4.a).N0(j9);
                                                if (N0 != null) {
                                                    N0.stargifts_count++;
                                                    N0.flags2 |= 262144;
                                                    kh7.s1(o4bVar4.a).c4(N0);
                                                }
                                                if (Q instanceof ProfileActivity) {
                                                    ProfileActivity profileActivity = (ProfileActivity) Q;
                                                    if (profileActivity.a() == j8) {
                                                        wx8 wx8Var = profileActivity.O;
                                                        if (wx8Var != null) {
                                                            wx8Var.S1(true);
                                                            profileActivity.O.j1(14);
                                                            r10 = 0;
                                                            profileActivity.k3(false);
                                                        } else {
                                                            r10 = 0;
                                                        }
                                                        c41 b0 = c41.b0(Q);
                                                        TLRPC.Document document = starGift5.sticker;
                                                        String M0 = ag6.M0(2131744707, null);
                                                        if (spannableStringBuilder == null) {
                                                            Object[] objArr = new Object[1];
                                                            objArr[r10] = str5;
                                                            spannableStringBuilder = pl.U2(ag6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                        }
                                                        b0.s(document, M0, spannableStringBuilder).k(r10);
                                                    }
                                                }
                                                Bundle bundle = new Bundle();
                                                bundle.putLong("chat_id", j9);
                                                bundle.putBoolean("open_gifts", true);
                                                ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                                profileActivity2.whenFullyVisible(new me7(profileActivity2, starGift5, spannableStringBuilder, j7, str5, (byte) 19));
                                                Q.presentFragment(profileActivity2);
                                            } else if ((Q instanceof bw1) && ((bw1) Q).a() == j8) {
                                                c41 b02 = c41.b0(Q);
                                                TLRPC.Document document2 = starGift5.sticker;
                                                String M02 = ag6.M0(2131744707, null);
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = pl.U2(ag6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                                }
                                                b02.s(document2, M02, spannableStringBuilder).k(true);
                                            } else {
                                                rt7 f = rt7.f(o4bVar4.a);
                                                int i3 = rt7.u;
                                                Long valueOf = Long.valueOf(j8);
                                                Boolean bool = Boolean.FALSE;
                                                f.k(i3, valueOf, bool);
                                                rt7.f(o4bVar4.a).k(rt7.t, Long.valueOf(j8), bool);
                                                bw1 ga = bw1.ga(j8);
                                                ga.whenFullyVisible(new s79(ga, starGift5, spannableStringBuilder, j7, (byte) 7));
                                                Q.presentFragment(ga);
                                            }
                                            kh7.s1(o4bVar4.a).a4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.H1;
                                            if (launchActivity != null && (f66Var = launchActivity.w0) != null) {
                                                f66Var.c(true);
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
            new h6b(launchActivity, null, j, 4, str, new sc((byte) 10), 0L).show();
            return;
        }
        e S2 = LaunchActivity.S();
        if (S2 == null) {
            return;
        }
        u31 K = c41.b0(S2).K(2131624223, ag6.M0(2131744562, null), ag6.M0(2131744561, null), new wua((byte) 4));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TL_account.toggleNoPaidMessagesException togglenopaidmessagesexception = new TL_account.toggleNoPaidMessagesException();
        int i = this.a;
        togglenopaidmessagesexception.user_id = kh7.s1(i).o1(j);
        if (j2 != 0) {
            togglenopaidmessagesexception.parent_peer = kh7.s1(i).j1(j2);
        }
        togglenopaidmessagesexception.refund_charged = z;
        togglenopaidmessagesexception.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(togglenopaidmessagesexception, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                pl.e3(new oi7(o4b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, yjc yjcVar) {
        String str2;
        if (chatInvite != null && chatInvite.subscription_pricing != null) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            Context context2 = context;
            hvb F = F();
            long j = chatInvite.subscription_pricing.amount;
            if (context2 != null) {
                int i = nic.t0;
                boolean[] zArr = {false};
                b4b b4bVar = new b4b(this, j, i, zArr, yjcVar, context2, F, chatInvite, str);
                pza pzaVar = new pza(this, zArr, yjcVar);
                ly0 h = io9.h(1, F, context2, false);
                LinearLayout i2 = io9.i(context2, 1);
                i2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(8.0f));
                FrameLayout frameLayout = new FrameLayout(context2);
                frameLayout.addView(new y5b(context2, 40, 0), j0f.c(-1.0f, -1));
                bf0 bf0Var = new bf0(context2);
                bf0Var.setRoundRadius(pl.M(80.0f));
                pc0 pc0Var = new pc0((hvb) null);
                pc0Var.r(chatInvite.color);
                String str3 = chatInvite.title;
                pc0Var.A = true;
                pc0Var.n = (byte) 0;
                pc0Var.m = false;
                pc0.a(str3, null, null, pc0Var.q);
                TLRPC.Photo photo = chatInvite.photo;
                if (photo != null) {
                    bf0Var.n(lr5.i(ze4.x(photo.sizes, pl.M(80.0f), false, null, false), chatInvite.photo), "80_80", pc0Var, chatInvite);
                } else {
                    bf0Var.setImageDrawable(pc0Var);
                }
                frameLayout.addView(bf0Var, j0f.e(80, 80, 17));
                Drawable drawable = context2.getResources().getDrawable(2131232784);
                int i3 = lvb.h5;
                jwb.x(frameLayout, drawable, i3, F, PorterDuff.Mode.SRC_IN);
                Drawable drawable2 = context2.getResources().getDrawable(2131232783);
                ImageView imageView = new ImageView(context2);
                imageView.setImageDrawable(drawable);
                frameLayout.addView(imageView, j0f.e(26, 26, 17));
                imageView.setTranslationX(pl.M(26.0f));
                imageView.setTranslationY(pl.M(26.0f));
                imageView.setScaleX(1.2f);
                imageView.setScaleY(1.2f);
                ImageView imageView2 = new ImageView(context2);
                imageView2.setImageDrawable(drawable2);
                frameLayout.addView(imageView2, j0f.e(26, 26, 17));
                imageView2.setTranslationX(pl.M(26.0f));
                imageView2.setTranslationY(pl.M(26.0f));
                g6b g6bVar = new g6b(i, F, context2);
                x6f.a(g6bVar);
                g6bVar.setOnClickListener(new n5b(g6bVar, (byte) 0));
                frameLayout.addView(g6bVar, j0f.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                i2.addView(frameLayout, j0f.r(-1, 117, 7));
                TextView textView = new TextView(context2);
                textView.setTextSize(1, 20.0f);
                textView.setTypeface(pl.o());
                int i4 = lvb.j5;
                xq8.x(textView, i4, F, null, 2131744610);
                textView.setGravity(17);
                TextView m = xq8.m(i2, textView, j0f.t(-2, -2, 1, 0, 8, 0, 0), context2);
                m.setTextSize(1, 14.0f);
                jwb.X(m, i4, F);
                TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                int i5 = tL_starsSubscriptionPricing.period;
                if (i5 == 2592000) {
                    m.setText(pl.U2(ag6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
                } else {
                    if (i5 == 300) {
                        str2 = "5 minutes";
                    } else {
                        str2 = "a minute";
                    }
                    m.setText(pl.U2(ag6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, str2)));
                }
                m.setMaxWidth(ok5.a(m.getText(), m.getPaint()));
                m.setGravity(17);
                i2.addView(m, j0f.t(-2, -2, 1, 0, 6, 0, 22));
                if (!TextUtils.isEmpty(chatInvite.about)) {
                    TextView textView2 = new TextView(context2);
                    textView2.setTextSize(1, 14.0f);
                    jwb.X(textView2, i4, F);
                    textView2.setText(ux3.m(chatInvite.about, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    textView2.setGravity(17);
                    i2.addView(textView2, j0f.t(-2, -2, 1, 0, 6, 0, 22));
                }
                b61 b61Var = new b61(F, context2, true);
                b61Var.i(ag6.M0(2131744619, null), false, true);
                i2.addView(b61Var, j0f.o(-1, 48));
                ya6 ya6Var = new ya6(context2, F);
                ya6Var.setText(pl.P2(ag6.M0(2131744618, null), -1, 0, new yg1(context2, (byte) 19), null));
                ya6Var.setGravity(17);
                ya6Var.setTextSize(1, 13.0f);
                jwb.X(ya6Var, lvb.B6, F);
                jwb.G(ya6Var, lvb.Xc, F);
                i2.addView(ya6Var, j0f.t(-1, -2, 49, 14, 14, 14, 6));
                h.N = i2;
                b61Var.setOnClickListener(new d05(b4bVar, h, b61Var, (byte) 22));
                h.setOnDismissListener(new rg8(pzaVar, (byte) 9));
                h.H(i3);
                e S2 = LaunchActivity.S();
                if (!pl.Q1() && S2 != null && !pl.u1(S2)) {
                    h.U(S2);
                }
                h.show();
            }
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = rt7.B3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            rt7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            rt7.f(i2).k(i, new Object[0]);
        }
    }

    public final TL_stars.SavedStarGift k(long j) {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i < longSparseArray.size()) {
                f4b f4bVar = (f4b) longSparseArray.valueAt(i);
                for (int i2 = 0; i2 < f4bVar.l.size(); i2++) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) f4bVar.l.get(i2);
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

    public final void k0(final e97 e97Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (e97Var == null) {
            runnable.run();
            return;
        }
        final long B0 = e97.B0(e97Var.k);
        final int f1 = e97Var.f1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) e97Var.k.media;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        int i = this.a;
        tL_messages_editMessage.peer = kh7.s1(i).j1(B0);
        int i2 = tL_messages_editMessage.flags;
        tL_messages_editMessage.flags = 32768 | i2;
        tL_messages_editMessage.schedule_date = e97Var.k.date;
        tL_messages_editMessage.id = f1;
        tL_messages_editMessage.flags = i2 | 49152;
        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = new TLRPC.TL_inputMediaPaidMedia();
        tL_inputMediaPaidMedia.stars_amount = j;
        int i3 = 0;
        while (i3 < tL_messageMediaPaidMedia2.extended_media.size()) {
            TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia2.extended_media.get(i3);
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
            i3++;
            tL_messageMediaPaidMedia2 = tL_messageMediaPaidMedia;
        }
        tL_messages_editMessage.media = tL_inputMediaPaidMedia;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_editMessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                pl.e3(new qh7(o4b.this, tLObject, runnable, tL_error, z, B0, f1, e97Var, j));
            }
        });
    }

    public final TL_stars.StarsAmount m() {
        return n(null, true, false);
    }

    public final TL_stars.StarsAmount n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            TL_stars.TL_payments_getStarsStatus tL_payments_getStarsStatus = new TL_stars.TL_payments_getStarsStatus();
            tL_payments_getStarsStatus.ton = this.b;
            tL_payments_getStarsStatus.peer = new TLRPC.TL_inputPeerSelf();
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsStatus, new oza(this, runnable, (byte) 2));
        }
        if (z && this.g > 0) {
            wj n = wj.n(this.f);
            return wj.h(Math.max(0L, n.a() - this.g), n.a).q();
        }
        return this.f;
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final wj p() {
        xj xjVar;
        wj m = wj.m(m());
        if (m == null) {
            if (this.b) {
                xjVar = xj.b;
            } else {
                xjVar = xj.a;
            }
            return wj.j(0L, xjVar);
        }
        return m;
    }

    public final ArrayList r() {
        if (!this.k && !this.l) {
            this.k = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiftOptions(), new r3b(this, (byte) 3));
            return this.m;
        }
        return this.m;
    }

    public final ArrayList s() {
        if (!this.n && !this.o) {
            this.n = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiveawayOptions(), new r3b(this, (byte) 4));
            return this.p;
        }
        return this.p;
    }

    public final ArrayList w() {
        if (!this.h && !this.i) {
            this.h = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsTopupOptions(), new r3b(this, (byte) 1));
            return this.j;
        }
        return this.j;
    }

    public final long x(e97 e97Var) {
        Long A1;
        Long l;
        m4b m4bVar = this.B;
        if (m4bVar != null && m4bVar.a.equals(h4b.b(e97Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        if (e97Var == null) {
            A1 = null;
        } else {
            A1 = e97Var.A1();
        }
        if (A1 != null) {
            return A1.longValue();
        }
        Long x1 = kh7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final long y(h4b h4bVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        m4b m4bVar = this.B;
        if (m4bVar != null && m4bVar.a.equals(h4bVar) && (l = this.B.n) != null) {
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
                        l2 = Long.valueOf(uh3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long x1 = kh7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, fkc fkcVar) {
        TL_account.getPaidMessagesRevenue getpaidmessagesrevenue = new TL_account.getPaidMessagesRevenue();
        int i = this.a;
        getpaidmessagesrevenue.user_id = kh7.s1(i).o1(j);
        if (j2 != 0) {
            getpaidmessagesrevenue.parent_peer = kh7.s1(i).j1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(getpaidmessagesrevenue, new vh1(fkcVar, (byte) 2));
    }
}
