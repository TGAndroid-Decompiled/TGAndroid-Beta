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
public final class d8d extends FrameLayout implements h0c {
    public static final a73 T = a73.h;
    public int E;
    public final k0c F;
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
    public final z7d c;
    public final y5d d;
    public final FrameLayout e;
    public final TextView f;
    public final mj h;
    public ValueAnimator n;
    public l1b r;
    public l1b s;
    public boolean w;
    public boolean x;
    public boolean y;

    public d8d(int i, k0c k0cVar, Context context) {
        super(context);
        int i2 = p0c.xi;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = k0cVar;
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
        addView(linearLayout, o6f.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(bm.M(1.0f));
        linearLayout.addView(frameLayout, o6f.r(59, 60, 16));
        this.E = bm.M(59.0f);
        y5d y5dVar = new y5d(60, context, true);
        this.d = y5dVar;
        y5dVar.g();
        frameLayout.addView(y5dVar, o6f.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = p0c.t6;
        r1c.X(textView, i3, k0cVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(bm.r1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, o6f.e(-2, 60, 19));
        z7d z7dVar = new z7d(this, context);
        this.c = z7dVar;
        r1c.X(z7dVar, p0c.A6, k0cVar);
        r1c.D(z7dVar, i3, k0cVar);
        z7dVar.setHint("0");
        z7dVar.setTextSize(1, 44.0f);
        z7dVar.setTypeface(bm.r1("fonts/gram.ttf"));
        z7dVar.setIncludeFontPadding(false);
        z7dVar.setSingleLine(true);
        z7dVar.setGravity(21);
        z7dVar.setBackground(null);
        z7dVar.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        z7dVar.setMinWidth(bm.M(24.0f));
        z7dVar.setHorizontallyScrolling(true);
        z7dVar.setCursorWidth(3.0f);
        z7dVar.setCursorSize(bm.M(48.0f));
        p0c.u0(i2, k0cVar);
        r1c.l(z7dVar, 30, i2, k0cVar);
        r1c.l(z7dVar, 36, i2, k0cVar);
        n1c K = r1c.K(0.3f, i2);
        r1c.n(z7dVar, 3, K.a, -1, 2, K.d, k0cVar);
        z7dVar.setAllowDrawCursor(true);
        z7dVar.setInputType(8194);
        z7dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        z7dVar.setImeOptions(33554438);
        linearLayout.addView(z7dVar, o6f.r(-2, 60, 16));
        mj mjVar = new mj(context, false, true, false, true, true);
        this.h = mjVar;
        mjVar.c.m(0.35f, 420L, 3.5f, a73.h);
        mjVar.setScaleProperty(0.2f);
        mjVar.setAllowCancel(true);
        mjVar.getDrawable().c0 = new j6d(mjVar, (byte) 3);
        mjVar.setTextColor(p0c.u0(this.a, k0cVar));
        mjVar.setTextSize(bm.M(28.0f));
        mjVar.setTypeface(bm.r1("fonts/gram.ttf"));
        mjVar.setGravity(3);
        mjVar.getDrawable().T = false;
        mjVar.c(wi6.M0(2131749205, null), false, true);
        linearLayout.addView(mjVar, o6f.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new umc(this, (byte) 5));
        z7dVar.addTextChangedListener(new s12(this, (byte) 1));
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
        l1b l1bVar = this.r;
        if (l1bVar != null) {
            l1bVar.d();
        }
        l1b l1bVar2 = this.s;
        if (l1bVar2 != null) {
            l1bVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        y5d y5dVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            y5dVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            y5dVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            y5dVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            y5dVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = y5dVar.getAlpha();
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
            y5dVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        y5dVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (y5dVar.getAlpha() < 0.01f) {
            y5dVar.setConversionWobble(f3);
        }
        l1b l1bVar3 = new l1b(new to4(y5dVar.getConversionWobble()));
        m1b m1bVar = new m1b(0.0f);
        m1bVar.a(0.3f);
        m1bVar.b(180.0f);
        l1bVar3.m = m1bVar;
        l1bVar3.f(0.1f);
        l1bVar3.a = (-f3) * 10.0f;
        l1bVar3.b(new p20(this, (byte) 21));
        l1bVar3.h();
        this.s = l1bVar3;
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
        l1b l1bVar4 = new l1b(textView, l1b.s);
        m1b m1bVar2 = new m1b(0.0f);
        m1bVar2.a(0.3f);
        m1bVar2.b(180.0f);
        l1bVar4.m = m1bVar2;
        l1bVar4.a = (-f4) * 10.0f;
        l1bVar4.h();
        this.r = l1bVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new j87(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new l0d(this, (byte) 9));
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
        z7d z7dVar = this.c;
        Editable text = z7dVar.getText();
        boolean z = this.G;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(z7dVar.getHint(), charSequence)) {
                z7dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            a8d a8dVar = (a8d) arrayList.get(i);
            a8dVar.d = f;
            f += a8dVar.a();
            if (text.getSpanStart(a8dVar) >= 0) {
                text.setSpan(a8dVar, text.getSpanStart(a8dVar), text.getSpanEnd(a8dVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.J < 1.0f) {
            float measureText = z7dVar.getPaint().measureText("0");
            int M2 = bm.M(24.0f);
            float f2 = this.N;
            z7dVar.setMinWidth(Math.max(M2, z7dVar.getPaddingRight() + z7dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = bm.M(3.0f) + z7dVar.getPaddingRight() + z7dVar.getPaddingLeft();
            } else {
                M = bm.M(24.0f);
            }
            z7dVar.setMinWidth(M);
        }
        z7dVar.requestLayout();
        z7dVar.invalidate();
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
        i73 i73Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.G;
        z7d z7dVar = this.c;
        mj mjVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = p0c.Ul;
            } else {
                i3 = p0c.xi;
            }
            this.a = i3;
            k0c k0cVar = this.F;
            int u0 = p0c.u0(i3, k0cVar);
            if (z) {
                i4 = p0c.Ul;
            } else {
                i4 = p0c.xi;
            }
            r1c.X(textView, i4, k0cVar);
            mjVar.c.v(u0, z2);
            mjVar.invalidate();
            r1c.v(z7dVar, this.a, k0cVar);
            r1c.l(z7dVar, 36, this.a, k0cVar);
            if (z) {
                i5 = p0c.Ul;
            } else {
                i5 = p0c.xi;
            }
            n1c K = r1c.K(0.3f, i5);
            r1c.n(z7dVar, 3, K.a, -1, 2, K.d, k0cVar);
        }
        TL_wallet.currencyRate j = i73Var.j();
        String g = i73Var.g();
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
            i = bm.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = bm.M(8.0f);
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
            g = wi6.M0(2131749205, null);
        } else if (!z3) {
            g = str;
        }
        mjVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mjVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = bm.M(4.0f);
        }
        layoutParams.leftMargin = M;
        mjVar.setLayoutParams(layoutParams);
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
        f(z7dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        y5d y5dVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - y5dVar.getLeft()) - (y5dVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(nu9.e(y5dVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - y5dVar.getTop(), f3) - (bm.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        mj mjVar = this.h;
        int visibility = mjVar.getVisibility();
        z7d z7dVar = this.c;
        if (visibility == 8) {
            right = z7dVar.getRight();
        } else {
            right = mjVar.getRight();
        }
        float A = (1.0f - f2) * xu2.A(z7dVar.getLeft(), right, 2.0f, width);
        z7dVar.setTranslationX(A);
        mjVar.setTranslationX(A);
        z7dVar.setAlpha(f2);
        mjVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        y5dVar.setEnabled(z2);
        y5dVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d8d.f(android.text.Editable):void");
    }

    public jo getCurrencyView() {
        return this.h;
    }

    public y5d getDiamondView() {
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
        z7d z7dVar = this.c;
        int baseline = z7dVar.getBaseline() + z7dVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        mj mjVar = this.h;
        mjVar.setTranslationY((baseline - mjVar.getTop()) - mjVar.getBaseline());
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
        mj mjVar;
        z7d z7dVar = this.c;
        if (z7dVar != null) {
            try {
                int u0 = p0c.u0(this.a, this.F);
                z7dVar.setCursorColor(u0);
                z7dVar.setHandlesColor(u0);
                if (this.G && (mjVar = this.h) != null) {
                    mjVar.c.v(u0, false);
                    mjVar.invalidate();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
