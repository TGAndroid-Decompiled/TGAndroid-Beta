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
public final class j0d extends FrameLayout implements ptb {
    public static final j63 T = j63.h;
    public int E;
    public final stb F;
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
    public final f0d c;
    public final fyc d;
    public final FrameLayout e;
    public final TextView f;
    public final zi h;
    public ValueAnimator n;
    public nva r;
    public nva s;
    public boolean w;
    public boolean x;
    public boolean y;

    public j0d(int i, stb stbVar, Context context) {
        super(context);
        int i2 = xtb.Fi;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = stbVar;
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
        addView(linearLayout, tye.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(ol.M(1.0f));
        linearLayout.addView(frameLayout, tye.r(59, 60, 16));
        this.E = ol.M(59.0f);
        fyc fycVar = new fyc(60, context, true);
        this.d = fycVar;
        fycVar.g();
        frameLayout.addView(fycVar, tye.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = xtb.z6;
        vub.X(textView, i3, stbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(ol.o1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, tye.e(-2, 60, 19));
        f0d f0dVar = new f0d(this, context);
        this.c = f0dVar;
        vub.X(f0dVar, xtb.G6, stbVar);
        vub.D(f0dVar, i3, stbVar);
        f0dVar.setHint("0");
        f0dVar.setTextSize(1, 44.0f);
        f0dVar.setTypeface(ol.o1("fonts/gram.ttf"));
        f0dVar.setIncludeFontPadding(false);
        f0dVar.setSingleLine(true);
        f0dVar.setGravity(21);
        f0dVar.setBackground(null);
        f0dVar.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
        f0dVar.setMinWidth(ol.M(24.0f));
        f0dVar.setHorizontallyScrolling(true);
        f0dVar.setCursorWidth(3.0f);
        f0dVar.setCursorSize(ol.M(48.0f));
        xtb.v0(i2, stbVar);
        vub.l(f0dVar, 30, i2, stbVar);
        vub.l(f0dVar, 36, i2, stbVar);
        rub K = vub.K(0.3f, i2);
        vub.n(f0dVar, 3, K.a, -1, 2, K.d, stbVar);
        f0dVar.setAllowDrawCursor(true);
        f0dVar.setInputType(8194);
        f0dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        f0dVar.setImeOptions(33554438);
        linearLayout.addView(f0dVar, tye.r(-2, 60, 16));
        zi ziVar = new zi(context, false, true, false, true, true);
        this.h = ziVar;
        ziVar.c.m(0.35f, 420L, 3.5f, j63.h);
        ziVar.setScaleProperty(0.2f);
        ziVar.setAllowCancel(true);
        ziVar.getDrawable().c0 = new iqc(ziVar, (byte) 20);
        ziVar.setTextColor(xtb.v0(this.a, stbVar));
        ziVar.setTextSize(ol.M(28.0f));
        ziVar.setTypeface(ol.o1("fonts/gram.ttf"));
        ziVar.setGravity(3);
        ziVar.getDrawable().T = false;
        ziVar.c(pf6.M0(2131749279, null), false, true);
        linearLayout.addView(ziVar, tye.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new gya(this, (byte) 28));
        f0dVar.addTextChangedListener(new u12(this, (byte) 1));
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
        nva nvaVar = this.r;
        if (nvaVar != null) {
            nvaVar.d();
        }
        nva nvaVar2 = this.s;
        if (nvaVar2 != null) {
            nvaVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        fyc fycVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            fycVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            fycVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            fycVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            fycVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = fycVar.getAlpha();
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
            fycVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        fycVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (fycVar.getAlpha() < 0.01f) {
            fycVar.setConversionWobble(f3);
        }
        nva nvaVar3 = new nva(new pn4(fycVar.getConversionWobble()));
        ova ovaVar = new ova(0.0f);
        ovaVar.a(0.3f);
        ovaVar.b(180.0f);
        nvaVar3.m = ovaVar;
        nvaVar3.f(0.1f);
        nvaVar3.a = (-f3) * 10.0f;
        nvaVar3.b(new f20(this, (byte) 21));
        nvaVar3.h();
        this.s = nvaVar3;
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
        nva nvaVar4 = new nva(textView, nva.s);
        ova ovaVar2 = new ova(0.0f);
        ovaVar2.a(0.3f);
        ovaVar2.b(180.0f);
        nvaVar4.m = ovaVar2;
        nvaVar4.a = (-f4) * 10.0f;
        nvaVar4.h();
        this.r = nvaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new w47(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new eyc(this, (byte) 2));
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
        f0d f0dVar = this.c;
        Editable text = f0dVar.getText();
        boolean z = this.G;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(f0dVar.getHint(), charSequence)) {
                f0dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            g0d g0dVar = (g0d) arrayList.get(i);
            g0dVar.d = f;
            f += g0dVar.a();
            if (text.getSpanStart(g0dVar) >= 0) {
                text.setSpan(g0dVar, text.getSpanStart(g0dVar), text.getSpanEnd(g0dVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.J < 1.0f) {
            float measureText = f0dVar.getPaint().measureText("0");
            int M2 = ol.M(24.0f);
            float f2 = this.N;
            f0dVar.setMinWidth(Math.max(M2, f0dVar.getPaddingRight() + f0dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = ol.M(3.0f) + f0dVar.getPaddingRight() + f0dVar.getPaddingLeft();
            } else {
                M = ol.M(24.0f);
            }
            f0dVar.setMinWidth(M);
        }
        f0dVar.requestLayout();
        f0dVar.invalidate();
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
        r63 r63Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.G;
        f0d f0dVar = this.c;
        zi ziVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = xtb.cm;
            } else {
                i3 = xtb.Fi;
            }
            this.a = i3;
            stb stbVar = this.F;
            int v0 = xtb.v0(i3, stbVar);
            if (z) {
                i4 = xtb.cm;
            } else {
                i4 = xtb.Fi;
            }
            vub.X(textView, i4, stbVar);
            ziVar.c.v(v0, z2);
            ziVar.invalidate();
            vub.v(f0dVar, this.a, stbVar);
            vub.l(f0dVar, 36, this.a, stbVar);
            if (z) {
                i5 = xtb.cm;
            } else {
                i5 = xtb.Fi;
            }
            rub K = vub.K(0.3f, i5);
            vub.n(f0dVar, 3, K.a, -1, 2, K.d, stbVar);
        }
        TL_wallet.currencyRate j = r63Var.j();
        String g = r63Var.g();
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
            i = ol.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = ol.M(8.0f);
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
            g = pf6.M0(2131749279, null);
        } else if (!z3) {
            g = str;
        }
        ziVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ziVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = ol.M(4.0f);
        }
        layoutParams.leftMargin = M;
        ziVar.setLayoutParams(layoutParams);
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
        f(f0dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        fyc fycVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - fycVar.getLeft()) - (fycVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(dn9.e(fycVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - fycVar.getTop(), f3) - (ol.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        zi ziVar = this.h;
        int visibility = ziVar.getVisibility();
        f0d f0dVar = this.c;
        if (visibility == 8) {
            right = f0dVar.getRight();
        } else {
            right = ziVar.getRight();
        }
        float B = (1.0f - f2) * wt2.B(f0dVar.getLeft(), right, 2.0f, width);
        f0dVar.setTranslationX(B);
        ziVar.setTranslationX(B);
        f0dVar.setAlpha(f2);
        ziVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        fycVar.setEnabled(z2);
        fycVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j0d.f(android.text.Editable):void");
    }

    public un getCurrencyView() {
        return this.h;
    }

    public fyc getDiamondView() {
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
        f0d f0dVar = this.c;
        int baseline = f0dVar.getBaseline() + f0dVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        zi ziVar = this.h;
        ziVar.setTranslationY((baseline - ziVar.getTop()) - ziVar.getBaseline());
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
        zi ziVar;
        f0d f0dVar = this.c;
        if (f0dVar != null) {
            try {
                int v0 = xtb.v0(this.a, this.F);
                f0dVar.setCursorColor(v0);
                f0dVar.setHandlesColor(v0);
                if (this.G && (ziVar = this.h) != null) {
                    ziVar.c.v(v0, false);
                    ziVar.invalidate();
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
