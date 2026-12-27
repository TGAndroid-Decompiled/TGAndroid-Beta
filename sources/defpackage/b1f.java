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
public final class b1f extends FrameLayout implements hrd {
    public static final d93 W = d93.h;
    public int H;
    public final krd I;
    public final boolean J;
    public final ArrayList K;
    public ValueAnimator L;
    public float M;
    public float N;
    public String O;
    public final ArrayList P;
    public float Q;
    public float R;
    public float S;
    public String T;
    public String U;
    public boolean V;
    public int a;
    public final LinearLayout b;
    public final x0f c;
    public final vye d;
    public final FrameLayout e;
    public final TextView f;
    public final mk h;
    public ValueAnimator n;
    public z8b r;
    public z8b s;
    public boolean w;
    public boolean x;
    public boolean y;

    public b1f(int i, krd krdVar, Context context) {
        super(context);
        int i2 = ord.xi;
        this.a = i2;
        this.K = new ArrayList();
        this.M = 1.0f;
        this.O = "";
        this.P = new ArrayList();
        this.S = 0.5f;
        this.T = ",";
        this.U = ".";
        this.I = krdVar;
        this.J = true;
        setClipChildren(false);
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutDirection(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        addView(linearLayout, tzg.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(an.M(1.0f));
        linearLayout.addView(frameLayout, tzg.r(59, 60, 16));
        this.H = an.M(59.0f);
        vye vyeVar = new vye(60, context, true);
        this.d = vyeVar;
        vyeVar.g();
        frameLayout.addView(vyeVar, tzg.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = ord.t6;
        qsd.X(textView, i3, krdVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(an.r1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, tzg.e(-2, 60, 19));
        x0f x0fVar = new x0f(this, context);
        this.c = x0fVar;
        qsd.X(x0fVar, ord.A6, krdVar);
        qsd.D(x0fVar, i3, krdVar);
        x0fVar.setHint("0");
        x0fVar.setTextSize(1, 44.0f);
        x0fVar.setTypeface(an.r1("fonts/gram.ttf"));
        x0fVar.setIncludeFontPadding(false);
        x0fVar.setSingleLine(true);
        x0fVar.setGravity(21);
        x0fVar.setBackground(null);
        x0fVar.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
        x0fVar.setMinWidth(an.M(24.0f));
        x0fVar.setHorizontallyScrolling(true);
        x0fVar.setCursorWidth(3.0f);
        x0fVar.setCursorSize(an.M(48.0f));
        ord.u0(i2, krdVar);
        qsd.l(x0fVar, 30, i2, krdVar);
        qsd.l(x0fVar, 36, i2, krdVar);
        msd K = qsd.K(0.3f, i2);
        qsd.n(x0fVar, 3, K.a, -1, 2, K.d, krdVar);
        x0fVar.setAllowDrawCursor(true);
        x0fVar.setInputType(8194);
        x0fVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        x0fVar.setImeOptions(33554438);
        linearLayout.addView(x0fVar, tzg.r(-2, 60, 16));
        mk mkVar = new mk(context, false, true, false, true, true);
        this.h = mkVar;
        mkVar.c.m(0.35f, 420L, 3.5f, d93.h);
        mkVar.setScaleProperty(0.2f);
        mkVar.setAllowCancel(true);
        mkVar.getDrawable().c0 = new mre(mkVar, (byte) 18);
        mkVar.setTextColor(ord.u0(this.a, krdVar));
        mkVar.setTextSize(an.M(28.0f));
        mkVar.setTypeface(an.r1("fonts/gram.ttf"));
        mkVar.setGravity(3);
        mkVar.getDrawable().T = false;
        mkVar.c(qo6.M0(2131749175, null), false, true);
        linearLayout.addView(mkVar, tzg.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new i7e(this, (byte) 7));
        x0fVar.addTextChangedListener(new r32(this, (byte) 1));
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
        z8b z8bVar = this.r;
        if (z8bVar != null) {
            z8bVar.d();
        }
        z8b z8bVar2 = this.s;
        if (z8bVar2 != null) {
            z8bVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        vye vyeVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            vyeVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            vyeVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            vyeVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            vyeVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.H;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = vyeVar.getAlpha();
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
            vyeVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        vyeVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (vyeVar.getAlpha() < 0.01f) {
            vyeVar.setConversionWobble(f3);
        }
        z8b z8bVar3 = new z8b(new mt4(vyeVar.getConversionWobble()));
        a9b a9bVar = new a9b(0.0f);
        a9bVar.a(0.3f);
        a9bVar.b(180.0f);
        z8bVar3.m = a9bVar;
        z8bVar3.f(0.1f);
        z8bVar3.a = (-f3) * 10.0f;
        z8bVar3.b(new y30(this, (byte) 21));
        z8bVar3.h();
        this.s = z8bVar3;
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
        z8b z8bVar4 = new z8b(textView, z8b.s);
        a9b a9bVar2 = new a9b(0.0f);
        a9bVar2.a(0.3f);
        a9bVar2.b(180.0f);
        z8bVar4.m = a9bVar2;
        z8bVar4.a = (-f4) * 10.0f;
        z8bVar4.h();
        this.r = z8bVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new ce7(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new dqe(this, (byte) 12));
        this.n.start();
    }

    public final void b() {
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.L = null;
            this.M = 1.0f;
            c();
        }
    }

    public final void c() {
        int M;
        CharSequence charSequence;
        x0f x0fVar = this.c;
        Editable text = x0fVar.getText();
        boolean z = this.J;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(x0fVar.getHint(), charSequence)) {
                x0fVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                break;
            }
            y0f y0fVar = (y0f) arrayList.get(i);
            y0fVar.d = f;
            f += y0fVar.a();
            if (text.getSpanStart(y0fVar) >= 0) {
                text.setSpan(y0fVar, text.getSpanStart(y0fVar), text.getSpanEnd(y0fVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.M < 1.0f) {
            float measureText = x0fVar.getPaint().measureText("0");
            int M2 = an.M(24.0f);
            float f2 = this.Q;
            x0fVar.setMinWidth(Math.max(M2, x0fVar.getPaddingRight() + x0fVar.getPaddingLeft() + Math.round((W.getInterpolation(this.M) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = an.M(3.0f) + x0fVar.getPaddingRight() + x0fVar.getPaddingLeft();
            } else {
                M = an.M(24.0f);
            }
            x0fVar.setMinWidth(M);
        }
        x0fVar.requestLayout();
        x0fVar.invalidate();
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
        l93 l93Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.J;
        x0f x0fVar = this.c;
        mk mkVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = ord.Ul;
            } else {
                i3 = ord.xi;
            }
            this.a = i3;
            krd krdVar = this.I;
            int u0 = ord.u0(i3, krdVar);
            if (z) {
                i4 = ord.Ul;
            } else {
                i4 = ord.xi;
            }
            qsd.X(textView, i4, krdVar);
            mkVar.c.v(u0, z2);
            mkVar.invalidate();
            qsd.v(x0fVar, this.a, krdVar);
            qsd.l(x0fVar, 36, this.a, krdVar);
            if (z) {
                i5 = ord.Ul;
            } else {
                i5 = ord.xi;
            }
            msd K = qsd.K(0.3f, i5);
            qsd.n(x0fVar, 3, K.a, -1, 2, K.d, krdVar);
        }
        TL_wallet.currencyRate j = l93Var.j();
        String g = l93Var.g();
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
            i = an.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = an.M(8.0f);
            } else {
                i2 = 0;
            }
            i = ceil + i2;
        } else {
            i = 0;
        }
        this.H = i;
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
            g = qo6.M0(2131749175, null);
        } else if (!z3) {
            g = str;
        }
        mkVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mkVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = an.M(4.0f);
        }
        layoutParams.leftMargin = M;
        mkVar.setLayoutParams(layoutParams);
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
        if (TextUtils.equals(this.T, str2) && TextUtils.equals(this.U, str3)) {
            return;
        }
        b();
        this.T = str2;
        this.U = str3;
        f(x0fVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        vye vyeVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - vyeVar.getLeft()) - (vyeVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(de9.u(vyeVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - vyeVar.getTop(), f3) - (an.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        mk mkVar = this.h;
        int visibility = mkVar.getVisibility();
        x0f x0fVar = this.c;
        if (visibility == 8) {
            right = x0fVar.getRight();
        } else {
            right = mkVar.getRight();
        }
        float B = (1.0f - f2) * sw2.B(x0fVar.getLeft(), right, 2.0f, width);
        x0fVar.setTranslationX(B);
        mkVar.setTranslationX(B);
        x0fVar.setAlpha(f2);
        mkVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        vyeVar.setEnabled(z2);
        vyeVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b1f.f(android.text.Editable):void");
    }

    public ip getCurrencyView() {
        return this.h;
    }

    public vye getDiamondView() {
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
        x0f x0fVar = this.c;
        int baseline = x0fVar.getBaseline() + x0fVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        mk mkVar = this.h;
        mkVar.setTranslationY((baseline - mkVar.getTop()) - mkVar.getBaseline());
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
        this.V = true;
        try {
            this.c.setText(str);
        } finally {
            this.V = false;
        }
    }

    public void setScaleProperty(float f) {
        this.S = 1.0f - Math.max(0.0f, Math.min(1.0f, f));
    }

    @Override
    public final void updateColors() {
        mk mkVar;
        x0f x0fVar = this.c;
        if (x0fVar != null) {
            try {
                int u0 = ord.u0(this.a, this.I);
                x0fVar.setCursorColor(u0);
                x0fVar.setHandlesColor(u0);
                if (this.J && (mkVar = this.h) != null) {
                    mkVar.c.v(u0, false);
                    mkVar.invalidate();
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
