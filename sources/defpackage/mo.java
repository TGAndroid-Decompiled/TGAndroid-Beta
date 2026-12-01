package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
public final class mo extends CheckedTextView implements ayb {
    public final no a;
    public final ow4 b;
    public final oq c;
    public hp d;

    public mo(android.content.Context r8, android.util.AttributeSet r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo.<init>(android.content.Context, android.util.AttributeSet):void");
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
        oq oqVar = this.c;
        if (oqVar != null) {
            oqVar.b();
        }
        ow4 ow4Var = this.b;
        if (ow4Var != null) {
            ow4Var.b();
        }
        no noVar = this.a;
        if (noVar != null) {
            noVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return v5f.d(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCheckMarkTintList() {
        no noVar = this.a;
        if (noVar != null) {
            return (ColorStateList) noVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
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
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        rwd.a(editorInfo, onCreateInputConnection, this);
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
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        no noVar = this.a;
        if (noVar != null) {
            if (noVar.e) {
                noVar.e = false;
                return;
            }
            noVar.e = true;
            noVar.b();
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

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(v5f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        no noVar = this.a;
        if (noVar != null) {
            noVar.a = colorStateList;
            noVar.c = true;
            noVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        no noVar = this.a;
        if (noVar != null) {
            noVar.b = mode;
            noVar.d = true;
            noVar.b();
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
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        oq oqVar = this.c;
        if (oqVar != null) {
            oqVar.g(context, i);
        }
    }

    @Override
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(swd.a(getContext(), i));
    }
}
