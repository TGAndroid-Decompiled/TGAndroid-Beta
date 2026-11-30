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
public final class hz8 extends Dialog {
    public final RectF E;
    public final f15 F;
    public final ll0 G;
    public Bitmap H;
    public os5 I;
    public float J;
    public float K;
    public boolean L;
    public final cn3 M;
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
    public final yv8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final fz8 h;
    public final gz8 n;
    public final lvc r;
    public final dxc s;
    public final xu8 w;
    public final TextView x;
    public final Paint y;

    public hz8(final e eVar, yv8 yv8Var, TLRPC.User user, final TL_wallet.card cardVar) {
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
        f15 f15Var = new f15();
        this.F = f15Var;
        this.I = os5.e;
        this.M = new cn3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = yv8Var;
        if (user != null && user.id == wec.h(eVar.getCurrentAccount()).e()) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (user != null && !z && ef7.s1(eVar.getCurrentAccount()).l4.v0.f) {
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
        yv8Var.getLocationOnScreen(new int[2]);
        rectF.set(yv8Var.w);
        rectF.offset(iArr[0], iArr[1]);
        hl.T(getWindow());
        fz8 fz8Var = new fz8(this, getContext());
        this.h = fz8Var;
        gz8 gz8Var = new gz8(this, getContext());
        this.n = gz8Var;
        gz8Var.setAlpha(0.0f);
        fz8Var.addView(gz8Var, rwe.c(-1.0f, -1));
        fz8Var.setClipChildren(false);
        fz8Var.setClipToPadding(false);
        fz8Var.setOnClickListener(new cr8(this, (byte) 3));
        o28 o28Var = new o28(this, (byte) 20);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(fz8Var, o28Var);
        lvc lvcVar = new lvc(getContext());
        this.r = lvcVar;
        lvcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = jfc.r(user);
        Locale locale = Locale.ROOT;
        lvcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            lvcVar.setCardNumber(lvc.d(cardVar.address.toUpperCase(locale)));
        }
        lvcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            lvcVar.P.c(q, false, true);
        }
        lvcVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final hz8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                h98 h98Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                hz8 hz8Var = this.b;
                switch (b) {
                    case 0:
                        if (!hz8Var.S) {
                            if (hz8Var.e) {
                                zuc.N0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), hz8Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = hz8Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!hz8Var.c) {
                                    h98Var = null;
                                } else {
                                    h98Var = new h98(hz8Var, eVar2, cardVar2, (byte) 18);
                                }
                                zuc.O0(context, currentAccount2, str, false, h98Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!hz8Var.S) {
                            if (hz8Var.e) {
                                hz8Var.V = new sv8(eVar2, (byte) 22);
                            } else if (hz8Var.d) {
                                hz8Var.V = new sv8(eVar2, (byte) 23);
                            } else if (hz8Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                hz8Var.V = new bz8(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            hz8Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        lvcVar.setOnClickListener(new x00((byte) 1));
        lvcVar.setAlpha(0.0f);
        fz8Var.addView(lvcVar, rwe.c(-2.0f, -2));
        dxc dxcVar = new dxc(eVar, lvcVar, null, cardVar);
        this.s = dxcVar;
        fz8Var.addView(dxcVar, rwe.c(-1.0f, -1));
        ll0 ll0Var = new ll0(f15Var, f15Var, f15Var);
        this.G = ll0Var;
        ll0Var.h = new xmc(fz8Var);
        ll0Var.i = fz8Var;
        xu8 xu8Var = new xu8(getContext());
        this.w = xu8Var;
        jl0 c = ll0Var.c(xu8Var, new cl0(xrb.d6, eVar.getResourceProvider()), false);
        c.r(hl.M(8.0f));
        c.s(hl.M(22.0f));
        xu8Var.setBackground(c);
        c3f.b(xu8Var, 0.02f, 1.2f);
        d51 d51Var = new d51(eVar.getResourceProvider(), getContext(), true);
        d51Var.setUseWrapContent(true);
        d51Var.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        d51Var.setRoundRadius(19);
        if (z) {
            i = 2131742684;
        } else if (z2) {
            i = 2131742640;
        } else {
            i = 2131749022;
        }
        CharSequence M0 = xd6.M0(i, null);
        if (!z2) {
            d51Var.i(M0, false, true);
            i2 = -1;
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            gn2 gn2Var = new gn2(2131231963, 0);
            gn2Var.c(hl.M(20.0f));
            i2 = -1;
            gn2Var.y = -1;
            append.setSpan(gn2Var, 0, 1, 33);
            d51Var.i(append, false, true);
        }
        d51Var.setStateListAnimator(null);
        xu8Var.addView(d51Var, rwe.e(-2, i2, 17));
        xu8Var.setContentDescription(M0);
        xu8Var.setOnClickListener(new View.OnClickListener(this) {
            public final hz8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                h98 h98Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                hz8 hz8Var = this.b;
                switch (b) {
                    case 0:
                        if (!hz8Var.S) {
                            if (hz8Var.e) {
                                zuc.N0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), hz8Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = hz8Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!hz8Var.c) {
                                    h98Var = null;
                                } else {
                                    h98Var = new h98(hz8Var, eVar2, cardVar2, (byte) 18);
                                }
                                zuc.O0(context, currentAccount2, str, false, h98Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!hz8Var.S) {
                            if (hz8Var.e) {
                                hz8Var.V = new sv8(eVar2, (byte) 22);
                            } else if (hz8Var.d) {
                                hz8Var.V = new sv8(eVar2, (byte) 23);
                            } else if (hz8Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                hz8Var.V = new bz8(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            hz8Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        xu8Var.setAlpha(0.0f);
        if (c()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        xu8Var.setVisibility(i3);
        fz8Var.addView(xu8Var, rwe.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        textView.setLineSpacing(hl.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(xd6.M0(2131742666, null));
        } else if (user != null) {
            String k = jfc.k(user, true);
            if (new BigDecimal(c.t(cardVar.balance, false)).signum() == 0) {
                a0 = xd6.a0(null, null, 2131742668, k);
            } else {
                a0 = xd6.a0(null, null, 2131742669, k, c.x(lvc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160));
            }
            textView.setText(ni5.b(a0, textView.getPaint()));
        }
        if (user != null) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        textView.setVisibility(i4);
        fz8Var.addView(textView, rwe.e(-2, -2, 49));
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
        lvc lvcVar = this.r;
        lvcVar.getClass();
        lvcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new cz8(this, (byte) 1));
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
                hl.d3(runnable);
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
        boolean o = xrb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            fz8 fz8Var = this.h;
            if (fz8Var.getWidth() > 0 && fz8Var.getHeight() > 0) {
                o = hl.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) fz8Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) fz8Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(xrb.p1(0.41f, i));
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
        float interpolation = v43.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float max = Math.max(0.0f, Math.min(1.0f, (this.J - 0.3f) / 0.7f));
        float interpolation2 = v43.h.getInterpolation(max);
        if (this.L) {
            double d = 6.614378f * max;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * max)));
        } else {
            f = interpolation2;
        }
        lvc lvcVar = this.r;
        float width = lvcVar.getWidth();
        float height = lvcVar.getHeight();
        RectF rectF = this.f;
        float max2 = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float S1 = hl.S1(max2, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f3 = centerY - iArr[1];
        float f4 = max2 * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float S12 = hl.S1(centerX, lvcVar.getLeft() + f5, f);
        float S13 = hl.S1((f4 * interpolation) + (f3 - (f4 / 2.0f)), lvcVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - S12;
        float f10 = f3 - S13;
        float S14 = hl.S1((((sin * f10) + (cos * f9)) / S1) + f5, f5, interpolation2);
        float S15 = hl.S1((((cos * f10) + ((-sin) * f9)) / S1) + f6, f6, interpolation2);
        float f11 = S14 - f5;
        float f12 = S15 - f6;
        lvcVar.setPivotX(S14);
        lvcVar.setPivotY(S15);
        lvcVar.setScaleX(S1);
        lvcVar.setScaleY(S1);
        lvcVar.setRotation(f8);
        lvcVar.setRotationX(35.0f * f7);
        lvcVar.setTranslationX((((cos * f11) - (sin * f12)) * S1) + ((S12 - lvcVar.getLeft()) - S14));
        lvcVar.setTranslationY(dp1.g(cos, f12, sin * f11, S1, (S13 - lvcVar.getTop()) - S15));
        if (this.J > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        lvcVar.setAlpha(f2);
        lvcVar.setUseGyroscope(this.R * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        xu8 xu8Var = this.w;
        xu8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-hl.M(8.0f)) * f13);
        xu8Var.setTranslationY(hl.M(16.0f) * f13);
        xu8Var.setScaleX(hl.S1(0.8f, 1.0f, interpolation2));
        xu8Var.setScaleY(hl.S1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        fz8 fz8Var = this.h;
        setContentView(fz8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        fz8Var.setSystemUiVisibility(1792);
        hl.k3(fz8Var, !xrb.I.o());
        hl.o3(window, !xrb.I.o());
    }

    @Override
    public final void show() {
        if (!hl.L1(getContext())) {
            return;
        }
        dy9.d(new wl8(this, (byte) 6));
        super.show();
        WeakHashMap weakHashMap = hlc.a;
        xkc.c(this.h);
    }
}
