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
public final class e1b {
    public static volatile e1b[][] S = (e1b[][]) Array.newInstance(e1b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance(Object.class, 2, 4);
    public boolean A;
    public c1b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public z0b N;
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

    public e1b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static trb F() {
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            return S2.getResourceProvider();
        }
        return null;
    }

    public static e1b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, oj ojVar) {
        if (ojVar == null || u(i, ojVar.a).p().b >= ojVar.b) {
            return true;
        }
        return false;
    }

    public static void c(String str) {
        e31 Y;
        e Q = LaunchActivity.Q();
        if (Q != null && Q.visibleDialog == null) {
            Y = e31.b0(Q);
        } else {
            Y = e31.Y();
        }
        Y.Q(2131624012, 36, e31.W(str)).j();
    }

    public static void d0(Context context, trb trbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        String M0 = xd6.M0(2131744709, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131744710, null);
        b00.u(null, 2131747550, alertDialog$Builder, null);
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

    public static e1b t(int i) {
        return v(i, false);
    }

    public static e1b u(int i, pj pjVar) {
        boolean z;
        if (pjVar == pj.b) {
            z = true;
        } else {
            z = false;
        }
        return v(i, z);
    }

    public static e1b v(int i, boolean z) {
        e1b e1bVar;
        e1b e1bVar2 = S[z ? 1 : 0][i];
        if (e1bVar2 == null) {
            synchronized (T[z ? 1 : 0][i]) {
                e1bVar = S[z ? 1 : 0][i];
                if (e1bVar == null) {
                    e1b[] e1bVarArr = S[z ? 1 : 0];
                    e1b e1bVar3 = new e1b(i, z);
                    e1bVarArr[i] = e1bVar3;
                    e1bVar = e1bVar3;
                }
            }
            return e1bVar;
        }
        return e1bVar2;
    }

    public final long A(int i, long j) {
        c1b c1bVar = this.B;
        if (c1bVar != null) {
            x0b x0bVar = c1bVar.a;
            if (x0bVar.a == j && x0bVar.b == i && c1bVar.l) {
                return c1bVar.h;
            }
            return 0L;
        }
        return 0L;
    }

    public final long B(a77 a77Var) {
        TLRPC.Message message;
        if (a77Var != null && (message = a77Var.k) != null) {
            if ((message.isThreadMessage || a77Var.k3()) && a77Var.k.fwd_from != null) {
                return A(a77Var.k.fwd_from.saved_from_msg_id, a77Var.Z0());
            }
            return A(a77Var.e1(), a77.B0(a77Var.k));
        }
        return 0L;
    }

    public final t0b C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        t0b t0bVar = (t0b) longSparseArray.get(j);
        if (t0bVar == null && z) {
            t0b t0bVar2 = new t0b(this.a, j);
            longSparseArray.put(j, t0bVar2);
            return t0bVar2;
        }
        return t0bVar;
    }

    public final v0b D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        v0b v0bVar = (v0b) longSparseArray.get(j);
        if (v0bVar == null && z) {
            v0b v0bVar2 = new v0b(this.a, j, true);
            longSparseArray.put(j, v0bVar2);
            return v0bVar2;
        }
        return v0bVar;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ngc ngcVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        trb F = F();
        if (starGift != null && context != null) {
            if (!this.e) {
                o(new us0(this, ngcVar, starGift, j, tL_textWithEntities, z, (byte) 8));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
            tL_inputInvoiceStarGiftResale.slug = starGift.slug;
            tL_inputInvoiceStarGiftResale.to_id = ef7.s1(this.a).j1(j);
            tL_inputInvoiceStarGiftResale.ton = this.b;
            tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
            tL_inputInvoiceStarGiftResale.show_name = !z;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = xw0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new bwa(this, ngcVar, (byte) 3));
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

    public final void H(long j, ngc ngcVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            ngcVar.a(stargiftupgradepreview);
            return;
        }
        TL_stars.getStarGiftUpgradePreview getstargiftupgradepreview = new TL_stars.getStarGiftUpgradePreview();
        getstargiftupgradepreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftupgradepreview, new za7(this, j, ngcVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, ngc ngcVar) {
        id idVar = new id(3, null, a.b);
        idVar.q(200L);
        TL_stars.getSavedStarGift getsavedstargift = new TL_stars.getSavedStarGift();
        getsavedstargift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(getsavedstargift, new au0(this, idVar, inputSavedStarGift, ngcVar, (byte) 21));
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
        v0b D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        t0b t0bVar = (t0b) this.K.get(j);
        if (t0bVar != null) {
            t0bVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            v0b D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            t0b t0bVar = (t0b) this.K.get(j);
            if (t0bVar != null) {
                t0bVar.g();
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
                if (((v0b) longSparseArray.valueAt(i)).j(str)) {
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
                t0b t0bVar = (t0b) longSparseArray2.valueAt(i2);
                v0b v0bVar = t0bVar.g;
                if (v0bVar != null && v0bVar.j(str)) {
                    z = true;
                } else {
                    z = false;
                }
                for (v0b v0bVar2 : t0bVar.h.values()) {
                    if (!z && !v0bVar2.j(str)) {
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
        ef7.s1(i).j4(arrayList2, true);
        ef7.s1(i).c4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new nm((byte) 14)), new nm((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$CC.comparingInt(new nm((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        lq7.f(i).k(lq7.G3, new Object[0]);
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
            ef7.s1(i).j4(tL_starGifts.users, false);
            ef7.s1(i).c4(tL_starGifts.chats, false);
            uh7.a0(i).n1(tL_starGifts.users, tL_starGifts.chats, true, true);
            arrayList.clear();
            arrayList.addAll(tL_starGifts.gifts);
            ArrayList arrayList2 = this.J;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            Collections.sort(arrayList2, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new nm((byte) 17)), new nm((byte) 18)));
            ArrayList arrayList3 = this.I;
            arrayList3.clear();
            arrayList3.addAll(arrayList);
            Collections.sort(arrayList3, Comparator$CC.comparingInt(new nm((byte) 19)));
            this.F = tL_starGifts.hash;
            this.G = System.currentTimeMillis();
            lq7.f(i).k(lq7.G3, new Object[0]);
            ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
            int i2 = this.F;
            long j = this.G;
            uh7 a0 = uh7.a0(i);
            a0.a.c(new dg7(a0, arrayList4, i2, j));
        } else if (starGifts instanceof TL_stars.TL_starGiftsNotModified) {
            int i3 = this.F;
            long currentTimeMillis = System.currentTimeMillis();
            this.G = currentTimeMillis;
            uh7 a02 = uh7.a0(i);
            a02.a.c(new dg7(a02, arrayList, i3, currentTimeMillis));
        }
    }

    public final void U() {
        if (!this.C) {
            if (!this.D || System.currentTimeMillis() - this.G >= 60000) {
                this.C = true;
                boolean z = this.E;
                int i = this.a;
                if (!z) {
                    bna bnaVar = new bna(this, (byte) 6);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    uh7 a0 = uh7.a0(i);
                    a0.a.c(new fs7(a0, arrayList3, arrayList2, arrayList, bnaVar, (byte) 28));
                    return;
                }
                int i2 = this.F;
                hl9 hl9Var = new hl9(this, (byte) 10);
                TL_stars.getStarGifts getstargifts = new TL_stars.getStarGifts();
                getstargifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(getstargifts, new pt9(hl9Var, (byte) 3));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_getStarsSubscriptions, new g0b(this, (byte) 0));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsTransactions, new g22(this, i, (byte) 6));
        }
    }

    public final void X(defpackage.a77 r38, org.telegram.tgnet.TLRPC.InputInvoice r39, org.telegram.tgnet.TLRPC.TL_payments_paymentFormStars r40, java.lang.Runnable r41, defpackage.ngc r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e1b.X(a77, org.telegram.tgnet.TLRPC$InputInvoice, org.telegram.tgnet.TLRPC$TL_payments_paymentFormStars, java.lang.Runnable, ngc):void");
    }

    public final void Y(final a77 a77Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final ngc ngcVar) {
        long j;
        String str;
        TLRPC.User X1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final trb F = F();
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
            if (a77Var != null) {
                TLRPC.Message message = a77Var.k;
                if (message != null && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    j = ig3.n(peer);
                } else {
                    j = a77.B0(message);
                }
                if (j < 0 && a77Var.Z0() > 0 && (X1 = ef7.s1(this.a).X1(Long.valueOf(a77Var.Z0()))) != null && X1.bot) {
                    j = X1.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            int i3 = this.a;
            if (i2 >= 0) {
                str = jfc.r(ef7.s1(i3).X1(Long.valueOf(j3)));
            } else {
                TLRPC.Chat M0 = ef7.s1(i3).M0(Long.valueOf(-j3));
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
                    final e1b e1bVar = e1b.this;
                    final ngc ngcVar2 = ngcVar;
                    final a77 a77Var2 = a77Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i5 = i4;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final trb trbVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    hl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.tza.run():void");
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, ggc ggcVar) {
        if (chatInvite != null && chatInvite.subscription_pricing != null) {
            Context context = a.b;
            trb F = F();
            if (context != null) {
                long j = chatInvite.subscription_pricing.amount;
                String str2 = chatInvite.title;
                TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
                tL_inputInvoiceChatInviteSubscription.hash = str;
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new yb7(this, ggcVar, j, str2, context, F, chatInvite, str));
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
            int e1 = ((a77) obj).e1();
            hashSet.add(Integer.valueOf(e1));
            if (this.Q.remove(Integer.valueOf(e1))) {
                this.R.put(Integer.valueOf(e1), new lwa((Object) this, (Object) hashSet, runnable, (byte) 6));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        p2c p2cVar = ef7.s1(i).h4;
        TLRPC.TL_forumTopic f = p2cVar.f(j, j2);
        if (f != null) {
            f.nopaid_messages_exception = z;
            ik6 ik6Var = p2cVar.a;
            if (((ArrayList) ik6Var.f(j)) != null) {
                p2cVar.getMessagesStorage().D1(p2cVar.getConnectionsManager().getCurrentTime(), -j, (List) ik6Var.f(j), true);
            }
            lq7.f(i).k(lq7.P3, Long.valueOf(j2));
        }
    }

    public final void b(defpackage.a77 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e1b.b(a77):void");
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
                ((v0b) longSparseArray.valueAt(i2)).o(tL_starGiftUnique);
                i2++;
            }
            while (true) {
                LongSparseArray longSparseArray2 = this.K;
                if (i < longSparseArray2.size()) {
                    t0b t0bVar = (t0b) longSparseArray2.valueAt(i);
                    v0b v0bVar = t0bVar.g;
                    if (v0bVar != null) {
                        v0bVar.o(tL_starGiftUnique);
                    }
                    for (v0b v0bVar2 : t0bVar.h.values()) {
                        v0bVar2.o(tL_starGiftUnique);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final defpackage.c1b c0(final defpackage.a77 r20, final defpackage.cv1 r21, final long r22, boolean r24, boolean r25, final java.lang.Long r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e1b.c0(a77, cv1, long, boolean, boolean, java.lang.Long):c1b");
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, ggc ggcVar, TLRPC.InputPeer inputPeer) {
        boolean z;
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!ef7.s1(i).i5()) {
            e Q = LaunchActivity.Q();
            if (Q != null && Q.getContext() != null) {
                d0(Q.getContext(), Q.getResourceProvider());
                return;
            } else {
                d0(activity, null);
                return;
            }
        }
        if (ef7.s1(this.a).l4.t0.f && inputPeer != null) {
            z = true;
        } else {
            z = false;
        }
        if ((g11.b() || !di0.h().j()) && !z) {
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.spend_purpose_peer = inputPeer;
            TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
            tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsTopup;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = xw0.u(F(), false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getPaymentForm, new yq8(this, ggcVar, tL_inputInvoiceStars, (byte) 18));
        } else if (!di0.h().j()) {
            ggcVar.a(Boolean.FALSE, "INVOICE DISABLED");
        } else {
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup2 = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup2.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup2.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup2.amount = tL_starsTopupOption.amount;
            ?? obj = new Object();
            obj.b = "inapp";
            obj.a = tL_starsTopupOption.store_product;
            z39 a = obj.a();
            ed4.b("StarsController.buy starts queryProductDetails");
            di0.h().o(Arrays.asList(a), new ot(ggcVar, tL_inputStorePaymentStarsTopup2, tL_starsTopupOption, activity, (byte) 25));
        }
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final ggc ggcVar) {
        int i;
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final trb F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new nc7(this, ggcVar, j, tLObject, tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (tLObject instanceof TLRPC.TL_premiumGiftCodeOption) {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            } else {
                return;
            }
            final String k = ig3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = ef7.s1(this.a).o1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = xw0.u(F, false);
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
                    final e1b e1bVar = e1b.this;
                    final ggc ggcVar2 = ggcVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final trb trbVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    hl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final ggc ggcVar3 = ggcVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                e1b.c(str2);
                                ggcVar3.a(Boolean.FALSE, null);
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
                            final e1b e1bVar2 = e1b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(e1bVar2.a);
                            final Context context4 = context3;
                            final trb trbVar2 = trbVar;
                            final String str3 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final e1b e1bVar3 = e1b.this;
                                    final ggc ggcVar4 = ggcVar3;
                                    final Context context5 = context4;
                                    final trb trbVar3 = trbVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    hl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            e31 Y;
                                            d46 d46Var;
                                            int i3;
                                            String str5;
                                            e1b e1bVar4 = e1b.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            ggc ggcVar5 = ggcVar4;
                                            Context context6 = context5;
                                            trb trbVar4 = trbVar3;
                                            long j7 = j5;
                                            String str6 = str4;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            if (Q != null && Q.visibleDialog == null) {
                                                Y = e31.b0(Q);
                                            } else {
                                                Y = e31.Y();
                                            }
                                            if (!(tLObject8 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!ef7.s1(e1bVar4.a).i5()) {
                                                            ggcVar5.a(Boolean.FALSE, null);
                                                            e1b.d0(context6, trbVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        x2b x2bVar = new x2b(context6, trbVar4, j7, 6, str6, new pm1(e1bVar4, zArr, j8, tLObject9, tL_textWithEntities5, ggcVar5, (byte) 5), 0L);
                                                        x2bVar.setOnDismissListener(new b0b((byte) 1, ggcVar5, zArr));
                                                        x2bVar.show();
                                                        return;
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        ggcVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                } else {
                                                    i3 = 1;
                                                }
                                                ggcVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str5 = tL_error4.text;
                                                } else {
                                                    str5 = "FAILED_SEND_STARS";
                                                }
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = str5;
                                                Y.Q(2131624012, 36, xd6.a0(null, null, 2131743525, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.c(new a0b(e1bVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            e1bVar4.Q(true);
                                            ggcVar5.a(Boolean.TRUE, null);
                                            nj0 b = pj0.a(e1bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                ef7.s1(e1bVar4.a).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            ef7.s1(e1bVar4.a).Y3.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.H1;
                                            if (launchActivity != null && (d46Var = launchActivity.w0) != null) {
                                                d46Var.c(true);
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
            a77 a77Var = (a77) list.get(0);
            long B0 = a77.B0(a77Var.k);
            int i = (B0 > 0L ? 1 : (B0 == 0L ? 0 : -1));
            int i2 = this.a;
            if (i >= 0) {
                ef7.s1(i2).f3(ef7.s1(i2).X1(Long.valueOf(B0)), 0, true, null);
            } else {
                ef7.s1(i2).e3(0, -B0, true);
            }
            e31.b0(LaunchActivity.S()).Q(2131624012, 36, h3b.S0(TextUtils.concat(xd6.G((int) a77Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", xd6.G((int) a77Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
        }
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final ggc ggcVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final trb F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new ss0(this, ggcVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = ig3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = ef7.s1(this.a).j1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = xw0.u(F, false);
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
                final e1b e1bVar = e1b.this;
                final ggc ggcVar2 = ggcVar;
                final Context context3 = context2;
                final trb trbVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        e31 Y;
                        d46 d46Var;
                        String str2;
                        final e1b e1bVar2 = e1b.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final ggc ggcVar3 = ggcVar2;
                        Context context4 = context3;
                        trb trbVar2 = trbVar;
                        long j6 = j4;
                        String str3 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e Q = LaunchActivity.Q();
                        if (Q != null && Q.visibleDialog == null) {
                            Y = e31.b0(Q);
                        } else {
                            Y = e31.Y();
                        }
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!ef7.s1(e1bVar2.a).i5()) {
                                        ggcVar3.a(Boolean.FALSE, null);
                                        e1b.d0(context4, trbVar2);
                                        return;
                                    }
                                    final boolean[] zArr = {false};
                                    x2b x2bVar = new x2b(context4, trbVar2, j6, 6, str3, new Runnable() {
                                        @Override
                                        public final void run() {
                                            zArr[0] = true;
                                            e1b.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, ggcVar3);
                                        }
                                    }, 0L);
                                    x2bVar.setOnDismissListener(new b0b((byte) 2, ggcVar3, zArr));
                                    x2bVar.show();
                                    return;
                                } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    ggcVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            ggcVar3.a(Boolean.FALSE, null);
                            if (tL_error2 != null) {
                                str2 = tL_error2.text;
                            } else {
                                str2 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, xd6.a0(null, null, 2131743525, str2)).j();
                            return;
                        }
                        Utilities.d.c(new a0b(e1bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        e1bVar2.D = false;
                        e1bVar2.E = true;
                        e1bVar2.G = 0L;
                        e1bVar2.U();
                        e1bVar2.M(j7);
                        e1bVar2.Q(true);
                        ggcVar3.a(Boolean.TRUE, null);
                        nj0 b = pj0.a(e1bVar2.a).b();
                        if (b != null && b.a(j7)) {
                            SharedPreferences.Editor edit = ef7.s1(e1bVar2.a).Y3.edit();
                            edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        SharedPreferences.Editor edit2 = ef7.s1(e1bVar2.a).Y3.edit();
                        SharedPreferences.Editor putBoolean = edit2.putBoolean("show_gift_for_" + j7, true);
                        putBoolean.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null && (d46Var = launchActivity.w0) != null) {
                            d46Var.c(true);
                        }
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (!this.e) {
            o(new n49(this, launchActivity, j, str, (byte) 8));
        } else {
            g0(launchActivity, j, str);
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final h8a h8aVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final trb F = F();
        if (starGift != null && context2 != null) {
            if (!this.e) {
                o(new Runnable() {
                    @Override
                    public final void run() {
                        e1b e1bVar = e1b.this;
                        boolean z3 = e1bVar.e;
                        h8a h8aVar2 = h8aVar;
                        if (!z3) {
                            e1b.c("NO_BALANCE");
                            h8aVar2.a(Boolean.FALSE, null);
                            return;
                        }
                        e1bVar.g(starGift, z, z2, j, tL_textWithEntities, h8aVar2);
                    }
                });
                return;
            }
            final String k = ig3.k(this.a, j);
            final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
            tL_inputInvoiceStarGift.hide_name = z;
            tL_inputInvoiceStarGift.peer = ef7.s1(this.a).j1(j);
            tL_inputInvoiceStarGift.gift_id = starGift.id;
            tL_inputInvoiceStarGift.include_upgrade = z2;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoiceStarGift.flags |= 2;
                tL_inputInvoiceStarGift.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = xw0.u(F, false);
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
                    final e1b e1bVar = e1b.this;
                    final h8a h8aVar2 = h8aVar;
                    final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                    final Context context3 = context2;
                    final trb trbVar = F;
                    final String str = k;
                    final TL_stars.StarGift starGift2 = starGift;
                    final boolean z3 = z;
                    final boolean z4 = z2;
                    final long j2 = j;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    hl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject2 = tLObject;
                            boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                            final h8a h8aVar3 = h8aVar2;
                            if (!z5) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                e1b.c(str2);
                                h8aVar3.a(Boolean.FALSE, null);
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
                            final e1b e1bVar2 = e1b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(e1bVar2.a);
                            final Context context4 = context3;
                            final trb trbVar2 = trbVar;
                            final String str3 = str;
                            final TL_stars.StarGift starGift3 = starGift2;
                            final boolean z6 = z3;
                            final boolean z7 = z4;
                            final long j4 = j2;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                    final e1b e1bVar3 = e1b.this;
                                    final h8a h8aVar4 = h8aVar3;
                                    final Context context5 = context4;
                                    final trb trbVar3 = trbVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final TL_stars.StarGift starGift4 = starGift3;
                                    final boolean z8 = z6;
                                    final boolean z9 = z7;
                                    final long j6 = j4;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    hl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            e31 Y;
                                            String str5;
                                            SpannableStringBuilder spannableStringBuilder;
                                            d46 d46Var;
                                            ?? r10;
                                            String str6;
                                            e1b e1bVar4 = e1b.this;
                                            TLObject tLObject4 = tLObject3;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            h8a h8aVar5 = h8aVar4;
                                            Context context6 = context5;
                                            trb trbVar4 = trbVar3;
                                            long j7 = j5;
                                            String str7 = str4;
                                            TL_stars.StarGift starGift5 = starGift4;
                                            boolean z10 = z8;
                                            boolean z11 = z9;
                                            long j8 = j6;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            if (Q != null && Q.visibleDialog == null) {
                                                Y = e31.b0(Q);
                                            } else {
                                                Y = e31.Y();
                                            }
                                            if (!(tLObject4 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!ef7.s1(e1bVar4.a).i5()) {
                                                            h8aVar5.a(Boolean.FALSE, null);
                                                            e1b.d0(context6, trbVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        x2b x2bVar = new x2b(context6, trbVar4, j7, 6, str7, new f0b(e1bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, h8aVar5), 0L);
                                                        x2bVar.setOnDismissListener(new gf(h8aVar5, zArr, (byte) 16));
                                                        x2bVar.show();
                                                        return;
                                                    } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        h8aVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        h8aVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                h8aVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str6 = tL_error4.text;
                                                } else {
                                                    str6 = "FAILED_SEND_STARS";
                                                }
                                                Y.Q(2131624012, 36, xd6.a0(null, null, 2131743525, str6)).j();
                                                return;
                                            }
                                            Utilities.d.c(new a0b(e1bVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                            e1bVar4.D = false;
                                            e1bVar4.E = true;
                                            e1bVar4.G = 0L;
                                            e1bVar4.U();
                                            e1bVar4.M(j8);
                                            e1bVar4.Q(true);
                                            h8aVar5.a(Boolean.TRUE, null);
                                            nj0 b = pj0.a(e1bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                ef7.s1(e1bVar4.a).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            if (starGift5 != null && starGift5.limited_per_user) {
                                                int i2 = starGift5.per_user_remains - 1;
                                                starGift5.per_user_remains = i2;
                                                spannableStringBuilder = hl.T2(xd6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                                str5 = str7;
                                            } else {
                                                str5 = str7;
                                                spannableStringBuilder = null;
                                            }
                                            if (j8 < 0) {
                                                long j9 = -j8;
                                                TLRPC.ChatFull N0 = ef7.s1(e1bVar4.a).N0(j9);
                                                if (N0 != null) {
                                                    N0.stargifts_count++;
                                                    N0.flags2 |= 262144;
                                                    ef7.s1(e1bVar4.a).b4(N0);
                                                }
                                                if (Q instanceof ProfileActivity) {
                                                    ProfileActivity profileActivity = (ProfileActivity) Q;
                                                    if (profileActivity.a() == j8) {
                                                        vu8 vu8Var = profileActivity.O;
                                                        if (vu8Var != null) {
                                                            vu8Var.N1(true);
                                                            profileActivity.O.f1(14);
                                                            r10 = 0;
                                                            profileActivity.j3(false);
                                                        } else {
                                                            r10 = 0;
                                                        }
                                                        e31 b0 = e31.b0(Q);
                                                        TLRPC.Document document = starGift5.sticker;
                                                        String M0 = xd6.M0(2131744758, null);
                                                        if (spannableStringBuilder == null) {
                                                            Object[] objArr = new Object[1];
                                                            objArr[r10] = str5;
                                                            spannableStringBuilder = hl.T2(xd6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                        }
                                                        b0.s(document, M0, spannableStringBuilder).k(r10);
                                                    }
                                                }
                                                Bundle bundle = new Bundle();
                                                bundle.putLong("chat_id", j9);
                                                bundle.putBoolean("open_gifts", true);
                                                ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                                profileActivity2.whenFullyVisible(new nc7(profileActivity2, starGift5, spannableStringBuilder, j7, str5, (byte) 19));
                                                Q.presentFragment(profileActivity2);
                                            } else if ((Q instanceof cv1) && ((cv1) Q).a() == j8) {
                                                e31 b02 = e31.b0(Q);
                                                TLRPC.Document document2 = starGift5.sticker;
                                                String M02 = xd6.M0(2131744758, null);
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = hl.T2(xd6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                                }
                                                b02.s(document2, M02, spannableStringBuilder).k(true);
                                            } else {
                                                lq7 f = lq7.f(e1bVar4.a);
                                                int i3 = lq7.u;
                                                Long valueOf = Long.valueOf(j8);
                                                Boolean bool = Boolean.FALSE;
                                                f.k(i3, valueOf, bool);
                                                lq7.f(e1bVar4.a).k(lq7.t, Long.valueOf(j8), bool);
                                                cv1 fa = cv1.fa(j8);
                                                fa.whenFullyVisible(new n49(fa, starGift5, spannableStringBuilder, j7, (byte) 7));
                                                Q.presentFragment(fa);
                                            }
                                            ef7.s1(e1bVar4.a).Y3.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.H1;
                                            if (launchActivity != null && (d46Var = launchActivity.w0) != null) {
                                                d46Var.c(true);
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
            new x2b(launchActivity, null, j, 4, str, new kc((byte) 10), 0L).show();
            return;
        }
        e S2 = LaunchActivity.S();
        if (S2 == null) {
            return;
        }
        w21 K = e31.b0(S2).K(2131624223, xd6.M0(2131744613, null), xd6.M0(2131744612, null), new jwa((byte) 2));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TL_account.toggleNoPaidMessagesException togglenopaidmessagesexception = new TL_account.toggleNoPaidMessagesException();
        int i = this.a;
        togglenopaidmessagesexception.user_id = ef7.s1(i).o1(j);
        if (j2 != 0) {
            togglenopaidmessagesexception.parent_peer = ef7.s1(i).j1(j2);
        }
        togglenopaidmessagesexception.refund_charged = z;
        togglenopaidmessagesexception.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(togglenopaidmessagesexception, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                hl.d3(new fg7(e1b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, ggc ggcVar) {
        String str2;
        if (chatInvite != null && chatInvite.subscription_pricing != null) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            Context context2 = context;
            trb F = F();
            long j = chatInvite.subscription_pricing.amount;
            if (context2 != null) {
                int i = wec.t0;
                boolean[] zArr = {false};
                q0b q0bVar = new q0b(this, j, i, zArr, ggcVar, context2, F, chatInvite, str);
                yaa yaaVar = new yaa(this, zArr, ggcVar);
                nx0 h = jl9.h(1, F, context2, false);
                LinearLayout i2 = jl9.i(context2, 1);
                i2.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(8.0f));
                FrameLayout frameLayout = new FrameLayout(context2);
                frameLayout.addView(new o2b(context2, 40, 0), rwe.c(-1.0f, -1));
                de0 de0Var = new de0(context2);
                de0Var.setRoundRadius(hl.M(80.0f));
                rb0 rb0Var = new rb0((trb) null);
                rb0Var.r(chatInvite.color);
                String str3 = chatInvite.title;
                rb0Var.A = true;
                rb0Var.n = (byte) 0;
                rb0Var.m = false;
                rb0.a(str3, null, null, rb0Var.q);
                TLRPC.Photo photo = chatInvite.photo;
                if (photo != null) {
                    de0Var.n(mp5.i(zc4.x(photo.sizes, hl.M(80.0f), false, null, false), chatInvite.photo), "80_80", rb0Var, chatInvite);
                } else {
                    de0Var.setImageDrawable(rb0Var);
                }
                frameLayout.addView(de0Var, rwe.e(80, 80, 17));
                Drawable drawable = context2.getResources().getDrawable(2131232779);
                int i3 = xrb.h5;
                vsb.x(frameLayout, drawable, i3, F, PorterDuff.Mode.SRC_IN);
                Drawable drawable2 = context2.getResources().getDrawable(2131232778);
                ImageView imageView = new ImageView(context2);
                imageView.setImageDrawable(drawable);
                frameLayout.addView(imageView, rwe.e(26, 26, 17));
                imageView.setTranslationX(hl.M(26.0f));
                imageView.setTranslationY(hl.M(26.0f));
                imageView.setScaleX(1.2f);
                imageView.setScaleY(1.2f);
                ImageView imageView2 = new ImageView(context2);
                imageView2.setImageDrawable(drawable2);
                frameLayout.addView(imageView2, rwe.e(26, 26, 17));
                imageView2.setTranslationX(hl.M(26.0f));
                imageView2.setTranslationY(hl.M(26.0f));
                w2b w2bVar = new w2b(i, F, context2);
                c3f.a(w2bVar);
                w2bVar.setOnClickListener(new d2b(w2bVar, (byte) 0));
                frameLayout.addView(w2bVar, rwe.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                i2.addView(frameLayout, rwe.r(-1, 117, 7));
                TextView textView = new TextView(context2);
                textView.setTextSize(1, 20.0f);
                textView.setTypeface(hl.o());
                int i4 = xrb.j5;
                tn8.x(textView, i4, F, null, 2131744661);
                textView.setGravity(17);
                TextView m = tn8.m(i2, textView, rwe.t(-2, -2, 1, 0, 8, 0, 0), context2);
                m.setTextSize(1, 14.0f);
                vsb.X(m, i4, F);
                TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                int i5 = tL_starsSubscriptionPricing.period;
                if (i5 == 2592000) {
                    m.setText(hl.T2(xd6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
                } else {
                    if (i5 == 300) {
                        str2 = "5 minutes";
                    } else {
                        str2 = "a minute";
                    }
                    m.setText(hl.T2(xd6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, str2)));
                }
                m.setMaxWidth(ni5.a(m.getText(), m.getPaint()));
                m.setGravity(17);
                i2.addView(m, rwe.t(-2, -2, 1, 0, 6, 0, 22));
                if (!TextUtils.isEmpty(chatInvite.about)) {
                    TextView textView2 = new TextView(context2);
                    textView2.setTextSize(1, 14.0f);
                    vsb.X(textView2, i4, F);
                    textView2.setText(bw3.m(chatInvite.about, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    textView2.setGravity(17);
                    i2.addView(textView2, rwe.t(-2, -2, 1, 0, 6, 0, 22));
                }
                d51 d51Var = new d51(F, context2, true);
                d51Var.i(xd6.M0(2131744670, null), false, true);
                i2.addView(d51Var, rwe.o(-1, 48));
                v86 v86Var = new v86(context2, F);
                v86Var.setText(hl.O2(xd6.M0(2131744669, null), -1, 0, new zf1(context2, (byte) 19), null));
                v86Var.setGravity(17);
                v86Var.setTextSize(1, 13.0f);
                vsb.X(v86Var, xrb.B6, F);
                vsb.G(v86Var, xrb.Xc, F);
                i2.addView(v86Var, rwe.t(-1, -2, 49, 14, 14, 14, 6));
                h.O = i2;
                d51Var.setOnClickListener(new dy4(q0bVar, h, d51Var, (byte) 22));
                h.setOnDismissListener(new oo8(yaaVar, (byte) 8));
                h.L(i3);
                e S2 = LaunchActivity.S();
                if (!hl.P1() && S2 != null && !hl.t1(S2)) {
                    h.Y(S2);
                }
                h.show();
            }
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = lq7.z3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            lq7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            lq7.f(i2).k(i, new Object[0]);
        }
    }

    public final TL_stars.SavedStarGift k(long j) {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i < longSparseArray.size()) {
                v0b v0bVar = (v0b) longSparseArray.valueAt(i);
                for (int i2 = 0; i2 < v0bVar.l.size(); i2++) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) v0bVar.l.get(i2);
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

    public final void k0(final a77 a77Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (a77Var == null) {
            runnable.run();
            return;
        }
        final long B0 = a77.B0(a77Var.k);
        final int e1 = a77Var.e1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) a77Var.k.media;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        int i = this.a;
        tL_messages_editMessage.peer = ef7.s1(i).j1(B0);
        int i2 = tL_messages_editMessage.flags;
        tL_messages_editMessage.flags = 32768 | i2;
        tL_messages_editMessage.schedule_date = a77Var.k.date;
        tL_messages_editMessage.id = e1;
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
                hl.d3(new jf7(e1b.this, tLObject, runnable, tL_error, z, B0, e1, a77Var, j));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsStatus, new bwa(this, runnable, (byte) 2));
        }
        if (z && this.g > 0) {
            oj n = oj.n(this.f);
            return oj.h(Math.max(0L, n.a() - this.g), n.a).q();
        }
        return this.f;
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final oj p() {
        pj pjVar;
        oj m = oj.m(m());
        if (m == null) {
            if (this.b) {
                pjVar = pj.b;
            } else {
                pjVar = pj.a;
            }
            return oj.j(0L, pjVar);
        }
        return m;
    }

    public final ArrayList r() {
        if (!this.k && !this.l) {
            this.k = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiftOptions(), new g0b(this, (byte) 3));
            return this.m;
        }
        return this.m;
    }

    public final ArrayList s() {
        if (!this.n && !this.o) {
            this.n = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiveawayOptions(), new g0b(this, (byte) 4));
            return this.p;
        }
        return this.p;
    }

    public final ArrayList w() {
        if (!this.h && !this.i) {
            this.h = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsTopupOptions(), new g0b(this, (byte) 1));
            return this.j;
        }
        return this.j;
    }

    public final long x(a77 a77Var) {
        Long z1;
        Long l;
        c1b c1bVar = this.B;
        if (c1bVar != null && c1bVar.a.equals(x0b.b(a77Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        if (a77Var == null) {
            z1 = null;
        } else {
            z1 = a77Var.z1();
        }
        if (z1 != null) {
            return z1.longValue();
        }
        Long x1 = ef7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final long y(x0b x0bVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        c1b c1bVar = this.B;
        if (c1bVar != null && c1bVar.a.equals(x0bVar) && (l = this.B.n) != null) {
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
                        l2 = Long.valueOf(ig3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long x1 = ef7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, ngc ngcVar) {
        TL_account.getPaidMessagesRevenue getpaidmessagesrevenue = new TL_account.getPaidMessagesRevenue();
        int i = this.a;
        getpaidmessagesrevenue.user_id = ef7.s1(i).o1(j);
        if (j2 != 0) {
            getpaidmessagesrevenue.parent_peer = ef7.s1(i).j1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(getpaidmessagesrevenue, new wg1(ngcVar, (byte) 2));
    }
}
