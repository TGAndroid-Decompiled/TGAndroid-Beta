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
public final class ig implements shc {
    public final byte a = 0;
    public final int b;
    public final int c;
    public final int d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;

    public ig(int i, int i2, yh yhVar, ai aiVar, int i3, zh zhVar) {
        this.b = i;
        this.c = i2;
        this.e = yhVar;
        this.f = aiVar;
        this.d = i3;
        this.g = zhVar;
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
                yh yhVar = (yh) callback;
                ai aiVar = (ai) obj3;
                zh zhVar = (zh) obj2;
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
                    i2 = yhVar.getValue();
                    i = aiVar.getValue();
                } else {
                    i = i5 % 60;
                    i2 = (i5 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                yhVar.setMinValue(i9);
                yhVar.setMaxValue(i11);
                if (i2 > i11) {
                    yhVar.setValue(i11);
                    i2 = i11;
                } else if (i2 < i9) {
                    yhVar.setValue(i9);
                    i2 = i9;
                }
                if (i2 <= i9) {
                    aiVar.setMinValue(i8);
                    if (i9 == i11) {
                        i12 = i10;
                    }
                    aiVar.setMaxValue(i12);
                } else if (i2 >= i11) {
                    if (i9 != i11) {
                        i8 = 0;
                    }
                    aiVar.setMinValue(i8);
                    aiVar.setMaxValue(i10);
                } else if (i9 == i11) {
                    aiVar.setMinValue(i8);
                    aiVar.setMaxValue(i10);
                } else {
                    aiVar.setMinValue(0);
                    aiVar.setMaxValue(59);
                }
                if (i > aiVar.getMaxValue()) {
                    i = aiVar.getMaxValue();
                    aiVar.setValue(i);
                } else if (i < aiVar.getMinValue()) {
                    i = aiVar.getMinValue();
                    aiVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    yhVar.setValue(i2);
                    aiVar.setValue(i);
                }
                zhVar.invalidate();
                return;
            default:
                final wza wzaVar = (wza) callback;
                final qz4[] qz4VarArr = (qz4[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    os9 os9Var = new os9(wzaVar, l, qz4VarArr, (byte) 25);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = fg7.s1(wzaVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = fg7.s1(wzaVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(wzaVar.a).sendRequest(tL_channels_getFullChannel, new bp7(wzaVar, os9Var, (byte) 29));
                            return;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, wzaVar.H0, wzaVar.getContext());
                            String M0 = ve6.M0(2131750213, null);
                            hd hdVar = alertDialog$Builder2.a;
                            hdVar.S = M0;
                            hdVar.U = ve6.M0(2131750214, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = fg7.s1(wzaVar.a).X1(l);
                        TLRPC.UserFull Y1 = fg7.s1(wzaVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            m00.v(ve6.a0(null, null, 2131743389, bh3.s(l.longValue())), new p31(qz4VarArr[0].c, wzaVar.H0), 2131624012, 36);
                            return;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = fg7.s1(wzaVar.a).q1(X1);
                            ConnectionsManager.getInstance(wzaVar.a).sendRequest(tL_users_getFullUser, new mu0(wzaVar, qz4VarArr, l, os9Var, (byte) 19));
                            return;
                        }
                    }
                    os9Var.run();
                    return;
                } else if (i7 < i6) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, wzaVar.H0, wzaVar.getContext());
                    String M02 = ve6.M0(2131750158, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M02;
                    hdVar2.U = ve6.G(Math.max(1, i5), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wzaVar.H0, wzaVar.getContext());
                        String M03 = ve6.M0(2131750055, null);
                        hd hdVar3 = alertDialog$Builder3.a;
                        hdVar3.S = M03;
                        hdVar3.U = ve6.M0(2131750054, null);
                        String y = c.D(wzaVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(wzaVar.getContext());
                        linearLayout.setOrientation(1);
                        int i13 = 3;
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(wzaVar.getContext());
                            textView.setTypeface(gl.o1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(gl.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, gl.M(14.0f), 0, gl.M(14.0f));
                            int i14 = ctb.j5;
                            int v0 = ctb.v0(i14, wzaVar.H0);
                            ShapeDrawable b0 = ctb.b0(gl.M(20.0f), ctb.p1(0.045f, v0));
                            wtb K = aub.K(0.045f, i14);
                            ysb ysbVar = wzaVar.H0;
                            textView.setBackground(b0);
                            aub.j(textView, b0, K, null, ysbVar);
                            int v02 = ctb.v0(ctb.r5, wzaVar.H0);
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
                            linearLayout.addView(textView, uxe.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(wzaVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        aub.X(textView2, ctb.j5, wzaVar.H0);
                        mm9.p(textView2, 17, null, 2131750059);
                        linearLayout.addView(textView2, uxe.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(wzaVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i17 = ctb.r5;
                        wzaVar.W0(linearLayout2, 2131232368, 14, i17, ve6.M0(2131745215, null), true);
                        wzaVar.W0(linearLayout2, 2131231961, 15, ctb.Fi, ve6.M0(2131742837, null), true);
                        wzaVar.W0(linearLayout2, 2131231834, 14, i17, ve6.M0(2131742813, null), false);
                        linearLayout.addView(linearLayout2, uxe.t(-2, -2, 1, 0, 7, 0, 3));
                        wzaVar.r3 = true;
                        vh2 vh2Var = new vh2(1, wzaVar.H0, wzaVar.getContext());
                        int i18 = ctb.i6;
                        rf0 f0 = ctb.f0(ctb.v0(i18, wzaVar.H0), 7, gl.M(12.0f));
                        wtb M2 = aub.M(i18);
                        ysb ysbVar2 = wzaVar.H0;
                        vh2Var.setBackground(f0);
                        aub.j(vh2Var, f0, null, M2, ysbVar2);
                        vh2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vh2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (ve6.a0) {
                            i13 = 5;
                        }
                        layoutParams.gravity = i13 | 16;
                        vh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        vh2Var.e(ve6.M0(2131750089, null), "", true, false, false);
                        if (ve6.a0) {
                            i3 = gl.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = gl.M(12.0f);
                        if (ve6.a0) {
                            M = 0;
                        } else {
                            M = gl.M(4.0f);
                        }
                        vh2Var.setPadding(i3, M3, M, gl.M(12.0f));
                        vh2Var.setOnClickListener(new e29(wzaVar, vh2Var, (byte) 18));
                        linearLayout.addView(vh2Var, uxe.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        hdVar3.H = (byte) 20;
                        r4 = 0;
                        alertDialog$Builder3.j(ve6.M0(2131750060, null), new ed() {
                            @Override
                            public final void r(hd hdVar4, int i19) {
                                byte b2 = r3;
                                qz4[] qz4VarArr2 = qz4VarArr;
                                wza wzaVar2 = wzaVar;
                                switch (b2) {
                                    case 0:
                                        x01 g = hdVar4.g(i19, true, true);
                                        qz4 qz4Var = qz4VarArr2[0];
                                        Objects.requireNonNull(qz4Var);
                                        wzaVar2.t2(true, hdVar4, g, new fz4(qz4Var, (byte) 1));
                                        return;
                                    default:
                                        x01 g2 = hdVar4.g(i19, true, true);
                                        qz4 qz4Var2 = qz4VarArr2[0];
                                        Objects.requireNonNull(qz4Var2);
                                        wzaVar2.t2(false, hdVar4, g2, new fz4(qz4Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(wzaVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new xya(wzaVar.getContext(), tL_starGiftUnique), uxe.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(wzaVar.getContext());
                        int i19 = ctb.j5;
                        of4.x(textView3, i19, wzaVar.H0, 1, 20.0f);
                        textView3.setText(ve6.M0(2131750163, null));
                        linearLayout3.addView(textView3, uxe.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(wzaVar.getContext());
                        aub.X(textView4, i19, wzaVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        mm9.q(null, null, 2131750164, new Object[]{wzaVar.n1()}, textView4);
                        linearLayout3.addView(textView4, uxe.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, wzaVar.H0, wzaVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        alertDialog$Builder4.j(ve6.M0(2131750165, null), new ed() {
                            @Override
                            public final void r(hd hdVar4, int i192) {
                                byte b2 = r3;
                                qz4[] qz4VarArr2 = qz4VarArr;
                                wza wzaVar2 = wzaVar;
                                switch (b2) {
                                    case 0:
                                        x01 g = hdVar4.g(i192, true, true);
                                        qz4 qz4Var = qz4VarArr2[0];
                                        Objects.requireNonNull(qz4Var);
                                        wzaVar2.t2(true, hdVar4, g, new fz4(qz4Var, (byte) 1));
                                        return;
                                    default:
                                        x01 g2 = hdVar4.g(i192, true, true);
                                        qz4 qz4Var2 = qz4VarArr2[0];
                                        Objects.requireNonNull(qz4Var2);
                                        wzaVar2.t2(false, hdVar4, g2, new fz4(qz4Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    yo8.y(r4, 2131752562, alertDialog$Builder, r4);
                    return;
                }
                m00.u(null, 2131747550, alertDialog$Builder2, null);
                return;
        }
    }

    public ig(wza wzaVar, int i, int i2, int i3, qz4[] qz4VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = wzaVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = qz4VarArr;
        this.g = tL_starGiftUnique;
    }
}
