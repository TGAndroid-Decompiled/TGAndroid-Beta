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
public class ts extends TextView implements pcc {
    public final w35 a;
    public final qs b;
    public final is c;
    public jr d;
    public boolean e;
    public bw6 f;
    public Future h;

    public ts(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ncc.a(context);
        this.e = false;
        this.f = null;
        lac.a(getContext(), this);
        w35 w35Var = new w35(this);
        this.a = w35Var;
        w35Var.h(attributeSet, i);
        qs qsVar = new qs(this);
        this.b = qsVar;
        qsVar.f(attributeSet, i);
        qsVar.b();
        ?? obj = new Object();
        obj.a = this;
        this.c = obj;
        getEmojiTextViewHelper().a(attributeSet, i);
    }

    private jr getEmojiTextViewHelper() {
        jr jrVar = this.d;
        if (jrVar == null) {
            jr jrVar2 = new jr(this);
            this.d = jrVar2;
            return jrVar2;
        }
        return jrVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.b();
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override
    public int getAutoSizeMaxTextSize() {
        if (y4d.b) {
            return super.getAutoSizeMaxTextSize();
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            return Math.round(qsVar.i.e);
        }
        return -1;
    }

    @Override
    public int getAutoSizeMinTextSize() {
        if (y4d.b) {
            return super.getAutoSizeMinTextSize();
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            return Math.round(qsVar.i.d);
        }
        return -1;
    }

    @Override
    public int getAutoSizeStepGranularity() {
        if (y4d.b) {
            return super.getAutoSizeStepGranularity();
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            return Math.round(qsVar.i.c);
        }
        return -1;
    }

    @Override
    public int[] getAutoSizeTextAvailableSizes() {
        if (y4d.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            return qsVar.i.f;
        }
        return new int[0];
    }

    @Override
    public int getAutoSizeTextType() {
        if (y4d.b) {
            if (super.getAutoSizeTextType() == 1) {
                return 1;
            }
            return 0;
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            return qsVar.i.a;
        }
        return 0;
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return kof.d(super.getCustomSelectionActionModeCallback());
    }

    @Override
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public rs getSuperCaller() {
        bw6 bw6Var = this.f;
        if (bw6Var == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                ss ssVar = new ss(this);
                this.f = ssVar;
                return ssVar;
            } else if (i >= 26) {
                bw6 bw6Var2 = new bw6(this);
                this.f = bw6Var2;
                return bw6Var2;
            } else {
                return bw6Var;
            }
        }
        return bw6Var;
    }

    public ColorStateList getSupportBackgroundTintList() {
        w35 w35Var = this.a;
        if (w35Var != null) {
            return w35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        w35 w35Var = this.a;
        if (w35Var != null) {
            return w35Var.g();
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
                    kof.a(this);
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
        is isVar;
        if (Build.VERSION.SDK_INT < 28 && (isVar = this.c) != null) {
            TextClassifier textClassifier = isVar.b;
            if (textClassifier == null) {
                return hs.a(isVar.a);
            }
            return textClassifier;
        }
        return super.getTextClassifier();
    }

    public pz8 getTextMetricsParamsCompat() {
        return kof.a(this);
    }

    @Override
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        qs.h(editorInfo, onCreateInputConnection, this);
        bee.a(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qs qsVar = this.b;
        if (qsVar != null && !y4d.b) {
            qsVar.i.a();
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
                    kof.a(this);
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
        qs qsVar = this.b;
        if (qsVar != null) {
            at atVar = qsVar.i;
            if (!y4d.b && atVar.f()) {
                atVar.a();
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
        if (y4d.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.i(i, i2, i3, i4);
        }
    }

    @Override
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (y4d.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.j(iArr, i);
        }
    }

    @Override
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (y4d.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.k(i);
        }
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.j(i);
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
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
            drawable = fee.a(context, i);
        } else {
            drawable = null;
        }
        if (i2 != 0) {
            drawable2 = fee.a(context, i2);
        } else {
            drawable2 = null;
        }
        if (i3 != 0) {
            drawable3 = fee.a(context, i3);
        } else {
            drawable3 = null;
        }
        if (i4 != 0) {
            drawable4 = fee.a(context, i4);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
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
            drawable = fee.a(context, i);
        } else {
            drawable = null;
        }
        if (i2 != 0) {
            drawable2 = fee.a(context, i2);
        } else {
            drawable2 = null;
        }
        if (i3 != 0) {
            drawable3 = fee.a(context, i3);
        } else {
            drawable3 = null;
        }
        if (i4 != 0) {
            drawable4 = fee.a(context, i4);
        }
        setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(kof.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((n7f) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    @Override
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().S(i);
        } else {
            kof.b(this, i);
        }
    }

    @Override
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().b(i);
        } else {
            kof.c(this, i);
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
        qe8.d();
    }

    public void setPrecomputedText(qz8 qz8Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        kof.a(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        w35 w35Var = this.a;
        if (w35Var != null) {
            w35Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        qs qsVar = this.b;
        qsVar.l(colorStateList);
        qsVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        qs qsVar = this.b;
        qsVar.m(mode);
        qsVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.g(context, i);
        }
    }

    @Override
    public void setTextClassifier(TextClassifier textClassifier) {
        is isVar;
        if (Build.VERSION.SDK_INT < 28 && (isVar = this.c) != null) {
            isVar.b = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }

    public void setTextFuture(Future<qz8> future) {
        this.h = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(pz8 pz8Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = pz8Var.b;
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
        getPaint().set(pz8Var.a);
        setBreakStrategy(pz8Var.c);
        setHyphenationFrequency(pz8Var.d);
    }

    @Override
    public final void setTextSize(int i, float f) {
        boolean z = y4d.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            at atVar = qsVar.i;
            if (!z && !atVar.f()) {
                atVar.g(f, i);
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
            jpf jpfVar = orc.a;
            if (context != null) {
                typeface2 = Typeface.create(typeface, i);
            } else {
                to6.k("Context cannot be null");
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
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    public ts(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }
}
