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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class b69 extends Dialog {
    public final RectF H;
    public final z65 I;
    public final kn0 J;
    public Bitmap K;
    public ex5 L;
    public float M;
    public float N;
    public boolean O;
    public final cl2 P;
    public final RectF Q;
    public final RectF R;
    public ValueAnimator S;
    public ValueAnimator T;
    public float U;
    public boolean V;
    public boolean W;
    public boolean X;
    public Runnable Y;
    public final int[] Z;
    public final e a;
    public final n29 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final z59 h;
    public final a69 n;
    public final isf r;
    public final auf s;
    public final sn8 w;
    public final TextView x;
    public final Paint y;

    public b69(final e eVar, n29 n29Var, k2d k2dVar, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), 2131755352);
        int[] iArr;
        long j;
        final byte b;
        int i;
        String a0;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.H = new RectF();
        z65 z65Var = new z65();
        this.I = z65Var;
        this.L = ex5.e;
        this.P = new cl2((byte) 17);
        this.Q = new RectF();
        this.R = new RectF();
        this.Z = new int[2];
        this.a = eVar;
        this.b = n29Var;
        boolean z = k2dVar != null && k2dVar.id == t9f.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (k2dVar == null || z || !mk7.w1(eVar.getCurrentAccount()).r4.D0.f) ? false : true;
        this.c = z2;
        this.d = (k2dVar == null || z || z2) ? false : true;
        n29Var.getLocationOnScreen(new int[2]);
        rectF.set(n29Var.w);
        rectF.offset(iArr[0], iArr[1]);
        nm.T(getWindow());
        z59 z59Var = new z59(this, getContext());
        this.h = z59Var;
        a69 a69Var = new a69(this, getContext());
        this.n = a69Var;
        a69Var.setAlpha(0.0f);
        z59Var.addView(a69Var, euh.c(-1.0f, -1));
        z59Var.setClipChildren(false);
        z59Var.setClipToPadding(false);
        z59Var.setOnClickListener(new xs8(this, (byte) 10));
        c18 c18Var = new c18(this, (byte) 28);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(z59Var, c18Var);
        isf isfVar = new isf(getContext());
        this.r = isfVar;
        isfVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = faf.r(k2dVar);
        Locale locale = Locale.ROOT;
        isfVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            isfVar.setCardNumber(isf.d(cardVar.address.toUpperCase(locale)));
        }
        long j2 = cardVar.totalBalance();
        isfVar.j(currentAccount, j2);
        CharSequence s = c.F(currentAccount).s(j2, false);
        if (!TextUtils.isEmpty(s)) {
            isfVar.S.c(s, false, true);
        }
        isfVar.k(cardVar.hasStakedBalance() ? cardVar.staked_balance : 0L, (cardVar.hasStakedBalance() && cardVar.hasMonthlyProfit()) ? Math.max(0L, cardVar.monthly_profit) : 0L);
        isfVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final b69 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                e49 e49Var;
                byte b2 = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                b69 b69Var = this.b;
                switch (b2) {
                    case 0:
                        if (!b69Var.V) {
                            if (b69Var.e) {
                                wrf.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), b69Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = b69Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!b69Var.c) {
                                    e49Var = null;
                                } else {
                                    e49Var = new e49(b69Var, eVar2, cardVar2, (byte) 2);
                                }
                                wrf.Z0(context, currentAccount2, str, false, e49Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!b69Var.V) {
                            if (b69Var.e) {
                                b69Var.Y = new h29(eVar2, (byte) 3);
                            } else if (b69Var.d) {
                                b69Var.Y = new h29(eVar2, (byte) 4);
                            } else if (b69Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                b69Var.Y = new w59(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            b69Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        isfVar.setOnClickListener(new z20((byte) 1));
        isfVar.setAlpha(0.0f);
        z59Var.addView(isfVar, euh.c(-2.0f, -2));
        auf aufVar = new auf(eVar, isfVar, null, cardVar);
        this.s = aufVar;
        z59Var.addView(aufVar, euh.c(-1.0f, -1));
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        this.J = kn0Var;
        kn0Var.h = new tjf(z59Var);
        kn0Var.i = z59Var;
        sn8 sn8Var = new sn8(getContext());
        this.w = sn8Var;
        in0 c = kn0Var.c(sn8Var, new bn0(yle.X5, eVar.getResourceProvider()), false);
        c.r(nm.M(8.0f));
        c.s(nm.M(22.0f));
        sn8Var.setBackground(c);
        u0i.b(sn8Var, 0.02f, 1.2f);
        w61 w61Var = new w61(eVar.getResourceProvider(), getContext(), true);
        w61Var.setUseWrapContent(true);
        w61Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        w61Var.setRoundRadius(19);
        CharSequence M0 = fj6.M0(z ? 2131742449 : z2 ? 2131742404 : 2131748918, null);
        if (!z2) {
            w61Var.i(M0, false, true);
            j = 0;
            b = 1;
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            j = 0;
            to2 to2Var = new to2(2131231970, 0);
            to2Var.c(nm.M(20.0f));
            to2Var.y = -1;
            b = 1;
            append.setSpan(to2Var, 0, 1, 33);
            w61Var.i(append, false, true);
        }
        w61Var.setStateListAnimator(null);
        sn8Var.addView(w61Var, euh.e(-2, -1, 17));
        sn8Var.setContentDescription(M0);
        sn8Var.setOnClickListener(new View.OnClickListener(this) {
            public final b69 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                e49 e49Var;
                byte b2 = b;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                b69 b69Var = this.b;
                switch (b2) {
                    case 0:
                        if (!b69Var.V) {
                            if (b69Var.e) {
                                wrf.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), b69Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = b69Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!b69Var.c) {
                                    e49Var = null;
                                } else {
                                    e49Var = new e49(b69Var, eVar2, cardVar2, (byte) 2);
                                }
                                wrf.Z0(context, currentAccount2, str, false, e49Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!b69Var.V) {
                            if (b69Var.e) {
                                b69Var.Y = new h29(eVar2, (byte) 3);
                            } else if (b69Var.d) {
                                b69Var.Y = new h29(eVar2, (byte) 4);
                            } else if (b69Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                b69Var.Y = new w59(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            b69Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        sn8Var.setAlpha(0.0f);
        int i2 = 8;
        sn8Var.setVisibility(c() ? 0 : 8);
        z59Var.addView(sn8Var, euh.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setLineSpacing(nm.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(fj6.M0(2131742430, null));
        } else if (k2dVar != null) {
            String k = faf.k(k2dVar, true);
            long j3 = cardVar.totalBalance();
            boolean z3 = new BigDecimal(c.v(j3, false)).signum() == 0;
            String replace = c.z(isf.e(j3).toString()).toString().replace(' ', (char) 160);
            if (z3) {
                a0 = cardVar.hasStakedBalance() ? fj6.a0(null, null, 2131742432, k) : null;
                i = 0;
            } else {
                if (cardVar.hasStakedBalance()) {
                    long j4 = cardVar.staked_balance;
                    if (j4 > j) {
                        i = 0;
                        a0 = fj6.a0(null, null, 2131742433, k, replace, c.z(awf.d(j4)).toString().replace(' ', (char) 160));
                    }
                }
                i = 0;
                a0 = fj6.a0(null, null, 2131742434, k, replace);
            }
            if (a0 != null) {
                textView.setText(an5.b(a0, textView.getPaint()));
            }
            if (k2dVar != null && !TextUtils.isEmpty(textView.getText())) {
                i2 = i;
            }
            textView.setVisibility(i2);
            z59Var.addView(textView, euh.e(-2, -2, 49));
        }
        i = 0;
        if (k2dVar != null) {
            i2 = i;
        }
        textView.setVisibility(i2);
        z59Var.addView(textView, euh.e(-2, -2, 49));
    }

    public final void a(float f) {
        boolean z;
        long j;
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i == 0) {
            if (this.X) {
                return;
            }
            this.X = true;
            z = true;
        } else {
            z = false;
        }
        this.O = z;
        isf isfVar = this.r;
        isfVar.getClass();
        isfVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.S = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.S.setInterpolator(new LinearInterpolator());
        this.S.addUpdateListener(new v59(this, (byte) 0));
        this.S.addListener(new t7(this, f, (byte) 5));
        this.S.start();
    }

    public final void b() {
        if (!this.W) {
            this.W = true;
            this.r.setLayerType(0, null);
            this.b.setEjectProgress(0.0f);
            super.dismiss();
            this.s.p();
            this.I.b(null);
            this.K = null;
            if (this.Y != null && this.a.getParentActivity() != null) {
                Runnable runnable = this.Y;
                this.Y = null;
                nm.h3(runnable);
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
        boolean o = yle.I.o();
        Bitmap bitmap = this.K;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            z59 z59Var = this.h;
            if (z59Var.getWidth() > 0 && z59Var.getHeight() > 0) {
                o = nm.B(this.K.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) z59Var.getWidth())) * ((float) this.K.getWidth())), this.K.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) z59Var.getHeight())) * ((float) this.K.getHeight())), this.K.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(yle.q1(0.41f, i));
    }

    @Override
    public final void dismiss() {
        if (!this.W && !this.V) {
            this.V = true;
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.w.setEnabled(false);
            if (this.h.isAttachedToWindow() && this.M != 0.0f) {
                a(0.0f);
            } else {
                b();
            }
        }
    }

    public final void e() {
        float f;
        float f2;
        float interpolation = i63.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.M / 0.4f)));
        float j = eu2.j(this.M, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = i63.h.getInterpolation(j);
        if (this.O) {
            double d = 6.614378f * j;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * j)));
        } else {
            f = interpolation2;
        }
        isf isfVar = this.r;
        float width = isfVar.getWidth();
        float height = isfVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float V1 = nm.V1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.Z;
        float f3 = centerY - iArr[1];
        float f4 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float V12 = nm.V1(centerX, isfVar.getLeft() + f5, f);
        float V13 = nm.V1((f4 * interpolation) + (f3 - (f4 / 2.0f)), isfVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - V12;
        float f10 = f3 - V13;
        float V14 = nm.V1((((sin * f10) + (cos * f9)) / V1) + f5, f5, interpolation2);
        float V15 = nm.V1((((cos * f10) + ((-sin) * f9)) / V1) + f6, f6, interpolation2);
        float f11 = V14 - f5;
        float f12 = V15 - f6;
        isfVar.setPivotX(V14);
        isfVar.setPivotY(V15);
        isfVar.setScaleX(V1);
        isfVar.setScaleY(V1);
        isfVar.setRotation(f8);
        isfVar.setRotationX(35.0f * f7);
        isfVar.setTranslationX((((cos * f11) - (sin * f12)) * V1) + ((V12 - isfVar.getLeft()) - V14));
        isfVar.setTranslationY(oq1.g(cos, f12, sin * f11, V1, (V13 - isfVar.getTop()) - V15));
        if (this.M > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        isfVar.setAlpha(f2);
        isfVar.setUseGyroscope(this.U * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.N = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.M);
        this.s.setAlpha(interpolation2);
        sn8 sn8Var = this.w;
        sn8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-nm.M(8.0f)) * f13);
        sn8Var.setTranslationY(nm.M(16.0f) * f13);
        sn8Var.setScaleX(nm.V1(0.8f, 1.0f, interpolation2));
        sn8Var.setScaleY(nm.V1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        z59 z59Var = this.h;
        setContentView(z59Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        z59Var.setSystemUiVisibility(1792);
        nm.o3(z59Var, !yle.I.o());
        nm.s3(window, !yle.I.o());
    }

    @Override
    public final void show() {
        if (!nm.O1(getContext())) {
            return;
        }
        l4a.d(new ps8(this, (byte) 7));
        super.show();
        WeakHashMap weakHashMap = cif.a;
        shf.c(this.h);
    }
}
