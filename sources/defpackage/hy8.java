package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class hy8 extends Dialog {
    public final RectF E;
    public final g15 F;
    public final lm0 G;
    public Bitmap H;
    public gs5 I;
    public float J;
    public float K;
    public boolean L;
    public final wn3 M;
    public final RectF N;
    public final RectF O;
    public ValueAnimator P;
    public ValueAnimator Q;
    public float R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Runnable V;
    public final int[] W;
    public final e a;
    public final yu8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final fy8 h;
    public final gy8 n;
    public final kuc r;
    public final cwc s;
    public final xt8 w;
    public final TextView x;
    public final Paint y;

    public hy8(final e eVar, yu8 yu8Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), 2131755352);
        String a0;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.E = new RectF();
        g15 g15Var = new g15();
        this.F = g15Var;
        this.I = gs5.e;
        this.M = new wn3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = yu8Var;
        boolean z = user != null && user.id == aec.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !ye7.t1(eVar.getCurrentAccount()).m4.v0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        int[] iArr = new int[2];
        yu8Var.getLocationOnScreen(iArr);
        rectF.set(yu8Var.w);
        rectF.offset(iArr[0], iArr[1]);
        hm.S(getWindow());
        fy8 fy8Var = new fy8(this, getContext());
        this.h = fy8Var;
        gy8 gy8Var = new gy8(this, getContext());
        this.n = gy8Var;
        gy8Var.setAlpha(0.0f);
        fy8Var.addView(gy8Var, dve.c(-1.0f, -1));
        fy8Var.setClipChildren(false);
        fy8Var.setClipToPadding(false);
        fy8Var.setOnClickListener(new uo8(this, (byte) 5));
        ez7 ez7Var = new ez7(this, (byte) 23);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(fy8Var, ez7Var);
        kuc kucVar = new kuc(getContext());
        this.r = kucVar;
        kucVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = nec.r(user);
        Locale locale = Locale.ROOT;
        kucVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            kucVar.setCardNumber(kuc.d(cardVar.address.toUpperCase(locale)));
        }
        kucVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.C(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            kucVar.P.c(q, false, true);
        }
        kucVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final hy8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bd8 bd8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                hy8 hy8Var = this.b;
                switch (b) {
                    case 0:
                        if (!hy8Var.S) {
                            if (hy8Var.e) {
                                ytc.L0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), hy8Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = hy8Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!hy8Var.c) {
                                    bd8Var = null;
                                } else {
                                    bd8Var = new bd8(hy8Var, eVar2, cardVar2, (byte) 13);
                                }
                                ytc.M0(context, currentAccount2, str, false, bd8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!hy8Var.S) {
                            if (hy8Var.e) {
                                hy8Var.V = new su8(eVar2, (byte) 22);
                            } else if (hy8Var.d) {
                                hy8Var.V = new su8(eVar2, (byte) 23);
                            } else if (hy8Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                hy8Var.V = new by8(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            hy8Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        kucVar.setOnClickListener(new x10((byte) 1));
        kucVar.setAlpha(0.0f);
        fy8Var.addView(kucVar, dve.c(-2.0f, -2));
        cwc cwcVar = new cwc(eVar, kucVar, null, cardVar);
        this.s = cwcVar;
        fy8Var.addView(cwcVar, dve.c(-1.0f, -1));
        lm0 lm0Var = new lm0(g15Var, g15Var, g15Var);
        this.G = lm0Var;
        lm0Var.h = new amc(fy8Var);
        lm0Var.i = fy8Var;
        xt8 xt8Var = new xt8(getContext());
        this.w = xt8Var;
        jm0 c = lm0Var.c(xt8Var, new cm0(brb.d6, eVar.getResourceProvider()), false);
        c.r(hm.L(8.0f));
        c.s(hm.L(22.0f));
        xt8Var.setBackground(c);
        s1f.b(xt8Var, 0.02f, 1.2f);
        c61 c61Var = new c61(eVar.getResourceProvider(), getContext(), true);
        c61Var.setUseWrapContent(true);
        c61Var.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        c61Var.setRoundRadius(19);
        CharSequence M0 = nd6.M0(z ? 2131742660 : z2 ? 2131742616 : 2131748998, null);
        if (!z2) {
            c61Var.i(M0, false, true);
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            do2 do2Var = new do2(2131231961, 0);
            do2Var.c(hm.L(20.0f));
            do2Var.y = -1;
            append.setSpan(do2Var, 0, 1, 33);
            c61Var.i(append, false, true);
        }
        c61Var.setStateListAnimator(null);
        xt8Var.addView(c61Var, dve.e(-2, -1, 17));
        xt8Var.setContentDescription(M0);
        xt8Var.setOnClickListener(new View.OnClickListener(this) {
            public final hy8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bd8 bd8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                hy8 hy8Var = this.b;
                switch (b) {
                    case 0:
                        if (!hy8Var.S) {
                            if (hy8Var.e) {
                                ytc.L0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), hy8Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = hy8Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!hy8Var.c) {
                                    bd8Var = null;
                                } else {
                                    bd8Var = new bd8(hy8Var, eVar2, cardVar2, (byte) 13);
                                }
                                ytc.M0(context, currentAccount2, str, false, bd8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!hy8Var.S) {
                            if (hy8Var.e) {
                                hy8Var.V = new su8(eVar2, (byte) 22);
                            } else if (hy8Var.d) {
                                hy8Var.V = new su8(eVar2, (byte) 23);
                            } else if (hy8Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                hy8Var.V = new by8(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            hy8Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        xt8Var.setAlpha(0.0f);
        xt8Var.setVisibility(c() ? 0 : 8);
        fy8Var.addView(xt8Var, dve.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        textView.setLineSpacing(hm.L(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(nd6.M0(2131742642, null));
        } else if (user != null) {
            String k = nec.k(user, true);
            if (new BigDecimal(c.t(cardVar.balance, false)).signum() == 0) {
                a0 = nd6.a0(null, null, 2131742644, k);
            } else {
                a0 = nd6.a0(null, null, 2131742645, k, c.p("Grams", kuc.e(cardVar.balance).toString(), 2131749229).toString().replace(' ', (char) 160));
            }
            textView.setText(ei5.b(a0, textView.getPaint()));
        }
        textView.setVisibility(user != null ? 0 : 8);
        fy8Var.addView(textView, dve.e(-2, -2, 49));
    }

    public final void a(float f) {
        boolean z;
        long j;
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i == 0) {
            if (this.U) {
                return;
            }
            this.U = true;
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        kuc kucVar = this.r;
        kucVar.getClass();
        kucVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new cy8(this, (byte) 1));
        this.P.addListener(new t7(this, f, (byte) 5));
        this.P.start();
    }

    public final void b() {
        if (!this.T) {
            this.T = true;
            this.r.setLayerType(0, null);
            this.b.setEjectProgress(0.0f);
            super.dismiss();
            this.s.p();
            this.F.a(null);
            this.H = null;
            if (this.V != null && this.a.getParentActivity() != null) {
                Runnable runnable = this.V;
                this.V = null;
                hm.c3(runnable);
            }
        }
    }

    public final boolean c() {
        if (!this.c && !this.d && !this.e) {
            return false;
        }
        return true;
    }

    public final void d() {
        int i;
        boolean o = brb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            fy8 fy8Var = this.h;
            if (fy8Var.getWidth() > 0 && fy8Var.getHeight() > 0) {
                o = hm.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) fy8Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) fy8Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(brb.p1(0.41f, i));
    }

    @Override
    public final void dismiss() {
        if (!this.T && !this.S) {
            this.S = true;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.w.setEnabled(false);
            if (this.h.isAttachedToWindow() && this.J != 0.0f) {
                a(0.0f);
            } else {
                b();
            }
        }
    }

    public final void e() {
        float f;
        float f2;
        float interpolation = r53.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float max = Math.max(0.0f, Math.min(1.0f, (this.J - 0.3f) / 0.7f));
        float interpolation2 = r53.h.getInterpolation(max);
        if (this.L) {
            double d = 6.614378f * max;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * max)));
        } else {
            f = interpolation2;
        }
        kuc kucVar = this.r;
        float width = kucVar.getWidth();
        float height = kucVar.getHeight();
        RectF rectF = this.f;
        float max2 = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float R1 = hm.R1(max2, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f3 = centerY - iArr[1];
        float f4 = max2 * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float R12 = hm.R1(centerX, kucVar.getLeft() + f5, f);
        float R13 = hm.R1((f4 * interpolation) + (f3 - (f4 / 2.0f)), kucVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - R12;
        float f10 = f3 - R13;
        float R14 = hm.R1((((sin * f10) + (cos * f9)) / R1) + f5, f5, interpolation2);
        float R15 = hm.R1((((cos * f10) + ((-sin) * f9)) / R1) + f6, f6, interpolation2);
        float f11 = R14 - f5;
        float f12 = R15 - f6;
        kucVar.setPivotX(R14);
        kucVar.setPivotY(R15);
        kucVar.setScaleX(R1);
        kucVar.setScaleY(R1);
        kucVar.setRotation(f8);
        kucVar.setRotationX(35.0f * f7);
        kucVar.setTranslationX((((cos * f11) - (sin * f12)) * R1) + ((R12 - kucVar.getLeft()) - R14));
        kucVar.setTranslationY(bq1.g(cos, f12, sin * f11, R1, (R13 - kucVar.getTop()) - R15));
        if (this.J > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        kucVar.setAlpha(f2);
        kucVar.setUseGyroscope(this.R * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        xt8 xt8Var = this.w;
        xt8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-hm.L(8.0f)) * f13);
        xt8Var.setTranslationY(hm.L(16.0f) * f13);
        xt8Var.setScaleX(hm.R1(0.8f, 1.0f, interpolation2));
        xt8Var.setScaleY(hm.R1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        fy8 fy8Var = this.h;
        setContentView(fy8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        fy8Var.setSystemUiVisibility(1792);
        hm.j3(fy8Var, !brb.I.o());
        hm.n3(window, !brb.I.o());
    }

    @Override
    public final void show() {
        if (!hm.K1(getContext())) {
            return;
        }
        ex9.d(new tl8(this, (byte) 5));
        super.show();
        WeakHashMap weakHashMap = lkc.a;
        bkc.c(this.h);
    }
}
