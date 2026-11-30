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
public abstract class ev7 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static void a(hu7 hu7Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String A1 = kxa.A1(starGiftAttribute.rarity, numArr);
        xlb xlbVar = hu7Var.Y1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(A1)) {
            A1 = null;
        }
        xlbVar.f(str, str2, A1, null, numArr[0]);
    }

    public static void b(hu7 hu7Var, TL_stars.StarGift starGift) {
        a(hu7Var, sc6.M0(2131750340, null), (TL_stars.starGiftAttributeModel) wza.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
        a(hu7Var, sc6.M0(2131750333, null), (TL_stars.starGiftAttributePattern) wza.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        a(hu7Var, sc6.M0(2131750341, null), (TL_stars.starGiftAttributeBackdrop) wza.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
    }

    public static void c(hu7 hu7Var, long j, int i, kqb kqbVar) {
        xlb xlbVar = hu7Var.Y1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            xlbVar.g(sc6.M0(2131749528, null), TextUtils.concat(j(p(i, j)), " ", a51.b(h(i), null, kqbVar, null)), null, null);
        }
        xlbVar.g(sc6.M0(2131749485, null), j(j - p(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, final TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, final kqb kqbVar, hua huaVar, e31 e31Var, final iua iuaVar, final jua juaVar) {
        final long j2;
        TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            final long e = pdc.h(i).e();
            if (j != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i2 != 0) {
                inputPeer = ce7.s1(i).j1(j2);
            } else {
                inputPeer = null;
            }
            if (i2 == 0 || inputPeer != null) {
                final long j3 = tL_starGiftUnique.getResellAmount(oj.b).b;
                long z2 = c.C(i).z();
                if (z2 < j3 && w25.c(i)) {
                    huaVar.a(Boolean.TRUE);
                    cv7 cv7Var = new cv7(huaVar, z2, j3, context, i, kqbVar, tL_starGiftUnique, j, tL_textWithEntities, z, e31Var, iuaVar, juaVar);
                    boolean z3 = g11.a;
                    vu4 vu4Var = new vu4(cv7Var, (byte) 4);
                    TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                    tL_payments_getStarsRevenueStats.ton = true;
                    tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                    ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new xe(vu4Var, (byte) 29));
                } else if (!hu7.Z0(context, i, kqbVar, j3, 2131749567)) {
                } else {
                    TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                    buystargiftonchain.slug = tL_starGiftUnique.slug;
                    buystargiftonchain.expected_amount = j3;
                    buystargiftonchain.peer = inputPeer;
                    buystargiftonchain.message = tL_textWithEntities;
                    buystargiftonchain.show_name = z;
                    final String i3 = i(tL_starGiftUnique);
                    q(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), kqbVar, huaVar, e31Var, new zec() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            int i4;
                            String str;
                            x35 x35Var = (x35) obj;
                            Boolean bool = (Boolean) obj2;
                            boolean booleanValue = bool.booleanValue();
                            long j4 = j3;
                            Context context2 = context;
                            kqb kqbVar2 = kqbVar;
                            if (!booleanValue && x35Var.b != j4) {
                                ev7.s(context2, kqbVar2, sc6.M0(ev7.f(bool, 2131749594, 2131749593, 2131749593), null), bool);
                                return;
                            }
                            x35Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                            long j5 = x35Var.b;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            x35Var.i = tL_starGiftUnique2;
                            int i5 = i;
                            hu7 hu7Var = new hu7(context2, i5, tL_starGiftUnique2, kqbVar2);
                            String M0 = sc6.M0(2131749612, null);
                            if (bool.booleanValue()) {
                                i4 = 2131749613;
                            } else {
                                i4 = 2131749614;
                            }
                            String a0 = sc6.a0(null, null, 2131749572, nj.j(j4, oj.b).d());
                            String str2 = i3;
                            hu7Var.h1(gl.T2(sc6.a0(null, null, i4, str2, a0)), M0);
                            String M02 = sc6.M0(2131749488, null);
                            SpannableStringBuilder m = ev7.m(j4);
                            xlb xlbVar = hu7Var.Y1;
                            xlbVar.g(M02, m, null, null);
                            if (j5 > j4) {
                                xlbVar.g(sc6.M0(2131749493, null), ev7.j(j5 - j4), null, null);
                            }
                            long j6 = j2;
                            if (j6 != 0) {
                                xlbVar.g(sc6.M0(2131742663, null), fg3.k(i5, j6), null, null);
                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    y57.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str = null;
                                    xlbVar.g(sc6.M0(2131748349, null), yv3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str = null;
                                }
                            } else {
                                str = null;
                                xlbVar.g(sc6.M0(2131749485, null), str2, null, null);
                            }
                            ev7.b(hu7Var, tL_starGiftUnique2);
                            hu7Var.e1(sc6.M0(2131749615, str));
                            hu7Var.p2 = 2131749567;
                            hu7Var.f1(x35Var);
                            hu7Var.d1(new vy(iuaVar, tL_starGiftUnique2, j6, str2, i5), new pc2(tL_starGiftUnique2, str2, juaVar, i5, j6, e), new su7(context2, i5, kqbVar2, hu7Var, bool, (byte) 0));
                            hu7Var.show();
                        }
                    });
                }
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final kqb kqbVar, final hua huaVar, final e31 e31Var, final iua iuaVar, final jua juaVar) {
        int i2;
        final long j2;
        final TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && j >= 0) {
            final long e = pdc.h(i).e();
            if (i2 != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0) {
                inputPeer = ce7.s1(i).j1(j2);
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
                        s(context, kqbVar, sc6.M0(2131749381, null), null);
                        return;
                    }
                }
                final long a2 = tL_starGiftUnique.getResellAmount(oj.a).a();
                final String i4 = i(tL_starGiftUnique);
                r(i, tL_starGiftUnique, inputPeer, tL_textWithEntities, z, 0L, huaVar, new zec() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String str2;
                        String str3;
                        ?? r10;
                        String a0;
                        char c2;
                        String str4;
                        x35 x35Var = (x35) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final Context context2 = context;
                        final int i5 = i;
                        final kqb kqbVar2 = kqbVar;
                        e31 e31Var2 = e31Var;
                        final long j3 = j2;
                        if (x35Var == null) {
                            ev7.w(context2, i5, kqbVar2, e31Var2, tL_error, j3);
                        } else if (!hu7.Z0(context2, i5, kqbVar2, x35Var.b, 2131749567)) {
                        } else {
                            long j4 = x35Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            final hu7 hu7Var = new hu7(context2, i5, tL_starGiftUnique2, kqbVar2);
                            long j5 = a2;
                            String H = sc6.H(',', "Stars", (int) j5);
                            String a02 = sc6.a0(null, null, 2131749572, nj.j(j4, oj.b).d());
                            String M0 = sc6.M0(2131749385, null);
                            int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                            String str5 = i4;
                            if (i6 != 0) {
                                Object[] objArr = {str5, H, a02, fg3.r(i5, j3)};
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = sc6.a0(null, null, 2131749386, objArr);
                            } else {
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = sc6.a0(null, null, 2131749387, str5, str3, str2);
                            }
                            hu7Var.h1(gl.T2(a0), M0);
                            String M02 = sc6.M0(2131749488, r10);
                            SpannableStringBuilder a1 = b2b.a1(false, "⭐️ ".concat(sc6.E(j5, ',')), 0.8f, r10);
                            xlb xlbVar = hu7Var.Y1;
                            xlbVar.g(M02, a1, r10, r10);
                            xlbVar.g(sc6.M0(2131749374, r10), ev7.m(j4), r10, r10);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (i6 != 0) {
                                xlbVar.g(sc6.M0(2131742663, r10), fg3.k(i5, j3), r10, r10);
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    y57.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str4 = null;
                                    c2 = 0;
                                    xlbVar.g(sc6.M0(2131748349, null), yv3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str4 = null;
                                    c2 = 0;
                                }
                            } else {
                                ?? r12 = r10;
                                c2 = 0;
                                xlbVar.g(sc6.M0(2131749485, r12), str5, r12, r12);
                                str4 = r12;
                            }
                            ev7.b(hu7Var, tL_starGiftUnique2);
                            Object[] objArr2 = new Object[1];
                            objArr2[c2] = str3;
                            hu7Var.g1(sc6.a0(str4, str4, 2131749377, objArr2));
                            Object[] objArr3 = new Object[1];
                            objArr3[c2] = str2;
                            hu7Var.e1(sc6.a0(str4, str4, 2131749375, objArr3));
                            hu7Var.p2 = 2131749567;
                            hu7Var.f1(x35Var);
                            TLRPC.InputPeer inputPeer2 = inputPeer;
                            boolean z2 = z;
                            long j6 = j;
                            hua huaVar2 = huaVar;
                            iua iuaVar2 = iuaVar;
                            jua juaVar2 = juaVar;
                            hu7Var.w2 = new yu7(i5, tL_starGiftUnique2, inputPeer2, tL_textWithEntities2, z2, j4, hu7Var, context2, j6, kqbVar2, huaVar2, e31Var2, iuaVar2, juaVar2, j3);
                            final long j7 = e;
                            hu7Var.d1(new qc2(i5, tL_starGiftUnique2, j3, j7, iuaVar2, str5, (byte) 6), new ip2(i5, tL_starGiftUnique2, str5, juaVar2), new gfc() {
                                @Override
                                public final void a(Object obj3) {
                                    long j8;
                                    String str6 = (String) obj3;
                                    boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                    int i7 = i5;
                                    long j9 = j3;
                                    if (equals) {
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                        ev7.o(i7, tL_starGiftUnique3.slug, true);
                                        String str7 = tL_starGiftUnique3.slug;
                                        if (j9 != 0) {
                                            j8 = j9;
                                        } else {
                                            j8 = j7;
                                        }
                                        ep7 f = ep7.f(i7);
                                        wu7 wu7Var = new wu7(r0, f);
                                        av7 av7Var = new av7(str7, i7, j8, wu7Var);
                                        ap7[] ap7VarArr = {av7Var};
                                        f.a(av7Var, 1);
                                        gl.e3(wu7Var, 600000L);
                                    }
                                    ev7.w(context2, i7, kqbVar2, hu7Var.j(), str6, j9);
                                }
                            });
                            hu7Var.show();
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
        return uv6.m(starGift.num, ',', sb);
    }

    public static SpannableStringBuilder j(long j) {
        return b2b.a1(true, "⭐️ ".concat(nj.j(j, oj.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder k(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String l(long j) {
        return sc6.a0(null, null, 2131749572, c.s(j, false));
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

    public static void q(Context context, int i, TLMethod tLMethod, Boolean bool, kqb kqbVar, gfc gfcVar, e31 e31Var, zec zecVar) {
        gfcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new hc((byte) 0), new yj4(gfcVar, context, i, kqbVar, e31Var, bool, zecVar));
    }

    public static void r(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, hua huaVar, zec zecVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (huaVar != null) {
            huaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new hc((byte) 0), new p(huaVar, zecVar, tL_starGiftUnique, (byte) 24), 2);
    }

    public static void s(Context context, kqb kqbVar, String str, Boolean bool) {
        int i;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        if (bool == null) {
            i = 2131689472;
        } else if (bool.booleanValue()) {
            i = 2131749579;
        } else {
            i = 2131749580;
        }
        String M0 = sc6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = str;
        b00.u(null, 2131747550, alertDialog$Builder, null);
    }

    public static void t(Context context, int i, kqb kqbVar, e31 e31Var, String str, Boolean bool) {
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
                M0 = sc6.M0(2131749551, null);
                break;
            case 1:
                M0 = sc6.M0(2131749553, null);
                break;
            case 2:
            case 23:
                M0 = sc6.M0(f(bool, 2131749601, 2131749600, 2131749600), null);
                break;
            case 3:
                M0 = sc6.M0(f(bool, 2131749590, 2131749589, 2131749589), null);
                break;
            case 4:
                gr grVar = ce7.s1(i).l4;
                long f = grVar.q.f();
                long f2 = grVar.r.f();
                if (f > 0 && f2 > f) {
                    M0 = sc6.a0(null, null, 2131749591, l(f), l(f2));
                } else {
                    M0 = sc6.M0(2131749592, null);
                }
                z = false;
                break;
            case 5:
                M0 = sc6.M0(f(bool, 2131749586, 2131749585, 2131749585), null);
                break;
            case 6:
            case '\f':
                M0 = sc6.M0(2131742766, null);
                break;
            case 7:
                M0 = sc6.M0(f(bool, 2131749588, 2131749587, 2131749587), null);
                z = false;
                break;
            case '\b':
                M0 = sc6.M0(2131749581, null);
                z = false;
                break;
            case '\t':
                M0 = sc6.M0(2131749576, null);
                break;
            case '\n':
            case '\r':
                M0 = sc6.M0(2131749582, null);
                z = false;
                break;
            case 11:
                M0 = sc6.M0(2131749578, null);
                break;
            case 14:
                M0 = sc6.M0(f(bool, 2131749603, 2131749602, 2131749602), null);
                z = false;
                break;
            case 15:
                M0 = sc6.M0(2131749577, null);
                z = false;
                break;
            case 16:
                M0 = sc6.M0(f(bool, 2131749597, 2131749596, 2131749597), null);
                z = false;
                break;
            case 17:
            case 22:
                return;
            case 18:
                M0 = sc6.M0(f(bool, 2131749599, 2131749598, 2131749598), null);
                z = false;
                break;
            case 19:
                M0 = sc6.M0(2131749595, null);
                break;
            case 20:
                M0 = sc6.M0(f(bool, 2131749584, 2131749583, 2131749583), null);
                z = false;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                String M02 = sc6.M0(2131749462, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M02;
                hdVar.U = sc6.M0(f(bool, 2131749575, 2131749574, 2131749574), null);
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.j(sc6.M0(2131749497, null), new l07((byte) 23));
                alertDialog$Builder.o();
                return;
            case 24:
                M0 = sc6.M0(f(bool, 2131749594, 2131749593, 2131749593), null);
                z = false;
                break;
            default:
                if (e31Var != null) {
                    e31Var.f0(str, false);
                    return;
                } else {
                    e31.c0(str);
                    return;
                }
        }
        if (z && e31Var != null) {
            e31Var.t(M0, kqbVar).j();
        } else {
            s(context, kqbVar, M0, bool);
        }
    }

    public static void u(Context context, int i, kqb kqbVar, e31 e31Var, TLRPC.TL_error tL_error, Boolean bool) {
        t(context, i, kqbVar, e31Var, (tL_error == null || (r10 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR", bool);
    }

    public static void v(TL_stars.StarGift starGift, String str) {
        gl.d3(new an7(starGift, str, (byte) 15));
    }

    public static void w(android.content.Context r8, int r9, defpackage.kqb r10, defpackage.e31 r11, java.lang.Object r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ev7.w(android.content.Context, int, kqb, e31, java.lang.Object, long):void");
    }

    public static String x(long j) {
        double f = nj.j(j, oj.b).f();
        if (f <= 0.0d) {
            return null;
        }
        di0.h();
        return di0.f("USD", 2, (long) (f * 100.0d), false);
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
