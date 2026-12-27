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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public abstract class u98 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static String A(long j) {
        double f = hl.j(j, il.b).f();
        if (f <= 0.0d) {
            return null;
        }
        vk0.h();
        return vk0.f("USD", 2, (long) (f * 100.0d), false);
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

    public static void a(s88 s88Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String y1 = geb.y1(starGiftAttribute.rarity, numArr);
        wmd wmdVar = s88Var.X1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(y1)) {
            y1 = null;
        }
        wmdVar.f(str, str2, y1, null, numArr[0]);
    }

    public static void b(s88 s88Var, TL_stars.StarGift starGift) {
        a(s88Var, qo6.M0(2131750267, null), (TL_stars.starGiftAttributeModel) sgb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
        a(s88Var, qo6.M0(2131750260, null), (TL_stars.starGiftAttributePattern) sgb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        a(s88Var, qo6.M0(2131750268, null), (TL_stars.starGiftAttributeBackdrop) sgb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
    }

    public static void c(s88 s88Var, long j, int i, krd krdVar) {
        wmd wmdVar = s88Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            wmdVar.g(qo6.M0(2131749436, null), TextUtils.concat(l(r(i, j)), " ", w71.b(i(i), null, krdVar, null)), null, null);
        }
        wmdVar.g(qo6.M0(2131749393, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final krd krdVar, final qhe qheVar, final x51 x51Var, final Runnable runnable, final Runnable runnable2, final d99 d99Var, final uab uabVar) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = mfe.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        TLRPC.InputPeer n1 = i2 != 0 ? kq7.w1(i).n1(j2) : null;
        if (i2 == 0 || n1 != null) {
            final c F = c.F(i);
            if (F.e != null) {
                final long j3 = tL_starGiftUnique.getResellAmount(il.b).b;
                TLRPC.InputPeer inputPeer = n1;
                long C = F.C();
                if (C < j3 && nd5.c(i)) {
                    qheVar.a(Boolean.TRUE);
                    j98 j98Var = new j98(qheVar, C, j3, context, i, krdVar, tL_starGiftUnique, j, tL_textWithEntities, z, x51Var, runnable, runnable2, d99Var, uabVar);
                    boolean z2 = a41.a;
                    j35 j35Var = new j35(j98Var, (byte) 4);
                    ?? tLMethod = new TLMethod();
                    tLMethod.ton = true;
                    tLMethod.peer = new TLRPC.TL_inputPeerSelf();
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ed5(j35Var, (byte) 0));
                    return;
                } else if (s88.U0(context, i, krdVar, j3, 2131749475)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.slug = tL_starGiftUnique.slug;
                    tLMethod2.expected_amount = j3;
                    tLMethod2.peer = inputPeer;
                    tLMethod2.message = tL_textWithEntities;
                    tLMethod2.show_name = z;
                    final String j4 = j(tL_starGiftUnique);
                    final long j5 = j2;
                    final d98 d98Var = new d98(context, i, tL_starGiftUnique, j3, krdVar, qheVar, x51Var, j, tL_textWithEntities, z, runnable, runnable2, d99Var, uabVar);
                    s(context, i, tLMethod2, Boolean.valueOf(tL_starGiftUnique.fixed_sale), krdVar, qheVar, x51Var, new jhe() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            int i3;
                            String str;
                            pe5 pe5Var = (pe5) obj;
                            Boolean bool = (Boolean) obj2;
                            boolean booleanValue = bool.booleanValue();
                            long j6 = j3;
                            if (!booleanValue && pe5Var.b != j6) {
                                d98Var.run();
                                return;
                            }
                            pe5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                            long j7 = pe5Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            pe5Var.i = tL_starGiftUnique2;
                            Context context2 = context;
                            final int i4 = i;
                            krd krdVar2 = krdVar;
                            s88 s88Var = new s88(context2, i4, tL_starGiftUnique2, krdVar2);
                            String M0 = qo6.M0(2131749523, null);
                            if (bool.booleanValue()) {
                                i3 = 2131749524;
                            } else {
                                i3 = 2131749525;
                            }
                            String a0 = qo6.a0(null, null, 2131749483, hl.j(j6, il.b).d());
                            final String str2 = j4;
                            s88Var.c1(an.X2(qo6.a0(null, null, i3, str2, a0)), M0);
                            String M02 = qo6.M0(2131749396, null);
                            SpannableStringBuilder o = u98.o(j6);
                            wmd wmdVar = s88Var.X1;
                            wmdVar.g(M02, o, null, null);
                            if (j7 > j6) {
                                wmdVar.g(qo6.M0(2131749401, null), u98.l(j7 - j6), null, null);
                            }
                            final long j8 = j5;
                            if (j8 != 0) {
                                wmdVar.g(qo6.M0(2131742462, null), dm3.k(i4, j8), null, null);
                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    vh7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str = null;
                                    wmdVar.g(qo6.M0(2131748242, null), p24.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str = null;
                                }
                            } else {
                                str = null;
                                wmdVar.g(qo6.M0(2131749393, null), str2, null, null);
                            }
                            u98.b(s88Var, tL_starGiftUnique2);
                            s88Var.Z0(qo6.M0(2131749526, str));
                            s88Var.o2 = 2131749475;
                            s88Var.a1(pe5Var);
                            Runnable runnable3 = runnable;
                            final uab uabVar2 = uabVar;
                            cg cgVar = new cg(runnable3, tL_starGiftUnique2, j8, str2, i4, uabVar2);
                            final d99 d99Var2 = d99Var;
                            final Runnable runnable4 = runnable2;
                            final long j9 = e;
                            s88Var.Y0(cgVar, new qhe() {
                                @Override
                                public final void a(Object obj3) {
                                    boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    String str3 = str2;
                                    uab uabVar3 = uabVar2;
                                    if (!booleanValue2) {
                                        d99 d99Var3 = d99.this;
                                        if (d99Var3 != null) {
                                            d99Var3.run();
                                        }
                                        u98.x(tL_starGiftUnique3, qo6.a0(null, null, 2131749484, str3), uabVar3);
                                        return;
                                    }
                                    runnable4.run();
                                    int i5 = i4;
                                    sgb.v(i5, false).O(tL_starGiftUnique3.slug);
                                    long j10 = j8;
                                    if (j10 != 0) {
                                        sgb.v(i5, false).M(j10);
                                        u98.x(tL_starGiftUnique3, qo6.a0(null, null, 2131749527, str3, dm3.r(i5, j10)), uabVar3);
                                        return;
                                    }
                                    sgb.v(i5, false).M(j9);
                                    c F2 = c.F(i5);
                                    String str4 = tL_starGiftUnique3.gift_address;
                                    od5 od5Var = F2.C;
                                    an.r(od5Var);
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
                                        an.i3(od5Var, jArr[i6]);
                                    }
                                    u98.x(tL_starGiftUnique3, qo6.a0(null, null, 2131749528, str3), uabVar3);
                                }
                            }, new g98(context2, i4, krdVar2, s88Var, bool, (byte) 0));
                            s88Var.show();
                        }
                    }, new v42(d98Var, (byte) 6));
                    return;
                } else {
                    return;
                }
            }
            qheVar.a(Boolean.TRUE);
            Runnable runnable3 = new Runnable() {
                @Override
                public final void run() {
                    Boolean bool = Boolean.FALSE;
                    qhe qheVar2 = qhe.this;
                    qheVar2.a(bool);
                    TL_wallet.WalletState walletState = F.e;
                    x51 x51Var2 = x51Var;
                    if (walletState != null) {
                        u98.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, krdVar, qheVar2, x51Var2, runnable, runnable2, d99Var, uabVar);
                    } else if (x51Var2 != null) {
                        x51Var2.Z(null).j();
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

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final krd krdVar, final zab zabVar, final x51 x51Var, final abb abbVar, final bbb bbbVar) {
        int i2;
        final long j2;
        final TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && j >= 0) {
            final long e = mfe.h(i).e();
            if (i2 != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0) {
                inputPeer = kq7.w1(i).n1(j2);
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
                        u(context, krdVar, qo6.M0(2131749289, null), null);
                        return;
                    }
                }
                final long a2 = tL_starGiftUnique.getResellAmount(il.a).a();
                final String j3 = j(tL_starGiftUnique);
                t(i, tL_starGiftUnique, inputPeer, tL_textWithEntities, z, 0L, zabVar, new jhe() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String str2;
                        String str3;
                        ?? r10;
                        String a0;
                        char c2;
                        String str4;
                        pe5 pe5Var = (pe5) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final Context context2 = context;
                        final int i4 = i;
                        final krd krdVar2 = krdVar;
                        final x51 x51Var2 = x51Var;
                        final long j4 = j2;
                        if (pe5Var == null) {
                            u98.y(context2, i4, krdVar2, x51Var2, tL_error, j4);
                        } else if (!s88.U0(context2, i4, krdVar2, pe5Var.b, 2131749475)) {
                        } else {
                            final long j5 = pe5Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            final s88 s88Var = new s88(context2, i4, tL_starGiftUnique2, krdVar2);
                            long j6 = a2;
                            String H = qo6.H(',', "Stars", (int) j6);
                            String a02 = qo6.a0(null, null, 2131749483, hl.j(j5, il.b).d());
                            String M0 = qo6.M0(2131749293, null);
                            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                            String str5 = j3;
                            if (i5 != 0) {
                                Object[] objArr = {str5, H, a02, dm3.r(i4, j4)};
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = qo6.a0(null, null, 2131749294, objArr);
                            } else {
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = qo6.a0(null, null, 2131749295, str5, str3, str2);
                            }
                            s88Var.c1(an.X2(a0), M0);
                            String M02 = qo6.M0(2131749396, r10);
                            SpannableStringBuilder j1 = wib.j1(false, "⭐️ ".concat(qo6.E(j6, ',')), 0.8f, r10);
                            wmd wmdVar = s88Var.X1;
                            wmdVar.g(M02, j1, r10, r10);
                            wmdVar.g(qo6.M0(2131749282, r10), u98.o(j5), r10, r10);
                            final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (i5 != 0) {
                                wmdVar.g(qo6.M0(2131742462, r10), dm3.k(i4, j4), r10, r10);
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    vh7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str4 = null;
                                    c2 = 0;
                                    wmdVar.g(qo6.M0(2131748242, null), p24.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str4 = null;
                                    c2 = 0;
                                }
                            } else {
                                ?? r12 = r10;
                                c2 = 0;
                                wmdVar.g(qo6.M0(2131749393, r12), str5, r12, r12);
                                str4 = r12;
                            }
                            u98.b(s88Var, tL_starGiftUnique2);
                            Object[] objArr2 = new Object[1];
                            objArr2[c2] = str3;
                            s88Var.b1(qo6.a0(str4, str4, 2131749285, objArr2));
                            Object[] objArr3 = new Object[1];
                            objArr3[c2] = str2;
                            s88Var.Z0(qo6.a0(str4, str4, 2131749283, objArr3));
                            s88Var.o2 = 2131749475;
                            s88Var.a1(pe5Var);
                            final TLRPC.InputPeer inputPeer2 = inputPeer;
                            final boolean z2 = z;
                            final long j7 = j;
                            final zab zabVar2 = zabVar;
                            final abb abbVar2 = abbVar;
                            final bbb bbbVar2 = bbbVar;
                            s88Var.w2 = new qhe() {
                                @Override
                                public final void a(Object obj3) {
                                    long j8 = j5;
                                    s88 s88Var2 = s88Var;
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    Context context3 = context2;
                                    int i6 = i4;
                                    long j9 = j7;
                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                                    boolean z3 = z2;
                                    u98.t(i6, tL_starGiftUnique3, inputPeer2, tL_textWithEntities3, z3, j8, null, new j98(j8, (qhe) obj3, s88Var2, tL_starGiftUnique3, context3, i6, j9, tL_textWithEntities3, z3, krdVar2, zabVar2, x51Var2, abbVar2, bbbVar2, j4));
                                }
                            };
                            final long j8 = e;
                            s88Var.Y0(new jg2(i4, tL_starGiftUnique2, j4, j8, abbVar2, str5, (byte) 6), new kt2(i4, tL_starGiftUnique2, str5, bbbVar2, (byte) 4), new qhe() {
                                @Override
                                public final void a(Object obj3) {
                                    long j9;
                                    String str6 = (String) obj3;
                                    boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                    int i6 = i4;
                                    long j10 = j4;
                                    if (equals) {
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                        u98.q(i6, tL_starGiftUnique3.slug, true);
                                        String str7 = tL_starGiftUnique3.slug;
                                        if (j10 != 0) {
                                            j9 = j10;
                                        } else {
                                            j9 = j8;
                                        }
                                        e38 f = e38.f(i6);
                                        p98 p98Var = new p98(r0, f);
                                        s98 s98Var = new s98(str7, i6, j9, p98Var);
                                        a38[] a38VarArr = {s98Var};
                                        f.a(s98Var, 1);
                                        an.i3(p98Var, 600000L);
                                    }
                                    u98.y(context2, i6, krdVar2, s88Var.j(), str6, j10);
                                }
                            });
                            s88Var.show();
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
            ft ftVar = kq7.w1(i).r4;
            if (ftVar.y.f && ftVar.D0.f && tL_starGiftUnique.getResellAmount(il.a).a() > 0) {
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
        return qz6.l(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return qo6.a0(null, null, 2131749483, hl.j(j, il.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return wib.j1(true, "⭐️ ".concat(hl.j(j, il.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return qo6.a0(null, null, 2131749483, c.u(j, false));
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final krd krdVar, final qhe qheVar, final x51 x51Var, final jhe jheVar, final v42 v42Var) {
        qheVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc((byte) 0), new jhe() {
            @Override
            public final void a(Object obj, Object obj2) {
                String str;
                uoc uocVar = (uoc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                qhe.this.a(Boolean.FALSE);
                boolean z = uocVar instanceof voc;
                Context context2 = context;
                int i2 = i;
                krd krdVar2 = krdVar;
                x51 x51Var2 = x51Var;
                pe5 pe5Var = null;
                try {
                    if (z) {
                        voc vocVar = (voc) uocVar;
                        ArrayList<toc> arrayList = vocVar.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            pe5 b2 = pe5.b(vocVar.messages);
                            ArrayList<toc> arrayList2 = vocVar.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                pe5 b3 = pe5.b(vocVar.gasless_messages);
                                List list = b3.g;
                                if (list == null) {
                                    list = Collections.singletonList(b3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((pe5) it.next()).e != 3) {
                                            break;
                                        }
                                    } else {
                                        pe5Var = b3;
                                        break;
                                    }
                                }
                                b2.f = pe5Var;
                            }
                            pe5Var = b2;
                        }
                    } else if (uocVar instanceof woc) {
                        woc wocVar = (woc) uocVar;
                        if (!TextUtils.isEmpty(wocVar.nft_address)) {
                            pe5Var = new pe5(wocVar.nft_address, wocVar.amount, wocVar.payload, null, 3);
                        }
                    }
                    if (pe5Var == null) {
                        v42 v42Var2 = v42Var;
                        if (v42Var2 != null && tL_error != null && (str = tL_error.text) != null && ((Boolean) v42Var2.a(str)).booleanValue()) {
                            return;
                        }
                        u98.w(context2, i2, krdVar2, x51Var2, tL_error, bool);
                        return;
                    }
                    List<pe5> list2 = pe5Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(pe5Var);
                    }
                    for (pe5 pe5Var2 : list2) {
                        if (pe5Var2.e != 3) {
                            u98.v(context2, i2, krdVar2, x51Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    jheVar.a(pe5Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    mk4.g(e, true);
                    u98.v(context2, i2, krdVar2, x51Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, zab zabVar, jhe jheVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.slug = tL_starGiftUnique.slug;
        tLMethod.expected_amount = j;
        tLMethod.peer = inputPeer;
        tLMethod.message = tL_textWithEntities;
        tLMethod.show_name = z;
        if (zabVar != null) {
            zabVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc((byte) 0), new o(zabVar, jheVar, tL_starGiftUnique, (byte) 25), 2);
    }

    public static void u(Context context, krd krdVar, String str, Boolean bool) {
        int i;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        if (bool == null) {
            i = 2131689472;
        } else if (bool.booleanValue()) {
            i = 2131749490;
        } else {
            i = 2131749491;
        }
        String M0 = qo6.M0(i, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = str;
        w50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public static void v(Context context, int i, krd krdVar, x51 x51Var, String str, Boolean bool) {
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
                M0 = qo6.M0(2131749459, null);
                break;
            case 1:
                M0 = qo6.M0(2131749461, null);
                break;
            case 2:
            case 23:
                M0 = qo6.M0(f(bool, 2131749512, 2131749511, 2131749511), null);
                break;
            case 3:
                M0 = qo6.M0(f(bool, 2131749501, 2131749500, 2131749500), null);
                break;
            case 4:
                ft ftVar = kq7.w1(i).r4;
                long f = ftVar.q.f();
                long f2 = ftVar.r.f();
                if (f > 0 && f2 > f) {
                    M0 = qo6.a0(null, null, 2131749502, n(f), n(f2));
                } else {
                    M0 = qo6.M0(2131749503, null);
                }
                z = false;
                break;
            case 5:
                M0 = qo6.M0(f(bool, 2131749497, 2131749496, 2131749496), null);
                break;
            case 6:
            case '\f':
                M0 = qo6.M0(2131742566, null);
                break;
            case 7:
                M0 = qo6.M0(f(bool, 2131749499, 2131749498, 2131749498), null);
                z = false;
                break;
            case '\b':
                M0 = qo6.M0(2131749492, null);
                z = false;
                break;
            case '\t':
                M0 = qo6.M0(2131749487, null);
                break;
            case '\n':
            case '\r':
                M0 = qo6.M0(2131749493, null);
                z = false;
                break;
            case 11:
                M0 = qo6.M0(2131749489, null);
                break;
            case 14:
                M0 = qo6.M0(f(bool, 2131749514, 2131749513, 2131749513), null);
                z = false;
                break;
            case 15:
                M0 = qo6.M0(2131749488, null);
                z = false;
                break;
            case 16:
                M0 = qo6.M0(f(bool, 2131749508, 2131749507, 2131749508), null);
                z = false;
                break;
            case 17:
            case 22:
                return;
            case 18:
                M0 = qo6.M0(f(bool, 2131749510, 2131749509, 2131749509), null);
                z = false;
                break;
            case 19:
                M0 = qo6.M0(2131749506, null);
                break;
            case 20:
                M0 = qo6.M0(f(bool, 2131749495, 2131749494, 2131749494), null);
                z = false;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                String M02 = qo6.M0(2131749370, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M02;
                dfVar.X = qo6.M0(f(bool, 2131749486, 2131749485, 2131749485), null);
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.j(qo6.M0(2131749405, null), new bt7((byte) 13));
                alertDialog$Builder.o();
                return;
            case 24:
                M0 = qo6.M0(f(bool, 2131749505, 2131749504, 2131749504), null);
                z = false;
                break;
            default:
                if (x51Var != null) {
                    x51Var.f0(str, false);
                    return;
                } else {
                    x51.c0(str);
                    return;
                }
        }
        if (z && x51Var != null) {
            x51Var.t(M0, krdVar).j();
        } else {
            u(context, krdVar, M0, bool);
        }
    }

    public static void w(Context context, int i, krd krdVar, x51 x51Var, TLRPC.TL_error tL_error, Boolean bool) {
        v(context, i, krdVar, x51Var, (tL_error == null || (r10 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR", bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, uab uabVar) {
        an.h3(new m98(uabVar, starGift, str, (byte) 0));
    }

    public static void y(android.content.Context r8, int r9, defpackage.krd r10, defpackage.x51 r11, java.lang.Object r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u98.y(android.content.Context, int, krd, x51, java.lang.Object, long):void");
    }

    public static void z(int i, String str, boolean z, kt2 kt2Var) {
        if (TextUtils.isEmpty(str)) {
            if (kt2Var != null) {
                kt2Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        an.i3(new z41(i, 0, kt2Var, str, z), c[0]);
    }
}
