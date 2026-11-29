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
public final class jh implements rfc {
    public final byte a = 0;
    public final int b;
    public final int c;
    public final int d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;

    public jh(int i, int i2, zi ziVar, bj bjVar, int i3, aj ajVar) {
        this.b = i;
        this.c = i2;
        this.e = ziVar;
        this.f = bjVar;
        this.d = i3;
        this.g = ajVar;
    }

    @Override
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r10;
        AlertDialog$Builder alertDialog$Builder;
        int i3;
        int L;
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
                zi ziVar = (zi) callback;
                bj bjVar = (bj) obj3;
                aj ajVar = (aj) obj2;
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
                    i2 = ziVar.getValue();
                    i = bjVar.getValue();
                } else {
                    i = i5 % 60;
                    i2 = (i5 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                ziVar.setMinValue(i9);
                ziVar.setMaxValue(i11);
                if (i2 > i11) {
                    ziVar.setValue(i11);
                    i2 = i11;
                } else if (i2 < i9) {
                    ziVar.setValue(i9);
                    i2 = i9;
                }
                if (i2 <= i9) {
                    bjVar.setMinValue(i8);
                    if (i9 == i11) {
                        i12 = i10;
                    }
                    bjVar.setMaxValue(i12);
                } else if (i2 >= i11) {
                    if (i9 != i11) {
                        i8 = 0;
                    }
                    bjVar.setMinValue(i8);
                    bjVar.setMaxValue(i10);
                } else if (i9 == i11) {
                    bjVar.setMinValue(i8);
                    bjVar.setMaxValue(i10);
                } else {
                    bjVar.setMinValue(0);
                    bjVar.setMaxValue(59);
                }
                if (i > bjVar.getMaxValue()) {
                    i = bjVar.getMaxValue();
                    bjVar.setValue(i);
                } else if (i < bjVar.getMinValue()) {
                    i = bjVar.getMinValue();
                    bjVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    ziVar.setValue(i2);
                    bjVar.setValue(i);
                }
                ajVar.invalidate();
                return;
            default:
                final sxa sxaVar = (sxa) callback;
                final uy4[] uy4VarArr = (uy4[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    cu9 cu9Var = new cu9(sxaVar, l, uy4VarArr, (byte) 20);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull O0 = ye7.t1(sxaVar.a).O0(-l.longValue());
                        if (O0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = ye7.t1(sxaVar.a).i1(-l.longValue());
                            ConnectionsManager.getInstance(sxaVar.a).sendRequest(tL_channels_getFullChannel, new un7(sxaVar, cu9Var, (byte) 29));
                            return;
                        } else if (!O0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, sxaVar.J0, sxaVar.getContext());
                            String M0 = nd6.M0(2131750189, null);
                            ie ieVar = alertDialog$Builder2.a;
                            ieVar.S = M0;
                            ieVar.U = nd6.M0(2131750190, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User Y1 = ye7.t1(sxaVar.a).Y1(l);
                        TLRPC.UserFull Z1 = ye7.t1(sxaVar.a).Z1(l.longValue());
                        if (Z1 != null && (disallowedGiftsSettings = Z1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            b10.v(nd6.a0(null, null, 2131743365, fh3.s(l.longValue())), new d41(uy4VarArr[0].c, sxaVar.J0), 2131624012, 36);
                            return;
                        } else if (Z1 == null && Y1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = ye7.t1(sxaVar.a).r1(Y1);
                            ConnectionsManager.getInstance(sxaVar.a).sendRequest(tL_users_getFullUser, new av0(sxaVar, uy4VarArr, l, cu9Var, (byte) 19));
                            return;
                        }
                    }
                    cu9Var.run();
                    return;
                } else if (i7 < i6) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, sxaVar.J0, sxaVar.getContext());
                    String M02 = nd6.M0(2131750134, null);
                    ie ieVar2 = alertDialog$Builder2.a;
                    ieVar2.S = M02;
                    ieVar2.U = nd6.G(Math.max(1, i5), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, sxaVar.J0, sxaVar.getContext());
                        String M03 = nd6.M0(2131750031, null);
                        ie ieVar3 = alertDialog$Builder3.a;
                        ieVar3.S = M03;
                        ieVar3.U = nd6.M0(2131750030, null);
                        String x = c.C(sxaVar.a).x();
                        LinearLayout linearLayout = new LinearLayout(sxaVar.getContext());
                        linearLayout.setOrientation(1);
                        int i13 = 3;
                        if (!TextUtils.isEmpty(x)) {
                            TextView textView = new TextView(sxaVar.getContext());
                            textView.setTypeface(hm.n1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(hm.L(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, hm.L(14.0f), 0, hm.L(14.0f));
                            int i14 = brb.j5;
                            int v0 = brb.v0(i14, sxaVar.J0);
                            ShapeDrawable b0 = brb.b0(hm.L(20.0f), brb.p1(0.045f, v0));
                            wrb K = asb.K(0.045f, i14);
                            wqb wqbVar = sxaVar.J0;
                            textView.setBackground(b0);
                            asb.j(textView, b0, K, null, wqbVar);
                            int v02 = brb.v0(brb.r5, sxaVar.J0);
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
                            linearLayout.addView(textView, dve.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(sxaVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        asb.X(textView2, brb.j5, sxaVar.J0);
                        mk9.q(textView2, 17, null, 2131750035);
                        linearLayout.addView(textView2, dve.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(sxaVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i17 = brb.r5;
                        sxaVar.c1(linearLayout2, 2131232366, 14, i17, nd6.M0(2131745191, null), true);
                        sxaVar.c1(linearLayout2, 2131231959, 15, brb.Fi, nd6.M0(2131742813, null), true);
                        sxaVar.c1(linearLayout2, 2131231832, 14, i17, nd6.M0(2131742789, null), false);
                        linearLayout.addView(linearLayout2, dve.t(-2, -2, 1, 0, 7, 0, 3));
                        sxaVar.v3 = true;
                        ai2 ai2Var = new ai2(1, sxaVar.J0, sxaVar.getContext());
                        int i18 = brb.i6;
                        hg0 f0 = brb.f0(brb.v0(i18, sxaVar.J0), 7, hm.L(12.0f));
                        wrb M = asb.M(i18);
                        wqb wqbVar2 = sxaVar.J0;
                        ai2Var.setBackground(f0);
                        asb.j(ai2Var, f0, null, M, wqbVar2);
                        ai2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ai2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (nd6.a0) {
                            i13 = 5;
                        }
                        layoutParams.gravity = i13 | 16;
                        ai2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ai2Var.e(nd6.M0(2131750065, null), "", true, false, false);
                        if (nd6.a0) {
                            i3 = hm.L(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int L2 = hm.L(12.0f);
                        if (nd6.a0) {
                            L = 0;
                        } else {
                            L = hm.L(4.0f);
                        }
                        ai2Var.setPadding(i3, L2, L, hm.L(12.0f));
                        ai2Var.setOnClickListener(new y09(sxaVar, ai2Var, (byte) 16));
                        linearLayout.addView(ai2Var, dve.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        ieVar3.H = (byte) 20;
                        r10 = 0;
                        alertDialog$Builder3.j(nd6.M0(2131750036, null), new fe() {
                            @Override
                            public final void v(ie ieVar4, int i19) {
                                byte b2 = r3;
                                uy4[] uy4VarArr2 = uy4VarArr;
                                sxa sxaVar2 = sxaVar;
                                switch (b2) {
                                    case 0:
                                        l11 g = ieVar4.g(i19, true, true);
                                        uy4 uy4Var = uy4VarArr2[0];
                                        Objects.requireNonNull(uy4Var);
                                        sxaVar2.z2(true, ieVar4, g, new jy4(uy4Var, (byte) 1));
                                        return;
                                    default:
                                        l11 g2 = ieVar4.g(i19, true, true);
                                        uy4 uy4Var2 = uy4VarArr2[0];
                                        Objects.requireNonNull(uy4Var2);
                                        sxaVar2.z2(false, ieVar4, g2, new jy4(uy4Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(sxaVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new twa(sxaVar.getContext(), tL_starGiftUnique), dve.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(sxaVar.getContext());
                        int i19 = brb.j5;
                        te4.w(textView3, i19, sxaVar.J0, 1, 20.0f);
                        textView3.setText(nd6.M0(2131750139, null));
                        linearLayout3.addView(textView3, dve.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(sxaVar.getContext());
                        asb.X(textView4, i19, sxaVar.J0);
                        textView4.setTextSize(1, 16.0f);
                        mk9.r(null, null, 2131750140, new Object[]{sxaVar.t1()}, textView4);
                        linearLayout3.addView(textView4, dve.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, sxaVar.J0, sxaVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r10 = 0;
                        alertDialog$Builder4.j(nd6.M0(2131750141, null), new fe() {
                            @Override
                            public final void v(ie ieVar4, int i192) {
                                byte b2 = r3;
                                uy4[] uy4VarArr2 = uy4VarArr;
                                sxa sxaVar2 = sxaVar;
                                switch (b2) {
                                    case 0:
                                        l11 g = ieVar4.g(i192, true, true);
                                        uy4 uy4Var = uy4VarArr2[0];
                                        Objects.requireNonNull(uy4Var);
                                        sxaVar2.z2(true, ieVar4, g, new jy4(uy4Var, (byte) 1));
                                        return;
                                    default:
                                        l11 g2 = ieVar4.g(i192, true, true);
                                        uy4 uy4Var2 = uy4VarArr2[0];
                                        Objects.requireNonNull(uy4Var2);
                                        sxaVar2.z2(false, ieVar4, g2, new jy4(uy4Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    um8.y(r10, 2131752538, alertDialog$Builder, r10);
                    return;
                }
                b10.u(null, 2131747526, alertDialog$Builder2, null);
                return;
        }
    }

    public jh(sxa sxaVar, int i, int i2, int i3, uy4[] uy4VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = sxaVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = uy4VarArr;
        this.g = tL_starGiftUnique;
    }
}
