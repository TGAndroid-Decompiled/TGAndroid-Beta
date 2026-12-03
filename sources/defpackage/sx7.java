package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class sx7 {
    public static final HashMap a = new HashMap();
    public static final HashSet b = new HashSet();
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();

    public static String a(int i, long j) {
        return i + ":" + j;
    }

    public static boolean b(long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = a;
        Long l = (Long) hashMap.get(valueOf);
        if (l != null && l.longValue() > elapsedRealtime) {
            return false;
        }
        hashMap.put(Long.valueOf(j), Long.valueOf(elapsedRealtime + 30000));
        c();
        return true;
    }

    public static void c() {
        ds7.e().k(ds7.K3, new Object[0]);
    }

    public static SpannableStringBuilder d(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        String str;
        String replace;
        String a0;
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        if (starGift != null) {
            str = fy7.i(starGift);
        } else {
            str = "";
        }
        String replace2 = str.replace(' ', (char) 160);
        String replace3 = fy7.l(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        if (tL_messageActionStarGiftOnchainOffer.buyer) {
            return ol.T2(of6.a0(null, null, 2131749533, replace3, replace2));
        }
        String x = fy7.x(tL_messageActionStarGiftOnchainOffer.amount);
        if (x == null) {
            replace = null;
        } else {
            replace = x.replace(' ', (char) 160);
        }
        if (replace != null) {
            a0 = of6.a0(null, null, 2131749544, replace3, replace, replace2);
        } else {
            a0 = of6.a0(null, null, 2131749543, replace3, replace2);
        }
        return ol.T2(a0);
    }

    public static void e(final int i, final int i2, final b41 b41Var, final fx7 fx7Var, final rtb rtbVar, final Context context, final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        String str;
        if (k(i, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            r(b41Var);
        } else if (m(i, tL_messageActionStarGiftOnchainOffer.offer_id)) {
        } else {
            TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
            if (starGift != null) {
                str = fy7.i(starGift);
            } else {
                str = "";
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
            String M0 = of6.M0(2131749556, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = ol.T2(of6.a0(null, null, 2131749557, fy7.l(tL_messageActionStarGiftOnchainOffer.amount), str));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            alertDialog$Builder.j(of6.M0(2131749558, null), new md() {
                @Override
                public final void n(pd pdVar2, int i3) {
                    TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = tL_messageActionStarGiftOnchainOffer;
                    long j = tL_messageActionStarGiftOnchainOffer2.offer_id;
                    int i4 = i;
                    boolean k = sx7.k(i4, j);
                    b41 b41Var2 = b41Var;
                    if (k) {
                        sx7.r(b41Var2);
                    } else if (sx7.m(i4, tL_messageActionStarGiftOnchainOffer2.offer_id)) {
                    } else {
                        String a2 = sx7.a(i4, tL_messageActionStarGiftOnchainOffer2.offer_id);
                        sx7.c.put(a2, Long.valueOf(SystemClock.elapsedRealtime() + 30000));
                        sx7.c();
                        TL_stars.declineStarGiftOnchainOffer declinestargiftonchainoffer = new TL_stars.declineStarGiftOnchainOffer();
                        declinestargiftonchainoffer.offer_msg_id = i2;
                        ConnectionsManager.getInstance(i4).sendRequestTyped(declinestargiftonchainoffer, new pc((byte) 0), new s85(a2, i4, fx7Var, context, rtbVar, b41Var2));
                    }
                }
            });
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public static void f(Activity activity, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, rtb rtbVar, b41 b41Var) {
        e(i, i2, b41Var, null, rtbVar, activity, tL_messageActionStarGiftOnchainOffer);
    }

    public static void g(long j) {
        a.remove(Long.valueOf(j));
        b.remove(Long.valueOf(j));
        c();
    }

    public static b41 h() {
        e S = LaunchActivity.S();
        if (S != null) {
            return b41.b0(S);
        }
        return b41.Y();
    }

    public static boolean i(int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        boolean z = tL_messageActionStarGiftOnchainOffer.buyer;
        if (z) {
            if (z && !tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined && !tL_messageActionStarGiftOnchainOffer.cancelled && !tL_messageActionStarGiftOnchainOffer.expired && !tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.cancelling) {
                return true;
            }
            return false;
        }
        return n(i, tL_messageActionStarGiftOnchainOffer);
    }

    public static void j(long j, long j2) {
        Long valueOf = Long.valueOf(j);
        long j3 = Long.MAX_VALUE;
        if (j2 != Long.MAX_VALUE) {
            j3 = SystemClock.elapsedRealtime() + j2;
        }
        a.put(valueOf, Long.valueOf(j3));
        c();
    }

    public static boolean k(int i, long j) {
        String a2 = a(i, j);
        HashMap hashMap = d;
        Long l = (Long) hashMap.get(a2);
        if (l == null) {
            return false;
        }
        if (l.longValue() > SystemClock.elapsedRealtime()) {
            return true;
        }
        hashMap.remove(a(i, j));
        return false;
    }

    public static boolean l(int i, long j) {
        Long l = (Long) a.get(Long.valueOf(j));
        if ((l != null && l.longValue() > SystemClock.elapsedRealtime()) || k(i, j) || m(i, j)) {
            return true;
        }
        return false;
    }

    public static boolean m(int i, long j) {
        String a2 = a(i, j);
        HashMap hashMap = c;
        Long l = (Long) hashMap.get(a2);
        if (l == null) {
            return false;
        }
        if (l.longValue() > SystemClock.elapsedRealtime()) {
            return true;
        }
        hashMap.remove(a(i, j));
        return false;
    }

    public static boolean n(int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined && !tL_messageActionStarGiftOnchainOffer.cancelled && !tL_messageActionStarGiftOnchainOffer.expired && !tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.cancelling && tL_messageActionStarGiftOnchainOffer.expires_at > ConnectionsManager.getInstance(i).getCurrentTime()) {
            return true;
        }
        return false;
    }

    public static boolean o(TLRPC.Message message) {
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_to_msg_id != 0) {
            return true;
        }
        return false;
    }

    public static j65 p(Context context, rtb rtbVar, b41 b41Var, int i, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx) {
        try {
            return j65.b(tL_payments_starGiftOnchainOfferTx.message);
        } catch (Exception e) {
            ue4.g(e, true);
            fy7.t(context, i, rtbVar, b41Var, "WALLET_UNSUPPORTED_SEND_MODE", null);
            return null;
        }
    }

    public static SpannableStringBuilder q(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        String str;
        boolean z;
        ArrayList arrayList = new ArrayList();
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        if (starGift != null) {
            str = fy7.i(starGift);
        } else {
            str = "";
        }
        String replace = str.replace(' ', (char) 160);
        String replace2 = fy7.l(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.settled) {
            z = false;
        } else {
            z = true;
        }
        if (tL_messageActionStarGiftOnchainOffer.buyer) {
            if (z) {
                arrayList.add(ol.T2(of6.a0(null, null, 2131749541, replace2, replace)));
            } else if (tL_messageActionStarGiftOnchainOffer.declined) {
                arrayList.add(ol.T2(of6.a0(null, null, 2131749540, replace2, replace)));
            } else if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                arrayList.add(ol.T2(of6.a0(null, null, 2131749537, replace2, replace)));
            }
            if (!z && (tL_messageActionStarGiftOnchainOffer.flags & 16) != 0) {
                arrayList.add(ol.T2(of6.a0(null, null, 2131749538, fy7.l(tL_messageActionStarGiftOnchainOffer.buyer_refund).replace(' ', (char) 160))));
            }
            if (tL_messageActionStarGiftOnchainOffer.cancelled && (tL_messageActionStarGiftOnchainOffer.flags & 32) != 0) {
                long j = tL_messageActionStarGiftOnchainOffer.fine;
                if (j > 0) {
                    arrayList.add(ol.T2(of6.a0(null, null, 2131749539, fy7.l(j).replace(' ', (char) 160))));
                }
            }
        } else if (z) {
            arrayList.add(of6.M0(2131749536, null));
            arrayList.add(ol.T2(of6.a0(null, null, 2131749534, replace, replace2)));
        } else if (tL_messageActionStarGiftOnchainOffer.declined) {
            arrayList.add(of6.M0(2131749535, null));
        }
        if (arrayList.isEmpty()) {
            return t(tL_messageActionStarGiftOnchainOffer);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            if (i > 0) {
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) arrayList.get(i));
        }
        return spannableStringBuilder;
    }

    public static void r(b41 b41Var) {
        if (b41Var == null) {
            b41Var = h();
        }
        wt2.v(null, 2131749565, b41Var, 2131624012, 36);
    }

    public static void s(int i, TL_stars.StarGift starGift) {
        String str;
        if (starGift != null) {
            str = fy7.i(starGift);
        } else {
            str = "";
        }
        ol.d3(new lx7(i, str));
    }

    public static SpannableStringBuilder t(TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        String str;
        boolean z;
        int i;
        TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
        if (starGift != null) {
            str = fy7.i(starGift);
        } else {
            str = "";
        }
        String replace = str.replace(' ', (char) 160);
        String replace2 = fy7.l(tL_messageActionStarGiftOnchainOffer.amount).replace(' ', (char) 160);
        if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.settled) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = tL_messageActionStarGiftOnchainOffer.buyer;
        if (z2) {
            if (z) {
                return ol.T2(of6.a0(null, null, 2131749541, replace2, replace));
            }
            if (tL_messageActionStarGiftOnchainOffer.declined) {
                return ol.T2(of6.a0(null, null, 2131749540, replace2, replace));
            }
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                return ol.T2(of6.a0(null, null, 2131749537, replace2, replace));
            }
        } else if (z) {
            return ol.T2(of6.a0(null, null, 2131749534, replace, replace2));
        }
        if (tL_messageActionStarGiftOnchainOffer.declined) {
            i = 2131749508;
        } else if (tL_messageActionStarGiftOnchainOffer.cancelled) {
            i = 2131749509;
        } else if (tL_messageActionStarGiftOnchainOffer.expired) {
            if (z2) {
                i = 2131749507;
            } else {
                i = 2131749510;
            }
        } else {
            i = 0;
        }
        if (i == 0) {
            return d(tL_messageActionStarGiftOnchainOffer);
        }
        return ol.T2(of6.a0(null, null, i, replace2, replace));
    }
}
