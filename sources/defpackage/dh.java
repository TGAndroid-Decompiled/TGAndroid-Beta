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
public final class dh implements cnc {
    public final byte a = 0;
    public final int b;
    public final int c;
    public final int d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;

    public dh(int i, int i2, ti tiVar, vi viVar, int i3, ui uiVar) {
        this.b = i;
        this.c = i2;
        this.e = tiVar;
        this.f = viVar;
        this.d = i3;
        this.g = uiVar;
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
                ti tiVar = (ti) callback;
                vi viVar = (vi) obj3;
                ui uiVar = (ui) obj2;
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
                    i2 = tiVar.getValue();
                    i = viVar.getValue();
                } else {
                    i = i5 % 60;
                    i2 = (i5 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                tiVar.setMinValue(i9);
                tiVar.setMaxValue(i11);
                if (i2 > i11) {
                    tiVar.setValue(i11);
                    i2 = i11;
                } else if (i2 < i9) {
                    tiVar.setValue(i9);
                    i2 = i9;
                }
                if (i2 <= i9) {
                    viVar.setMinValue(i8);
                    if (i9 == i11) {
                        i12 = i10;
                    }
                    viVar.setMaxValue(i12);
                } else if (i2 >= i11) {
                    if (i9 != i11) {
                        i8 = 0;
                    }
                    viVar.setMinValue(i8);
                    viVar.setMaxValue(i10);
                } else if (i9 == i11) {
                    viVar.setMinValue(i8);
                    viVar.setMaxValue(i10);
                } else {
                    viVar.setMinValue(0);
                    viVar.setMaxValue(59);
                }
                if (i > viVar.getMaxValue()) {
                    i = viVar.getMaxValue();
                    viVar.setValue(i);
                } else if (i < viVar.getMinValue()) {
                    i = viVar.getMinValue();
                    viVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    tiVar.setValue(i2);
                    viVar.setValue(i);
                }
                uiVar.invalidate();
                return;
            default:
                final v4b v4bVar = (v4b) callback;
                final w25[] w25VarArr = (w25[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    mza mzaVar = new mza(v4bVar, l, w25VarArr, (byte) 1);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = oj7.s1(v4bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = oj7.s1(v4bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(v4bVar.a).sendRequest(tL_channels_getFullChannel, new fs7(v4bVar, mzaVar, (byte) 28));
                            return;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, v4bVar.H0, v4bVar.getContext());
                            String M0 = ki6.M0(2131750211, null);
                            de deVar = alertDialog$Builder2.a;
                            deVar.S = M0;
                            deVar.U = ki6.M0(2131750212, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = oj7.s1(v4bVar.a).X1(l);
                        TLRPC.UserFull Y1 = oj7.s1(v4bVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            o40.w(ki6.a0(null, null, 2131743300, si3.s(l.longValue())), new m41(w25VarArr[0].c, v4bVar.H0), 2131624012, 36);
                            return;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = oj7.s1(v4bVar.a).q1(X1);
                            ConnectionsManager.getInstance(v4bVar.a).sendRequest(tL_users_getFullUser, new jv0(v4bVar, w25VarArr, l, mzaVar, (byte) 21));
                            return;
                        }
                    }
                    mzaVar.run();
                    return;
                } else if (i7 < i6) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, v4bVar.H0, v4bVar.getContext());
                    String M02 = ki6.M0(2131750156, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    deVar2.U = ki6.G(Math.max(1, i5), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, v4bVar.H0, v4bVar.getContext());
                        String M03 = ki6.M0(2131750053, null);
                        de deVar3 = alertDialog$Builder3.a;
                        deVar3.S = M03;
                        deVar3.U = ki6.M0(2131750052, null);
                        String y = c.D(v4bVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(v4bVar.getContext());
                        linearLayout.setOrientation(1);
                        int i13 = 3;
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(v4bVar.getContext());
                            textView.setTypeface(bm.q1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(bm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, bm.M(14.0f), 0, bm.M(14.0f));
                            int i14 = gyb.d5;
                            int u0 = gyb.u0(i14, v4bVar.H0);
                            ShapeDrawable Y = gyb.Y(bm.M(20.0f), gyb.p1(0.045f, u0));
                            ezb K = izb.K(0.045f, i14);
                            cyb cybVar = v4bVar.H0;
                            textView.setBackground(Y);
                            izb.j(textView, Y, K, null, cybVar);
                            int u02 = gyb.u0(gyb.l5, v4bVar.H0);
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
                                    i4 = u0;
                                } else {
                                    i4 = u02;
                                }
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, l3f.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(v4bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        izb.X(textView2, gyb.d5, v4bVar.H0);
                        ss9.p(textView2, 17, null, 2131750057);
                        linearLayout.addView(textView2, l3f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(v4bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i17 = gyb.l5;
                        v4bVar.W0(linearLayout2, 2131232370, 14, i17, ki6.M0(2131745129, null), true);
                        v4bVar.W0(linearLayout2, 2131231962, 15, gyb.xi, ki6.M0(2131742747, null), true);
                        v4bVar.W0(linearLayout2, 2131231835, 14, i17, ki6.M0(2131742723, null), false);
                        linearLayout.addView(linearLayout2, l3f.t(-2, -2, 1, 0, 7, 0, 3));
                        v4bVar.v3 = true;
                        dj2 dj2Var = new dj2(1, v4bVar.H0, v4bVar.getContext());
                        int i18 = gyb.c6;
                        zv9 c0 = gyb.c0(gyb.u0(i18, v4bVar.H0), 7, bm.M(12.0f));
                        ezb M2 = izb.M(i18);
                        cyb cybVar2 = v4bVar.H0;
                        dj2Var.setBackground(c0);
                        izb.j(dj2Var, c0, null, M2, cybVar2);
                        dj2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (ki6.a0) {
                            i13 = 5;
                        }
                        layoutParams.gravity = i13 | 16;
                        dj2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        dj2Var.e(ki6.M0(2131750087, null), "", true, false, false);
                        if (ki6.a0) {
                            i3 = bm.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = bm.M(12.0f);
                        if (ki6.a0) {
                            M = 0;
                        } else {
                            M = bm.M(4.0f);
                        }
                        dj2Var.setPadding(i3, M3, M, bm.M(12.0f));
                        dj2Var.setOnClickListener(new ny8(v4bVar, dj2Var, (byte) 21));
                        linearLayout.addView(dj2Var, l3f.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        deVar3.H = (byte) 20;
                        r4 = 0;
                        alertDialog$Builder3.j(ki6.M0(2131750058, null), new vd() {
                            @Override
                            public final void o(de deVar4, int i19) {
                                byte b2 = r3;
                                w25[] w25VarArr2 = w25VarArr;
                                v4b v4bVar2 = v4bVar;
                                switch (b2) {
                                    case 0:
                                        u11 h = deVar4.h(i19, true, true);
                                        w25 w25Var = w25VarArr2[0];
                                        Objects.requireNonNull(w25Var);
                                        v4bVar2.v2(true, deVar4, h, new l25(w25Var, (byte) 1));
                                        return;
                                    default:
                                        u11 h2 = deVar4.h(i19, true, true);
                                        w25 w25Var2 = w25VarArr2[0];
                                        Objects.requireNonNull(w25Var2);
                                        v4bVar2.v2(false, deVar4, h2, new l25(w25Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(v4bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new v3b(v4bVar.getContext(), tL_starGiftUnique), l3f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(v4bVar.getContext());
                        int i19 = gyb.d5;
                        zu2.s(textView3, i19, v4bVar.H0, 1, 20.0f);
                        textView3.setText(ki6.M0(2131750161, null));
                        linearLayout3.addView(textView3, l3f.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(v4bVar.getContext());
                        izb.X(textView4, i19, v4bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        ss9.q(null, null, 2131750162, new Object[]{v4bVar.o1()}, textView4);
                        linearLayout3.addView(textView4, l3f.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, v4bVar.H0, v4bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        alertDialog$Builder4.j(ki6.M0(2131750163, null), new vd() {
                            @Override
                            public final void o(de deVar4, int i192) {
                                byte b2 = r3;
                                w25[] w25VarArr2 = w25VarArr;
                                v4b v4bVar2 = v4bVar;
                                switch (b2) {
                                    case 0:
                                        u11 h = deVar4.h(i192, true, true);
                                        w25 w25Var = w25VarArr2[0];
                                        Objects.requireNonNull(w25Var);
                                        v4bVar2.v2(true, deVar4, h, new l25(w25Var, (byte) 1));
                                        return;
                                    default:
                                        u11 h2 = deVar4.h(i192, true, true);
                                        w25 w25Var2 = w25VarArr2[0];
                                        Objects.requireNonNull(w25Var2);
                                        v4bVar2.v2(false, deVar4, h2, new l25(w25Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    ft8.z(r4, 2131752564, alertDialog$Builder, r4);
                    return;
                }
                o40.v(null, 2131747473, alertDialog$Builder2, null);
                return;
        }
    }

    public dh(v4b v4bVar, int i, int i2, int i3, w25[] w25VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = v4bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = w25VarArr;
        this.g = tL_starGiftUnique;
    }
}
