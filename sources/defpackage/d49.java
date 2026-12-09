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
public final class d49 extends Dialog {
    public final RectF E;
    public final r45 F;
    public final sm0 G;
    public Bitmap H;
    public yv5 I;
    public float J;
    public float K;
    public boolean L;
    public final xo3 M;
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
    public final t09 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final b49 h;
    public final c49 n;
    public final b0d r;
    public final t1d s;
    public final mz8 w;
    public final TextView x;
    public final Paint y;

    public d49(final e eVar, t09 t09Var, TLRPC.User user, final TL_wallet.card cardVar) {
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
        r45 r45Var = new r45();
        this.F = r45Var;
        this.I = yv5.e;
        this.M = new xo3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = t09Var;
        if (user != null && user.id == njc.h(eVar.getCurrentAccount()).e()) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (user != null && !z && xi7.s1(eVar.getCurrentAccount()).n4.x0.f) {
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
        t09Var.getLocationOnScreen(new int[2]);
        rectF.set(t09Var.w);
        rectF.offset(iArr[0], iArr[1]);
        bm.T(getWindow());
        b49 b49Var = new b49(this, getContext());
        this.h = b49Var;
        c49 c49Var = new c49(this, getContext());
        this.n = c49Var;
        c49Var.setAlpha(0.0f);
        b49Var.addView(c49Var, k1f.c(-1.0f, -1));
        b49Var.setClipChildren(false);
        b49Var.setClipToPadding(false);
        b49Var.setOnClickListener(new zt8(this, (byte) 6));
        p68 p68Var = new p68(this, (byte) 21);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(b49Var, p68Var);
        b0d b0dVar = new b0d(getContext());
        this.r = b0dVar;
        b0dVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = bkc.r(user);
        Locale locale = Locale.ROOT;
        b0dVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            b0dVar.setCardNumber(b0d.d(cardVar.address.toUpperCase(locale)));
        }
        b0dVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            b0dVar.P.c(q, false, true);
        }
        b0dVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final d49 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wd8 wd8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                d49 d49Var = this.b;
                switch (b) {
                    case 0:
                        if (!d49Var.S) {
                            if (d49Var.e) {
                                ozc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), d49Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = d49Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!d49Var.c) {
                                    wd8Var = null;
                                } else {
                                    wd8Var = new wd8(d49Var, eVar2, cardVar2, (byte) 18);
                                }
                                ozc.P0(context, currentAccount2, str, false, wd8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!d49Var.S) {
                            if (d49Var.e) {
                                d49Var.V = new m09(eVar2, (byte) 2);
                            } else if (d49Var.d) {
                                d49Var.V = new m09(eVar2, (byte) 3);
                            } else if (d49Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                d49Var.V = new x39(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            d49Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        b0dVar.setOnClickListener(new g20((byte) 1));
        b0dVar.setAlpha(0.0f);
        b49Var.addView(b0dVar, k1f.c(-2.0f, -2));
        t1d t1dVar = new t1d(eVar, b0dVar, null, cardVar);
        this.s = t1dVar;
        b49Var.addView(t1dVar, k1f.c(-1.0f, -1));
        sm0 sm0Var = new sm0(r45Var, r45Var, r45Var);
        this.G = sm0Var;
        sm0Var.h = new prc(b49Var);
        sm0Var.i = b49Var;
        mz8 mz8Var = new mz8(getContext());
        this.w = mz8Var;
        qm0 c = sm0Var.c(mz8Var, new jm0(nwb.d6, eVar.getResourceProvider()), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        mz8Var.setBackground(c);
        w7f.b(mz8Var, 0.02f, 1.2f);
        l61 l61Var = new l61(eVar.getResourceProvider(), getContext(), true);
        l61Var.setUseWrapContent(true);
        l61Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        l61Var.setRoundRadius(19);
        if (z) {
            i = 2131742625;
        } else if (z2) {
            i = 2131742581;
        } else {
            i = 2131749014;
        }
        CharSequence M0 = kh6.M0(i, null);
        if (!z2) {
            l61Var.i(M0, false, true);
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            wo2 wo2Var = new wo2(2131231965, 0);
            wo2Var.c(bm.M(20.0f));
            wo2Var.y = -1;
            append.setSpan(wo2Var, 0, 1, 33);
            l61Var.i(append, false, true);
        }
        l61Var.setStateListAnimator(null);
        mz8Var.addView(l61Var, k1f.e(-2, -1, 17));
        mz8Var.setContentDescription(M0);
        mz8Var.setOnClickListener(new View.OnClickListener(this) {
            public final d49 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wd8 wd8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                d49 d49Var = this.b;
                switch (b) {
                    case 0:
                        if (!d49Var.S) {
                            if (d49Var.e) {
                                ozc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), d49Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = d49Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!d49Var.c) {
                                    wd8Var = null;
                                } else {
                                    wd8Var = new wd8(d49Var, eVar2, cardVar2, (byte) 18);
                                }
                                ozc.P0(context, currentAccount2, str, false, wd8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!d49Var.S) {
                            if (d49Var.e) {
                                d49Var.V = new m09(eVar2, (byte) 2);
                            } else if (d49Var.d) {
                                d49Var.V = new m09(eVar2, (byte) 3);
                            } else if (d49Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                d49Var.V = new x39(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            d49Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        mz8Var.setAlpha(0.0f);
        if (c()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        mz8Var.setVisibility(i2);
        b49Var.addView(mz8Var, k1f.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(kh6.M0(2131742607, null));
        } else if (user != null) {
            String k = bkc.k(user, true);
            if (new BigDecimal(c.t(cardVar.balance, false)).signum() == 0) {
                a0 = kh6.a0(null, null, 2131742609, k);
            } else {
                a0 = kh6.a0(null, null, 2131742610, k, c.x(b0d.e(cardVar.balance).toString()).toString().replace(' ', (char) 160));
            }
            textView.setText(yl5.b(a0, textView.getPaint()));
        }
        if (user != null) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        b49Var.addView(textView, k1f.e(-2, -2, 49));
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
        b0d b0dVar = this.r;
        b0dVar.getClass();
        b0dVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new y39(this, (byte) 1));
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
        boolean o = nwb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            b49 b49Var = this.h;
            if (b49Var.getWidth() > 0 && b49Var.getHeight() > 0) {
                o = bm.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) b49Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) b49Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(nwb.r1(0.41f, i));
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
        float interpolation = t63.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float h = lu2.h(this.J, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = t63.h.getInterpolation(h);
        if (this.L) {
            double d = 6.614378f * h;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * h)));
        } else {
            f = interpolation2;
        }
        b0d b0dVar = this.r;
        float width = b0dVar.getWidth();
        float height = b0dVar.getHeight();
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
        float U12 = bm.U1(centerX, b0dVar.getLeft() + f5, f);
        float U13 = bm.U1((f4 * interpolation) + (f3 - (f4 / 2.0f)), b0dVar.getTop() + f6, f);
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
        b0dVar.setPivotX(U14);
        b0dVar.setPivotY(U15);
        b0dVar.setScaleX(U1);
        b0dVar.setScaleY(U1);
        b0dVar.setRotation(f8);
        b0dVar.setRotationX(35.0f * f7);
        b0dVar.setTranslationX((((cos * f11) - (sin * f12)) * U1) + ((U12 - b0dVar.getLeft()) - U14));
        b0dVar.setTranslationY(nq1.i(cos, f12, sin * f11, U1, (U13 - b0dVar.getTop()) - U15));
        if (this.J > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        b0dVar.setAlpha(f2);
        b0dVar.setUseGyroscope(this.R * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        mz8 mz8Var = this.w;
        mz8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-bm.M(8.0f)) * f13);
        mz8Var.setTranslationY(bm.M(16.0f) * f13);
        mz8Var.setScaleX(bm.U1(0.8f, 1.0f, interpolation2));
        mz8Var.setScaleY(bm.U1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        b49 b49Var = this.h;
        setContentView(b49Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        b49Var.setSystemUiVisibility(1792);
        bm.m3(b49Var, !nwb.I.o());
        bm.q3(window, !nwb.I.o());
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        j2a.d(new mq8(this, (byte) 7));
        super.show();
        WeakHashMap weakHashMap = aqc.a;
        qpc.c(this.h);
    }
}
