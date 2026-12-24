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
public final class shd extends FrameLayout implements e8c {
    public static final m93 W = m93.h;
    public int H;
    public final h8c I;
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
    public final ohd c;
    public final ofd d;
    public final FrameLayout e;
    public final TextView f;
    public final nk h;
    public ValueAnimator n;
    public g9b r;
    public g9b s;
    public boolean w;
    public boolean x;
    public boolean y;

    public shd(int i, h8c h8cVar, Context context) {
        super(context);
        int i2 = l8c.xi;
        this.a = i2;
        this.K = new ArrayList();
        this.M = 1.0f;
        this.O = "";
        this.P = new ArrayList();
        this.S = 0.5f;
        this.T = ",";
        this.U = ".";
        this.I = h8cVar;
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
        addView(linearLayout, mgf.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(cn.M(1.0f));
        linearLayout.addView(frameLayout, mgf.r(59, 60, 16));
        this.H = cn.M(59.0f);
        ofd ofdVar = new ofd(60, context, true);
        this.d = ofdVar;
        ofdVar.g();
        frameLayout.addView(ofdVar, mgf.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = l8c.t6;
        n9c.X(textView, i3, h8cVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(cn.r1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, mgf.e(-2, 60, 19));
        ohd ohdVar = new ohd(this, context);
        this.c = ohdVar;
        n9c.X(ohdVar, l8c.A6, h8cVar);
        n9c.D(ohdVar, i3, h8cVar);
        ohdVar.setHint("0");
        ohdVar.setTextSize(1, 44.0f);
        ohdVar.setTypeface(cn.r1("fonts/gram.ttf"));
        ohdVar.setIncludeFontPadding(false);
        ohdVar.setSingleLine(true);
        ohdVar.setGravity(21);
        ohdVar.setBackground(null);
        ohdVar.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        ohdVar.setMinWidth(cn.M(24.0f));
        ohdVar.setHorizontallyScrolling(true);
        ohdVar.setCursorWidth(3.0f);
        ohdVar.setCursorSize(cn.M(48.0f));
        l8c.u0(i2, h8cVar);
        n9c.l(ohdVar, 30, i2, h8cVar);
        n9c.l(ohdVar, 36, i2, h8cVar);
        j9c K = n9c.K(0.3f, i2);
        n9c.n(ohdVar, 3, K.a, -1, 2, K.d, h8cVar);
        ohdVar.setAllowDrawCursor(true);
        ohdVar.setInputType(8194);
        ohdVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        ohdVar.setImeOptions(33554438);
        linearLayout.addView(ohdVar, mgf.r(-2, 60, 16));
        nk nkVar = new nk(context, false, true, false, true, true);
        this.h = nkVar;
        nkVar.c.m(0.35f, 420L, 3.5f, m93.h);
        nkVar.setScaleProperty(0.2f);
        nkVar.setAllowCancel(true);
        nkVar.getDrawable().c0 = new g8d(nkVar, (byte) 17);
        nkVar.setTextColor(l8c.u0(this.a, h8cVar));
        nkVar.setTextSize(cn.M(28.0f));
        nkVar.setTypeface(cn.r1("fonts/gram.ttf"));
        nkVar.setGravity(3);
        nkVar.getDrawable().T = false;
        nkVar.c(xo6.M0(2131749172, null), false, true);
        linearLayout.addView(nkVar, mgf.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new hpc(this, (byte) 6));
        ohdVar.addTextChangedListener(new y32(this, (byte) 1));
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
        g9b g9bVar = this.r;
        if (g9bVar != null) {
            g9bVar.d();
        }
        g9b g9bVar2 = this.s;
        if (g9bVar2 != null) {
            g9bVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        ofd ofdVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            ofdVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            ofdVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            ofdVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            ofdVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.H;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = ofdVar.getAlpha();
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
            ofdVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        ofdVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (ofdVar.getAlpha() < 0.01f) {
            ofdVar.setConversionWobble(f3);
        }
        g9b g9bVar3 = new g9b(new tt4(ofdVar.getConversionWobble()));
        h9b h9bVar = new h9b(0.0f);
        h9bVar.a(0.3f);
        h9bVar.b(180.0f);
        g9bVar3.m = h9bVar;
        g9bVar3.f(0.1f);
        g9bVar3.a = (-f3) * 10.0f;
        g9bVar3.b(new a40(this, (byte) 21));
        g9bVar3.h();
        this.s = g9bVar3;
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
        g9b g9bVar4 = new g9b(textView, g9b.s);
        h9b h9bVar2 = new h9b(0.0f);
        h9bVar2.a(0.3f);
        h9bVar2.b(180.0f);
        g9bVar4.m = h9bVar2;
        g9bVar4.a = (-f4) * 10.0f;
        g9bVar4.h();
        this.r = g9bVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new ke7(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new q9d(this, (byte) 11));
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
        ohd ohdVar = this.c;
        Editable text = ohdVar.getText();
        boolean z = this.J;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(ohdVar.getHint(), charSequence)) {
                ohdVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                break;
            }
            phd phdVar = (phd) arrayList.get(i);
            phdVar.d = f;
            f += phdVar.a();
            if (text.getSpanStart(phdVar) >= 0) {
                text.setSpan(phdVar, text.getSpanStart(phdVar), text.getSpanEnd(phdVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.M < 1.0f) {
            float measureText = ohdVar.getPaint().measureText("0");
            int M2 = cn.M(24.0f);
            float f2 = this.Q;
            ohdVar.setMinWidth(Math.max(M2, ohdVar.getPaddingRight() + ohdVar.getPaddingLeft() + Math.round((W.getInterpolation(this.M) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = cn.M(3.0f) + ohdVar.getPaddingRight() + ohdVar.getPaddingLeft();
            } else {
                M = cn.M(24.0f);
            }
            ohdVar.setMinWidth(M);
        }
        ohdVar.requestLayout();
        ohdVar.invalidate();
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
        u93 u93Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.J;
        ohd ohdVar = this.c;
        nk nkVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = l8c.Ul;
            } else {
                i3 = l8c.xi;
            }
            this.a = i3;
            h8c h8cVar = this.I;
            int u0 = l8c.u0(i3, h8cVar);
            if (z) {
                i4 = l8c.Ul;
            } else {
                i4 = l8c.xi;
            }
            n9c.X(textView, i4, h8cVar);
            nkVar.c.v(u0, z2);
            nkVar.invalidate();
            n9c.v(ohdVar, this.a, h8cVar);
            n9c.l(ohdVar, 36, this.a, h8cVar);
            if (z) {
                i5 = l8c.Ul;
            } else {
                i5 = l8c.xi;
            }
            j9c K = n9c.K(0.3f, i5);
            n9c.n(ohdVar, 3, K.a, -1, 2, K.d, h8cVar);
        }
        TL_wallet.currencyRate j = u93Var.j();
        String g = u93Var.g();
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
            g = xo6.M0(2131749172, null);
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
        f(ohdVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        ofd ofdVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - ofdVar.getLeft()) - (ofdVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(dg9.v(ofdVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - ofdVar.getTop(), f3) - (cn.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        nk nkVar = this.h;
        int visibility = nkVar.getVisibility();
        ohd ohdVar = this.c;
        if (visibility == 8) {
            right = ohdVar.getRight();
        } else {
            right = nkVar.getRight();
        }
        float B = (1.0f - f2) * ax2.B(ohdVar.getLeft(), right, 2.0f, width);
        ohdVar.setTranslationX(B);
        nkVar.setTranslationX(B);
        ohdVar.setAlpha(f2);
        nkVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        ofdVar.setEnabled(z2);
        ofdVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.shd.f(android.text.Editable):void");
    }

    public kp getCurrencyView() {
        return this.h;
    }

    public ofd getDiamondView() {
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
        ohd ohdVar = this.c;
        int baseline = ohdVar.getBaseline() + ohdVar.getTop();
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
        ohd ohdVar = this.c;
        if (ohdVar != null) {
            try {
                int u0 = l8c.u0(this.a, this.I);
                ohdVar.setCursorColor(u0);
                ohdVar.setHandlesColor(u0);
                if (this.J && (nkVar = this.h) != null) {
                    nkVar.c.v(u0, false);
                    nkVar.invalidate();
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
