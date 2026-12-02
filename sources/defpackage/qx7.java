package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public abstract class qx7 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static void a(uw7 uw7Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String u1 = xza.u1(starGiftAttribute.rarity, numArr);
        lob lobVar = uw7Var.U1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(u1)) {
            u1 = null;
        }
        lobVar.f(str, str2, u1, null, numArr[0]);
    }

    public static void b(uw7 uw7Var, TL_stars.StarGift starGift) {
        a(uw7Var, ue6.M0(2131750340, null), (TL_stars.starGiftAttributeModel) j2b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
        a(uw7Var, ue6.M0(2131750333, null), (TL_stars.starGiftAttributePattern) j2b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        a(uw7Var, ue6.M0(2131750341, null), (TL_stars.starGiftAttributeBackdrop) j2b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
    }

    public static void c(uw7 uw7Var, long j, int i, atb atbVar) {
        lob lobVar = uw7Var.U1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            lobVar.g(ue6.M0(2131749528, null), TextUtils.concat(j(p(i, j)), " ", l51.b(h(i), null, atbVar, null)), null, null);
        }
        lobVar.g(ue6.M0(2131749485, null), j(j - p(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, final TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, final atb atbVar, uwa uwaVar, p31 p31Var, final vwa vwaVar, final wwa wwaVar) {
        final long j2;
        TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            final long e = dgc.h(i).e();
            if (j != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i2 != 0) {
                inputPeer = fg7.s1(i).j1(j2);
            } else {
                inputPeer = null;
            }
            if (i2 == 0 || inputPeer != null) {
                final long j3 = tL_starGiftUnique.getResellAmount(oj.b).b;
                long A = c.D(i).A();
                if (A < j3 && o45.c(i)) {
                    uwaVar.a(Boolean.TRUE);
                    ox7 ox7Var = new ox7(uwaVar, A, j3, context, i, atbVar, tL_starGiftUnique, j, tL_textWithEntities, z, p31Var, vwaVar, wwaVar);
                    boolean z2 = r11.a;
                    ew4 ew4Var = new ew4(ox7Var, (byte) 4);
                    TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                    tL_payments_getStarsRevenueStats.ton = true;
                    tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                    ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new xe(ew4Var, (byte) 29));
                } else if (!uw7.T0(context, i, atbVar, j3, 2131749567)) {
                } else {
                    TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                    buystargiftonchain.slug = tL_starGiftUnique.slug;
                    buystargiftonchain.expected_amount = j3;
                    buystargiftonchain.peer = inputPeer;
                    buystargiftonchain.message = tL_textWithEntities;
                    buystargiftonchain.show_name = z;
                    final String i3 = i(tL_starGiftUnique);
                    q(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), atbVar, uwaVar, p31Var, new ohc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            int i4;
                            String str;
                            p55 p55Var = (p55) obj;
                            Boolean bool = (Boolean) obj2;
                            boolean booleanValue = bool.booleanValue();
                            long j4 = j3;
                            Context context2 = context;
                            atb atbVar2 = atbVar;
                            if (!booleanValue && p55Var.b != j4) {
                                qx7.s(context2, atbVar2, ue6.M0(qx7.f(bool, 2131749594, 2131749593, 2131749593), null), bool);
                                return;
                            }
                            p55Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                            long j5 = p55Var.b;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            p55Var.i = tL_starGiftUnique2;
                            int i5 = i;
                            uw7 uw7Var = new uw7(context2, i5, tL_starGiftUnique2, atbVar2);
                            String M0 = ue6.M0(2131749612, null);
                            if (bool.booleanValue()) {
                                i4 = 2131749613;
                            } else {
                                i4 = 2131749614;
                            }
                            String a0 = ue6.a0(null, null, 2131749572, nj.j(j4, oj.b).d());
                            String str2 = i3;
                            uw7Var.b1(gl.T2(ue6.a0(null, null, i4, str2, a0)), M0);
                            String M02 = ue6.M0(2131749488, null);
                            SpannableStringBuilder m = qx7.m(j4);
                            lob lobVar = uw7Var.U1;
                            lobVar.g(M02, m, null, null);
                            if (j5 > j4) {
                                lobVar.g(ue6.M0(2131749493, null), qx7.j(j5 - j4), null, null);
                            }
                            long j6 = j2;
                            if (j6 != 0) {
                                lobVar.g(ue6.M0(2131742658, null), bh3.k(i5, j6), null, null);
                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    z77.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str = null;
                                    lobVar.g(ue6.M0(2131748346, null), yw3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str = null;
                                }
                            } else {
                                str = null;
                                lobVar.g(ue6.M0(2131749485, null), str2, null, null);
                            }
                            qx7.b(uw7Var, tL_starGiftUnique2);
                            uw7Var.Y0(ue6.M0(2131749615, str));
                            uw7Var.l2 = 2131749567;
                            uw7Var.Z0(p55Var);
                            uw7Var.X0(new hz(vwaVar, tL_starGiftUnique2, j6, str2, i5), new jd2(tL_starGiftUnique2, str2, wwaVar, i5, j6, e), new fx7(context2, i5, atbVar2, uw7Var, bool, (byte) 0));
                            uw7Var.show();
                        }
                    });
                }
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final atb atbVar, final uwa uwaVar, final p31 p31Var, final vwa vwaVar, final wwa wwaVar) {
        int i2;
        final long j2;
        final TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && j >= 0) {
            final long e = dgc.h(i).e();
            if (i2 != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0) {
                inputPeer = fg7.s1(i).j1(j2);
            } else {
                inputPeer = null;
            }
            if (i3 == 0 || inputPeer != null) {
                String str = tL_starGiftUnique.slug;
                HashMap hashMap = a;
                Long l = (Long) hashMap.get(i + "_" + str);
                if (l != null) {
                    if (SystemClock.elapsedRealtime() - l.longValue() > 600000) {
                        hashMap.remove(i + "_" + str);
                    } else {
                        s(context, atbVar, ue6.M0(2131749381, null), null);
                        return;
                    }
                }
                final long a2 = tL_starGiftUnique.getResellAmount(oj.a).a();
                final String i4 = i(tL_starGiftUnique);
                r(i, tL_starGiftUnique, inputPeer, tL_textWithEntities, z, 0L, uwaVar, new ohc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String str2;
                        String str3;
                        ?? r10;
                        String a0;
                        char c2;
                        String str4;
                        p55 p55Var = (p55) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final Context context2 = context;
                        final int i5 = i;
                        final atb atbVar2 = atbVar;
                        p31 p31Var2 = p31Var;
                        final long j3 = j2;
                        if (p55Var == null) {
                            qx7.w(context2, i5, atbVar2, p31Var2, tL_error, j3);
                        } else if (!uw7.T0(context2, i5, atbVar2, p55Var.b, 2131749567)) {
                        } else {
                            long j4 = p55Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            final uw7 uw7Var = new uw7(context2, i5, tL_starGiftUnique2, atbVar2);
                            long j5 = a2;
                            String H = ue6.H(',', "Stars", (int) j5);
                            String a02 = ue6.a0(null, null, 2131749572, nj.j(j4, oj.b).d());
                            String M0 = ue6.M0(2131749385, null);
                            int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                            String str5 = i4;
                            if (i6 != 0) {
                                Object[] objArr = {str5, H, a02, bh3.r(i5, j3)};
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = ue6.a0(null, null, 2131749386, objArr);
                            } else {
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = ue6.a0(null, null, 2131749387, str5, str3, str2);
                            }
                            uw7Var.b1(gl.T2(a0), M0);
                            String M02 = ue6.M0(2131749488, r10);
                            SpannableStringBuilder b1 = m4b.b1(false, "⭐️ ".concat(ue6.E(j5, ',')), 0.8f, r10);
                            lob lobVar = uw7Var.U1;
                            lobVar.g(M02, b1, r10, r10);
                            lobVar.g(ue6.M0(2131749374, r10), qx7.m(j4), r10, r10);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (i6 != 0) {
                                lobVar.g(ue6.M0(2131742658, r10), bh3.k(i5, j3), r10, r10);
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    z77.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str4 = null;
                                    c2 = 0;
                                    lobVar.g(ue6.M0(2131748346, null), yw3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str4 = null;
                                    c2 = 0;
                                }
                            } else {
                                ?? r12 = r10;
                                c2 = 0;
                                lobVar.g(ue6.M0(2131749485, r12), str5, r12, r12);
                                str4 = r12;
                            }
                            qx7.b(uw7Var, tL_starGiftUnique2);
                            Object[] objArr2 = new Object[1];
                            objArr2[c2] = str3;
                            uw7Var.a1(ue6.a0(str4, str4, 2131749377, objArr2));
                            Object[] objArr3 = new Object[1];
                            objArr3[c2] = str2;
                            uw7Var.Y0(ue6.a0(str4, str4, 2131749375, objArr3));
                            uw7Var.l2 = 2131749567;
                            uw7Var.Z0(p55Var);
                            TLRPC.InputPeer inputPeer2 = inputPeer;
                            boolean z2 = z;
                            long j6 = j;
                            uwa uwaVar2 = uwaVar;
                            vwa vwaVar2 = vwaVar;
                            wwa wwaVar2 = wwaVar;
                            uw7Var.s2 = new kx7(i5, tL_starGiftUnique2, inputPeer2, tL_textWithEntities2, z2, j4, uw7Var, context2, j6, atbVar2, uwaVar2, p31Var2, vwaVar2, wwaVar2, j3);
                            final long j7 = e;
                            uw7Var.X0(new kd2(i5, tL_starGiftUnique2, j3, j7, vwaVar2, str5, (byte) 6), new cq2(i5, tL_starGiftUnique2, str5, wwaVar2), new vhc() {
                                @Override
                                public final void a(Object obj3) {
                                    long j8;
                                    String str6 = (String) obj3;
                                    boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                    int i7 = i5;
                                    long j9 = j3;
                                    if (equals) {
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                        qx7.o(i7, tL_starGiftUnique3.slug, true);
                                        String str7 = tL_starGiftUnique3.slug;
                                        if (j9 != 0) {
                                            j8 = j9;
                                        } else {
                                            j8 = j7;
                                        }
                                        or7 f = or7.f(i7);
                                        ix7 ix7Var = new ix7(r0, f);
                                        mx7 mx7Var = new mx7(str7, i7, j8, ix7Var);
                                        kr7[] kr7VarArr = {mx7Var};
                                        f.a(mx7Var, 1);
                                        gl.e3(ix7Var, 600000L);
                                    }
                                    qx7.w(context2, i7, atbVar2, uw7Var.j(), str6, j9);
                                }
                            });
                            uw7Var.show();
                        }
                    }
                });
            }
        }
    }

    public static int f(Boolean bool, int i, int i2, int i3) {
        if (bool == null) {
            return i3;
        }
        if (bool.booleanValue()) {
            return i2;
        }
        return i;
    }

    public static int g(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null && (tL_starGiftUnique.flags & 1048576) != 0 && (i = tL_starGiftUnique.fee_bps) >= 0) {
            return i;
        }
        return -1;
    }

    public static String h(int i) {
        BigDecimal stripTrailingZeros;
        StringBuilder sb = new StringBuilder();
        BigDecimal movePointLeft = new BigDecimal(i).movePointLeft(2);
        if (movePointLeft.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = movePointLeft.stripTrailingZeros();
        }
        sb.append(stripTrailingZeros.toPlainString());
        sb.append("%");
        return sb.toString();
    }

    public static String i(TL_stars.StarGift starGift) {
        StringBuilder sb = new StringBuilder();
        sb.append(starGift.title);
        sb.append(" #");
        return rw6.m(starGift.num, ',', sb);
    }

    public static SpannableStringBuilder j(long j) {
        return m4b.b1(true, "⭐️ ".concat(nj.j(j, oj.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder k(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String l(long j) {
        return ue6.a0(null, null, 2131749572, c.s(j, false));
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j(j));
        String x = x(j);
        if (x != null) {
            spannableStringBuilder.append((CharSequence) " (~").append((CharSequence) x).append((CharSequence) ")");
        }
        return spannableStringBuilder;
    }

    public static boolean n(TL_stars.StarGift starGift) {
        ArrayList<TL_stars.StarsAmount> arrayList;
        if (y(starGift) && (arrayList = starGift.resell_amount) != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void o(int i, String str, boolean z) {
        HashMap hashMap = a;
        if (z) {
            hashMap.put(i + "_" + str, Long.valueOf(SystemClock.elapsedRealtime()));
            return;
        }
        hashMap.remove(i + "_" + str);
    }

    public static long p(int i, long j) {
        if (j <= 0 || i <= 0) {
            return 0L;
        }
        long j2 = i;
        return (((j % 10000) * j2) / 10000) + ((j / 10000) * j2);
    }

    public static void q(Context context, int i, TLMethod tLMethod, Boolean bool, atb atbVar, vhc vhcVar, p31 p31Var, ohc ohcVar) {
        vhcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new hc((byte) 0), new al4(vhcVar, context, i, atbVar, p31Var, bool, ohcVar));
    }

    public static void r(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, uwa uwaVar, ohc ohcVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (uwaVar != null) {
            uwaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new hc((byte) 0), new p(uwaVar, ohcVar, tL_starGiftUnique, (byte) 24), 2);
    }

    public static void s(Context context, atb atbVar, String str, Boolean bool) {
        int i;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        if (bool == null) {
            i = 2131689472;
        } else if (bool.booleanValue()) {
            i = 2131749579;
        } else {
            i = 2131749580;
        }
        String M0 = ue6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = str;
        m00.u(null, 2131747545, alertDialog$Builder, null);
    }

    public static void t(Context context, int i, atb atbVar, p31 p31Var, String str, Boolean bool) {
        String M0;
        str.getClass();
        boolean z = true;
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1717805896:
                if (str.equals("STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1626727958:
                if (str.equals("STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1550281532:
                if (str.equals("STARGIFT_ONCHAIN_ITEM_NOT_FOUND")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1397183452:
                if (str.equals("STARGIFT_ONCHAIN_SALE_ACTIVE")) {
                    c2 = 3;
                    break;
                }
                break;
            case -1031391897:
                if (str.equals("STARGIFT_ONCHAIN_PRICE_INVALID")) {
                    c2 = 4;
                    break;
                }
                break;
            case -982862327:
                if (str.equals("STARGIFT_ONCHAIN_SALE_INACTIVE")) {
                    c2 = 5;
                    break;
                }
                break;
            case -783781934:
                if (str.equals("WALLET_UNLOCK_FAILED")) {
                    c2 = 6;
                    break;
                }
                break;
            case -736586726:
                if (str.equals("STARGIFT_ONCHAIN_SALE_DISABLED")) {
                    c2 = 7;
                    break;
                }
                break;
            case -530436904:
                if (str.equals("WALLET_SEND_UNCERTAIN")) {
                    c2 = '\b';
                    break;
                }
                break;
            case -456249281:
                if (str.equals("WALLET_CREATING")) {
                    c2 = '\t';
                    break;
                }
                break;
            case -351457906:
                if (str.equals("WALLET_SEND_FAILED")) {
                    c2 = '\n';
                    break;
                }
                break;
            case -53543396:
                if (str.equals("TRANSACTION_CREATION_FAILED")) {
                    c2 = 11;
                    break;
                }
                break;
            case 39400720:
                if (str.equals("LOCAL_STORAGE_ERROR")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 86960902:
                if (str.equals("WALLET_TRANSFER_SEND_FAILED")) {
                    c2 = '\r';
                    break;
                }
                break;
            case 185207802:
                if (str.equals("PEER_INVALID")) {
                    c2 = 14;
                    break;
                }
                break;
            case 239979146:
                if (str.equals("WALLET_UNSUPPORTED_SEND_MODE")) {
                    c2 = 15;
                    break;
                }
                break;
            case 295652781:
                if (str.equals("STARGIFT_ONCHAIN_NOT_OWNER")) {
                    c2 = 16;
                    break;
                }
                break;
            case 435284510:
                if (str.equals("PASSCODE_FAILED")) {
                    c2 = 17;
                    break;
                }
                break;
            case 505128103:
                if (str.equals("STARGIFT_ONCHAIN_NOT_MINTED")) {
                    c2 = 18;
                    break;
                }
                break;
            case 762477967:
                if (str.equals("STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE")) {
                    c2 = 19;
                    break;
                }
                break;
            case 1055614266:
                if (str.equals("STARGIFT_ONCHAIN_SELF_PURCHASE")) {
                    c2 = 20;
                    break;
                }
                break;
            case 1149363434:
                if (str.equals("WALLET_UNAVAILABLE")) {
                    c2 = 21;
                    break;
                }
                break;
            case 1860388416:
                if (str.equals("WALLET_SEND_CANCELLED")) {
                    c2 = 22;
                    break;
                }
                break;
            case 1937178819:
                if (str.equals("STARGIFT_ONCHAIN_NOT_FOR_SALE")) {
                    c2 = 23;
                    break;
                }
                break;
            case 2042734116:
                if (str.equals("STARGIFT_ONCHAIN_PRICE_CHANGED")) {
                    c2 = 24;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                M0 = ue6.M0(2131749551, null);
                break;
            case 1:
                M0 = ue6.M0(2131749553, null);
                break;
            case 2:
            case 23:
                M0 = ue6.M0(f(bool, 2131749601, 2131749600, 2131749600), null);
                break;
            case 3:
                M0 = ue6.M0(f(bool, 2131749590, 2131749589, 2131749589), null);
                break;
            case 4:
                fr frVar = fg7.s1(i).l4;
                long f = frVar.q.f();
                long f2 = frVar.r.f();
                if (f > 0 && f2 > f) {
                    M0 = ue6.a0(null, null, 2131749591, l(f), l(f2));
                } else {
                    M0 = ue6.M0(2131749592, null);
                }
                z = false;
                break;
            case 5:
                M0 = ue6.M0(f(bool, 2131749586, 2131749585, 2131749585), null);
                break;
            case 6:
            case '\f':
                M0 = ue6.M0(2131742761, null);
                break;
            case 7:
                M0 = ue6.M0(f(bool, 2131749588, 2131749587, 2131749587), null);
                z = false;
                break;
            case '\b':
                M0 = ue6.M0(2131749581, null);
                z = false;
                break;
            case '\t':
                M0 = ue6.M0(2131749576, null);
                break;
            case '\n':
            case '\r':
                M0 = ue6.M0(2131749582, null);
                z = false;
                break;
            case 11:
                M0 = ue6.M0(2131749578, null);
                break;
            case 14:
                M0 = ue6.M0(f(bool, 2131749603, 2131749602, 2131749602), null);
                z = false;
                break;
            case 15:
                M0 = ue6.M0(2131749577, null);
                z = false;
                break;
            case 16:
                M0 = ue6.M0(f(bool, 2131749597, 2131749596, 2131749597), null);
                z = false;
                break;
            case 17:
            case 22:
                return;
            case 18:
                M0 = ue6.M0(f(bool, 2131749599, 2131749598, 2131749598), null);
                z = false;
                break;
            case 19:
                M0 = ue6.M0(2131749595, null);
                break;
            case 20:
                M0 = ue6.M0(f(bool, 2131749584, 2131749583, 2131749583), null);
                z = false;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
                String M02 = ue6.M0(2131749462, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M02;
                hdVar.U = ue6.M0(f(bool, 2131749575, 2131749574, 2131749574), null);
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.j(ue6.M0(2131749497, null), new bt7((byte) 3));
                alertDialog$Builder.o();
                return;
            case 24:
                M0 = ue6.M0(f(bool, 2131749594, 2131749593, 2131749593), null);
                z = false;
                break;
            default:
                if (p31Var != null) {
                    p31Var.f0(str, false);
                    return;
                } else {
                    p31.c0(str);
                    return;
                }
        }
        if (z && p31Var != null) {
            p31Var.t(M0, atbVar).j();
        } else {
            s(context, atbVar, M0, bool);
        }
    }

    public static void u(Context context, int i, atb atbVar, p31 p31Var, TLRPC.TL_error tL_error, Boolean bool) {
        t(context, i, atbVar, p31Var, (tL_error == null || (r10 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR", bool);
    }

    public static void v(TL_stars.StarGift starGift, String str) {
        gl.d3(new cp7(starGift, str, (byte) 16));
    }

    public static void w(android.content.Context r8, int r9, defpackage.atb r10, defpackage.p31 r11, java.lang.Object r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx7.w(android.content.Context, int, atb, p31, java.lang.Object, long):void");
    }

    public static String x(long j) {
        double f = nj.j(j, oj.b).f();
        if (f <= 0.0d) {
            return null;
        }
        ni0.h();
        return ni0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean y(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            if (tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale) {
                return true;
            }
            return false;
        }
        return false;
    }
}
