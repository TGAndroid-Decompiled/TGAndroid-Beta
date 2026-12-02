package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
public final class aq extends RadioButton implements yyb {
    public final ap a;
    public final jx4 b;
    public final br c;
    public up d;

    public aq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968907);
        wyb.a(context);
        zwb.a(getContext(), this);
        ap apVar = new ap(this);
        this.a = apVar;
        apVar.e(attributeSet, 2130968907);
        jx4 jx4Var = new jx4(this);
        this.b = jx4Var;
        jx4Var.h(attributeSet, 2130968907);
        br brVar = new br(this);
        this.c = brVar;
        brVar.f(attributeSet, 2130968907);
        getEmojiTextViewHelper().a(attributeSet, 2130968907);
    }

    private up getEmojiTextViewHelper() {
        up upVar = this.d;
        if (upVar == null) {
            up upVar2 = new up(this);
            this.d = upVar2;
            return upVar2;
        }
        return upVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            jx4Var.b();
        }
        br brVar = this.c;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        ap apVar = this.a;
        if (apVar != null) {
            apVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            return jx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            return jx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        ap apVar = this.a;
        if (apVar != null) {
            return (ColorStateList) apVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        ap apVar = this.a;
        if (apVar != null) {
            return (PorterDuff.Mode) apVar.b;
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
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            jx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            jx4Var.j(i);
        }
    }

    @Override
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        ap apVar = this.a;
        if (apVar != null) {
            if (apVar.e) {
                apVar.e = false;
                return;
            }
            apVar.e = true;
            apVar.a();
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        br brVar = this.c;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        br brVar = this.c;
        if (brVar != null) {
            brVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((xqe) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            jx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            jx4Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        ap apVar = this.a;
        if (apVar != null) {
            apVar.a = colorStateList;
            apVar.c = true;
            apVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        ap apVar = this.a;
        if (apVar != null) {
            apVar.b = mode;
            apVar.d = true;
            apVar.a();
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        br brVar = this.c;
        brVar.l(colorStateList);
        brVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        br brVar = this.c;
        brVar.m(mode);
        brVar.b();
    }

    @Override
    public void setButtonDrawable(int i) {
        setButtonDrawable(wxd.a(getContext(), i));
    }
}
