package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
public final class gq extends RadioButton implements t0c {
    public final gp a;
    public final yx4 b;
    public final hr c;
    public aq d;

    public gq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968907);
        r0c.a(context);
        wyb.a(getContext(), this);
        gp gpVar = new gp(this);
        this.a = gpVar;
        gpVar.e(attributeSet, 2130968907);
        yx4 yx4Var = new yx4(this);
        this.b = yx4Var;
        yx4Var.h(attributeSet, 2130968907);
        hr hrVar = new hr(this);
        this.c = hrVar;
        hrVar.f(attributeSet, 2130968907);
        getEmojiTextViewHelper().a(attributeSet, 2130968907);
    }

    private aq getEmojiTextViewHelper() {
        aq aqVar = this.d;
        if (aqVar == null) {
            aq aqVar2 = new aq(this);
            this.d = aqVar2;
            return aqVar2;
        }
        return aqVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            yx4Var.b();
        }
        hr hrVar = this.c;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        gp gpVar = this.a;
        if (gpVar != null) {
            gpVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            return yx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            return yx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        gp gpVar = this.a;
        if (gpVar != null) {
            return (ColorStateList) gpVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        gp gpVar = this.a;
        if (gpVar != null) {
            return (PorterDuff.Mode) gpVar.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            yx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            yx4Var.j(i);
        }
    }

    @Override
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        gp gpVar = this.a;
        if (gpVar != null) {
            if (gpVar.e) {
                gpVar.e = false;
                return;
            }
            gpVar.e = true;
            gpVar.a();
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        hr hrVar = this.c;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        hr hrVar = this.c;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((rse) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            yx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        yx4 yx4Var = this.b;
        if (yx4Var != null) {
            yx4Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        gp gpVar = this.a;
        if (gpVar != null) {
            gpVar.a = colorStateList;
            gpVar.c = true;
            gpVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        gp gpVar = this.a;
        if (gpVar != null) {
            gpVar.b = mode;
            gpVar.d = true;
            gpVar.a();
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        hr hrVar = this.c;
        hrVar.l(colorStateList);
        hrVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        hr hrVar = this.c;
        hrVar.m(mode);
        hrVar.b();
    }

    @Override
    public void setButtonDrawable(int i) {
        setButtonDrawable(pzd.a(getContext(), i));
    }
}
