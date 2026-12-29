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
public final class fvf extends FrameLayout implements rle {
    public static final i63 W = i63.h;
    public int H;
    public final ule I;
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
    public final bvf c;
    public final btf d;
    public final FrameLayout e;
    public final TextView f;
    public final ck h;
    public ValueAnimator n;
    public sza r;
    public sza s;
    public boolean w;
    public boolean x;
    public boolean y;

    public fvf(int i, ule uleVar, Context context) {
        super(context);
        int i2 = yle.xi;
        this.a = i2;
        this.K = new ArrayList();
        this.M = 1.0f;
        this.O = "";
        this.P = new ArrayList();
        this.S = 0.5f;
        this.T = ",";
        this.U = ".";
        this.I = uleVar;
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
        addView(linearLayout, euh.e(-2, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        frameLayout.setTranslationZ(nm.M(1.0f));
        linearLayout.addView(frameLayout, euh.r(59, 60, 16));
        this.H = nm.M(59.0f);
        btf btfVar = new btf(60, context, true);
        this.d = btfVar;
        btfVar.g();
        frameLayout.addView(btfVar, euh.d(60, 60.0f, 19, 0.0f, -5.0f, -2.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        int i3 = yle.t6;
        ane.X(textView, i3, uleVar);
        textView.setTextSize(1, 44.0f);
        textView.setTypeface(nm.r1("fonts/gram.ttf"));
        textView.setGravity(16);
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setVisibility(4);
        textView.setAlpha(0.0f);
        frameLayout.addView(textView, euh.e(-2, 60, 19));
        bvf bvfVar = new bvf(this, context);
        this.c = bvfVar;
        ane.X(bvfVar, yle.A6, uleVar);
        ane.D(bvfVar, i3, uleVar);
        bvfVar.setHint("0");
        bvfVar.setTextSize(1, 44.0f);
        bvfVar.setTypeface(nm.r1("fonts/gram.ttf"));
        bvfVar.setIncludeFontPadding(false);
        bvfVar.setSingleLine(true);
        bvfVar.setGravity(21);
        bvfVar.setBackground(null);
        bvfVar.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        bvfVar.setMinWidth(nm.M(24.0f));
        bvfVar.setHorizontallyScrolling(true);
        bvfVar.setCursorWidth(3.0f);
        bvfVar.setCursorSize(nm.M(48.0f));
        yle.u0(i2, uleVar);
        ane.l(bvfVar, 30, i2, uleVar);
        ane.l(bvfVar, 36, i2, uleVar);
        wme K = ane.K(0.3f, i2);
        ane.n(bvfVar, 3, K.a, -1, 2, K.d, uleVar);
        bvfVar.setAllowDrawCursor(true);
        bvfVar.setInputType(8194);
        bvfVar.setKeyListener(DigitsKeyListener.getInstance("0123456789.,"));
        bvfVar.setImeOptions(33554438);
        linearLayout.addView(bvfVar, euh.r(-2, 60, 16));
        ck ckVar = new ck(context, false, true, false, true, true);
        this.h = ckVar;
        ckVar.c.m(0.35f, 420L, 3.5f, i63.h);
        ckVar.setScaleProperty(0.2f);
        ckVar.setAllowCancel(true);
        ckVar.getDrawable().c0 = new zff(ckVar, (byte) 29);
        ckVar.setTextColor(yle.u0(this.a, uleVar));
        ckVar.setTextSize(nm.M(28.0f));
        ckVar.setTypeface(nm.r1("fonts/gram.ttf"));
        ckVar.setGravity(3);
        ckVar.getDrawable().T = false;
        ckVar.c(fj6.M0(2131749175, null), false, true);
        linearLayout.addView(ckVar, euh.t(-2, 60, 16, 4, 0, 0, 0));
        setOnClickListener(new tve(this, (byte) 9));
        bvfVar.addTextChangedListener(new x12(this, (byte) 1));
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
        sza szaVar = this.r;
        if (szaVar != null) {
            szaVar.d();
        }
        sza szaVar2 = this.s;
        if (szaVar2 != null) {
            szaVar2.d();
        }
        int i2 = 0;
        TextView textView = this.f;
        float f6 = 1.0f;
        btf btfVar = this.d;
        FrameLayout frameLayout = this.e;
        if (!z) {
            if (this.x) {
                f5 = 0.0f;
            } else {
                f5 = 1.0f;
            }
            btfVar.setAlpha(f5);
            if (!this.y) {
                f6 = 0.0f;
            }
            textView.setAlpha(f6);
            btfVar.setConversionWobble(0.0f);
            textView.setRotation(0.0f);
            btfVar.setEnabled(!this.x);
            if (this.x) {
                i = 4;
            } else {
                i = 0;
            }
            btfVar.setVisibility(i);
            if (!this.y) {
                i2 = 4;
            }
            textView.setVisibility(i2);
            frameLayout.getLayoutParams().width = this.H;
            frameLayout.requestLayout();
            return;
        }
        int i3 = frameLayout.getLayoutParams().width;
        float alpha = btfVar.getAlpha();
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
            btfVar.setVisibility(0);
        }
        if (alpha2 > 0.0f || f2 > 0.0f) {
            textView.setVisibility(0);
        }
        btfVar.setEnabled(!this.x);
        if (this.x) {
            f3 = 24.0f;
        } else {
            f3 = -24.0f;
        }
        if (btfVar.getAlpha() < 0.01f) {
            btfVar.setConversionWobble(f3);
        }
        sza szaVar3 = new sza(new pp4(btfVar.getConversionWobble()));
        tza tzaVar = new tza(0.0f);
        tzaVar.a(0.3f);
        tzaVar.b(180.0f);
        szaVar3.m = tzaVar;
        szaVar3.f(0.1f);
        szaVar3.a = (-f3) * 10.0f;
        szaVar3.b(new j30(this, (byte) 21));
        szaVar3.h();
        this.s = szaVar3;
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
        sza szaVar4 = new sza(textView, sza.s);
        tza tzaVar2 = new tza(0.0f);
        tzaVar2.a(0.3f);
        tzaVar2.b(180.0f);
        szaVar4.m = tzaVar2;
        szaVar4.a = (-f4) * 10.0f;
        szaVar4.h();
        this.r = szaVar4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n = ofFloat;
        ofFloat.setDuration(320L);
        this.n.setInterpolator(new LinearInterpolator());
        this.n.addUpdateListener(new k87(this, alpha, f, alpha2, f2, i3, (byte) 1));
        this.n.addListener(new fkf(this, (byte) 14));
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
        bvf bvfVar = this.c;
        Editable text = bvfVar.getText();
        boolean z = this.J;
        if (z) {
            if (text.length() == 0) {
                charSequence = "0";
            } else {
                charSequence = null;
            }
            if (!TextUtils.equals(bvfVar.getHint(), charSequence)) {
                bvfVar.setHint(charSequence);
            }
        }
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i >= arrayList.size()) {
                break;
            }
            cvf cvfVar = (cvf) arrayList.get(i);
            cvfVar.d = f;
            f += cvfVar.a();
            if (text.getSpanStart(cvfVar) >= 0) {
                text.setSpan(cvfVar, text.getSpanStart(cvfVar), text.getSpanEnd(cvfVar), 33);
            }
            i++;
        }
        if (text.length() == 0 && this.M < 1.0f) {
            float measureText = bvfVar.getPaint().measureText("0");
            int M2 = nm.M(24.0f);
            float f2 = this.Q;
            bvfVar.setMinWidth(Math.max(M2, bvfVar.getPaddingRight() + bvfVar.getPaddingLeft() + Math.round((W.getInterpolation(this.M) * (measureText - f2)) + f2)));
        } else {
            if (z && text.length() > 0) {
                M = nm.M(3.0f) + bvfVar.getPaddingRight() + bvfVar.getPaddingLeft();
            } else {
                M = nm.M(24.0f);
            }
            bvfVar.setMinWidth(M);
        }
        bvfVar.requestLayout();
        bvfVar.invalidate();
    }

    public final void d(c cVar, boolean z) {
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        c0c c0cVar;
        int i;
        int i2;
        boolean z6;
        int M;
        c0c c0cVar2;
        String str2;
        String str3;
        int i3;
        int i4;
        int i5;
        q63 q63Var = cVar.h;
        if (this.w && isAttachedToWindow() && isShown()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = this.J;
        bvf bvfVar = this.c;
        ck ckVar = this.h;
        TextView textView = this.f;
        if (z7) {
            if (z) {
                i3 = yle.Ul;
            } else {
                i3 = yle.xi;
            }
            this.a = i3;
            ule uleVar = this.I;
            int u0 = yle.u0(i3, uleVar);
            if (z) {
                i4 = yle.Ul;
            } else {
                i4 = yle.xi;
            }
            ane.X(textView, i4, uleVar);
            ckVar.c.v(u0, z2);
            ckVar.invalidate();
            ane.v(bvfVar, this.a, uleVar);
            ane.l(bvfVar, 36, this.a, uleVar);
            if (z) {
                i5 = yle.Ul;
            } else {
                i5 = yle.xi;
            }
            wme K = ane.K(0.3f, i5);
            ane.n(bvfVar, 3, K.a, -1, 2, K.d, uleVar);
        }
        c0c j = q63Var.j();
        String g = q63Var.g();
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
            c0cVar = j;
            textView.getLayoutParams().width = (int) Math.ceil(textView.getPaint().measureText(str));
            textView.requestLayout();
        } else {
            c0cVar = j;
        }
        this.x = z;
        this.y = z3;
        if (!z) {
            i = nm.M(59.0f);
        } else if (z3) {
            int ceil = (int) Math.ceil(textView.getPaint().measureText(str));
            if (z4) {
                i2 = nm.M(8.0f);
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
            g = fj6.M0(2131749175, null);
        } else if (!z3) {
            g = str;
        }
        ckVar.c(g, z2, true);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ckVar.getLayoutParams();
        if (z && !z3 && !z4) {
            M = 0;
        } else {
            M = nm.M(4.0f);
        }
        layoutParams.leftMargin = M;
        ckVar.setLayoutParams(layoutParams);
        if (z && c0cVar != null) {
            c0cVar2 = c0cVar;
            str2 = c0cVar2.thousandsSeparator;
            if (str2 == null) {
                str2 = "";
            }
        } else {
            c0cVar2 = c0cVar;
            str2 = ",";
        }
        if (z && c0cVar2 != null && !TextUtils.isEmpty(c0cVar2.decimalSeparator)) {
            str3 = c0cVar2.decimalSeparator;
        } else {
            str3 = ".";
        }
        if (TextUtils.equals(this.T, str2) && TextUtils.equals(this.U, str3)) {
            return;
        }
        b();
        this.T = str2;
        this.U = str3;
        f(bvfVar.getText());
        b();
    }

    public final void e(float f, float f2, boolean z) {
        int right;
        boolean z2;
        float f3 = 1.0f - f;
        LinearLayout linearLayout = this.b;
        float width = (getWidth() / 2.0f) - linearLayout.getLeft();
        FrameLayout frameLayout = this.e;
        btf btfVar = this.d;
        frameLayout.setTranslationX((((width - frameLayout.getLeft()) - btfVar.getLeft()) - (btfVar.getWidth() / 2.0f)) * f3);
        frameLayout.setTranslationY(y69.u(btfVar.getHeight(), 2.0f, (((getHeight() / 2.0f) - linearLayout.getTop()) - frameLayout.getTop()) - btfVar.getTop(), f3) - (nm.M(36.0f) * ((float) Math.sin(f * 3.141592653589793d))));
        ck ckVar = this.h;
        int visibility = ckVar.getVisibility();
        bvf bvfVar = this.c;
        if (visibility == 8) {
            right = bvfVar.getRight();
        } else {
            right = ckVar.getRight();
        }
        float B = (1.0f - f2) * eu2.B(bvfVar.getLeft(), right, 2.0f, width);
        bvfVar.setTranslationX(B);
        ckVar.setTranslationX(B);
        bvfVar.setAlpha(f2);
        ckVar.setAlpha(f2);
        if (z && !this.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        btfVar.setEnabled(z2);
        btfVar.setIntroProgress(f);
    }

    public final void f(android.text.Editable r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fvf.f(android.text.Editable):void");
    }

    public vo getCurrencyView() {
        return this.h;
    }

    public btf getDiamondView() {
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
        bvf bvfVar = this.c;
        int baseline = bvfVar.getBaseline() + bvfVar.getTop();
        TextView textView = this.f;
        if (textView.getVisibility() == 0) {
            textView.setTranslationY(((baseline - this.e.getTop()) - textView.getTop()) - textView.getBaseline());
        }
        ck ckVar = this.h;
        ckVar.setTranslationY((baseline - ckVar.getTop()) - ckVar.getBaseline());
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
        ck ckVar;
        bvf bvfVar = this.c;
        if (bvfVar != null) {
            try {
                int u0 = yle.u0(this.a, this.I);
                bvfVar.setCursorColor(u0);
                bvfVar.setHandlesColor(u0);
                if (this.J && (ckVar = this.h) != null) {
                    ckVar.c.v(u0, false);
                    ckVar.invalidate();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
