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
public abstract class d28 {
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

    public static void a(c18 c18Var, String str, fpc fpcVar) {
        if (fpcVar == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String y1 = c3b.y1(fpcVar.rarity, numArr);
        nee neeVar = c18Var.X1;
        String str2 = fpcVar.name;
        if (TextUtils.isEmpty(y1)) {
            y1 = null;
        }
        neeVar.f(str, str2, y1, null, numArr[0]);
    }

    public static void b(c18 c18Var, TL_stars.StarGift starGift) {
        a(c18Var, ki6.M0(2131750267, null), (tpc) o5b.i(starGift.attributes, tpc.class));
        a(c18Var, ki6.M0(2131750260, null), (xpc) o5b.i(starGift.attributes, xpc.class));
        a(c18Var, ki6.M0(2131750268, null), (rpc) o5b.i(starGift.attributes, rpc.class));
    }

    public static void c(c18 c18Var, long j, int i, wie wieVar) {
        nee neeVar = c18Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            neeVar.g(ki6.M0(2131749436, null), TextUtils.concat(l(r(i, j)), " ", s61.b(i(i), null, wieVar, null)), null, null);
        }
        neeVar.g(ki6.M0(2131749393, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final wie wieVar, final d8f d8fVar, final u41 u41Var, final Runnable runnable, final Runnable runnable2, final qy8 qy8Var, final sza szaVar) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = b6f.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        p5c n1 = i2 != 0 ? gj7.w1(i).n1(j2) : null;
        if (i2 == 0 || n1 != null) {
            final c F = c.F(i);
            if (F.e != null) {
                final long j3 = tL_starGiftUnique.getResellAmount(vk.b).b;
                p5c p5cVar = n1;
                long C = F.C();
                if (C < j3 && k95.c(i)) {
                    d8fVar.a(Boolean.TRUE);
                    m18 m18Var = new m18(d8fVar, C, j3, context, i, wieVar, tL_starGiftUnique, j, tL_textWithEntities, z, u41Var, runnable, runnable2, qy8Var, szaVar);
                    boolean z2 = y21.a;
                    iz4 iz4Var = new iz4(m18Var, (byte) 4);
                    ?? tLMethod = new TLMethod();
                    tLMethod.ton = true;
                    tLMethod.peer = new TLObject();
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new b95(iz4Var, (byte) 0));
                    return;
                } else if (c18.U0(context, i, wieVar, j3, 2131749475)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.slug = tL_starGiftUnique.slug;
                    tLMethod2.expected_amount = j3;
                    tLMethod2.peer = p5cVar;
                    tLMethod2.message = tL_textWithEntities;
                    tLMethod2.show_name = z;
                    final String j4 = j(tL_starGiftUnique);
                    final long j5 = j2;
                    final n18 n18Var = new n18(context, i, tL_starGiftUnique, j3, wieVar, d8fVar, u41Var, j, tL_textWithEntities, z, runnable, runnable2, qy8Var, szaVar);
                    s(context, i, tLMethod2, Boolean.valueOf(tL_starGiftUnique.fixed_sale), wieVar, d8fVar, u41Var, new w7f() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            int i3;
                            String str;
                            ma5 ma5Var = (ma5) obj;
                            Boolean bool = (Boolean) obj2;
                            boolean booleanValue = bool.booleanValue();
                            long j6 = j3;
                            if (!booleanValue && ma5Var.b != j6) {
                                n18Var.run();
                                return;
                            }
                            ma5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                            long j7 = ma5Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            ma5Var.i = tL_starGiftUnique2;
                            Context context2 = context;
                            final int i4 = i;
                            wie wieVar2 = wieVar;
                            c18 c18Var = new c18(context2, i4, tL_starGiftUnique2, wieVar2);
                            String M0 = ki6.M0(2131749523, null);
                            if (bool.booleanValue()) {
                                i3 = 2131749524;
                            } else {
                                i3 = 2131749525;
                            }
                            String a0 = ki6.a0(null, null, 2131749483, uk.j(j6, vk.b).d());
                            final String str2 = j4;
                            c18Var.c1(nm.X2(ki6.a0(null, null, i3, str2, a0)), M0);
                            String M02 = ki6.M0(2131749396, null);
                            SpannableStringBuilder o = d28.o(j6);
                            nee neeVar = c18Var.X1;
                            neeVar.g(M02, o, null, null);
                            if (j7 > j6) {
                                neeVar.g(ki6.M0(2131749401, null), d28.l(j7 - j6), null, null);
                            }
                            final long j8 = j5;
                            if (j8 != 0) {
                                neeVar.g(ki6.M0(2131742462, null), fj3.k(i4, j8), null, null);
                                TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    xa7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str = null;
                                    neeVar.g(ki6.M0(2131748242, null), nz3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str = null;
                                }
                            } else {
                                str = null;
                                neeVar.g(ki6.M0(2131749393, null), str2, null, null);
                            }
                            d28.b(c18Var, tL_starGiftUnique2);
                            c18Var.Z0(ki6.M0(2131749526, str));
                            c18Var.o2 = 2131749475;
                            c18Var.a1(ma5Var);
                            Runnable runnable3 = runnable;
                            final sza szaVar2 = szaVar;
                            tf tfVar = new tf(runnable3, tL_starGiftUnique2, j8, str2, i4, szaVar2);
                            final qy8 qy8Var2 = qy8Var;
                            final Runnable runnable4 = runnable2;
                            final long j9 = e;
                            c18Var.Y0(tfVar, new d8f() {
                                @Override
                                public final void a(Object obj3) {
                                    boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    String str3 = str2;
                                    sza szaVar3 = szaVar2;
                                    if (!booleanValue2) {
                                        qy8 qy8Var3 = qy8.this;
                                        if (qy8Var3 != null) {
                                            qy8Var3.run();
                                        }
                                        d28.x(tL_starGiftUnique3, ki6.a0(null, null, 2131749484, str3), szaVar3);
                                        return;
                                    }
                                    runnable4.run();
                                    int i5 = i4;
                                    o5b.v(i5, false).O(tL_starGiftUnique3.slug);
                                    long j10 = j8;
                                    if (j10 != 0) {
                                        o5b.v(i5, false).M(j10);
                                        d28.x(tL_starGiftUnique3, ki6.a0(null, null, 2131749527, str3, fj3.r(i5, j10)), szaVar3);
                                        return;
                                    }
                                    o5b.v(i5, false).M(j9);
                                    c F2 = c.F(i5);
                                    String str4 = tL_starGiftUnique3.gift_address;
                                    l95 l95Var = F2.C;
                                    nm.r(l95Var);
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
                                        nm.i3(l95Var, jArr[i6]);
                                    }
                                    d28.x(tL_starGiftUnique3, ki6.a0(null, null, 2131749528, str3), szaVar3);
                                }
                            }, new q18(context2, i4, wieVar2, c18Var, bool, (byte) 0));
                            c18Var.show();
                        }
                    }, new x22(n18Var, (byte) 6));
                    return;
                } else {
                    return;
                }
            }
            d8fVar.a(Boolean.TRUE);
            Runnable runnable3 = new Runnable() {
                @Override
                public final void run() {
                    Boolean bool = Boolean.FALSE;
                    d8f d8fVar2 = d8f.this;
                    d8fVar2.a(bool);
                    a2d a2dVar = F.e;
                    u41 u41Var2 = u41Var;
                    if (a2dVar != null) {
                        d28.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, wieVar, d8fVar2, u41Var2, runnable, runnable2, qy8Var, szaVar);
                    } else if (u41Var2 != null) {
                        u41Var2.Z(null).j();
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

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final wie wieVar, final yza yzaVar, final u41 u41Var, final zza zzaVar, final a0b a0bVar) {
        int i2;
        final long j2;
        final p5c p5cVar;
        if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && j >= 0) {
            final long e = b6f.h(i).e();
            if (i2 != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0) {
                p5cVar = gj7.w1(i).n1(j2);
            } else {
                p5cVar = null;
            }
            if (i3 == 0 || p5cVar != null) {
                String str = tL_starGiftUnique.slug;
                HashMap hashMap = a;
                Long l = (Long) hashMap.get(i + "_" + str);
                if (l != null) {
                    if (SystemClock.elapsedRealtime() - l.longValue() > 600000) {
                        hashMap.remove(i + "_" + str);
                    } else {
                        u(context, wieVar, ki6.M0(2131749289, null), null);
                        return;
                    }
                }
                final long a2 = tL_starGiftUnique.getResellAmount(vk.a).a();
                final String j3 = j(tL_starGiftUnique);
                t(i, tL_starGiftUnique, p5cVar, tL_textWithEntities, z, 0L, yzaVar, new w7f() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String str2;
                        String str3;
                        ?? r10;
                        String a0;
                        char c2;
                        String str4;
                        ma5 ma5Var = (ma5) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final Context context2 = context;
                        final int i4 = i;
                        final wie wieVar2 = wieVar;
                        final u41 u41Var2 = u41Var;
                        final long j4 = j2;
                        if (ma5Var == null) {
                            d28.y(context2, i4, wieVar2, u41Var2, tL_error, j4);
                        } else if (!c18.U0(context2, i4, wieVar2, ma5Var.b, 2131749475)) {
                        } else {
                            final long j5 = ma5Var.b;
                            final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                            final c18 c18Var = new c18(context2, i4, tL_starGiftUnique2, wieVar2);
                            long j6 = a2;
                            String H = ki6.H(',', "Stars", (int) j6);
                            String a02 = ki6.a0(null, null, 2131749483, uk.j(j5, vk.b).d());
                            String M0 = ki6.M0(2131749293, null);
                            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                            String str5 = j3;
                            if (i5 != 0) {
                                Object[] objArr = {str5, H, a02, fj3.r(i4, j4)};
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = ki6.a0(null, null, 2131749294, objArr);
                            } else {
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = ki6.a0(null, null, 2131749295, str5, str3, str2);
                            }
                            c18Var.c1(nm.X2(a0), M0);
                            String M02 = ki6.M0(2131749396, r10);
                            SpannableStringBuilder j1 = s7b.j1(false, "⭐️ ".concat(ki6.E(j6, ',')), 0.8f, r10);
                            nee neeVar = c18Var.X1;
                            neeVar.g(M02, j1, r10, r10);
                            neeVar.g(ki6.M0(2131749282, r10), d28.o(j5), r10, r10);
                            final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (i5 != 0) {
                                neeVar.g(ki6.M0(2131742462, r10), fj3.k(i4, j4), r10, r10);
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    xa7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str4 = null;
                                    c2 = 0;
                                    neeVar.g(ki6.M0(2131748242, null), nz3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str4 = null;
                                    c2 = 0;
                                }
                            } else {
                                ?? r12 = r10;
                                c2 = 0;
                                neeVar.g(ki6.M0(2131749393, r12), str5, r12, r12);
                                str4 = r12;
                            }
                            d28.b(c18Var, tL_starGiftUnique2);
                            Object[] objArr2 = new Object[1];
                            objArr2[c2] = str3;
                            c18Var.b1(ki6.a0(str4, str4, 2131749285, objArr2));
                            Object[] objArr3 = new Object[1];
                            objArr3[c2] = str2;
                            c18Var.Z0(ki6.a0(str4, str4, 2131749283, objArr3));
                            c18Var.o2 = 2131749475;
                            c18Var.a1(ma5Var);
                            final p5c p5cVar2 = p5cVar;
                            final boolean z2 = z;
                            final long j7 = j;
                            final yza yzaVar2 = yzaVar;
                            final zza zzaVar2 = zzaVar;
                            final a0b a0bVar2 = a0bVar;
                            c18Var.w2 = new d8f() {
                                @Override
                                public final void a(Object obj3) {
                                    long j8 = j5;
                                    c18 c18Var2 = c18Var;
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    Context context3 = context2;
                                    int i6 = i4;
                                    long j9 = j7;
                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                                    boolean z3 = z2;
                                    d28.t(i6, tL_starGiftUnique3, p5cVar2, tL_textWithEntities3, z3, j8, null, new m18(j8, (d8f) obj3, c18Var2, tL_starGiftUnique3, context3, i6, j9, tL_textWithEntities3, z3, wieVar2, yzaVar2, u41Var2, zzaVar2, a0bVar2, j4));
                                }
                            };
                            final long j8 = e;
                            c18Var.Y0(new be2(i4, tL_starGiftUnique2, j4, j8, zzaVar2, str5, (byte) 6), new vq2(i4, tL_starGiftUnique2, str5, a0bVar2, (byte) 4), new d8f() {
                                @Override
                                public final void a(Object obj3) {
                                    long j9;
                                    String str6 = (String) obj3;
                                    boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                    int i6 = i4;
                                    long j10 = j4;
                                    if (equals) {
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                        d28.q(i6, tL_starGiftUnique3.slug, true);
                                        String str7 = tL_starGiftUnique3.slug;
                                        if (j10 != 0) {
                                            j9 = j10;
                                        } else {
                                            j9 = j8;
                                        }
                                        yv7 f = yv7.f(i6);
                                        z18 z18Var = new z18(r0, f);
                                        b28 b28Var = new b28(str7, i6, j9, z18Var);
                                        uv7[] uv7VarArr = {b28Var};
                                        f.a(b28Var, 1);
                                        nm.i3(z18Var, 600000L);
                                    }
                                    d28.y(context2, i6, wieVar2, c18Var.i(), str6, j10);
                                }
                            });
                            c18Var.show();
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
            ss ssVar = gj7.w1(i).r4;
            if (ssVar.y.f && ssVar.C0.f && tL_starGiftUnique.getResellAmount(vk.a).a() > 0) {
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
        return ss6.m(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return ki6.a0(null, null, 2131749483, uk.j(j, vk.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return s7b.j1(true, "⭐️ ".concat(uk.j(j, vk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return ki6.a0(null, null, 2131749483, c.u(j, false));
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final wie wieVar, final d8f d8fVar, final u41 u41Var, final w7f w7fVar, final x22 x22Var) {
        d8fVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new w7f() {
            @Override
            public final void a(Object obj, Object obj2) {
                String str;
                vfd vfdVar = (vfd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                d8f.this.a(Boolean.FALSE);
                boolean z = vfdVar instanceof wfd;
                Context context2 = context;
                int i2 = i;
                wie wieVar2 = wieVar;
                u41 u41Var2 = u41Var;
                ma5 ma5Var = null;
                try {
                    if (z) {
                        wfd wfdVar = (wfd) vfdVar;
                        ArrayList<ufd> arrayList = wfdVar.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            ma5 b2 = ma5.b(wfdVar.messages);
                            ArrayList<ufd> arrayList2 = wfdVar.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                ma5 b3 = ma5.b(wfdVar.gasless_messages);
                                List list = b3.g;
                                if (list == null) {
                                    list = Collections.singletonList(b3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((ma5) it.next()).e != 3) {
                                            break;
                                        }
                                    } else {
                                        ma5Var = b3;
                                        break;
                                    }
                                }
                                b2.f = ma5Var;
                            }
                            ma5Var = b2;
                        }
                    } else if (vfdVar instanceof xfd) {
                        xfd xfdVar = (xfd) vfdVar;
                        if (!TextUtils.isEmpty(xfdVar.nft_address)) {
                            ma5Var = new ma5(xfdVar.nft_address, xfdVar.amount, xfdVar.payload, null, 3);
                        }
                    }
                    if (ma5Var == null) {
                        x22 x22Var2 = x22Var;
                        if (x22Var2 != null && tL_error != null && (str = tL_error.text) != null && ((Boolean) x22Var2.a(str)).booleanValue()) {
                            return;
                        }
                        d28.w(context2, i2, wieVar2, u41Var2, tL_error, bool);
                        return;
                    }
                    List<ma5> list2 = ma5Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(ma5Var);
                    }
                    for (ma5 ma5Var2 : list2) {
                        if (ma5Var2.e != 3) {
                            d28.v(context2, i2, wieVar2, u41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    w7fVar.a(ma5Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    tg4.g(e, true);
                    d28.v(context2, i2, wieVar2, u41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, p5c p5cVar, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, yza yzaVar, w7f w7fVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.slug = tL_starGiftUnique.slug;
        tLMethod.expected_amount = j;
        tLMethod.peer = p5cVar;
        tLMethod.message = tL_textWithEntities;
        tLMethod.show_name = z;
        if (yzaVar != null) {
            yzaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new lc((byte) 0), new p(yzaVar, w7fVar, tL_starGiftUnique, (byte) 25), 2);
    }

    public static void u(Context context, wie wieVar, String str, Boolean bool) {
        int i;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        if (bool == null) {
            i = 2131689472;
        } else if (bool.booleanValue()) {
            i = 2131749490;
        } else {
            i = 2131749491;
        }
        String M0 = ki6.M0(i, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = str;
        h50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public static void v(Context context, int i, wie wieVar, u41 u41Var, String str, Boolean bool) {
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
                M0 = ki6.M0(2131749459, null);
                break;
            case 1:
                M0 = ki6.M0(2131749461, null);
                break;
            case 2:
            case 23:
                M0 = ki6.M0(f(bool, 2131749512, 2131749511, 2131749511), null);
                break;
            case 3:
                M0 = ki6.M0(f(bool, 2131749501, 2131749500, 2131749500), null);
                break;
            case 4:
                ss ssVar = gj7.w1(i).r4;
                long f = ssVar.q.f();
                long f2 = ssVar.r.f();
                if (f > 0 && f2 > f) {
                    M0 = ki6.a0(null, null, 2131749502, n(f), n(f2));
                } else {
                    M0 = ki6.M0(2131749503, null);
                }
                z = false;
                break;
            case 5:
                M0 = ki6.M0(f(bool, 2131749497, 2131749496, 2131749496), null);
                break;
            case 6:
            case '\f':
                M0 = ki6.M0(2131742566, null);
                break;
            case 7:
                M0 = ki6.M0(f(bool, 2131749499, 2131749498, 2131749498), null);
                z = false;
                break;
            case '\b':
                M0 = ki6.M0(2131749492, null);
                z = false;
                break;
            case '\t':
                M0 = ki6.M0(2131749487, null);
                break;
            case '\n':
            case '\r':
                M0 = ki6.M0(2131749493, null);
                z = false;
                break;
            case 11:
                M0 = ki6.M0(2131749489, null);
                break;
            case 14:
                M0 = ki6.M0(f(bool, 2131749514, 2131749513, 2131749513), null);
                z = false;
                break;
            case 15:
                M0 = ki6.M0(2131749488, null);
                z = false;
                break;
            case 16:
                M0 = ki6.M0(f(bool, 2131749508, 2131749507, 2131749508), null);
                z = false;
                break;
            case 17:
            case 22:
                return;
            case 18:
                M0 = ki6.M0(f(bool, 2131749510, 2131749509, 2131749509), null);
                z = false;
                break;
            case 19:
                M0 = ki6.M0(2131749506, null);
                break;
            case 20:
                M0 = ki6.M0(f(bool, 2131749495, 2131749494, 2131749494), null);
                z = false;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
                String M02 = ki6.M0(2131749370, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M02;
                zeVar.X = ki6.M0(f(bool, 2131749486, 2131749485, 2131749485), null);
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.j(ki6.M0(2131749405, null), new yl7((byte) 13));
                alertDialog$Builder.o();
                return;
            case 24:
                M0 = ki6.M0(f(bool, 2131749505, 2131749504, 2131749504), null);
                z = false;
                break;
            default:
                if (u41Var != null) {
                    u41Var.f0(str, false);
                    return;
                } else {
                    u41.c0(str);
                    return;
                }
        }
        if (z && u41Var != null) {
            u41Var.t(M0, wieVar).j();
        } else {
            u(context, wieVar, M0, bool);
        }
    }

    public static void w(Context context, int i, wie wieVar, u41 u41Var, TLRPC.TL_error tL_error, Boolean bool) {
        v(context, i, wieVar, u41Var, (tL_error == null || (r10 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR", bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, sza szaVar) {
        nm.h3(new jg7(szaVar, starGift, str, (byte) 29));
    }

    public static void y(android.content.Context r8, int r9, defpackage.wie r10, defpackage.u41 r11, java.lang.Object r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d28.y(android.content.Context, int, wie, u41, java.lang.Object, long):void");
    }

    public static void z(int i, String str, boolean z, vq2 vq2Var) {
        if (TextUtils.isEmpty(str)) {
            if (vq2Var != null) {
                vq2Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        nm.i3(new w31(i, 0, vq2Var, str, z), c[0]);
    }
}
