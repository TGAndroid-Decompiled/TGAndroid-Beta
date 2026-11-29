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
public final class ixc extends FrameLayout implements tqb {
    public static final r53 T = r53.h;
    public int E;
    public final wqb F;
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
    public final exc c;
    public final evc d;
    public final FrameLayout e;
    public final TextView f;
    public final sj h;
    public ValueAnimator n;
    public qsa r;
    public qsa s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ixc(Context context, wqb wqbVar) {
        super(context);
        int i = brb.Fi;
        this.a = i;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = wqbVar;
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
        addView(linearLayout, dve.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(hm.L(1.0f));
        linearLayout.addView(frameLayout, dve.r(59, 60, 16));
        this.E = hm.L(59.0f);
        evc evcVar = new evc(60, context, true);
        this.d = evcVar;
        evcVar.g();
        frameLayout.addView(evcVar, dve.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i2 = brb.z6;
        asb.X(textView, i2, wqbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(hm.n1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, dve.e(-2, 60, 19));
        exc excVar = new exc(this, context);
        this.c = excVar;
        asb.X(excVar, brb.G6, wqbVar);
        asb.D(excVar, i2, wqbVar);
        excVar.setHint("0");
        excVar.setTextSize(1, 44.0f);
        excVar.setTypeface(hm.n1("fonts/gram.ttf"));
        excVar.setIncludeFontPadding(false);
        excVar.setSingleLine(true);
        excVar.setGravity(21);
        excVar.setBackground(null);
        excVar.setPadding(hm.L(3.0f), 0, hm.L(3.0f), 0);
        excVar.setMinWidth(hm.L(24.0f));
        excVar.setHorizontallyScrolling(true);
        excVar.setCursorWidth(3.0f);
        excVar.setCursorSize(hm.L(48.0f));
        brb.v0(i, wqbVar);
        asb.l(excVar, 30, i, wqbVar);
        asb.l(excVar, 36, i, wqbVar);
        wrb K = asb.K(0.3f, i);
        asb.n(excVar, 3, K.a, -1, 2, K.d, wqbVar);
        excVar.setAllowDrawCursor(true);
        excVar.setInputType(8194);
        excVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        excVar.setImeOptions(33554438);
        linearLayout.addView(excVar, dve.r(-2, 60, 16));
        sj sjVar = new sj(context, false, true, false, true, true);
        this.h = sjVar;
        sjVar.c.m(0.35f, 420L, 3.5f, r53.h);
        sjVar.setScaleProperty(0.2f);
        sjVar.setAllowCancel(true);
        sjVar.getDrawable().c0 = new boc(sjVar, (byte) 17);
        sjVar.setTextColor(brb.v0(this.a, wqbVar));
        sjVar.setTextSize(hm.L(28.0f));
        sjVar.setTypeface(hm.n1("fonts/gram.ttf"));
        sjVar.setGravity(3);
        sjVar.getDrawable().T = false;
        sjVar.c(nd6.M0(2131749255, null), false, true);
        linearLayout.addView(sjVar, dve.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new swc(this, (byte) 1));
        excVar.addTextChangedListener(new r12(this, (byte) 1));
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
        qsa qsaVar = this.r;
        if (qsaVar != null) {
            qsaVar.d();
        }
        qsa qsaVar2 = this.s;
        if (qsaVar2 != null) {
            qsaVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        evc evcVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            evcVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            evcVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            evcVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            evcVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = evcVar.getAlpha();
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
            evcVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        evcVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (evcVar.getAlpha() < 0.01f) {
            evcVar.setConversionWobble(f3);
        }
        qsa qsaVar3 = new qsa(new bm4(evcVar.getConversionWobble()));
        rsa rsaVar = new rsa(0.0f);
        rsaVar.a(0.3f);
        rsaVar.b(180.0f);
        qsaVar3.m = rsaVar;
        qsaVar3.f(0.1f);
        qsaVar3.a = (-f3) * 10.0f;
        qsaVar3.b(new h20(this, (byte) 22));
        qsaVar3.h();
        this.s = qsaVar3;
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
        qsa qsaVar4 = new qsa(textView, qsa.s);
        rsa rsaVar2 = new rsa(0.0f);
        rsaVar2.a(0.3f);
        rsaVar2.b(180.0f);
        qsaVar4.m = rsaVar2;
        qsaVar4.a = (-f4) * 10.0f;
        qsaVar4.h();
        this.r = qsaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new w27(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new dvc(this, (byte) 2));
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
        int L;
        CharSequence charSequence;
        exc excVar = this.c;
        Editable text = excVar.getText();
        boolean z = this.G;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(excVar.getHint(), charSequence)) {
                excVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            fxc fxcVar = (fxc) arrayList.get(i);
            fxcVar.d = f;
            f += fxcVar.a();
            if (text.getSpanStart(fxcVar) >= 0) {
                text.setSpan(fxcVar, text.getSpanStart(fxcVar), text.getSpanEnd(fxcVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.J < 1.0f) {
            float measureText = excVar.getPaint().measureText("0");
            int L2 = hm.L(24.0f);
            float f2 = this.N;
            excVar.setMinWidth(Math.max(L2, excVar.getPaddingRight() + excVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                L = hm.L(3.0f) + excVar.getPaddingRight() + excVar.getPaddingLeft();
            } else {
                L = hm.L(24.0f);
            }
            excVar.setMinWidth(L);
        }
        excVar.requestLayout();
        excVar.invalidate();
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
        int L;
        TL_wallet.currencyRate currencyrate2;
        String str2;
        String str3;
        int i3;
        int i4;
        int i5;
        z53 z53Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.G;
        exc excVar = this.c;
        sj sjVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = brb.cm;
            } else {
                i3 = brb.Fi;
            }
            this.a = i3;
            wqb wqbVar = this.F;
            int v0 = brb.v0(i3, wqbVar);
            if (z) {
                i4 = brb.cm;
            } else {
                i4 = brb.Fi;
            }
            asb.X(textView, i4, wqbVar);
            sjVar.c.v(v0, z2);
            sjVar.invalidate();
            asb.v(excVar, this.a, wqbVar);
            asb.l(excVar, 36, this.a, wqbVar);
            if (z) {
                i5 = brb.cm;
            } else {
                i5 = brb.Fi;
            }
            wrb K = asb.K(0.3f, i5);
            asb.n(excVar, 3, K.a, -1, 2, K.d, wqbVar);
        }
        TL_wallet.currencyRate j = z53Var.j();
        String g = z53Var.g();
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
            i = hm.L(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = hm.L(8.0f);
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
            g = nd6.M0(2131749255, null);
        } else if (!z3) {
            g = str;
        }
        sjVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) sjVar.getLayoutParams();
        if (z && !z3 && !z4) {
            L = 0;
        } else {
            L = hm.L(4.0f);
        }
        layoutParams.leftMargin = L;
        sjVar.setLayoutParams(layoutParams);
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
        f(excVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        evc evcVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - evcVar.getLeft()) - (evcVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(mk9.e(evcVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - evcVar.getTop(), f3) - (hm.L(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        sj sjVar = this.h;
        int visibility = sjVar.getVisibility();
        exc excVar = this.c;
        if (visibility == 8) {
            right = excVar.getRight();
        } else {
            right = sjVar.getRight();
        }
        float left = (1.0f - f2) * (width - ((excVar.getLeft() + right) / 2.0f));
        excVar.setTranslationX(left);
        sjVar.setTranslationX(left);
        excVar.setAlpha(f2);
        sjVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        evcVar.setEnabled(z2);
        evcVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixc.f(android.text.Editable):void");
    }

    public jo getCurrencyView() {
        return this.h;
    }

    public evc getDiamondView() {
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
        exc excVar = this.c;
        int baseline = excVar.getBaseline() + excVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        sj sjVar = this.h;
        sjVar.setTranslationY((baseline - sjVar.getTop()) - sjVar.getBaseline());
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
        sj sjVar;
        exc excVar = this.c;
        if (excVar != null) {
            try {
                int v0 = brb.v0(this.a, this.F);
                excVar.setCursorColor(v0);
                excVar.setHandlesColor(v0);
                if (this.G && (sjVar = this.h) != null) {
                    sjVar.c.v(v0, false);
                    sjVar.invalidate();
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
