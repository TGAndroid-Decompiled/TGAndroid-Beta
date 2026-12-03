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
public final class b19 extends Dialog {
    public final RectF E;
    public final w25 F;
    public final im0 G;
    public Bitmap H;
    public eu5 I;
    public float J;
    public float K;
    public boolean L;
    public final no3 M;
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
    public final sx8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final z09 h;
    public final a19 n;
    public final kxc r;
    public final dzc s;
    public final rw8 w;
    public final TextView x;
    public final Paint y;

    public b19(final e eVar, sx8 sx8Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), 2131755352);
        boolean z;
        boolean z2;
        boolean z3;
        int[] iArr;
        int i;
        int i2;
        int i3;
        String a0;
        int i4;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.E = new RectF();
        w25 w25Var = new w25();
        this.F = w25Var;
        this.I = eu5.e;
        this.M = new no3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = sx8Var;
        if (user != null && user.id == xgc.h(eVar.getCurrentAccount()).e()) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (user != null && !z && yg7.s1(eVar.getCurrentAccount()).l4.w0.f) {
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
        sx8Var.getLocationOnScreen(new int[2]);
        rectF.set(sx8Var.w);
        rectF.offset(iArr[0], iArr[1]);
        ol.T(getWindow());
        z09 z09Var = new z09(this, getContext());
        this.h = z09Var;
        a19 a19Var = new a19(this, getContext());
        this.n = a19Var;
        a19Var.setAlpha(0.0f);
        z09Var.addView(a19Var, sye.c(-1.0f, -1));
        z09Var.setClipChildren(false);
        z09Var.setClipToPadding(false);
        z09Var.setOnClickListener(new ws8(this, (byte) 3));
        h48 h48Var = new h48(this, (byte) 20);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(z09Var, h48Var);
        kxc kxcVar = new kxc(getContext());
        this.r = kxcVar;
        kxcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = lhc.r(user);
        Locale locale = Locale.ROOT;
        kxcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            kxcVar.setCardNumber(kxc.d(cardVar.address.toUpperCase(locale)));
        }
        kxcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            kxcVar.P.c(q, false, true);
        }
        kxcVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final b19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ab8 ab8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                b19 b19Var = this.b;
                switch (b) {
                    case 0:
                        if (!b19Var.S) {
                            if (b19Var.e) {
                                xwc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), b19Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = b19Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!b19Var.c) {
                                    ab8Var = null;
                                } else {
                                    ab8Var = new ab8(b19Var, eVar2, cardVar2, (byte) 18);
                                }
                                xwc.P0(context, currentAccount2, str, false, ab8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!b19Var.S) {
                            if (b19Var.e) {
                                b19Var.V = new mx8(eVar2, (byte) 22);
                            } else if (b19Var.d) {
                                b19Var.V = new mx8(eVar2, (byte) 23);
                            } else if (b19Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                b19Var.V = new v09(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            b19Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        kxcVar.setOnClickListener(new v10((byte) 1));
        kxcVar.setAlpha(0.0f);
        z09Var.addView(kxcVar, sye.c(-2.0f, -2));
        dzc dzcVar = new dzc(eVar, kxcVar, null, cardVar);
        this.s = dzcVar;
        z09Var.addView(dzcVar, sye.c(-1.0f, -1));
        im0 im0Var = new im0(w25Var, w25Var, w25Var);
        this.G = im0Var;
        im0Var.h = new yoc(z09Var);
        im0Var.i = z09Var;
        rw8 rw8Var = new rw8(getContext());
        this.w = rw8Var;
        gm0 c = im0Var.c(rw8Var, new zl0(wtb.d6, eVar.getResourceProvider()), false);
        c.r(ol.M(8.0f));
        c.s(ol.M(22.0f));
        rw8Var.setBackground(c);
        d5f.b(rw8Var, 0.02f, 1.2f);
        a61 a61Var = new a61(eVar.getResourceProvider(), getContext(), true);
        a61Var.setUseWrapContent(true);
        a61Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        a61Var.setRoundRadius(19);
        if (z) {
            i = 2131742678;
        } else if (z2) {
            i = 2131742634;
        } else {
            i = 2131749022;
        }
        CharSequence M0 = of6.M0(i, null);
        if (!z2) {
            a61Var.i(M0, false, true);
            i2 = -1;
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            mo2 mo2Var = new mo2(2131231963, 0);
            mo2Var.c(ol.M(20.0f));
            i2 = -1;
            mo2Var.y = -1;
            append.setSpan(mo2Var, 0, 1, 33);
            a61Var.i(append, false, true);
        }
        a61Var.setStateListAnimator(null);
        rw8Var.addView(a61Var, sye.e(-2, i2, 17));
        rw8Var.setContentDescription(M0);
        rw8Var.setOnClickListener(new View.OnClickListener(this) {
            public final b19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ab8 ab8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                b19 b19Var = this.b;
                switch (b) {
                    case 0:
                        if (!b19Var.S) {
                            if (b19Var.e) {
                                xwc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), b19Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = b19Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!b19Var.c) {
                                    ab8Var = null;
                                } else {
                                    ab8Var = new ab8(b19Var, eVar2, cardVar2, (byte) 18);
                                }
                                xwc.P0(context, currentAccount2, str, false, ab8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!b19Var.S) {
                            if (b19Var.e) {
                                b19Var.V = new mx8(eVar2, (byte) 22);
                            } else if (b19Var.d) {
                                b19Var.V = new mx8(eVar2, (byte) 23);
                            } else if (b19Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                b19Var.V = new v09(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            b19Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        rw8Var.setAlpha(0.0f);
        if (c()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        rw8Var.setVisibility(i3);
        z09Var.addView(rw8Var, sye.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        textView.setLineSpacing(ol.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(of6.M0(2131742660, null));
        } else if (user != null) {
            String k = lhc.k(user, true);
            if (new BigDecimal(c.t(cardVar.balance, false)).signum() == 0) {
                a0 = of6.a0(null, null, 2131742662, k);
            } else {
                a0 = of6.a0(null, null, 2131742663, k, c.x(kxc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160));
            }
            textView.setText(ek5.b(a0, textView.getPaint()));
        }
        if (user != null) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        textView.setVisibility(i4);
        z09Var.addView(textView, sye.e(-2, -2, 49));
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
        kxc kxcVar = this.r;
        kxcVar.getClass();
        kxcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new w09(this, (byte) 1));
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
                ol.d3(runnable);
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
        boolean o = wtb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            z09 z09Var = this.h;
            if (z09Var.getWidth() > 0 && z09Var.getHeight() > 0) {
                o = ol.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) z09Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) z09Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(wtb.p1(0.41f, i));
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
        float interpolation = j63.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float max = Math.max(0.0f, Math.min(1.0f, (this.J - 0.3f) / 0.7f));
        float interpolation2 = j63.h.getInterpolation(max);
        if (this.L) {
            double d = 6.614378f * max;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * max)));
        } else {
            f = interpolation2;
        }
        kxc kxcVar = this.r;
        float width = kxcVar.getWidth();
        float height = kxcVar.getHeight();
        RectF rectF = this.f;
        float max2 = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float S1 = ol.S1(max2, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f3 = centerY - iArr[1];
        float f4 = max2 * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float S12 = ol.S1(centerX, kxcVar.getLeft() + f5, f);
        float S13 = ol.S1((f4 * interpolation) + (f3 - (f4 / 2.0f)), kxcVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - S12;
        float f10 = f3 - S13;
        float S14 = ol.S1((((sin * f10) + (cos * f9)) / S1) + f5, f5, interpolation2);
        float S15 = ol.S1((((cos * f10) + ((-sin) * f9)) / S1) + f6, f6, interpolation2);
        float f11 = S14 - f5;
        float f12 = S15 - f6;
        kxcVar.setPivotX(S14);
        kxcVar.setPivotY(S15);
        kxcVar.setScaleX(S1);
        kxcVar.setScaleY(S1);
        kxcVar.setRotation(f8);
        kxcVar.setRotationX(35.0f * f7);
        kxcVar.setTranslationX((((cos * f11) - (sin * f12)) * S1) + ((S12 - kxcVar.getLeft()) - S14));
        kxcVar.setTranslationY(cq1.g(cos, f12, sin * f11, S1, (S13 - kxcVar.getTop()) - S15));
        if (this.J > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        kxcVar.setAlpha(f2);
        kxcVar.setUseGyroscope(this.R * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        rw8 rw8Var = this.w;
        rw8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-ol.M(8.0f)) * f13);
        rw8Var.setTranslationY(ol.M(16.0f) * f13);
        rw8Var.setScaleX(ol.S1(0.8f, 1.0f, interpolation2));
        rw8Var.setScaleY(ol.S1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        z09 z09Var = this.h;
        setContentView(z09Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        z09Var.setSystemUiVisibility(1792);
        ol.k3(z09Var, !wtb.I.o());
        ol.o3(window, !wtb.I.o());
    }

    @Override
    public final void show() {
        if (!ol.L1(getContext())) {
            return;
        }
        vz9.d(new qn8(this, (byte) 6));
        super.show();
        WeakHashMap weakHashMap = jnc.a;
        zmc.c(this.h);
    }
}
