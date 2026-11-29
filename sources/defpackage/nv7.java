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
public abstract class nv7 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static void a(ru7 ru7Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String A1 = sxa.A1(starGiftAttribute.rarity, numArr);
        hmb hmbVar = ru7Var.Y1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(A1)) {
            A1 = null;
        }
        hmbVar.f(str, str2, A1, null, numArr[0]);
    }

    public static void b(ru7 ru7Var, TL_stars.StarGift starGift) {
        a(ru7Var, nd6.M0(2131750316, null), (TL_stars.starGiftAttributeModel) e0b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
        a(ru7Var, nd6.M0(2131750309, null), (TL_stars.starGiftAttributePattern) e0b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        a(ru7Var, nd6.M0(2131750317, null), (TL_stars.starGiftAttributeBackdrop) e0b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
    }

    public static void c(ru7 ru7Var, long j, int i, wqb wqbVar) {
        hmb hmbVar = ru7Var.Y1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            hmbVar.g(nd6.M0(2131749504, null), TextUtils.concat(j(p(i, j)), " ", z51.b(h(i), null, wqbVar, null)), null, null);
        }
        hmbVar.g(nd6.M0(2131749461, null), j(j - p(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, final TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, final wqb wqbVar, qua quaVar, d41 d41Var, final rua ruaVar, final sua suaVar) {
        final long j2;
        TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            final long e = aec.h(i).e();
            if (j != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i2 != 0) {
                inputPeer = ye7.t1(i).k1(j2);
            } else {
                inputPeer = null;
            }
            if (i2 == 0 || inputPeer != null) {
                final long j3 = tL_starGiftUnique.getResellAmount(pk.b).b;
                long z2 = c.C(i).z();
                if (z2 < j3 && r35.c(i)) {
                    quaVar.a(Boolean.TRUE);
                    lv7 lv7Var = new lv7(quaVar, z2, j3, context, i, wqbVar, tL_starGiftUnique, j, tL_textWithEntities, z, d41Var, ruaVar, suaVar);
                    boolean z3 = f21.a;
                    iv4 iv4Var = new iv4(lv7Var, (byte) 4);
                    TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                    tL_payments_getStarsRevenueStats.ton = true;
                    tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                    ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new zf(iv4Var, (byte) 29));
                } else if (!ru7.Z0(context, i, wqbVar, j3, 2131749543)) {
                } else {
                    TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                    buystargiftonchain.slug = tL_starGiftUnique.slug;
                    buystargiftonchain.expected_amount = j3;
                    buystargiftonchain.peer = inputPeer;
                    buystargiftonchain.message = tL_textWithEntities;
                    buystargiftonchain.show_name = z;
                    final String i3 = i(tL_starGiftUnique);
                    q(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), wqbVar, quaVar, d41Var, new kfc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            int i4;
                            String str;
                            t45 t45Var = (t45) obj;
                            Boolean bool = (Boolean) obj2;
                            boolean booleanValue = bool.booleanValue();
                            long j4 = j3;
                            Context context2 = context;
                            wqb wqbVar2 = wqbVar;
                            if (!booleanValue && t45Var.b != j4) {
                                nv7.s(context2, wqbVar2, nd6.M0(nv7.f(bool, 2131749570, 2131749569, 2131749569), null), bool);
                                return;
                            }
                            t45Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                            long j5 = t45Var.b;
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            t45Var.i = tL_starGiftUnique2;
                            int i5 = i;
                            ru7 ru7Var = new ru7(context2, i5, tL_starGiftUnique2, wqbVar2);
                            String M0 = nd6.M0(2131749588, null);
                            if (bool.booleanValue()) {
                                i4 = 2131749589;
                            } else {
                                i4 = 2131749590;
                            }
                            String a0 = nd6.a0(null, null, 2131749548, ok.j(j4, pk.b).d());
                            String str2 = i3;
                            ru7Var.h1(hm.S2(nd6.a0(null, null, i4, str2, a0)), M0);
                            String M02 = nd6.M0(2131749464, null);
                            SpannableStringBuilder m = nv7.m(j4);
                            hmb hmbVar = ru7Var.Y1;
                            hmbVar.g(M02, m, null, null);
                            if (j5 > j4) {
                                hmbVar.g(nd6.M0(2131749469, null), nv7.j(j5 - j4), null, null);
                            }
                            long j6 = j2;
                            if (j6 != 0) {
                                hmbVar.g(nd6.M0(2131742639, null), fh3.k(i5, j6), null, null);
                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    s67.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str = null;
                                    hmbVar.g(nd6.M0(2131748325, null), uw3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str = null;
                                }
                            } else {
                                str = null;
                                hmbVar.g(nd6.M0(2131749461, null), str2, null, null);
                            }
                            nv7.b(ru7Var, tL_starGiftUnique2);
                            ru7Var.e1(nd6.M0(2131749591, str));
                            ru7Var.p2 = 2131749543;
                            ru7Var.f1(t45Var);
                            ru7Var.d1(new vz(ruaVar, tL_starGiftUnique2, j6, str2, i5), new md2(tL_starGiftUnique2, str2, suaVar, i5, j6, e), new cv7(context2, i5, wqbVar2, ru7Var, bool, (byte) 0));
                            ru7Var.show();
                        }
                    });
                }
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final wqb wqbVar, final qua quaVar, final d41 d41Var, final rua ruaVar, final sua suaVar) {
        int i2;
        final long j2;
        final TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && j >= 0) {
            final long e = aec.h(i).e();
            if (i2 != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0) {
                inputPeer = ye7.t1(i).k1(j2);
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
                        s(context, wqbVar, nd6.M0(2131749357, null), null);
                        return;
                    }
                }
                final long a2 = tL_starGiftUnique.getResellAmount(pk.a).a();
                final String i4 = i(tL_starGiftUnique);
                r(i, tL_starGiftUnique, inputPeer, tL_textWithEntities, z, 0L, quaVar, new kfc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String str2;
                        String str3;
                        ?? r10;
                        String a0;
                        char c2;
                        String str4;
                        t45 t45Var = (t45) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final Context context2 = context;
                        final int i5 = i;
                        final wqb wqbVar2 = wqbVar;
                        d41 d41Var2 = d41Var;
                        final long j3 = j2;
                        if (t45Var == null) {
                            nv7.w(context2, i5, wqbVar2, d41Var2, tL_error, j3);
                        } else if (!ru7.Z0(context2, i5, wqbVar2, t45Var.b, 2131749543)) {
                        } else {
                            long j4 = t45Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            final ru7 ru7Var = new ru7(context2, i5, tL_starGiftUnique2, wqbVar2);
                            long j5 = a2;
                            String H = nd6.H(',', "Stars", (int) j5);
                            String a02 = nd6.a0(null, null, 2131749548, ok.j(j4, pk.b).d());
                            String M0 = nd6.M0(2131749361, null);
                            int i6 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                            String str5 = i4;
                            if (i6 != 0) {
                                Object[] objArr = {str5, H, a02, fh3.r(i5, j3)};
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = nd6.a0(null, null, 2131749362, objArr);
                            } else {
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = nd6.a0(null, null, 2131749363, str5, str3, str2);
                            }
                            ru7Var.h1(hm.S2(a0), M0);
                            String M02 = nd6.M0(2131749464, r10);
                            SpannableStringBuilder b1 = h2b.b1(false, "⭐️ ".concat(nd6.E(j5, ',')), 0.8f, r10);
                            hmb hmbVar = ru7Var.Y1;
                            hmbVar.g(M02, b1, r10, r10);
                            hmbVar.g(nd6.M0(2131749350, r10), nv7.m(j4), r10, r10);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (i6 != 0) {
                                hmbVar.g(nd6.M0(2131742639, r10), fh3.k(i5, j3), r10, r10);
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    s67.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str4 = null;
                                    c2 = 0;
                                    hmbVar.g(nd6.M0(2131748325, null), uw3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str4 = null;
                                    c2 = 0;
                                }
                            } else {
                                ?? r12 = r10;
                                c2 = 0;
                                hmbVar.g(nd6.M0(2131749461, r12), str5, r12, r12);
                                str4 = r12;
                            }
                            nv7.b(ru7Var, tL_starGiftUnique2);
                            Object[] objArr2 = new Object[1];
                            objArr2[c2] = str3;
                            ru7Var.g1(nd6.a0(str4, str4, 2131749353, objArr2));
                            Object[] objArr3 = new Object[1];
                            objArr3[c2] = str2;
                            ru7Var.e1(nd6.a0(str4, str4, 2131749351, objArr3));
                            ru7Var.p2 = 2131749543;
                            ru7Var.f1(t45Var);
                            TLRPC.InputPeer inputPeer2 = inputPeer;
                            boolean z2 = z;
                            long j6 = j;
                            qua quaVar2 = quaVar;
                            rua ruaVar2 = ruaVar;
                            sua suaVar2 = suaVar;
                            ru7Var.w2 = new hv7(i5, tL_starGiftUnique2, inputPeer2, tL_textWithEntities2, z2, j4, ru7Var, context2, j6, wqbVar2, quaVar2, d41Var2, ruaVar2, suaVar2, j3);
                            final long j7 = e;
                            ru7Var.d1(new nd2(i5, tL_starGiftUnique2, j3, j7, ruaVar2, str5, (byte) 6), new fq2(i5, tL_starGiftUnique2, str5, suaVar2), new rfc() {
                                @Override
                                public final void a(Object obj3) {
                                    long j8;
                                    String str6 = (String) obj3;
                                    boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                    int i7 = i5;
                                    long j9 = j3;
                                    if (equals) {
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                        nv7.o(i7, tL_starGiftUnique3.slug, true);
                                        String str7 = tL_starGiftUnique3.slug;
                                        if (j9 != 0) {
                                            j8 = j9;
                                        } else {
                                            j8 = j7;
                                        }
                                        op7 f = op7.f(i7);
                                        fv7 fv7Var = new fv7(r0, f);
                                        jv7 jv7Var = new jv7(str7, i7, j8, fv7Var);
                                        kp7[] kp7VarArr = {jv7Var};
                                        f.a(jv7Var, 1);
                                        hm.d3(fv7Var, 600000L);
                                    }
                                    nv7.w(context2, i7, wqbVar2, ru7Var.j(), str6, j9);
                                }
                            });
                            ru7Var.show();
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
        return ow6.m(starGift.num, ',', sb);
    }

    public static SpannableStringBuilder j(long j) {
        return h2b.b1(true, "⭐️ ".concat(ok.j(j, pk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder k(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String l(long j) {
        return nd6.a0(null, null, 2131749548, c.s(j, false));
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

    public static void q(Context context, int i, TLMethod tLMethod, Boolean bool, wqb wqbVar, rfc rfcVar, d41 d41Var, kfc kfcVar) {
        rfcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new gk4(rfcVar, context, i, wqbVar, d41Var, bool, kfcVar));
    }

    public static void r(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, qua quaVar, kfc kfcVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (quaVar != null) {
            quaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new lc((byte) 0), new p(quaVar, kfcVar, tL_starGiftUnique, (byte) 23), 2);
    }

    public static void s(Context context, wqb wqbVar, String str, Boolean bool) {
        int i;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        if (bool == null) {
            i = 2131689472;
        } else if (bool.booleanValue()) {
            i = 2131749555;
        } else {
            i = 2131749556;
        }
        String M0 = nd6.M0(i, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = str;
        b10.u(null, 2131747526, alertDialog$Builder, null);
    }

    public static void t(Context context, int i, wqb wqbVar, d41 d41Var, String str, Boolean bool) {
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
                M0 = nd6.M0(2131749527, null);
                break;
            case 1:
                M0 = nd6.M0(2131749529, null);
                break;
            case 2:
            case 23:
                M0 = nd6.M0(f(bool, 2131749577, 2131749576, 2131749576), null);
                break;
            case 3:
                M0 = nd6.M0(f(bool, 2131749566, 2131749565, 2131749565), null);
                break;
            case 4:
                gs gsVar = ye7.t1(i).m4;
                long f = gsVar.q.f();
                long f2 = gsVar.r.f();
                if (f > 0 && f2 > f) {
                    M0 = nd6.a0(null, null, 2131749567, l(f), l(f2));
                } else {
                    M0 = nd6.M0(2131749568, null);
                }
                z = false;
                break;
            case 5:
                M0 = nd6.M0(f(bool, 2131749562, 2131749561, 2131749561), null);
                break;
            case 6:
            case '\f':
                M0 = nd6.M0(2131742742, null);
                break;
            case 7:
                M0 = nd6.M0(f(bool, 2131749564, 2131749563, 2131749563), null);
                z = false;
                break;
            case '\b':
                M0 = nd6.M0(2131749557, null);
                z = false;
                break;
            case '\t':
                M0 = nd6.M0(2131749552, null);
                break;
            case '\n':
            case '\r':
                M0 = nd6.M0(2131749558, null);
                z = false;
                break;
            case 11:
                M0 = nd6.M0(2131749554, null);
                break;
            case 14:
                M0 = nd6.M0(f(bool, 2131749579, 2131749578, 2131749578), null);
                z = false;
                break;
            case 15:
                M0 = nd6.M0(2131749553, null);
                z = false;
                break;
            case 16:
                M0 = nd6.M0(f(bool, 2131749573, 2131749572, 2131749573), null);
                z = false;
                break;
            case 17:
            case 22:
                return;
            case 18:
                M0 = nd6.M0(f(bool, 2131749575, 2131749574, 2131749574), null);
                z = false;
                break;
            case 19:
                M0 = nd6.M0(2131749571, null);
                break;
            case 20:
                M0 = nd6.M0(f(bool, 2131749560, 2131749559, 2131749559), null);
                z = false;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
                String M02 = nd6.M0(2131749438, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M02;
                ieVar.U = nd6.M0(f(bool, 2131749551, 2131749550, 2131749550), null);
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.j(nd6.M0(2131749473, null), new c17((byte) 28));
                alertDialog$Builder.o();
                return;
            case 24:
                M0 = nd6.M0(f(bool, 2131749570, 2131749569, 2131749569), null);
                z = false;
                break;
            default:
                if (d41Var != null) {
                    d41Var.f0(str, false);
                    return;
                } else {
                    d41.c0(str);
                    return;
                }
        }
        if (z && d41Var != null) {
            d41Var.t(M0, wqbVar).j();
        } else {
            s(context, wqbVar, M0, bool);
        }
    }

    public static void u(Context context, int i, wqb wqbVar, d41 d41Var, TLRPC.TL_error tL_error, Boolean bool) {
        t(context, i, wqbVar, d41Var, (tL_error == null || (r10 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR", bool);
    }

    public static void v(TL_stars.StarGift starGift, String str) {
        hm.c3(new vn7(starGift, str, (byte) 12));
    }

    public static void w(android.content.Context r8, int r9, defpackage.wqb r10, defpackage.d41 r11, java.lang.Object r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv7.w(android.content.Context, int, wqb, d41, java.lang.Object, long):void");
    }

    public static String x(long j) {
        double f = ok.j(j, pk.b).f();
        if (f <= 0.0d) {
            return null;
        }
        dj0.h();
        return dj0.f("USD", 2, (long) (f * 100.0d), false);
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
