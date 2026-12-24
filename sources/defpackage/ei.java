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
public final class ei implements kyc {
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
        int i4;
        int i5;
        int M;
        boolean z;
        int i6;
        String str;
        AlertDialog$Builder alertDialog$Builder2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i7 = this.d;
        int i8 = this.c;
        int i9 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                uj ujVar = (uj) callback;
                wj wjVar = (wj) obj3;
                vj vjVar = (vj) obj2;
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
                    i2 = ujVar.getValue();
                    i = wjVar.getValue();
                } else {
                    i = i7 % 60;
                    i2 = (i7 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                ujVar.setMinValue(i11);
                ujVar.setMaxValue(i13);
                if (i2 > i13) {
                    ujVar.setValue(i13);
                    i2 = i13;
                } else if (i2 < i11) {
                    ujVar.setValue(i11);
                    i2 = i11;
                }
                if (i2 <= i11) {
                    wjVar.setMinValue(i10);
                    if (i11 == i13) {
                        i14 = i12;
                    }
                    wjVar.setMaxValue(i14);
                } else if (i2 >= i13) {
                    if (i11 != i13) {
                        i10 = 0;
                    }
                    wjVar.setMinValue(i10);
                    wjVar.setMaxValue(i12);
                } else if (i11 == i13) {
                    wjVar.setMinValue(i10);
                    wjVar.setMaxValue(i12);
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
                final meb mebVar = (meb) callback;
                final g85[] g85VarArr = (g85[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    sta staVar = new sta(mebVar, l, g85VarArr, (byte) 12);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull O0 = pq7.v1(mebVar.a).O0(-l.longValue());
                        if (O0 == null) {
                            TLMethod_channels_getFullChannel tLMethod_channels_getFullChannel = new TLMethod_channels_getFullChannel();
                            tLMethod_channels_getFullChannel.channel = pq7.v1(mebVar.a).i1(-l.longValue());
                            ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_channels_getFullChannel, new f4b(mebVar, staVar, (byte) 3));
                            return;
                        } else if (!O0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
                            String M0 = xo6.M0(2131750141, null);
                            ef efVar = alertDialog$Builder2.a;
                            efVar.V = M0;
                            efVar.X = xo6.M0(2131750142, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User a2 = pq7.v1(mebVar.a).a2(l);
                        TLRPC.UserFull b2 = pq7.v1(mebVar.a).b2(l.longValue());
                        if (b2 != null && (disallowedGiftsSettings = b2.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            y50.w(xo6.a0(null, null, 2131743188, km3.s(l.longValue())), new d61(g85VarArr[0].c, mebVar.K0), 2131624012, 36);
                            return;
                        } else if (b2 == null && a2 != null) {
                            TLMethod_users_getFullUser tLMethod_users_getFullUser = new TLMethod_users_getFullUser();
                            tLMethod_users_getFullUser.id = pq7.v1(mebVar.a).t1(a2);
                            ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_users_getFullUser, new ww0(mebVar, g85VarArr, l, staVar, (byte) 22));
                            return;
                        }
                    }
                    staVar.run();
                    return;
                } else if (i9 < i8) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
                    String M02 = xo6.M0(2131750086, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    efVar2.X = xo6.G(Math.max(1, i7), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
                        String M03 = xo6.M0(2131749983, null);
                        ef efVar3 = alertDialog$Builder3.a;
                        efVar3.V = M03;
                        efVar3.X = xo6.M0(2131749982, null);
                        String A = c.F(mebVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(mebVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(A)) {
                            TextView textView = new TextView(mebVar.getContext());
                            textView.setTypeface(cn.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(cn.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, cn.M(14.0f), 0, cn.M(14.0f));
                            int i15 = l8c.d5;
                            int u0 = l8c.u0(i15, mebVar.K0);
                            i3 = 3;
                            ShapeDrawable Z = l8c.Z(cn.M(20.0f), l8c.q1(0.045f, u0));
                            j9c K = n9c.K(0.045f, i15);
                            h8c h8cVar = mebVar.K0;
                            textView.setBackground(Z);
                            n9c.j(textView, Z, K, null, h8cVar);
                            int u02 = l8c.u0(l8c.l5, mebVar.K0);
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
                            linearLayout.addView(textView, mgf.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        } else {
                            i3 = 3;
                        }
                        TextView textView2 = new TextView(mebVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        n9c.X(textView2, l8c.d5, mebVar.K0);
                        dg9.q(textView2, 17, null, 2131749987);
                        linearLayout.addView(textView2, mgf.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(mebVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i18 = l8c.l5;
                        mebVar.Y0(linearLayout2, 2131232375, 14, i18, xo6.M0(2131745048, null), true);
                        mebVar.Y0(linearLayout2, 2131231967, 15, l8c.xi, xo6.M0(2131742635, null), true);
                        mebVar.Y0(linearLayout2, 2131231840, 14, i18, xo6.M0(2131742610, null), false);
                        linearLayout.addView(linearLayout2, mgf.t(-2, -2, 1, 0, 7, 0, 3));
                        mebVar.B3 = true;
                        jl2 jl2Var = new jl2(1, mebVar.K0, mebVar.getContext());
                        int i19 = l8c.c6;
                        l4a d0 = l8c.d0(l8c.u0(i19, mebVar.K0), 7, cn.M(12.0f));
                        j9c M2 = n9c.M(i19);
                        h8c h8cVar2 = mebVar.K0;
                        jl2Var.setBackground(d0);
                        n9c.j(jl2Var, d0, null, M2, h8cVar2);
                        jl2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jl2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (xo6.a0) {
                            i4 = 5;
                        } else {
                            i4 = i3;
                        }
                        layoutParams.gravity = i4 | 16;
                        jl2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        jl2Var.e(xo6.M0(2131750017, null), "", true, false, false);
                        if (xo6.a0) {
                            i5 = cn.M(4.0f);
                        } else {
                            i5 = 0;
                        }
                        int M3 = cn.M(12.0f);
                        if (xo6.a0) {
                            M = 0;
                        } else {
                            M = cn.M(4.0f);
                        }
                        jl2Var.setPadding(i5, M3, M, cn.M(12.0f));
                        jl2Var.setOnClickListener(new s69(mebVar, jl2Var, (byte) 21));
                        linearLayout.addView(jl2Var, mgf.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        efVar3.K = (byte) 20;
                        r5 = 0;
                        alertDialog$Builder3.j(xo6.M0(2131749988, null), new we() {
                            @Override
                            public final void y(ef efVar4, int i20) {
                                byte b3 = r3;
                                g85[] g85VarArr2 = g85VarArr;
                                meb mebVar2 = mebVar;
                                switch (b3) {
                                    case 0:
                                        l31 h = efVar4.h(i20, true, true);
                                        g85 g85Var = g85VarArr2[0];
                                        Objects.requireNonNull(g85Var);
                                        mebVar2.C2(true, efVar4, h, new w75(g85Var, (byte) 1));
                                        return;
                                    default:
                                        l31 h2 = efVar4.h(i20, true, true);
                                        g85 g85Var2 = g85VarArr2[0];
                                        Objects.requireNonNull(g85Var2);
                                        mebVar2.C2(false, efVar4, h2, new w75(g85Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(mebVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new ndb(mebVar.getContext(), tL_starGiftUnique), mgf.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(mebVar.getContext());
                        int i20 = l8c.d5;
                        rl4.w(textView3, i20, mebVar.K0, 1, 20.0f);
                        textView3.setText(xo6.M0(2131750091, null));
                        linearLayout3.addView(textView3, mgf.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(mebVar.getContext());
                        n9c.X(textView4, i20, mebVar.K0);
                        textView4.setTextSize(1, 16.0f);
                        dg9.r(null, null, 2131750092, new Object[]{mebVar.r1()}, textView4);
                        linearLayout3.addView(textView4, mgf.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        alertDialog$Builder4.j(xo6.M0(2131750093, null), new we() {
                            @Override
                            public final void y(ef efVar4, int i202) {
                                byte b3 = r3;
                                g85[] g85VarArr2 = g85VarArr;
                                meb mebVar2 = mebVar;
                                switch (b3) {
                                    case 0:
                                        l31 h = efVar4.h(i202, true, true);
                                        g85 g85Var = g85VarArr2[0];
                                        Objects.requireNonNull(g85Var);
                                        mebVar2.C2(true, efVar4, h, new w75(g85Var, (byte) 1));
                                        return;
                                    default:
                                        l31 h2 = efVar4.h(i202, true, true);
                                        g85 g85Var2 = g85VarArr2[0];
                                        Objects.requireNonNull(g85Var2);
                                        mebVar2.C2(false, efVar4, h2, new w75(g85Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    j19.z(r5, 2131752532, alertDialog$Builder, r5);
                    return;
                }
                y50.v(null, 2131747393, alertDialog$Builder2, null);
                return;
        }
    }

    public ei(meb mebVar, int i, int i2, int i3, g85[] g85VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = mebVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = g85VarArr;
        this.g = tL_starGiftUnique;
    }
}
