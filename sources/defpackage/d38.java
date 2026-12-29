package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class d38 {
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
        ex7.e().k(ex7.P3, new Object[0]);
    }

    public static SpannableStringBuilder d(vgc vgcVar) {
        String str;
        String replace;
        String a0;
        TL_stars.StarGift starGift = vgcVar.gift;
        if (starGift != null) {
            str = v38.j(starGift);
        } else {
            str = "";
        }
        String replace2 = str.replace(' ', (char) 160);
        String replace3 = v38.n(vgcVar.amount).replace(' ', (char) 160);
        if (vgcVar.buyer) {
            return nm.X2(fj6.a0(null, null, 2131749441, replace3, replace2));
        }
        String A = v38.A(vgcVar.amount);
        if (A == null) {
            replace = null;
        } else {
            replace = A.replace(' ', (char) 160);
        }
        if (replace != null) {
            a0 = fj6.a0(null, null, 2131749452, replace3, replace, replace2);
        } else {
            a0 = fj6.a0(null, null, 2131749451, replace3, replace2);
        }
        return nm.X2(a0);
    }

    public static void e(final int i, final int i2, final v41 v41Var, final p28 p28Var, final vgc vgcVar, final ule uleVar, final Context context) {
        String str;
        if (k(i, vgcVar.offer_id)) {
            r(v41Var);
        } else if (m(i, vgcVar.offer_id)) {
        } else {
            TL_stars.StarGift starGift = vgcVar.gift;
            if (starGift != null) {
                str = v38.j(starGift);
            } else {
                str = "";
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
            String M0 = fj6.M0(2131749464, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = nm.X2(fj6.a0(null, null, 2131749465, v38.n(vgcVar.amount), str));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            alertDialog$Builder.j(fj6.M0(2131749466, null), new re() {
                @Override
                public final void u(ze zeVar2, int i3) {
                    vgc vgcVar2 = vgcVar;
                    long j = vgcVar2.offer_id;
                    int i4 = i;
                    boolean k = d38.k(i4, j);
                    v41 v41Var2 = v41Var;
                    if (k) {
                        d38.r(v41Var2);
                    } else if (d38.m(i4, vgcVar2.offer_id)) {
                    } else {
                        String a2 = d38.a(i4, vgcVar2.offer_id);
                        d38.c.put(a2, Long.valueOf(SystemClock.elapsedRealtime() + 30000));
                        d38.c();
                        ?? tLMethod = new TLMethod();
                        tLMethod.offer_msg_id = i2;
                        ConnectionsManager.getInstance(i4).sendRequestTyped(tLMethod, new lc((byte) 0), new vc5(a2, i4, p28Var, context, uleVar, v41Var2));
                    }
                }
            });
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public static void f(Activity activity, int i, int i2, vgc vgcVar, ule uleVar, v41 v41Var) {
        e(i, i2, v41Var, null, vgcVar, uleVar, activity);
    }

    public static void g(long j) {
        a.remove(Long.valueOf(j));
        b.remove(Long.valueOf(j));
        c();
    }

    public static v41 h() {
        e T = LaunchActivity.T();
        if (T != null) {
            return v41.b0(T);
        }
        return v41.Y();
    }

    public static boolean i(int i, vgc vgcVar) {
        boolean z = vgcVar.buyer;
        if (z) {
            if (z && !vgcVar.accepted && !vgcVar.declined && !vgcVar.cancelled && !vgcVar.expired && !vgcVar.settled && !vgcVar.cancelling) {
                return true;
            }
            return false;
        }
        return n(i, vgcVar);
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

    public static boolean n(int i, vgc vgcVar) {
        if (!vgcVar.accepted && !vgcVar.declined && !vgcVar.cancelled && !vgcVar.expired && !vgcVar.settled && !vgcVar.cancelling && vgcVar.expires_at > ConnectionsManager.getInstance(i).getCurrentTime()) {
            return true;
        }
        return false;
    }

    public static boolean o(TLRPC.Message message) {
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (message != null && (message.action instanceof vgc) && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_to_msg_id != 0) {
            return true;
        }
        return false;
    }

    public static na5 p(Context context, ule uleVar, v41 v41Var, int i, mid midVar) {
        try {
            return na5.a(midVar.message);
        } catch (Exception e) {
            ug4.g(e, true);
            v38.v(context, i, uleVar, v41Var, "WALLET_UNSUPPORTED_SEND_MODE", null);
            return null;
        }
    }

    public static SpannableStringBuilder q(vgc vgcVar) {
        String str;
        boolean z;
        ArrayList arrayList = new ArrayList();
        TL_stars.StarGift starGift = vgcVar.gift;
        if (starGift != null) {
            str = v38.j(starGift);
        } else {
            str = "";
        }
        String replace = str.replace(' ', (char) 160);
        String replace2 = v38.n(vgcVar.amount).replace(' ', (char) 160);
        if (!vgcVar.accepted && !vgcVar.settled) {
            z = false;
        } else {
            z = true;
        }
        if (vgcVar.buyer) {
            if (z) {
                arrayList.add(nm.X2(fj6.a0(null, null, 2131749449, replace2, replace)));
            } else if (vgcVar.declined) {
                arrayList.add(nm.X2(fj6.a0(null, null, 2131749448, replace2, replace)));
            } else if (vgcVar.cancelled) {
                arrayList.add(nm.X2(fj6.a0(null, null, 2131749445, replace2, replace)));
            }
            if (!z && (vgcVar.flags & 16) != 0) {
                arrayList.add(nm.X2(fj6.a0(null, null, 2131749446, v38.n(vgcVar.buyer_refund).replace(' ', (char) 160))));
            }
            if (vgcVar.cancelled && (vgcVar.flags & 32) != 0) {
                long j = vgcVar.fine;
                if (j > 0) {
                    arrayList.add(nm.X2(fj6.a0(null, null, 2131749447, v38.n(j).replace(' ', (char) 160))));
                }
            }
        } else if (z) {
            arrayList.add(fj6.M0(2131749444, null));
            arrayList.add(nm.X2(fj6.a0(null, null, 2131749442, replace, replace2)));
        } else if (vgcVar.declined) {
            arrayList.add(fj6.M0(2131749443, null));
        }
        if (arrayList.isEmpty()) {
            return t(vgcVar);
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

    public static void r(v41 v41Var) {
        if (v41Var == null) {
            v41Var = h();
        }
        eu2.v(null, 2131749473, v41Var, 2131624012, 36);
    }

    public static void s(int i, TL_stars.StarGift starGift) {
        String str;
        if (starGift != null) {
            str = v38.j(starGift);
        } else {
            str = "";
        }
        nm.h3(new x28(i, str));
    }

    public static SpannableStringBuilder t(vgc vgcVar) {
        String str;
        boolean z;
        int i;
        TL_stars.StarGift starGift = vgcVar.gift;
        if (starGift != null) {
            str = v38.j(starGift);
        } else {
            str = "";
        }
        String replace = str.replace(' ', (char) 160);
        String replace2 = v38.n(vgcVar.amount).replace(' ', (char) 160);
        if (!vgcVar.accepted && !vgcVar.settled) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = vgcVar.buyer;
        if (z2) {
            if (z) {
                return nm.X2(fj6.a0(null, null, 2131749449, replace2, replace));
            }
            if (vgcVar.declined) {
                return nm.X2(fj6.a0(null, null, 2131749448, replace2, replace));
            }
            if (vgcVar.cancelled) {
                return nm.X2(fj6.a0(null, null, 2131749445, replace2, replace));
            }
        } else if (z) {
            return nm.X2(fj6.a0(null, null, 2131749442, replace, replace2));
        }
        if (vgcVar.declined) {
            i = 2131749416;
        } else if (vgcVar.cancelled) {
            i = 2131749417;
        } else if (vgcVar.expired) {
            if (z2) {
                i = 2131749415;
            } else {
                i = 2131749418;
            }
        } else {
            i = 0;
        }
        if (i == 0) {
            return d(vgcVar);
        }
        return nm.X2(fj6.a0(null, null, i, replace2, replace));
    }
}
