package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
public final class ar extends RadioButton implements gre {
    public final aq a;
    public final tz4 b;
    public final bs c;
    public uq d;

    public ar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968907);
        ere.a(context);
        bpe.a(getContext(), this);
        aq aqVar = new aq(this);
        this.a = aqVar;
        aqVar.e(attributeSet, 2130968907);
        tz4 tz4Var = new tz4(this);
        this.b = tz4Var;
        tz4Var.h(attributeSet, 2130968907);
        bs bsVar = new bs(this);
        this.c = bsVar;
        bsVar.f(attributeSet, 2130968907);
        getEmojiTextViewHelper().a(attributeSet, 2130968907);
    }

    private uq getEmojiTextViewHelper() {
        uq uqVar = this.d;
        if (uqVar == null) {
            uq uqVar2 = new uq(this);
            this.d = uqVar2;
            return uqVar2;
        }
        return uqVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.b();
        }
        bs bsVar = this.c;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    @Override
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        aq aqVar = this.a;
        if (aqVar != null) {
            aqVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            return tz4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            return tz4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        aq aqVar = this.a;
        if (aqVar != null) {
            return (ColorStateList) aqVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        aq aqVar = this.a;
        if (aqVar != null) {
            return (PorterDuff.Mode) aqVar.b;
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
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.j(i);
        }
    }

    @Override
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        aq aqVar = this.a;
        if (aqVar != null) {
            if (aqVar.e) {
                aqVar.e = false;
                return;
            }
            aqVar.e = true;
            aqVar.a();
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        bs bsVar = this.c;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        bs bsVar = this.c;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((rmh) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        tz4 tz4Var = this.b;
        if (tz4Var != null) {
            tz4Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        aq aqVar = this.a;
        if (aqVar != null) {
            aqVar.a = colorStateList;
            aqVar.c = true;
            aqVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        aq aqVar = this.a;
        if (aqVar != null) {
            aqVar.b = mode;
            aqVar.d = true;
            aqVar.a();
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        bs bsVar = this.c;
        bsVar.l(colorStateList);
        bsVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        bs bsVar = this.c;
        bsVar.m(mode);
        bsVar.b();
    }

    @Override
    public void setButtonDrawable(int i) {
        setButtonDrawable(wsg.a(getContext(), i));
    }
}
