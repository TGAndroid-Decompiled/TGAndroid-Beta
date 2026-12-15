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
public final class a7b {
    public static volatile a7b[][] S = (a7b[][]) Array.newInstance(a7b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance(Object.class, 2, 4);
    public boolean A;
    public y6b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public v6b N;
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

    public a7b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static rxb F() {
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            return S2.getResourceProvider();
        }
        return null;
    }

    public static a7b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, ik ikVar) {
        if (ikVar == null || u(i, ikVar.a).p().b >= ikVar.b) {
            return true;
        }
        return false;
    }

    public static void c(String str) {
        m41 Y;
        e Q = LaunchActivity.Q();
        if (Q != null && Q.visibleDialog == null) {
            Y = m41.b0(Q);
        } else {
            Y = m41.Y();
        }
        Y.Q(2131624012, 36, m41.W(str)).j();
    }

    public static void d0(Context context, rxb rxbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        String M0 = fi6.M0(2131744620, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131744621, null);
        o40.v(null, 2131747473, alertDialog$Builder, null);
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
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null && !launchActivity.isFinishing()) {
            return LaunchActivity.I1;
        }
        if (a.b != null) {
            return a.b;
        }
        return null;
    }

    public static a7b t(int i) {
        return v(i, false);
    }

    public static a7b u(int i, jk jkVar) {
        boolean z;
        if (jkVar == jk.b) {
            z = true;
        } else {
            z = false;
        }
        return v(i, z);
    }

    public static a7b v(int i, boolean z) {
        a7b a7bVar;
        a7b a7bVar2 = S[z ? 1 : 0][i];
        if (a7bVar2 == null) {
            synchronized (T[z ? 1 : 0][i]) {
                a7bVar = S[z ? 1 : 0][i];
                if (a7bVar == null) {
                    a7b[] a7bVarArr = S[z ? 1 : 0];
                    a7b a7bVar3 = new a7b(i, z);
                    a7bVarArr[i] = a7bVar3;
                    a7bVar = a7bVar3;
                }
            }
            return a7bVar;
        }
        return a7bVar2;
    }

    public final long A(int i, long j) {
        y6b y6bVar = this.B;
        if (y6bVar != null) {
            t6b t6bVar = y6bVar.a;
            if (t6bVar.a == j && t6bVar.b == i && y6bVar.l) {
                return y6bVar.h;
            }
            return 0L;
        }
        return 0L;
    }

    public final long B(xa7 xa7Var) {
        TLRPC.Message message;
        if (xa7Var != null && (message = xa7Var.k) != null) {
            if ((message.isThreadMessage || xa7Var.m3()) && xa7Var.k.fwd_from != null) {
                return A(xa7Var.k.fwd_from.saved_from_msg_id, xa7Var.a1());
            }
            return A(xa7Var.f1(), xa7.B0(xa7Var.k));
        }
        return 0L;
    }

    public final q6b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        q6b q6bVar = (q6b) longSparseArray.get(j);
        if (q6bVar == null && z) {
            q6b q6bVar2 = new q6b(this.a, j);
            longSparseArray.put(j, q6bVar2);
            return q6bVar2;
        }
        return q6bVar;
    }

    public final r6b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        r6b r6bVar = (r6b) longSparseArray.get(j);
        if (r6bVar == null && z) {
            r6b r6bVar2 = new r6b(this.a, j, true);
            longSparseArray.put(j, r6bVar2);
            return r6bVar2;
        }
        return r6bVar;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, qmc qmcVar) {
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        rxb F = F();
        if (starGift != null && context != null) {
            if (!this.e) {
                o(new du0(this, qmcVar, starGift, j, tL_textWithEntities, z, (byte) 8));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
            tL_inputInvoiceStarGiftResale.slug = starGift.slug;
            tL_inputInvoiceStarGiftResale.to_id = ij7.s1(this.a).j1(j);
            tL_inputInvoiceStarGiftResale.ton = this.b;
            tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
            tL_inputInvoiceStarGiftResale.show_name = !z;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = fy0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new q2b(this, qmcVar, (byte) 2));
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

    public final void H(long j, qmc qmcVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            qmcVar.a(stargiftupgradepreview);
            return;
        }
        TL_stars.getStarGiftUpgradePreview getstargiftupgradepreview = new TL_stars.getStarGiftUpgradePreview();
        getstargiftupgradepreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftupgradepreview, new af7(this, j, qmcVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, qmc qmcVar) {
        de deVar = new de(3, null, a.b);
        deVar.r(200L);
        TL_stars.getSavedStarGift getsavedstargift = new TL_stars.getSavedStarGift();
        getsavedstargift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(getsavedstargift, new jv0(this, deVar, inputSavedStarGift, qmcVar, (byte) 23));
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
        r6b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        q6b q6bVar = (q6b) this.K.get(j);
        if (q6bVar != null) {
            q6bVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            r6b D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            q6b q6bVar = (q6b) this.K.get(j);
            if (q6bVar != null) {
                q6bVar.g();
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
                if (((r6b) longSparseArray.valueAt(i)).j(str)) {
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
                q6b q6bVar = (q6b) longSparseArray2.valueAt(i2);
                r6b r6bVar = q6bVar.g;
                if (r6bVar != null && r6bVar.j(str)) {
                    z = true;
                } else {
                    z = false;
                }
                for (r6b r6bVar2 : q6bVar.h.values()) {
                    if (!z && !r6bVar2.j(str)) {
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
        ij7.s1(i).k4(arrayList2, true);
        ij7.s1(i).d4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new hn((byte) 14)), new hn((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$CC.comparingInt(new hn((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        ov7.f(i).k(ov7.I3, new Object[0]);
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
            ij7.s1(i).k4(tL_starGifts.users, false);
            ij7.s1(i).d4(tL_starGifts.chats, false);
            wl7.a0(i).p1(tL_starGifts.users, tL_starGifts.chats, true, true);
            arrayList.clear();
            arrayList.addAll(tL_starGifts.gifts);
            ArrayList arrayList2 = this.J;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            Collections.sort(arrayList2, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new hn((byte) 17)), new hn((byte) 18)));
            ArrayList arrayList3 = this.I;
            arrayList3.clear();
            arrayList3.addAll(arrayList);
            Collections.sort(arrayList3, Comparator$CC.comparingInt(new hn((byte) 19)));
            this.F = tL_starGifts.hash;
            this.G = System.currentTimeMillis();
            ov7.f(i).k(ov7.I3, new Object[0]);
            ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
            int i2 = this.F;
            long j = this.G;
            wl7 a0 = wl7.a0(i);
            a0.a.b(new ik7(a0, arrayList4, i2, j));
        } else if (starGifts instanceof TL_stars.TL_starGiftsNotModified) {
            int i3 = this.F;
            long currentTimeMillis = System.currentTimeMillis();
            this.G = currentTimeMillis;
            wl7 a02 = wl7.a0(i);
            a02.a.b(new ik7(a02, arrayList, i3, currentTimeMillis));
        }
    }

    public final void U() {
        if (!this.C) {
            if (!this.D || System.currentTimeMillis() - this.G >= 60000) {
                this.C = true;
                boolean z = this.E;
                int i = this.a;
                if (!z) {
                    jpa jpaVar = new jpa(this, (byte) 7);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    wl7 a0 = wl7.a0(i);
                    a0.a.b(new y88(a0, arrayList3, arrayList2, arrayList, jpaVar, (byte) 29));
                    return;
                }
                int i2 = this.F;
                kq9 kq9Var = new kq9(this, (byte) 11);
                TL_stars.getStarGifts getstargifts = new TL_stars.getStarGifts();
                getstargifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(getstargifts, new rv9(kq9Var, (byte) 4));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_getStarsSubscriptions, new d6b(this, (byte) 0));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsTransactions, new o32(this, i, (byte) 6));
        }
    }

    public final void X(defpackage.xa7 r38, org.telegram.tgnet.TLRPC.InputInvoice r39, org.telegram.tgnet.TLRPC.TL_payments_paymentFormStars r40, java.lang.Runnable r41, defpackage.qmc r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a7b.X(xa7, org.telegram.tgnet.TLRPC$InputInvoice, org.telegram.tgnet.TLRPC$TL_payments_paymentFormStars, java.lang.Runnable, qmc):void");
    }

    public final void Y(final xa7 xa7Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final qmc qmcVar) {
        long j;
        String str;
        TLRPC.User X1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final rxb F = F();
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
            if (xa7Var != null) {
                TLRPC.Message message = xa7Var.k;
                if (message != null && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    j = ri3.n(peer);
                } else {
                    j = xa7.B0(message);
                }
                if (j < 0 && xa7Var.a1() > 0 && (X1 = ij7.s1(this.a).X1(Long.valueOf(xa7Var.a1()))) != null && X1.bot) {
                    j = X1.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            int i3 = this.a;
            if (i2 >= 0) {
                str = klc.r(ij7.s1(i3).X1(Long.valueOf(j3)));
            } else {
                TLRPC.Chat M0 = ij7.s1(i3).M0(Long.valueOf(-j3));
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
                    final a7b a7bVar = a7b.this;
                    final qmc qmcVar2 = qmcVar;
                    final xa7 xa7Var2 = xa7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i5 = i4;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final rxb rxbVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.q5b.run():void");
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, jmc jmcVar) {
        if (chatInvite != null && chatInvite.subscription_pricing != null) {
            Context context = a.b;
            rxb F = F();
            if (context != null) {
                long j = chatInvite.subscription_pricing.amount;
                String str2 = chatInvite.title;
                TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
                tL_inputInvoiceChatInviteSubscription.hash = str;
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new ag7(this, jmcVar, j, str2, context, F, chatInvite, str));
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
            int f1 = ((xa7) obj).f1();
            hashSet.add(Integer.valueOf(f1));
            if (this.Q.remove(Integer.valueOf(f1))) {
                this.R.put(Integer.valueOf(f1), new gza(this, hashSet, runnable, (byte) 11));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        s8c s8cVar = ij7.s1(i).j4;
        TLRPC.TL_forumTopic f = s8cVar.f(j, j2);
        if (f != null) {
            f.nopaid_messages_exception = z;
            ro6 ro6Var = s8cVar.a;
            if (((ArrayList) ro6Var.f(j)) != null) {
                s8cVar.getMessagesStorage().F1(s8cVar.getConnectionsManager().getCurrentTime(), -j, (List) ro6Var.f(j), true);
            }
            ov7.f(i).k(ov7.R3, Long.valueOf(j2));
        }
    }

    public final void b(defpackage.xa7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a7b.b(xa7):void");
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
                ((r6b) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
                i2++;
            }
            while (true) {
                LongSparseArray longSparseArray2 = this.K;
                if (i < longSparseArray2.size()) {
                    q6b q6bVar = (q6b) longSparseArray2.valueAt(i);
                    r6b r6bVar = q6bVar.g;
                    if (r6bVar != null) {
                        r6bVar.p(tL_starGiftUnique);
                    }
                    for (r6b r6bVar2 : q6bVar.h.values()) {
                        r6bVar2.p(tL_starGiftUnique);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final defpackage.y6b c0(final defpackage.xa7 r20, final defpackage.gw1 r21, final long r22, boolean r24, boolean r25, final java.lang.Long r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a7b.c0(xa7, gw1, long, boolean, boolean, java.lang.Long):y6b");
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, jmc jmcVar, TLRPC.InputPeer inputPeer) {
        boolean z;
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!ij7.s1(i).j5()) {
            e Q = LaunchActivity.Q();
            if (Q != null && Q.getContext() != null) {
                d0(Q.getContext(), Q.getResourceProvider());
                return;
            } else {
                d0(activity, null);
                return;
            }
        }
        if (ij7.s1(this.a).n4.u0.f && inputPeer != null) {
            z = true;
        } else {
            z = false;
        }
        if ((o21.b() || !mj0.h().j()) && !z) {
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.spend_purpose_peer = inputPeer;
            TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
            tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsTopup;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = fy0.u(F(), false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getPaymentForm, new ew8(this, jmcVar, tL_inputInvoiceStars, (byte) 20));
        } else if (!mj0.h().j()) {
            jmcVar.a(Boolean.FALSE, "INVOICE DISABLED");
        } else {
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup2 = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup2.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup2.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup2.amount = tL_starsTopupOption.amount;
            ?? obj = new Object();
            obj.b = "inapp";
            obj.a = tL_starsTopupOption.store_product;
            k99 a = obj.a();
            zf4.b("StarsController.buy starts queryProductDetails");
            mj0.h().o(Arrays.asList(a), new mu(jmcVar, tL_inputStorePaymentStarsTopup2, tL_starsTopupOption, activity, (byte) 25));
        }
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final jmc jmcVar) {
        int i;
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final rxb F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new qg7(this, jmcVar, j, tLObject, tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (tLObject instanceof TLRPC.TL_premiumGiftCodeOption) {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            } else {
                return;
            }
            final String k = ri3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = ij7.s1(this.a).o1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = fy0.u(F, false);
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
                    final a7b a7bVar = a7b.this;
                    final jmc jmcVar2 = jmcVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final rxb rxbVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final jmc jmcVar3 = jmcVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                a7b.c(str2);
                                jmcVar3.a(Boolean.FALSE, null);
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
                            final a7b a7bVar2 = a7b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(a7bVar2.a);
                            final Context context4 = context3;
                            final rxb rxbVar2 = rxbVar;
                            final String str3 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final a7b a7bVar3 = a7b.this;
                                    final jmc jmcVar4 = jmcVar3;
                                    final Context context5 = context4;
                                    final rxb rxbVar3 = rxbVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    bm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            m41 Y;
                                            l86 l86Var;
                                            int i3;
                                            String str5;
                                            a7b a7bVar4 = a7b.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            jmc jmcVar5 = jmcVar4;
                                            Context context6 = context5;
                                            rxb rxbVar4 = rxbVar3;
                                            long j7 = j5;
                                            String str6 = str4;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            if (Q != null && Q.visibleDialog == null) {
                                                Y = m41.b0(Q);
                                            } else {
                                                Y = m41.Y();
                                            }
                                            if (!(tLObject8 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!ij7.s1(a7bVar4.a).j5()) {
                                                            jmcVar5.a(Boolean.FALSE, null);
                                                            a7b.d0(context6, rxbVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        v8b v8bVar = new v8b(context6, rxbVar4, j7, 6, str6, new vn1(a7bVar4, zArr, j8, tLObject9, tL_textWithEntities5, jmcVar5, (byte) 5), 0L);
                                                        v8bVar.setOnDismissListener(new y5b((byte) 1, jmcVar5, zArr));
                                                        v8bVar.show();
                                                        return;
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        jmcVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                } else {
                                                    i3 = 1;
                                                }
                                                jmcVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str5 = tL_error4.text;
                                                } else {
                                                    str5 = "FAILED_SEND_STARS";
                                                }
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = str5;
                                                Y.Q(2131624012, 36, fi6.a0(null, null, 2131743436, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.b(new x5b(a7bVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            a7bVar4.Q(true);
                                            jmcVar5.a(Boolean.TRUE, null);
                                            xk0 b = zk0.a(a7bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                ij7.s1(a7bVar4.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            ij7.s1(a7bVar4.a).a4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.I1;
                                            if (launchActivity != null && (l86Var = launchActivity.w0) != null) {
                                                l86Var.c(true);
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
            long B0 = xa7.B0(xa7Var.k);
            int i = (B0 > 0L ? 1 : (B0 == 0L ? 0 : -1));
            int i2 = this.a;
            if (i >= 0) {
                ij7.s1(i2).f3(ij7.s1(i2).X1(Long.valueOf(B0)), 0, true, null);
            } else {
                ij7.s1(i2).e3(0, -B0, true);
            }
            m41.b0(LaunchActivity.S()).Q(2131624012, 36, g9b.U0(TextUtils.concat(fi6.G((int) xa7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", fi6.G((int) xa7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
        }
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final jmc jmcVar) {
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final rxb F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new bu0(this, jmcVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = ri3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = ij7.s1(this.a).j1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = fy0.u(F, false);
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
                final a7b a7bVar = a7b.this;
                final jmc jmcVar2 = jmcVar;
                final Context context3 = context2;
                final rxb rxbVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        m41 Y;
                        l86 l86Var;
                        String str2;
                        final a7b a7bVar2 = a7b.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final jmc jmcVar3 = jmcVar2;
                        Context context4 = context3;
                        rxb rxbVar2 = rxbVar;
                        long j6 = j4;
                        String str3 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e Q = LaunchActivity.Q();
                        if (Q != null && Q.visibleDialog == null) {
                            Y = m41.b0(Q);
                        } else {
                            Y = m41.Y();
                        }
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!ij7.s1(a7bVar2.a).j5()) {
                                        jmcVar3.a(Boolean.FALSE, null);
                                        a7b.d0(context4, rxbVar2);
                                        return;
                                    }
                                    final boolean[] zArr = {false};
                                    v8b v8bVar = new v8b(context4, rxbVar2, j6, 6, str3, new Runnable() {
                                        @Override
                                        public final void run() {
                                            zArr[0] = true;
                                            a7b.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, jmcVar3);
                                        }
                                    }, 0L);
                                    v8bVar.setOnDismissListener(new y5b((byte) 2, jmcVar3, zArr));
                                    v8bVar.show();
                                    return;
                                } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    jmcVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            jmcVar3.a(Boolean.FALSE, null);
                            if (tL_error2 != null) {
                                str2 = tL_error2.text;
                            } else {
                                str2 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, fi6.a0(null, null, 2131743436, str2)).j();
                            return;
                        }
                        Utilities.d.b(new x5b(a7bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        a7bVar2.D = false;
                        a7bVar2.E = true;
                        a7bVar2.G = 0L;
                        a7bVar2.U();
                        a7bVar2.M(j7);
                        a7bVar2.Q(true);
                        jmcVar3.a(Boolean.TRUE, null);
                        xk0 b = zk0.a(a7bVar2.a).b();
                        if (b != null && b.a(j7)) {
                            SharedPreferences.Editor edit = ij7.s1(a7bVar2.a).a4.edit();
                            edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        SharedPreferences.Editor edit2 = ij7.s1(a7bVar2.a).a4.edit();
                        SharedPreferences.Editor putBoolean = edit2.putBoolean("show_gift_for_" + j7, true);
                        putBoolean.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.I1;
                        if (launchActivity != null && (l86Var = launchActivity.w0) != null) {
                            l86Var.c(true);
                        }
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (!this.e) {
            o(new y99(this, launchActivity, j, str, (byte) 8));
        } else {
            g0(launchActivity, j, str);
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final kda kdaVar) {
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final rxb F = F();
        if (starGift != null && context2 != null) {
            if (!this.e) {
                o(new Runnable() {
                    @Override
                    public final void run() {
                        a7b a7bVar = a7b.this;
                        boolean z3 = a7bVar.e;
                        kda kdaVar2 = kdaVar;
                        if (!z3) {
                            a7b.c("NO_BALANCE");
                            kdaVar2.a(Boolean.FALSE, null);
                            return;
                        }
                        a7bVar.g(starGift, z, z2, j, tL_textWithEntities, kdaVar2);
                    }
                });
                return;
            }
            final String k = ri3.k(this.a, j);
            final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
            tL_inputInvoiceStarGift.hide_name = z;
            tL_inputInvoiceStarGift.peer = ij7.s1(this.a).j1(j);
            tL_inputInvoiceStarGift.gift_id = starGift.id;
            tL_inputInvoiceStarGift.include_upgrade = z2;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoiceStarGift.flags |= 2;
                tL_inputInvoiceStarGift.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = fy0.u(F, false);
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
                    final a7b a7bVar = a7b.this;
                    final kda kdaVar2 = kdaVar;
                    final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                    final Context context3 = context2;
                    final rxb rxbVar = F;
                    final String str = k;
                    final TL_stars.StarGift starGift2 = starGift;
                    final boolean z3 = z;
                    final boolean z4 = z2;
                    final long j2 = j;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject2 = tLObject;
                            boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                            final kda kdaVar3 = kdaVar2;
                            if (!z5) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                a7b.c(str2);
                                kdaVar3.a(Boolean.FALSE, null);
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
                            final a7b a7bVar2 = a7b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(a7bVar2.a);
                            final Context context4 = context3;
                            final rxb rxbVar2 = rxbVar;
                            final String str3 = str;
                            final TL_stars.StarGift starGift3 = starGift2;
                            final boolean z6 = z3;
                            final boolean z7 = z4;
                            final long j4 = j2;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                    final a7b a7bVar3 = a7b.this;
                                    final kda kdaVar4 = kdaVar3;
                                    final Context context5 = context4;
                                    final rxb rxbVar3 = rxbVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final TL_stars.StarGift starGift4 = starGift3;
                                    final boolean z8 = z6;
                                    final boolean z9 = z7;
                                    final long j6 = j4;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    bm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            m41 Y;
                                            String str5;
                                            SpannableStringBuilder spannableStringBuilder;
                                            l86 l86Var;
                                            ?? r10;
                                            String str6;
                                            a7b a7bVar4 = a7b.this;
                                            TLObject tLObject4 = tLObject3;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            kda kdaVar5 = kdaVar4;
                                            Context context6 = context5;
                                            rxb rxbVar4 = rxbVar3;
                                            long j7 = j5;
                                            String str7 = str4;
                                            TL_stars.StarGift starGift5 = starGift4;
                                            boolean z10 = z8;
                                            boolean z11 = z9;
                                            long j8 = j6;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            if (Q != null && Q.visibleDialog == null) {
                                                Y = m41.b0(Q);
                                            } else {
                                                Y = m41.Y();
                                            }
                                            if (!(tLObject4 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!ij7.s1(a7bVar4.a).j5()) {
                                                            kdaVar5.a(Boolean.FALSE, null);
                                                            a7b.d0(context6, rxbVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        v8b v8bVar = new v8b(context6, rxbVar4, j7, 6, str7, new c6b(a7bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, kdaVar5), 0L);
                                                        v8bVar.setOnDismissListener(new bg(kdaVar5, zArr, (byte) 16));
                                                        v8bVar.show();
                                                        return;
                                                    } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        kdaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        kdaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                kdaVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str6 = tL_error4.text;
                                                } else {
                                                    str6 = "FAILED_SEND_STARS";
                                                }
                                                Y.Q(2131624012, 36, fi6.a0(null, null, 2131743436, str6)).j();
                                                return;
                                            }
                                            Utilities.d.b(new x5b(a7bVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                            a7bVar4.D = false;
                                            a7bVar4.E = true;
                                            a7bVar4.G = 0L;
                                            a7bVar4.U();
                                            a7bVar4.M(j8);
                                            a7bVar4.Q(true);
                                            kdaVar5.a(Boolean.TRUE, null);
                                            xk0 b = zk0.a(a7bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                ij7.s1(a7bVar4.a).a4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            if (starGift5 != null && starGift5.limited_per_user) {
                                                int i2 = starGift5.per_user_remains - 1;
                                                starGift5.per_user_remains = i2;
                                                spannableStringBuilder = bm.V2(fi6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                                str5 = str7;
                                            } else {
                                                str5 = str7;
                                                spannableStringBuilder = null;
                                            }
                                            if (j8 < 0) {
                                                long j9 = -j8;
                                                TLRPC.ChatFull N0 = ij7.s1(a7bVar4.a).N0(j9);
                                                if (N0 != null) {
                                                    N0.stargifts_count++;
                                                    N0.flags2 |= 262144;
                                                    ij7.s1(a7bVar4.a).c4(N0);
                                                }
                                                if (Q instanceof ProfileActivity) {
                                                    ProfileActivity profileActivity = (ProfileActivity) Q;
                                                    if (profileActivity.a() == j8) {
                                                        sy8 sy8Var = profileActivity.O;
                                                        if (sy8Var != null) {
                                                            sy8Var.S1(true);
                                                            profileActivity.O.j1(14);
                                                            r10 = 0;
                                                            profileActivity.v3(false);
                                                        } else {
                                                            r10 = 0;
                                                        }
                                                        m41 b0 = m41.b0(Q);
                                                        TLRPC.Document document = starGift5.sticker;
                                                        String M0 = fi6.M0(2131744669, null);
                                                        if (spannableStringBuilder == null) {
                                                            Object[] objArr = new Object[1];
                                                            objArr[r10] = str5;
                                                            spannableStringBuilder = bm.V2(fi6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                        }
                                                        b0.s(document, M0, spannableStringBuilder).k(r10);
                                                    }
                                                }
                                                Bundle bundle = new Bundle();
                                                bundle.putLong("chat_id", j9);
                                                bundle.putBoolean("open_gifts", true);
                                                ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                                profileActivity2.whenFullyVisible(new qg7(profileActivity2, starGift5, spannableStringBuilder, j7, str5, (byte) 19));
                                                Q.presentFragment(profileActivity2);
                                            } else if ((Q instanceof gw1) && ((gw1) Q).a() == j8) {
                                                m41 b02 = m41.b0(Q);
                                                TLRPC.Document document2 = starGift5.sticker;
                                                String M02 = fi6.M0(2131744669, null);
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = bm.V2(fi6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                                }
                                                b02.s(document2, M02, spannableStringBuilder).k(true);
                                            } else {
                                                ov7 f = ov7.f(a7bVar4.a);
                                                int i3 = ov7.u;
                                                Long valueOf = Long.valueOf(j8);
                                                Boolean bool = Boolean.FALSE;
                                                f.k(i3, valueOf, bool);
                                                ov7.f(a7bVar4.a).k(ov7.t, Long.valueOf(j8), bool);
                                                gw1 da = gw1.da(j8);
                                                da.whenFullyVisible(new y99(da, starGift5, spannableStringBuilder, j7, (byte) 7));
                                                Q.presentFragment(da);
                                            }
                                            ij7.s1(a7bVar4.a).a4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.I1;
                                            if (launchActivity != null && (l86Var = launchActivity.w0) != null) {
                                                l86Var.c(true);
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
            new v8b(launchActivity, null, j, 4, str, new vc((byte) 10), 0L).show();
            return;
        }
        e S2 = LaunchActivity.S();
        if (S2 == null) {
            return;
        }
        e41 K = m41.b0(S2).K(2131624224, fi6.M0(2131744524, null), fi6.M0(2131744523, null), new dxa((byte) 4));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TL_account.toggleNoPaidMessagesException togglenopaidmessagesexception = new TL_account.toggleNoPaidMessagesException();
        int i = this.a;
        togglenopaidmessagesexception.user_id = ij7.s1(i).o1(j);
        if (j2 != 0) {
            togglenopaidmessagesexception.parent_peer = ij7.s1(i).j1(j2);
        }
        togglenopaidmessagesexception.refund_charged = z;
        togglenopaidmessagesexception.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(togglenopaidmessagesexception, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                bm.f3(new lk7(a7b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, jmc jmcVar) {
        String str2;
        if (chatInvite != null && chatInvite.subscription_pricing != null) {
            Context context = LaunchActivity.I1;
            if (context == null) {
                context = a.b;
            }
            Context context2 = context;
            rxb F = F();
            long j = chatInvite.subscription_pricing.amount;
            if (context2 != null) {
                int i = wkc.t0;
                boolean[] zArr = {false};
                n6b n6bVar = new n6b(this, j, i, zArr, jmcVar, context2, F, chatInvite, str);
                hra hraVar = new hra(this, zArr, jmcVar);
                vy0 g = ms9.g(1, F, context2, false);
                LinearLayout i2 = ms9.i(context2, 1);
                i2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
                FrameLayout frameLayout = new FrameLayout(context2);
                frameLayout.addView(new l8b(context2, 40, 0), x2f.c(-1.0f, -1));
                mf0 mf0Var = new mf0(context2);
                mf0Var.setRoundRadius(bm.M(80.0f));
                ad0 ad0Var = new ad0((rxb) null);
                ad0Var.r(chatInvite.color);
                String str3 = chatInvite.title;
                ad0Var.A = true;
                ad0Var.n = (byte) 0;
                ad0Var.m = false;
                ad0.a(str3, null, null, ad0Var.q);
                TLRPC.Photo photo = chatInvite.photo;
                if (photo != null) {
                    mf0Var.n(qt5.i(uf4.x(photo.sizes, bm.M(80.0f), false, null, false), chatInvite.photo), "80_80", ad0Var, chatInvite);
                } else {
                    mf0Var.setImageDrawable(ad0Var);
                }
                frameLayout.addView(mf0Var, x2f.e(80, 80, 17));
                Drawable drawable = context2.getResources().getDrawable(2131232787);
                int i3 = vxb.b5;
                xyb.x(frameLayout, drawable, i3, F, PorterDuff.Mode.SRC_IN);
                Drawable drawable2 = context2.getResources().getDrawable(2131232786);
                ImageView imageView = new ImageView(context2);
                imageView.setImageDrawable(drawable);
                frameLayout.addView(imageView, x2f.e(26, 26, 17));
                imageView.setTranslationX(bm.M(26.0f));
                imageView.setTranslationY(bm.M(26.0f));
                imageView.setScaleX(1.2f);
                imageView.setScaleY(1.2f);
                ImageView imageView2 = new ImageView(context2);
                imageView2.setImageDrawable(drawable2);
                frameLayout.addView(imageView2, x2f.e(26, 26, 17));
                imageView2.setTranslationX(bm.M(26.0f));
                imageView2.setTranslationY(bm.M(26.0f));
                t8b t8bVar = new t8b(i, F, context2);
                h9f.a(t8bVar);
                t8bVar.setOnClickListener(new z7b(t8bVar, (byte) 0));
                frameLayout.addView(t8bVar, x2f.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                i2.addView(frameLayout, x2f.r(-1, 117, 7));
                TextView textView = new TextView(context2);
                textView.setTextSize(1, 20.0f);
                textView.setTypeface(bm.o());
                int i4 = vxb.d5;
                zs8.y(textView, i4, F, null, 2131744572);
                textView.setGravity(17);
                TextView m = zs8.m(i2, textView, x2f.t(-2, -2, 1, 0, 8, 0, 0), context2);
                m.setTextSize(1, 14.0f);
                xyb.X(m, i4, F);
                TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                int i5 = tL_starsSubscriptionPricing.period;
                if (i5 == 2592000) {
                    m.setText(bm.V2(fi6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
                } else {
                    if (i5 == 300) {
                        str2 = "5 minutes";
                    } else {
                        str2 = "a minute";
                    }
                    m.setText(bm.V2(fi6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, str2)));
                }
                m.setMaxWidth(sm5.a(m.getText(), m.getPaint()));
                m.setGravity(17);
                i2.addView(m, x2f.t(-2, -2, 1, 0, 6, 0, 22));
                if (!TextUtils.isEmpty(chatInvite.about)) {
                    TextView textView2 = new TextView(context2);
                    textView2.setTextSize(1, 14.0f);
                    xyb.X(textView2, i4, F);
                    textView2.setText(oy3.m(chatInvite.about, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    textView2.setGravity(17);
                    i2.addView(textView2, x2f.t(-2, -2, 1, 0, 6, 0, 22));
                }
                o61 o61Var = new o61(F, context2, true);
                o61Var.i(fi6.M0(2131744581, null), false, true);
                i2.addView(o61Var, x2f.o(-1, 48));
                dd6 dd6Var = new dd6(context2, F);
                dd6Var.setText(bm.Q2(fi6.M0(2131744580, null), -1, 0, new jh1(context2, (byte) 19), null));
                dd6Var.setGravity(17);
                dd6Var.setTextSize(1, 13.0f);
                xyb.X(dd6Var, vxb.v6, F);
                xyb.G(dd6Var, vxb.Rc, F);
                i2.addView(dd6Var, x2f.t(-1, -2, 49, 14, 14, 14, 6));
                g.N = i2;
                o61Var.setOnClickListener(new rx4(n6bVar, g, o61Var, (byte) 23));
                g.setOnDismissListener(new vi8(hraVar, (byte) 9));
                g.I(i3);
                e S2 = LaunchActivity.S();
                if (!bm.R1() && S2 != null && !bm.v1(S2)) {
                    g.U(S2);
                }
                g.show();
            }
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = ov7.B3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            ov7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            ov7.f(i2).k(i, new Object[0]);
        }
    }

    public final TL_stars.SavedStarGift k(long j) {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i < longSparseArray.size()) {
                r6b r6bVar = (r6b) longSparseArray.valueAt(i);
                for (int i2 = 0; i2 < r6bVar.l.size(); i2++) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) r6bVar.l.get(i2);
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

    public final void k0(final xa7 xa7Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (xa7Var == null) {
            runnable.run();
            return;
        }
        final long B0 = xa7.B0(xa7Var.k);
        final int f1 = xa7Var.f1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) xa7Var.k.media;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        int i = this.a;
        tL_messages_editMessage.peer = ij7.s1(i).j1(B0);
        int i2 = tL_messages_editMessage.flags;
        tL_messages_editMessage.flags = 32768 | i2;
        tL_messages_editMessage.schedule_date = xa7Var.k.date;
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
                bm.f3(new oj7(a7b.this, tLObject, runnable, tL_error, z, B0, f1, xa7Var, j));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsStatus, new q2b(this, runnable, (byte) 1));
        }
        if (z && this.g > 0) {
            ik n = ik.n(this.f);
            return ik.h(Math.max(0L, n.a() - this.g), n.a).q();
        }
        return this.f;
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final ik p() {
        jk jkVar;
        ik m = ik.m(m());
        if (m == null) {
            if (this.b) {
                jkVar = jk.b;
            } else {
                jkVar = jk.a;
            }
            return ik.j(0L, jkVar);
        }
        return m;
    }

    public final ArrayList r() {
        if (!this.k && !this.l) {
            this.k = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiftOptions(), new d6b(this, (byte) 3));
            return this.m;
        }
        return this.m;
    }

    public final ArrayList s() {
        if (!this.n && !this.o) {
            this.n = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiveawayOptions(), new d6b(this, (byte) 4));
            return this.p;
        }
        return this.p;
    }

    public final ArrayList w() {
        if (!this.h && !this.i) {
            this.h = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsTopupOptions(), new d6b(this, (byte) 1));
            return this.j;
        }
        return this.j;
    }

    public final long x(xa7 xa7Var) {
        Long A1;
        Long l;
        y6b y6bVar = this.B;
        if (y6bVar != null && y6bVar.a.equals(t6b.b(xa7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        if (xa7Var == null) {
            A1 = null;
        } else {
            A1 = xa7Var.A1();
        }
        if (A1 != null) {
            return A1.longValue();
        }
        Long x1 = ij7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final long y(t6b t6bVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        y6b y6bVar = this.B;
        if (y6bVar != null && y6bVar.a.equals(t6bVar) && (l = this.B.n) != null) {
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
                        l2 = Long.valueOf(ri3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long x1 = ij7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, qmc qmcVar) {
        TL_account.getPaidMessagesRevenue getpaidmessagesrevenue = new TL_account.getPaidMessagesRevenue();
        int i = this.a;
        getpaidmessagesrevenue.user_id = ij7.s1(i).o1(j);
        if (j2 != 0) {
            getpaidmessagesrevenue.parent_peer = ij7.s1(i).j1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(getpaidmessagesrevenue, new gi1(qmcVar, (byte) 2));
    }
}
