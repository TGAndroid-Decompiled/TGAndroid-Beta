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
public class gs extends TextView implements c0f {
    public final dx4 a;
    public final ds b;
    public final vr c;
    public wq d;
    public boolean e;
    public tm6 f;
    public Future h;

    public gs(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a0f.a(context);
        this.e = false;
        this.f = null;
        xxe.a(getContext(), this);
        dx4 dx4Var = new dx4(this);
        this.a = dx4Var;
        dx4Var.h(attributeSet, i);
        ds dsVar = new ds(this);
        this.b = dsVar;
        dsVar.f(attributeSet, i);
        dsVar.b();
        ?? obj = new Object();
        obj.a = this;
        this.c = obj;
        getEmojiTextViewHelper().a(attributeSet, i);
    }

    private wq getEmojiTextViewHelper() {
        wq wqVar = this.d;
        if (wqVar == null) {
            wq wqVar2 = new wq(this);
            this.d = wqVar2;
            return wqVar2;
        }
        return wqVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.b();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override
    public int getAutoSizeMaxTextSize() {
        if (esf.b) {
            return super.getAutoSizeMaxTextSize();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return Math.round(dsVar.i.e);
        }
        return -1;
    }

    @Override
    public int getAutoSizeMinTextSize() {
        if (esf.b) {
            return super.getAutoSizeMinTextSize();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return Math.round(dsVar.i.d);
        }
        return -1;
    }

    @Override
    public int getAutoSizeStepGranularity() {
        if (esf.b) {
            return super.getAutoSizeStepGranularity();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return Math.round(dsVar.i.c);
        }
        return -1;
    }

    @Override
    public int[] getAutoSizeTextAvailableSizes() {
        if (esf.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return dsVar.i.f;
        }
        return new int[0];
    }

    @Override
    public int getAutoSizeTextType() {
        if (esf.b) {
            if (super.getAutoSizeTextType() == 1) {
                return 1;
            }
            return 0;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return dsVar.i.a;
        }
        return 0;
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return sci.d(super.getCustomSelectionActionModeCallback());
    }

    @Override
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public es getSuperCaller() {
        tm6 tm6Var = this.f;
        if (tm6Var == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                fs fsVar = new fs(this);
                this.f = fsVar;
                return fsVar;
            } else if (i >= 26) {
                tm6 tm6Var2 = new tm6(this, (byte) 4);
                this.f = tm6Var2;
                return tm6Var2;
            } else {
                return tm6Var;
            }
        }
        return tm6Var;
    }

    public ColorStateList getSupportBackgroundTintList() {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            return dx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            return dx4Var.g();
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
                    sci.a(this);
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
        vr vrVar;
        if (Build.VERSION.SDK_INT < 28 && (vrVar = this.c) != null) {
            TextClassifier textClassifier = vrVar.b;
            if (textClassifier == null) {
                return ur.a(vrVar.a);
            }
            return textClassifier;
        }
        return super.getTextClassifier();
    }

    public vo8 getTextMetricsParamsCompat() {
        return sci.a(this);
    }

    @Override
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        ds.h(editorInfo, onCreateInputConnection, this);
        k0h.a(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ds dsVar = this.b;
        if (dsVar != null && !esf.b) {
            dsVar.i.a();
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
                    sci.a(this);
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
        ds dsVar = this.b;
        if (dsVar != null) {
            ns nsVar = dsVar.i;
            if (!esf.b && nsVar.f()) {
                nsVar.a();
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
        if (esf.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.i(i, i2, i3, i4);
        }
    }

    @Override
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (esf.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.j(iArr, i);
        }
    }

    @Override
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (esf.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.k(i);
        }
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.j(i);
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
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
            drawable = h1h.a(context, i);
        } else {
            drawable = null;
        }
        if (i2 != 0) {
            drawable2 = h1h.a(context, i2);
        } else {
            drawable2 = null;
        }
        if (i3 != 0) {
            drawable3 = h1h.a(context, i3);
        } else {
            drawable3 = null;
        }
        if (i4 != 0) {
            drawable4 = h1h.a(context, i4);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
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
            drawable = h1h.a(context, i);
        } else {
            drawable = null;
        }
        if (i2 != 0) {
            drawable2 = h1h.a(context, i2);
        } else {
            drawable2 = null;
        }
        if (i3 != 0) {
            drawable3 = h1h.a(context, i3);
        } else {
            drawable3 = null;
        }
        if (i4 != 0) {
            drawable4 = h1h.a(context, i4);
        }
        setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(sci.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((xvh) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    @Override
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().h(i);
        } else {
            sci.b(this, i);
        }
    }

    @Override
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().f(i);
        } else {
            sci.c(this, i);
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
        h58.d();
    }

    public void setPrecomputedText(wo8 wo8Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        sci.a(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ds dsVar = this.b;
        dsVar.l(colorStateList);
        dsVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ds dsVar = this.b;
        dsVar.m(mode);
        dsVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.g(context, i);
        }
    }

    @Override
    public void setTextClassifier(TextClassifier textClassifier) {
        vr vrVar;
        if (Build.VERSION.SDK_INT < 28 && (vrVar = this.c) != null) {
            vrVar.b = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }

    public void setTextFuture(Future<wo8> future) {
        this.h = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(vo8 vo8Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = vo8Var.b;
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
        getPaint().set(vo8Var.a);
        setBreakStrategy(vo8Var.c);
        setHyphenationFrequency(vo8Var.d);
    }

    @Override
    public final void setTextSize(int i, float f) {
        boolean z = esf.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            ns nsVar = dsVar.i;
            if (!z && !nsVar.f()) {
                nsVar.g(f, i);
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
            wdi wdiVar = qef.a;
            if (context != null) {
                typeface2 = Typeface.create(typeface, i);
            } else {
                qf6.j("Context cannot be null");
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
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    public gs(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }
}
