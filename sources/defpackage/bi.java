package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class bi implements yjf {
    public final byte a = 0;
    public final int b;
    public final int c;
    public final int d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;

    public bi(int i, int i2, mj mjVar, oj ojVar, int i3, nj njVar) {
        this.b = i;
        this.c = i2;
        this.e = mjVar;
        this.f = ojVar;
        this.d = i3;
        this.g = njVar;
    }

    @Override
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r5;
        AlertDialog$Builder alertDialog$Builder;
        int i3;
        int M;
        boolean z;
        int i4;
        String str;
        AlertDialog$Builder alertDialog$Builder2;
        ivb ivbVar;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i5 = this.d;
        int i6 = this.c;
        int i7 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                mj mjVar = (mj) callback;
                oj ojVar = (oj) obj3;
                nj njVar = (nj) obj2;
                Boolean bool = (Boolean) obj;
                int i8 = i7 % 60;
                int i9 = (i7 - i8) / 60;
                int i10 = i6 % 60;
                int i11 = (i6 - i10) / 60;
                int i12 = 59;
                if (i10 == 0 && i11 > 0) {
                    i11--;
                    i10 = 59;
                }
                if (bool.booleanValue()) {
                    i2 = mjVar.getValue();
                    i = ojVar.getValue();
                } else {
                    i = i5 % 60;
                    i2 = (i5 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                mjVar.setMinValue(i9);
                mjVar.setMaxValue(i11);
                if (i2 > i11) {
                    mjVar.setValue(i11);
                    i2 = i11;
                } else if (i2 < i9) {
                    mjVar.setValue(i9);
                    i2 = i9;
                }
                if (i2 <= i9) {
                    ojVar.setMinValue(i8);
                    if (i9 == i11) {
                        i12 = i10;
                    }
                    ojVar.setMaxValue(i12);
                } else if (i2 >= i11) {
                    if (i9 != i11) {
                        i8 = 0;
                    }
                    ojVar.setMinValue(i8);
                    ojVar.setMaxValue(i10);
                } else if (i9 == i11) {
                    ojVar.setMinValue(i8);
                    ojVar.setMaxValue(i10);
                } else {
                    ojVar.setMinValue(0);
                    ojVar.setMaxValue(59);
                }
                if (i > ojVar.getMaxValue()) {
                    i = ojVar.getMaxValue();
                    ojVar.setValue(i);
                } else if (i < ojVar.getMinValue()) {
                    i = ojVar.getMinValue();
                    ojVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    mjVar.setValue(i2);
                    ojVar.setValue(i);
                }
                njVar.invalidate();
                return;
            default:
                final zxa zxaVar = (zxa) callback;
                final i15[] i15VarArr = (i15[]) obj3;
                nxc nxcVar = (nxc) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    lea leaVar = new lea(zxaVar, l, i15VarArr, (byte) 13);
                    if (l.longValue() < 0) {
                        lqb P0 = gg7.w1(zxaVar.a).P0(-l.longValue());
                        if (P0 == null) {
                            ?? tLMethod = new TLMethod();
                            tLMethod.channel = gg7.w1(zxaVar.a).j1(-l.longValue());
                            ConnectionsManager.getInstance(zxaVar.a).sendRequest(tLMethod, new boa(zxaVar, leaVar, (byte) 2));
                            return;
                        } else if (!P0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, zxaVar.K0, zxaVar.getContext());
                            String M0 = rf6.M0(2131750140, null);
                            bf bfVar = alertDialog$Builder2.a;
                            bfVar.V = M0;
                            bfVar.X = rf6.M0(2131750141, null);
                        }
                    } else if (l.longValue() >= 0) {
                        s8d b2 = gg7.w1(zxaVar.a).b2(l);
                        t8d c2 = gg7.w1(zxaVar.a).c2(l.longValue());
                        if (c2 != null && (ivbVar = c2.disallowed_stargifts) != null && ivbVar.disallow_unique_stargifts) {
                            c50.w(rf6.a0(null, null, 2131743155, nth.s(l.longValue())), new j41(i15VarArr[0].c, zxaVar.K0), 2131624012, 36);
                            return;
                        } else if (c2 == null && b2 != null) {
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.id = gg7.w1(zxaVar.a).u1(b2);
                            ConnectionsManager.getInstance(zxaVar.a).sendRequest(tLMethod2, new gv0(zxaVar, i15VarArr, l, leaVar, (byte) 20));
                            return;
                        }
                    }
                    leaVar.run();
                    return;
                } else if (i7 < i6) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, zxaVar.K0, zxaVar.getContext());
                    String M02 = rf6.M0(2131750085, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M02;
                    bfVar2.X = rf6.G(Math.max(1, i5), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, zxaVar.K0, zxaVar.getContext());
                        String M03 = rf6.M0(2131749982, null);
                        bf bfVar3 = alertDialog$Builder3.a;
                        bfVar3.V = M03;
                        bfVar3.X = rf6.M0(2131749981, null);
                        String A = c.F(zxaVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(zxaVar.getContext());
                        linearLayout.setOrientation(1);
                        int i13 = 3;
                        if (!TextUtils.isEmpty(A)) {
                            TextView textView = new TextView(zxaVar.getContext());
                            textView.setTypeface(pm.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(pm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, pm.M(14.0f), 0, pm.M(14.0f));
                            int i14 = ave.d5;
                            int u0 = ave.u0(i14, zxaVar.K0);
                            ShapeDrawable Z = ave.Z(pm.M(20.0f), ave.q1(0.045f, u0));
                            xve K = bwe.K(0.045f, i14);
                            wue wueVar = zxaVar.K0;
                            textView.setBackground(Z);
                            bwe.j(textView, Z, K, null, wueVar);
                            int u02 = ave.u0(ave.l5, zxaVar.K0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (A.length() + 3) / 4;
                            for (int i15 = 0; i15 < length; i15++) {
                                if (i15 > 0) {
                                    if (i15 % 4 == 0) {
                                        str = "\n";
                                    } else {
                                        str = " ";
                                    }
                                    spannableStringBuilder.append((CharSequence) str);
                                }
                                int length2 = spannableStringBuilder.length();
                                int i16 = i15 << 2;
                                spannableStringBuilder.append((CharSequence) A, i16, Math.min(A.length(), i16 + 4));
                                if (((i15 / 4) + (i15 % 4)) % 2 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    i4 = u0;
                                } else {
                                    i4 = u02;
                                }
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, g2i.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(zxaVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        bwe.X(textView2, ave.d5, zxaVar.K0);
                        dd8.o(textView2, 17, null, 2131749986);
                        linearLayout.addView(textView2, g2i.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(zxaVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i17 = ave.l5;
                        zxaVar.Y0(linearLayout2, 2131232375, 14, i17, rf6.M0(2131745018, null), true);
                        zxaVar.Y0(linearLayout2, 2131231967, 15, ave.xi, rf6.M0(2131742601, null), true);
                        zxaVar.Y0(linearLayout2, 2131231840, 14, i17, rf6.M0(2131742576, null), false);
                        linearLayout.addView(linearLayout2, g2i.t(-2, -2, 1, 0, 7, 0, 3));
                        zxaVar.B3 = true;
                        bh2 bh2Var = new bh2(1, zxaVar.K0, zxaVar.getContext());
                        int i18 = ave.c6;
                        rq9 d0 = ave.d0(ave.u0(i18, zxaVar.K0), 7, pm.M(12.0f));
                        xve M2 = bwe.M(i18);
                        wue wueVar2 = zxaVar.K0;
                        bh2Var.setBackground(d0);
                        bwe.j(bh2Var, d0, null, M2, wueVar2);
                        bh2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (rf6.a0) {
                            i13 = 5;
                        }
                        layoutParams.gravity = i13 | 16;
                        bh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        bh2Var.e(rf6.M0(2131750016, null), "", true, false, false);
                        if (rf6.a0) {
                            i3 = pm.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = pm.M(12.0f);
                        if (rf6.a0) {
                            M = 0;
                        } else {
                            M = pm.M(4.0f);
                        }
                        bh2Var.setPadding(i3, M3, M, pm.M(12.0f));
                        bh2Var.setOnClickListener(new su8(zxaVar, bh2Var, (byte) 19));
                        linearLayout.addView(bh2Var, g2i.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        bfVar3.K = (byte) 20;
                        r5 = 0;
                        alertDialog$Builder3.j(rf6.M0(2131749987, null), new te() {
                            @Override
                            public final void q(bf bfVar4, int i19) {
                                byte b3 = r3;
                                i15[] i15VarArr2 = i15VarArr;
                                zxa zxaVar2 = zxaVar;
                                switch (b3) {
                                    case 0:
                                        t11 h = bfVar4.h(i19, true, true);
                                        i15 i15Var = i15VarArr2[0];
                                        Objects.requireNonNull(i15Var);
                                        zxaVar2.D2(true, bfVar4, h, new z05(i15Var, (byte) 2));
                                        return;
                                    default:
                                        t11 h2 = bfVar4.h(i19, true, true);
                                        i15 i15Var2 = i15VarArr2[0];
                                        Objects.requireNonNull(i15Var2);
                                        zxaVar2.D2(false, bfVar4, h2, new z05(i15Var2, (byte) 2));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(zxaVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new bxa(zxaVar.getContext(), nxcVar), g2i.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(zxaVar.getContext());
                        int i19 = ave.d5;
                        of4.x(textView3, i19, zxaVar.K0, 1, 20.0f);
                        textView3.setText(rf6.M0(2131750090, null));
                        linearLayout3.addView(textView3, g2i.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(zxaVar.getContext());
                        bwe.X(textView4, i19, zxaVar.K0);
                        textView4.setTextSize(1, 16.0f);
                        dd8.p(null, null, 2131750091, new Object[]{zxaVar.s1()}, textView4);
                        linearLayout3.addView(textView4, g2i.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, zxaVar.K0, zxaVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        alertDialog$Builder4.j(rf6.M0(2131750092, null), new te() {
                            @Override
                            public final void q(bf bfVar4, int i192) {
                                byte b3 = r3;
                                i15[] i15VarArr2 = i15VarArr;
                                zxa zxaVar2 = zxaVar;
                                switch (b3) {
                                    case 0:
                                        t11 h = bfVar4.h(i192, true, true);
                                        i15 i15Var = i15VarArr2[0];
                                        Objects.requireNonNull(i15Var);
                                        zxaVar2.D2(true, bfVar4, h, new z05(i15Var, (byte) 2));
                                        return;
                                    default:
                                        t11 h2 = bfVar4.h(i192, true, true);
                                        i15 i15Var2 = i15VarArr2[0];
                                        Objects.requireNonNull(i15Var2);
                                        zxaVar2.D2(false, bfVar4, h2, new z05(i15Var2, (byte) 2));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    qp8.z(r5, 2131752532, alertDialog$Builder, r5);
                    return;
                }
                c50.v(null, 2131747363, alertDialog$Builder2, null);
                return;
        }
    }

    public bi(zxa zxaVar, int i, int i2, int i3, i15[] i15VarArr, nxc nxcVar) {
        this.e = zxaVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = i15VarArr;
        this.g = nxcVar;
    }
}
