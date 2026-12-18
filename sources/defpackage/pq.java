package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
public final class pq extends RadioButton implements ubc {
    public final pp a;
    public final u25 b;
    public final qr c;
    public jq d;

    public pq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968907);
        sbc.a(context);
        s9c.a(getContext(), this);
        pp ppVar = new pp(this);
        this.a = ppVar;
        ppVar.e(attributeSet, 2130968907);
        u25 u25Var = new u25(this);
        this.b = u25Var;
        u25Var.h(attributeSet, 2130968907);
        qr qrVar = new qr(this);
        this.c = qrVar;
        qrVar.f(attributeSet, 2130968907);
        getEmojiTextViewHelper().a(attributeSet, 2130968907);
    }

    private jq getEmojiTextViewHelper() {
        jq jqVar = this.d;
        if (jqVar == null) {
            jq jqVar2 = new jq(this);
            this.d = jqVar2;
            return jqVar2;
        }
        return jqVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        u25 u25Var = this.b;
        if (u25Var != null) {
            u25Var.b();
        }
        qr qrVar = this.c;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    @Override
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        pp ppVar = this.a;
        if (ppVar != null) {
            ppVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        u25 u25Var = this.b;
        if (u25Var != null) {
            return u25Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        u25 u25Var = this.b;
        if (u25Var != null) {
            return u25Var.g();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        pp ppVar = this.a;
        if (ppVar != null) {
            return (ColorStateList) ppVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        pp ppVar = this.a;
        if (ppVar != null) {
            return (PorterDuff.Mode) ppVar.b;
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
        u25 u25Var = this.b;
        if (u25Var != null) {
            u25Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        u25 u25Var = this.b;
        if (u25Var != null) {
            u25Var.j(i);
        }
    }

    @Override
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        pp ppVar = this.a;
        if (ppVar != null) {
            if (ppVar.e) {
                ppVar.e = false;
                return;
            }
            ppVar.e = true;
            ppVar.a();
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        qr qrVar = this.c;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        qr qrVar = this.c;
        if (qrVar != null) {
            qrVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((f6f) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        u25 u25Var = this.b;
        if (u25Var != null) {
            u25Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        u25 u25Var = this.b;
        if (u25Var != null) {
            u25Var.q(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        pp ppVar = this.a;
        if (ppVar != null) {
            ppVar.a = colorStateList;
            ppVar.c = true;
            ppVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        pp ppVar = this.a;
        if (ppVar != null) {
            ppVar.b = mode;
            ppVar.d = true;
            ppVar.a();
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        qr qrVar = this.c;
        qrVar.l(colorStateList);
        qrVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        qr qrVar = this.c;
        qrVar.m(mode);
        qrVar.b();
    }

    @Override
    public void setButtonDrawable(int i) {
        setButtonDrawable(tce.a(getContext(), i));
    }
}
