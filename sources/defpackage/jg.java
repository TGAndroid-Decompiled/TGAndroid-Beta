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
public final class jg implements ngc {
    public final byte a = 0;
    public final int b;
    public final int c;
    public final int d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;

    public jg(int i, int i2, zh zhVar, bi biVar, int i3, ai aiVar) {
        this.b = i;
        this.c = i2;
        this.e = zhVar;
        this.f = biVar;
        this.d = i3;
        this.g = aiVar;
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
                zh zhVar = (zh) callback;
                bi biVar = (bi) obj3;
                ai aiVar = (ai) obj2;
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
                    i2 = zhVar.getValue();
                    i = biVar.getValue();
                } else {
                    i = i5 % 60;
                    i2 = (i5 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                zhVar.setMinValue(i9);
                zhVar.setMaxValue(i11);
                if (i2 > i11) {
                    zhVar.setValue(i11);
                    i2 = i11;
                } else if (i2 < i9) {
                    zhVar.setValue(i9);
                    i2 = i9;
                }
                if (i2 <= i9) {
                    biVar.setMinValue(i8);
                    if (i9 == i11) {
                        i12 = i10;
                    }
                    biVar.setMaxValue(i12);
                } else if (i2 >= i11) {
                    if (i9 != i11) {
                        i8 = 0;
                    }
                    biVar.setMinValue(i8);
                    biVar.setMaxValue(i10);
                } else if (i9 == i11) {
                    biVar.setMinValue(i8);
                    biVar.setMaxValue(i10);
                } else {
                    biVar.setMinValue(0);
                    biVar.setMaxValue(59);
                }
                if (i > biVar.getMaxValue()) {
                    i = biVar.getMaxValue();
                    biVar.setValue(i);
                } else if (i < biVar.getMinValue()) {
                    i = biVar.getMinValue();
                    biVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    zhVar.setValue(i2);
                    biVar.setValue(i);
                }
                aiVar.invalidate();
                return;
            default:
                final sya syaVar = (sya) callback;
                final ty4[] ty4VarArr = (ty4[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    oq9 oq9Var = new oq9(syaVar, l, ty4VarArr, (byte) 26);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = ef7.s1(syaVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = ef7.s1(syaVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(syaVar.a).sendRequest(tL_channels_getFullChannel, new bo7(syaVar, oq9Var, (byte) 29));
                            return;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, syaVar.J0, syaVar.getContext());
                            String M0 = xd6.M0(2131750213, null);
                            id idVar = alertDialog$Builder2.a;
                            idVar.S = M0;
                            idVar.U = xd6.M0(2131750214, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = ef7.s1(syaVar.a).X1(l);
                        TLRPC.UserFull Y1 = ef7.s1(syaVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            b00.v(xd6.a0(null, null, 2131743389, ig3.s(l.longValue())), new e31(ty4VarArr[0].c, syaVar.J0), 2131624012, 36);
                            return;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = ef7.s1(syaVar.a).q1(X1);
                            ConnectionsManager.getInstance(syaVar.a).sendRequest(tL_users_getFullUser, new au0(syaVar, ty4VarArr, l, oq9Var, (byte) 19));
                            return;
                        }
                    }
                    oq9Var.run();
                    return;
                } else if (i7 < i6) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, syaVar.J0, syaVar.getContext());
                    String M02 = xd6.M0(2131750158, null);
                    id idVar2 = alertDialog$Builder2.a;
                    idVar2.S = M02;
                    idVar2.U = xd6.G(Math.max(1, i5), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, syaVar.J0, syaVar.getContext());
                        String M03 = xd6.M0(2131750055, null);
                        id idVar3 = alertDialog$Builder3.a;
                        idVar3.S = M03;
                        idVar3.U = xd6.M0(2131750054, null);
                        String y = c.D(syaVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(syaVar.getContext());
                        linearLayout.setOrientation(1);
                        int i13 = 3;
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(syaVar.getContext());
                            textView.setTypeface(hl.o1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(hl.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, hl.M(14.0f), 0, hl.M(14.0f));
                            int i14 = xrb.j5;
                            int v0 = xrb.v0(i14, syaVar.J0);
                            ShapeDrawable b0 = xrb.b0(hl.M(20.0f), xrb.p1(0.045f, v0));
                            rsb K = vsb.K(0.045f, i14);
                            trb trbVar = syaVar.J0;
                            textView.setBackground(b0);
                            vsb.j(textView, b0, K, null, trbVar);
                            int v02 = xrb.v0(xrb.r5, syaVar.J0);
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
                            linearLayout.addView(textView, rwe.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(syaVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        vsb.X(textView2, xrb.j5, syaVar.J0);
                        jl9.p(textView2, 17, null, 2131750059);
                        linearLayout.addView(textView2, rwe.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(syaVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i17 = xrb.r5;
                        syaVar.c1(linearLayout2, 2131232368, 14, i17, xd6.M0(2131745215, null), true);
                        syaVar.c1(linearLayout2, 2131231961, 15, xrb.Fi, xd6.M0(2131742837, null), true);
                        syaVar.c1(linearLayout2, 2131231834, 14, i17, xd6.M0(2131742813, null), false);
                        linearLayout.addView(linearLayout2, rwe.t(-2, -2, 1, 0, 7, 0, 3));
                        syaVar.v3 = true;
                        ch2 ch2Var = new ch2(1, syaVar.J0, syaVar.getContext());
                        int i18 = xrb.i6;
                        hf0 f0 = xrb.f0(xrb.v0(i18, syaVar.J0), 7, hl.M(12.0f));
                        rsb M2 = vsb.M(i18);
                        trb trbVar2 = syaVar.J0;
                        ch2Var.setBackground(f0);
                        vsb.j(ch2Var, f0, null, M2, trbVar2);
                        ch2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ch2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (xd6.a0) {
                            i13 = 5;
                        }
                        layoutParams.gravity = i13 | 16;
                        ch2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ch2Var.e(xd6.M0(2131750089, null), "", true, false, false);
                        if (xd6.a0) {
                            i3 = hl.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = hl.M(12.0f);
                        if (xd6.a0) {
                            M = 0;
                        } else {
                            M = hl.M(4.0f);
                        }
                        ch2Var.setPadding(i3, M3, M, hl.M(12.0f));
                        ch2Var.setOnClickListener(new b19(syaVar, ch2Var, (byte) 17));
                        linearLayout.addView(ch2Var, rwe.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        idVar3.H = (byte) 20;
                        r5 = 0;
                        alertDialog$Builder3.j(xd6.M0(2131750060, null), new fd() {
                            @Override
                            public final void u(id idVar4, int i19) {
                                byte b2 = r3;
                                ty4[] ty4VarArr2 = ty4VarArr;
                                sya syaVar2 = syaVar;
                                switch (b2) {
                                    case 0:
                                        m01 g = idVar4.g(i19, true, true);
                                        ty4 ty4Var = ty4VarArr2[0];
                                        Objects.requireNonNull(ty4Var);
                                        syaVar2.z2(true, idVar4, g, new iy4(ty4Var, (byte) 1));
                                        return;
                                    default:
                                        m01 g2 = idVar4.g(i19, true, true);
                                        ty4 ty4Var2 = ty4VarArr2[0];
                                        Objects.requireNonNull(ty4Var2);
                                        syaVar2.z2(false, idVar4, g2, new iy4(ty4Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(syaVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new txa(syaVar.getContext(), tL_starGiftUnique), rwe.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(syaVar.getContext());
                        int i19 = xrb.j5;
                        se4.x(textView3, i19, syaVar.J0, 1, 20.0f);
                        textView3.setText(xd6.M0(2131750163, null));
                        linearLayout3.addView(textView3, rwe.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(syaVar.getContext());
                        vsb.X(textView4, i19, syaVar.J0);
                        textView4.setTextSize(1, 16.0f);
                        jl9.q(null, null, 2131750164, new Object[]{syaVar.t1()}, textView4);
                        linearLayout3.addView(textView4, rwe.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, syaVar.J0, syaVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        alertDialog$Builder4.j(xd6.M0(2131750165, null), new fd() {
                            @Override
                            public final void u(id idVar4, int i192) {
                                byte b2 = r3;
                                ty4[] ty4VarArr2 = ty4VarArr;
                                sya syaVar2 = syaVar;
                                switch (b2) {
                                    case 0:
                                        m01 g = idVar4.g(i192, true, true);
                                        ty4 ty4Var = ty4VarArr2[0];
                                        Objects.requireNonNull(ty4Var);
                                        syaVar2.z2(true, idVar4, g, new iy4(ty4Var, (byte) 1));
                                        return;
                                    default:
                                        m01 g2 = idVar4.g(i192, true, true);
                                        ty4 ty4Var2 = ty4VarArr2[0];
                                        Objects.requireNonNull(ty4Var2);
                                        syaVar2.z2(false, idVar4, g2, new iy4(ty4Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    tn8.y(r5, 2131752562, alertDialog$Builder, r5);
                    return;
                }
                b00.u(null, 2131747550, alertDialog$Builder2, null);
                return;
        }
    }

    public jg(sya syaVar, int i, int i2, int i3, ty4[] ty4VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = syaVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = ty4VarArr;
        this.g = tL_starGiftUnique;
    }
}
