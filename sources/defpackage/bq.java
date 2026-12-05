package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
public final class bq extends RadioButton implements m0c {
    public final bp a;
    public final sx4 b;
    public final cr c;
    public vp d;

    public bq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968907);
        k0c.a(context);
        pyb.a(getContext(), this);
        bp bpVar = new bp(this);
        this.a = bpVar;
        bpVar.e(attributeSet, 2130968907);
        sx4 sx4Var = new sx4(this);
        this.b = sx4Var;
        sx4Var.h(attributeSet, 2130968907);
        cr crVar = new cr(this);
        this.c = crVar;
        crVar.f(attributeSet, 2130968907);
        getEmojiTextViewHelper().a(attributeSet, 2130968907);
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
        sx4 sx4Var = this.b;
        if (sx4Var != null) {
            sx4Var.b();
        }
        cr crVar = this.c;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        bp bpVar = this.a;
        if (bpVar != null) {
            bpVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        sx4 sx4Var = this.b;
        if (sx4Var != null) {
            return sx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        sx4 sx4Var = this.b;
        if (sx4Var != null) {
            return sx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        bp bpVar = this.a;
        if (bpVar != null) {
            return (ColorStateList) bpVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        bp bpVar = this.a;
        if (bpVar != null) {
            return (PorterDuff.Mode) bpVar.b;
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
        sx4 sx4Var = this.b;
        if (sx4Var != null) {
            sx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        sx4 sx4Var = this.b;
        if (sx4Var != null) {
            sx4Var.j(i);
        }
    }

    @Override
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        bp bpVar = this.a;
        if (bpVar != null) {
            if (bpVar.e) {
                bpVar.e = false;
                return;
            }
            bpVar.e = true;
            bpVar.a();
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.c;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.c;
        if (crVar != null) {
            crVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((mse) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        sx4 sx4Var = this.b;
        if (sx4Var != null) {
            sx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        sx4 sx4Var = this.b;
        if (sx4Var != null) {
            sx4Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        bp bpVar = this.a;
        if (bpVar != null) {
            bpVar.a = colorStateList;
            bpVar.c = true;
            bpVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        bp bpVar = this.a;
        if (bpVar != null) {
            bpVar.b = mode;
            bpVar.d = true;
            bpVar.a();
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        cr crVar = this.c;
        crVar.l(colorStateList);
        crVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        cr crVar = this.c;
        crVar.m(mode);
        crVar.b();
    }

    @Override
    public void setButtonDrawable(int i) {
        setButtonDrawable(lzd.a(getContext(), i));
    }
}
