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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public abstract class mz7 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static String A(long j) {
        double f = wk.j(j, xk.b).f();
        if (f <= 0.0d) {
            return null;
        }
        wj0.h();
        return wj0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean B(fwc fwcVar) {
        if (fwcVar instanceof nxc) {
            nxc nxcVar = (nxc) fwcVar;
            if (nxcVar.onchain_sale || nxcVar.fixed_sale) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void a(ly7 ly7Var, String str, hwc hwcVar) {
        if (hwcVar == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String z1 = zxa.z1(hwcVar.rarity, numArr);
        mqe mqeVar = ly7Var.X1;
        String str2 = hwcVar.name;
        if (TextUtils.isEmpty(z1)) {
            z1 = null;
        }
        mqeVar.f(str, str2, z1, null, numArr[0]);
    }

    public static void b(ly7 ly7Var, fwc fwcVar) {
        a(ly7Var, rf6.M0(2131750267, null), (vwc) l0b.i(fwcVar.attributes, vwc.class));
        a(ly7Var, rf6.M0(2131750260, null), (zwc) l0b.i(fwcVar.attributes, zwc.class));
        a(ly7Var, rf6.M0(2131750268, null), (twc) l0b.i(fwcVar.attributes, twc.class));
    }

    public static void c(ly7 ly7Var, long j, int i, wue wueVar) {
        mqe mqeVar = ly7Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            mqeVar.g(rf6.M0(2131749436, null), TextUtils.concat(l(r(i, j)), " ", h61.b(i(i), null, wueVar, null)), null, null);
        }
        mqeVar.g(rf6.M0(2131749393, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final nxc nxcVar, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final wue wueVar, final yjf yjfVar, final j41 j41Var, final Runnable runnable, final Runnable runnable2, final nv8 nv8Var, final yua yuaVar) {
        long j2;
        h4c h4cVar;
        if (nxcVar != null && !TextUtils.isEmpty(nxcVar.slug)) {
            final long e = zhf.h(i).e();
            if (j != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i2 != 0) {
                h4cVar = gg7.w1(i).n1(j2);
            } else {
                h4cVar = null;
            }
            if (i2 == 0 || h4cVar != null) {
                final c F = c.F(i);
                if (F.e != null) {
                    final long j3 = roe.c(nxcVar, xk.b).b;
                    h4c h4cVar2 = h4cVar;
                    long C = F.C();
                    if (C < j3 && q65.c(i)) {
                        yjfVar.a(Boolean.TRUE);
                        vy7 vy7Var = new vy7(yjfVar, C, j3, context, i, wueVar, nxcVar, j, tL_textWithEntities, z, j41Var, runnable, runnable2, nv8Var, yuaVar);
                        boolean z2 = n21.a;
                        tw4 tw4Var = new tw4(vy7Var, (byte) 4);
                        ?? tLMethod = new TLMethod();
                        tLMethod.ton = true;
                        tLMethod.peer = new TLObject();
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new h65(tw4Var, (byte) 0));
                        return;
                    } else if (ly7.U0(context, i, wueVar, j3, 2131749475)) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.slug = nxcVar.slug;
                        tLMethod2.expected_amount = j3;
                        tLMethod2.peer = h4cVar2;
                        tLMethod2.message = tL_textWithEntities;
                        tLMethod2.show_name = z;
                        final String j4 = j(nxcVar);
                        final long j5 = j2;
                        final wy7 wy7Var = new wy7(context, i, nxcVar, j3, wueVar, yjfVar, j41Var, j, tL_textWithEntities, z, runnable, runnable2, nv8Var, yuaVar);
                        s(context, i, tLMethod2, Boolean.valueOf(nxcVar.fixed_sale), wueVar, yjfVar, j41Var, new rjf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                int i3;
                                String str;
                                t75 t75Var = (t75) obj;
                                Boolean bool = (Boolean) obj2;
                                boolean booleanValue = bool.booleanValue();
                                long j6 = j3;
                                if (!booleanValue && t75Var.b != j6) {
                                    wy7Var.run();
                                    return;
                                }
                                t75Var.h = new TLObject();
                                long j7 = t75Var.b;
                                final nxc nxcVar2 = nxcVar;
                                t75Var.i = nxcVar2;
                                Context context2 = context;
                                final int i4 = i;
                                wue wueVar2 = wueVar;
                                ly7 ly7Var = new ly7(context2, i4, nxcVar2, wueVar2);
                                String M0 = rf6.M0(2131749523, null);
                                if (bool.booleanValue()) {
                                    i3 = 2131749524;
                                } else {
                                    i3 = 2131749525;
                                }
                                String a0 = rf6.a0(null, null, 2131749483, wk.j(j6, xk.b).d());
                                final String str2 = j4;
                                ly7Var.c1(pm.X2(rf6.a0(null, null, i3, str2, a0)), M0);
                                String M02 = rf6.M0(2131749396, null);
                                SpannableStringBuilder o = mz7.o(j6);
                                mqe mqeVar = ly7Var.X1;
                                mqeVar.g(M02, o, null, null);
                                if (j7 > j6) {
                                    mqeVar.g(rf6.M0(2131749401, null), mz7.l(j7 - j6), null, null);
                                }
                                final long j8 = j5;
                                if (j8 != 0) {
                                    mqeVar.g(rf6.M0(2131742425, null), nth.k(i4, j8), null, null);
                                    TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                        z77.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                        str = null;
                                        mqeVar.g(rf6.M0(2131748209, null), wx3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                    } else {
                                        str = null;
                                    }
                                } else {
                                    str = null;
                                    mqeVar.g(rf6.M0(2131749393, null), str2, null, null);
                                }
                                mz7.b(ly7Var, nxcVar2);
                                ly7Var.Z0(rf6.M0(2131749526, str));
                                ly7Var.o2 = 2131749475;
                                ly7Var.a1(t75Var);
                                Runnable runnable3 = runnable;
                                final yua yuaVar2 = yuaVar;
                                yi yiVar = new yi(runnable3, nxcVar2, j8, str2, i4, yuaVar2);
                                final nv8 nv8Var2 = nv8Var;
                                final Runnable runnable4 = runnable2;
                                final long j9 = e;
                                ly7Var.Y0(yiVar, new yjf() {
                                    @Override
                                    public final void a(Object obj3) {
                                        boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                        nxc nxcVar3 = nxcVar2;
                                        String str3 = str2;
                                        yua yuaVar3 = yuaVar2;
                                        if (!booleanValue2) {
                                            nv8 nv8Var3 = nv8.this;
                                            if (nv8Var3 != null) {
                                                nv8Var3.run();
                                            }
                                            mz7.x(nxcVar3, rf6.a0(null, null, 2131749484, str3), yuaVar3);
                                            return;
                                        }
                                        runnable4.run();
                                        int i5 = i4;
                                        l0b.v(i5, false).O(nxcVar3.slug);
                                        long j10 = j8;
                                        if (j10 != 0) {
                                            l0b.v(i5, false).M(j10);
                                            mz7.x(nxcVar3, rf6.a0(null, null, 2131749527, str3, nth.r(i5, j10)), yuaVar3);
                                            return;
                                        }
                                        l0b.v(i5, false).M(j9);
                                        c F2 = c.F(i5);
                                        String str4 = nxcVar3.gift_address;
                                        r65 r65Var = F2.C;
                                        pm.r(r65Var);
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
                                            pm.i3(r65Var, jArr[i6]);
                                        }
                                        mz7.x(nxcVar3, rf6.a0(null, null, 2131749528, str3), yuaVar3);
                                    }
                                }, new zy7(context2, i4, wueVar2, ly7Var, bool, (byte) 0));
                                ly7Var.show();
                            }
                        }, new u12(wy7Var, (byte) 6));
                        return;
                    } else {
                        return;
                    }
                }
                yjfVar.a(Boolean.TRUE);
                Runnable runnable3 = new Runnable() {
                    @Override
                    public final void run() {
                        Boolean bool = Boolean.FALSE;
                        yjf yjfVar2 = yjf.this;
                        yjfVar2.a(bool);
                        acd acdVar = F.e;
                        j41 j41Var2 = j41Var;
                        if (acdVar != null) {
                            mz7.d(context, i, nxcVar, j, tL_textWithEntities, z, wueVar, yjfVar2, j41Var2, runnable, runnable2, nv8Var, yuaVar);
                        } else if (j41Var2 != null) {
                            j41Var2.Z(null).j();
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
    }

    public static void e(final Context context, final int i, final nxc nxcVar, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final wue wueVar, final gva gvaVar, final j41 j41Var, final hva hvaVar, final iva ivaVar) {
        int i2;
        final long j2;
        final h4c h4cVar;
        if (!TextUtils.isEmpty(nxcVar.slug) && j >= 0) {
            final long e = zhf.h(i).e();
            if (i2 != 0 && j != e) {
                j2 = j;
            } else {
                j2 = 0;
            }
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0) {
                h4cVar = gg7.w1(i).n1(j2);
            } else {
                h4cVar = null;
            }
            if (i3 == 0 || h4cVar != null) {
                String str = nxcVar.slug;
                HashMap hashMap = a;
                Long l = (Long) hashMap.get(i + "_" + str);
                if (l != null) {
                    if (SystemClock.elapsedRealtime() - l.longValue() > 600000) {
                        hashMap.remove(i + "_" + str);
                    } else {
                        u(context, wueVar, rf6.M0(2131749289, null), null);
                        return;
                    }
                }
                final long a2 = roe.c(nxcVar, xk.a).a();
                final String j3 = j(nxcVar);
                t(i, nxcVar, h4cVar, tL_textWithEntities, z, 0L, gvaVar, new rjf() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String str2;
                        String str3;
                        ?? r10;
                        String a0;
                        char c2;
                        String str4;
                        t75 t75Var = (t75) obj;
                        jxb jxbVar = (jxb) obj2;
                        final Context context2 = context;
                        final int i4 = i;
                        final wue wueVar2 = wueVar;
                        final j41 j41Var2 = j41Var;
                        final long j4 = j2;
                        if (t75Var == null) {
                            mz7.y(context2, i4, wueVar2, j41Var2, jxbVar, j4);
                        } else if (!ly7.U0(context2, i4, wueVar2, t75Var.b, 2131749475)) {
                        } else {
                            final long j5 = t75Var.b;
                            final nxc nxcVar2 = nxcVar;
                            final ly7 ly7Var = new ly7(context2, i4, nxcVar2, wueVar2);
                            long j6 = a2;
                            String H = rf6.H(',', "Stars", (int) j6);
                            String a02 = rf6.a0(null, null, 2131749483, wk.j(j5, xk.b).d());
                            String M0 = rf6.M0(2131749293, null);
                            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                            String str5 = j3;
                            if (i5 != 0) {
                                Object[] objArr = {str5, H, a02, nth.r(i4, j4)};
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = rf6.a0(null, null, 2131749294, objArr);
                            } else {
                                str2 = a02;
                                str3 = H;
                                r10 = 0;
                                a0 = rf6.a0(null, null, 2131749295, str5, str3, str2);
                            }
                            ly7Var.c1(pm.X2(a0), M0);
                            String M02 = rf6.M0(2131749396, r10);
                            SpannableStringBuilder j1 = n2b.j1(false, "⭐️ ".concat(rf6.E(j6, ',')), 0.8f, r10);
                            mqe mqeVar = ly7Var.X1;
                            mqeVar.g(M02, j1, r10, r10);
                            mqeVar.g(rf6.M0(2131749282, r10), mz7.o(j5), r10, r10);
                            final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (i5 != 0) {
                                mqeVar.g(rf6.M0(2131742425, r10), nth.k(i4, j4), r10, r10);
                                if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                    z77.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                    str4 = null;
                                    c2 = 0;
                                    mqeVar.g(rf6.M0(2131748209, null), wx3.m(spannableStringBuilder, null, false, null, 0), null, null);
                                } else {
                                    str4 = null;
                                    c2 = 0;
                                }
                            } else {
                                ?? r12 = r10;
                                c2 = 0;
                                mqeVar.g(rf6.M0(2131749393, r12), str5, r12, r12);
                                str4 = r12;
                            }
                            mz7.b(ly7Var, nxcVar2);
                            Object[] objArr2 = new Object[1];
                            objArr2[c2] = str3;
                            ly7Var.b1(rf6.a0(str4, str4, 2131749285, objArr2));
                            Object[] objArr3 = new Object[1];
                            objArr3[c2] = str2;
                            ly7Var.Z0(rf6.a0(str4, str4, 2131749283, objArr3));
                            ly7Var.o2 = 2131749475;
                            ly7Var.a1(t75Var);
                            final h4c h4cVar2 = h4cVar;
                            final boolean z2 = z;
                            final long j7 = j;
                            final gva gvaVar2 = gvaVar;
                            final hva hvaVar2 = hvaVar;
                            final iva ivaVar2 = ivaVar;
                            ly7Var.w2 = new yjf() {
                                @Override
                                public final void a(Object obj3) {
                                    long j8 = j5;
                                    ly7 ly7Var2 = ly7Var;
                                    nxc nxcVar3 = nxcVar2;
                                    Context context3 = context2;
                                    int i6 = i4;
                                    long j9 = j7;
                                    TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                                    boolean z3 = z2;
                                    mz7.t(i6, nxcVar3, h4cVar2, tL_textWithEntities3, z3, j8, null, new vy7(j8, (yjf) obj3, ly7Var2, nxcVar3, context3, i6, j9, tL_textWithEntities3, z3, wueVar2, gvaVar2, j41Var2, hvaVar2, ivaVar2, j4));
                                }
                            };
                            final long j8 = e;
                            ly7Var.Y0(new sc2(i4, nxcVar2, j4, j8, hvaVar2, str5, (byte) 6), new hp2(i4, nxcVar2, str5, ivaVar2, (byte) 4), new yjf() {
                                @Override
                                public final void a(Object obj3) {
                                    long j9;
                                    String str6 = (String) obj3;
                                    boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                    int i6 = i4;
                                    long j10 = j4;
                                    if (equals) {
                                        nxc nxcVar3 = nxcVar2;
                                        mz7.q(i6, nxcVar3.slug, true);
                                        String str7 = nxcVar3.slug;
                                        if (j10 != 0) {
                                            j9 = j10;
                                        } else {
                                            j9 = j8;
                                        }
                                        ws7 f = ws7.f(i6);
                                        iz7 iz7Var = new iz7(r0, f);
                                        kz7 kz7Var = new kz7(str7, i6, j9, iz7Var);
                                        ss7[] ss7VarArr = {kz7Var};
                                        f.a(kz7Var, 1);
                                        pm.i3(iz7Var, 600000L);
                                    }
                                    mz7.y(context2, i6, wueVar2, ly7Var.j(), str6, j10);
                                }
                            });
                            ly7Var.show();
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

    public static boolean g(int i, nxc nxcVar, long j) {
        if (!TextUtils.isEmpty(nxcVar.slug) && !nxcVar.resale_ton_only && !p(nxcVar) && !nxcVar.onchain_sale && !nxcVar.fixed_sale && j >= 0) {
            us usVar = gg7.w1(i).r4;
            if (usVar.y.f && usVar.D0.f && roe.c(nxcVar, xk.a).a() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int h(nxc nxcVar) {
        int i;
        if (nxcVar != null && (nxcVar.flags & 1048576) != 0 && (i = nxcVar.fee_bps) >= 0) {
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

    public static String j(fwc fwcVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(fwcVar.title);
        sb.append(" #");
        return zo6.m(fwcVar.num, ',', sb);
    }

    public static String k(long j) {
        return rf6.a0(null, null, 2131749483, wk.j(j, xk.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return n2b.j1(true, "⭐️ ".concat(wk.j(j, xk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return rf6.a0(null, null, 2131749483, c.u(j, false));
    }

    public static SpannableStringBuilder o(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        String A = A(j);
        if (A != null) {
            spannableStringBuilder.append((CharSequence) " (~").append((CharSequence) A).append((CharSequence) ")");
        }
        return spannableStringBuilder;
    }

    public static boolean p(fwc fwcVar) {
        ArrayList<xxc> arrayList;
        if (B(fwcVar) && (arrayList = fwcVar.resell_amount) != null && !arrayList.isEmpty()) {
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final wue wueVar, final yjf yjfVar, final j41 j41Var, final rjf rjfVar, final u12 u12Var) {
        yjfVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new mc((byte) 0), new rjf() {
            @Override
            public final void a(Object obj, Object obj2) {
                String str;
                hrd hrdVar = (hrd) obj;
                jxb jxbVar = (jxb) obj2;
                yjf.this.a(Boolean.FALSE);
                boolean z = hrdVar instanceof ird;
                Context context2 = context;
                int i2 = i;
                wue wueVar2 = wueVar;
                j41 j41Var2 = j41Var;
                t75 t75Var = null;
                try {
                    if (z) {
                        ird irdVar = (ird) hrdVar;
                        ArrayList<grd> arrayList = irdVar.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            t75 b2 = t75.b(irdVar.messages);
                            ArrayList<grd> arrayList2 = irdVar.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                t75 b3 = t75.b(irdVar.gasless_messages);
                                List list = b3.g;
                                if (list == null) {
                                    list = Collections.singletonList(b3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((t75) it.next()).e != 3) {
                                            break;
                                        }
                                    } else {
                                        t75Var = b3;
                                        break;
                                    }
                                }
                                b2.f = t75Var;
                            }
                            t75Var = b2;
                        }
                    } else if (hrdVar instanceof jrd) {
                        jrd jrdVar = (jrd) hrdVar;
                        if (!TextUtils.isEmpty(jrdVar.nft_address)) {
                            t75Var = new t75(jrdVar.nft_address, jrdVar.amount, jrdVar.payload, null, 3);
                        }
                    }
                    if (t75Var == null) {
                        u12 u12Var2 = u12Var;
                        if (u12Var2 != null && jxbVar != null && (str = jxbVar.text) != null && ((Boolean) u12Var2.a(str)).booleanValue()) {
                            return;
                        }
                        mz7.v(context2, i2, wueVar2, j41Var2, jxbVar, bool);
                        return;
                    }
                    List<t75> list2 = t75Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(t75Var);
                    }
                    for (t75 t75Var2 : list2) {
                        if (t75Var2.e != 3) {
                            mz7.w(context2, i2, wueVar2, j41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    rjfVar.a(t75Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    qe4.g(e, true);
                    mz7.w(context2, i2, wueVar2, j41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, nxc nxcVar, h4c h4cVar, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, gva gvaVar, rjf rjfVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.slug = nxcVar.slug;
        tLMethod.expected_amount = j;
        tLMethod.peer = h4cVar;
        tLMethod.message = tL_textWithEntities;
        tLMethod.show_name = z;
        if (gvaVar != null) {
            gvaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new mc((byte) 0), new p(gvaVar, rjfVar, nxcVar, (byte) 25), 2);
    }

    public static void u(Context context, wue wueVar, String str, Boolean bool) {
        int i;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        if (bool == null) {
            i = 2131689472;
        } else if (bool.booleanValue()) {
            i = 2131749490;
        } else {
            i = 2131749491;
        }
        String M0 = rf6.M0(i, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = str;
        c50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public static void v(Context context, int i, wue wueVar, j41 j41Var, jxb jxbVar, Boolean bool) {
        w(context, i, wueVar, j41Var, (jxbVar == null || (r10 = jxbVar.text) == null) ? "NULL_ERROR" : "NULL_ERROR", bool);
    }

    public static void w(Context context, int i, wue wueVar, j41 j41Var, String str, Boolean bool) {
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
                M0 = rf6.M0(2131749459, null);
                break;
            case 1:
                M0 = rf6.M0(2131749461, null);
                break;
            case 2:
            case 23:
                M0 = rf6.M0(f(bool, 2131749512, 2131749511, 2131749511), null);
                break;
            case 3:
                M0 = rf6.M0(f(bool, 2131749501, 2131749500, 2131749500), null);
                break;
            case 4:
                us usVar = gg7.w1(i).r4;
                long f = usVar.q.f();
                long f2 = usVar.r.f();
                if (f > 0 && f2 > f) {
                    M0 = rf6.a0(null, null, 2131749502, n(f), n(f2));
                } else {
                    M0 = rf6.M0(2131749503, null);
                }
                z = false;
                break;
            case 5:
                M0 = rf6.M0(f(bool, 2131749497, 2131749496, 2131749496), null);
                break;
            case 6:
            case '\f':
                M0 = rf6.M0(2131742529, null);
                break;
            case 7:
                M0 = rf6.M0(f(bool, 2131749499, 2131749498, 2131749498), null);
                z = false;
                break;
            case '\b':
                M0 = rf6.M0(2131749492, null);
                z = false;
                break;
            case '\t':
                M0 = rf6.M0(2131749487, null);
                break;
            case '\n':
            case '\r':
                M0 = rf6.M0(2131749493, null);
                z = false;
                break;
            case 11:
                M0 = rf6.M0(2131749489, null);
                break;
            case 14:
                M0 = rf6.M0(f(bool, 2131749514, 2131749513, 2131749513), null);
                z = false;
                break;
            case 15:
                M0 = rf6.M0(2131749488, null);
                z = false;
                break;
            case 16:
                M0 = rf6.M0(f(bool, 2131749508, 2131749507, 2131749508), null);
                z = false;
                break;
            case 17:
            case 22:
                return;
            case 18:
                M0 = rf6.M0(f(bool, 2131749510, 2131749509, 2131749509), null);
                z = false;
                break;
            case 19:
                M0 = rf6.M0(2131749506, null);
                break;
            case 20:
                M0 = rf6.M0(f(bool, 2131749495, 2131749494, 2131749494), null);
                z = false;
                break;
            case 21:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                String M02 = rf6.M0(2131749370, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M02;
                bfVar.X = rf6.M0(f(bool, 2131749486, 2131749485, 2131749485), null);
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.j(rf6.M0(2131749405, null), new xi7((byte) 12));
                alertDialog$Builder.o();
                return;
            case 24:
                M0 = rf6.M0(f(bool, 2131749505, 2131749504, 2131749504), null);
                z = false;
                break;
            default:
                if (j41Var != null) {
                    j41Var.g0(str, false);
                    return;
                } else {
                    j41.d0(str);
                    return;
                }
        }
        if (z && j41Var != null) {
            j41Var.t(M0, wueVar).j();
        } else {
            u(context, wueVar, M0, bool);
        }
    }

    public static void x(fwc fwcVar, String str, yua yuaVar) {
        pm.h3(new ky7(yuaVar, fwcVar, str, (byte) 2));
    }

    public static void y(android.content.Context r8, int r9, defpackage.wue r10, defpackage.j41 r11, java.lang.Object r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz7.y(android.content.Context, int, wue, j41, java.lang.Object, long):void");
    }

    public static void z(int i, String str, boolean z, hp2 hp2Var) {
        if (TextUtils.isEmpty(str)) {
            if (hp2Var != null) {
                hp2Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        pm.i3(new l31(i, 0, hp2Var, str, z), c[0]);
    }
}
