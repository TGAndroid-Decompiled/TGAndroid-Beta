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
public final class dh implements glc {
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
                final h3b h3bVar = (h3b) callback;
                final d25[] d25VarArr = (d25[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    zt9 zt9Var = new zt9(h3bVar, l, d25VarArr, (byte) 28);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = xi7.s1(h3bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = xi7.s1(h3bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(h3bVar.a).sendRequest(tL_channels_getFullChannel, new qr7(h3bVar, zt9Var, (byte) 29));
                            return;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, h3bVar.H0, h3bVar.getContext());
                            String M0 = kh6.M0(2131750214, null);
                            de deVar = alertDialog$Builder2.a;
                            deVar.S = M0;
                            deVar.U = kh6.M0(2131750215, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = xi7.s1(h3bVar.a).X1(l);
                        TLRPC.UserFull Y1 = xi7.s1(h3bVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            k10.v(kh6.a0(null, null, 2131743330, gi3.s(l.longValue())), new m41(d25VarArr[0].c, h3bVar.H0), 2131624012, 36);
                            return;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = xi7.s1(h3bVar.a).q1(X1);
                            ConnectionsManager.getInstance(h3bVar.a).sendRequest(tL_users_getFullUser, new jv0(h3bVar, d25VarArr, l, zt9Var, (byte) 22));
                            return;
                        }
                    }
                    zt9Var.run();
                    return;
                } else if (i7 < i6) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, h3bVar.H0, h3bVar.getContext());
                    String M02 = kh6.M0(2131750159, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    deVar2.U = kh6.G(Math.max(1, i5), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, h3bVar.H0, h3bVar.getContext());
                        String M03 = kh6.M0(2131750056, null);
                        de deVar3 = alertDialog$Builder3.a;
                        deVar3.S = M03;
                        deVar3.U = kh6.M0(2131750055, null);
                        String y = c.D(h3bVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(h3bVar.getContext());
                        linearLayout.setOrientation(1);
                        int i13 = 3;
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(h3bVar.getContext());
                            textView.setTypeface(bm.q1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(bm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, bm.M(14.0f), 0, bm.M(14.0f));
                            int i14 = nwb.j5;
                            int w0 = nwb.w0(i14, h3bVar.H0);
                            ShapeDrawable b0 = nwb.b0(bm.M(20.0f), nwb.r1(0.045f, w0));
                            hxb K = lxb.K(0.045f, i14);
                            iwb iwbVar = h3bVar.H0;
                            textView.setBackground(b0);
                            lxb.j(textView, b0, K, null, iwbVar);
                            int w02 = nwb.w0(nwb.r5, h3bVar.H0);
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
                                    i4 = w0;
                                } else {
                                    i4 = w02;
                                }
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, k1f.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(h3bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        lxb.X(textView2, nwb.j5, h3bVar.H0);
                        op9.q(textView2, 17, null, 2131750060);
                        linearLayout.addView(textView2, k1f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(h3bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i17 = nwb.r5;
                        h3bVar.W0(linearLayout2, 2131232370, 14, i17, kh6.M0(2131745159, null), true);
                        h3bVar.W0(linearLayout2, 2131231962, 15, nwb.Di, kh6.M0(2131742778, null), true);
                        h3bVar.W0(linearLayout2, 2131231835, 14, i17, kh6.M0(2131742754, null), false);
                        linearLayout.addView(linearLayout2, k1f.t(-2, -2, 1, 0, 7, 0, 3));
                        h3bVar.s3 = true;
                        ri2 ri2Var = new ri2(1, h3bVar.H0, h3bVar.getContext());
                        int i18 = nwb.i6;
                        pg0 f0 = nwb.f0(nwb.w0(i18, h3bVar.H0), 7, bm.M(12.0f));
                        hxb M2 = lxb.M(i18);
                        iwb iwbVar2 = h3bVar.H0;
                        ri2Var.setBackground(f0);
                        lxb.j(ri2Var, f0, null, M2, iwbVar2);
                        ri2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ri2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (kh6.a0) {
                            i13 = 5;
                        }
                        layoutParams.gravity = i13 | 16;
                        ri2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ri2Var.e(kh6.M0(2131750090, null), "", true, false, false);
                        if (kh6.a0) {
                            i3 = bm.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = bm.M(12.0f);
                        if (kh6.a0) {
                            M = 0;
                        } else {
                            M = bm.M(4.0f);
                        }
                        ri2Var.setPadding(i3, M3, M, bm.M(12.0f));
                        ri2Var.setOnClickListener(new px8(h3bVar, ri2Var, (byte) 21));
                        linearLayout.addView(ri2Var, k1f.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        deVar3.H = (byte) 20;
                        r4 = 0;
                        alertDialog$Builder3.j(kh6.M0(2131750061, null), new vd() {
                            @Override
                            public final void m(de deVar4, int i19) {
                                byte b2 = r3;
                                d25[] d25VarArr2 = d25VarArr;
                                h3b h3bVar2 = h3bVar;
                                switch (b2) {
                                    case 0:
                                        u11 h = deVar4.h(i19, true, true);
                                        d25 d25Var = d25VarArr2[0];
                                        Objects.requireNonNull(d25Var);
                                        h3bVar2.u2(true, deVar4, h, new s15(d25Var, (byte) 1));
                                        return;
                                    default:
                                        u11 h2 = deVar4.h(i19, true, true);
                                        d25 d25Var2 = d25VarArr2[0];
                                        Objects.requireNonNull(d25Var2);
                                        h3bVar2.u2(false, deVar4, h2, new s15(d25Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(h3bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new i2b(h3bVar.getContext(), tL_starGiftUnique), k1f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(h3bVar.getContext());
                        int i19 = nwb.j5;
                        bh4.w(textView3, i19, h3bVar.H0, 1, 20.0f);
                        textView3.setText(kh6.M0(2131750164, null));
                        linearLayout3.addView(textView3, k1f.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(h3bVar.getContext());
                        lxb.X(textView4, i19, h3bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        op9.r(null, null, 2131750165, new Object[]{h3bVar.n1()}, textView4);
                        linearLayout3.addView(textView4, k1f.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, h3bVar.H0, h3bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        alertDialog$Builder4.j(kh6.M0(2131750166, null), new vd() {
                            @Override
                            public final void m(de deVar4, int i192) {
                                byte b2 = r3;
                                d25[] d25VarArr2 = d25VarArr;
                                h3b h3bVar2 = h3bVar;
                                switch (b2) {
                                    case 0:
                                        u11 h = deVar4.h(i192, true, true);
                                        d25 d25Var = d25VarArr2[0];
                                        Objects.requireNonNull(d25Var);
                                        h3bVar2.u2(true, deVar4, h, new s15(d25Var, (byte) 1));
                                        return;
                                    default:
                                        u11 h2 = deVar4.h(i192, true, true);
                                        d25 d25Var2 = d25VarArr2[0];
                                        Objects.requireNonNull(d25Var2);
                                        h3bVar2.u2(false, deVar4, h2, new s15(d25Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    js8.y(r4, 2131752563, alertDialog$Builder, r4);
                    return;
                }
                k10.u(null, 2131747497, alertDialog$Builder2, null);
                return;
        }
    }

    public dh(h3b h3bVar, int i, int i2, int i3, d25[] d25VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = h3bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = d25VarArr;
        this.g = tL_starGiftUnique;
    }
}
