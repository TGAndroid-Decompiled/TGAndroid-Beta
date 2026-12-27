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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class di implements qhe {
    public final byte a = 0;
    public final int b;
    public final int c;
    public final int d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;

    public di(int i, int i2, tj tjVar, vj vjVar, int i3, uj ujVar) {
        this.b = i;
        this.c = i2;
        this.e = tjVar;
        this.f = vjVar;
        this.d = i3;
        this.g = ujVar;
    }

    @Override
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r5;
        AlertDialog$Builder alertDialog$Builder;
        int i3;
        int i4;
        int i5;
        int M;
        boolean z;
        int i6;
        String str;
        AlertDialog$Builder alertDialog$Builder2;
        o2c o2cVar;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i7 = this.d;
        int i8 = this.c;
        int i9 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                tj tjVar = (tj) callback;
                vj vjVar = (vj) obj3;
                uj ujVar = (uj) obj2;
                Boolean bool = (Boolean) obj;
                int i10 = i9 % 60;
                int i11 = (i9 - i10) / 60;
                int i12 = i8 % 60;
                int i13 = (i8 - i12) / 60;
                int i14 = 59;
                if (i12 == 0 && i13 > 0) {
                    i13--;
                    i12 = 59;
                }
                if (bool.booleanValue()) {
                    i2 = tjVar.getValue();
                    i = vjVar.getValue();
                } else {
                    i = i7 % 60;
                    i2 = (i7 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                tjVar.setMinValue(i11);
                tjVar.setMaxValue(i13);
                if (i2 > i13) {
                    tjVar.setValue(i13);
                    i2 = i13;
                } else if (i2 < i11) {
                    tjVar.setValue(i11);
                    i2 = i11;
                }
                if (i2 <= i11) {
                    vjVar.setMinValue(i10);
                    if (i11 == i13) {
                        i14 = i12;
                    }
                    vjVar.setMaxValue(i14);
                } else if (i2 >= i13) {
                    if (i11 != i13) {
                        i10 = 0;
                    }
                    vjVar.setMinValue(i10);
                    vjVar.setMaxValue(i12);
                } else if (i11 == i13) {
                    vjVar.setMinValue(i10);
                    vjVar.setMaxValue(i12);
                } else {
                    vjVar.setMinValue(0);
                    vjVar.setMaxValue(59);
                }
                if (i > vjVar.getMaxValue()) {
                    i = vjVar.getMaxValue();
                    vjVar.setValue(i);
                } else if (i < vjVar.getMinValue()) {
                    i = vjVar.getMinValue();
                    vjVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    tjVar.setValue(i2);
                    vjVar.setValue(i);
                }
                ujVar.invalidate();
                return;
            default:
                final geb gebVar = (geb) callback;
                final b85[] b85VarArr = (b85[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    kta ktaVar = new kta(gebVar, l, b85VarArr, (byte) 12);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull P0 = kq7.w1(gebVar.a).P0(-l.longValue());
                        if (P0 == null) {
                            ?? tLMethod = new TLMethod();
                            tLMethod.channel = kq7.w1(gebVar.a).j1(-l.longValue());
                            ConnectionsManager.getInstance(gebVar.a).sendRequest(tLMethod, new x3b(gebVar, ktaVar, (byte) 3));
                            return;
                        } else if (!P0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
                            String M0 = qo6.M0(2131750140, null);
                            df dfVar = alertDialog$Builder2.a;
                            dfVar.V = M0;
                            dfVar.X = qo6.M0(2131750141, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User b2 = kq7.w1(gebVar.a).b2(l);
                        TLRPC.UserFull c2 = kq7.w1(gebVar.a).c2(l.longValue());
                        if (c2 != null && (o2cVar = c2.disallowed_stargifts) != null && o2cVar.disallow_unique_stargifts) {
                            w50.w(qo6.a0(null, null, 2131743191, dm3.s(l.longValue())), new x51(b85VarArr[0].c, gebVar.K0), 2131624012, 36);
                            return;
                        } else if (c2 == null && b2 != null) {
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.id = kq7.w1(gebVar.a).u1(b2);
                            ConnectionsManager.getInstance(gebVar.a).sendRequest(tLMethod2, new rw0(gebVar, b85VarArr, l, ktaVar, (byte) 21));
                            return;
                        }
                    }
                    ktaVar.run();
                    return;
                } else if (i9 < i8) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
                    String M02 = qo6.M0(2131750085, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = M02;
                    dfVar2.X = qo6.G(Math.max(1, i7), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
                        String M03 = qo6.M0(2131749982, null);
                        df dfVar3 = alertDialog$Builder3.a;
                        dfVar3.V = M03;
                        dfVar3.X = qo6.M0(2131749981, null);
                        String A = c.F(gebVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(gebVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(A)) {
                            TextView textView = new TextView(gebVar.getContext());
                            textView.setTypeface(an.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(an.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, an.M(14.0f), 0, an.M(14.0f));
                            int i15 = ord.d5;
                            int u0 = ord.u0(i15, gebVar.K0);
                            i3 = 3;
                            ShapeDrawable Z = ord.Z(an.M(20.0f), ord.q1(0.045f, u0));
                            msd K = qsd.K(0.045f, i15);
                            krd krdVar = gebVar.K0;
                            textView.setBackground(Z);
                            qsd.j(textView, Z, K, null, krdVar);
                            int u02 = ord.u0(ord.l5, gebVar.K0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (A.length() + 3) / 4;
                            for (int i16 = 0; i16 < length; i16++) {
                                if (i16 > 0) {
                                    if (i16 % 4 == 0) {
                                        str = "\n";
                                    } else {
                                        str = " ";
                                    }
                                    spannableStringBuilder.append((CharSequence) str);
                                }
                                int length2 = spannableStringBuilder.length();
                                int i17 = i16 << 2;
                                spannableStringBuilder.append((CharSequence) A, i17, Math.min(A.length(), i17 + 4));
                                if (((i16 / 4) + (i16 % 4)) % 2 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    i6 = u0;
                                } else {
                                    i6 = u02;
                                }
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i6), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, tzg.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        } else {
                            i3 = 3;
                        }
                        TextView textView2 = new TextView(gebVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        qsd.X(textView2, ord.d5, gebVar.K0);
                        de9.p(textView2, 17, null, 2131749986);
                        linearLayout.addView(textView2, tzg.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(gebVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i18 = ord.l5;
                        gebVar.Y0(linearLayout2, 2131232375, 14, i18, qo6.M0(2131745051, null), true);
                        gebVar.Y0(linearLayout2, 2131231967, 15, ord.xi, qo6.M0(2131742638, null), true);
                        gebVar.Y0(linearLayout2, 2131231840, 14, i18, qo6.M0(2131742613, null), false);
                        linearLayout.addView(linearLayout2, tzg.t(-2, -2, 1, 0, 7, 0, 3));
                        gebVar.B3 = true;
                        al2 al2Var = new al2(1, gebVar.K0, gebVar.getContext());
                        int i19 = ord.c6;
                        e4a d0 = ord.d0(ord.u0(i19, gebVar.K0), 7, an.M(12.0f));
                        msd M2 = qsd.M(i19);
                        krd krdVar2 = gebVar.K0;
                        al2Var.setBackground(d0);
                        qsd.j(al2Var, d0, null, M2, krdVar2);
                        al2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) al2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (qo6.a0) {
                            i4 = 5;
                        } else {
                            i4 = i3;
                        }
                        layoutParams.gravity = i4 | 16;
                        al2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        al2Var.e(qo6.M0(2131750016, null), "", true, false, false);
                        if (qo6.a0) {
                            i5 = an.M(4.0f);
                        } else {
                            i5 = 0;
                        }
                        int M3 = an.M(12.0f);
                        if (qo6.a0) {
                            M = 0;
                        } else {
                            M = an.M(4.0f);
                        }
                        al2Var.setPadding(i5, M3, M, an.M(12.0f));
                        al2Var.setOnClickListener(new n69(gebVar, al2Var, (byte) 21));
                        linearLayout.addView(al2Var, tzg.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        dfVar3.K = (byte) 20;
                        r5 = 0;
                        alertDialog$Builder3.j(qo6.M0(2131749987, null), new ve() {
                            @Override
                            public final void o(df dfVar4, int i20) {
                                byte b3 = r3;
                                b85[] b85VarArr2 = b85VarArr;
                                geb gebVar2 = gebVar;
                                switch (b3) {
                                    case 0:
                                        f31 h = dfVar4.h(i20, true, true);
                                        b85 b85Var = b85VarArr2[0];
                                        Objects.requireNonNull(b85Var);
                                        gebVar2.C2(true, dfVar4, h, new q75(b85Var, (byte) 1));
                                        return;
                                    default:
                                        f31 h2 = dfVar4.h(i20, true, true);
                                        b85 b85Var2 = b85VarArr2[0];
                                        Objects.requireNonNull(b85Var2);
                                        gebVar2.C2(false, dfVar4, h2, new q75(b85Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(gebVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new hdb(gebVar.getContext(), tL_starGiftUnique), tzg.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(gebVar.getContext());
                        int i20 = ord.d5;
                        kl4.w(textView3, i20, gebVar.K0, 1, 20.0f);
                        textView3.setText(qo6.M0(2131750090, null));
                        linearLayout3.addView(textView3, tzg.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(gebVar.getContext());
                        qsd.X(textView4, i20, gebVar.K0);
                        textView4.setTextSize(1, 16.0f);
                        de9.q(null, null, 2131750091, new Object[]{gebVar.r1()}, textView4);
                        linearLayout3.addView(textView4, tzg.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        alertDialog$Builder4.j(qo6.M0(2131750092, null), new ve() {
                            @Override
                            public final void o(df dfVar4, int i202) {
                                byte b3 = r3;
                                b85[] b85VarArr2 = b85VarArr;
                                geb gebVar2 = gebVar;
                                switch (b3) {
                                    case 0:
                                        f31 h = dfVar4.h(i202, true, true);
                                        b85 b85Var = b85VarArr2[0];
                                        Objects.requireNonNull(b85Var);
                                        gebVar2.C2(true, dfVar4, h, new q75(b85Var, (byte) 1));
                                        return;
                                    default:
                                        f31 h2 = dfVar4.h(i202, true, true);
                                        b85 b85Var2 = b85VarArr2[0];
                                        Objects.requireNonNull(b85Var2);
                                        gebVar2.C2(false, dfVar4, h2, new q75(b85Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    g19.z(r5, 2131752532, alertDialog$Builder, r5);
                    return;
                }
                w50.v(null, 2131747396, alertDialog$Builder2, null);
                return;
        }
    }

    public di(geb gebVar, int i, int i2, int i3, b85[] b85VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = gebVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = b85VarArr;
        this.g = tL_starGiftUnique;
    }
}
