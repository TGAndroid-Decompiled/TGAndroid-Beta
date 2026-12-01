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
public final class h09 extends Dialog {
    public final RectF E;
    public final c25 F;
    public final wl0 G;
    public Bitmap H;
    public kt5 I;
    public float J;
    public float K;
    public boolean L;
    public final un3 M;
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
    public final yw8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final f09 h;
    public final g09 n;
    public final lwc r;
    public final eyc s;
    public final xv8 w;
    public final TextView x;
    public final Paint y;

    public h09(final e eVar, yw8 yw8Var, TLRPC.User user, final TL_wallet.card cardVar) {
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
        c25 c25Var = new c25();
        this.F = c25Var;
        this.I = kt5.e;
        this.M = new un3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = yw8Var;
        if (user != null && user.id == yfc.h(eVar.getCurrentAccount()).e()) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (user != null && !z && fg7.s1(eVar.getCurrentAccount()).l4.v0.f) {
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
        yw8Var.getLocationOnScreen(new int[2]);
        rectF.set(yw8Var.w);
        rectF.offset(iArr[0], iArr[1]);
        gl.T(getWindow());
        f09 f09Var = new f09(this, getContext());
        this.h = f09Var;
        g09 g09Var = new g09(this, getContext());
        this.n = g09Var;
        g09Var.setAlpha(0.0f);
        f09Var.addView(g09Var, rxe.c(-1.0f, -1));
        f09Var.setClipChildren(false);
        f09Var.setClipToPadding(false);
        f09Var.setOnClickListener(new ds8(this, (byte) 3));
        a38 a38Var = new a38(this, (byte) 21);
        WeakHashMap weakHashMap = imc.a;
        amc.i(f09Var, a38Var);
        lwc lwcVar = new lwc(getContext());
        this.r = lwcVar;
        lwcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = lgc.r(user);
        Locale locale = Locale.ROOT;
        lwcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            lwcVar.setCardNumber(lwc.d(cardVar.address.toUpperCase(locale)));
        }
        lwcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            lwcVar.P.c(q, false, true);
        }
        lwcVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final h09 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ma8 ma8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                h09 h09Var = this.b;
                switch (b) {
                    case 0:
                        if (!h09Var.S) {
                            if (h09Var.e) {
                                zvc.N0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), h09Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = h09Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!h09Var.c) {
                                    ma8Var = null;
                                } else {
                                    ma8Var = new ma8(h09Var, eVar2, cardVar2, (byte) 17);
                                }
                                zvc.O0(context, currentAccount2, str, false, ma8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!h09Var.S) {
                            if (h09Var.e) {
                                h09Var.V = new sw8(eVar2, (byte) 22);
                            } else if (h09Var.d) {
                                h09Var.V = new sw8(eVar2, (byte) 23);
                            } else if (h09Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                h09Var.V = new b09(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            h09Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        lwcVar.setOnClickListener(new i10((byte) 1));
        lwcVar.setAlpha(0.0f);
        f09Var.addView(lwcVar, rxe.c(-2.0f, -2));
        eyc eycVar = new eyc(eVar, lwcVar, null, cardVar);
        this.s = eycVar;
        f09Var.addView(eycVar, rxe.c(-1.0f, -1));
        wl0 wl0Var = new wl0(c25Var, c25Var, c25Var);
        this.G = wl0Var;
        wl0Var.h = new xnc(f09Var);
        wl0Var.i = f09Var;
        xv8 xv8Var = new xv8(getContext());
        this.w = xv8Var;
        ul0 c = wl0Var.c(xv8Var, new nl0(zsb.d6, eVar.getResourceProvider()), false);
        c.r(gl.M(8.0f));
        c.s(gl.M(22.0f));
        xv8Var.setBackground(c);
        c4f.b(xv8Var, 0.02f, 1.2f);
        o51 o51Var = new o51(eVar.getResourceProvider(), getContext(), true);
        o51Var.setUseWrapContent(true);
        o51Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        o51Var.setRoundRadius(19);
        if (z) {
            i = 2131742684;
        } else if (z2) {
            i = 2131742640;
        } else {
            i = 2131749022;
        }
        CharSequence M0 = ue6.M0(i, null);
        if (!z2) {
            o51Var.i(M0, false, true);
            i2 = -1;
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            zn2 zn2Var = new zn2(2131231963, 0);
            zn2Var.c(gl.M(20.0f));
            i2 = -1;
            zn2Var.y = -1;
            append.setSpan(zn2Var, 0, 1, 33);
            o51Var.i(append, false, true);
        }
        o51Var.setStateListAnimator(null);
        xv8Var.addView(o51Var, rxe.e(-2, i2, 17));
        xv8Var.setContentDescription(M0);
        xv8Var.setOnClickListener(new View.OnClickListener(this) {
            public final h09 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ma8 ma8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                h09 h09Var = this.b;
                switch (b) {
                    case 0:
                        if (!h09Var.S) {
                            if (h09Var.e) {
                                zvc.N0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), h09Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = h09Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!h09Var.c) {
                                    ma8Var = null;
                                } else {
                                    ma8Var = new ma8(h09Var, eVar2, cardVar2, (byte) 17);
                                }
                                zvc.O0(context, currentAccount2, str, false, ma8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!h09Var.S) {
                            if (h09Var.e) {
                                h09Var.V = new sw8(eVar2, (byte) 22);
                            } else if (h09Var.d) {
                                h09Var.V = new sw8(eVar2, (byte) 23);
                            } else if (h09Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                h09Var.V = new b09(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            h09Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        xv8Var.setAlpha(0.0f);
        if (c()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        xv8Var.setVisibility(i3);
        f09Var.addView(xv8Var, rxe.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(ue6.M0(2131742666, null));
        } else if (user != null) {
            String k = lgc.k(user, true);
            if (new BigDecimal(c.t(cardVar.balance, false)).signum() == 0) {
                a0 = ue6.a0(null, null, 2131742668, k);
            } else {
                a0 = ue6.a0(null, null, 2131742669, k, c.x(lwc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160));
            }
            textView.setText(kj5.b(a0, textView.getPaint()));
        }
        if (user != null) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        textView.setVisibility(i4);
        f09Var.addView(textView, rxe.e(-2, -2, 49));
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
        lwc lwcVar = this.r;
        lwcVar.getClass();
        lwcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new c09(this, (byte) 1));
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
                gl.d3(runnable);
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
        boolean o = zsb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            f09 f09Var = this.h;
            if (f09Var.getWidth() > 0 && f09Var.getHeight() > 0) {
                o = gl.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) f09Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) f09Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(zsb.p1(0.41f, i));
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
        float interpolation = q53.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float max = Math.max(0.0f, Math.min(1.0f, (this.J - 0.3f) / 0.7f));
        float interpolation2 = q53.h.getInterpolation(max);
        if (this.L) {
            double d = 6.614378f * max;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * max)));
        } else {
            f = interpolation2;
        }
        lwc lwcVar = this.r;
        float width = lwcVar.getWidth();
        float height = lwcVar.getHeight();
        RectF rectF = this.f;
        float max2 = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float S1 = gl.S1(max2, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f3 = centerY - iArr[1];
        float f4 = max2 * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float S12 = gl.S1(centerX, lwcVar.getLeft() + f5, f);
        float S13 = gl.S1((f4 * interpolation) + (f3 - (f4 / 2.0f)), lwcVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - S12;
        float f10 = f3 - S13;
        float S14 = gl.S1((((sin * f10) + (cos * f9)) / S1) + f5, f5, interpolation2);
        float S15 = gl.S1((((cos * f10) + ((-sin) * f9)) / S1) + f6, f6, interpolation2);
        float f11 = S14 - f5;
        float f12 = S15 - f6;
        lwcVar.setPivotX(S14);
        lwcVar.setPivotY(S15);
        lwcVar.setScaleX(S1);
        lwcVar.setScaleY(S1);
        lwcVar.setRotation(f8);
        lwcVar.setRotationX(35.0f * f7);
        lwcVar.setTranslationX((((cos * f11) - (sin * f12)) * S1) + ((S12 - lwcVar.getLeft()) - S14));
        lwcVar.setTranslationY(pp1.g(cos, f12, sin * f11, S1, (S13 - lwcVar.getTop()) - S15));
        if (this.J > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        lwcVar.setAlpha(f2);
        lwcVar.setUseGyroscope(this.R * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        xv8 xv8Var = this.w;
        xv8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-gl.M(8.0f)) * f13);
        xv8Var.setTranslationY(gl.M(16.0f) * f13);
        xv8Var.setScaleX(gl.S1(0.8f, 1.0f, interpolation2));
        xv8Var.setScaleY(gl.S1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        f09 f09Var = this.h;
        setContentView(f09Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        f09Var.setSystemUiVisibility(1792);
        gl.k3(f09Var, !zsb.I.o());
        gl.o3(window, !zsb.I.o());
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        cz9.d(new ym8(this, (byte) 6));
        super.show();
        WeakHashMap weakHashMap = imc.a;
        ylc.c(this.h);
    }
}
