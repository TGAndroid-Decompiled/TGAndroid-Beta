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
public final class e0b {
    public static volatile e0b[][] S = (e0b[][]) Array.newInstance(e0b.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance(Object.class, 2, 4);
    public boolean A;
    public c0b B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public zza N;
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

    public e0b(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static wqb F() {
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            return S2.getResourceProvider();
        }
        return null;
    }

    public static e0b I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, ok okVar) {
        if (okVar == null || u(i, okVar.a).p().b >= okVar.b) {
            return true;
        }
        return false;
    }

    public static void c(String str) {
        d41 Y;
        e Q = LaunchActivity.Q();
        if (Q != null && Q.visibleDialog == null) {
            Y = d41.b0(Q);
        } else {
            Y = d41.Y();
        }
        Y.Q(2131624012, 36, d41.W(str)).j();
    }

    public static void d0(Context context, wqb wqbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        String M0 = nd6.M0(2131744685, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131744686, null);
        b10.u(null, 2131747526, alertDialog$Builder, null);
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

    public static e0b t(int i) {
        return v(i, false);
    }

    public static e0b u(int i, pk pkVar) {
        boolean z;
        if (pkVar == pk.b) {
            z = true;
        } else {
            z = false;
        }
        return v(i, z);
    }

    public static e0b v(int i, boolean z) {
        e0b e0bVar;
        e0b e0bVar2 = S[z ? 1 : 0][i];
        if (e0bVar2 == null) {
            synchronized (T[z ? 1 : 0][i]) {
                e0bVar = S[z ? 1 : 0][i];
                if (e0bVar == null) {
                    e0b[] e0bVarArr = S[z ? 1 : 0];
                    e0b e0bVar3 = new e0b(i, z);
                    e0bVarArr[i] = e0bVar3;
                    e0bVar = e0bVar3;
                }
            }
            return e0bVar;
        }
        return e0bVar2;
    }

    public final long A(int i, long j) {
        c0b c0bVar = this.B;
        if (c0bVar != null) {
            xza xzaVar = c0bVar.a;
            if (xzaVar.a == j && xzaVar.b == i && c0bVar.l) {
                return c0bVar.h;
            }
            return 0L;
        }
        return 0L;
    }

    public final long B(s67 s67Var) {
        TLRPC.Message message;
        if (s67Var != null && (message = s67Var.k) != null) {
            if ((message.isThreadMessage || s67Var.k3()) && s67Var.k.fwd_from != null) {
                return A(s67Var.k.fwd_from.saved_from_msg_id, s67Var.Z0());
            }
            return A(s67Var.e1(), s67.B0(s67Var.k));
        }
        return 0L;
    }

    public final uza C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        uza uzaVar = (uza) longSparseArray.get(j);
        if (uzaVar == null && z) {
            uza uzaVar2 = new uza(this.a, j);
            longSparseArray.put(j, uzaVar2);
            return uzaVar2;
        }
        return uzaVar;
    }

    public final vza D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        vza vzaVar = (vza) longSparseArray.get(j);
        if (vzaVar == null && z) {
            vza vzaVar2 = new vza(this.a, j, true);
            longSparseArray.put(j, vzaVar2);
            return vzaVar2;
        }
        return vzaVar;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, rfc rfcVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        wqb F = F();
        if (starGift != null && context != null) {
            if (!this.e) {
                o(new vt0(this, rfcVar, starGift, j, tL_textWithEntities, z, (byte) 8));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
            tL_inputInvoiceStarGiftResale.slug = starGift.slug;
            tL_inputInvoiceStarGiftResale.to_id = ye7.t1(this.a).k1(j);
            tL_inputInvoiceStarGiftResale.ton = this.b;
            tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
            tL_inputInvoiceStarGiftResale.show_name = !z;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = wx0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new dva(this, rfcVar, (byte) 3));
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

    public final void H(long j, rfc rfcVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            rfcVar.a(stargiftupgradepreview);
            return;
        }
        TL_stars.getStarGiftUpgradePreview getstargiftupgradepreview = new TL_stars.getStarGiftUpgradePreview();
        getstargiftupgradepreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftupgradepreview, new ta7(this, j, rfcVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, rfc rfcVar) {
        ie ieVar = new ie(3, null, a.b);
        ieVar.q(200L);
        TL_stars.getSavedStarGift getsavedstargift = new TL_stars.getSavedStarGift();
        getsavedstargift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(getsavedstargift, new av0(this, ieVar, inputSavedStarGift, rfcVar, (byte) 21));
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
        vza D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        uza uzaVar = (uza) this.K.get(j);
        if (uzaVar != null) {
            uzaVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            vza D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            uza uzaVar = (uza) this.K.get(j);
            if (uzaVar != null) {
                uzaVar.g();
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
                if (((vza) longSparseArray.valueAt(i)).j(str)) {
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
                uza uzaVar = (uza) longSparseArray2.valueAt(i2);
                vza vzaVar = uzaVar.g;
                if (vzaVar != null && vzaVar.j(str)) {
                    z = true;
                } else {
                    z = false;
                }
                for (vza vzaVar2 : uzaVar.h.values()) {
                    if (!z && !vzaVar2.j(str)) {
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
        ye7.t1(i).k4(arrayList2, true);
        ye7.t1(i).d4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new nn((byte) 14)), new nn((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$CC.comparingInt(new nn((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        op7.f(i).k(op7.G3, new Object[0]);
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
            ye7.t1(i).k4(tL_starGifts.users, false);
            ye7.t1(i).d4(tL_starGifts.chats, false);
            nh7.a0(i).n1(tL_starGifts.users, tL_starGifts.chats, true, true);
            arrayList.clear();
            arrayList.addAll(tL_starGifts.gifts);
            ArrayList arrayList2 = this.J;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            Collections.sort(arrayList2, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new nn((byte) 17)), new nn((byte) 18)));
            ArrayList arrayList3 = this.I;
            arrayList3.clear();
            arrayList3.addAll(arrayList);
            Collections.sort(arrayList3, Comparator$CC.comparingInt(new nn((byte) 19)));
            this.F = tL_starGifts.hash;
            this.G = System.currentTimeMillis();
            op7.f(i).k(op7.G3, new Object[0]);
            ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
            int i2 = this.F;
            long j = this.G;
            nh7 a0 = nh7.a0(i);
            a0.a.c(new xf7(a0, arrayList4, i2, j));
        } else if (starGifts instanceof TL_stars.TL_starGiftsNotModified) {
            int i3 = this.F;
            long currentTimeMillis = System.currentTimeMillis();
            this.G = currentTimeMillis;
            nh7 a02 = nh7.a0(i);
            a02.a.c(new xf7(a02, arrayList, i3, currentTimeMillis));
        }
    }

    public final void U() {
        if (!this.C) {
            if (!this.D || System.currentTimeMillis() - this.G >= 60000) {
                this.C = true;
                boolean z = this.E;
                int i = this.a;
                if (!z) {
                    eha ehaVar = new eha(this, (byte) 9);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    nh7 a0 = nh7.a0(i);
                    a0.a.c(new hr7(a0, arrayList3, arrayList2, arrayList, ehaVar, (byte) 28));
                    return;
                }
                int i2 = this.F;
                kk9 kk9Var = new kk9(this, (byte) 10);
                TL_stars.getStarGifts getstargifts = new TL_stars.getStarGifts();
                getstargifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(getstargifts, new qs9(kk9Var, (byte) 3));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_getStarsSubscriptions, new gza(this, (byte) 0));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsTransactions, new c32(this, i, (byte) 6));
        }
    }

    public final void X(defpackage.s67 r38, org.telegram.tgnet.TLRPC.InputInvoice r39, org.telegram.tgnet.TLRPC.TL_payments_paymentFormStars r40, java.lang.Runnable r41, defpackage.rfc r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0b.X(s67, org.telegram.tgnet.TLRPC$InputInvoice, org.telegram.tgnet.TLRPC$TL_payments_paymentFormStars, java.lang.Runnable, rfc):void");
    }

    public final void Y(final s67 s67Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final rfc rfcVar) {
        long j;
        String str;
        TLRPC.User Y1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final wqb F = F();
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
            if (s67Var != null) {
                TLRPC.Message message = s67Var.k;
                if (message != null && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    j = fh3.n(peer);
                } else {
                    j = s67.B0(message);
                }
                if (j < 0 && s67Var.Z0() > 0 && (Y1 = ye7.t1(this.a).Y1(Long.valueOf(s67Var.Z0()))) != null && Y1.bot) {
                    j = Y1.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            int i3 = this.a;
            if (i2 >= 0) {
                str = nec.r(ye7.t1(i3).Y1(Long.valueOf(j3)));
            } else {
                TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-j3));
                if (N0 == null) {
                    str = "";
                } else {
                    str = N0.title;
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
                    final e0b e0bVar = e0b.this;
                    final rfc rfcVar2 = rfcVar;
                    final s67 s67Var2 = s67Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i5 = i4;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final wqb wqbVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    hm.c3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.tya.run():void");
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, kfc kfcVar) {
        if (chatInvite != null && chatInvite.subscription_pricing != null) {
            Context context = a.b;
            wqb F = F();
            if (context != null) {
                long j = chatInvite.subscription_pricing.amount;
                String str2 = chatInvite.title;
                TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
                tL_inputInvoiceChatInviteSubscription.hash = str;
                TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                tL_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
                ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new sb7(this, kfcVar, j, str2, context, F, chatInvite, str));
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
            int e1 = ((s67) obj).e1();
            hashSet.add(Integer.valueOf(e1));
            if (this.Q.remove(Integer.valueOf(e1))) {
                this.R.put(Integer.valueOf(e1), new kza(this, hashSet, runnable, (byte) 0));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        s1c s1cVar = ye7.t1(i).h4;
        TLRPC.TL_forumTopic f = s1cVar.f(j, j2);
        if (f != null) {
            f.nopaid_messages_exception = z;
            zj6 zj6Var = s1cVar.a;
            if (((ArrayList) zj6Var.f(j)) != null) {
                s1cVar.getMessagesStorage().D1(s1cVar.getConnectionsManager().getCurrentTime(), -j, (List) zj6Var.f(j), true);
            }
            op7.f(i).k(op7.P3, Long.valueOf(j2));
        }
    }

    public final void b(defpackage.s67 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0b.b(s67):void");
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
                ((vza) longSparseArray.valueAt(i2)).o(tL_starGiftUnique);
                i2++;
            }
            while (true) {
                LongSparseArray longSparseArray2 = this.K;
                if (i < longSparseArray2.size()) {
                    uza uzaVar = (uza) longSparseArray2.valueAt(i);
                    vza vzaVar = uzaVar.g;
                    if (vzaVar != null) {
                        vzaVar.o(tL_starGiftUnique);
                    }
                    for (vza vzaVar2 : uzaVar.h.values()) {
                        vzaVar2.o(tL_starGiftUnique);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final defpackage.c0b c0(final defpackage.s67 r20, final defpackage.zv1 r21, final long r22, boolean r24, boolean r25, final java.lang.Long r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e0b.c0(s67, zv1, long, boolean, boolean, java.lang.Long):c0b");
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, kfc kfcVar, TLRPC.InputPeer inputPeer) {
        boolean z;
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!ye7.t1(i).j5()) {
            e Q = LaunchActivity.Q();
            if (Q != null && Q.getContext() != null) {
                d0(Q.getContext(), Q.getResourceProvider());
                return;
            } else {
                d0(activity, null);
                return;
            }
        }
        if (ye7.t1(this.a).m4.t0.f && inputPeer != null) {
            z = true;
        } else {
            z = false;
        }
        if ((f21.b() || !dj0.h().j()) && !z) {
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.spend_purpose_peer = inputPeer;
            TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
            tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsTopup;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = wx0.u(F(), false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getPaymentForm, new dq8(this, kfcVar, tL_inputInvoiceStars, (byte) 17));
        } else if (!dj0.h().j()) {
            kfcVar.a(Boolean.FALSE, "INVOICE DISABLED");
        } else {
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup2 = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup2.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup2.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup2.amount = tL_starsTopupOption.amount;
            ?? obj = new Object();
            obj.b = "inapp";
            obj.a = tL_starsTopupOption.store_product;
            a39 a = obj.a();
            fd4.b("StarsController.buy starts queryProductDetails");
            dj0.h().o(Arrays.asList(a), new ou(kfcVar, tL_inputStorePaymentStarsTopup2, tL_starsTopupOption, activity, (byte) 25));
        }
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final kfc kfcVar) {
        int i;
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wqb F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new ic7(this, kfcVar, j, tLObject, tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (tLObject instanceof TLRPC.TL_premiumGiftCodeOption) {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            } else {
                return;
            }
            final String k = fh3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = ye7.t1(this.a).p1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = wx0.u(F, false);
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
                    final e0b e0bVar = e0b.this;
                    final kfc kfcVar2 = kfcVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final wqb wqbVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    hm.c3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final kfc kfcVar3 = kfcVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                e0b.c(str2);
                                kfcVar3.a(Boolean.FALSE, null);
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
                            final e0b e0bVar2 = e0b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(e0bVar2.a);
                            final Context context4 = context3;
                            final wqb wqbVar2 = wqbVar;
                            final String str3 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final e0b e0bVar3 = e0b.this;
                                    final kfc kfcVar4 = kfcVar3;
                                    final Context context5 = context4;
                                    final wqb wqbVar3 = wqbVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    hm.c3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            d41 Y;
                                            v36 v36Var;
                                            int i3;
                                            String str5;
                                            e0b e0bVar4 = e0b.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            kfc kfcVar5 = kfcVar4;
                                            Context context6 = context5;
                                            wqb wqbVar4 = wqbVar3;
                                            long j7 = j5;
                                            String str6 = str4;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            if (Q != null && Q.visibleDialog == null) {
                                                Y = d41.b0(Q);
                                            } else {
                                                Y = d41.Y();
                                            }
                                            if (!(tLObject8 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!ye7.t1(e0bVar4.a).j5()) {
                                                            kfcVar5.a(Boolean.FALSE, null);
                                                            e0b.d0(context6, wqbVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        x1b x1bVar = new x1b(context6, wqbVar4, j7, 6, str6, new nn1(e0bVar4, zArr, j8, tLObject9, tL_textWithEntities5, kfcVar5, (byte) 4), 0L);
                                                        x1bVar.setOnDismissListener(new bza((byte) 1, kfcVar5, zArr));
                                                        x1bVar.show();
                                                        return;
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        kfcVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                } else {
                                                    i3 = 1;
                                                }
                                                kfcVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str5 = tL_error4.text;
                                                } else {
                                                    str5 = "FAILED_SEND_STARS";
                                                }
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = str5;
                                                Y.Q(2131624012, 36, nd6.a0(null, null, 2131743501, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.c(new aza(e0bVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            e0bVar4.Q(true);
                                            kfcVar5.a(Boolean.TRUE, null);
                                            nk0 b = pk0.a(e0bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                ye7.t1(e0bVar4.a).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            ye7.t1(e0bVar4.a).Y3.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.H1;
                                            if (launchActivity != null && (v36Var = launchActivity.w0) != null) {
                                                v36Var.c(true);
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
            s67 s67Var = (s67) list.get(0);
            long B0 = s67.B0(s67Var.k);
            int i = (B0 > 0L ? 1 : (B0 == 0L ? 0 : -1));
            int i2 = this.a;
            if (i >= 0) {
                ye7.t1(i2).g3(ye7.t1(i2).Y1(Long.valueOf(B0)), 0, true, null);
            } else {
                ye7.t1(i2).f3(0, -B0, true);
            }
            d41.b0(LaunchActivity.S()).Q(2131624012, 36, h2b.T0(TextUtils.concat(nd6.G((int) s67Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", nd6.G((int) s67Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
        }
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final kfc kfcVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wqb F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new tt0(this, kfcVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = fh3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = ye7.t1(this.a).k1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = wx0.u(F, false);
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
                final e0b e0bVar = e0b.this;
                final kfc kfcVar2 = kfcVar;
                final Context context3 = context2;
                final wqb wqbVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        d41 Y;
                        v36 v36Var;
                        String str2;
                        final e0b e0bVar2 = e0b.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final kfc kfcVar3 = kfcVar2;
                        Context context4 = context3;
                        wqb wqbVar2 = wqbVar;
                        long j6 = j4;
                        String str3 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e Q = LaunchActivity.Q();
                        if (Q != null && Q.visibleDialog == null) {
                            Y = d41.b0(Q);
                        } else {
                            Y = d41.Y();
                        }
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!ye7.t1(e0bVar2.a).j5()) {
                                        kfcVar3.a(Boolean.FALSE, null);
                                        e0b.d0(context4, wqbVar2);
                                        return;
                                    }
                                    final boolean[] zArr = {false};
                                    x1b x1bVar = new x1b(context4, wqbVar2, j6, 6, str3, new Runnable() {
                                        @Override
                                        public final void run() {
                                            zArr[0] = true;
                                            e0b.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, kfcVar3);
                                        }
                                    }, 0L);
                                    x1bVar.setOnDismissListener(new bza((byte) 2, kfcVar3, zArr));
                                    x1bVar.show();
                                    return;
                                } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    kfcVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            kfcVar3.a(Boolean.FALSE, null);
                            if (tL_error2 != null) {
                                str2 = tL_error2.text;
                            } else {
                                str2 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, nd6.a0(null, null, 2131743501, str2)).j();
                            return;
                        }
                        Utilities.d.c(new aza(e0bVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        e0bVar2.D = false;
                        e0bVar2.E = true;
                        e0bVar2.G = 0L;
                        e0bVar2.U();
                        e0bVar2.M(j7);
                        e0bVar2.Q(true);
                        kfcVar3.a(Boolean.TRUE, null);
                        nk0 b = pk0.a(e0bVar2.a).b();
                        if (b != null && b.a(j7)) {
                            SharedPreferences.Editor edit = ye7.t1(e0bVar2.a).Y3.edit();
                            edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        SharedPreferences.Editor edit2 = ye7.t1(e0bVar2.a).Y3.edit();
                        SharedPreferences.Editor putBoolean = edit2.putBoolean("show_gift_for_" + j7, true);
                        putBoolean.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null && (v36Var = launchActivity.w0) != null) {
                            v36Var.c(true);
                        }
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (!this.e) {
            o(new o39(this, launchActivity, j, str, (byte) 8));
        } else {
            g0(launchActivity, j, str);
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final h7a h7aVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final wqb F = F();
        if (starGift != null && context2 != null) {
            if (!this.e) {
                o(new Runnable() {
                    @Override
                    public final void run() {
                        e0b e0bVar = e0b.this;
                        boolean z3 = e0bVar.e;
                        h7a h7aVar2 = h7aVar;
                        if (!z3) {
                            e0b.c("NO_BALANCE");
                            h7aVar2.a(Boolean.FALSE, null);
                            return;
                        }
                        e0bVar.g(starGift, z, z2, j, tL_textWithEntities, h7aVar2);
                    }
                });
                return;
            }
            final String k = fh3.k(this.a, j);
            final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
            tL_inputInvoiceStarGift.hide_name = z;
            tL_inputInvoiceStarGift.peer = ye7.t1(this.a).k1(j);
            tL_inputInvoiceStarGift.gift_id = starGift.id;
            tL_inputInvoiceStarGift.include_upgrade = z2;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoiceStarGift.flags |= 2;
                tL_inputInvoiceStarGift.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = wx0.u(F, false);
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
                    final e0b e0bVar = e0b.this;
                    final h7a h7aVar2 = h7aVar;
                    final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                    final Context context3 = context2;
                    final wqb wqbVar = F;
                    final String str = k;
                    final TL_stars.StarGift starGift2 = starGift;
                    final boolean z3 = z;
                    final boolean z4 = z2;
                    final long j2 = j;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    hm.c3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject2 = tLObject;
                            boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                            final h7a h7aVar3 = h7aVar2;
                            if (!z5) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                e0b.c(str2);
                                h7aVar3.a(Boolean.FALSE, null);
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
                            final e0b e0bVar2 = e0b.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(e0bVar2.a);
                            final Context context4 = context3;
                            final wqb wqbVar2 = wqbVar;
                            final String str3 = str;
                            final TL_stars.StarGift starGift3 = starGift2;
                            final boolean z6 = z3;
                            final boolean z7 = z4;
                            final long j4 = j2;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                    final e0b e0bVar3 = e0b.this;
                                    final h7a h7aVar4 = h7aVar3;
                                    final Context context5 = context4;
                                    final wqb wqbVar3 = wqbVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final TL_stars.StarGift starGift4 = starGift3;
                                    final boolean z8 = z6;
                                    final boolean z9 = z7;
                                    final long j6 = j4;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    hm.c3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            d41 Y;
                                            String str5;
                                            SpannableStringBuilder spannableStringBuilder;
                                            v36 v36Var;
                                            ?? r10;
                                            String str6;
                                            e0b e0bVar4 = e0b.this;
                                            TLObject tLObject4 = tLObject3;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            h7a h7aVar5 = h7aVar4;
                                            Context context6 = context5;
                                            wqb wqbVar4 = wqbVar3;
                                            long j7 = j5;
                                            String str7 = str4;
                                            TL_stars.StarGift starGift5 = starGift4;
                                            boolean z10 = z8;
                                            boolean z11 = z9;
                                            long j8 = j6;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            if (Q != null && Q.visibleDialog == null) {
                                                Y = d41.b0(Q);
                                            } else {
                                                Y = d41.Y();
                                            }
                                            if (!(tLObject4 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!ye7.t1(e0bVar4.a).j5()) {
                                                            h7aVar5.a(Boolean.FALSE, null);
                                                            e0b.d0(context6, wqbVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        x1b x1bVar = new x1b(context6, wqbVar4, j7, 6, str7, new fza(e0bVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, h7aVar5), 0L);
                                                        x1bVar.setOnDismissListener(new hg(h7aVar5, zArr, (byte) 16));
                                                        x1bVar.show();
                                                        return;
                                                    } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        h7aVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        h7aVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                h7aVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str6 = tL_error4.text;
                                                } else {
                                                    str6 = "FAILED_SEND_STARS";
                                                }
                                                Y.Q(2131624012, 36, nd6.a0(null, null, 2131743501, str6)).j();
                                                return;
                                            }
                                            Utilities.d.c(new aza(e0bVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                            e0bVar4.D = false;
                                            e0bVar4.E = true;
                                            e0bVar4.G = 0L;
                                            e0bVar4.U();
                                            e0bVar4.M(j8);
                                            e0bVar4.Q(true);
                                            h7aVar5.a(Boolean.TRUE, null);
                                            nk0 b = pk0.a(e0bVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                ye7.t1(e0bVar4.a).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            if (starGift5 != null && starGift5.limited_per_user) {
                                                int i2 = starGift5.per_user_remains - 1;
                                                starGift5.per_user_remains = i2;
                                                spannableStringBuilder = hm.S2(nd6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                                str5 = str7;
                                            } else {
                                                str5 = str7;
                                                spannableStringBuilder = null;
                                            }
                                            if (j8 < 0) {
                                                long j9 = -j8;
                                                TLRPC.ChatFull O0 = ye7.t1(e0bVar4.a).O0(j9);
                                                if (O0 != null) {
                                                    O0.stargifts_count++;
                                                    O0.flags2 |= 262144;
                                                    ye7.t1(e0bVar4.a).c4(O0);
                                                }
                                                if (Q instanceof ProfileActivity) {
                                                    ProfileActivity profileActivity = (ProfileActivity) Q;
                                                    if (profileActivity.a() == j8) {
                                                        vt8 vt8Var = profileActivity.O;
                                                        if (vt8Var != null) {
                                                            vt8Var.N1(true);
                                                            profileActivity.O.f1(14);
                                                            r10 = 0;
                                                            profileActivity.n3(false);
                                                        } else {
                                                            r10 = 0;
                                                        }
                                                        d41 b0 = d41.b0(Q);
                                                        TLRPC.Document document = starGift5.sticker;
                                                        String M0 = nd6.M0(2131744734, null);
                                                        if (spannableStringBuilder == null) {
                                                            Object[] objArr = new Object[1];
                                                            objArr[r10] = str5;
                                                            spannableStringBuilder = hm.S2(nd6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                        }
                                                        b0.s(document, M0, spannableStringBuilder).k(r10);
                                                    }
                                                }
                                                Bundle bundle = new Bundle();
                                                bundle.putLong("chat_id", j9);
                                                bundle.putBoolean("open_gifts", true);
                                                ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                                profileActivity2.whenFullyVisible(new ic7(profileActivity2, starGift5, spannableStringBuilder, j7, str5, (byte) 19));
                                                Q.presentFragment(profileActivity2);
                                            } else if ((Q instanceof zv1) && ((zv1) Q).a() == j8) {
                                                d41 b02 = d41.b0(Q);
                                                TLRPC.Document document2 = starGift5.sticker;
                                                String M02 = nd6.M0(2131744734, null);
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = hm.S2(nd6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                                }
                                                b02.s(document2, M02, spannableStringBuilder).k(true);
                                            } else {
                                                op7 f = op7.f(e0bVar4.a);
                                                int i3 = op7.u;
                                                Long valueOf = Long.valueOf(j8);
                                                Boolean bool = Boolean.FALSE;
                                                f.k(i3, valueOf, bool);
                                                op7.f(e0bVar4.a).k(op7.t, Long.valueOf(j8), bool);
                                                zv1 ha = zv1.ha(j8);
                                                ha.whenFullyVisible(new o39(ha, starGift5, spannableStringBuilder, j7, (byte) 7));
                                                Q.presentFragment(ha);
                                            }
                                            ye7.t1(e0bVar4.a).Y3.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.H1;
                                            if (launchActivity != null && (v36Var = launchActivity.w0) != null) {
                                                v36Var.c(true);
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
            new x1b(launchActivity, null, j, 4, str, new kd((byte) 10), 0L).show();
            return;
        }
        e S2 = LaunchActivity.S();
        if (S2 == null) {
            return;
        }
        v31 K = d41.b0(S2).K(2131624221, nd6.M0(2131744589, null), nd6.M0(2131744588, null), new jva((byte) 2));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TL_account.toggleNoPaidMessagesException togglenopaidmessagesexception = new TL_account.toggleNoPaidMessagesException();
        int i = this.a;
        togglenopaidmessagesexception.user_id = ye7.t1(i).p1(j);
        if (j2 != 0) {
            togglenopaidmessagesexception.parent_peer = ye7.t1(i).k1(j2);
        }
        togglenopaidmessagesexception.refund_charged = z;
        togglenopaidmessagesexception.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(togglenopaidmessagesexception, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                hm.c3(new zf7(e0b.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, kfc kfcVar) {
        String str2;
        if (chatInvite != null && chatInvite.subscription_pricing != null) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            Context context2 = context;
            wqb F = F();
            long j = chatInvite.subscription_pricing.amount;
            if (context2 != null) {
                int i = aec.t0;
                boolean[] zArr = {false};
                rza rzaVar = new rza(this, j, i, zArr, kfcVar, context2, F, chatInvite, str);
                naa naaVar = new naa(this, zArr, kfcVar);
                my0 h = mk9.h(1, F, context2, false);
                LinearLayout j2 = mk9.j(context2, 1);
                j2.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(8.0f));
                FrameLayout frameLayout = new FrameLayout(context2);
                frameLayout.addView(new o1b(context2, 40, 0), dve.c(-1.0f, -1));
                df0 df0Var = new df0(context2);
                df0Var.setRoundRadius(hm.L(80.0f));
                rc0 rc0Var = new rc0((wqb) null);
                rc0Var.r(chatInvite.color);
                String str3 = chatInvite.title;
                rc0Var.A = true;
                rc0Var.n = (byte) 0;
                rc0Var.m = false;
                rc0.a(str3, null, null, rc0Var.q);
                TLRPC.Photo photo = chatInvite.photo;
                if (photo != null) {
                    df0Var.n(ep5.i(ad4.w(photo.sizes, hm.L(80.0f), false, null, false), chatInvite.photo), "80_80", rc0Var, chatInvite);
                } else {
                    df0Var.setImageDrawable(rc0Var);
                }
                frameLayout.addView(df0Var, dve.e(80, 80, 17));
                Drawable drawable = context2.getResources().getDrawable(2131232777);
                int i2 = brb.h5;
                asb.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
                Drawable drawable2 = context2.getResources().getDrawable(2131232776);
                ImageView imageView = new ImageView(context2);
                imageView.setImageDrawable(drawable);
                frameLayout.addView(imageView, dve.e(26, 26, 17));
                imageView.setTranslationX(hm.L(26.0f));
                imageView.setTranslationY(hm.L(26.0f));
                imageView.setScaleX(1.2f);
                imageView.setScaleY(1.2f);
                ImageView imageView2 = new ImageView(context2);
                imageView2.setImageDrawable(drawable2);
                frameLayout.addView(imageView2, dve.e(26, 26, 17));
                imageView2.setTranslationX(hm.L(26.0f));
                imageView2.setTranslationY(hm.L(26.0f));
                w1b w1bVar = new w1b(i, F, context2);
                s1f.a(w1bVar);
                w1bVar.setOnClickListener(new d1b(w1bVar, (byte) 0));
                frameLayout.addView(w1bVar, dve.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                j2.addView(frameLayout, dve.r(-1, 117, 7));
                TextView textView = new TextView(context2);
                textView.setTextSize(1, 20.0f);
                textView.setTypeface(hm.o());
                int i3 = brb.j5;
                um8.x(textView, i3, F, null, 2131744637);
                textView.setGravity(17);
                TextView m = um8.m(j2, textView, dve.t(-2, -2, 1, 0, 8, 0, 0), context2);
                m.setTextSize(1, 14.0f);
                asb.X(m, i3, F);
                TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                int i4 = tL_starsSubscriptionPricing.period;
                if (i4 == 2592000) {
                    m.setText(hm.S2(nd6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
                } else {
                    if (i4 == 300) {
                        str2 = "5 minutes";
                    } else {
                        str2 = "a minute";
                    }
                    m.setText(hm.S2(nd6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, str2)));
                }
                m.setMaxWidth(ei5.a(m.getText(), m.getPaint()));
                m.setGravity(17);
                j2.addView(m, dve.t(-2, -2, 1, 0, 6, 0, 22));
                if (!TextUtils.isEmpty(chatInvite.about)) {
                    TextView textView2 = new TextView(context2);
                    textView2.setTextSize(1, 14.0f);
                    asb.X(textView2, i3, F);
                    textView2.setText(uw3.m(chatInvite.about, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    textView2.setGravity(17);
                    j2.addView(textView2, dve.t(-2, -2, 1, 0, 6, 0, 22));
                }
                c61 c61Var = new c61(F, context2, true);
                c61Var.i(nd6.M0(2131744646, null), false, true);
                j2.addView(c61Var, dve.o(-1, 48));
                n86 n86Var = new n86(context2, F);
                n86Var.setText(hm.N2(nd6.M0(2131744645, null), -1, 0, new xg1(context2, (byte) 19), null));
                n86Var.setGravity(17);
                n86Var.setTextSize(1, 13.0f);
                asb.X(n86Var, brb.B6, F);
                asb.G(n86Var, brb.Xc, F);
                j2.addView(n86Var, dve.t(-1, -2, 49, 14, 14, 14, 6));
                h.O = j2;
                c61Var.setOnClickListener(new ey4(rzaVar, h, c61Var, (byte) 22));
                h.setOnDismissListener(new pn8(naaVar, (byte) 8));
                h.L(i2);
                e S2 = LaunchActivity.S();
                if (!hm.O1() && S2 != null && !hm.s1(S2)) {
                    h.Y(S2);
                }
                h.show();
            }
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = op7.z3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            op7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            op7.f(i2).k(i, new Object[0]);
        }
    }

    public final TL_stars.SavedStarGift k(long j) {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i < longSparseArray.size()) {
                vza vzaVar = (vza) longSparseArray.valueAt(i);
                for (int i2 = 0; i2 < vzaVar.l.size(); i2++) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) vzaVar.l.get(i2);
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

    public final void k0(final s67 s67Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (s67Var == null) {
            runnable.run();
            return;
        }
        final long B0 = s67.B0(s67Var.k);
        final int e1 = s67Var.e1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) s67Var.k.media;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        int i = this.a;
        tL_messages_editMessage.peer = ye7.t1(i).k1(B0);
        int i2 = tL_messages_editMessage.flags;
        tL_messages_editMessage.flags = 32768 | i2;
        tL_messages_editMessage.schedule_date = s67Var.k.date;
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
                hm.c3(new df7(e0b.this, tLObject, runnable, tL_error, z, B0, e1, s67Var, j));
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
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsStatus, new dva(this, runnable, (byte) 2));
        }
        if (z && this.g > 0) {
            ok n = ok.n(this.f);
            return ok.h(Math.max(0L, n.a() - this.g), n.a).q();
        }
        return this.f;
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final ok p() {
        pk pkVar;
        ok m = ok.m(m());
        if (m == null) {
            if (this.b) {
                pkVar = pk.b;
            } else {
                pkVar = pk.a;
            }
            return ok.j(0L, pkVar);
        }
        return m;
    }

    public final ArrayList r() {
        if (!this.k && !this.l) {
            this.k = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiftOptions(), new gza(this, (byte) 3));
            return this.m;
        }
        return this.m;
    }

    public final ArrayList s() {
        if (!this.n && !this.o) {
            this.n = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiveawayOptions(), new gza(this, (byte) 4));
            return this.p;
        }
        return this.p;
    }

    public final ArrayList w() {
        if (!this.h && !this.i) {
            this.h = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsTopupOptions(), new gza(this, (byte) 1));
            return this.j;
        }
        return this.j;
    }

    public final long x(s67 s67Var) {
        Long z1;
        Long l;
        c0b c0bVar = this.B;
        if (c0bVar != null && c0bVar.a.equals(xza.b(s67Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        if (s67Var == null) {
            z1 = null;
        } else {
            z1 = s67Var.z1();
        }
        if (z1 != null) {
            return z1.longValue();
        }
        Long y1 = ye7.t1(this.a).y1();
        if (y1 != null) {
            return y1.longValue();
        }
        return 0L;
    }

    public final long y(xza xzaVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        c0b c0bVar = this.B;
        if (c0bVar != null && c0bVar.a.equals(xzaVar) && (l = this.B.n) != null) {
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
                        l2 = Long.valueOf(fh3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long y1 = ye7.t1(this.a).y1();
        if (y1 != null) {
            return y1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, rfc rfcVar) {
        TL_account.getPaidMessagesRevenue getpaidmessagesrevenue = new TL_account.getPaidMessagesRevenue();
        int i = this.a;
        getpaidmessagesrevenue.user_id = ye7.t1(i).p1(j);
        if (j2 != 0) {
            getpaidmessagesrevenue.parent_peer = ye7.t1(i).k1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(getpaidmessagesrevenue, new uh1(rfcVar, (byte) 2));
    }
}
