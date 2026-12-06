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
public final class s29 extends Dialog {
    public final RectF E;
    public final m35 F;
    public final nm0 G;
    public Bitmap H;
    public uu5 I;
    public float J;
    public float K;
    public boolean L;
    public final uo3 M;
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
    public final lz8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final q29 h;
    public final r29 n;
    public final jzc r;
    public final a1d s;
    public final gy8 w;
    public final TextView x;
    public final Paint y;

    public s29(final e eVar, lz8 lz8Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), 2131755352);
        boolean z;
        boolean z2;
        boolean z3;
        int[] iArr;
        int i;
        int i2;
        String a0;
        int i3;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.E = new RectF();
        m35 m35Var = new m35();
        this.F = m35Var;
        this.I = uu5.e;
        this.M = new uo3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = lz8Var;
        if (user != null && user.id == uic.h(eVar.getCurrentAccount()).e()) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (user != null && !z && qh7.s1(eVar.getCurrentAccount()).n4.x0.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        if (user != null && !z && !z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.d = z3;
        lz8Var.getLocationOnScreen(new int[2]);
        rectF.set(lz8Var.w);
        rectF.offset(iArr[0], iArr[1]);
        ul.T(getWindow());
        q29 q29Var = new q29(this, getContext());
        this.h = q29Var;
        r29 r29Var = new r29(this, getContext());
        this.n = r29Var;
        r29Var.setAlpha(0.0f);
        q29Var.addView(r29Var, n0f.c(-1.0f, -1));
        q29Var.setClipChildren(false);
        q29Var.setClipToPadding(false);
        q29Var.setOnClickListener(new gu8(this, (byte) 4));
        z58 z58Var = new z58(this, (byte) 20);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(q29Var, z58Var);
        jzc jzcVar = new jzc(getContext());
        this.r = jzcVar;
        jzcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = ijc.r(user);
        Locale locale = Locale.ROOT;
        jzcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            jzcVar.setCardNumber(jzc.d(cardVar.address.toUpperCase(locale)));
        }
        jzcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            jzcVar.P.c(q, false, true);
        }
        jzcVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final s29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ic8 ic8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                s29 s29Var = this.b;
                switch (b) {
                    case 0:
                        if (!s29Var.S) {
                            if (s29Var.e) {
                                wyc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), s29Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = s29Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!s29Var.c) {
                                    ic8Var = null;
                                } else {
                                    ic8Var = new ic8(s29Var, eVar2, cardVar2, (byte) 19);
                                }
                                wyc.P0(context, currentAccount2, str, false, ic8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!s29Var.S) {
                            if (s29Var.e) {
                                s29Var.V = new ez8(eVar2, (byte) 2);
                            } else if (s29Var.d) {
                                s29Var.V = new ez8(eVar2, (byte) 3);
                            } else if (s29Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                s29Var.V = new m29(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            s29Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        jzcVar.setOnClickListener(new b20((byte) 1));
        jzcVar.setAlpha(0.0f);
        q29Var.addView(jzcVar, n0f.c(-2.0f, -2));
        a1d a1dVar = new a1d(eVar, jzcVar, null, cardVar);
        this.s = a1dVar;
        q29Var.addView(a1dVar, n0f.c(-1.0f, -1));
        nm0 nm0Var = new nm0(m35Var, m35Var, m35Var);
        this.G = nm0Var;
        nm0Var.h = new wqc(q29Var);
        nm0Var.i = q29Var;
        gy8 gy8Var = new gy8(getContext());
        this.w = gy8Var;
        lm0 c = nm0Var.c(gy8Var, new em0(svb.d6, eVar.getResourceProvider()), false);
        c.r(ul.M(8.0f));
        c.s(ul.M(22.0f));
        gy8Var.setBackground(c);
        b7f.b(gy8Var, 0.02f, 1.2f);
        g61 g61Var = new g61(eVar.getResourceProvider(), getContext(), true);
        g61Var.setUseWrapContent(true);
        g61Var.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        g61Var.setRoundRadius(19);
        if (z) {
            i = 2131742634;
        } else if (z2) {
            i = 2131742590;
        } else {
            i = 2131749023;
        }
        CharSequence M0 = fg6.M0(i, null);
        if (!z2) {
            g61Var.i(M0, false, true);
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            ro2 ro2Var = new ro2(2131231963, 0);
            ro2Var.c(ul.M(20.0f));
            ro2Var.y = -1;
            append.setSpan(ro2Var, 0, 1, 33);
            g61Var.i(append, false, true);
        }
        g61Var.setStateListAnimator(null);
        gy8Var.addView(g61Var, n0f.e(-2, -1, 17));
        gy8Var.setContentDescription(M0);
        gy8Var.setOnClickListener(new View.OnClickListener(this) {
            public final s29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ic8 ic8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                s29 s29Var = this.b;
                switch (b) {
                    case 0:
                        if (!s29Var.S) {
                            if (s29Var.e) {
                                wyc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), s29Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = s29Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!s29Var.c) {
                                    ic8Var = null;
                                } else {
                                    ic8Var = new ic8(s29Var, eVar2, cardVar2, (byte) 19);
                                }
                                wyc.P0(context, currentAccount2, str, false, ic8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!s29Var.S) {
                            if (s29Var.e) {
                                s29Var.V = new ez8(eVar2, (byte) 2);
                            } else if (s29Var.d) {
                                s29Var.V = new ez8(eVar2, (byte) 3);
                            } else if (s29Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                s29Var.V = new m29(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            s29Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        gy8Var.setAlpha(0.0f);
        if (c()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        gy8Var.setVisibility(i2);
        q29Var.addView(gy8Var, n0f.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        textView.setLineSpacing(ul.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(fg6.M0(2131742616, null));
        } else if (user != null) {
            String k = ijc.k(user, true);
            if (new BigDecimal(c.t(cardVar.balance, false)).signum() == 0) {
                a0 = fg6.a0(null, null, 2131742618, k);
            } else {
                a0 = fg6.a0(null, null, 2131742619, k, c.x(jzc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160));
            }
            textView.setText(uk5.b(a0, textView.getPaint()));
        }
        if (user != null) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        q29Var.addView(textView, n0f.e(-2, -2, 49));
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
        jzc jzcVar = this.r;
        jzcVar.getClass();
        jzcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new n29(this, (byte) 1));
        this.P.addListener(new v7(this, f, (byte) 5));
        this.P.start();
    }

    public final void b() {
        if (!this.T) {
            this.T = true;
            this.r.setLayerType(0, null);
            this.b.setEjectProgress(0.0f);
            super.dismiss();
            this.s.p();
            this.F.b(null);
            this.H = null;
            if (this.V != null && this.a.getParentActivity() != null) {
                Runnable runnable = this.V;
                this.V = null;
                ul.e3(runnable);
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
        boolean o = svb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            q29 q29Var = this.h;
            if (q29Var.getWidth() > 0 && q29Var.getHeight() > 0) {
                o = ul.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) q29Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) q29Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(svb.r1(0.41f, i));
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
        float interpolation = n63.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float h = gu2.h(this.J, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = n63.h.getInterpolation(h);
        if (this.L) {
            double d = 6.614378f * h;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * h)));
        } else {
            f = interpolation2;
        }
        jzc jzcVar = this.r;
        float width = jzcVar.getWidth();
        float height = jzcVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float T1 = ul.T1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f3 = centerY - iArr[1];
        float f4 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float T12 = ul.T1(centerX, jzcVar.getLeft() + f5, f);
        float T13 = ul.T1((f4 * interpolation) + (f3 - (f4 / 2.0f)), jzcVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - T12;
        float f10 = f3 - T13;
        float T14 = ul.T1((((sin * f10) + (cos * f9)) / T1) + f5, f5, interpolation2);
        float T15 = ul.T1((((cos * f10) + ((-sin) * f9)) / T1) + f6, f6, interpolation2);
        float f11 = T14 - f5;
        float f12 = T15 - f6;
        jzcVar.setPivotX(T14);
        jzcVar.setPivotY(T15);
        jzcVar.setScaleX(T1);
        jzcVar.setScaleY(T1);
        jzcVar.setRotation(f8);
        jzcVar.setRotationX(35.0f * f7);
        jzcVar.setTranslationX((((cos * f11) - (sin * f12)) * T1) + ((T12 - jzcVar.getLeft()) - T14));
        jzcVar.setTranslationY(iq1.i(cos, f12, sin * f11, T1, (T13 - jzcVar.getTop()) - T15));
        if (this.J > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        jzcVar.setAlpha(f2);
        jzcVar.setUseGyroscope(this.R * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        gy8 gy8Var = this.w;
        gy8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-ul.M(8.0f)) * f13);
        gy8Var.setTranslationY(ul.M(16.0f) * f13);
        gy8Var.setScaleX(ul.T1(0.8f, 1.0f, interpolation2));
        gy8Var.setScaleY(ul.T1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        q29 q29Var = this.h;
        setContentView(q29Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        q29Var.setSystemUiVisibility(1792);
        ul.l3(q29Var, !svb.I.o());
        ul.p3(window, !svb.I.o());
    }

    @Override
    public final void show() {
        if (!ul.M1(getContext())) {
            return;
        }
        o1a.d(new hp8(this, (byte) 7));
        super.show();
        WeakHashMap weakHashMap = gpc.a;
        woc.c(this.h);
    }
}
