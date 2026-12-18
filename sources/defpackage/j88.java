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
public abstract class j88 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static boolean A(TL_stars.StarGift starGift) {
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            if (tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void a(i78 i78Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String w1 = pcb.w1(starGiftAttribute.rarity, numArr);
        q1c q1cVar = i78Var.X1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(w1)) {
            w1 = null;
        }
        q1cVar.f(str, str2, w1, null, numArr[0]);
    }

    public static void b(i78 i78Var, TL_stars.StarGift starGift) {
        a(i78Var, on6.M0(2131750314, null), (TL_stars.starGiftAttributeModel) afb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
        a(i78Var, on6.M0(2131750307, null), (TL_stars.starGiftAttributePattern) afb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
        a(i78Var, on6.M0(2131750315, null), (TL_stars.starGiftAttributeBackdrop) afb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
    }

    public static void c(i78 i78Var, long j, int i, f6c f6cVar) {
        q1c q1cVar = i78Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            q1cVar.g(on6.M0(2131749479, null), TextUtils.concat(l(r(i, j)), " ", c71.b(i(i), null, f6cVar, null)), null, null);
        }
        q1cVar.g(on6.M0(2131749436, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final f6c f6cVar, final yvc yvcVar, final d51 d51Var, final Runnable runnable, final Runnable runnable2, final bb9 bb9Var, final h9b h9bVar) {
        long j2;
        TLRPC.InputPeer inputPeer;
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            final long e = ztc.h(i).e();
            if (j != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i2 != 0) {
                inputPeer = ep7.s1(i).j1(j2);
            } else {
                inputPeer = null;
            }
            if (i2 == 0 || inputPeer != null) {
                final c D = c.D(i);
                if (D.e != null) {
                    final long j3 = tL_starGiftUnique.getResellAmount(kk.b).b;
                    TLRPC.InputPeer inputPeer2 = inputPeer;
                    long A = D.A();
                    if (A < j3 && lc5.c(i)) {
                        yvcVar.a(Boolean.TRUE);
                        s78 s78Var = new s78(yvcVar, A, j3, context, i, f6cVar, tL_starGiftUnique, j, tL_textWithEntities, z, d51Var, runnable, runnable2, bb9Var, h9bVar);
                        boolean z2 = g31.a;
                        k25 k25Var = new k25(s78Var, (byte) 4);
                        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                        tL_payments_getStarsRevenueStats.ton = true;
                        tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new uf(k25Var, (byte) 29));
                        return;
                    } else if (i78.T0(context, i, f6cVar, j3, 2131749518)) {
                        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
                        buystargiftonchain.slug = tL_starGiftUnique.slug;
                        buystargiftonchain.expected_amount = j3;
                        buystargiftonchain.peer = inputPeer2;
                        buystargiftonchain.message = tL_textWithEntities;
                        buystargiftonchain.show_name = z;
                        final String j4 = j(tL_starGiftUnique);
                        final long j5 = j2;
                        final t78 t78Var = new t78(context, i, tL_starGiftUnique, j3, f6cVar, yvcVar, d51Var, j, tL_textWithEntities, z, runnable, runnable2, bb9Var, h9bVar);
                        s(context, i, buystargiftonchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), f6cVar, yvcVar, d51Var, new rvc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                int i3;
                                String str;
                                nd5 nd5Var = (nd5) obj;
                                Boolean bool = (Boolean) obj2;
                                boolean booleanValue = bool.booleanValue();
                                long j6 = j3;
                                if (!booleanValue && nd5Var.b != j6) {
                                    t78Var.run();
                                    return;
                                }
                                nd5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                                long j7 = nd5Var.b;
                                final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                nd5Var.i = tL_starGiftUnique2;
                                Context context2 = context;
                                final int i4 = i;
                                f6c f6cVar2 = f6cVar;
                                i78 i78Var = new i78(context2, i4, tL_starGiftUnique2, f6cVar2);
                                String M0 = on6.M0(2131749566, null);
                                if (bool.booleanValue()) {
                                    i3 = 2131749567;
                                } else {
                                    i3 = 2131749568;
                                }
                                String a0 = on6.a0(null, null, 2131749526, jk.j(j6, kk.b).d());
                                final String str2 = j4;
                                i78Var.b1(cm.V2(on6.a0(null, null, i3, str2, a0)), M0);
                                String M02 = on6.M0(2131749439, null);
                                SpannableStringBuilder o = j88.o(j6);
                                q1c q1cVar = i78Var.X1;
                                q1cVar.g(M02, o, null, null);
                                if (j7 > j6) {
                                    q1cVar.g(on6.M0(2131749444, null), j88.l(j7 - j6), null, null);
                                }
                                final long j8 = j5;
                                if (j8 != 0) {
                                    q1cVar.g(on6.M0(2131742535, null), gl3.k(i4, j8), null, null);
                                    TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                        ug7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                        str = null;
                                        q1cVar.g(on6.M0(2131748285, null), m14.m(spannableStringBuilder, null, false, null, 0), null, null);
                                    } else {
                                        str = null;
                                    }
                                } else {
                                    str = null;
                                    q1cVar.g(on6.M0(2131749436, null), str2, null, null);
                                }
                                j88.b(i78Var, tL_starGiftUnique2);
                                i78Var.Y0(on6.M0(2131749569, str));
                                i78Var.o2 = 2131749518;
                                i78Var.Z0(nd5Var);
                                Runnable runnable3 = runnable;
                                final h9b h9bVar2 = h9bVar;
                                cf cfVar = new cf(runnable3, tL_starGiftUnique2, j8, str2, i4, h9bVar2);
                                final bb9 bb9Var2 = bb9Var;
                                final Runnable runnable4 = runnable2;
                                final long j9 = e;
                                i78Var.X0(cfVar, new yvc() {
                                    @Override
                                    public final void a(Object obj3) {
                                        boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                        String str3 = str2;
                                        h9b h9bVar3 = h9bVar2;
                                        if (!booleanValue2) {
                                            bb9 bb9Var3 = bb9.this;
                                            if (bb9Var3 != null) {
                                                bb9Var3.run();
                                            }
                                            j88.x(tL_starGiftUnique3, on6.a0(null, null, 2131749527, str3), h9bVar3);
                                            return;
                                        }
                                        runnable4.run();
                                        int i5 = i4;
                                        afb.v(i5, false).O(tL_starGiftUnique3.slug);
                                        long j10 = j8;
                                        if (j10 != 0) {
                                            afb.v(i5, false).M(j10);
                                            j88.x(tL_starGiftUnique3, on6.a0(null, null, 2131749570, str3, gl3.r(i5, j10)), h9bVar3);
                                            return;
                                        }
                                        afb.v(i5, false).M(j9);
                                        c D2 = c.D(i5);
                                        String str4 = tL_starGiftUnique3.gift_address;
                                        mc5 mc5Var = D2.C;
                                        cm.r(mc5Var);
                                        D2.z = str4;
                                        D2.A = null;
                                        D2.B = 0;
                                        D2.B().d();
                                        D2.H().h();
                                        D2.M();
                                        int i6 = D2.B;
                                        long[] jArr = c.V;
                                        if (i6 < 7) {
                                            D2.B = i6 + 1;
                                            cm.g3(mc5Var, jArr[i6]);
                                        }
                                        j88.x(tL_starGiftUnique3, on6.a0(null, null, 2131749571, str3), h9bVar3);
                                    }
                                }, new w78(context2, i4, f6cVar2, i78Var, bool, (byte) 0));
                                i78Var.show();
                            }
                        }, new f42(t78Var, (byte) 6));
                        return;
                    } else {
                        return;
                    }
                }
                yvcVar.a(Boolean.TRUE);
                Runnable runnable3 = new Runnable() {
                    @Override
                    public final void run() {
                        Boolean bool = Boolean.FALSE;
                        yvc yvcVar2 = yvc.this;
                        yvcVar2.a(bool);
                        TL_wallet.WalletState walletState = D.e;
                        d51 d51Var2 = d51Var;
                        if (walletState != null) {
                            j88.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, f6cVar, yvcVar2, d51Var2, runnable, runnable2, bb9Var, h9bVar);
                        } else if (d51Var2 != null) {
                            d51Var2.Z(null).j();
                        }
                    }
                };
                if (D.e != null) {
                    runnable3.run();
                    return;
                }
                D.w.add(runnable3);
                if (D.D == -1) {
                    D.l0();
                }
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final f6c f6cVar, final i9b i9bVar, final d51 d51Var, final j9b j9bVar, final k9b k9bVar) {
        int i2;
        final long j2;
        final TLRPC.InputPeer inputPeer;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && j >= 0) {
            final long e = ztc.h(i).e();
            if (i2 != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0) {
                inputPeer = ep7.s1(i).j1(j2);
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
                        u(context, f6cVar, on6.M0(2131749332, null), null);
                        return;
                    }
                }
                final long a2 = tL_starGiftUnique.getResellAmount(kk.a).a();
                final String j3 = j(tL_starGiftUnique);
                t(i, tL_starGiftUnique, inputPeer, tL_textWithEntities, z, 0L, i9bVar, new rvc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String str2;
                        String str3;
                        ?? r10;
                        String a0;
                        char c2;
                        String str4;
                        nd5 nd5Var = (nd5) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final Context context2 = context;
                        final int i4 = i;
                        final f6c f6cVar2 = f6cVar;
                        d51 d51Var2 = d51Var;
                        final long j4 = j2;
                        if (nd5Var == null) {
                            j88.y(context2, i4, f6cVar2, d51Var2, tL_error, j4);
                        } else if (!i78.T0(context2, i4, f6cVar2, nd5Var.b, 2131749518)) {
                        } else {
                            long j5 = nd5Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            final i78 i78Var = new i78(context2, i4, tL_starGiftUnique2, f6cVar2);
                            long j6 = a2;
                            String H = on6.H(',', "Stars", (int) j6);
                            String a02 = on6.a0(null, null, 2131749526, jk.j(j5, kk.b).d());
                            String M0 = on6.M0(2131749336, null);
                            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                            String str5 = j3;
                            if (i5 != 0) {
                                Object[] objArr = {str5, H, a02, gl3.r(i4, j4)};
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = on6.a0(null, null, 2131749337, objArr);
                            } else {
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = on6.a0(null, null, 2131749338, str5, str3, str2);
                            }
                            i78Var.b1(cm.V2(a0), M0);
                            String M02 = on6.M0(2131749439, r10);
                            SpannableStringBuilder j1 = fhb.j1(false, "⭐️ ".concat(on6.E(j6, ',')), 0.8f, r10);
                            q1c q1cVar = i78Var.X1;
                            q1cVar.g(M02, j1, r10, r10);
                            q1cVar.g(on6.M0(2131749325, r10), j88.o(j5), r10, r10);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (i5 != 0) {
                                q1cVar.g(on6.M0(2131742535, r10), gl3.k(i4, j4), r10, r10);
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    ug7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str4 = null;
                                    c2 = 0;
                                    q1cVar.g(on6.M0(2131748285, null), m14.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str4 = null;
                                    c2 = 0;
                                }
                            } else {
                                ?? r12 = r10;
                                c2 = 0;
                                q1cVar.g(on6.M0(2131749436, r12), str5, r12, r12);
                                str4 = r12;
                            }
                            j88.b(i78Var, tL_starGiftUnique2);
                            Object[] objArr2 = new Object[1];
                            objArr2[c2] = str3;
                            i78Var.a1(on6.a0(str4, str4, 2131749328, objArr2));
                            Object[] objArr3 = new Object[1];
                            objArr3[c2] = str2;
                            i78Var.Y0(on6.a0(str4, str4, 2131749326, objArr3));
                            i78Var.o2 = 2131749518;
                            i78Var.Z0(nd5Var);
                            TLRPC.InputPeer inputPeer2 = inputPeer;
                            boolean z2 = z;
                            long j7 = j;
                            i9b i9bVar2 = i9bVar;
                            j9b j9bVar2 = j9bVar;
                            k9b k9bVar2 = k9bVar;
                            i78Var.v2 = new d88(i4, tL_starGiftUnique2, inputPeer2, tL_textWithEntities2, z2, j5, i78Var, context2, j7, f6cVar2, i9bVar2, d51Var2, j9bVar2, k9bVar2, j4);
                            final long j8 = e;
                            i78Var.X0(new of2(i4, tL_starGiftUnique2, j4, j8, j9bVar2, str5, (byte) 6), new ps2(i4, tL_starGiftUnique2, str5, k9bVar2), new yvc() {
                                @Override
                                public final void a(Object obj3) {
                                    long j9;
                                    String str6 = (String) obj3;
                                    boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                    int i6 = i4;
                                    long j10 = j4;
                                    if (equals) {
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                        j88.q(i6, tL_starGiftUnique3.slug, true);
                                        String str7 = tL_starGiftUnique3.slug;
                                        if (j10 != 0) {
                                            j9 = j10;
                                        } else {
                                            j9 = j8;
                                        }
                                        v18 f = v18.f(i6);
                                        b88 b88Var = new b88(r0, f);
                                        e88 e88Var = new e88(str7, i6, j9, b88Var);
                                        r18[] r18VarArr = {e88Var};
                                        f.a(e88Var, 1);
                                        cm.g3(b88Var, 600000L);
                                    }
                                    j88.y(context2, i6, f6cVar2, i78Var.j(), str6, j10);
                                }
                            });
                            i78Var.show();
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
            hs hsVar = ep7.s1(i).q4;
            if (hsVar.x.f && hsVar.x0.f && tL_starGiftUnique.getResellAmount(kk.a).a() > 0) {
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
        return ny6.k(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return on6.a0(null, null, 2131749526, jk.j(j, kk.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return fhb.j1(true, "⭐️ ".concat(jk.j(j, kk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return on6.a0(null, null, 2131749526, c.s(j, false));
    }

    public static SpannableStringBuilder o(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        String z = z(j);
        if (z != null) {
            spannableStringBuilder.append((CharSequence) " (~").append((CharSequence) z).append((CharSequence) ")");
        }
        return spannableStringBuilder;
    }

    public static boolean p(TL_stars.StarGift starGift) {
        ArrayList<TL_stars.StarsAmount> arrayList;
        if (A(starGift) && (arrayList = starGift.resell_amount) != null && !arrayList.isEmpty()) {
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final f6c f6cVar, final yvc yvcVar, final d51 d51Var, final rvc rvcVar, final f42 f42Var) {
        yvcVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new tc((byte) 0), new rvc() {
            @Override
            public final void a(Object obj, Object obj2) {
                String str;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                yvc.this.a(Boolean.FALSE);
                boolean z = starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainFixedSalePayload;
                Context context2 = context;
                int i2 = i;
                f6c f6cVar2 = f6cVar;
                d51 d51Var2 = d51Var;
                nd5 nd5Var = null;
                try {
                    if (z) {
                        TL_stars.TL_payments_starGiftOnchainFixedSalePayload tL_payments_starGiftOnchainFixedSalePayload = (TL_stars.TL_payments_starGiftOnchainFixedSalePayload) starGiftOnchainSalePayload;
                        ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList = tL_payments_starGiftOnchainFixedSalePayload.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            nd5 a2 = nd5.a(tL_payments_starGiftOnchainFixedSalePayload.messages);
                            ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList2 = tL_payments_starGiftOnchainFixedSalePayload.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                nd5 a3 = nd5.a(tL_payments_starGiftOnchainFixedSalePayload.gasless_messages);
                                List list = a3.g;
                                if (list == null) {
                                    list = Collections.singletonList(a3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((nd5) it.next()).e != 3) {
                                            break;
                                        }
                                    } else {
                                        nd5Var = a3;
                                        break;
                                    }
                                }
                                a2.f = nd5Var;
                            }
                            nd5Var = a2;
                        }
                    } else if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                        TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                        if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                            nd5Var = new nd5(tL_payments_starGiftOnchainSalePayload.nft_address, tL_payments_starGiftOnchainSalePayload.amount, tL_payments_starGiftOnchainSalePayload.payload, null, 3);
                        }
                    }
                    if (nd5Var == null) {
                        f42 f42Var2 = f42Var;
                        if (f42Var2 != null && tL_error != null && (str = tL_error.text) != null && ((Boolean) f42Var2.a(str)).booleanValue()) {
                            return;
                        }
                        j88.w(context2, i2, f6cVar2, d51Var2, tL_error, bool);
                        return;
                    }
                    List<nd5> list2 = nd5Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(nd5Var);
                    }
                    for (nd5 nd5Var2 : list2) {
                        if (nd5Var2.e != 3) {
                            j88.v(context2, i2, f6cVar2, d51Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    rvcVar.a(nd5Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    pj4.g(e, true);
                    j88.v(context2, i2, f6cVar2, d51Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, i9b i9bVar, rvc rvcVar) {
        TL_stars.buyStarGiftOnchain buystargiftonchain = new TL_stars.buyStarGiftOnchain();
        buystargiftonchain.slug = tL_starGiftUnique.slug;
        buystargiftonchain.expected_amount = j;
        buystargiftonchain.peer = inputPeer;
        buystargiftonchain.message = tL_textWithEntities;
        buystargiftonchain.show_name = z;
        if (i9bVar != null) {
            i9bVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(buystargiftonchain, new tc((byte) 0), new o(i9bVar, rvcVar, tL_starGiftUnique, (byte) 24), 2);
    }

    public static void u(Context context, f6c f6cVar, String str, Boolean bool) {
        int i;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        if (bool == null) {
            i = 2131689472;
        } else if (bool.booleanValue()) {
            i = 2131749533;
        } else {
            i = 2131749534;
        }
        String M0 = on6.M0(i, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = str;
        y40.v(null, 2131747437, alertDialog$Builder, null);
    }

    public static void v(Context context, int i, f6c f6cVar, d51 d51Var, String str, Boolean bool) {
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
                M0 = on6.M0(2131749502, null);
                break;
            case 1:
                M0 = on6.M0(2131749504, null);
                break;
            case 2:
            case 23:
                M0 = on6.M0(f(bool, 2131749555, 2131749554, 2131749554), null);
                break;
            case 3:
                M0 = on6.M0(f(bool, 2131749544, 2131749543, 2131749543), null);
                break;
            case 4:
                hs hsVar = ep7.s1(i).q4;
                long f = hsVar.q.f();
                long f2 = hsVar.r.f();
                if (f > 0 && f2 > f) {
                    M0 = on6.a0(null, null, 2131749545, n(f), n(f2));
                } else {
                    M0 = on6.M0(2131749546, null);
                }
                z = false;
                break;
            case 5:
                M0 = on6.M0(f(bool, 2131749540, 2131749539, 2131749539), null);
                break;
            case 6:
            case '\f':
                M0 = on6.M0(2131742639, null);
                break;
            case 7:
                M0 = on6.M0(f(bool, 2131749542, 2131749541, 2131749541), null);
                z = false;
                break;
            case '\b':
                M0 = on6.M0(2131749535, null);
                z = false;
                break;
            case '\t':
                M0 = on6.M0(2131749530, null);
                break;
            case '\n':
            case '\r':
                M0 = on6.M0(2131749536, null);
                z = false;
                break;
            case 11:
                M0 = on6.M0(2131749532, null);
                break;
            case 14:
                M0 = on6.M0(f(bool, 2131749557, 2131749556, 2131749556), null);
                z = false;
                break;
            case 15:
                M0 = on6.M0(2131749531, null);
                z = false;
                break;
            case 16:
                M0 = on6.M0(f(bool, 2131749551, 2131749550, 2131749551), null);
                z = false;
                break;
            case 17:
            case 22:
                return;
            case 18:
                M0 = on6.M0(f(bool, 2131749553, 2131749552, 2131749552), null);
                z = false;
                break;
            case 19:
                M0 = on6.M0(2131749549, null);
                break;
            case 20:
                M0 = on6.M0(f(bool, 2131749538, 2131749537, 2131749537), null);
                z = false;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
                String M02 = on6.M0(2131749413, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M02;
                eeVar.X = on6.M0(f(bool, 2131749529, 2131749528, 2131749528), null);
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.j(on6.M0(2131749448, null), new tr7((byte) 13));
                alertDialog$Builder.o();
                return;
            case 24:
                M0 = on6.M0(f(bool, 2131749548, 2131749547, 2131749547), null);
                z = false;
                break;
            default:
                if (d51Var != null) {
                    d51Var.f0(str, false);
                    return;
                } else {
                    d51.c0(str);
                    return;
                }
        }
        if (z && d51Var != null) {
            d51Var.t(M0, f6cVar).j();
        } else {
            u(context, f6cVar, M0, bool);
        }
    }

    public static void w(Context context, int i, f6c f6cVar, d51 d51Var, TLRPC.TL_error tL_error, Boolean bool) {
        v(context, i, f6cVar, d51Var, (tL_error == null || (r10 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR", bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, h9b h9bVar) {
        cm.f3(new ln7(h9bVar, starGift, str, (byte) 26));
    }

    public static void y(android.content.Context r8, int r9, defpackage.f6c r10, defpackage.d51 r11, java.lang.Object r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j88.y(android.content.Context, int, f6c, d51, java.lang.Object, long):void");
    }

    public static String z(long j) {
        double f = jk.j(j, kk.b).f();
        if (f <= 0.0d) {
            return null;
        }
        yj0.h();
        return yj0.f("USD", 2, (long) (f * 100.0d), false);
    }
}
