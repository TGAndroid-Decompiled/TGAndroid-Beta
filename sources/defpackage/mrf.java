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
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;
public final class mrf extends FrameLayout implements tie {
    public static final h63 W = h63.h;
    public int H;
    public final wie I;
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
    public final irf c;
    public final hpf d;
    public final FrameLayout e;
    public final TextView f;
    public final ck h;
    public ValueAnimator n;
    public xxa r;
    public xxa s;
    public boolean w;
    public boolean x;
    public boolean y;

    public mrf(int i, wie wieVar, Context context) {
        super(context);
        int i2 = aje.xi;
        this.a = i2;
        this.K = new ArrayList();
        this.M = 1.0f;
        this.O = "";
        this.P = new ArrayList();
        this.S = 0.5f;
        this.T = ",";
        this.U = ".";
        this.I = wieVar;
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
        addView(linearLayout, nqh.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(nm.M(1.0f));
        linearLayout.addView(frameLayout, nqh.r(59, 60, 16));
        this.H = nm.M(59.0f);
        hpf hpfVar = new hpf(60, context, true);
        this.d = hpfVar;
        hpfVar.g();
        frameLayout.addView(hpfVar, nqh.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = aje.t6;
        cke.X(textView, i3, wieVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(nm.r1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, nqh.e(-2, 60, 19));
        irf irfVar = new irf(this, context);
        this.c = irfVar;
        cke.X(irfVar, aje.A6, wieVar);
        cke.D(irfVar, i3, wieVar);
        irfVar.setHint("0");
        irfVar.setTextSize(1, 44.0f);
        irfVar.setTypeface(nm.r1("fonts/gram.ttf"));
        irfVar.setIncludeFontPadding(false);
        irfVar.setSingleLine(true);
        irfVar.setGravity(21);
        irfVar.setBackground(null);
        irfVar.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        irfVar.setMinWidth(nm.M(24.0f));
        irfVar.setHorizontallyScrolling(true);
        irfVar.setCursorWidth(3.0f);
        irfVar.setCursorSize(nm.M(48.0f));
        aje.u0(i2, wieVar);
        cke.l(irfVar, 30, i2, wieVar);
        cke.l(irfVar, 36, i2, wieVar);
        yje K = cke.K(0.3f, i2);
        cke.n(irfVar, 3, K.a, -1, 2, K.d, wieVar);
        irfVar.setAllowDrawCursor(true);
        irfVar.setInputType(8194);
        irfVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        irfVar.setImeOptions(33554438);
        linearLayout.addView(irfVar, nqh.r(-2, 60, 16));
        ck ckVar = new ck(context, false, true, false, true, true);
        this.h = ckVar;
        ckVar.c.m(0.35f, 420L, 3.5f, h63.h);
        ckVar.setScaleProperty(0.2f);
        ckVar.setAllowCancel(true);
        ckVar.getDrawable().c0 = new ehf(ckVar, (byte) 21);
        ckVar.setTextColor(aje.u0(this.a, wieVar));
        ckVar.setTextSize(nm.M(28.0f));
        ckVar.setTypeface(nm.r1("fonts/gram.ttf"));
        ckVar.setGravity(3);
        ckVar.getDrawable().T = false;
        ckVar.c(ki6.M0(2131749175, null), false, true);
        linearLayout.addView(ckVar, nqh.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new kye(this, (byte) 7));
        irfVar.addTextChangedListener(new w12(this, (byte) 1));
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
        xxa xxaVar = this.r;
        if (xxaVar != null) {
            xxaVar.d();
        }
        xxa xxaVar2 = this.s;
        if (xxaVar2 != null) {
            xxaVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        hpf hpfVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            hpfVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            hpfVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            hpfVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            hpfVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.H;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = hpfVar.getAlpha();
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
            hpfVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        hpfVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (hpfVar.getAlpha() < 0.01f) {
            hpfVar.setConversionWobble(f3);
        }
        xxa xxaVar3 = new xxa(new op4(hpfVar.getConversionWobble()));
        yxa yxaVar = new yxa(0.0f);
        yxaVar.a(0.3f);
        yxaVar.b(180.0f);
        xxaVar3.m = yxaVar;
        xxaVar3.f(0.1f);
        xxaVar3.a = (-f3) * 10.0f;
        xxaVar3.b(new j30(this, (byte) 21));
        xxaVar3.h();
        this.s = xxaVar3;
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
        xxa xxaVar4 = new xxa(textView, xxa.s);
        yxa yxaVar2 = new yxa(0.0f);
        yxaVar2.a(0.3f);
        yxaVar2.b(180.0f);
        xxaVar4.m = yxaVar2;
        xxaVar4.a = (-f4) * 10.0f;
        xxaVar4.h();
        this.r = xxaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new e77(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new igf(this, (byte) 14));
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
        irf irfVar = this.c;
        Editable text = irfVar.getText();
        boolean z = this.J;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(irfVar.getHint(), charSequence)) {
                irfVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                break;
            }
            jrf jrfVar = (jrf) arrayList.get(i);
            jrfVar.d = f;
            f += jrfVar.a();
            if (text.getSpanStart(jrfVar) >= 0) {
                text.setSpan(jrfVar, text.getSpanStart(jrfVar), text.getSpanEnd(jrfVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.M < 1.0f) {
            float measureText = irfVar.getPaint().measureText("0");
            int M2 = nm.M(24.0f);
            float f2 = this.Q;
            irfVar.setMinWidth(Math.max(M2, irfVar.getPaddingRight() + irfVar.getPaddingLeft() + Math.round((W.getInterpolation(this.M) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = nm.M(3.0f) + irfVar.getPaddingRight() + irfVar.getPaddingLeft();
            } else {
                M = nm.M(24.0f);
            }
            irfVar.setMinWidth(M);
        }
        irfVar.requestLayout();
        irfVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        uxb uxbVar;
        int i;
        int i2;
        boolean z6;
        int M;
        uxb uxbVar2;
        String str2;
        String str3;
        int i3;
        int i4;
        int i5;
        p63 p63Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.J;
        irf irfVar = this.c;
        ck ckVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = aje.Ul;
            } else {
                i3 = aje.xi;
            }
            this.a = i3;
            wie wieVar = this.I;
            int u0 = aje.u0(i3, wieVar);
            if (z) {
                i4 = aje.Ul;
            } else {
                i4 = aje.xi;
            }
            cke.X(textView, i4, wieVar);
            ckVar.c.v(u0, z2);
            ckVar.invalidate();
            cke.v(irfVar, this.a, wieVar);
            cke.l(irfVar, 36, this.a, wieVar);
            if (z) {
                i5 = aje.Ul;
            } else {
                i5 = aje.xi;
            }
            yje K = cke.K(0.3f, i5);
            cke.n(irfVar, 3, K.a, -1, 2, K.d, wieVar);
        }
        uxb j = p63Var.j();
        String g = p63Var.g();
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
            uxbVar = j;
            textView.getLayoutParams().width = (int) Math.ceil(textView.getPaint().measureText(str));
            textView.requestLayout();
        } else {
            uxbVar = j;
        }
        this.x = z;
        this.y = z3;
        if (!z) {
            i = nm.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = nm.M(8.0f);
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
            g = ki6.M0(2131749175, null);
        } else if (!z3) {
            g = str;
        }
        ckVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ckVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = nm.M(4.0f);
        }
        layoutParams.leftMargin = M;
        ckVar.setLayoutParams(layoutParams);
        if (z && uxbVar != null) {
            uxbVar2 = uxbVar;
            str2 = uxbVar2.thousandsSeparator;
            if (str2 == null) {
                str2 = "";
            }
        } else {
            uxbVar2 = uxbVar;
            str2 = ",";
        }
        if (z && uxbVar2 != null && !TextUtils.isEmpty(uxbVar2.decimalSeparator)) {
            str3 = uxbVar2.decimalSeparator;
        } else {
            str3 = ".";
        }
        if (TextUtils.equals(this.T, str2) && TextUtils.equals(this.U, str3)) {
            return;
        }
        b();
        this.T = str2;
        this.U = str3;
        f(irfVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        hpf hpfVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - hpfVar.getLeft()) - (hpfVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(g59.u(hpfVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - hpfVar.getTop(), f3) - (nm.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        ck ckVar = this.h;
        int visibility = ckVar.getVisibility();
        irf irfVar = this.c;
        if (visibility == 8) {
            right = irfVar.getRight();
        } else {
            right = ckVar.getRight();
        }
        float B = (1.0f - f2) * du2.B(irfVar.getLeft(), right, 2.0f, width);
        irfVar.setTranslationX(B);
        ckVar.setTranslationX(B);
        irfVar.setAlpha(f2);
        ckVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        hpfVar.setEnabled(z2);
        hpfVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mrf.f(android.text.Editable):void");
    }

    public vo getCurrencyView() {
        return this.h;
    }

    public hpf getDiamondView() {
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
        irf irfVar = this.c;
        int baseline = irfVar.getBaseline() + irfVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        ck ckVar = this.h;
        ckVar.setTranslationY((baseline - ckVar.getTop()) - ckVar.getBaseline());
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
        ck ckVar;
        irf irfVar = this.c;
        if (irfVar != null) {
            try {
                int u0 = aje.u0(this.a, this.I);
                irfVar.setCursorColor(u0);
                irfVar.setHandlesColor(u0);
                if (this.J && (ckVar = this.h) != null) {
                    ckVar.c.v(u0, false);
                    ckVar.invalidate();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
