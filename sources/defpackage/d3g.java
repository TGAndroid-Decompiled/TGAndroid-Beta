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
public final class d3g extends FrameLayout implements tue {
    public static final t43 W = t43.h;
    public int H;
    public final wue I;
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
    public final z2g c;
    public final b1g d;
    public final FrameLayout e;
    public final TextView f;
    public final ek h;
    public ValueAnimator n;
    public ata r;
    public ata s;
    public boolean w;
    public boolean x;
    public boolean y;

    public d3g(int i, wue wueVar, Context context) {
        super(context);
        int i2 = ave.xi;
        this.a = i2;
        this.K = new ArrayList();
        this.M = 1.0f;
        this.O = "";
        this.P = new ArrayList();
        this.S = 0.5f;
        this.T = ",";
        this.U = ".";
        this.I = wueVar;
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
        addView(linearLayout, g2i.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(pm.M(1.0f));
        linearLayout.addView(frameLayout, g2i.r(59, 60, 16));
        this.H = pm.M(59.0f);
        b1g b1gVar = new b1g(60, context, true);
        this.d = b1gVar;
        b1gVar.g();
        frameLayout.addView(b1gVar, g2i.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = ave.t6;
        bwe.X(textView, i3, wueVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(pm.r1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, g2i.e(-2, 60, 19));
        z2g z2gVar = new z2g(this, context);
        this.c = z2gVar;
        bwe.X(z2gVar, ave.A6, wueVar);
        bwe.D(z2gVar, i3, wueVar);
        z2gVar.setHint("0");
        z2gVar.setTextSize(1, 44.0f);
        z2gVar.setTypeface(pm.r1("fonts/gram.ttf"));
        z2gVar.setIncludeFontPadding(false);
        z2gVar.setSingleLine(true);
        z2gVar.setGravity(21);
        z2gVar.setBackground(null);
        z2gVar.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        z2gVar.setMinWidth(pm.M(24.0f));
        z2gVar.setHorizontallyScrolling(true);
        z2gVar.setCursorWidth(3.0f);
        z2gVar.setCursorSize(pm.M(48.0f));
        ave.u0(i2, wueVar);
        bwe.l(z2gVar, 30, i2, wueVar);
        bwe.l(z2gVar, 36, i2, wueVar);
        xve K = bwe.K(0.3f, i2);
        bwe.n(z2gVar, 3, K.a, -1, 2, K.d, wueVar);
        z2gVar.setAllowDrawCursor(true);
        z2gVar.setInputType(8194);
        z2gVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        z2gVar.setImeOptions(33554438);
        linearLayout.addView(z2gVar, g2i.r(-2, 60, 16));
        ek ekVar = new ek(context, false, true, false, true, true);
        this.h = ekVar;
        ekVar.c.m(0.35f, 420L, 3.5f, t43.h);
        ekVar.setScaleProperty(0.2f);
        ekVar.setAllowCancel(true);
        ekVar.getDrawable().c0 = new tof(ekVar, (byte) 26);
        ekVar.setTextColor(ave.u0(this.a, wueVar));
        ekVar.setTextSize(pm.M(28.0f));
        ekVar.setTypeface(pm.r1("fonts/gram.ttf"));
        ekVar.setGravity(3);
        ekVar.getDrawable().T = false;
        ekVar.c(rf6.M0(2131749175, null), false, true);
        linearLayout.addView(ekVar, g2i.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new p4f(this, (byte) 9));
        z2gVar.addTextChangedListener(new t02(this, (byte) 1));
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
        ata ataVar = this.r;
        if (ataVar != null) {
            ataVar.d();
        }
        ata ataVar2 = this.s;
        if (ataVar2 != null) {
            ataVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        b1g b1gVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            b1gVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            b1gVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            b1gVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            b1gVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.H;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = b1gVar.getAlpha();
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
            b1gVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        b1gVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (b1gVar.getAlpha() < 0.01f) {
            b1gVar.setConversionWobble(f3);
        }
        ata ataVar3 = new ata(new dn4(b1gVar.getConversionWobble()));
        bta btaVar = new bta(0.0f);
        btaVar.a(0.3f);
        btaVar.b(180.0f);
        ataVar3.m = btaVar;
        ataVar3.f(0.1f);
        ataVar3.a = (-f3) * 10.0f;
        ataVar3.b(new e30(this, (byte) 21));
        ataVar3.h();
        this.s = ataVar3;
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
        ata ataVar4 = new ata(textView, ata.s);
        bta btaVar2 = new bta(0.0f);
        btaVar2.a(0.3f);
        btaVar2.b(180.0f);
        ataVar4.m = btaVar2;
        ataVar4.a = (-f4) * 10.0f;
        ataVar4.h();
        this.r = ataVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new m47(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new jsf(this, (byte) 14));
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
        z2g z2gVar = this.c;
        Editable text = z2gVar.getText();
        boolean z = this.J;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(z2gVar.getHint(), charSequence)) {
                z2gVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                break;
            }
            a3g a3gVar = (a3g) arrayList.get(i);
            a3gVar.d = f;
            f += a3gVar.a();
            if (text.getSpanStart(a3gVar) >= 0) {
                text.setSpan(a3gVar, text.getSpanStart(a3gVar), text.getSpanEnd(a3gVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.M < 1.0f) {
            float measureText = z2gVar.getPaint().measureText("0");
            int M2 = pm.M(24.0f);
            float f2 = this.Q;
            z2gVar.setMinWidth(Math.max(M2, z2gVar.getPaddingRight() + z2gVar.getPaddingLeft() + Math.round((W.getInterpolation(this.M) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = pm.M(3.0f) + z2gVar.getPaddingRight() + z2gVar.getPaddingLeft();
            } else {
                M = pm.M(24.0f);
            }
            z2gVar.setMinWidth(M);
        }
        z2gVar.requestLayout();
        z2gVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        mub mubVar;
        int i;
        int i2;
        boolean z6;
        int M;
        mub mubVar2;
        String str2;
        String str3;
        int i3;
        int i4;
        int i5;
        b53 b53Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.J;
        z2g z2gVar = this.c;
        ek ekVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = ave.Ul;
            } else {
                i3 = ave.xi;
            }
            this.a = i3;
            wue wueVar = this.I;
            int u0 = ave.u0(i3, wueVar);
            if (z) {
                i4 = ave.Ul;
            } else {
                i4 = ave.xi;
            }
            bwe.X(textView, i4, wueVar);
            ekVar.c.v(u0, z2);
            ekVar.invalidate();
            bwe.v(z2gVar, this.a, wueVar);
            bwe.l(z2gVar, 36, this.a, wueVar);
            if (z) {
                i5 = ave.Ul;
            } else {
                i5 = ave.xi;
            }
            xve K = bwe.K(0.3f, i5);
            bwe.n(z2gVar, 3, K.a, -1, 2, K.d, wueVar);
        }
        mub j = b53Var.j();
        String g = b53Var.g();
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
            mubVar = j;
            textView.getLayoutParams().width = (int) Math.ceil(textView.getPaint().measureText(str));
            textView.requestLayout();
        } else {
            mubVar = j;
        }
        this.x = z;
        this.y = z3;
        if (!z) {
            i = pm.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = pm.M(8.0f);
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
            g = rf6.M0(2131749175, null);
        } else if (!z3) {
            g = str;
        }
        ekVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ekVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = pm.M(4.0f);
        }
        layoutParams.leftMargin = M;
        ekVar.setLayoutParams(layoutParams);
        if (z && mubVar != null) {
            mubVar2 = mubVar;
            str2 = mubVar2.thousandsSeparator;
            if (str2 == null) {
                str2 = "";
            }
        } else {
            mubVar2 = mubVar;
            str2 = ",";
        }
        if (z && mubVar2 != null && !TextUtils.isEmpty(mubVar2.decimalSeparator)) {
            str3 = mubVar2.decimalSeparator;
        } else {
            str3 = ".";
        }
        if (TextUtils.equals(this.T, str2) && TextUtils.equals(this.U, str3)) {
            return;
        }
        b();
        this.T = str2;
        this.U = str3;
        f(z2gVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        b1g b1gVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - b1gVar.getLeft()) - (b1gVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(loa.g(b1gVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - b1gVar.getTop(), f3) - (pm.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        ek ekVar = this.h;
        int visibility = ekVar.getVisibility();
        z2g z2gVar = this.c;
        if (visibility == 8) {
            right = z2gVar.getRight();
        } else {
            right = ekVar.getRight();
        }
        float B = (1.0f - f2) * os2.B(z2gVar.getLeft(), right, 2.0f, width);
        z2gVar.setTranslationX(B);
        ekVar.setTranslationX(B);
        z2gVar.setAlpha(f2);
        ekVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        b1gVar.setEnabled(z2);
        b1gVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3g.f(android.text.Editable):void");
    }

    public xo getCurrencyView() {
        return this.h;
    }

    public b1g getDiamondView() {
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
        z2g z2gVar = this.c;
        int baseline = z2gVar.getBaseline() + z2gVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        ek ekVar = this.h;
        ekVar.setTranslationY((baseline - ekVar.getTop()) - ekVar.getBaseline());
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
        ek ekVar;
        z2g z2gVar = this.c;
        if (z2gVar != null) {
            try {
                int u0 = ave.u0(this.a, this.I);
                z2gVar.setCursorColor(u0);
                z2gVar.setHandlesColor(u0);
                if (this.J && (ekVar = this.h) != null) {
                    ekVar.c.v(u0, false);
                    ekVar.invalidate();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
