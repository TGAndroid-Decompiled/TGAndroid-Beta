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
public final class ig implements gfc {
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
                final kxa kxaVar = (kxa) callback;
                final yx4[] yx4VarArr = (yx4[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    hp9 hp9Var = new hp9(kxaVar, l, yx4VarArr, (byte) 26);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = ce7.s1(kxaVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = ce7.s1(kxaVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(kxaVar.a).sendRequest(tL_channels_getFullChannel, new zm7(kxaVar, hp9Var, (byte) 29));
                            return;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, kxaVar.J0, kxaVar.getContext());
                            String M0 = sc6.M0(2131750213, null);
                            hd hdVar = alertDialog$Builder2.a;
                            hdVar.S = M0;
                            hdVar.U = sc6.M0(2131750214, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = ce7.s1(kxaVar.a).X1(l);
                        TLRPC.UserFull Y1 = ce7.s1(kxaVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            b00.v(sc6.a0(null, null, 2131743389, fg3.s(l.longValue())), new e31(yx4VarArr[0].c, kxaVar.J0), 2131624012, 36);
                            return;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = ce7.s1(kxaVar.a).q1(X1);
                            ConnectionsManager.getInstance(kxaVar.a).sendRequest(tL_users_getFullUser, new au0(kxaVar, yx4VarArr, l, hp9Var, (byte) 19));
                            return;
                        }
                    }
                    hp9Var.run();
                    return;
                } else if (i7 < i6) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, kxaVar.J0, kxaVar.getContext());
                    String M02 = sc6.M0(2131750158, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M02;
                    hdVar2.U = sc6.G(Math.max(1, i5), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, kxaVar.J0, kxaVar.getContext());
                        String M03 = sc6.M0(2131750055, null);
                        hd hdVar3 = alertDialog$Builder3.a;
                        hdVar3.S = M03;
                        hdVar3.U = sc6.M0(2131750054, null);
                        String x = c.C(kxaVar.a).x();
                        LinearLayout linearLayout = new LinearLayout(kxaVar.getContext());
                        linearLayout.setOrientation(1);
                        int i13 = 3;
                        if (!TextUtils.isEmpty(x)) {
                            TextView textView = new TextView(kxaVar.getContext());
                            textView.setTypeface(gl.o1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(gl.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, gl.M(14.0f), 0, gl.M(14.0f));
                            int i14 = pqb.j5;
                            int v0 = pqb.v0(i14, kxaVar.J0);
                            ShapeDrawable b0 = pqb.b0(gl.M(20.0f), pqb.p1(0.045f, v0));
                            jrb K = nrb.K(0.045f, i14);
                            kqb kqbVar = kxaVar.J0;
                            textView.setBackground(b0);
                            nrb.j(textView, b0, K, null, kqbVar);
                            int v02 = pqb.v0(pqb.r5, kxaVar.J0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (x.length() + 3) / 4;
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
                                spannableStringBuilder.append((CharSequence) x, i16, Math.min(x.length(), i16 + 4));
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
                            linearLayout.addView(textView, que.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(kxaVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        nrb.X(textView2, pqb.j5, kxaVar.J0);
                        ck9.q(textView2, 17, null, 2131750059);
                        linearLayout.addView(textView2, que.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(kxaVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i17 = pqb.r5;
                        kxaVar.c1(linearLayout2, 2131232368, 14, i17, sc6.M0(2131745215, null), true);
                        kxaVar.c1(linearLayout2, 2131231961, 15, pqb.Fi, sc6.M0(2131742837, null), true);
                        kxaVar.c1(linearLayout2, 2131231834, 14, i17, sc6.M0(2131742813, null), false);
                        linearLayout.addView(linearLayout2, que.t(-2, -2, 1, 0, 7, 0, 3));
                        kxaVar.v3 = true;
                        bh2 bh2Var = new bh2(1, kxaVar.J0, kxaVar.getContext());
                        int i18 = pqb.i6;
                        hf0 f0 = pqb.f0(pqb.v0(i18, kxaVar.J0), 7, gl.M(12.0f));
                        jrb M2 = nrb.M(i18);
                        kqb kqbVar2 = kxaVar.J0;
                        bh2Var.setBackground(f0);
                        nrb.j(bh2Var, f0, null, M2, kqbVar2);
                        bh2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (sc6.a0) {
                            i13 = 5;
                        }
                        layoutParams.gravity = i13 | 16;
                        bh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        bh2Var.e(sc6.M0(2131750089, null), "", true, false, false);
                        if (sc6.a0) {
                            i3 = gl.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = gl.M(12.0f);
                        if (sc6.a0) {
                            M = 0;
                        } else {
                            M = gl.M(4.0f);
                        }
                        bh2Var.setPadding(i3, M3, M, gl.M(12.0f));
                        bh2Var.setOnClickListener(new sz8(kxaVar, bh2Var, (byte) 17));
                        linearLayout.addView(bh2Var, que.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        hdVar3.H = (byte) 20;
                        r5 = 0;
                        alertDialog$Builder3.j(sc6.M0(2131750060, null), new ed() {
                            @Override
                            public final void w(hd hdVar4, int i19) {
                                byte b2 = r3;
                                yx4[] yx4VarArr2 = yx4VarArr;
                                kxa kxaVar2 = kxaVar;
                                switch (b2) {
                                    case 0:
                                        m01 g = hdVar4.g(i19, true, true);
                                        yx4 yx4Var = yx4VarArr2[0];
                                        Objects.requireNonNull(yx4Var);
                                        kxaVar2.z2(true, hdVar4, g, new nx4(yx4Var, (byte) 1));
                                        return;
                                    default:
                                        m01 g2 = hdVar4.g(i19, true, true);
                                        yx4 yx4Var2 = yx4VarArr2[0];
                                        Objects.requireNonNull(yx4Var2);
                                        kxaVar2.z2(false, hdVar4, g2, new nx4(yx4Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(kxaVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new lwa(kxaVar.getContext(), tL_starGiftUnique), que.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(kxaVar.getContext());
                        int i19 = pqb.j5;
                        me4.w(textView3, i19, kxaVar.J0, 1, 20.0f);
                        textView3.setText(sc6.M0(2131750163, null));
                        linearLayout3.addView(textView3, que.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(kxaVar.getContext());
                        nrb.X(textView4, i19, kxaVar.J0);
                        textView4.setTextSize(1, 16.0f);
                        ck9.r(null, null, 2131750164, new Object[]{kxaVar.t1()}, textView4);
                        linearLayout3.addView(textView4, que.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, kxaVar.J0, kxaVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        alertDialog$Builder4.j(sc6.M0(2131750165, null), new ed() {
                            @Override
                            public final void w(hd hdVar4, int i192) {
                                byte b2 = r3;
                                yx4[] yx4VarArr2 = yx4VarArr;
                                kxa kxaVar2 = kxaVar;
                                switch (b2) {
                                    case 0:
                                        m01 g = hdVar4.g(i192, true, true);
                                        yx4 yx4Var = yx4VarArr2[0];
                                        Objects.requireNonNull(yx4Var);
                                        kxaVar2.z2(true, hdVar4, g, new nx4(yx4Var, (byte) 1));
                                        return;
                                    default:
                                        m01 g2 = hdVar4.g(i192, true, true);
                                        yx4 yx4Var2 = yx4VarArr2[0];
                                        Objects.requireNonNull(yx4Var2);
                                        kxaVar2.z2(false, hdVar4, g2, new nx4(yx4Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    km8.y(r5, 2131752562, alertDialog$Builder, r5);
                    return;
                }
                b00.u(null, 2131747550, alertDialog$Builder2, null);
                return;
        }
    }

    public ig(kxa kxaVar, int i, int i2, int i3, yx4[] yx4VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = kxaVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = yx4VarArr;
        this.g = tL_starGiftUnique;
    }
}
