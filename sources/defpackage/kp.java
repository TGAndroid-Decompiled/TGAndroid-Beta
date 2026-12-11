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
public final class kp extends Button implements i1c {
    public final ay4 a;
    public final or b;
    public hq c;

    public kp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968648);
        g1c.a(context);
        lzb.a(getContext(), this);
        ay4 ay4Var = new ay4(this);
        this.a = ay4Var;
        ay4Var.h(attributeSet, 2130968648);
        or orVar = new or(this);
        this.b = orVar;
        orVar.f(attributeSet, 2130968648);
        orVar.b();
        getEmojiTextViewHelper().a(attributeSet, 2130968648);
    }

    private hq getEmojiTextViewHelper() {
        hq hqVar = this.c;
        if (hqVar == null) {
            hq hqVar2 = new hq(this);
            this.c = hqVar2;
            return hqVar2;
        }
        return hqVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.b();
        }
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override
    public int getAutoSizeMaxTextSize() {
        if (mrc.b) {
            return super.getAutoSizeMaxTextSize();
        }
        or orVar = this.b;
        if (orVar != null) {
            return Math.round(orVar.i.e);
        }
        return -1;
    }

    @Override
    public int getAutoSizeMinTextSize() {
        if (mrc.b) {
            return super.getAutoSizeMinTextSize();
        }
        or orVar = this.b;
        if (orVar != null) {
            return Math.round(orVar.i.d);
        }
        return -1;
    }

    @Override
    public int getAutoSizeStepGranularity() {
        if (mrc.b) {
            return super.getAutoSizeStepGranularity();
        }
        or orVar = this.b;
        if (orVar != null) {
            return Math.round(orVar.i.c);
        }
        return -1;
    }

    @Override
    public int[] getAutoSizeTextAvailableSizes() {
        if (mrc.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        or orVar = this.b;
        if (orVar != null) {
            return orVar.i.f;
        }
        return new int[0];
    }

    @Override
    public int getAutoSizeTextType() {
        if (mrc.b) {
            if (super.getAutoSizeTextType() == 1) {
                return 1;
            }
            return 0;
        }
        or orVar = this.b;
        if (orVar != null) {
            return orVar.i.a;
        }
        return 0;
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return i9f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            return ay4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            return ay4Var.g();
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
        or orVar = this.b;
        if (orVar != null && !mrc.b) {
            orVar.i.a();
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        or orVar = this.b;
        if (orVar != null) {
            yr yrVar = orVar.i;
            if (!mrc.b && yrVar.f()) {
                yrVar.a();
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
        if (mrc.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        or orVar = this.b;
        if (orVar != null) {
            orVar.i(i, i2, i3, i4);
        }
    }

    @Override
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (mrc.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        or orVar = this.b;
        if (orVar != null) {
            orVar.j(iArr, i);
        }
    }

    @Override
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (mrc.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        or orVar = this.b;
        if (orVar != null) {
            orVar.k(i);
        }
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.j(i);
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(i9f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((cte) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        or orVar = this.b;
        if (orVar != null) {
            orVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        or orVar = this.b;
        orVar.l(colorStateList);
        orVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        or orVar = this.b;
        orVar.m(mode);
        orVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        or orVar = this.b;
        if (orVar != null) {
            orVar.g(context, i);
        }
    }

    @Override
    public final void setTextSize(int i, float f) {
        boolean z = mrc.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        or orVar = this.b;
        if (orVar != null) {
            yr yrVar = orVar.i;
            if (!z && !yrVar.f()) {
                yrVar.g(f, i);
            }
        }
    }
}
