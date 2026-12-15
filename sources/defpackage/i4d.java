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
public final class i4d extends FrameLayout implements oxb {
    public static final f73 T = f73.h;
    public int E;
    public final rxb F;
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
    public final e4d c;
    public final f2d d;
    public final FrameLayout e;
    public final TextView f;
    public final mj h;
    public ValueAnimator n;
    public jza r;
    public jza s;
    public boolean w;
    public boolean x;
    public boolean y;

    public i4d(int i, rxb rxbVar, Context context) {
        super(context);
        int i2 = vxb.xi;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = rxbVar;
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
        addView(linearLayout, x2f.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(bm.M(1.0f));
        linearLayout.addView(frameLayout, x2f.r(59, 60, 16));
        this.E = bm.M(59.0f);
        f2d f2dVar = new f2d(60, context, true);
        this.d = f2dVar;
        f2dVar.g();
        frameLayout.addView(f2dVar, x2f.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = vxb.t6;
        xyb.X(textView, i3, rxbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(bm.q1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, x2f.e(-2, 60, 19));
        e4d e4dVar = new e4d(this, context);
        this.c = e4dVar;
        xyb.X(e4dVar, vxb.A6, rxbVar);
        xyb.D(e4dVar, i3, rxbVar);
        e4dVar.setHint("0");
        e4dVar.setTextSize(1, 44.0f);
        e4dVar.setTypeface(bm.q1("fonts/gram.ttf"));
        e4dVar.setIncludeFontPadding(false);
        e4dVar.setSingleLine(true);
        e4dVar.setGravity(21);
        e4dVar.setBackground(null);
        e4dVar.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        e4dVar.setMinWidth(bm.M(24.0f));
        e4dVar.setHorizontallyScrolling(true);
        e4dVar.setCursorWidth(3.0f);
        e4dVar.setCursorSize(bm.M(48.0f));
        vxb.u0(i2, rxbVar);
        xyb.l(e4dVar, 30, i2, rxbVar);
        xyb.l(e4dVar, 36, i2, rxbVar);
        tyb K = xyb.K(0.3f, i2);
        xyb.n(e4dVar, 3, K.a, -1, 2, K.d, rxbVar);
        e4dVar.setAllowDrawCursor(true);
        e4dVar.setInputType(8194);
        e4dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        e4dVar.setImeOptions(33554438);
        linearLayout.addView(e4dVar, x2f.r(-2, 60, 16));
        mj mjVar = new mj(context, false, true, false, true, true);
        this.h = mjVar;
        mjVar.c.m(0.35f, 420L, 3.5f, f73.h);
        mjVar.setScaleProperty(0.2f);
        mjVar.setAllowCancel(true);
        mjVar.getDrawable().c0 = new q2d(mjVar, (byte) 3);
        mjVar.setTextColor(vxb.u0(this.a, rxbVar));
        mjVar.setTextSize(bm.M(28.0f));
        mjVar.setTypeface(bm.q1("fonts/gram.ttf"));
        mjVar.setGravity(3);
        mjVar.getDrawable().T = false;
        mjVar.c(fi6.M0(2131749254, null), false, true);
        linearLayout.addView(mjVar, x2f.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new c2d(this, (byte) 2));
        e4dVar.addTextChangedListener(new z12(this, (byte) 1));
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
        jza jzaVar = this.r;
        if (jzaVar != null) {
            jzaVar.d();
        }
        jza jzaVar2 = this.s;
        if (jzaVar2 != null) {
            jzaVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        f2d f2dVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            f2dVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            f2dVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            f2dVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            f2dVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = f2dVar.getAlpha();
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
            f2dVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        f2dVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (f2dVar.getAlpha() < 0.01f) {
            f2dVar.setConversionWobble(f3);
        }
        jza jzaVar3 = new jza(new so4(f2dVar.getConversionWobble()));
        kza kzaVar = new kza(0.0f);
        kzaVar.a(0.3f);
        kzaVar.b(180.0f);
        jzaVar3.m = kzaVar;
        jzaVar3.f(0.1f);
        jzaVar3.a = (-f3) * 10.0f;
        jzaVar3.b(new p20(this, (byte) 21));
        jzaVar3.h();
        this.s = jzaVar3;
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
        jza jzaVar4 = new jza(textView, jza.s);
        kza kzaVar2 = new kza(0.0f);
        kzaVar2.a(0.3f);
        kzaVar2.b(180.0f);
        jzaVar4.m = kzaVar2;
        jzaVar4.a = (-f4) * 10.0f;
        jzaVar4.h();
        this.r = jzaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new a77(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new rwc(this, (byte) 9));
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
        e4d e4dVar = this.c;
        Editable text = e4dVar.getText();
        boolean z = this.G;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(e4dVar.getHint(), charSequence)) {
                e4dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            f4d f4dVar = (f4d) arrayList.get(i);
            f4dVar.d = f;
            f += f4dVar.a();
            if (text.getSpanStart(f4dVar) >= 0) {
                text.setSpan(f4dVar, text.getSpanStart(f4dVar), text.getSpanEnd(f4dVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.J < 1.0f) {
            float measureText = e4dVar.getPaint().measureText("0");
            int M2 = bm.M(24.0f);
            float f2 = this.N;
            e4dVar.setMinWidth(Math.max(M2, e4dVar.getPaddingRight() + e4dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = bm.M(3.0f) + e4dVar.getPaddingRight() + e4dVar.getPaddingLeft();
            } else {
                M = bm.M(24.0f);
            }
            e4dVar.setMinWidth(M);
        }
        e4dVar.requestLayout();
        e4dVar.invalidate();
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
        n73 n73Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.G;
        e4d e4dVar = this.c;
        mj mjVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = vxb.Ul;
            } else {
                i3 = vxb.xi;
            }
            this.a = i3;
            rxb rxbVar = this.F;
            int u0 = vxb.u0(i3, rxbVar);
            if (z) {
                i4 = vxb.Ul;
            } else {
                i4 = vxb.xi;
            }
            xyb.X(textView, i4, rxbVar);
            mjVar.c.v(u0, z2);
            mjVar.invalidate();
            xyb.v(e4dVar, this.a, rxbVar);
            xyb.l(e4dVar, 36, this.a, rxbVar);
            if (z) {
                i5 = vxb.Ul;
            } else {
                i5 = vxb.xi;
            }
            tyb K = xyb.K(0.3f, i5);
            xyb.n(e4dVar, 3, K.a, -1, 2, K.d, rxbVar);
        }
        TL_wallet.currencyRate j = n73Var.j();
        String g = n73Var.g();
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
            g = fi6.M0(2131749254, null);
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
        f(e4dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        f2d f2dVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - f2dVar.getLeft()) - (f2dVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(ms9.e(f2dVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - f2dVar.getTop(), f3) - (bm.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        mj mjVar = this.h;
        int visibility = mjVar.getVisibility();
        e4d e4dVar = this.c;
        if (visibility == 8) {
            right = e4dVar.getRight();
        } else {
            right = mjVar.getRight();
        }
        float A = (1.0f - f2) * zu2.A(e4dVar.getLeft(), right, 2.0f, width);
        e4dVar.setTranslationX(A);
        mjVar.setTranslationX(A);
        e4dVar.setAlpha(f2);
        mjVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        f2dVar.setEnabled(z2);
        f2dVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i4d.f(android.text.Editable):void");
    }

    public jo getCurrencyView() {
        return this.h;
    }

    public f2d getDiamondView() {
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
        e4d e4dVar = this.c;
        int baseline = e4dVar.getBaseline() + e4dVar.getTop();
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
        e4d e4dVar = this.c;
        if (e4dVar != null) {
            try {
                int u0 = vxb.u0(this.a, this.F);
                e4dVar.setCursorColor(u0);
                e4dVar.setHandlesColor(u0);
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
