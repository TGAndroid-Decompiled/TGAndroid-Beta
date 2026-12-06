package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;
public final class d2d extends FrameLayout implements kvb {
    public static final n63 T = n63.h;
    public int E;
    public final nvb F;
    public final boolean G;
    public final ArrayList H;
    public ValueAnimator I;
    public float J;
    public float K;
    public String L;
    public final ArrayList M;
    public float N;
    public float O;
    public float P;
    public String Q;
    public String R;
    public boolean S;
    public int a;
    public final LinearLayout b;
    public final z1d c;
    public final c0d d;
    public final FrameLayout e;
    public final TextView f;
    public final gj h;
    public ValueAnimator n;
    public jxa r;
    public jxa s;
    public boolean w;
    public boolean x;
    public boolean y;

    public d2d(int i, nvb nvbVar, Context context) {
        super(context);
        int i2 = svb.Di;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = nvbVar;
        this.G = true;
        setClipChildren(false);
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutDirection(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        addView(linearLayout, n0f.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(ul.M(1.0f));
        linearLayout.addView(frameLayout, n0f.r(59, 60, 16));
        this.E = ul.M(59.0f);
        c0d c0dVar = new c0d(60, context, true);
        this.d = c0dVar;
        c0dVar.g();
        frameLayout.addView(c0dVar, n0f.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = svb.z6;
        qwb.X(textView, i3, nvbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(ul.p1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, n0f.e(-2, 60, 19));
        z1d z1dVar = new z1d(this, context);
        this.c = z1dVar;
        qwb.X(z1dVar, svb.G6, nvbVar);
        qwb.D(z1dVar, i3, nvbVar);
        z1dVar.setHint("0");
        z1dVar.setTextSize(1, 44.0f);
        z1dVar.setTypeface(ul.p1("fonts/gram.ttf"));
        z1dVar.setIncludeFontPadding(false);
        z1dVar.setSingleLine(true);
        z1dVar.setGravity(21);
        z1dVar.setBackground(null);
        z1dVar.setPadding(ul.M(3.0f), 0, ul.M(3.0f), 0);
        z1dVar.setMinWidth(ul.M(24.0f));
        z1dVar.setHorizontallyScrolling(true);
        z1dVar.setCursorWidth(3.0f);
        z1dVar.setCursorSize(ul.M(48.0f));
        svb.w0(i2, nvbVar);
        qwb.l(z1dVar, 30, i2, nvbVar);
        qwb.l(z1dVar, 36, i2, nvbVar);
        mwb K = qwb.K(0.3f, i2);
        qwb.n(z1dVar, 3, K.a, -1, 2, K.d, nvbVar);
        z1dVar.setAllowDrawCursor(true);
        z1dVar.setInputType(8194);
        z1dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        z1dVar.setImeOptions(33554438);
        linearLayout.addView(z1dVar, n0f.r(-2, 60, 16));
        gj gjVar = new gj(context, false, true, false, true, true);
        this.h = gjVar;
        gjVar.c.m(0.35f, 420L, 3.5f, n63.h);
        gjVar.setScaleProperty(0.2f);
        gjVar.setAllowCancel(true);
        gjVar.getDrawable().c0 = new unc(gjVar, (byte) 26);
        gjVar.setTextColor(svb.w0(this.a, nvbVar));
        gjVar.setTextSize(ul.M(28.0f));
        gjVar.setTypeface(ul.p1("fonts/gram.ttf"));
        gjVar.setGravity(3);
        gjVar.getDrawable().T = false;
        gjVar.c(fg6.M0(2131749280, null), false, true);
        linearLayout.addView(gjVar, n0f.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new mya(this, (byte) 29));
        z1dVar.addTextChangedListener(new z12(this, (byte) 1));
    }

    public final void a(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        jxa jxaVar = this.r;
        if (jxaVar != null) {
            jxaVar.d();
        }
        jxa jxaVar2 = this.s;
        if (jxaVar2 != null) {
            jxaVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        c0d c0dVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            c0dVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            c0dVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            c0dVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            c0dVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = c0dVar.getAlpha();
        float alpha2 = textView.getAlpha();
        if (this.x) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        if (this.y) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        if (alpha > 0.0f || f > 0.0f) {
            c0dVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        c0dVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (c0dVar.getAlpha() < 0.01f) {
            c0dVar.setConversionWobble(f3);
        }
        jxa jxaVar3 = new jxa(new ao4(c0dVar.getConversionWobble()));
        kxa kxaVar = new kxa(0.0f);
        kxaVar.a(0.3f);
        kxaVar.b(180.0f);
        jxaVar3.m = kxaVar;
        jxaVar3.f(0.1f);
        jxaVar3.a = (-f3) * 10.0f;
        jxaVar3.b(new l20(this, (byte) 21));
        jxaVar3.h();
        this.s = jxaVar3;
        if (this.x) {
            f4 = 18.0f;
        } else {
            f4 = -18.0f;
        }
        textView.setPivotX(textView.getLayoutParams().width / 2.0f);
        textView.setPivotY(0.0f);
        if (textView.getAlpha() < 0.01f) {
            textView.setRotation(f4);
        }
        jxa jxaVar4 = new jxa(textView, jxa.s);
        kxa kxaVar2 = new kxa(0.0f);
        kxaVar2.a(0.3f);
        kxaVar2.b(180.0f);
        jxaVar4.m = kxaVar2;
        jxaVar4.a = (-f4) * 10.0f;
        jxaVar4.h();
        this.r = jxaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new n57(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new xwc(this, (byte) 6));
        this.n.start();
    }

    public final void b() {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
            this.J = 1.0f;
            c();
        }
    }

    public final void c() {
        int M;
        CharSequence charSequence;
        z1d z1dVar = this.c;
        Editable text = z1dVar.getText();
        boolean z = this.G;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(z1dVar.getHint(), charSequence)) {
                z1dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            a2d a2dVar = (a2d) arrayList.get(i);
            a2dVar.d = f;
            f += a2dVar.a();
            if (text.getSpanStart(a2dVar) >= 0) {
                text.setSpan(a2dVar, text.getSpanStart(a2dVar), text.getSpanEnd(a2dVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.J < 1.0f) {
            float measureText = z1dVar.getPaint().measureText("0");
            int M2 = ul.M(24.0f);
            float f2 = this.N;
            z1dVar.setMinWidth(Math.max(M2, z1dVar.getPaddingRight() + z1dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = ul.M(3.0f) + z1dVar.getPaddingRight() + z1dVar.getPaddingLeft();
            } else {
                M = ul.M(24.0f);
            }
            z1dVar.setMinWidth(M);
        }
        z1dVar.requestLayout();
        z1dVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        TL_wallet.currencyRate currencyrate;
        int i;
        int i2;
        boolean z6;
        int M;
        TL_wallet.currencyRate currencyrate2;
        String str2;
        String str3;
        int i3;
        int i4;
        int i5;
        v63 v63Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.G;
        z1d z1dVar = this.c;
        gj gjVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = svb.am;
            } else {
                i3 = svb.Di;
            }
            this.a = i3;
            nvb nvbVar = this.F;
            int w0 = svb.w0(i3, nvbVar);
            if (z) {
                i4 = svb.am;
            } else {
                i4 = svb.Di;
            }
            qwb.X(textView, i4, nvbVar);
            gjVar.c.v(w0, z2);
            gjVar.invalidate();
            qwb.v(z1dVar, this.a, nvbVar);
            qwb.l(z1dVar, 36, this.a, nvbVar);
            if (z) {
                i5 = svb.am;
            } else {
                i5 = svb.Di;
            }
            mwb K = qwb.K(0.3f, i5);
            qwb.n(z1dVar, 3, K.a, -1, 2, K.d, nvbVar);
        }
        TL_wallet.currencyRate j = v63Var.j();
        String g = v63Var.g();
        boolean equals = TextUtils.equals(g, "USD");
        if (j != null && !TextUtils.isEmpty(j.symbol)) {
            str = j.symbol;
        } else if (equals) {
            str = "$";
        } else {
            str = g;
        }
        if (z && (j == null ? equals : j.symbolLeft)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (j != null && j.spaceBetween) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (this.x == z && this.y == z3 && (!z3 || TextUtils.equals(textView.getText(), str))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z3) {
            textView.setText(str);
            currencyrate = j;
            textView.getLayoutParams().width = (int) Math.ceil(textView.getPaint().measureText(str));
            textView.requestLayout();
        } else {
            currencyrate = j;
        }
        this.x = z;
        this.y = z3;
        if (!z) {
            i = ul.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = ul.M(8.0f);
            } else {
                i2 = 0;
            }
            i = ceil + i2;
        } else {
            i = 0;
        }
        this.E = i;
        if (z5 || !this.w) {
            if (z2 && z5) {
                z6 = true;
            } else {
                z6 = false;
            }
            a(z6);
        }
        this.w = true;
        if (!z) {
            g = fg6.M0(2131749280, null);
        } else if (!z3) {
            g = str;
        }
        gjVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) gjVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = ul.M(4.0f);
        }
        layoutParams.leftMargin = M;
        gjVar.setLayoutParams(layoutParams);
        if (z && currencyrate != null) {
            currencyrate2 = currencyrate;
            str2 = currencyrate2.thousandsSeparator;
            if (str2 == null) {
                str2 = "";
            }
        } else {
            currencyrate2 = currencyrate;
            str2 = ",";
        }
        if (z && currencyrate2 != null && !TextUtils.isEmpty(currencyrate2.decimalSeparator)) {
            str3 = currencyrate2.decimalSeparator;
        } else {
            str3 = ".";
        }
        if (TextUtils.equals(this.Q, str2) && TextUtils.equals(this.R, str3)) {
            return;
        }
        b();
        this.Q = str2;
        this.R = str3;
        f(z1dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        c0d c0dVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - c0dVar.getLeft()) - (c0dVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(to9.e(c0dVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - c0dVar.getTop(), f3) - (ul.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        gj gjVar = this.h;
        int visibility = gjVar.getVisibility();
        z1d z1dVar = this.c;
        if (visibility == 8) {
            right = z1dVar.getRight();
        } else {
            right = gjVar.getRight();
        }
        float A = (1.0f - f2) * gu2.A(z1dVar.getLeft(), right, 2.0f, width);
        z1dVar.setTranslationX(A);
        gjVar.setTranslationX(A);
        z1dVar.setAlpha(f2);
        gjVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        c0dVar.setEnabled(z2);
        c0dVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d2d.f(android.text.Editable):void");
    }

    public ao getCurrencyView() {
        return this.h;
    }

    public c0d getDiamondView() {
        return this.d;
    }

    public EditTextBoldCursor getEditText() {
        return this.c;
    }

    @Override
    public final void onDetachedFromWindow() {
        b();
        a(false);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z1d z1dVar = this.c;
        int baseline = z1dVar.getBaseline() + z1dVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        gj gjVar = this.h;
        gjVar.setTranslationY((baseline - gjVar.getTop()) - gjVar.getBaseline());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(0, makeMeasureSpec);
        float min = Math.min(1.0f, getMeasuredWidth() / Math.max(1, linearLayout.getMeasuredWidth()));
        linearLayout.setPivotX(linearLayout.getMeasuredWidth() / 2.0f);
        linearLayout.setPivotY(linearLayout.getMeasuredHeight() / 2.0f);
        linearLayout.setScaleX(min);
        linearLayout.setScaleY(min);
    }

    public void setAmountText(String str) {
        this.S = true;
        try {
            this.c.setText(str);
        } finally {
            this.S = false;
        }
    }

    public void setScaleProperty(float f) {
        this.P = 1.0f - Math.max(0.0f, Math.min(1.0f, f));
    }

    @Override
    public final void updateColors() {
        gj gjVar;
        z1d z1dVar = this.c;
        if (z1dVar != null) {
            try {
                int w0 = svb.w0(this.a, this.F);
                z1dVar.setCursorColor(w0);
                z1dVar.setHandlesColor(w0);
                if (this.G && (gjVar = this.h) != null) {
                    gjVar.c.v(w0, false);
                    gjVar.invalidate();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
