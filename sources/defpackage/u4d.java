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
public final class u4d extends FrameLayout implements xxb {
    public static final f73 T = f73.h;
    public int E;
    public final ayb F;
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
    public final q4d c;
    public final q2d d;
    public final FrameLayout e;
    public final TextView f;
    public final mj h;
    public ValueAnimator n;
    public nza r;
    public nza s;
    public boolean w;
    public boolean x;
    public boolean y;

    public u4d(int i, ayb aybVar, Context context) {
        super(context);
        int i2 = eyb.xi;
        this.a = i2;
        this.H = new ArrayList();
        this.J = 1.0f;
        this.L = "";
        this.M = new ArrayList();
        this.P = 0.5f;
        this.Q = ",";
        this.R = ".";
        this.F = aybVar;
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
        addView(linearLayout, j3f.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(bm.M(1.0f));
        linearLayout.addView(frameLayout, j3f.r(59, 60, 16));
        this.E = bm.M(59.0f);
        q2d q2dVar = new q2d(60, context, true);
        this.d = q2dVar;
        q2dVar.g();
        frameLayout.addView(q2dVar, j3f.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = eyb.t6;
        gzb.X(textView, i3, aybVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(bm.q1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, j3f.e(-2, 60, 19));
        q4d q4dVar = new q4d(this, context);
        this.c = q4dVar;
        gzb.X(q4dVar, eyb.A6, aybVar);
        gzb.D(q4dVar, i3, aybVar);
        q4dVar.setHint("0");
        q4dVar.setTextSize(1, 44.0f);
        q4dVar.setTypeface(bm.q1("fonts/gram.ttf"));
        q4dVar.setIncludeFontPadding(false);
        q4dVar.setSingleLine(true);
        q4dVar.setGravity(21);
        q4dVar.setBackground(null);
        q4dVar.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        q4dVar.setMinWidth(bm.M(24.0f));
        q4dVar.setHorizontallyScrolling(true);
        q4dVar.setCursorWidth(3.0f);
        q4dVar.setCursorSize(bm.M(48.0f));
        eyb.u0(i2, aybVar);
        gzb.l(q4dVar, 30, i2, aybVar);
        gzb.l(q4dVar, 36, i2, aybVar);
        czb K = gzb.K(0.3f, i2);
        gzb.n(q4dVar, 3, K.a, -1, 2, K.d, aybVar);
        q4dVar.setAllowDrawCursor(true);
        q4dVar.setInputType(8194);
        q4dVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        q4dVar.setImeOptions(33554438);
        linearLayout.addView(q4dVar, j3f.r(-2, 60, 16));
        mj mjVar = new mj(context, false, true, false, true, true);
        this.h = mjVar;
        mjVar.c.m(0.35f, 420L, 3.5f, f73.h);
        mjVar.setScaleProperty(0.2f);
        mjVar.setAllowCancel(true);
        mjVar.getDrawable().c0 = new b3d(mjVar, (byte) 3);
        mjVar.setTextColor(eyb.u0(this.a, aybVar));
        mjVar.setTextSize(bm.M(28.0f));
        mjVar.setTypeface(bm.q1("fonts/gram.ttf"));
        mjVar.setGravity(3);
        mjVar.getDrawable().T = false;
        mjVar.c(ii6.M0(2131749254, null), false, true);
        linearLayout.addView(mjVar, j3f.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new n2d(this, (byte) 2));
        q4dVar.addTextChangedListener(new z12(this, (byte) 1));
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
        nza nzaVar = this.r;
        if (nzaVar != null) {
            nzaVar.d();
        }
        nza nzaVar2 = this.s;
        if (nzaVar2 != null) {
            nzaVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        q2d q2dVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            q2dVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            q2dVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            q2dVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            q2dVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.E;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = q2dVar.getAlpha();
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
            q2dVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        q2dVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (q2dVar.getAlpha() < 0.01f) {
            q2dVar.setConversionWobble(f3);
        }
        nza nzaVar3 = new nza(new vo4(q2dVar.getConversionWobble()));
        oza ozaVar = new oza(0.0f);
        ozaVar.a(0.3f);
        ozaVar.b(180.0f);
        nzaVar3.m = ozaVar;
        nzaVar3.f(0.1f);
        nzaVar3.a = (-f3) * 10.0f;
        nzaVar3.b(new p20(this, (byte) 21));
        nzaVar3.h();
        this.s = nzaVar3;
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
        nza nzaVar4 = new nza(textView, nza.s);
        oza ozaVar2 = new oza(0.0f);
        ozaVar2.a(0.3f);
        ozaVar2.b(180.0f);
        nzaVar4.m = ozaVar2;
        nzaVar4.a = (-f4) * 10.0f;
        nzaVar4.h();
        this.r = nzaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new e77(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new cxc(this, (byte) 9));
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
        q4d q4dVar = this.c;
        Editable text = q4dVar.getText();
        boolean z = this.G;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(q4dVar.getHint(), charSequence)) {
                q4dVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            r4d r4dVar = (r4d) arrayList.get(i);
            r4dVar.d = f;
            f += r4dVar.a();
            if (text.getSpanStart(r4dVar) >= 0) {
                text.setSpan(r4dVar, text.getSpanStart(r4dVar), text.getSpanEnd(r4dVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.J < 1.0f) {
            float measureText = q4dVar.getPaint().measureText("0");
            int M2 = bm.M(24.0f);
            float f2 = this.N;
            q4dVar.setMinWidth(Math.max(M2, q4dVar.getPaddingRight() + q4dVar.getPaddingLeft() + Math.round((T.getInterpolation(this.J) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = bm.M(3.0f) + q4dVar.getPaddingRight() + q4dVar.getPaddingLeft();
            } else {
                M = bm.M(24.0f);
            }
            q4dVar.setMinWidth(M);
        }
        q4dVar.requestLayout();
        q4dVar.invalidate();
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
        q4d q4dVar = this.c;
        mj mjVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = eyb.Ul;
            } else {
                i3 = eyb.xi;
            }
            this.a = i3;
            ayb aybVar = this.F;
            int u0 = eyb.u0(i3, aybVar);
            if (z) {
                i4 = eyb.Ul;
            } else {
                i4 = eyb.xi;
            }
            gzb.X(textView, i4, aybVar);
            mjVar.c.v(u0, z2);
            mjVar.invalidate();
            gzb.v(q4dVar, this.a, aybVar);
            gzb.l(q4dVar, 36, this.a, aybVar);
            if (z) {
                i5 = eyb.Ul;
            } else {
                i5 = eyb.xi;
            }
            czb K = gzb.K(0.3f, i5);
            gzb.n(q4dVar, 3, K.a, -1, 2, K.d, aybVar);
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
            g = ii6.M0(2131749254, null);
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
        f(q4dVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        q2d q2dVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - q2dVar.getLeft()) - (q2dVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(qs9.e(q2dVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - q2dVar.getTop(), f3) - (bm.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        mj mjVar = this.h;
        int visibility = mjVar.getVisibility();
        q4d q4dVar = this.c;
        if (visibility == 8) {
            right = q4dVar.getRight();
        } else {
            right = mjVar.getRight();
        }
        float A = (1.0f - f2) * zu2.A(q4dVar.getLeft(), right, 2.0f, width);
        q4dVar.setTranslationX(A);
        mjVar.setTranslationX(A);
        q4dVar.setAlpha(f2);
        mjVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        q2dVar.setEnabled(z2);
        q2dVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u4d.f(android.text.Editable):void");
    }

    public jo getCurrencyView() {
        return this.h;
    }

    public q2d getDiamondView() {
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
        q4d q4dVar = this.c;
        int baseline = q4dVar.getBaseline() + q4dVar.getTop();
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
        q4d q4dVar = this.c;
        if (q4dVar != null) {
            try {
                int u0 = eyb.u0(this.a, this.F);
                q4dVar.setCursorColor(u0);
                q4dVar.setHandlesColor(u0);
                if (this.G && (mjVar = this.h) != null) {
                    mjVar.c.v(u0, false);
                    mjVar.invalidate();
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
