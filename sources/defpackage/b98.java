package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_payments_buyStarGiftOnchain;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueStats;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public abstract class b98 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static String A(long j) {
        double f = jl.j(j, kl.b).f();
        if (f <= 0.0d) {
            return null;
        }
        yk0.h();
        return yk0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean B(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            if (tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void a(a88 a88Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String y1 = ndb.y1(starGiftAttribute.rarity, numArr);
        l2c l2cVar = a88Var.X1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(y1)) {
            y1 = null;
        }
        l2cVar.f(str, str2, y1, null, numArr[0]);
    }

    public static void b(a88 a88Var, TL_stars.StarGift starGift) {
        a(a88Var, uo6.M0(2131750267, null), (TL_stars.starGiftAttributeModel) zfb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
        a(a88Var, uo6.M0(2131750260, null), (TL_stars.starGiftAttributePattern) zfb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        a(a88Var, uo6.M0(2131750268, null), (TL_stars.starGiftAttributeBackdrop) zfb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
    }

    public static void c(a88 a88Var, long j, int i, z6c z6cVar) {
        l2c l2cVar = a88Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            l2cVar.g(uo6.M0(2131749436, null), TextUtils.concat(l(r(i, j)), " ", a81.b(i(i), null, z6cVar, null)), null, null);
        }
        l2cVar.g(uo6.M0(2131749393, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final z6c z6cVar, final cxc cxcVar, final b61 b61Var, final Runnable runnable, final Runnable runnable2, final s69 s69Var, final cab cabVar) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = yuc.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        TLRPC.InputPeer n1 = i2 != 0 ? cq7.w1(i).n1(j2) : null;
        if (i2 == 0 || n1 != null) {
            final c F = c.F(i);
            if (F.e != null) {
                final long j3 = tL_starGiftUnique.getResellAmount(kl.b).b;
                TLRPC.InputPeer inputPeer = n1;
                long C = F.C();
                if (C < j3 && qd5.c(i)) {
                    cxcVar.a(Boolean.TRUE);
                    r88 r88Var = new r88(cxcVar, C, j3, context, i, z6cVar, tL_starGiftUnique, j, tL_textWithEntities, z, b61Var, runnable, runnable2, s69Var, cabVar);
                    boolean z2 = e41.a;
                    m35 m35Var = new m35(r88Var, (byte) 4);
                    TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
                    tLMethod_payments_getStarsRevenueStats.ton = true;
                    tLMethod_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueStats, new hd5(m35Var, (byte) 0));
                    return;
                } else if (a88.U0(context, i, z6cVar, j3, 2131749475)) {
                    TLMethod_payments_buyStarGiftOnchain tLMethod_payments_buyStarGiftOnchain = new TLMethod_payments_buyStarGiftOnchain();
                    tLMethod_payments_buyStarGiftOnchain.slug = tL_starGiftUnique.slug;
                    tLMethod_payments_buyStarGiftOnchain.expected_amount = j3;
                    tLMethod_payments_buyStarGiftOnchain.peer = inputPeer;
                    tLMethod_payments_buyStarGiftOnchain.message = tL_textWithEntities;
                    tLMethod_payments_buyStarGiftOnchain.show_name = z;
                    final String j4 = j(tL_starGiftUnique);
                    final long j5 = j2;
                    final l88 l88Var = new l88(context, i, tL_starGiftUnique, j3, z6cVar, cxcVar, b61Var, j, tL_textWithEntities, z, runnable, runnable2, s69Var, cabVar);
                    s(context, i, tLMethod_payments_buyStarGiftOnchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), z6cVar, cxcVar, b61Var, new vwc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            int i3;
                            String str;
                            se5 se5Var = (se5) obj;
                            Boolean bool = (Boolean) obj2;
                            boolean booleanValue = bool.booleanValue();
                            long j6 = j3;
                            if (!booleanValue && se5Var.b != j6) {
                                l88Var.run();
                                return;
                            }
                            se5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                            long j7 = se5Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            se5Var.i = tL_starGiftUnique2;
                            Context context2 = context;
                            final int i4 = i;
                            z6c z6cVar2 = z6cVar;
                            a88 a88Var = new a88(context2, i4, tL_starGiftUnique2, z6cVar2);
                            String M0 = uo6.M0(2131749523, null);
                            if (bool.booleanValue()) {
                                i3 = 2131749524;
                            } else {
                                i3 = 2131749525;
                            }
                            String a0 = uo6.a0(null, null, 2131749483, jl.j(j6, kl.b).d());
                            final String str2 = j4;
                            a88Var.c1(cn.W2(uo6.a0(null, null, i3, str2, a0)), M0);
                            String M02 = uo6.M0(2131749396, null);
                            SpannableStringBuilder o = b98.o(j6);
                            l2c l2cVar = a88Var.X1;
                            l2cVar.g(M02, o, null, null);
                            if (j7 > j6) {
                                l2cVar.g(uo6.M0(2131749401, null), b98.l(j7 - j6), null, null);
                            }
                            final long j8 = j5;
                            if (j8 != 0) {
                                l2cVar.g(uo6.M0(2131742462, null), im3.k(i4, j8), null, null);
                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    qh7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str = null;
                                    l2cVar.g(uo6.M0(2131748242, null), s24.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str = null;
                                }
                            } else {
                                str = null;
                                l2cVar.g(uo6.M0(2131749393, null), str2, null, null);
                            }
                            b98.b(a88Var, tL_starGiftUnique2);
                            a88Var.Z0(uo6.M0(2131749526, str));
                            a88Var.o2 = 2131749475;
                            a88Var.a1(se5Var);
                            Runnable runnable3 = runnable;
                            final cab cabVar2 = cabVar;
                            dg dgVar = new dg(runnable3, tL_starGiftUnique2, j8, str2, i4, cabVar2);
                            final s69 s69Var2 = s69Var;
                            final Runnable runnable4 = runnable2;
                            final long j9 = e;
                            a88Var.Y0(dgVar, new cxc() {
                                @Override
                                public final void a(Object obj3) {
                                    boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    String str3 = str2;
                                    cab cabVar3 = cabVar2;
                                    if (!booleanValue2) {
                                        s69 s69Var3 = s69.this;
                                        if (s69Var3 != null) {
                                            s69Var3.run();
                                        }
                                        b98.x(tL_starGiftUnique3, uo6.a0(null, null, 2131749484, str3), cabVar3);
                                        return;
                                    }
                                    runnable4.run();
                                    int i5 = i4;
                                    zfb.v(i5, false).O(tL_starGiftUnique3.slug);
                                    long j10 = j8;
                                    if (j10 != 0) {
                                        zfb.v(i5, false).M(j10);
                                        b98.x(tL_starGiftUnique3, uo6.a0(null, null, 2131749527, str3, im3.r(i5, j10)), cabVar3);
                                        return;
                                    }
                                    zfb.v(i5, false).M(j9);
                                    c F2 = c.F(i5);
                                    String str4 = tL_starGiftUnique3.gift_address;
                                    rd5 rd5Var = F2.C;
                                    cn.r(rd5Var);
                                    F2.z = str4;
                                    F2.A = null;
                                    F2.B = 0;
                                    F2.D().d();
                                    F2.J().h();
                                    F2.O();
                                    int i6 = F2.B;
                                    long[] jArr = c.V;
                                    if (i6 < 7) {
                                        F2.B = i6 + 1;
                                        cn.h3(rd5Var, jArr[i6]);
                                    }
                                    b98.x(tL_starGiftUnique3, uo6.a0(null, null, 2131749528, str3), cabVar3);
                                }
                            }, new o88(context2, i4, z6cVar2, a88Var, bool, (byte) 0));
                            a88Var.show();
                        }
                    }, new a52(l88Var, (byte) 6));
                    return;
                } else {
                    return;
                }
            }
            cxcVar.a(Boolean.TRUE);
            Runnable runnable3 = new Runnable() {
                @Override
                public final void run() {
                    Boolean bool = Boolean.FALSE;
                    cxc cxcVar2 = cxc.this;
                    cxcVar2.a(bool);
                    TL_wallet.WalletState walletState = F.e;
                    b61 b61Var2 = b61Var;
                    if (walletState != null) {
                        b98.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, z6cVar, cxcVar2, b61Var2, runnable, runnable2, s69Var, cabVar);
                    } else if (b61Var2 != null) {
                        b61Var2.Z(null).j();
                    }
                }
            };
            if (F.e != null) {
                runnable3.run();
                return;
            }
            F.w.add(runnable3);
            if (F.D == -1) {
                F.o0();
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final z6c z6cVar, final jab jabVar, final b61 b61Var, final kab kabVar, final lab labVar) {
        int i2;
        final long j2;
        final TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && j >= 0) {
            final long e = yuc.h(i).e();
            if (i2 != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0) {
                inputPeer = cq7.w1(i).n1(j2);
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
                        u(context, z6cVar, uo6.M0(2131749289, null), null);
                        return;
                    }
                }
                final long a2 = tL_starGiftUnique.getResellAmount(kl.a).a();
                final String j3 = j(tL_starGiftUnique);
                t(i, tL_starGiftUnique, inputPeer, tL_textWithEntities, z, 0L, jabVar, new vwc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String str2;
                        String str3;
                        ?? r10;
                        String a0;
                        char c2;
                        String str4;
                        se5 se5Var = (se5) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final Context context2 = context;
                        final int i4 = i;
                        final z6c z6cVar2 = z6cVar;
                        final b61 b61Var2 = b61Var;
                        final long j4 = j2;
                        if (se5Var == null) {
                            b98.y(context2, i4, z6cVar2, b61Var2, tL_error, j4);
                        } else if (!a88.U0(context2, i4, z6cVar2, se5Var.b, 2131749475)) {
                        } else {
                            final long j5 = se5Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            final a88 a88Var = new a88(context2, i4, tL_starGiftUnique2, z6cVar2);
                            long j6 = a2;
                            String H = uo6.H(',', "Stars", (int) j6);
                            String a02 = uo6.a0(null, null, 2131749483, jl.j(j5, kl.b).d());
                            String M0 = uo6.M0(2131749293, null);
                            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                            String str5 = j3;
                            if (i5 != 0) {
                                Object[] objArr = {str5, H, a02, im3.r(i4, j4)};
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = uo6.a0(null, null, 2131749294, objArr);
                            } else {
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = uo6.a0(null, null, 2131749295, str5, str3, str2);
                            }
                            a88Var.c1(cn.W2(a0), M0);
                            String M02 = uo6.M0(2131749396, r10);
                            SpannableStringBuilder j1 = eib.j1(false, "⭐️ ".concat(uo6.E(j6, ',')), 0.8f, r10);
                            l2c l2cVar = a88Var.X1;
                            l2cVar.g(M02, j1, r10, r10);
                            l2cVar.g(uo6.M0(2131749282, r10), b98.o(j5), r10, r10);
                            final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (i5 != 0) {
                                l2cVar.g(uo6.M0(2131742462, r10), im3.k(i4, j4), r10, r10);
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    qh7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str4 = null;
                                    c2 = 0;
                                    l2cVar.g(uo6.M0(2131748242, null), s24.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str4 = null;
                                    c2 = 0;
                                }
                            } else {
                                ?? r12 = r10;
                                c2 = 0;
                                l2cVar.g(uo6.M0(2131749393, r12), str5, r12, r12);
                                str4 = r12;
                            }
                            b98.b(a88Var, tL_starGiftUnique2);
                            Object[] objArr2 = new Object[1];
                            objArr2[c2] = str3;
                            a88Var.b1(uo6.a0(str4, str4, 2131749285, objArr2));
                            Object[] objArr3 = new Object[1];
                            objArr3[c2] = str2;
                            a88Var.Z0(uo6.a0(str4, str4, 2131749283, objArr3));
                            a88Var.o2 = 2131749475;
                            a88Var.a1(se5Var);
                            final TLRPC.InputPeer inputPeer2 = inputPeer;
                            final boolean z2 = z;
                            final long j7 = j;
                            final jab jabVar2 = jabVar;
                            final kab kabVar2 = kabVar;
                            final lab labVar2 = labVar;
                            a88Var.w2 = new cxc() {
                                @Override
                                public final void a(Object obj3) {
                                    long j8 = j5;
                                    a88 a88Var2 = a88Var;
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    Context context3 = context2;
                                    int i6 = i4;
                                    long j9 = j7;
                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                                    boolean z3 = z2;
                                    b98.t(i6, tL_starGiftUnique3, inputPeer2, tL_textWithEntities3, z3, j8, null, new r88(j8, (cxc) obj3, a88Var2, tL_starGiftUnique3, context3, i6, j9, tL_textWithEntities3, z3, z6cVar2, jabVar2, b61Var2, kabVar2, labVar2, j4));
                                }
                            };
                            final long j8 = e;
                            a88Var.Y0(new qg2(i4, tL_starGiftUnique2, j4, j8, kabVar2, str5, (byte) 6), new qt2(i4, tL_starGiftUnique2, str5, labVar2, (byte) 4), new cxc() {
                                @Override
                                public final void a(Object obj3) {
                                    long j9;
                                    String str6 = (String) obj3;
                                    boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                    int i6 = i4;
                                    long j10 = j4;
                                    if (equals) {
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                        b98.q(i6, tL_starGiftUnique3.slug, true);
                                        String str7 = tL_starGiftUnique3.slug;
                                        if (j10 != 0) {
                                            j9 = j10;
                                        } else {
                                            j9 = j8;
                                        }
                                        v28 f = v28.f(i6);
                                        w88 w88Var = new w88(r0, f);
                                        z88 z88Var = new z88(str7, i6, j9, w88Var);
                                        r28[] r28VarArr = {z88Var};
                                        f.a(z88Var, 1);
                                        cn.h3(w88Var, 600000L);
                                    }
                                    b98.y(context2, i6, z6cVar2, a88Var.j(), str6, j10);
                                }
                            });
                            a88Var.show();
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

    public static boolean g(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && !tL_starGiftUnique.resale_ton_only && !p(tL_starGiftUnique) && !tL_starGiftUnique.onchain_sale && !tL_starGiftUnique.fixed_sale && j >= 0) {
            ht htVar = cq7.w1(i).r4;
            if (htVar.y.f && htVar.B0.f && tL_starGiftUnique.getResellAmount(kl.a).a() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int h(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null && (tL_starGiftUnique.flags & 1048576) != 0 && (i = tL_starGiftUnique.fee_bps) >= 0) {
            return i;
        }
        return -1;
    }

    public static String i(int i) {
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

    public static String j(TL_stars.StarGift starGift) {
        StringBuilder sb = new StringBuilder();
        sb.append(starGift.title);
        sb.append(" #");
        return jz6.l(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return uo6.a0(null, null, 2131749483, jl.j(j, kl.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return eib.j1(true, "⭐️ ".concat(jl.j(j, kl.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return uo6.a0(null, null, 2131749483, c.u(j, false));
    }

    public static SpannableStringBuilder o(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        String A = A(j);
        if (A != null) {
            spannableStringBuilder.append((CharSequence) " (~").append((CharSequence) A).append((CharSequence) ")");
        }
        return spannableStringBuilder;
    }

    public static boolean p(TL_stars.StarGift starGift) {
        ArrayList<TL_stars.StarsAmount> arrayList;
        if (B(starGift) && (arrayList = starGift.resell_amount) != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void q(int i, String str, boolean z) {
        HashMap hashMap = a;
        if (z) {
            hashMap.put(i + "_" + str, Long.valueOf(SystemClock.elapsedRealtime()));
            return;
        }
        hashMap.remove(i + "_" + str);
    }

    public static long r(int i, long j) {
        if (j <= 0 || i <= 0) {
            return 0L;
        }
        long j2 = i;
        return (((j % 10000) * j2) / 10000) + ((j / 10000) * j2);
    }

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final z6c z6cVar, final cxc cxcVar, final b61 b61Var, final vwc vwcVar, final a52 a52Var) {
        cxcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc((byte) 0), new vwc() {
            @Override
            public final void a(Object obj, Object obj2) {
                String str;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cxc.this.a(Boolean.FALSE);
                boolean z = starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainFixedSalePayload;
                Context context2 = context;
                int i2 = i;
                z6c z6cVar2 = z6cVar;
                b61 b61Var2 = b61Var;
                se5 se5Var = null;
                try {
                    if (z) {
                        TL_stars.TL_payments_starGiftOnchainFixedSalePayload tL_payments_starGiftOnchainFixedSalePayload = (TL_stars.TL_payments_starGiftOnchainFixedSalePayload) starGiftOnchainSalePayload;
                        ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList = tL_payments_starGiftOnchainFixedSalePayload.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            se5 a2 = se5.a(tL_payments_starGiftOnchainFixedSalePayload.messages);
                            ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList2 = tL_payments_starGiftOnchainFixedSalePayload.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                se5 a3 = se5.a(tL_payments_starGiftOnchainFixedSalePayload.gasless_messages);
                                List list = a3.g;
                                if (list == null) {
                                    list = Collections.singletonList(a3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((se5) it.next()).e != 3) {
                                            break;
                                        }
                                    } else {
                                        se5Var = a3;
                                        break;
                                    }
                                }
                                a2.f = se5Var;
                            }
                            se5Var = a2;
                        }
                    } else if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                        TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                        if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                            se5Var = new se5(tL_payments_starGiftOnchainSalePayload.nft_address, tL_payments_starGiftOnchainSalePayload.amount, tL_payments_starGiftOnchainSalePayload.payload, null, 3);
                        }
                    }
                    if (se5Var == null) {
                        a52 a52Var2 = a52Var;
                        if (a52Var2 != null && tL_error != null && (str = tL_error.text) != null && ((Boolean) a52Var2.a(str)).booleanValue()) {
                            return;
                        }
                        b98.w(context2, i2, z6cVar2, b61Var2, tL_error, bool);
                        return;
                    }
                    List<se5> list2 = se5Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(se5Var);
                    }
                    for (se5 se5Var2 : list2) {
                        if (se5Var2.e != 3) {
                            b98.v(context2, i2, z6cVar2, b61Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    vwcVar.a(se5Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    rk4.g(e, true);
                    b98.v(context2, i2, z6cVar2, b61Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, jab jabVar, vwc vwcVar) {
        TLMethod_payments_buyStarGiftOnchain tLMethod_payments_buyStarGiftOnchain = new TLMethod_payments_buyStarGiftOnchain();
        tLMethod_payments_buyStarGiftOnchain.slug = tL_starGiftUnique.slug;
        tLMethod_payments_buyStarGiftOnchain.expected_amount = j;
        tLMethod_payments_buyStarGiftOnchain.peer = inputPeer;
        tLMethod_payments_buyStarGiftOnchain.message = tL_textWithEntities;
        tLMethod_payments_buyStarGiftOnchain.show_name = z;
        if (jabVar != null) {
            jabVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_payments_buyStarGiftOnchain, new oc((byte) 0), new o(jabVar, vwcVar, tL_starGiftUnique, (byte) 25), 2);
    }

    public static void u(Context context, z6c z6cVar, String str, Boolean bool) {
        int i;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        if (bool == null) {
            i = 2131689472;
        } else if (bool.booleanValue()) {
            i = 2131749490;
        } else {
            i = 2131749491;
        }
        String M0 = uo6.M0(i, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = str;
        y50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public static void v(Context context, int i, z6c z6cVar, b61 b61Var, String str, Boolean bool) {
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
                M0 = uo6.M0(2131749459, null);
                break;
            case 1:
                M0 = uo6.M0(2131749461, null);
                break;
            case 2:
            case 23:
                M0 = uo6.M0(f(bool, 2131749512, 2131749511, 2131749511), null);
                break;
            case 3:
                M0 = uo6.M0(f(bool, 2131749501, 2131749500, 2131749500), null);
                break;
            case 4:
                ht htVar = cq7.w1(i).r4;
                long f = htVar.q.f();
                long f2 = htVar.r.f();
                if (f > 0 && f2 > f) {
                    M0 = uo6.a0(null, null, 2131749502, n(f), n(f2));
                } else {
                    M0 = uo6.M0(2131749503, null);
                }
                z = false;
                break;
            case 5:
                M0 = uo6.M0(f(bool, 2131749497, 2131749496, 2131749496), null);
                break;
            case 6:
            case '\f':
                M0 = uo6.M0(2131742566, null);
                break;
            case 7:
                M0 = uo6.M0(f(bool, 2131749499, 2131749498, 2131749498), null);
                z = false;
                break;
            case '\b':
                M0 = uo6.M0(2131749492, null);
                z = false;
                break;
            case '\t':
                M0 = uo6.M0(2131749487, null);
                break;
            case '\n':
            case '\r':
                M0 = uo6.M0(2131749493, null);
                z = false;
                break;
            case 11:
                M0 = uo6.M0(2131749489, null);
                break;
            case 14:
                M0 = uo6.M0(f(bool, 2131749514, 2131749513, 2131749513), null);
                z = false;
                break;
            case 15:
                M0 = uo6.M0(2131749488, null);
                z = false;
                break;
            case 16:
                M0 = uo6.M0(f(bool, 2131749508, 2131749507, 2131749508), null);
                z = false;
                break;
            case 17:
            case 22:
                return;
            case 18:
                M0 = uo6.M0(f(bool, 2131749510, 2131749509, 2131749509), null);
                z = false;
                break;
            case 19:
                M0 = uo6.M0(2131749506, null);
                break;
            case 20:
                M0 = uo6.M0(f(bool, 2131749495, 2131749494, 2131749494), null);
                z = false;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
                String M02 = uo6.M0(2131749370, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M02;
                efVar.X = uo6.M0(f(bool, 2131749486, 2131749485, 2131749485), null);
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.j(uo6.M0(2131749405, null), new rs7((byte) 13));
                alertDialog$Builder.o();
                return;
            case 24:
                M0 = uo6.M0(f(bool, 2131749505, 2131749504, 2131749504), null);
                z = false;
                break;
            default:
                if (b61Var != null) {
                    b61Var.f0(str, false);
                    return;
                } else {
                    b61.c0(str);
                    return;
                }
        }
        if (z && b61Var != null) {
            b61Var.t(M0, z6cVar).j();
        } else {
            u(context, z6cVar, M0, bool);
        }
    }

    public static void w(Context context, int i, z6c z6cVar, b61 b61Var, TLRPC.TL_error tL_error, Boolean bool) {
        v(context, i, z6cVar, b61Var, (tL_error == null || (r10 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR", bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, cab cabVar) {
        cn.g3(new gn7(cabVar, starGift, str, (byte) 29));
    }

    public static void y(android.content.Context r8, int r9, defpackage.z6c r10, defpackage.b61 r11, java.lang.Object r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b98.y(android.content.Context, int, z6c, b61, java.lang.Object, long):void");
    }

    public static void z(int i, String str, boolean z, qt2 qt2Var) {
        if (TextUtils.isEmpty(str)) {
            if (qt2Var != null) {
                qt2Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        cn.h3(new d51(i, 0, qt2Var, str, z), c[0]);
    }
}
