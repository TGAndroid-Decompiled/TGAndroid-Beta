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
public final class o2d extends FrameLayout implements bwb {
    public static final r63 T = r63.h;
    public int E;
    public final ewb F;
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
    public final k2d c;
    public final m0d d;
    public final FrameLayout e;
    public final TextView f;
    public final lj h;
    public ValueAnimator n;
    public zxa r;
    public zxa s;
    public boolean w;
    public boolean x;
    public boolean y;

    public o2d(int i, ewb ewbVar, Context context) {
        super(context);
        int i2 = jwb.Di;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = ewbVar;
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
        addView(linearLayout, b1f.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(am.M(1.0f));
        linearLayout.addView(frameLayout, b1f.r(59, 60, 16));
        this.E = am.M(59.0f);
        m0d m0dVar = new m0d(60, context, true);
        this.d = m0dVar;
        m0dVar.g();
        frameLayout.addView(m0dVar, b1f.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = jwb.z6;
        hxb.X(textView, i3, ewbVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(am.q1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, b1f.e(-2, 60, 19));
        k2d k2dVar = new k2d(this, context);
        this.c = k2dVar;
        hxb.X(k2dVar, jwb.G6, ewbVar);
        hxb.D(k2dVar, i3, ewbVar);
        k2dVar.setHint("0");
        k2dVar.setTextSize(1, 44.0f);
        k2dVar.setTypeface(am.q1("fonts/gram.ttf"));
        k2dVar.setIncludeFontPadding(false);
        k2dVar.setSingleLine(true);
        k2dVar.setGravity(21);
        k2dVar.setBackground(null);
        k2dVar.setPadding(am.M(3.0f), 0, am.M(3.0f), 0);
        k2dVar.setMinWidth(am.M(24.0f));
        k2dVar.setHorizontallyScrolling(true);
        k2dVar.setCursorWidth(3.0f);
        k2dVar.setCursorSize(am.M(48.0f));
        jwb.w0(i2, ewbVar);
        hxb.l(k2dVar, 30, i2, ewbVar);
        hxb.l(k2dVar, 36, i2, ewbVar);
        dxb K = hxb.K(0.3f, i2);
        hxb.n(k2dVar, 3, K.a, -1, 2, K.d, ewbVar);
        k2dVar.setAllowDrawCursor(true);
        k2dVar.setInputType(8194);
        k2dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        k2dVar.setImeOptions(33554438);
        linearLayout.addView(k2dVar, b1f.r(-2, 60, 16));
        lj ljVar = new lj(context, false, true, false, true, true);
        this.h = ljVar;
        ljVar.c.m(0.35f, 420L, 3.5f, r63.h);
        ljVar.setScaleProperty(0.2f);
        ljVar.setAllowCancel(true);
        ljVar.getDrawable().c0 = new j2d(ljVar, (byte) 0);
        ljVar.setTextColor(jwb.w0(this.a, ewbVar));
        ljVar.setTextSize(am.M(28.0f));
        ljVar.setTypeface(am.q1("fonts/gram.ttf"));
        ljVar.setGravity(3);
        ljVar.getDrawable().T = false;
        ljVar.c(jh6.M0(2131749263, null), false, true);
        linearLayout.addView(ljVar, b1f.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new sxc(this, (byte) 4));
        k2dVar.addTextChangedListener(new z12(this, (byte) 1));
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
        zxa zxaVar = this.r;
        if (zxaVar != null) {
            zxaVar.d();
        }
        zxa zxaVar2 = this.s;
        if (zxaVar2 != null) {
            zxaVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        m0d m0dVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            m0dVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            m0dVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            m0dVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            m0dVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = m0dVar.getAlpha();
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
            m0dVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        m0dVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (m0dVar.getAlpha() < 0.01f) {
            m0dVar.setConversionWobble(f3);
        }
        zxa zxaVar3 = new zxa(new eo4(m0dVar.getConversionWobble()));
        aya ayaVar = new aya(0.0f);
        ayaVar.a(0.3f);
        ayaVar.b(180.0f);
        zxaVar3.m = ayaVar;
        zxaVar3.f(0.1f);
        zxaVar3.a = (-f3) * 10.0f;
        zxaVar3.b(new p20(this, (byte) 21));
        zxaVar3.h();
        this.s = zxaVar3;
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
        zxa zxaVar4 = new zxa(textView, zxa.s);
        aya ayaVar2 = new aya(0.0f);
        ayaVar2.a(0.3f);
        ayaVar2.b(180.0f);
        zxaVar4.m = ayaVar2;
        zxaVar4.a = (-f4) * 10.0f;
        zxaVar4.h();
        this.r = zxaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new f67(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new ivc(this, (byte) 7));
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
        k2d k2dVar = this.c;
        Editable text = k2dVar.getText();
        boolean z = this.G;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(k2dVar.getHint(), charSequence)) {
                k2dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            l2d l2dVar = (l2d) arrayList.get(i);
            l2dVar.d = f;
            f += l2dVar.a();
            if (text.getSpanStart(l2dVar) >= 0) {
                text.setSpan(l2dVar, text.getSpanStart(l2dVar), text.getSpanEnd(l2dVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.J < 1.0f) {
            float measureText = k2dVar.getPaint().measureText("0");
            int M2 = am.M(24.0f);
            float f2 = this.N;
            k2dVar.setMinWidth(Math.max(M2, k2dVar.getPaddingRight() + k2dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = am.M(3.0f) + k2dVar.getPaddingRight() + k2dVar.getPaddingLeft();
            } else {
                M = am.M(24.0f);
            }
            k2dVar.setMinWidth(M);
        }
        k2dVar.requestLayout();
        k2dVar.invalidate();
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
        z63 z63Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.G;
        k2d k2dVar = this.c;
        lj ljVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = jwb.am;
            } else {
                i3 = jwb.Di;
            }
            this.a = i3;
            ewb ewbVar = this.F;
            int w0 = jwb.w0(i3, ewbVar);
            if (z) {
                i4 = jwb.am;
            } else {
                i4 = jwb.Di;
            }
            hxb.X(textView, i4, ewbVar);
            ljVar.c.v(w0, z2);
            ljVar.invalidate();
            hxb.v(k2dVar, this.a, ewbVar);
            hxb.l(k2dVar, 36, this.a, ewbVar);
            if (z) {
                i5 = jwb.am;
            } else {
                i5 = jwb.Di;
            }
            dxb K = hxb.K(0.3f, i5);
            hxb.n(k2dVar, 3, K.a, -1, 2, K.d, ewbVar);
        }
        TL_wallet.currencyRate j = z63Var.j();
        String g = z63Var.g();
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
            i = am.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = am.M(8.0f);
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
            g = jh6.M0(2131749263, null);
        } else if (!z3) {
            g = str;
        }
        ljVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ljVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = am.M(4.0f);
        }
        layoutParams.leftMargin = M;
        ljVar.setLayoutParams(layoutParams);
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
        f(k2dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        m0d m0dVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - m0dVar.getLeft()) - (m0dVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(gp9.e(m0dVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - m0dVar.getTop(), f3) - (am.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        lj ljVar = this.h;
        int visibility = ljVar.getVisibility();
        k2d k2dVar = this.c;
        if (visibility == 8) {
            right = k2dVar.getRight();
        } else {
            right = ljVar.getRight();
        }
        float A = (1.0f - f2) * ku2.A(k2dVar.getLeft(), right, 2.0f, width);
        k2dVar.setTranslationX(A);
        ljVar.setTranslationX(A);
        k2dVar.setAlpha(f2);
        ljVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        m0dVar.setEnabled(z2);
        m0dVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o2d.f(android.text.Editable):void");
    }

    public io getCurrencyView() {
        return this.h;
    }

    public m0d getDiamondView() {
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
        k2d k2dVar = this.c;
        int baseline = k2dVar.getBaseline() + k2dVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        lj ljVar = this.h;
        ljVar.setTranslationY((baseline - ljVar.getTop()) - ljVar.getBaseline());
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
        lj ljVar;
        k2d k2dVar = this.c;
        if (k2dVar != null) {
            try {
                int w0 = jwb.w0(this.a, this.F);
                k2dVar.setCursorColor(w0);
                k2dVar.setHandlesColor(w0);
                if (this.G && (ljVar = this.h) != null) {
                    ljVar.c.v(w0, false);
                    ljVar.invalidate();
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
