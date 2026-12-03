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
public final class i0d extends FrameLayout implements otb {
    public static final j63 T = j63.h;
    public int E;
    public final rtb F;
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
    public final e0d c;
    public final eyc d;
    public final FrameLayout e;
    public final TextView f;
    public final zi h;
    public ValueAnimator n;
    public mva r;
    public mva s;
    public boolean w;
    public boolean x;
    public boolean y;

    public i0d(int i, rtb rtbVar, Context context) {
        super(context);
        int i2 = wtb.Fi;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = rtbVar;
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
        addView(linearLayout, sye.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(ol.M(1.0f));
        linearLayout.addView(frameLayout, sye.r(59, 60, 16));
        this.E = ol.M(59.0f);
        eyc eycVar = new eyc(60, context, true);
        this.d = eycVar;
        eycVar.g();
        frameLayout.addView(eycVar, sye.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = wtb.z6;
        uub.X(textView, i3, rtbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(ol.o1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, sye.e(-2, 60, 19));
        e0d e0dVar = new e0d(this, context);
        this.c = e0dVar;
        uub.X(e0dVar, wtb.G6, rtbVar);
        uub.D(e0dVar, i3, rtbVar);
        e0dVar.setHint("0");
        e0dVar.setTextSize(1, 44.0f);
        e0dVar.setTypeface(ol.o1("fonts/gram.ttf"));
        e0dVar.setIncludeFontPadding(false);
        e0dVar.setSingleLine(true);
        e0dVar.setGravity(21);
        e0dVar.setBackground(null);
        e0dVar.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
        e0dVar.setMinWidth(ol.M(24.0f));
        e0dVar.setHorizontallyScrolling(true);
        e0dVar.setCursorWidth(3.0f);
        e0dVar.setCursorSize(ol.M(48.0f));
        wtb.v0(i2, rtbVar);
        uub.l(e0dVar, 30, i2, rtbVar);
        uub.l(e0dVar, 36, i2, rtbVar);
        qub K = uub.K(0.3f, i2);
        uub.n(e0dVar, 3, K.a, -1, 2, K.d, rtbVar);
        e0dVar.setAllowDrawCursor(true);
        e0dVar.setInputType(8194);
        e0dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        e0dVar.setImeOptions(33554438);
        linearLayout.addView(e0dVar, sye.r(-2, 60, 16));
        zi ziVar = new zi(context, false, true, false, true, true);
        this.h = ziVar;
        ziVar.c.m(0.35f, 420L, 3.5f, j63.h);
        ziVar.setScaleProperty(0.2f);
        ziVar.setAllowCancel(true);
        ziVar.getDrawable().c0 = new hqc(ziVar, (byte) 20);
        ziVar.setTextColor(wtb.v0(this.a, rtbVar));
        ziVar.setTextSize(ol.M(28.0f));
        ziVar.setTypeface(ol.o1("fonts/gram.ttf"));
        ziVar.setGravity(3);
        ziVar.getDrawable().T = false;
        ziVar.c(of6.M0(2131749279, null), false, true);
        linearLayout.addView(ziVar, sye.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new fya(this, (byte) 28));
        e0dVar.addTextChangedListener(new u12(this, (byte) 1));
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
        mva mvaVar = this.r;
        if (mvaVar != null) {
            mvaVar.d();
        }
        mva mvaVar2 = this.s;
        if (mvaVar2 != null) {
            mvaVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        eyc eycVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            eycVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            eycVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            eycVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            eycVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = eycVar.getAlpha();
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
            eycVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        eycVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (eycVar.getAlpha() < 0.01f) {
            eycVar.setConversionWobble(f3);
        }
        mva mvaVar3 = new mva(new on4(eycVar.getConversionWobble()));
        nva nvaVar = new nva(0.0f);
        nvaVar.a(0.3f);
        nvaVar.b(180.0f);
        mvaVar3.m = nvaVar;
        mvaVar3.f(0.1f);
        mvaVar3.a = (-f3) * 10.0f;
        mvaVar3.b(new f20(this, (byte) 21));
        mvaVar3.h();
        this.s = mvaVar3;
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
        mva mvaVar4 = new mva(textView, mva.s);
        nva nvaVar2 = new nva(0.0f);
        nvaVar2.a(0.3f);
        nvaVar2.b(180.0f);
        mvaVar4.m = nvaVar2;
        mvaVar4.a = (-f4) * 10.0f;
        mvaVar4.h();
        this.r = mvaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new v47(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new dyc(this, (byte) 2));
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
        e0d e0dVar = this.c;
        Editable text = e0dVar.getText();
        boolean z = this.G;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(e0dVar.getHint(), charSequence)) {
                e0dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            f0d f0dVar = (f0d) arrayList.get(i);
            f0dVar.d = f;
            f += f0dVar.a();
            if (text.getSpanStart(f0dVar) >= 0) {
                text.setSpan(f0dVar, text.getSpanStart(f0dVar), text.getSpanEnd(f0dVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.J < 1.0f) {
            float measureText = e0dVar.getPaint().measureText("0");
            int M2 = ol.M(24.0f);
            float f2 = this.N;
            e0dVar.setMinWidth(Math.max(M2, e0dVar.getPaddingRight() + e0dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = ol.M(3.0f) + e0dVar.getPaddingRight() + e0dVar.getPaddingLeft();
            } else {
                M = ol.M(24.0f);
            }
            e0dVar.setMinWidth(M);
        }
        e0dVar.requestLayout();
        e0dVar.invalidate();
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
        e0d e0dVar = this.c;
        zi ziVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = wtb.cm;
            } else {
                i3 = wtb.Fi;
            }
            this.a = i3;
            rtb rtbVar = this.F;
            int v0 = wtb.v0(i3, rtbVar);
            if (z) {
                i4 = wtb.cm;
            } else {
                i4 = wtb.Fi;
            }
            uub.X(textView, i4, rtbVar);
            ziVar.c.v(v0, z2);
            ziVar.invalidate();
            uub.v(e0dVar, this.a, rtbVar);
            uub.l(e0dVar, 36, this.a, rtbVar);
            if (z) {
                i5 = wtb.cm;
            } else {
                i5 = wtb.Fi;
            }
            qub K = uub.K(0.3f, i5);
            uub.n(e0dVar, 3, K.a, -1, 2, K.d, rtbVar);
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
            g = of6.M0(2131749279, null);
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
        f(e0dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        eyc eycVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - eycVar.getLeft()) - (eycVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(cn9.e(eycVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - eycVar.getTop(), f3) - (ol.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        zi ziVar = this.h;
        int visibility = ziVar.getVisibility();
        e0d e0dVar = this.c;
        if (visibility == 8) {
            right = e0dVar.getRight();
        } else {
            right = ziVar.getRight();
        }
        float B = (1.0f - f2) * wt2.B(e0dVar.getLeft(), right, 2.0f, width);
        e0dVar.setTranslationX(B);
        ziVar.setTranslationX(B);
        e0dVar.setAlpha(f2);
        ziVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        eycVar.setEnabled(z2);
        eycVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i0d.f(android.text.Editable):void");
    }

    public un getCurrencyView() {
        return this.h;
    }

    public eyc getDiamondView() {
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
        e0d e0dVar = this.c;
        int baseline = e0dVar.getBaseline() + e0dVar.getTop();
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
        e0d e0dVar = this.c;
        if (e0dVar != null) {
            try {
                int v0 = wtb.v0(this.a, this.F);
                e0dVar.setCursorColor(v0);
                e0dVar.setHandlesColor(v0);
                if (this.G && (ziVar = this.h) != null) {
                    ziVar.c.v(v0, false);
                    ziVar.invalidate();
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
