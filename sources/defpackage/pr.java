package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
public final class pr extends RadioButton implements pcc {
    public final pq a;
    public final w35 b;
    public final qs c;
    public jr d;

    public pr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968907);
        ncc.a(context);
        lac.a(getContext(), this);
        pq pqVar = new pq(this);
        this.a = pqVar;
        pqVar.e(attributeSet, 2130968907);
        w35 w35Var = new w35(this);
        this.b = w35Var;
        w35Var.h(attributeSet, 2130968907);
        qs qsVar = new qs(this);
        this.c = qsVar;
        qsVar.f(attributeSet, 2130968907);
        getEmojiTextViewHelper().a(attributeSet, 2130968907);
    }

    private jr getEmojiTextViewHelper() {
        jr jrVar = this.d;
        if (jrVar == null) {
            jr jrVar2 = new jr(this);
            this.d = jrVar2;
            return jrVar2;
        }
        return jrVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.b();
        }
        qs qsVar = this.c;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        pq pqVar = this.a;
        if (pqVar != null) {
            pqVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        w35 w35Var = this.b;
        if (w35Var != null) {
            return w35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        w35 w35Var = this.b;
        if (w35Var != null) {
            return w35Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        pq pqVar = this.a;
        if (pqVar != null) {
            return (ColorStateList) pqVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        pq pqVar = this.a;
        if (pqVar != null) {
            return (PorterDuff.Mode) pqVar.b;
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
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.j(i);
        }
    }

    @Override
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        pq pqVar = this.a;
        if (pqVar != null) {
            if (pqVar.e) {
                pqVar.e = false;
                return;
            }
            pqVar.e = true;
            pqVar.a();
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.c;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.c;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((n7f) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        w35 w35Var = this.b;
        if (w35Var != null) {
            w35Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        pq pqVar = this.a;
        if (pqVar != null) {
            pqVar.a = colorStateList;
            pqVar.c = true;
            pqVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        pq pqVar = this.a;
        if (pqVar != null) {
            pqVar.b = mode;
            pqVar.d = true;
            pqVar.a();
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        qs qsVar = this.c;
        qsVar.l(colorStateList);
        qsVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        qs qsVar = this.c;
        qsVar.m(mode);
        qsVar.b();
    }

    @Override
    public void setButtonDrawable(int i) {
        setButtonDrawable(fee.a(getContext(), i));
    }
}
