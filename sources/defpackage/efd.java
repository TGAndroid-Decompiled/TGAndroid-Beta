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
public final class efd extends FrameLayout implements c6c {
    public static final i83 W = i83.h;
    public int H;
    public final f6c I;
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
    public final afd c;
    public final add d;
    public final FrameLayout e;
    public final TextView f;
    public final nj h;
    public ValueAnimator n;
    public j7b r;
    public j7b s;
    public boolean w;
    public boolean x;
    public boolean y;

    public efd(int i, f6c f6cVar, Context context) {
        super(context);
        int i2 = j6c.xi;
        this.a = i2;
        this.K = new ArrayList();
        this.M = 1.0f;
        this.O = "";
        this.P = new ArrayList();
        this.S = 0.5f;
        this.T = ",";
        this.U = ".";
        this.I = f6cVar;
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
        addView(linearLayout, zdf.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(cm.M(1.0f));
        linearLayout.addView(frameLayout, zdf.r(59, 60, 16));
        this.H = cm.M(59.0f);
        add addVar = new add(60, context, true);
        this.d = addVar;
        addVar.g();
        frameLayout.addView(addVar, zdf.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = j6c.t6;
        m7c.X(textView, i3, f6cVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(cm.q1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, zdf.e(-2, 60, 19));
        afd afdVar = new afd(this, context);
        this.c = afdVar;
        m7c.X(afdVar, j6c.A6, f6cVar);
        m7c.D(afdVar, i3, f6cVar);
        afdVar.setHint("0");
        afdVar.setTextSize(1, 44.0f);
        afdVar.setTypeface(cm.q1("fonts/gram.ttf"));
        afdVar.setIncludeFontPadding(false);
        afdVar.setSingleLine(true);
        afdVar.setGravity(21);
        afdVar.setBackground(null);
        afdVar.setPadding(cm.M(3.0f), 0, cm.M(3.0f), 0);
        afdVar.setMinWidth(cm.M(24.0f));
        afdVar.setHorizontallyScrolling(true);
        afdVar.setCursorWidth(3.0f);
        afdVar.setCursorSize(cm.M(48.0f));
        j6c.u0(i2, f6cVar);
        m7c.l(afdVar, 30, i2, f6cVar);
        m7c.l(afdVar, 36, i2, f6cVar);
        i7c K = m7c.K(0.3f, i2);
        m7c.n(afdVar, 3, K.a, -1, 2, K.d, f6cVar);
        afdVar.setAllowDrawCursor(true);
        afdVar.setInputType(8194);
        afdVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        afdVar.setImeOptions(33554438);
        linearLayout.addView(afdVar, zdf.r(-2, 60, 16));
        nj njVar = new nj(context, false, true, false, true, true);
        this.h = njVar;
        njVar.c.m(0.35f, 420L, 3.5f, i83.h);
        njVar.setScaleProperty(0.2f);
        njVar.setAllowCancel(true);
        njVar.getDrawable().c0 = new m6d(njVar, (byte) 15);
        njVar.setTextColor(j6c.u0(this.a, f6cVar));
        njVar.setTextSize(cm.M(28.0f));
        njVar.setTypeface(cm.q1("fonts/gram.ttf"));
        njVar.setGravity(3);
        njVar.getDrawable().T = false;
        njVar.c(on6.M0(2131749218, null), false, true);
        linearLayout.addView(njVar, zdf.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new avc(this, (byte) 5));
        afdVar.addTextChangedListener(new b32(this, (byte) 1));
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
        j7b j7bVar = this.r;
        if (j7bVar != null) {
            j7bVar.d();
        }
        j7b j7bVar2 = this.s;
        if (j7bVar2 != null) {
            j7bVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        add addVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            addVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            addVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            addVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            addVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.H;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = addVar.getAlpha();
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
            addVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        addVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (addVar.getAlpha() < 0.01f) {
            addVar.setConversionWobble(f3);
        }
        j7b j7bVar3 = new j7b(new ns4(addVar.getConversionWobble()));
        k7b k7bVar = new k7b(0.0f);
        k7bVar.a(0.3f);
        k7bVar.b(180.0f);
        j7bVar3.m = k7bVar;
        j7bVar3.f(0.1f);
        j7bVar3.a = (-f3) * 10.0f;
        j7bVar3.b(new z20(this, (byte) 21));
        j7bVar3.h();
        this.s = j7bVar3;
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
        j7b j7bVar4 = new j7b(textView, j7b.s);
        k7b k7bVar2 = new k7b(0.0f);
        k7bVar2.a(0.3f);
        k7bVar2.b(180.0f);
        j7bVar4.m = k7bVar2;
        j7bVar4.a = (-f4) * 10.0f;
        j7bVar4.h();
        this.r = j7bVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new wc7(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new n7d(this, (byte) 9));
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
        afd afdVar = this.c;
        Editable text = afdVar.getText();
        boolean z = this.J;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(afdVar.getHint(), charSequence)) {
                afdVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                break;
            }
            bfd bfdVar = (bfd) arrayList.get(i);
            bfdVar.d = f;
            f += bfdVar.a();
            if (text.getSpanStart(bfdVar) >= 0) {
                text.setSpan(bfdVar, text.getSpanStart(bfdVar), text.getSpanEnd(bfdVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.M < 1.0f) {
            float measureText = afdVar.getPaint().measureText("0");
            int M2 = cm.M(24.0f);
            float f2 = this.Q;
            afdVar.setMinWidth(Math.max(M2, afdVar.getPaddingRight() + afdVar.getPaddingLeft() + Math.round((W.getInterpolation(this.M) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = cm.M(3.0f) + afdVar.getPaddingRight() + afdVar.getPaddingLeft();
            } else {
                M = cm.M(24.0f);
            }
            afdVar.setMinWidth(M);
        }
        afdVar.requestLayout();
        afdVar.invalidate();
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
        q83 q83Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.J;
        afd afdVar = this.c;
        nj njVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = j6c.Ul;
            } else {
                i3 = j6c.xi;
            }
            this.a = i3;
            f6c f6cVar = this.I;
            int u0 = j6c.u0(i3, f6cVar);
            if (z) {
                i4 = j6c.Ul;
            } else {
                i4 = j6c.xi;
            }
            m7c.X(textView, i4, f6cVar);
            njVar.c.v(u0, z2);
            njVar.invalidate();
            m7c.v(afdVar, this.a, f6cVar);
            m7c.l(afdVar, 36, this.a, f6cVar);
            if (z) {
                i5 = j6c.Ul;
            } else {
                i5 = j6c.xi;
            }
            i7c K = m7c.K(0.3f, i5);
            m7c.n(afdVar, 3, K.a, -1, 2, K.d, f6cVar);
        }
        TL_wallet.currencyRate j = q83Var.j();
        String g = q83Var.g();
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
            i = cm.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = cm.M(8.0f);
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
            g = on6.M0(2131749218, null);
        } else if (!z3) {
            g = str;
        }
        njVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) njVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = cm.M(4.0f);
        }
        layoutParams.leftMargin = M;
        njVar.setLayoutParams(layoutParams);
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
        f(afdVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        add addVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - addVar.getLeft()) - (addVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(le9.v(addVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - addVar.getTop(), f3) - (cm.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        nj njVar = this.h;
        int visibility = njVar.getVisibility();
        afd afdVar = this.c;
        if (visibility == 8) {
            right = afdVar.getRight();
        } else {
            right = njVar.getRight();
        }
        float B = (1.0f - f2) * xv2.B(afdVar.getLeft(), right, 2.0f, width);
        afdVar.setTranslationX(B);
        njVar.setTranslationX(B);
        afdVar.setAlpha(f2);
        njVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        addVar.setEnabled(z2);
        addVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.efd.f(android.text.Editable):void");
    }

    public ko getCurrencyView() {
        return this.h;
    }

    public add getDiamondView() {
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
        afd afdVar = this.c;
        int baseline = afdVar.getBaseline() + afdVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        nj njVar = this.h;
        njVar.setTranslationY((baseline - njVar.getTop()) - njVar.getBaseline());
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
        nj njVar;
        afd afdVar = this.c;
        if (afdVar != null) {
            try {
                int u0 = j6c.u0(this.a, this.I);
                afdVar.setCursorColor(u0);
                afdVar.setHandlesColor(u0);
                if (this.J && (njVar = this.h) != null) {
                    njVar.c.v(u0, false);
                    njVar.invalidate();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
