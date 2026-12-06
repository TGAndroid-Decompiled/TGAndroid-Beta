package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
public final class dp extends Button implements t0c {
    public final yx4 a;
    public final hr b;
    public aq c;

    public dp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968648);
        r0c.a(context);
        wyb.a(getContext(), this);
        yx4 yx4Var = new yx4(this);
        this.a = yx4Var;
        yx4Var.h(attributeSet, 2130968648);
        hr hrVar = new hr(this);
        this.b = hrVar;
        hrVar.f(attributeSet, 2130968648);
        hrVar.b();
        getEmojiTextViewHelper().a(attributeSet, 2130968648);
    }

    private aq getEmojiTextViewHelper() {
        aq aqVar = this.c;
        if (aqVar == null) {
            aq aqVar2 = new aq(this);
            this.c = aqVar2;
            return aqVar2;
        }
        return aqVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.b();
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override
    public int getAutoSizeMaxTextSize() {
        if (drc.b) {
            return super.getAutoSizeMaxTextSize();
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            return Math.round(hrVar.i.e);
        }
        return -1;
    }

    @Override
    public int getAutoSizeMinTextSize() {
        if (drc.b) {
            return super.getAutoSizeMinTextSize();
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            return Math.round(hrVar.i.d);
        }
        return -1;
    }

    @Override
    public int getAutoSizeStepGranularity() {
        if (drc.b) {
            return super.getAutoSizeStepGranularity();
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            return Math.round(hrVar.i.c);
        }
        return -1;
    }

    @Override
    public int[] getAutoSizeTextAvailableSizes() {
        if (drc.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            return hrVar.i.f;
        }
        return new int[0];
    }

    @Override
    public int getAutoSizeTextType() {
        if (drc.b) {
            if (super.getAutoSizeTextType() == 1) {
                return 1;
            }
            return 0;
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            return hrVar.i.a;
        }
        return 0;
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return w8f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            return yx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            return yx4Var.g();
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
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        hr hrVar = this.b;
        if (hrVar != null && !drc.b) {
            hrVar.i.a();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        hr hrVar = this.b;
        if (hrVar != null) {
            rr rrVar = hrVar.i;
            if (!drc.b && rrVar.f()) {
                rrVar.a();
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
        if (drc.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.i(i, i2, i3, i4);
        }
    }

    @Override
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (drc.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.j(iArr, i);
        }
    }

    @Override
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (drc.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.k(i);
        }
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.j(i);
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(w8f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((rse) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        hr hrVar = this.b;
        hrVar.l(colorStateList);
        hrVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        hr hrVar = this.b;
        hrVar.m(mode);
        hrVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.g(context, i);
        }
    }

    @Override
    public final void setTextSize(int i, float f) {
        boolean z = drc.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            rr rrVar = hrVar.i;
            if (!z && !rrVar.f()) {
                rrVar.g(f, i);
            }
        }
    }
}
