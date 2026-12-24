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
public final class u69 extends Dialog {
    public final RectF E;
    public final t55 F;
    public final sm0 G;
    public Bitmap H;
    public hx5 I;
    public float J;
    public float K;
    public boolean L;
    public final ue3 M;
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
    public final c39 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final s69 h;
    public final t69 n;
    public final f5d r;
    public final x6d s;
    public final y19 w;
    public final TextView x;
    public final Paint y;

    public u69(final e eVar, c39 c39Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), 2131755352);
        boolean z;
        boolean z2;
        boolean z3;
        int[] iArr;
        long j;
        long j2;
        int i;
        final byte b;
        int i2;
        boolean z4;
        int i3;
        String a0;
        int i4;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.E = new RectF();
        t55 t55Var = new t55();
        this.F = t55Var;
        this.I = hx5.e;
        this.M = new ue3((byte) 9);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = c39Var;
        if (user != null && user.id == znc.h(eVar.getCurrentAccount()).e()) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (user != null && !z && pk7.u1(eVar.getCurrentAccount()).n4.B0.f) {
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
        c39Var.getLocationOnScreen(new int[2]);
        rectF.set(c39Var.w);
        rectF.offset(iArr[0], iArr[1]);
        bm.T(getWindow());
        s69 s69Var = new s69(this, getContext());
        this.h = s69Var;
        t69 t69Var = new t69(this, getContext());
        this.n = t69Var;
        t69Var.setAlpha(0.0f);
        s69Var.addView(t69Var, n6f.c(-1.0f, -1));
        s69Var.setClipChildren(false);
        s69Var.setClipToPadding(false);
        s69Var.setOnClickListener(new aw8(this, (byte) 8));
        e78 e78Var = new e78(this, (byte) 23);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(s69Var, e78Var);
        f5d f5dVar = new f5d(getContext());
        this.r = f5dVar;
        f5dVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = moc.r(user);
        Locale locale = Locale.ROOT;
        f5dVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            f5dVar.setCardNumber(f5d.d(cardVar.address.toUpperCase(locale)));
        }
        long j3 = cardVar.totalBalance();
        f5dVar.j(currentAccount, j3);
        CharSequence s = c.F(currentAccount).s(j3, false);
        if (!TextUtils.isEmpty(s)) {
            f5dVar.P.c(s, false, true);
        }
        if (cardVar.hasStakedBalance()) {
            j = cardVar.staked_balance;
        } else {
            j = 0;
        }
        if (cardVar.hasStakedBalance() && cardVar.hasMonthlyProfit()) {
            j2 = Math.max(0L, cardVar.monthly_profit);
        } else {
            j2 = 0;
        }
        f5dVar.k(j, j2);
        f5dVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final u69 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                w38 w38Var;
                byte b2 = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                u69 u69Var = this.b;
                switch (b2) {
                    case 0:
                        if (!u69Var.S) {
                            if (u69Var.e) {
                                s4d.P0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), u69Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = u69Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!u69Var.c) {
                                    w38Var = null;
                                } else {
                                    w38Var = new w38(u69Var, eVar2, cardVar2, (byte) 28);
                                }
                                s4d.Q0(context, currentAccount2, str, false, w38Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!u69Var.S) {
                            if (u69Var.e) {
                                u69Var.V = new w29(eVar2, (byte) 3);
                            } else if (u69Var.d) {
                                u69Var.V = new w29(eVar2, (byte) 4);
                            } else if (u69Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                u69Var.V = new o69(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            u69Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        f5dVar.setOnClickListener(new f20((byte) 1));
        f5dVar.setAlpha(0.0f);
        s69Var.addView(f5dVar, n6f.c(-2.0f, -2));
        x6d x6dVar = new x6d(eVar, f5dVar, null, cardVar);
        this.s = x6dVar;
        s69Var.addView(x6dVar, n6f.c(-1.0f, -1));
        sm0 sm0Var = new sm0(t55Var, t55Var, t55Var);
        this.G = sm0Var;
        sm0Var.h = new rwc(s69Var);
        sm0Var.i = s69Var;
        y19 y19Var = new y19(getContext());
        this.w = y19Var;
        qm0 c = sm0Var.c(y19Var, new jm0(p0c.X5, eVar.getResourceProvider()), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        y19Var.setBackground(c);
        bdf.b(y19Var, 0.02f, 1.2f);
        l61 l61Var = new l61(eVar.getResourceProvider(), getContext(), true);
        l61Var.setUseWrapContent(true);
        l61Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        l61Var.setRoundRadius(19);
        if (z) {
            i = 2131742512;
        } else if (z2) {
            i = 2131742467;
        } else {
            i = 2131748948;
        }
        CharSequence M0 = wi6.M0(i, null);
        if (!z2) {
            l61Var.i(M0, false, true);
            b = 1;
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            gp2 gp2Var = new gp2(2131231969, 0);
            gp2Var.c(bm.M(20.0f));
            gp2Var.y = -1;
            b = 1;
            append.setSpan(gp2Var, 0, 1, 33);
            l61Var.i(append, false, true);
        }
        l61Var.setStateListAnimator(null);
        y19Var.addView(l61Var, n6f.e(-2, -1, 17));
        y19Var.setContentDescription(M0);
        y19Var.setOnClickListener(new View.OnClickListener(this) {
            public final u69 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                w38 w38Var;
                byte b2 = b;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                u69 u69Var = this.b;
                switch (b2) {
                    case 0:
                        if (!u69Var.S) {
                            if (u69Var.e) {
                                s4d.P0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), u69Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = u69Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!u69Var.c) {
                                    w38Var = null;
                                } else {
                                    w38Var = new w38(u69Var, eVar2, cardVar2, (byte) 28);
                                }
                                s4d.Q0(context, currentAccount2, str, false, w38Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!u69Var.S) {
                            if (u69Var.e) {
                                u69Var.V = new w29(eVar2, (byte) 3);
                            } else if (u69Var.d) {
                                u69Var.V = new w29(eVar2, (byte) 4);
                            } else if (u69Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                u69Var.V = new o69(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            u69Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        y19Var.setAlpha(0.0f);
        if (c()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        y19Var.setVisibility(i2);
        s69Var.addView(y19Var, n6f.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(wi6.M0(2131742493, null));
        } else if (user != null) {
            String k = moc.k(user, true);
            long j4 = cardVar.totalBalance();
            if (new BigDecimal(c.v(j4, false)).signum() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            String replace = c.z(f5d.e(j4).toString()).toString().replace(' ', (char) 160);
            if (z4) {
                a0 = cardVar.hasStakedBalance() ? wi6.a0(null, null, 2131742495, k) : null;
                i3 = 0;
            } else {
                if (cardVar.hasStakedBalance()) {
                    long j5 = cardVar.staked_balance;
                    if (j5 > 0) {
                        i3 = 0;
                        a0 = wi6.a0(null, null, 2131742496, k, replace, c.z(x8d.d(j5)).toString().replace(' ', (char) 160));
                    }
                }
                i3 = 0;
                a0 = wi6.a0(null, null, 2131742497, k, replace);
            }
            if (a0 != null) {
                textView.setText(in5.b(a0, textView.getPaint()));
            }
            if (user == null && !TextUtils.isEmpty(textView.getText())) {
                i4 = i3;
            } else {
                i4 = 8;
            }
            textView.setVisibility(i4);
            s69Var.addView(textView, n6f.e(-2, -2, 49));
        }
        i3 = 0;
        if (user == null) {
        }
        i4 = 8;
        textView.setVisibility(i4);
        s69Var.addView(textView, n6f.e(-2, -2, 49));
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
        f5d f5dVar = this.r;
        f5dVar.getClass();
        f5dVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new p69(this, (byte) 1));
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
                bm.g3(runnable);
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
        boolean o = p0c.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            s69 s69Var = this.h;
            if (s69Var.getWidth() > 0 && s69Var.getHeight() > 0) {
                o = bm.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) s69Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) s69Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(p0c.p1(0.41f, i));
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
        float interpolation = a73.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float g = xu2.g(this.J, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = a73.h.getInterpolation(g);
        if (this.L) {
            double d = 6.614378f * g;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * g)));
        } else {
            f = interpolation2;
        }
        f5d f5dVar = this.r;
        float width = f5dVar.getWidth();
        float height = f5dVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float V1 = bm.V1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f3 = centerY - iArr[1];
        float f4 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float V12 = bm.V1(centerX, f5dVar.getLeft() + f5, f);
        float V13 = bm.V1((f4 * interpolation) + (f3 - (f4 / 2.0f)), f5dVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - V12;
        float f10 = f3 - V13;
        float V14 = bm.V1((((sin * f10) + (cos * f9)) / V1) + f5, f5, interpolation2);
        float V15 = bm.V1((((cos * f10) + ((-sin) * f9)) / V1) + f6, f6, interpolation2);
        float f11 = V14 - f5;
        float f12 = V15 - f6;
        f5dVar.setPivotX(V14);
        f5dVar.setPivotY(V15);
        f5dVar.setScaleX(V1);
        f5dVar.setScaleY(V1);
        f5dVar.setRotation(f8);
        f5dVar.setRotationX(35.0f * f7);
        f5dVar.setTranslationX((((cos * f11) - (sin * f12)) * V1) + ((V12 - f5dVar.getLeft()) - V14));
        f5dVar.setTranslationY(xr1.j(cos, f12, sin * f11, V1, (V13 - f5dVar.getTop()) - V15));
        if (this.J > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        f5dVar.setAlpha(f2);
        f5dVar.setUseGyroscope(this.R * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        y19 y19Var = this.w;
        y19Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-bm.M(8.0f)) * f13);
        y19Var.setTranslationY(bm.M(16.0f) * f13);
        y19Var.setScaleX(bm.V1(0.8f, 1.0f, interpolation2));
        y19Var.setScaleY(bm.V1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        s69 s69Var = this.h;
        setContentView(s69Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        s69Var.setSystemUiVisibility(1792);
        bm.n3(s69Var, !p0c.I.o());
        bm.r3(window, !p0c.I.o());
    }

    @Override
    public final void show() {
        if (!bm.O1(getContext())) {
            return;
        }
        g5a.d(new ys8(this, (byte) 7));
        super.show();
        WeakHashMap weakHashMap = cvc.a;
        suc.c(this.h);
    }
}
