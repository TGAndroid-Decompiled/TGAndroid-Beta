package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
public final class op extends CheckedTextView implements ubc {
    public final pp a;
    public final u25 b;
    public final qr c;
    public jq d;

    public op(android.content.Context r8, android.util.AttributeSet r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op.<init>(android.content.Context, android.util.AttributeSet):void");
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
        qr qrVar = this.c;
        if (qrVar != null) {
            qrVar.b();
        }
        u25 u25Var = this.b;
        if (u25Var != null) {
            u25Var.b();
        }
        pp ppVar = this.a;
        if (ppVar != null) {
            ppVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return dnf.d(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCheckMarkTintList() {
        pp ppVar = this.a;
        if (ppVar != null) {
            return (ColorStateList) ppVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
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
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        sce.a(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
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
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        pp ppVar = this.a;
        if (ppVar != null) {
            if (ppVar.e) {
                ppVar.e = false;
                return;
            }
            ppVar.e = true;
            ppVar.b();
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

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(dnf.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        pp ppVar = this.a;
        if (ppVar != null) {
            ppVar.a = colorStateList;
            ppVar.c = true;
            ppVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        pp ppVar = this.a;
        if (ppVar != null) {
            ppVar.b = mode;
            ppVar.d = true;
            ppVar.b();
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
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        qr qrVar = this.c;
        if (qrVar != null) {
            qrVar.g(context, i);
        }
    }

    @Override
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(tce.a(getContext(), i));
    }
}
