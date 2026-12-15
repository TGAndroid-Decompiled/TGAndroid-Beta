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
public final class a59 extends Dialog {
    public final RectF E;
    public final k55 F;
    public final tm0 G;
    public Bitmap H;
    public xw5 I;
    public float J;
    public float K;
    public boolean L;
    public final lp3 M;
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
    public final r19 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final y49 h;
    public final z49 n;
    public final y1d r;
    public final r3d s;
    public final m09 w;
    public final TextView x;
    public final Paint y;

    public a59(final e eVar, r19 r19Var, TLRPC.User user, final TL_wallet.card cardVar) {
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
        k55 k55Var = new k55();
        this.F = k55Var;
        this.I = xw5.e;
        this.M = new lp3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = r19Var;
        if (user != null && user.id == ilc.h(eVar.getCurrentAccount()).e()) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (user != null && !z && oj7.s1(eVar.getCurrentAccount()).n4.w0.f) {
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
        r19Var.getLocationOnScreen(new int[2]);
        rectF.set(r19Var.w);
        rectF.offset(iArr[0], iArr[1]);
        bm.T(getWindow());
        y49 y49Var = new y49(this, getContext());
        this.h = y49Var;
        z49 z49Var = new z49(this, getContext());
        this.n = z49Var;
        z49Var.setAlpha(0.0f);
        y49Var.addView(z49Var, l3f.c(-1.0f, -1));
        y49Var.setClipChildren(false);
        y49Var.setClipToPadding(false);
        y49Var.setOnClickListener(new su8(this, (byte) 7));
        a88 a88Var = new a88(this, (byte) 20);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(y49Var, a88Var);
        y1d y1dVar = new y1d(getContext());
        this.r = y1dVar;
        y1dVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = wlc.r(user);
        Locale locale = Locale.ROOT;
        y1dVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            y1dVar.setCardNumber(y1d.d(cardVar.address.toUpperCase(locale)));
        }
        y1dVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            y1dVar.P.c(q, false, true);
        }
        y1dVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final a59 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                xa8 xa8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                a59 a59Var = this.b;
                switch (b) {
                    case 0:
                        if (!a59Var.S) {
                            if (a59Var.e) {
                                m1d.P0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), a59Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = a59Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!a59Var.c) {
                                    xa8Var = null;
                                } else {
                                    xa8Var = new xa8(a59Var, eVar2, cardVar2, (byte) 22);
                                }
                                m1d.Q0(context, currentAccount2, str, false, xa8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!a59Var.S) {
                            if (a59Var.e) {
                                a59Var.V = new k19(eVar2, (byte) 3);
                            } else if (a59Var.d) {
                                a59Var.V = new k19(eVar2, (byte) 4);
                            } else if (a59Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                a59Var.V = new u49(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            a59Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        y1dVar.setOnClickListener(new f20((byte) 1));
        y1dVar.setAlpha(0.0f);
        y49Var.addView(y1dVar, l3f.c(-2.0f, -2));
        r3d r3dVar = new r3d(eVar, y1dVar, null, cardVar);
        this.s = r3dVar;
        y49Var.addView(r3dVar, l3f.c(-1.0f, -1));
        tm0 tm0Var = new tm0(k55Var, k55Var, k55Var);
        this.G = tm0Var;
        tm0Var.h = new ktc(y49Var);
        tm0Var.i = y49Var;
        m09 m09Var = new m09(getContext());
        this.w = m09Var;
        rm0 c = tm0Var.c(m09Var, new km0(gyb.X5, eVar.getResourceProvider()), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        m09Var.setBackground(c);
        v9f.b(m09Var, 0.02f, 1.2f);
        o61 o61Var = new o61(eVar.getResourceProvider(), getContext(), true);
        o61Var.setUseWrapContent(true);
        o61Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        o61Var.setRoundRadius(19);
        if (z) {
            i = 2131742594;
        } else if (z2) {
            i = 2131742550;
        } else {
            i = 2131748997;
        }
        CharSequence M0 = ki6.M0(i, null);
        if (!z2) {
            o61Var.i(M0, false, true);
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            ip2 ip2Var = new ip2(2131231965, 0);
            ip2Var.c(bm.M(20.0f));
            ip2Var.y = -1;
            append.setSpan(ip2Var, 0, 1, 33);
            o61Var.i(append, false, true);
        }
        o61Var.setStateListAnimator(null);
        m09Var.addView(o61Var, l3f.e(-2, -1, 17));
        m09Var.setContentDescription(M0);
        m09Var.setOnClickListener(new View.OnClickListener(this) {
            public final a59 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                xa8 xa8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                a59 a59Var = this.b;
                switch (b) {
                    case 0:
                        if (!a59Var.S) {
                            if (a59Var.e) {
                                m1d.P0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), a59Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = a59Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!a59Var.c) {
                                    xa8Var = null;
                                } else {
                                    xa8Var = new xa8(a59Var, eVar2, cardVar2, (byte) 22);
                                }
                                m1d.Q0(context, currentAccount2, str, false, xa8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!a59Var.S) {
                            if (a59Var.e) {
                                a59Var.V = new k19(eVar2, (byte) 3);
                            } else if (a59Var.d) {
                                a59Var.V = new k19(eVar2, (byte) 4);
                            } else if (a59Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                a59Var.V = new u49(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            a59Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        m09Var.setAlpha(0.0f);
        if (c()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        m09Var.setVisibility(i2);
        y49Var.addView(m09Var, l3f.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(ki6.M0(2131742576, null));
        } else if (user != null) {
            String k = wlc.k(user, true);
            if (new BigDecimal(c.t(cardVar.balance, false)).signum() == 0) {
                a0 = ki6.a0(null, null, 2131742578, k);
            } else {
                a0 = ki6.a0(null, null, 2131742579, k, c.x(y1d.e(cardVar.balance).toString()).toString().replace(' ', (char) 160));
            }
            textView.setText(xm5.b(a0, textView.getPaint()));
        }
        if (user != null) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        y49Var.addView(textView, l3f.e(-2, -2, 49));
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
        y1d y1dVar = this.r;
        y1dVar.getClass();
        y1dVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new v49(this, (byte) 1));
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
            this.F.c(null);
            this.H = null;
            if (this.V != null && this.a.getParentActivity() != null) {
                Runnable runnable = this.V;
                this.V = null;
                bm.f3(runnable);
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
        boolean o = gyb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            y49 y49Var = this.h;
            if (y49Var.getWidth() > 0 && y49Var.getHeight() > 0) {
                o = bm.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) y49Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) y49Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(gyb.p1(0.41f, i));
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
        float interpolation = f73.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float g = zu2.g(this.J, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = f73.h.getInterpolation(g);
        if (this.L) {
            double d = 6.614378f * g;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * g)));
        } else {
            f = interpolation2;
        }
        y1d y1dVar = this.r;
        float width = y1dVar.getWidth();
        float height = y1dVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float U1 = bm.U1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f3 = centerY - iArr[1];
        float f4 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float U12 = bm.U1(centerX, y1dVar.getLeft() + f5, f);
        float U13 = bm.U1((f4 * interpolation) + (f3 - (f4 / 2.0f)), y1dVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - U12;
        float f10 = f3 - U13;
        float U14 = bm.U1((((sin * f10) + (cos * f9)) / U1) + f5, f5, interpolation2);
        float U15 = bm.U1((((cos * f10) + ((-sin) * f9)) / U1) + f6, f6, interpolation2);
        float f11 = U14 - f5;
        float f12 = U15 - f6;
        y1dVar.setPivotX(U14);
        y1dVar.setPivotY(U15);
        y1dVar.setScaleX(U1);
        y1dVar.setScaleY(U1);
        y1dVar.setRotation(f8);
        y1dVar.setRotationX(35.0f * f7);
        y1dVar.setTranslationX((((cos * f11) - (sin * f12)) * U1) + ((U12 - y1dVar.getLeft()) - U14));
        y1dVar.setTranslationY(ds1.j(cos, f12, sin * f11, U1, (U13 - y1dVar.getTop()) - U15));
        if (this.J > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        y1dVar.setAlpha(f2);
        y1dVar.setUseGyroscope(this.R * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        m09 m09Var = this.w;
        m09Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-bm.M(8.0f)) * f13);
        m09Var.setTranslationY(bm.M(16.0f) * f13);
        m09Var.setScaleX(bm.U1(0.8f, 1.0f, interpolation2));
        m09Var.setScaleY(bm.U1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        y49 y49Var = this.h;
        setContentView(y49Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        y49Var.setSystemUiVisibility(1792);
        bm.m3(y49Var, !gyb.I.o());
        bm.q3(window, !gyb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        m3a.d(new ir8(this, (byte) 7));
        super.show();
        WeakHashMap weakHashMap = vrc.a;
        lrc.c(this.h);
    }
}
