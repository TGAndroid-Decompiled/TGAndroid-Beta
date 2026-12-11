package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
public final class nq extends RadioButton implements i1c {
    public final np a;
    public final ay4 b;
    public final or c;
    public hq d;

    public nq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968907);
        g1c.a(context);
        lzb.a(getContext(), this);
        np npVar = new np(this);
        this.a = npVar;
        npVar.e(attributeSet, 2130968907);
        ay4 ay4Var = new ay4(this);
        this.b = ay4Var;
        ay4Var.h(attributeSet, 2130968907);
        or orVar = new or(this);
        this.c = orVar;
        orVar.f(attributeSet, 2130968907);
        getEmojiTextViewHelper().a(attributeSet, 2130968907);
    }

    private hq getEmojiTextViewHelper() {
        hq hqVar = this.d;
        if (hqVar == null) {
            hq hqVar2 = new hq(this);
            this.d = hqVar2;
            return hqVar2;
        }
        return hqVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ay4 ay4Var = this.b;
        if (ay4Var != null) {
            ay4Var.b();
        }
        or orVar = this.c;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        np npVar = this.a;
        if (npVar != null) {
            npVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        ay4 ay4Var = this.b;
        if (ay4Var != null) {
            return ay4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ay4 ay4Var = this.b;
        if (ay4Var != null) {
            return ay4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        np npVar = this.a;
        if (npVar != null) {
            return (ColorStateList) npVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        np npVar = this.a;
        if (npVar != null) {
            return (PorterDuff.Mode) npVar.b;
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
        ay4 ay4Var = this.b;
        if (ay4Var != null) {
            ay4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ay4 ay4Var = this.b;
        if (ay4Var != null) {
            ay4Var.j(i);
        }
    }

    @Override
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        np npVar = this.a;
        if (npVar != null) {
            if (npVar.e) {
                npVar.e = false;
                return;
            }
            npVar.e = true;
            npVar.a();
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        or orVar = this.c;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        or orVar = this.c;
        if (orVar != null) {
            orVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((cte) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ay4 ay4Var = this.b;
        if (ay4Var != null) {
            ay4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ay4 ay4Var = this.b;
        if (ay4Var != null) {
            ay4Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        np npVar = this.a;
        if (npVar != null) {
            npVar.a = colorStateList;
            npVar.c = true;
            npVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        np npVar = this.a;
        if (npVar != null) {
            npVar.b = mode;
            npVar.d = true;
            npVar.a();
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        or orVar = this.c;
        orVar.l(colorStateList);
        orVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        or orVar = this.c;
        orVar.m(mode);
        orVar.b();
    }

    @Override
    public void setButtonDrawable(int i) {
        setButtonDrawable(b0e.a(getContext(), i));
    }
}
