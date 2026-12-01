package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
public final class np extends RadioButton implements ayb {
    public final no a;
    public final ow4 b;
    public final oq c;
    public hp d;

    public np(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968907);
        yxb.a(context);
        bwb.a(getContext(), this);
        no noVar = new no(this);
        this.a = noVar;
        noVar.e(attributeSet, 2130968907);
        ow4 ow4Var = new ow4(this);
        this.b = ow4Var;
        ow4Var.h(attributeSet, 2130968907);
        oq oqVar = new oq(this);
        this.c = oqVar;
        oqVar.f(attributeSet, 2130968907);
        getEmojiTextViewHelper().a(attributeSet, 2130968907);
    }

    private hp getEmojiTextViewHelper() {
        hp hpVar = this.d;
        if (hpVar == null) {
            hp hpVar2 = new hp(this);
            this.d = hpVar2;
            return hpVar2;
        }
        return hpVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            ow4Var.b();
        }
        oq oqVar = this.c;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    @Override
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        no noVar = this.a;
        if (noVar != null) {
            noVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            return ow4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            return ow4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        no noVar = this.a;
        if (noVar != null) {
            return (ColorStateList) noVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        no noVar = this.a;
        if (noVar != null) {
            return (PorterDuff.Mode) noVar.b;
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
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            ow4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            ow4Var.j(i);
        }
    }

    @Override
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        no noVar = this.a;
        if (noVar != null) {
            if (noVar.e) {
                noVar.e = false;
                return;
            }
            noVar.e = true;
            noVar.a();
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        oq oqVar = this.c;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        oq oqVar = this.c;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((upe) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            ow4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            ow4Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        no noVar = this.a;
        if (noVar != null) {
            noVar.a = colorStateList;
            noVar.c = true;
            noVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        no noVar = this.a;
        if (noVar != null) {
            noVar.b = mode;
            noVar.d = true;
            noVar.a();
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        oq oqVar = this.c;
        oqVar.l(colorStateList);
        oqVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        oq oqVar = this.c;
        oqVar.m(mode);
        oqVar.b();
    }

    @Override
    public void setButtonDrawable(int i) {
        setButtonDrawable(swd.a(getContext(), i));
    }
}
