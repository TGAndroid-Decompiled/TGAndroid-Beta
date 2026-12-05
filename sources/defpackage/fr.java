package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
public class fr extends TextView implements m0c {
    public final sx4 a;
    public final cr b;
    public final uq c;
    public vp d;
    public boolean e;
    public ng9 f;
    public Future h;

    public fr(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        k0c.a(context);
        this.e = false;
        this.f = null;
        pyb.a(getContext(), this);
        sx4 sx4Var = new sx4(this);
        this.a = sx4Var;
        sx4Var.h(attributeSet, i);
        cr crVar = new cr(this);
        this.b = crVar;
        crVar.f(attributeSet, i);
        crVar.b();
        ?? obj = new Object();
        obj.a = this;
        this.c = obj;
        getEmojiTextViewHelper().a(attributeSet, i);
    }

    private vp getEmojiTextViewHelper() {
        vp vpVar = this.d;
        if (vpVar == null) {
            vp vpVar2 = new vp(this);
            this.d = vpVar2;
            return vpVar2;
        }
        return vpVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            sx4Var.b();
        }
        cr crVar = this.b;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override
    public int getAutoSizeMaxTextSize() {
        if (wqc.b) {
            return super.getAutoSizeMaxTextSize();
        }
        cr crVar = this.b;
        if (crVar != null) {
            return Math.round(crVar.i.e);
        }
        return -1;
    }

    @Override
    public int getAutoSizeMinTextSize() {
        if (wqc.b) {
            return super.getAutoSizeMinTextSize();
        }
        cr crVar = this.b;
        if (crVar != null) {
            return Math.round(crVar.i.d);
        }
        return -1;
    }

    @Override
    public int getAutoSizeStepGranularity() {
        if (wqc.b) {
            return super.getAutoSizeStepGranularity();
        }
        cr crVar = this.b;
        if (crVar != null) {
            return Math.round(crVar.i.c);
        }
        return -1;
    }

    @Override
    public int[] getAutoSizeTextAvailableSizes() {
        if (wqc.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        cr crVar = this.b;
        if (crVar != null) {
            return crVar.i.f;
        }
        return new int[0];
    }

    @Override
    public int getAutoSizeTextType() {
        if (wqc.b) {
            if (super.getAutoSizeTextType() == 1) {
                return 1;
            }
            return 0;
        }
        cr crVar = this.b;
        if (crVar != null) {
            return crVar.i.a;
        }
        return 0;
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return r8f.d(super.getCustomSelectionActionModeCallback());
    }

    @Override
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public dr getSuperCaller() {
        ng9 ng9Var = this.f;
        if (ng9Var == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                er erVar = new er(this);
                this.f = erVar;
                return erVar;
            } else if (i >= 26) {
                ng9 ng9Var2 = new ng9(this, (byte) 6);
                this.f = ng9Var2;
                return ng9Var2;
            } else {
                return ng9Var;
            }
        }
        return ng9Var;
    }

    public ColorStateList getSupportBackgroundTintList() {
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            return sx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            return sx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override
    public CharSequence getText() {
        Future future = this.h;
        if (future != null) {
            try {
                this.h = null;
                if (future.get() == null) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        throw null;
                    }
                    r8f.a(this);
                    throw null;
                }
                throw new ClassCastException();
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override
    public TextClassifier getTextClassifier() {
        uq uqVar;
        if (Build.VERSION.SDK_INT < 28 && (uqVar = this.c) != null) {
            TextClassifier textClassifier = uqVar.b;
            if (textClassifier == null) {
                return tq.a(uqVar.a);
            }
            return textClassifier;
        }
        return super.getTextClassifier();
    }

    public cq8 getTextMetricsParamsCompat() {
        return r8f.a(this);
    }

    @Override
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        cr.h(editorInfo, onCreateInputConnection, this);
        kzd.a(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        cr crVar = this.b;
        if (crVar != null && !wqc.b) {
            crVar.i.a();
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        Future future = this.h;
        if (future != null) {
            try {
                this.h = null;
                if (future.get() == null) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        throw null;
                    }
                    r8f.a(this);
                    throw null;
                }
                throw new ClassCastException();
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        cr crVar = this.b;
        if (crVar != null) {
            mr mrVar = crVar.i;
            if (!wqc.b && mrVar.f()) {
                mrVar.a();
            }
        }
    }

    @Override
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (wqc.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        cr crVar = this.b;
        if (crVar != null) {
            crVar.i(i, i2, i3, i4);
        }
    }

    @Override
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (wqc.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        cr crVar = this.b;
        if (crVar != null) {
            crVar.j(iArr, i);
        }
    }

    @Override
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (wqc.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        cr crVar = this.b;
        if (crVar != null) {
            crVar.k(i);
        }
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            sx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            sx4Var.j(i);
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.b;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.b;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Context context = getContext();
        Drawable drawable4 = null;
        if (i != 0) {
            drawable = lzd.a(context, i);
        } else {
            drawable = null;
        }
        if (i2 != 0) {
            drawable2 = lzd.a(context, i2);
        } else {
            drawable2 = null;
        }
        if (i3 != 0) {
            drawable3 = lzd.a(context, i3);
        } else {
            drawable3 = null;
        }
        if (i4 != 0) {
            drawable4 = lzd.a(context, i4);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.b;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Context context = getContext();
        Drawable drawable4 = null;
        if (i != 0) {
            drawable = lzd.a(context, i);
        } else {
            drawable = null;
        }
        if (i2 != 0) {
            drawable2 = lzd.a(context, i2);
        } else {
            drawable2 = null;
        }
        if (i3 != 0) {
            drawable3 = lzd.a(context, i3);
        } else {
            drawable3 = null;
        }
        if (i4 != 0) {
            drawable4 = lzd.a(context, i4);
        }
        setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.b;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(r8f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((mse) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    @Override
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().p0(i);
        } else {
            r8f.b(this, i);
        }
    }

    @Override
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().a(i);
        } else {
            r8f.c(this, i);
        }
    }

    @Override
    public void setLineHeight(int i) {
        if (i >= 0) {
            int fontMetricsInt = getPaint().getFontMetricsInt(null);
            if (i != fontMetricsInt) {
                setLineSpacing(i - fontMetricsInt, 1.0f);
                return;
            }
            return;
        }
        ab8.i();
    }

    public void setPrecomputedText(dq8 dq8Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        r8f.a(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            sx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        sx4 sx4Var = this.a;
        if (sx4Var != null) {
            sx4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        cr crVar = this.b;
        crVar.l(colorStateList);
        crVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        cr crVar = this.b;
        crVar.m(mode);
        crVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        cr crVar = this.b;
        if (crVar != null) {
            crVar.g(context, i);
        }
    }

    @Override
    public void setTextClassifier(TextClassifier textClassifier) {
        uq uqVar;
        if (Build.VERSION.SDK_INT < 28 && (uqVar = this.c) != null) {
            uqVar.b = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }

    public void setTextFuture(Future<dq8> future) {
        this.h = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(cq8 cq8Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = cq8Var.b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(cq8Var.a);
        setBreakStrategy(cq8Var.c);
        setHyphenationFrequency(cq8Var.d);
    }

    @Override
    public final void setTextSize(int i, float f) {
        boolean z = wqc.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        cr crVar = this.b;
        if (crVar != null) {
            mr mrVar = crVar.i;
            if (!z && !mrVar.f()) {
                mrVar.g(f, i);
            }
        }
    }

    @Override
    public final void setTypeface(Typeface typeface, int i) {
        Typeface typeface2;
        if (this.e) {
            return;
        }
        if (typeface != null && i > 0) {
            Context context = getContext();
            jaf jafVar = hfc.a;
            if (context != null) {
                typeface2 = Typeface.create(typeface, i);
            } else {
                zf6.i("Context cannot be null");
                return;
            }
        } else {
            typeface2 = null;
        }
        this.e = true;
        if (typeface2 != null) {
            typeface = typeface2;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.e = false;
        }
    }

    @Override
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.b;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.b;
        if (crVar != null) {
            crVar.b();
        }
    }

    public fr(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }
}
