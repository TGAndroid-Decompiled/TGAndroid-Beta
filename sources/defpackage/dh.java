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
public final class dh implements cqc {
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
                ti tiVar = (ti) callback;
                vi viVar = (vi) obj3;
                ui uiVar = (ui) obj2;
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
                    i2 = tiVar.getValue();
                    i = viVar.getValue();
                } else {
                    i = i7 % 60;
                    i2 = (i7 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                tiVar.setMinValue(i11);
                tiVar.setMaxValue(i13);
                if (i2 > i13) {
                    tiVar.setValue(i13);
                    i2 = i13;
                } else if (i2 < i11) {
                    tiVar.setValue(i11);
                    i2 = i11;
                }
                if (i2 <= i11) {
                    viVar.setMinValue(i10);
                    if (i11 == i13) {
                        i14 = i12;
                    }
                    viVar.setMaxValue(i14);
                } else if (i2 >= i13) {
                    if (i11 != i13) {
                        i10 = 0;
                    }
                    viVar.setMinValue(i10);
                    viVar.setMaxValue(i12);
                } else if (i11 == i13) {
                    viVar.setMinValue(i10);
                    viVar.setMaxValue(i12);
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
                final o6b o6bVar = (o6b) callback;
                final e35[] e35VarArr = (e35[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    dra draVar = new dra(o6bVar, l, e35VarArr, (byte) 10);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = pk7.u1(o6bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLMethod_channels_getFullChannel tLMethod_channels_getFullChannel = new TLMethod_channels_getFullChannel();
                            tLMethod_channels_getFullChannel.channel = pk7.u1(o6bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(o6bVar.a).sendRequest(tLMethod_channels_getFullChannel, new nwa(o6bVar, draVar, (byte) 3));
                            return;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                            String M0 = wi6.M0(2131750174, null);
                            de deVar = alertDialog$Builder2.a;
                            deVar.S = M0;
                            deVar.U = wi6.M0(2131750175, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User Z1 = pk7.u1(o6bVar.a).Z1(l);
                        TLRPC.UserFull a2 = pk7.u1(o6bVar.a).a2(l.longValue());
                        if (a2 != null && (disallowedGiftsSettings = a2.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            o40.w(wi6.a0(null, null, 2131743219, qi3.s(l.longValue())), new j41(e35VarArr[0].c, o6bVar.H0), 2131624012, 36);
                            return;
                        } else if (a2 == null && Z1 != null) {
                            TLMethod_users_getFullUser tLMethod_users_getFullUser = new TLMethod_users_getFullUser();
                            tLMethod_users_getFullUser.id = pk7.u1(o6bVar.a).s1(Z1);
                            ConnectionsManager.getInstance(o6bVar.a).sendRequest(tLMethod_users_getFullUser, new fv0(o6bVar, e35VarArr, l, draVar, (byte) 22));
                            return;
                        }
                    }
                    draVar.run();
                    return;
                } else if (i9 < i8) {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                    String M02 = wi6.M0(2131750119, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    deVar2.U = wi6.G(Math.max(1, i7), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                } else {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                        String M03 = wi6.M0(2131750016, null);
                        de deVar3 = alertDialog$Builder3.a;
                        deVar3.S = M03;
                        deVar3.U = wi6.M0(2131750015, null);
                        String A = c.F(o6bVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(o6bVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(A)) {
                            TextView textView = new TextView(o6bVar.getContext());
                            textView.setTypeface(bm.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(bm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, bm.M(14.0f), 0, bm.M(14.0f));
                            int i15 = p0c.d5;
                            int u0 = p0c.u0(i15, o6bVar.H0);
                            i3 = 3;
                            ShapeDrawable Z = p0c.Z(bm.M(20.0f), p0c.p1(0.045f, u0));
                            n1c K = r1c.K(0.045f, i15);
                            k0c k0cVar = o6bVar.H0;
                            textView.setBackground(Z);
                            r1c.j(textView, Z, K, null, k0cVar);
                            int u02 = p0c.u0(p0c.l5, o6bVar.H0);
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
                            linearLayout.addView(textView, n6f.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        } else {
                            i3 = 3;
                        }
                        TextView textView2 = new TextView(o6bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        r1c.X(textView2, p0c.d5, o6bVar.H0);
                        nu9.q(textView2, 17, null, 2131750020);
                        linearLayout.addView(textView2, n6f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(o6bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i18 = p0c.l5;
                        o6bVar.Y0(linearLayout2, 2131232374, 14, i18, wi6.M0(2131745079, null), true);
                        o6bVar.Y0(linearLayout2, 2131231966, 15, p0c.xi, wi6.M0(2131742666, null), true);
                        o6bVar.Y0(linearLayout2, 2131231839, 14, i18, wi6.M0(2131742641, null), false);
                        linearLayout.addView(linearLayout2, n6f.t(-2, -2, 1, 0, 7, 0, 3));
                        o6bVar.y3 = true;
                        dj2 dj2Var = new dj2(1, o6bVar.H0, o6bVar.getContext());
                        int i19 = p0c.c6;
                        tx9 d0 = p0c.d0(p0c.u0(i19, o6bVar.H0), 7, bm.M(12.0f));
                        n1c M2 = r1c.M(i19);
                        k0c k0cVar2 = o6bVar.H0;
                        dj2Var.setBackground(d0);
                        r1c.j(dj2Var, d0, null, M2, k0cVar2);
                        dj2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (wi6.a0) {
                            i4 = 5;
                        } else {
                            i4 = i3;
                        }
                        layoutParams.gravity = i4 | 16;
                        dj2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        dj2Var.e(wi6.M0(2131750050, null), "", true, false, false);
                        if (wi6.a0) {
                            i5 = bm.M(4.0f);
                        } else {
                            i5 = 0;
                        }
                        int M3 = bm.M(12.0f);
                        if (wi6.a0) {
                            M = 0;
                        } else {
                            M = bm.M(4.0f);
                        }
                        dj2Var.setPadding(i5, M3, M, bm.M(12.0f));
                        dj2Var.setOnClickListener(new b09(o6bVar, dj2Var, (byte) 21));
                        linearLayout.addView(dj2Var, n6f.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        deVar3.H = (byte) 20;
                        r5 = 0;
                        alertDialog$Builder3.j(wi6.M0(2131750021, null), new vd() {
                            @Override
                            public final void u(de deVar4, int i20) {
                                byte b2 = r3;
                                e35[] e35VarArr2 = e35VarArr;
                                o6b o6bVar2 = o6bVar;
                                switch (b2) {
                                    case 0:
                                        r11 h = deVar4.h(i20, true, true);
                                        e35 e35Var = e35VarArr2[0];
                                        Objects.requireNonNull(e35Var);
                                        o6bVar2.C2(true, deVar4, h, new u25(e35Var, (byte) 1));
                                        return;
                                    default:
                                        r11 h2 = deVar4.h(i20, true, true);
                                        e35 e35Var2 = e35VarArr2[0];
                                        Objects.requireNonNull(e35Var2);
                                        o6bVar2.C2(false, deVar4, h2, new u25(e35Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(o6bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new p5b(o6bVar.getContext(), tL_starGiftUnique), n6f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(o6bVar.getContext());
                        int i20 = p0c.d5;
                        xu2.s(textView3, i20, o6bVar.H0, 1, 20.0f);
                        textView3.setText(wi6.M0(2131750124, null));
                        linearLayout3.addView(textView3, n6f.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(o6bVar.getContext());
                        r1c.X(textView4, i20, o6bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        nu9.r(null, null, 2131750125, new Object[]{o6bVar.r1()}, textView4);
                        linearLayout3.addView(textView4, n6f.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        alertDialog$Builder4.j(wi6.M0(2131750126, null), new vd() {
                            @Override
                            public final void u(de deVar4, int i202) {
                                byte b2 = r3;
                                e35[] e35VarArr2 = e35VarArr;
                                o6b o6bVar2 = o6bVar;
                                switch (b2) {
                                    case 0:
                                        r11 h = deVar4.h(i202, true, true);
                                        e35 e35Var = e35VarArr2[0];
                                        Objects.requireNonNull(e35Var);
                                        o6bVar2.C2(true, deVar4, h, new u25(e35Var, (byte) 1));
                                        return;
                                    default:
                                        r11 h2 = deVar4.h(i202, true, true);
                                        e35 e35Var2 = e35VarArr2[0];
                                        Objects.requireNonNull(e35Var2);
                                        o6bVar2.C2(false, deVar4, h2, new u25(e35Var2, (byte) 1));
                                        return;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    vu8.z(r5, 2131752564, alertDialog$Builder, r5);
                    return;
                }
                o40.v(null, 2131747424, alertDialog$Builder2, null);
                return;
        }
    }

    public dh(o6b o6bVar, int i, int i2, int i3, e35[] e35VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = o6bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = e35VarArr;
        this.g = tL_starGiftUnique;
    }
}
