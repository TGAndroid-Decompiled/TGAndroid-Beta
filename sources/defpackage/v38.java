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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public abstract class v38 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static String A(long j) {
        double f = uk.j(j, vk.b).f();
        if (f <= 0.0d) {
            return null;
        }
        ck0.h();
        return ck0.f("USD", 2, (long) (f * 100.0d), false);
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

    public static void a(u28 u28Var, String str, xrc xrcVar) {
        if (xrcVar == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String y1 = v4b.y1(xrcVar.rarity, numArr);
        jhe jheVar = u28Var.X1;
        String str2 = xrcVar.name;
        if (TextUtils.isEmpty(y1)) {
            y1 = null;
        }
        jheVar.f(str, str2, y1, null, numArr[0]);
    }

    public static void b(u28 u28Var, TL_stars.StarGift starGift) {
        a(u28Var, fj6.M0(2131750267, null), (lsc) h7b.i(starGift.attributes, lsc.class));
        a(u28Var, fj6.M0(2131750260, null), (psc) h7b.i(starGift.attributes, psc.class));
        a(u28Var, fj6.M0(2131750268, null), (jsc) h7b.i(starGift.attributes, jsc.class));
    }

    public static void c(u28 u28Var, long j, int i, ule uleVar) {
        jhe jheVar = u28Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            jheVar.g(fj6.M0(2131749436, null), TextUtils.concat(l(r(i, j)), " ", t61.b(i(i), null, uleVar, null)), null, null);
        }
        jheVar.g(fj6.M0(2131749393, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final ule uleVar, final ubf ubfVar, final v41 v41Var, final Runnable runnable, final Runnable runnable2, final um9 um9Var, final m1b m1bVar) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = t9f.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        g8c n1 = i2 != 0 ? mk7.w1(i).n1(j2) : null;
        if (i2 == 0 || n1 != null) {
            final c F = c.F(i);
            if (F.e != null) {
                final long j3 = tL_starGiftUnique.getResellAmount(vk.b).b;
                g8c g8cVar = n1;
                long C = F.C();
                if (C < j3 && l95.c(i)) {
                    ubfVar.a(Boolean.TRUE);
                    e38 e38Var = new e38(ubfVar, C, j3, context, i, uleVar, tL_starGiftUnique, j, tL_textWithEntities, z, v41Var, runnable, runnable2, um9Var, m1bVar);
                    boolean z2 = z21.a;
                    jz4 jz4Var = new jz4(e38Var, (byte) 4);
                    ?? tLMethod = new TLMethod();
                    tLMethod.ton = true;
                    tLMethod.peer = new TLObject();
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new c95(jz4Var, (byte) 0));
                    return;
                } else if (u28.U0(context, i, uleVar, j3, 2131749475)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.slug = tL_starGiftUnique.slug;
                    tLMethod2.expected_amount = j3;
                    tLMethod2.peer = g8cVar;
                    tLMethod2.message = tL_textWithEntities;
                    tLMethod2.show_name = z;
                    final String j4 = j(tL_starGiftUnique);
                    final long j5 = j2;
                    final f38 f38Var = new f38(context, i, tL_starGiftUnique, j3, uleVar, ubfVar, v41Var, j, tL_textWithEntities, z, runnable, runnable2, um9Var, m1bVar);
                    s(context, i, tLMethod2, Boolean.valueOf(tL_starGiftUnique.fixed_sale), uleVar, ubfVar, v41Var, new nbf() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            int i3;
                            String str;
                            na5 na5Var = (na5) obj;
                            Boolean bool = (Boolean) obj2;
                            boolean booleanValue = bool.booleanValue();
                            long j6 = j3;
                            if (!booleanValue && na5Var.b != j6) {
                                f38Var.run();
                                return;
                            }
                            na5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                            long j7 = na5Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            na5Var.i = tL_starGiftUnique2;
                            Context context2 = context;
                            final int i4 = i;
                            ule uleVar2 = uleVar;
                            u28 u28Var = new u28(context2, i4, tL_starGiftUnique2, uleVar2);
                            String M0 = fj6.M0(2131749523, null);
                            if (bool.booleanValue()) {
                                i3 = 2131749524;
                            } else {
                                i3 = 2131749525;
                            }
                            String a0 = fj6.a0(null, null, 2131749483, uk.j(j6, vk.b).d());
                            final String str2 = j4;
                            u28Var.c1(nm.X2(fj6.a0(null, null, i3, str2, a0)), M0);
                            String M02 = fj6.M0(2131749396, null);
                            SpannableStringBuilder o = v38.o(j6);
                            jhe jheVar = u28Var.X1;
                            jheVar.g(M02, o, null, null);
                            if (j7 > j6) {
                                jheVar.g(fj6.M0(2131749401, null), v38.l(j7 - j6), null, null);
                            }
                            final long j8 = j5;
                            if (j8 != 0) {
                                jheVar.g(fj6.M0(2131742427, null), gj3.k(i4, j8), null, null);
                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    dc7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str = null;
                                    jheVar.g(fj6.M0(2131748209, null), oz3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str = null;
                                }
                            } else {
                                str = null;
                                jheVar.g(fj6.M0(2131749393, null), str2, null, null);
                            }
                            v38.b(u28Var, tL_starGiftUnique2);
                            u28Var.Z0(fj6.M0(2131749526, str));
                            u28Var.o2 = 2131749475;
                            u28Var.a1(na5Var);
                            Runnable runnable3 = runnable;
                            final m1b m1bVar2 = m1bVar;
                            tf tfVar = new tf(runnable3, tL_starGiftUnique2, j8, str2, i4, m1bVar2);
                            final um9 um9Var2 = um9Var;
                            final Runnable runnable4 = runnable2;
                            final long j9 = e;
                            u28Var.Y0(tfVar, new ubf() {
                                @Override
                                public final void a(Object obj3) {
                                    boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    String str3 = str2;
                                    m1b m1bVar3 = m1bVar2;
                                    if (!booleanValue2) {
                                        um9 um9Var3 = um9.this;
                                        if (um9Var3 != null) {
                                            um9Var3.run();
                                        }
                                        v38.x(tL_starGiftUnique3, fj6.a0(null, null, 2131749484, str3), m1bVar3);
                                        return;
                                    }
                                    runnable4.run();
                                    int i5 = i4;
                                    h7b.v(i5, false).O(tL_starGiftUnique3.slug);
                                    long j10 = j8;
                                    if (j10 != 0) {
                                        h7b.v(i5, false).M(j10);
                                        v38.x(tL_starGiftUnique3, fj6.a0(null, null, 2131749527, str3, gj3.r(i5, j10)), m1bVar3);
                                        return;
                                    }
                                    h7b.v(i5, false).M(j9);
                                    c F2 = c.F(i5);
                                    String str4 = tL_starGiftUnique3.gift_address;
                                    m95 m95Var = F2.C;
                                    nm.r(m95Var);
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
                                        nm.i3(m95Var, jArr[i6]);
                                    }
                                    v38.x(tL_starGiftUnique3, fj6.a0(null, null, 2131749528, str3), m1bVar3);
                                }
                            }, new i38(context2, i4, uleVar2, u28Var, bool, (byte) 0));
                            u28Var.show();
                        }
                    }, new y22(f38Var, (byte) 6));
                    return;
                } else {
                    return;
                }
            }
            ubfVar.a(Boolean.TRUE);
            Runnable runnable3 = new Runnable() {
                @Override
                public final void run() {
                    Boolean bool = Boolean.FALSE;
                    ubf ubfVar2 = ubf.this;
                    ubfVar2.a(bool);
                    u4d u4dVar = F.e;
                    v41 v41Var2 = v41Var;
                    if (u4dVar != null) {
                        v38.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, uleVar, ubfVar2, v41Var2, runnable, runnable2, um9Var, m1bVar);
                    } else if (v41Var2 != null) {
                        v41Var2.Z(null).j();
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

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final ule uleVar, final u1b u1bVar, final v41 v41Var, final v1b v1bVar, final w1b w1bVar) {
        int i2;
        final long j2;
        final g8c g8cVar;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && j >= 0) {
            final long e = t9f.h(i).e();
            if (i2 != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0) {
                g8cVar = mk7.w1(i).n1(j2);
            } else {
                g8cVar = null;
            }
            if (i3 == 0 || g8cVar != null) {
                String str = tL_starGiftUnique.slug;
                HashMap hashMap = a;
                Long l = (Long) hashMap.get(i + "_" + str);
                if (l != null) {
                    if (SystemClock.elapsedRealtime() - l.longValue() > 600000) {
                        hashMap.remove(i + "_" + str);
                    } else {
                        u(context, uleVar, fj6.M0(2131749289, null), null);
                        return;
                    }
                }
                final long a2 = tL_starGiftUnique.getResellAmount(vk.a).a();
                final String j3 = j(tL_starGiftUnique);
                t(i, tL_starGiftUnique, g8cVar, tL_textWithEntities, z, 0L, u1bVar, new nbf() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String str2;
                        String str3;
                        ?? r10;
                        String a0;
                        char c2;
                        String str4;
                        na5 na5Var = (na5) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final Context context2 = context;
                        final int i4 = i;
                        final ule uleVar2 = uleVar;
                        final v41 v41Var2 = v41Var;
                        final long j4 = j2;
                        if (na5Var == null) {
                            v38.y(context2, i4, uleVar2, v41Var2, tL_error, j4);
                        } else if (!u28.U0(context2, i4, uleVar2, na5Var.b, 2131749475)) {
                        } else {
                            final long j5 = na5Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            final u28 u28Var = new u28(context2, i4, tL_starGiftUnique2, uleVar2);
                            long j6 = a2;
                            String H = fj6.H(',', "Stars", (int) j6);
                            String a02 = fj6.a0(null, null, 2131749483, uk.j(j5, vk.b).d());
                            String M0 = fj6.M0(2131749293, null);
                            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                            String str5 = j3;
                            if (i5 != 0) {
                                Object[] objArr = {str5, H, a02, gj3.r(i4, j4)};
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = fj6.a0(null, null, 2131749294, objArr);
                            } else {
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = fj6.a0(null, null, 2131749295, str5, str3, str2);
                            }
                            u28Var.c1(nm.X2(a0), M0);
                            String M02 = fj6.M0(2131749396, r10);
                            SpannableStringBuilder j1 = l9b.j1(false, "⭐️ ".concat(fj6.E(j6, ',')), 0.8f, r10);
                            jhe jheVar = u28Var.X1;
                            jheVar.g(M02, j1, r10, r10);
                            jheVar.g(fj6.M0(2131749282, r10), v38.o(j5), r10, r10);
                            final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (i5 != 0) {
                                jheVar.g(fj6.M0(2131742427, r10), gj3.k(i4, j4), r10, r10);
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    dc7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str4 = null;
                                    c2 = 0;
                                    jheVar.g(fj6.M0(2131748209, null), oz3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str4 = null;
                                    c2 = 0;
                                }
                            } else {
                                ?? r12 = r10;
                                c2 = 0;
                                jheVar.g(fj6.M0(2131749393, r12), str5, r12, r12);
                                str4 = r12;
                            }
                            v38.b(u28Var, tL_starGiftUnique2);
                            Object[] objArr2 = new Object[1];
                            objArr2[c2] = str3;
                            u28Var.b1(fj6.a0(str4, str4, 2131749285, objArr2));
                            Object[] objArr3 = new Object[1];
                            objArr3[c2] = str2;
                            u28Var.Z0(fj6.a0(str4, str4, 2131749283, objArr3));
                            u28Var.o2 = 2131749475;
                            u28Var.a1(na5Var);
                            final g8c g8cVar2 = g8cVar;
                            final boolean z2 = z;
                            final long j7 = j;
                            final u1b u1bVar2 = u1bVar;
                            final v1b v1bVar2 = v1bVar;
                            final w1b w1bVar2 = w1bVar;
                            u28Var.w2 = new ubf() {
                                @Override
                                public final void a(Object obj3) {
                                    long j8 = j5;
                                    u28 u28Var2 = u28Var;
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    Context context3 = context2;
                                    int i6 = i4;
                                    long j9 = j7;
                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                                    boolean z3 = z2;
                                    v38.t(i6, tL_starGiftUnique3, g8cVar2, tL_textWithEntities3, z3, j8, null, new e38(j8, (ubf) obj3, u28Var2, tL_starGiftUnique3, context3, i6, j9, tL_textWithEntities3, z3, uleVar2, u1bVar2, v41Var2, v1bVar2, w1bVar2, j4));
                                }
                            };
                            final long j8 = e;
                            u28Var.Y0(new ce2(i4, tL_starGiftUnique2, j4, j8, v1bVar2, str5, (byte) 6), new wq2(i4, tL_starGiftUnique2, str5, w1bVar2, (byte) 4), new ubf() {
                                @Override
                                public final void a(Object obj3) {
                                    long j9;
                                    String str6 = (String) obj3;
                                    boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                    int i6 = i4;
                                    long j10 = j4;
                                    if (equals) {
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                        v38.q(i6, tL_starGiftUnique3.slug, true);
                                        String str7 = tL_starGiftUnique3.slug;
                                        if (j10 != 0) {
                                            j9 = j10;
                                        } else {
                                            j9 = j8;
                                        }
                                        ex7 f = ex7.f(i6);
                                        r38 r38Var = new r38(r0, f);
                                        t38 t38Var = new t38(str7, i6, j9, r38Var);
                                        ax7[] ax7VarArr = {t38Var};
                                        f.a(t38Var, 1);
                                        nm.i3(r38Var, 600000L);
                                    }
                                    v38.y(context2, i6, uleVar2, u28Var.i(), str6, j10);
                                }
                            });
                            u28Var.show();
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
            ss ssVar = mk7.w1(i).r4;
            if (ssVar.y.f && ssVar.D0.f && tL_starGiftUnique.getResellAmount(vk.a).a() > 0) {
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
        return zt6.m(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return fj6.a0(null, null, 2131749483, uk.j(j, vk.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return l9b.j1(true, "⭐️ ".concat(uk.j(j, vk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return fj6.a0(null, null, 2131749483, c.u(j, false));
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final ule uleVar, final ubf ubfVar, final v41 v41Var, final nbf nbfVar, final y22 y22Var) {
        ubfVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new nbf() {
            @Override
            public final void a(Object obj, Object obj2) {
                String str;
                pid pidVar = (pid) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ubf.this.a(Boolean.FALSE);
                boolean z = pidVar instanceof qid;
                Context context2 = context;
                int i2 = i;
                ule uleVar2 = uleVar;
                v41 v41Var2 = v41Var;
                na5 na5Var = null;
                try {
                    if (z) {
                        qid qidVar = (qid) pidVar;
                        ArrayList<oid> arrayList = qidVar.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            na5 b2 = na5.b(qidVar.messages);
                            ArrayList<oid> arrayList2 = qidVar.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                na5 b3 = na5.b(qidVar.gasless_messages);
                                List list = b3.g;
                                if (list == null) {
                                    list = Collections.singletonList(b3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((na5) it.next()).e != 3) {
                                            break;
                                        }
                                    } else {
                                        na5Var = b3;
                                        break;
                                    }
                                }
                                b2.f = na5Var;
                            }
                            na5Var = b2;
                        }
                    } else if (pidVar instanceof rid) {
                        rid ridVar = (rid) pidVar;
                        if (!TextUtils.isEmpty(ridVar.nft_address)) {
                            na5Var = new na5(ridVar.nft_address, ridVar.amount, ridVar.payload, null, 3);
                        }
                    }
                    if (na5Var == null) {
                        y22 y22Var2 = y22Var;
                        if (y22Var2 != null && tL_error != null && (str = tL_error.text) != null && ((Boolean) y22Var2.a(str)).booleanValue()) {
                            return;
                        }
                        v38.w(context2, i2, uleVar2, v41Var2, tL_error, bool);
                        return;
                    }
                    List<na5> list2 = na5Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(na5Var);
                    }
                    for (na5 na5Var2 : list2) {
                        if (na5Var2.e != 3) {
                            v38.v(context2, i2, uleVar2, v41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    nbfVar.a(na5Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    ug4.g(e, true);
                    v38.v(context2, i2, uleVar2, v41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, g8c g8cVar, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, u1b u1bVar, nbf nbfVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.slug = tL_starGiftUnique.slug;
        tLMethod.expected_amount = j;
        tLMethod.peer = g8cVar;
        tLMethod.message = tL_textWithEntities;
        tLMethod.show_name = z;
        if (u1bVar != null) {
            u1bVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new p(u1bVar, nbfVar, tL_starGiftUnique, (byte) 25), 2);
    }

    public static void u(Context context, ule uleVar, String str, Boolean bool) {
        int i;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        if (bool == null) {
            i = 2131689472;
        } else if (bool.booleanValue()) {
            i = 2131749490;
        } else {
            i = 2131749491;
        }
        String M0 = fj6.M0(i, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = str;
        h50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public static void v(Context context, int i, ule uleVar, v41 v41Var, String str, Boolean bool) {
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
                M0 = fj6.M0(2131749459, null);
                break;
            case 1:
                M0 = fj6.M0(2131749461, null);
                break;
            case 2:
            case 23:
                M0 = fj6.M0(f(bool, 2131749512, 2131749511, 2131749511), null);
                break;
            case 3:
                M0 = fj6.M0(f(bool, 2131749501, 2131749500, 2131749500), null);
                break;
            case 4:
                ss ssVar = mk7.w1(i).r4;
                long f = ssVar.q.f();
                long f2 = ssVar.r.f();
                if (f > 0 && f2 > f) {
                    M0 = fj6.a0(null, null, 2131749502, n(f), n(f2));
                } else {
                    M0 = fj6.M0(2131749503, null);
                }
                z = false;
                break;
            case 5:
                M0 = fj6.M0(f(bool, 2131749497, 2131749496, 2131749496), null);
                break;
            case 6:
            case '\f':
                M0 = fj6.M0(2131742531, null);
                break;
            case 7:
                M0 = fj6.M0(f(bool, 2131749499, 2131749498, 2131749498), null);
                z = false;
                break;
            case '\b':
                M0 = fj6.M0(2131749492, null);
                z = false;
                break;
            case '\t':
                M0 = fj6.M0(2131749487, null);
                break;
            case '\n':
            case '\r':
                M0 = fj6.M0(2131749493, null);
                z = false;
                break;
            case 11:
                M0 = fj6.M0(2131749489, null);
                break;
            case 14:
                M0 = fj6.M0(f(bool, 2131749514, 2131749513, 2131749513), null);
                z = false;
                break;
            case 15:
                M0 = fj6.M0(2131749488, null);
                z = false;
                break;
            case 16:
                M0 = fj6.M0(f(bool, 2131749508, 2131749507, 2131749508), null);
                z = false;
                break;
            case 17:
            case 22:
                return;
            case 18:
                M0 = fj6.M0(f(bool, 2131749510, 2131749509, 2131749509), null);
                z = false;
                break;
            case 19:
                M0 = fj6.M0(2131749506, null);
                break;
            case 20:
                M0 = fj6.M0(f(bool, 2131749495, 2131749494, 2131749494), null);
                z = false;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                String M02 = fj6.M0(2131749370, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M02;
                zeVar.X = fj6.M0(f(bool, 2131749486, 2131749485, 2131749485), null);
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.j(fj6.M0(2131749405, null), new dn7((byte) 12));
                alertDialog$Builder.o();
                return;
            case 24:
                M0 = fj6.M0(f(bool, 2131749505, 2131749504, 2131749504), null);
                z = false;
                break;
            default:
                if (v41Var != null) {
                    v41Var.f0(str, false);
                    return;
                } else {
                    v41.c0(str);
                    return;
                }
        }
        if (z && v41Var != null) {
            v41Var.t(M0, uleVar).j();
        } else {
            u(context, uleVar, M0, bool);
        }
    }

    public static void w(Context context, int i, ule uleVar, v41 v41Var, TLRPC.TL_error tL_error, Boolean bool) {
        v(context, i, uleVar, v41Var, (tL_error == null || (r10 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR", bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, m1b m1bVar) {
        nm.h3(new s28(m1bVar, starGift, str, (byte) 2));
    }

    public static void y(android.content.Context r8, int r9, defpackage.ule r10, defpackage.v41 r11, java.lang.Object r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v38.y(android.content.Context, int, ule, v41, java.lang.Object, long):void");
    }

    public static void z(int i, String str, boolean z, wq2 wq2Var) {
        if (TextUtils.isEmpty(str)) {
            if (wq2Var != null) {
                wq2Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        nm.i3(new x31(i, 0, wq2Var, str, z), c[0]);
    }
}
