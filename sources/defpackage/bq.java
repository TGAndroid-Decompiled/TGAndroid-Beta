package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
public final class bq extends CheckedTextView implements c0f {
    public final cq a;
    public final dx4 b;
    public final ds c;
    public wq d;

    public bq(android.content.Context r8, android.util.AttributeSet r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private wq getEmojiTextViewHelper() {
        wq wqVar = this.d;
        if (wqVar == null) {
            wq wqVar2 = new wq(this);
            this.d = wqVar2;
            return wqVar2;
        }
        return wqVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ds dsVar = this.c;
        if (dsVar != null) {
            dsVar.b();
        }
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            dx4Var.b();
        }
        cq cqVar = this.a;
        if (cqVar != null) {
            cqVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return sci.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            return dx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            return dx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        cq cqVar = this.a;
        if (cqVar != null) {
            return (ColorStateList) cqVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        cq cqVar = this.a;
        if (cqVar != null) {
            return (PorterDuff.Mode) cqVar.b;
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
        k0h.a(editorInfo, onCreateInputConnection, this);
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
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            dx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            dx4Var.j(i);
        }
    }

    @Override
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        cq cqVar = this.a;
        if (cqVar != null) {
            if (cqVar.e) {
                cqVar.e = false;
                return;
            }
            cqVar.e = true;
            cqVar.b();
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.c;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.c;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(sci.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            dx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        dx4 dx4Var = this.b;
        if (dx4Var != null) {
            dx4Var.q(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        cq cqVar = this.a;
        if (cqVar != null) {
            cqVar.a = colorStateList;
            cqVar.c = true;
            cqVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        cq cqVar = this.a;
        if (cqVar != null) {
            cqVar.b = mode;
            cqVar.d = true;
            cqVar.b();
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ds dsVar = this.c;
        dsVar.l(colorStateList);
        dsVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ds dsVar = this.c;
        dsVar.m(mode);
        dsVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ds dsVar = this.c;
        if (dsVar != null) {
            dsVar.g(context, i);
        }
    }

    @Override
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(h1h.a(getContext(), i));
    }
}
