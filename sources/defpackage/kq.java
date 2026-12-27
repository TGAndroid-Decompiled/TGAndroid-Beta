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
public final class kq extends Button implements exd {
    public final t35 a;
    public final os b;
    public hr c;

    public kq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968648);
        cxd.a(context);
        yud.a(getContext(), this);
        t35 t35Var = new t35(this);
        this.a = t35Var;
        t35Var.h(attributeSet, 2130968648);
        os osVar = new os(this);
        this.b = osVar;
        osVar.f(attributeSet, 2130968648);
        osVar.b();
        getEmojiTextViewHelper().a(attributeSet, 2130968648);
    }

    private hr getEmojiTextViewHelper() {
        hr hrVar = this.c;
        if (hrVar == null) {
            hr hrVar2 = new hr(this);
            this.c = hrVar2;
            return hrVar2;
        }
        return hrVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.b();
        }
        os osVar = this.b;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override
    public int getAutoSizeMaxTextSize() {
        if (ppe.b) {
            return super.getAutoSizeMaxTextSize();
        }
        os osVar = this.b;
        if (osVar != null) {
            return Math.round(osVar.i.e);
        }
        return -1;
    }

    @Override
    public int getAutoSizeMinTextSize() {
        if (ppe.b) {
            return super.getAutoSizeMinTextSize();
        }
        os osVar = this.b;
        if (osVar != null) {
            return Math.round(osVar.i.d);
        }
        return -1;
    }

    @Override
    public int getAutoSizeStepGranularity() {
        if (ppe.b) {
            return super.getAutoSizeStepGranularity();
        }
        os osVar = this.b;
        if (osVar != null) {
            return Math.round(osVar.i.c);
        }
        return -1;
    }

    @Override
    public int[] getAutoSizeTextAvailableSizes() {
        if (ppe.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        os osVar = this.b;
        if (osVar != null) {
            return osVar.i.f;
        }
        return new int[0];
    }

    @Override
    public int getAutoSizeTextType() {
        if (ppe.b) {
            if (super.getAutoSizeTextType() == 1) {
                return 1;
            }
            return 0;
        }
        os osVar = this.b;
        if (osVar != null) {
            return osVar.i.a;
        }
        return 0;
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return g9h.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        t35 t35Var = this.a;
        if (t35Var != null) {
            return t35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        t35 t35Var = this.a;
        if (t35Var != null) {
            return t35Var.g();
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
        os osVar = this.b;
        if (osVar != null && !ppe.b) {
            osVar.i.a();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        os osVar = this.b;
        if (osVar != null) {
            ys ysVar = osVar.i;
            if (!ppe.b && ysVar.f()) {
                ysVar.a();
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
        if (ppe.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        os osVar = this.b;
        if (osVar != null) {
            osVar.i(i, i2, i3, i4);
        }
    }

    @Override
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (ppe.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        os osVar = this.b;
        if (osVar != null) {
            osVar.j(iArr, i);
        }
    }

    @Override
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (ppe.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        os osVar = this.b;
        if (osVar != null) {
            osVar.k(i);
        }
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.j(i);
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(g9h.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((csg) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        os osVar = this.b;
        if (osVar != null) {
            osVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        t35 t35Var = this.a;
        if (t35Var != null) {
            t35Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        os osVar = this.b;
        osVar.l(colorStateList);
        osVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        os osVar = this.b;
        osVar.m(mode);
        osVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        os osVar = this.b;
        if (osVar != null) {
            osVar.g(context, i);
        }
    }

    @Override
    public final void setTextSize(int i, float f) {
        boolean z = ppe.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        os osVar = this.b;
        if (osVar != null) {
            ys ysVar = osVar.i;
            if (!z && !ysVar.f()) {
                ysVar.g(f, i);
            }
        }
    }
}
