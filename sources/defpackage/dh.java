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
public final class dh implements zmc {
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
                final t4b t4bVar = (t4b) callback;
                final u25[] u25VarArr = (u25[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    kza kzaVar = new kza(t4bVar, l, u25VarArr, (byte) 1);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = mj7.s1(t4bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = mj7.s1(t4bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(t4bVar.a).sendRequest(tL_channels_getFullChannel, new ds7(t4bVar, kzaVar, (byte) 28));
                            return;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, t4bVar.H0, t4bVar.getContext());
                            String M0 = ii6.M0(2131750211, null);
                            de deVar = alertDialog$Builder2.a;
                            deVar.S = M0;
                            deVar.U = ii6.M0(2131750212, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = mj7.s1(t4bVar.a).X1(l);
                        TLRPC.UserFull Y1 = mj7.s1(t4bVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            o40.w(ii6.a0(null, null, 2131743300, si3.s(l.longValue())), new m41(u25VarArr[0].c, t4bVar.H0), 2131624012, 36);
                            return;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = mj7.s1(t4bVar.a).q1(X1);
                            ConnectionsManager.getInstance(t4bVar.a).sendRequest(tL_users_getFullUser, new jv0(t4bVar, u25VarArr, l, kzaVar, (byte) 21));
                            return;
                        }
                    }
                    kzaVar.run();
                    return;
                } else if (i7 < i6) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, t4bVar.H0, t4bVar.getContext());
                    String M02 = ii6.M0(2131750156, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    deVar2.U = ii6.G(Math.max(1, i5), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, t4bVar.H0, t4bVar.getContext());
                        String M03 = ii6.M0(2131750053, null);
                        de deVar3 = alertDialog$Builder3.a;
                        deVar3.S = M03;
                        deVar3.U = ii6.M0(2131750052, null);
                        String y = c.D(t4bVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(t4bVar.getContext());
                        linearLayout.setOrientation(1);
                        int i13 = 3;
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(t4bVar.getContext());
                            textView.setTypeface(bm.q1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(bm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, bm.M(14.0f), 0, bm.M(14.0f));
                            int i14 = eyb.d5;
                            int u0 = eyb.u0(i14, t4bVar.H0);
                            ShapeDrawable Y = eyb.Y(bm.M(20.0f), eyb.p1(0.045f, u0));
                            czb K = gzb.K(0.045f, i14);
                            ayb aybVar = t4bVar.H0;
                            textView.setBackground(Y);
                            gzb.j(textView, Y, K, null, aybVar);
                            int u02 = eyb.u0(eyb.l5, t4bVar.H0);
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
                            linearLayout.addView(textView, j3f.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(t4bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        gzb.X(textView2, eyb.d5, t4bVar.H0);
                        qs9.p(textView2, 17, null, 2131750057);
                        linearLayout.addView(textView2, j3f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(t4bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i17 = eyb.l5;
                        t4bVar.W0(linearLayout2, 2131232370, 14, i17, ii6.M0(2131745129, null), true);
                        t4bVar.W0(linearLayout2, 2131231962, 15, eyb.xi, ii6.M0(2131742747, null), true);
                        t4bVar.W0(linearLayout2, 2131231835, 14, i17, ii6.M0(2131742723, null), false);
                        linearLayout.addView(linearLayout2, j3f.t(-2, -2, 1, 0, 7, 0, 3));
                        t4bVar.v3 = true;
                        dj2 dj2Var = new dj2(1, t4bVar.H0, t4bVar.getContext());
                        int i18 = eyb.c6;
                        xv9 c0 = eyb.c0(eyb.u0(i18, t4bVar.H0), 7, bm.M(12.0f));
                        czb M2 = gzb.M(i18);
                        ayb aybVar2 = t4bVar.H0;
                        dj2Var.setBackground(c0);
                        gzb.j(dj2Var, c0, null, M2, aybVar2);
                        dj2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (ii6.a0) {
                            i13 = 5;
                        }
                        layoutParams.gravity = i13 | 16;
                        dj2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        dj2Var.e(ii6.M0(2131750087, null), "", true, false, false);
                        if (ii6.a0) {
                            i3 = bm.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = bm.M(12.0f);
                        if (ii6.a0) {
                            M = 0;
                        } else {
                            M = bm.M(4.0f);
                        }
                        dj2Var.setPadding(i3, M3, M, bm.M(12.0f));
                        dj2Var.setOnClickListener(new ly8(t4bVar, dj2Var, (byte) 21));
                        linearLayout.addView(dj2Var, j3f.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        deVar3.H = (byte) 20;
                        r4 = 0;
                        alertDialog$Builder3.j(ii6.M0(2131750058, null), new vd() {
                            @Override
                            public final void o(de deVar4, int i19) {
                                byte b2 = r3;
                                u25[] u25VarArr2 = u25VarArr;
                                t4b t4bVar2 = t4bVar;
                                switch (b2) {
                                    case 0:
                                        u11 h = deVar4.h(i19, true, true);
                                        u25 u25Var = u25VarArr2[0];
                                        Objects.requireNonNull(u25Var);
                                        t4bVar2.v2(true, deVar4, h, new j25(u25Var, (byte) 1));
                                        return;
                                    default:
                                        u11 h2 = deVar4.h(i19, true, true);
                                        u25 u25Var2 = u25VarArr2[0];
                                        Objects.requireNonNull(u25Var2);
                                        t4bVar2.v2(false, deVar4, h2, new j25(u25Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(t4bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new t3b(t4bVar.getContext(), tL_starGiftUnique), j3f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(t4bVar.getContext());
                        int i19 = eyb.d5;
                        zu2.s(textView3, i19, t4bVar.H0, 1, 20.0f);
                        textView3.setText(ii6.M0(2131750161, null));
                        linearLayout3.addView(textView3, j3f.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(t4bVar.getContext());
                        gzb.X(textView4, i19, t4bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        qs9.q(null, null, 2131750162, new Object[]{t4bVar.o1()}, textView4);
                        linearLayout3.addView(textView4, j3f.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, t4bVar.H0, t4bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        alertDialog$Builder4.j(ii6.M0(2131750163, null), new vd() {
                            @Override
                            public final void o(de deVar4, int i192) {
                                byte b2 = r3;
                                u25[] u25VarArr2 = u25VarArr;
                                t4b t4bVar2 = t4bVar;
                                switch (b2) {
                                    case 0:
                                        u11 h = deVar4.h(i192, true, true);
                                        u25 u25Var = u25VarArr2[0];
                                        Objects.requireNonNull(u25Var);
                                        t4bVar2.v2(true, deVar4, h, new j25(u25Var, (byte) 1));
                                        return;
                                    default:
                                        u11 h2 = deVar4.h(i192, true, true);
                                        u25 u25Var2 = u25VarArr2[0];
                                        Objects.requireNonNull(u25Var2);
                                        t4bVar2.v2(false, deVar4, h2, new j25(u25Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    dt8.z(r4, 2131752564, alertDialog$Builder, r4);
                    return;
                }
                o40.v(null, 2131747473, alertDialog$Builder2, null);
                return;
        }
    }

    public dh(t4b t4bVar, int i, int i2, int i3, u25[] u25VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = t4bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = u25VarArr;
        this.g = tL_starGiftUnique;
    }
}
