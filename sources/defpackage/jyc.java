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
public final class jyc extends FrameLayout implements qrb {
    public static final v43 T = v43.h;
    public int E;
    public final trb F;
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
    public final eyc c;
    public final ewc d;
    public final FrameLayout e;
    public final TextView f;
    public final si h;
    public ValueAnimator n;
    public pta r;
    public pta s;
    public boolean w;
    public boolean x;
    public boolean y;

    public jyc(int i, trb trbVar, Context context) {
        super(context);
        int i2 = xrb.Fi;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = trbVar;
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
        addView(linearLayout, rwe.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(hl.M(1.0f));
        linearLayout.addView(frameLayout, rwe.r(59, 60, 16));
        this.E = hl.M(59.0f);
        ewc ewcVar = new ewc(60, context, true);
        this.d = ewcVar;
        ewcVar.g();
        frameLayout.addView(ewcVar, rwe.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = xrb.z6;
        vsb.X(textView, i3, trbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(hl.o1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, rwe.e(-2, 60, 19));
        eyc eycVar = new eyc(this, context);
        this.c = eycVar;
        vsb.X(eycVar, xrb.G6, trbVar);
        vsb.D(eycVar, i3, trbVar);
        eycVar.setHint("0");
        eycVar.setTextSize(1, 44.0f);
        eycVar.setTypeface(hl.o1("fonts/gram.ttf"));
        eycVar.setIncludeFontPadding(false);
        eycVar.setSingleLine(true);
        eycVar.setGravity(21);
        eycVar.setBackground(null);
        eycVar.setPadding(hl.M(3.0f), 0, hl.M(3.0f), 0);
        eycVar.setMinWidth(hl.M(24.0f));
        eycVar.setHorizontallyScrolling(true);
        eycVar.setCursorWidth(3.0f);
        eycVar.setCursorSize(hl.M(48.0f));
        xrb.v0(i2, trbVar);
        vsb.l(eycVar, 30, i2, trbVar);
        vsb.l(eycVar, 36, i2, trbVar);
        rsb K = vsb.K(0.3f, i2);
        vsb.n(eycVar, 3, K.a, -1, 2, K.d, trbVar);
        eycVar.setAllowDrawCursor(true);
        eycVar.setInputType(8194);
        eycVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        eycVar.setImeOptions(33554438);
        linearLayout.addView(eycVar, rwe.r(-2, 60, 16));
        si siVar = new si(context, false, true, false, true, true);
        this.h = siVar;
        siVar.c.m(0.35f, 420L, 3.5f, v43.h);
        siVar.setScaleProperty(0.2f);
        siVar.setAllowCancel(true);
        siVar.getDrawable().c0 = new zoc(siVar, (byte) 18);
        siVar.setTextColor(xrb.v0(this.a, trbVar));
        siVar.setTextSize(hl.M(28.0f));
        siVar.setTypeface(hl.o1("fonts/gram.ttf"));
        siVar.setGravity(3);
        siVar.getDrawable().T = false;
        siVar.c(xd6.M0(2131749279, null), false, true);
        linearLayout.addView(siVar, rwe.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new iwa(this, (byte) 28));
        eycVar.addTextChangedListener(new v02(this, (byte) 1));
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
        pta ptaVar = this.r;
        if (ptaVar != null) {
            ptaVar.d();
        }
        pta ptaVar2 = this.s;
        if (ptaVar2 != null) {
            ptaVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        ewc ewcVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            ewcVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            ewcVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            ewcVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            ewcVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = ewcVar.getAlpha();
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
            ewcVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        ewcVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (ewcVar.getAlpha() < 0.01f) {
            ewcVar.setConversionWobble(f3);
        }
        pta ptaVar3 = new pta(new yl4(ewcVar.getConversionWobble()));
        qta qtaVar = new qta(0.0f);
        qtaVar.a(0.3f);
        qtaVar.b(180.0f);
        ptaVar3.m = qtaVar;
        ptaVar3.f(0.1f);
        ptaVar3.a = (-f3) * 10.0f;
        ptaVar3.b(new h10(this, (byte) 22));
        ptaVar3.h();
        this.s = ptaVar3;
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
        pta ptaVar4 = new pta(textView, pta.s);
        qta qtaVar2 = new qta(0.0f);
        qtaVar2.a(0.3f);
        qtaVar2.b(180.0f);
        ptaVar4.m = qtaVar2;
        ptaVar4.a = (-f4) * 10.0f;
        ptaVar4.h();
        this.r = ptaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new e37(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new fyc(this, (byte) 0));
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
        eyc eycVar = this.c;
        Editable text = eycVar.getText();
        boolean z = this.G;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(eycVar.getHint(), charSequence)) {
                eycVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            gyc gycVar = (gyc) arrayList.get(i);
            gycVar.d = f;
            f += gycVar.a();
            if (text.getSpanStart(gycVar) >= 0) {
                text.setSpan(gycVar, text.getSpanStart(gycVar), text.getSpanEnd(gycVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.J < 1.0f) {
            float measureText = eycVar.getPaint().measureText("0");
            int M2 = hl.M(24.0f);
            float f2 = this.N;
            eycVar.setMinWidth(Math.max(M2, eycVar.getPaddingRight() + eycVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = hl.M(3.0f) + eycVar.getPaddingRight() + eycVar.getPaddingLeft();
            } else {
                M = hl.M(24.0f);
            }
            eycVar.setMinWidth(M);
        }
        eycVar.requestLayout();
        eycVar.invalidate();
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
        d53 d53Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.G;
        eyc eycVar = this.c;
        si siVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = xrb.cm;
            } else {
                i3 = xrb.Fi;
            }
            this.a = i3;
            trb trbVar = this.F;
            int v0 = xrb.v0(i3, trbVar);
            if (z) {
                i4 = xrb.cm;
            } else {
                i4 = xrb.Fi;
            }
            vsb.X(textView, i4, trbVar);
            siVar.c.v(v0, z2);
            siVar.invalidate();
            vsb.v(eycVar, this.a, trbVar);
            vsb.l(eycVar, 36, this.a, trbVar);
            if (z) {
                i5 = xrb.cm;
            } else {
                i5 = xrb.Fi;
            }
            rsb K = vsb.K(0.3f, i5);
            vsb.n(eycVar, 3, K.a, -1, 2, K.d, trbVar);
        }
        TL_wallet.currencyRate j = d53Var.j();
        String g = d53Var.g();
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
            i = hl.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = hl.M(8.0f);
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
            g = xd6.M0(2131749279, null);
        } else if (!z3) {
            g = str;
        }
        siVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) siVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = hl.M(4.0f);
        }
        layoutParams.leftMargin = M;
        siVar.setLayoutParams(layoutParams);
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
        f(eycVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        ewc ewcVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - ewcVar.getLeft()) - (ewcVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(jl9.e(ewcVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - ewcVar.getTop(), f3) - (hl.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        si siVar = this.h;
        int visibility = siVar.getVisibility();
        eyc eycVar = this.c;
        if (visibility == 8) {
            right = eycVar.getRight();
        } else {
            right = siVar.getRight();
        }
        float B = (1.0f - f2) * ls2.B(eycVar.getLeft(), right, 2.0f, width);
        eycVar.setTranslationX(B);
        siVar.setTranslationX(B);
        eycVar.setAlpha(f2);
        siVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        ewcVar.setEnabled(z2);
        ewcVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jyc.f(android.text.Editable):void");
    }

    public in getCurrencyView() {
        return this.h;
    }

    public ewc getDiamondView() {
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
        eyc eycVar = this.c;
        int baseline = eycVar.getBaseline() + eycVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        si siVar = this.h;
        siVar.setTranslationY((baseline - siVar.getTop()) - siVar.getBaseline());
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
        si siVar;
        eyc eycVar = this.c;
        if (eycVar != null) {
            try {
                int v0 = xrb.v0(this.a, this.F);
                eycVar.setCursorColor(v0);
                eycVar.setHandlesColor(v0);
                if (this.G && (siVar = this.h) != null) {
                    siVar.c.v(v0, false);
                    siVar.invalidate();
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
