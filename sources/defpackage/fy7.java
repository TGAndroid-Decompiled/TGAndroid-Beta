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
public abstract class fy7 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static void a(jx7 jx7Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String u1 = p0b.u1(starGiftAttribute.rarity, numArr);
        dpb dpbVar = jx7Var.U1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(u1)) {
            u1 = null;
        }
        dpbVar.f(str, str2, u1, null, numArr[0]);
    }

    public static void b(jx7 jx7Var, TL_stars.StarGift starGift) {
        a(jx7Var, of6.M0(2131750340, null), (TL_stars.starGiftAttributeModel) b3b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
        a(jx7Var, of6.M0(2131750333, null), (TL_stars.starGiftAttributePattern) b3b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        a(jx7Var, of6.M0(2131750341, null), (TL_stars.starGiftAttributeBackdrop) b3b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
    }

    public static void c(jx7 jx7Var, long j, int i, rtb rtbVar) {
        dpb dpbVar = jx7Var.U1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            dpbVar.g(of6.M0(2131749528, null), TextUtils.concat(j(p(i, j)), " ", x51.b(h(i), null, rtbVar, null)), null, null);
        }
        dpbVar.g(of6.M0(2131749485, null), j(j - p(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, final TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, final rtb rtbVar, mxa mxaVar, b41 b41Var, final nxa nxaVar, final oxa oxaVar) {
        final long j2;
        TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            final long e = xgc.h(i).e();
            if (j != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i2 != 0) {
                inputPeer = yg7.s1(i).j1(j2);
            } else {
                inputPeer = null;
            }
            if (i2 == 0 || inputPeer != null) {
                final long j3 = tL_starGiftUnique.getResellAmount(wj.b).b;
                long A = c.D(i).A();
                if (A < j3 && i55.c(i)) {
                    mxaVar.a(Boolean.TRUE);
                    dy7 dy7Var = new dy7(mxaVar, A, j3, context, i, rtbVar, tL_starGiftUnique, j, tL_textWithEntities, z, b41Var, nxaVar, oxaVar);
                    boolean z2 = d21.a;
                    yw4 yw4Var = new yw4(dy7Var, (byte) 4);
                    TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                    tL_payments_getStarsRevenueStats.ton = true;
                    tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                    ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new ff(yw4Var, (byte) 29));
                } else if (!jx7.T0(context, i, rtbVar, j3, 2131749567)) {
                } else {
                    TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                    buystargiftonchain.slug = tL_starGiftUnique.slug;
                    buystargiftonchain.expected_amount = j3;
                    buystargiftonchain.peer = inputPeer;
                    buystargiftonchain.message = tL_textWithEntities;
                    buystargiftonchain.show_name = z;
                    final String i3 = i(tL_starGiftUnique);
                    q(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), rtbVar, mxaVar, b41Var, new iic() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            int i4;
                            String str;
                            j65 j65Var = (j65) obj;
                            Boolean bool = (Boolean) obj2;
                            boolean booleanValue = bool.booleanValue();
                            long j4 = j3;
                            Context context2 = context;
                            rtb rtbVar2 = rtbVar;
                            if (!booleanValue && j65Var.b != j4) {
                                fy7.s(context2, rtbVar2, of6.M0(fy7.f(bool, 2131749594, 2131749593, 2131749593), null), bool);
                                return;
                            }
                            j65Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                            long j5 = j65Var.b;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            j65Var.i = tL_starGiftUnique2;
                            int i5 = i;
                            jx7 jx7Var = new jx7(context2, i5, tL_starGiftUnique2, rtbVar2);
                            String M0 = of6.M0(2131749612, null);
                            if (bool.booleanValue()) {
                                i4 = 2131749613;
                            } else {
                                i4 = 2131749614;
                            }
                            String a0 = of6.a0(null, null, 2131749572, vj.j(j4, wj.b).d());
                            String str2 = i3;
                            jx7Var.b1(ol.T2(of6.a0(null, null, i4, str2, a0)), M0);
                            String M02 = of6.M0(2131749488, null);
                            SpannableStringBuilder m = fy7.m(j4);
                            dpb dpbVar = jx7Var.U1;
                            dpbVar.g(M02, m, null, null);
                            if (j5 > j4) {
                                dpbVar.g(of6.M0(2131749493, null), fy7.j(j5 - j4), null, null);
                            }
                            long j6 = j2;
                            if (j6 != 0) {
                                dpbVar.g(of6.M0(2131742657, null), uh3.k(i5, j6), null, null);
                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    s87.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str = null;
                                    dpbVar.g(of6.M0(2131748346, null), sx3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str = null;
                                }
                            } else {
                                str = null;
                                dpbVar.g(of6.M0(2131749485, null), str2, null, null);
                            }
                            fy7.b(jx7Var, tL_starGiftUnique2);
                            jx7Var.Y0(of6.M0(2131749615, str));
                            jx7Var.l2 = 2131749567;
                            jx7Var.Z0(j65Var);
                            jx7Var.X0(new uz(nxaVar, tL_starGiftUnique2, j6, str2, i5), new wd2(tL_starGiftUnique2, str2, oxaVar, i5, j6, e), new ux7(context2, i5, rtbVar2, jx7Var, bool, (byte) 0));
                            jx7Var.show();
                        }
                    });
                }
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final rtb rtbVar, final mxa mxaVar, final b41 b41Var, final nxa nxaVar, final oxa oxaVar) {
        int i2;
        final long j2;
        final TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && j >= 0) {
            final long e = xgc.h(i).e();
            if (i2 != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0) {
                inputPeer = yg7.s1(i).j1(j2);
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
                        s(context, rtbVar, of6.M0(2131749381, null), null);
                        return;
                    }
                }
                final long a2 = tL_starGiftUnique.getResellAmount(wj.a).a();
                final String i4 = i(tL_starGiftUnique);
                r(i, tL_starGiftUnique, inputPeer, tL_textWithEntities, z, 0L, mxaVar, new iic() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String str2;
                        String str3;
                        ?? r10;
                        String a0;
                        char c2;
                        String str4;
                        j65 j65Var = (j65) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final Context context2 = context;
                        final int i5 = i;
                        final rtb rtbVar2 = rtbVar;
                        b41 b41Var2 = b41Var;
                        final long j3 = j2;
                        if (j65Var == null) {
                            fy7.w(context2, i5, rtbVar2, b41Var2, tL_error, j3);
                        } else if (!jx7.T0(context2, i5, rtbVar2, j65Var.b, 2131749567)) {
                        } else {
                            long j4 = j65Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            final jx7 jx7Var = new jx7(context2, i5, tL_starGiftUnique2, rtbVar2);
                            long j5 = a2;
                            String H = of6.H(',', "Stars", (int) j5);
                            String a02 = of6.a0(null, null, 2131749572, vj.j(j4, wj.b).d());
                            String M0 = of6.M0(2131749385, null);
                            int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                            String str5 = i4;
                            if (i6 != 0) {
                                Object[] objArr = {str5, H, a02, uh3.r(i5, j3)};
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = of6.a0(null, null, 2131749386, objArr);
                            } else {
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = of6.a0(null, null, 2131749387, str5, str3, str2);
                            }
                            jx7Var.b1(ol.T2(a0), M0);
                            String M02 = of6.M0(2131749488, r10);
                            SpannableStringBuilder b1 = e5b.b1(false, "⭐️ ".concat(of6.E(j5, ',')), 0.8f, r10);
                            dpb dpbVar = jx7Var.U1;
                            dpbVar.g(M02, b1, r10, r10);
                            dpbVar.g(of6.M0(2131749374, r10), fy7.m(j4), r10, r10);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (i6 != 0) {
                                dpbVar.g(of6.M0(2131742657, r10), uh3.k(i5, j3), r10, r10);
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    s87.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str4 = null;
                                    c2 = 0;
                                    dpbVar.g(of6.M0(2131748346, null), sx3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str4 = null;
                                    c2 = 0;
                                }
                            } else {
                                ?? r12 = r10;
                                c2 = 0;
                                dpbVar.g(of6.M0(2131749485, r12), str5, r12, r12);
                                str4 = r12;
                            }
                            fy7.b(jx7Var, tL_starGiftUnique2);
                            Object[] objArr2 = new Object[1];
                            objArr2[c2] = str3;
                            jx7Var.a1(of6.a0(str4, str4, 2131749377, objArr2));
                            Object[] objArr3 = new Object[1];
                            objArr3[c2] = str2;
                            jx7Var.Y0(of6.a0(str4, str4, 2131749375, objArr3));
                            jx7Var.l2 = 2131749567;
                            jx7Var.Z0(j65Var);
                            TLRPC.InputPeer inputPeer2 = inputPeer;
                            boolean z2 = z;
                            long j6 = j;
                            mxa mxaVar2 = mxaVar;
                            nxa nxaVar2 = nxaVar;
                            oxa oxaVar2 = oxaVar;
                            jx7Var.s2 = new zx7(i5, tL_starGiftUnique2, inputPeer2, tL_textWithEntities2, z2, j4, jx7Var, context2, j6, rtbVar2, mxaVar2, b41Var2, nxaVar2, oxaVar2, j3);
                            final long j7 = e;
                            jx7Var.X0(new xd2(i5, tL_starGiftUnique2, j3, j7, nxaVar2, str5, (byte) 6), new pq2(i5, tL_starGiftUnique2, str5, oxaVar2), new pic() {
                                @Override
                                public final void a(Object obj3) {
                                    long j8;
                                    String str6 = (String) obj3;
                                    boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                    int i7 = i5;
                                    long j9 = j3;
                                    if (equals) {
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                        fy7.o(i7, tL_starGiftUnique3.slug, true);
                                        String str7 = tL_starGiftUnique3.slug;
                                        if (j9 != 0) {
                                            j8 = j9;
                                        } else {
                                            j8 = j7;
                                        }
                                        ds7 f = ds7.f(i7);
                                        xx7 xx7Var = new xx7(r0, f);
                                        by7 by7Var = new by7(str7, i7, j8, xx7Var);
                                        zr7[] zr7VarArr = {by7Var};
                                        f.a(by7Var, 1);
                                        ol.e3(xx7Var, 600000L);
                                    }
                                    fy7.w(context2, i7, rtbVar2, jx7Var.j(), str6, j9);
                                }
                            });
                            jx7Var.show();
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
        return my6.m(starGift.num, ',', sb);
    }

    public static SpannableStringBuilder j(long j) {
        return e5b.b1(true, "⭐️ ".concat(vj.j(j, wj.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder k(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String l(long j) {
        return of6.a0(null, null, 2131749572, c.s(j, false));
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

    public static void q(Context context, int i, TLMethod tLMethod, Boolean bool, rtb rtbVar, pic picVar, b41 b41Var, iic iicVar) {
        picVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new pc((byte) 0), new tl4(picVar, context, i, rtbVar, b41Var, bool, iicVar));
    }

    public static void r(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, mxa mxaVar, iic iicVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (mxaVar != null) {
            mxaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new pc((byte) 0), new p(mxaVar, iicVar, tL_starGiftUnique, (byte) 24), 2);
    }

    public static void s(Context context, rtb rtbVar, String str, Boolean bool) {
        int i;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        if (bool == null) {
            i = 2131689472;
        } else if (bool.booleanValue()) {
            i = 2131749579;
        } else {
            i = 2131749580;
        }
        String M0 = of6.M0(i, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = str;
        z00.u(null, 2131747545, alertDialog$Builder, null);
    }

    public static void t(Context context, int i, rtb rtbVar, b41 b41Var, String str, Boolean bool) {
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
                M0 = of6.M0(2131749551, null);
                break;
            case 1:
                M0 = of6.M0(2131749553, null);
                break;
            case 2:
            case 23:
                M0 = of6.M0(f(bool, 2131749601, 2131749600, 2131749600), null);
                break;
            case 3:
                M0 = of6.M0(f(bool, 2131749590, 2131749589, 2131749589), null);
                break;
            case 4:
                sr srVar = yg7.s1(i).l4;
                long f = srVar.q.f();
                long f2 = srVar.r.f();
                if (f > 0 && f2 > f) {
                    M0 = of6.a0(null, null, 2131749591, l(f), l(f2));
                } else {
                    M0 = of6.M0(2131749592, null);
                }
                z = false;
                break;
            case 5:
                M0 = of6.M0(f(bool, 2131749586, 2131749585, 2131749585), null);
                break;
            case 6:
            case '\f':
                M0 = of6.M0(2131742760, null);
                break;
            case 7:
                M0 = of6.M0(f(bool, 2131749588, 2131749587, 2131749587), null);
                z = false;
                break;
            case '\b':
                M0 = of6.M0(2131749581, null);
                z = false;
                break;
            case '\t':
                M0 = of6.M0(2131749576, null);
                break;
            case '\n':
            case '\r':
                M0 = of6.M0(2131749582, null);
                z = false;
                break;
            case 11:
                M0 = of6.M0(2131749578, null);
                break;
            case 14:
                M0 = of6.M0(f(bool, 2131749603, 2131749602, 2131749602), null);
                z = false;
                break;
            case 15:
                M0 = of6.M0(2131749577, null);
                z = false;
                break;
            case 16:
                M0 = of6.M0(f(bool, 2131749597, 2131749596, 2131749597), null);
                z = false;
                break;
            case 17:
            case 22:
                return;
            case 18:
                M0 = of6.M0(f(bool, 2131749599, 2131749598, 2131749598), null);
                z = false;
                break;
            case 19:
                M0 = of6.M0(2131749595, null);
                break;
            case 20:
                M0 = of6.M0(f(bool, 2131749584, 2131749583, 2131749583), null);
                z = false;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
                String M02 = of6.M0(2131749462, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M02;
                pdVar.U = of6.M0(f(bool, 2131749575, 2131749574, 2131749574), null);
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.j(of6.M0(2131749497, null), new qt7((byte) 2));
                alertDialog$Builder.o();
                return;
            case 24:
                M0 = of6.M0(f(bool, 2131749594, 2131749593, 2131749593), null);
                z = false;
                break;
            default:
                if (b41Var != null) {
                    b41Var.f0(str, false);
                    return;
                } else {
                    b41.c0(str);
                    return;
                }
        }
        if (z && b41Var != null) {
            b41Var.t(M0, rtbVar).j();
        } else {
            s(context, rtbVar, M0, bool);
        }
    }

    public static void u(Context context, int i, rtb rtbVar, b41 b41Var, TLRPC.TL_error tL_error, Boolean bool) {
        t(context, i, rtbVar, b41Var, (tL_error == null || (r10 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR", bool);
    }

    public static void v(TL_stars.StarGift starGift, String str) {
        ol.d3(new rp7(starGift, str, (byte) 16));
    }

    public static void w(android.content.Context r8, int r9, defpackage.rtb r10, defpackage.b41 r11, java.lang.Object r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy7.w(android.content.Context, int, rtb, b41, java.lang.Object, long):void");
    }

    public static String x(long j) {
        double f = vj.j(j, wj.b).f();
        if (f <= 0.0d) {
            return null;
        }
        aj0.h();
        return aj0.f("USD", 2, (long) (f * 100.0d), false);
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
