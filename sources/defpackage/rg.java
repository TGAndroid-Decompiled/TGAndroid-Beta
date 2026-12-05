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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class rg implements fkc {
    public final byte a = 0;
    public final int b;
    public final int c;
    public final int d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;

    public rg(int i, int i2, hi hiVar, ji jiVar, int i3, ii iiVar) {
        this.b = i;
        this.c = i2;
        this.e = hiVar;
        this.f = jiVar;
        this.d = i3;
        this.g = iiVar;
    }

    @Override
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r4;
        AlertDialog$Builder alertDialog$Builder;
        int i3;
        int M;
        boolean z;
        int i4;
        String str;
        AlertDialog$Builder alertDialog$Builder2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i5 = this.d;
        int i6 = this.c;
        int i7 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                hi hiVar = (hi) callback;
                ji jiVar = (ji) obj3;
                ii iiVar = (ii) obj2;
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
                    i2 = hiVar.getValue();
                    i = jiVar.getValue();
                } else {
                    i = i5 % 60;
                    i2 = (i5 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                hiVar.setMinValue(i9);
                hiVar.setMaxValue(i11);
                if (i2 > i11) {
                    hiVar.setValue(i11);
                    i2 = i11;
                } else if (i2 < i9) {
                    hiVar.setValue(i9);
                    i2 = i9;
                }
                if (i2 <= i9) {
                    jiVar.setMinValue(i8);
                    if (i9 == i11) {
                        i12 = i10;
                    }
                    jiVar.setMaxValue(i12);
                } else if (i2 >= i11) {
                    if (i9 != i11) {
                        i8 = 0;
                    }
                    jiVar.setMinValue(i8);
                    jiVar.setMaxValue(i10);
                } else if (i9 == i11) {
                    jiVar.setMinValue(i8);
                    jiVar.setMaxValue(i10);
                } else {
                    jiVar.setMinValue(0);
                    jiVar.setMaxValue(59);
                }
                if (i > jiVar.getMaxValue()) {
                    i = jiVar.getMaxValue();
                    jiVar.setValue(i);
                } else if (i < jiVar.getMinValue()) {
                    i = jiVar.getMinValue();
                    jiVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    hiVar.setValue(i2);
                    jiVar.setValue(i);
                }
                iiVar.invalidate();
                return;
            default:
                final d2b d2bVar = (d2b) callback;
                final t05[] t05VarArr = (t05[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    ts9 ts9Var = new ts9(d2bVar, l, t05VarArr, (byte) 28);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = kh7.s1(d2bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = kh7.s1(d2bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(d2bVar.a).sendRequest(tL_channels_getFullChannel, new cq7(d2bVar, ts9Var, (byte) 29));
                            return;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, d2bVar.H0, d2bVar.getContext());
                            String M0 = ag6.M0(2131750213, null);
                            qd qdVar = alertDialog$Builder2.a;
                            qdVar.S = M0;
                            qdVar.U = ag6.M0(2131750214, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = kh7.s1(d2bVar.a).X1(l);
                        TLRPC.UserFull Y1 = kh7.s1(d2bVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            a10.v(ag6.a0(null, null, 2131743338, uh3.s(l.longValue())), new c41(t05VarArr[0].c, d2bVar.H0), 2131624012, 36);
                            return;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = kh7.s1(d2bVar.a).q1(X1);
                            ConnectionsManager.getInstance(d2bVar.a).sendRequest(tL_users_getFullUser, new zu0(d2bVar, t05VarArr, l, ts9Var, (byte) 20));
                            return;
                        }
                    }
                    ts9Var.run();
                    return;
                } else if (i7 < i6) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, d2bVar.H0, d2bVar.getContext());
                    String M02 = ag6.M0(2131750158, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.S = M02;
                    qdVar2.U = ag6.G(Math.max(1, i5), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, d2bVar.H0, d2bVar.getContext());
                        String M03 = ag6.M0(2131750055, null);
                        qd qdVar3 = alertDialog$Builder3.a;
                        qdVar3.S = M03;
                        qdVar3.U = ag6.M0(2131750054, null);
                        String y = c.D(d2bVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(d2bVar.getContext());
                        linearLayout.setOrientation(1);
                        int i13 = 3;
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(d2bVar.getContext());
                            textView.setTypeface(pl.p1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(pl.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, pl.M(14.0f), 0, pl.M(14.0f));
                            int i14 = lvb.j5;
                            int v0 = lvb.v0(i14, d2bVar.H0);
                            ShapeDrawable b0 = lvb.b0(pl.M(20.0f), lvb.p1(0.045f, v0));
                            fwb K = jwb.K(0.045f, i14);
                            hvb hvbVar = d2bVar.H0;
                            textView.setBackground(b0);
                            jwb.j(textView, b0, K, null, hvbVar);
                            int v02 = lvb.v0(lvb.r5, d2bVar.H0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (y.length() + 3) / 4;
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
                                spannableStringBuilder.append((CharSequence) y, i16, Math.min(y.length(), i16 + 4));
                                if (((i15 / 4) + (i15 % 4)) % 2 == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    i4 = v0;
                                } else {
                                    i4 = v02;
                                }
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, j0f.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(d2bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        jwb.X(textView2, lvb.j5, d2bVar.H0);
                        io9.p(textView2, 17, null, 2131750059);
                        linearLayout.addView(textView2, j0f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(d2bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i17 = lvb.r5;
                        d2bVar.W0(linearLayout2, 2131232368, 14, i17, ag6.M0(2131745167, null), true);
                        d2bVar.W0(linearLayout2, 2131231961, 15, lvb.Fi, ag6.M0(2131742786, null), true);
                        d2bVar.W0(linearLayout2, 2131231834, 14, i17, ag6.M0(2131742762, null), false);
                        linearLayout.addView(linearLayout2, j0f.t(-2, -2, 1, 0, 7, 0, 3));
                        d2bVar.r3 = true;
                        ii2 ii2Var = new ii2(1, d2bVar.H0, d2bVar.getContext());
                        int i18 = lvb.i6;
                        fg0 f0 = lvb.f0(lvb.v0(i18, d2bVar.H0), 7, pl.M(12.0f));
                        fwb M2 = jwb.M(i18);
                        hvb hvbVar2 = d2bVar.H0;
                        ii2Var.setBackground(f0);
                        jwb.j(ii2Var, f0, null, M2, hvbVar2);
                        ii2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ii2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (ag6.a0) {
                            i13 = 5;
                        }
                        layoutParams.gravity = i13 | 16;
                        ii2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ii2Var.e(ag6.M0(2131750089, null), "", true, false, false);
                        if (ag6.a0) {
                            i3 = pl.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = pl.M(12.0f);
                        if (ag6.a0) {
                            M = 0;
                        } else {
                            M = pl.M(4.0f);
                        }
                        ii2Var.setPadding(i3, M3, M, pl.M(12.0f));
                        ii2Var.setOnClickListener(new o39(d2bVar, ii2Var, (byte) 19));
                        linearLayout.addView(ii2Var, j0f.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        qdVar3.H = (byte) 20;
                        r4 = 0;
                        alertDialog$Builder3.j(ag6.M0(2131750060, null), new nd() {
                            @Override
                            public final void n(qd qdVar4, int i19) {
                                byte b2 = r3;
                                t05[] t05VarArr2 = t05VarArr;
                                d2b d2bVar2 = d2bVar;
                                switch (b2) {
                                    case 0:
                                        k11 g = qdVar4.g(i19, true, true);
                                        t05 t05Var = t05VarArr2[0];
                                        Objects.requireNonNull(t05Var);
                                        d2bVar2.t2(true, qdVar4, g, new i05(t05Var, (byte) 1));
                                        return;
                                    default:
                                        k11 g2 = qdVar4.g(i19, true, true);
                                        t05 t05Var2 = t05VarArr2[0];
                                        Objects.requireNonNull(t05Var2);
                                        d2bVar2.t2(false, qdVar4, g2, new i05(t05Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(d2bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new e1b(d2bVar.getContext(), tL_starGiftUnique), j0f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(d2bVar.getContext());
                        int i19 = lvb.j5;
                        tg4.x(textView3, i19, d2bVar.H0, 1, 20.0f);
                        textView3.setText(ag6.M0(2131750163, null));
                        linearLayout3.addView(textView3, j0f.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(d2bVar.getContext());
                        jwb.X(textView4, i19, d2bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        io9.q(null, null, 2131750164, new Object[]{d2bVar.n1()}, textView4);
                        linearLayout3.addView(textView4, j0f.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, d2bVar.H0, d2bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        alertDialog$Builder4.j(ag6.M0(2131750165, null), new nd() {
                            @Override
                            public final void n(qd qdVar4, int i192) {
                                byte b2 = r3;
                                t05[] t05VarArr2 = t05VarArr;
                                d2b d2bVar2 = d2bVar;
                                switch (b2) {
                                    case 0:
                                        k11 g = qdVar4.g(i192, true, true);
                                        t05 t05Var = t05VarArr2[0];
                                        Objects.requireNonNull(t05Var);
                                        d2bVar2.t2(true, qdVar4, g, new i05(t05Var, (byte) 1));
                                        return;
                                    default:
                                        k11 g2 = qdVar4.g(i192, true, true);
                                        t05 t05Var2 = t05VarArr2[0];
                                        Objects.requireNonNull(t05Var2);
                                        d2bVar2.t2(false, qdVar4, g2, new i05(t05Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    xq8.y(r4, 2131752562, alertDialog$Builder, r4);
                    return;
                }
                a10.u(null, 2131747505, alertDialog$Builder2, null);
                return;
        }
    }

    public rg(d2b d2bVar, int i, int i2, int i3, t05[] t05VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = d2bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = t05VarArr;
        this.g = tL_starGiftUnique;
    }
}
