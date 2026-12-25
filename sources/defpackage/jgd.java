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
public final class jgd extends FrameLayout implements w6c {
    public static final k93 W = k93.h;
    public int H;
    public final z6c I;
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
    public final fgd c;
    public final ded d;
    public final FrameLayout e;
    public final TextView f;
    public final nk h;
    public ValueAnimator n;
    public h8b r;
    public h8b s;
    public boolean w;
    public boolean x;
    public boolean y;

    public jgd(int i, z6c z6cVar, Context context) {
        super(context);
        int i2 = d7c.xi;
        this.a = i2;
        this.K = new ArrayList();
        this.M = 1.0f;
        this.O = "";
        this.P = new ArrayList();
        this.S = 0.5f;
        this.T = ",";
        this.U = ".";
        this.I = z6cVar;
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
        addView(linearLayout, eff.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(cn.M(1.0f));
        linearLayout.addView(frameLayout, eff.r(59, 60, 16));
        this.H = cn.M(59.0f);
        ded dedVar = new ded(60, context, true);
        this.d = dedVar;
        dedVar.g();
        frameLayout.addView(dedVar, eff.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = d7c.t6;
        f8c.X(textView, i3, z6cVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(cn.r1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, eff.e(-2, 60, 19));
        fgd fgdVar = new fgd(this, context);
        this.c = fgdVar;
        f8c.X(fgdVar, d7c.A6, z6cVar);
        f8c.D(fgdVar, i3, z6cVar);
        fgdVar.setHint("0");
        fgdVar.setTextSize(1, 44.0f);
        fgdVar.setTypeface(cn.r1("fonts/gram.ttf"));
        fgdVar.setIncludeFontPadding(false);
        fgdVar.setSingleLine(true);
        fgdVar.setGravity(21);
        fgdVar.setBackground(null);
        fgdVar.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        fgdVar.setMinWidth(cn.M(24.0f));
        fgdVar.setHorizontallyScrolling(true);
        fgdVar.setCursorWidth(3.0f);
        fgdVar.setCursorSize(cn.M(48.0f));
        d7c.u0(i2, z6cVar);
        f8c.l(fgdVar, 30, i2, z6cVar);
        f8c.l(fgdVar, 36, i2, z6cVar);
        b8c K = f8c.K(0.3f, i2);
        f8c.n(fgdVar, 3, K.a, -1, 2, K.d, z6cVar);
        fgdVar.setAllowDrawCursor(true);
        fgdVar.setInputType(8194);
        fgdVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        fgdVar.setImeOptions(33554438);
        linearLayout.addView(fgdVar, eff.r(-2, 60, 16));
        nk nkVar = new nk(context, false, true, false, true, true);
        this.h = nkVar;
        nkVar.c.m(0.35f, 420L, 3.5f, k93.h);
        nkVar.setScaleProperty(0.2f);
        nkVar.setAllowCancel(true);
        nkVar.getDrawable().c0 = new z5d(nkVar, (byte) 20);
        nkVar.setTextColor(d7c.u0(this.a, z6cVar));
        nkVar.setTextSize(cn.M(28.0f));
        nkVar.setTypeface(cn.r1("fonts/gram.ttf"));
        nkVar.setGravity(3);
        nkVar.getDrawable().T = false;
        nkVar.c(uo6.M0(2131749175, null), false, true);
        linearLayout.addView(nkVar, eff.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new wmc(this, (byte) 7));
        fgdVar.addTextChangedListener(new w32(this, (byte) 1));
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
        h8b h8bVar = this.r;
        if (h8bVar != null) {
            h8bVar.d();
        }
        h8b h8bVar2 = this.s;
        if (h8bVar2 != null) {
            h8bVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        ded dedVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            dedVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            dedVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            dedVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            dedVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.H;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = dedVar.getAlpha();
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
            dedVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        dedVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (dedVar.getAlpha() < 0.01f) {
            dedVar.setConversionWobble(f3);
        }
        h8b h8bVar3 = new h8b(new rt4(dedVar.getConversionWobble()));
        i8b i8bVar = new i8b(0.0f);
        i8bVar.a(0.3f);
        i8bVar.b(180.0f);
        h8bVar3.m = i8bVar;
        h8bVar3.f(0.1f);
        h8bVar3.a = (-f3) * 10.0f;
        h8bVar3.b(new a40(this, (byte) 21));
        h8bVar3.h();
        this.s = h8bVar3;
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
        h8b h8bVar4 = new h8b(textView, h8b.s);
        i8b i8bVar2 = new i8b(0.0f);
        i8bVar2.a(0.3f);
        i8bVar2.b(180.0f);
        h8bVar4.m = i8bVar2;
        h8bVar4.a = (-f4) * 10.0f;
        h8bVar4.h();
        this.r = h8bVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new vd7(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new e8d(this, (byte) 11));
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
        fgd fgdVar = this.c;
        Editable text = fgdVar.getText();
        boolean z = this.J;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(fgdVar.getHint(), charSequence)) {
                fgdVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                break;
            }
            ggd ggdVar = (ggd) arrayList.get(i);
            ggdVar.d = f;
            f += ggdVar.a();
            if (text.getSpanStart(ggdVar) >= 0) {
                text.setSpan(ggdVar, text.getSpanStart(ggdVar), text.getSpanEnd(ggdVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.M < 1.0f) {
            float measureText = fgdVar.getPaint().measureText("0");
            int M2 = cn.M(24.0f);
            float f2 = this.Q;
            fgdVar.setMinWidth(Math.max(M2, fgdVar.getPaddingRight() + fgdVar.getPaddingLeft() + Math.round((W.getInterpolation(this.M) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = cn.M(3.0f) + fgdVar.getPaddingRight() + fgdVar.getPaddingLeft();
            } else {
                M = cn.M(24.0f);
            }
            fgdVar.setMinWidth(M);
        }
        fgdVar.requestLayout();
        fgdVar.invalidate();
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
        s93 s93Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.J;
        fgd fgdVar = this.c;
        nk nkVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = d7c.Ul;
            } else {
                i3 = d7c.xi;
            }
            this.a = i3;
            z6c z6cVar = this.I;
            int u0 = d7c.u0(i3, z6cVar);
            if (z) {
                i4 = d7c.Ul;
            } else {
                i4 = d7c.xi;
            }
            f8c.X(textView, i4, z6cVar);
            nkVar.c.v(u0, z2);
            nkVar.invalidate();
            f8c.v(fgdVar, this.a, z6cVar);
            f8c.l(fgdVar, 36, this.a, z6cVar);
            if (z) {
                i5 = d7c.Ul;
            } else {
                i5 = d7c.xi;
            }
            b8c K = f8c.K(0.3f, i5);
            f8c.n(fgdVar, 3, K.a, -1, 2, K.d, z6cVar);
        }
        TL_wallet.currencyRate j = s93Var.j();
        String g = s93Var.g();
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
            i = cn.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = cn.M(8.0f);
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
            g = uo6.M0(2131749175, null);
        } else if (!z3) {
            g = str;
        }
        nkVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) nkVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = cn.M(4.0f);
        }
        layoutParams.leftMargin = M;
        nkVar.setLayoutParams(layoutParams);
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
        f(fgdVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        ded dedVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - dedVar.getLeft()) - (dedVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(hd9.u(dedVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - dedVar.getTop(), f3) - (cn.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        nk nkVar = this.h;
        int visibility = nkVar.getVisibility();
        fgd fgdVar = this.c;
        if (visibility == 8) {
            right = fgdVar.getRight();
        } else {
            right = nkVar.getRight();
        }
        float B = (1.0f - f2) * yw2.B(fgdVar.getLeft(), right, 2.0f, width);
        fgdVar.setTranslationX(B);
        nkVar.setTranslationX(B);
        fgdVar.setAlpha(f2);
        nkVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        dedVar.setEnabled(z2);
        dedVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jgd.f(android.text.Editable):void");
    }

    public kp getCurrencyView() {
        return this.h;
    }

    public ded getDiamondView() {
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
        fgd fgdVar = this.c;
        int baseline = fgdVar.getBaseline() + fgdVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        nk nkVar = this.h;
        nkVar.setTranslationY((baseline - nkVar.getTop()) - nkVar.getBaseline());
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
        nk nkVar;
        fgd fgdVar = this.c;
        if (fgdVar != null) {
            try {
                int u0 = d7c.u0(this.a, this.I);
                fgdVar.setCursorColor(u0);
                fgdVar.setHandlesColor(u0);
                if (this.J && (nkVar = this.h) != null) {
                    nkVar.c.v(u0, false);
                    nkVar.invalidate();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
