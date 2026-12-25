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
import org.telegram.tlgen.TLMethod_channels_getFullChannel;
import org.telegram.tlgen.TLMethod_users_getFullUser;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class ei implements cxc {
    public final byte a = 0;
    public final int b;
    public final int c;
    public final int d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;

    public ei(int i, int i2, uj ujVar, wj wjVar, int i3, vj vjVar) {
        this.b = i;
        this.c = i2;
        this.e = ujVar;
        this.f = wjVar;
        this.d = i3;
        this.g = vjVar;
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
                uj ujVar = (uj) callback;
                wj wjVar = (wj) obj3;
                vj vjVar = (vj) obj2;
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
                    i2 = ujVar.getValue();
                    i = wjVar.getValue();
                } else {
                    i = i5 % 60;
                    i2 = (i5 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                ujVar.setMinValue(i9);
                ujVar.setMaxValue(i11);
                if (i2 > i11) {
                    ujVar.setValue(i11);
                    i2 = i11;
                } else if (i2 < i9) {
                    ujVar.setValue(i9);
                    i2 = i9;
                }
                if (i2 <= i9) {
                    wjVar.setMinValue(i8);
                    if (i9 == i11) {
                        i12 = i10;
                    }
                    wjVar.setMaxValue(i12);
                } else if (i2 >= i11) {
                    if (i9 != i11) {
                        i8 = 0;
                    }
                    wjVar.setMinValue(i8);
                    wjVar.setMaxValue(i10);
                } else if (i9 == i11) {
                    wjVar.setMinValue(i8);
                    wjVar.setMaxValue(i10);
                } else {
                    wjVar.setMinValue(0);
                    wjVar.setMaxValue(59);
                }
                if (i > wjVar.getMaxValue()) {
                    i = wjVar.getMaxValue();
                    wjVar.setValue(i);
                } else if (i < wjVar.getMinValue()) {
                    i = wjVar.getMinValue();
                    wjVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    ujVar.setValue(i2);
                    wjVar.setValue(i);
                }
                vjVar.invalidate();
                return;
            default:
                final ndb ndbVar = (ndb) callback;
                final e85[] e85VarArr = (e85[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    pxa pxaVar = new pxa(ndbVar, l, e85VarArr, (byte) 11);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull P0 = cq7.w1(ndbVar.a).P0(-l.longValue());
                        if (P0 == null) {
                            TLMethod_channels_getFullChannel tLMethod_channels_getFullChannel = new TLMethod_channels_getFullChannel();
                            tLMethod_channels_getFullChannel.channel = cq7.w1(ndbVar.a).j1(-l.longValue());
                            ConnectionsManager.getInstance(ndbVar.a).sendRequest(tLMethod_channels_getFullChannel, new g3b(ndbVar, pxaVar, (byte) 2));
                            return;
                        } else if (!P0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, ndbVar.K0, ndbVar.getContext());
                            String M0 = uo6.M0(2131750140, null);
                            ef efVar = alertDialog$Builder2.a;
                            efVar.V = M0;
                            efVar.X = uo6.M0(2131750141, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User b2 = cq7.w1(ndbVar.a).b2(l);
                        TLRPC.UserFull c2 = cq7.w1(ndbVar.a).c2(l.longValue());
                        if (c2 != null && (disallowedGiftsSettings = c2.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            y50.w(uo6.a0(null, null, 2131743191, im3.s(l.longValue())), new b61(e85VarArr[0].c, ndbVar.K0), 2131624012, 36);
                            return;
                        } else if (c2 == null && b2 != null) {
                            TLMethod_users_getFullUser tLMethod_users_getFullUser = new TLMethod_users_getFullUser();
                            tLMethod_users_getFullUser.id = cq7.w1(ndbVar.a).u1(b2);
                            ConnectionsManager.getInstance(ndbVar.a).sendRequest(tLMethod_users_getFullUser, new vw0(ndbVar, e85VarArr, l, pxaVar, (byte) 22));
                            return;
                        }
                    }
                    pxaVar.run();
                    return;
                } else if (i7 < i6) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, ndbVar.K0, ndbVar.getContext());
                    String M02 = uo6.M0(2131750085, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    efVar2.X = uo6.G(Math.max(1, i5), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, ndbVar.K0, ndbVar.getContext());
                        String M03 = uo6.M0(2131749982, null);
                        ef efVar3 = alertDialog$Builder3.a;
                        efVar3.V = M03;
                        efVar3.X = uo6.M0(2131749981, null);
                        String A = c.F(ndbVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(ndbVar.getContext());
                        linearLayout.setOrientation(1);
                        int i13 = 3;
                        if (!TextUtils.isEmpty(A)) {
                            TextView textView = new TextView(ndbVar.getContext());
                            textView.setTypeface(cn.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(cn.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, cn.M(14.0f), 0, cn.M(14.0f));
                            int i14 = d7c.d5;
                            int u0 = d7c.u0(i14, ndbVar.K0);
                            ShapeDrawable Z = d7c.Z(cn.M(20.0f), d7c.q1(0.045f, u0));
                            b8c K = f8c.K(0.045f, i14);
                            z6c z6cVar = ndbVar.K0;
                            textView.setBackground(Z);
                            f8c.j(textView, Z, K, null, z6cVar);
                            int u02 = d7c.u0(d7c.l5, ndbVar.K0);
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
                            linearLayout.addView(textView, eff.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(ndbVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        f8c.X(textView2, d7c.d5, ndbVar.K0);
                        hd9.p(textView2, 17, null, 2131749986);
                        linearLayout.addView(textView2, eff.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(ndbVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i17 = d7c.l5;
                        ndbVar.Y0(linearLayout2, 2131232375, 14, i17, uo6.M0(2131745051, null), true);
                        ndbVar.Y0(linearLayout2, 2131231967, 15, d7c.xi, uo6.M0(2131742638, null), true);
                        ndbVar.Y0(linearLayout2, 2131231840, 14, i17, uo6.M0(2131742613, null), false);
                        linearLayout.addView(linearLayout2, eff.t(-2, -2, 1, 0, 7, 0, 3));
                        ndbVar.B3 = true;
                        hl2 hl2Var = new hl2(1, ndbVar.K0, ndbVar.getContext());
                        int i18 = d7c.c6;
                        k3a d0 = d7c.d0(d7c.u0(i18, ndbVar.K0), 7, cn.M(12.0f));
                        b8c M2 = f8c.M(i18);
                        z6c z6cVar2 = ndbVar.K0;
                        hl2Var.setBackground(d0);
                        f8c.j(hl2Var, d0, null, M2, z6cVar2);
                        hl2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hl2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (uo6.a0) {
                            i13 = 5;
                        }
                        layoutParams.gravity = i13 | 16;
                        hl2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        hl2Var.e(uo6.M0(2131750016, null), "", true, false, false);
                        if (uo6.a0) {
                            i3 = cn.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = cn.M(12.0f);
                        if (uo6.a0) {
                            M = 0;
                        } else {
                            M = cn.M(4.0f);
                        }
                        hl2Var.setPadding(i3, M3, M, cn.M(12.0f));
                        hl2Var.setOnClickListener(new t59(ndbVar, hl2Var, (byte) 21));
                        linearLayout.addView(hl2Var, eff.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        efVar3.K = (byte) 20;
                        r5 = 0;
                        alertDialog$Builder3.j(uo6.M0(2131749987, null), new we() {
                            @Override
                            public final void y(ef efVar4, int i19) {
                                byte b3 = r3;
                                e85[] e85VarArr2 = e85VarArr;
                                ndb ndbVar2 = ndbVar;
                                switch (b3) {
                                    case 0:
                                        j31 h = efVar4.h(i19, true, true);
                                        e85 e85Var = e85VarArr2[0];
                                        Objects.requireNonNull(e85Var);
                                        ndbVar2.C2(true, efVar4, h, new t75(e85Var, (byte) 1));
                                        return;
                                    default:
                                        j31 h2 = efVar4.h(i19, true, true);
                                        e85 e85Var2 = e85VarArr2[0];
                                        Objects.requireNonNull(e85Var2);
                                        ndbVar2.C2(false, efVar4, h2, new t75(e85Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(ndbVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new ocb(ndbVar.getContext(), tL_starGiftUnique), eff.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(ndbVar.getContext());
                        int i19 = d7c.d5;
                        pl4.w(textView3, i19, ndbVar.K0, 1, 20.0f);
                        textView3.setText(uo6.M0(2131750090, null));
                        linearLayout3.addView(textView3, eff.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(ndbVar.getContext());
                        f8c.X(textView4, i19, ndbVar.K0);
                        textView4.setTextSize(1, 16.0f);
                        hd9.q(null, null, 2131750091, new Object[]{ndbVar.r1()}, textView4);
                        linearLayout3.addView(textView4, eff.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, ndbVar.K0, ndbVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        alertDialog$Builder4.j(uo6.M0(2131750092, null), new we() {
                            @Override
                            public final void y(ef efVar4, int i192) {
                                byte b3 = r3;
                                e85[] e85VarArr2 = e85VarArr;
                                ndb ndbVar2 = ndbVar;
                                switch (b3) {
                                    case 0:
                                        j31 h = efVar4.h(i192, true, true);
                                        e85 e85Var = e85VarArr2[0];
                                        Objects.requireNonNull(e85Var);
                                        ndbVar2.C2(true, efVar4, h, new t75(e85Var, (byte) 1));
                                        return;
                                    default:
                                        j31 h2 = efVar4.h(i192, true, true);
                                        e85 e85Var2 = e85VarArr2[0];
                                        Objects.requireNonNull(e85Var2);
                                        ndbVar2.C2(false, efVar4, h2, new t75(e85Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    k09.z(r5, 2131752532, alertDialog$Builder, r5);
                    return;
                }
                y50.v(null, 2131747396, alertDialog$Builder2, null);
                return;
        }
    }

    public ei(ndb ndbVar, int i, int i2, int i3, e85[] e85VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = ndbVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = e85VarArr;
        this.g = tL_starGiftUnique;
    }
}
