package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
public final class mp extends CheckedTextView implements i1c {
    public final np a;
    public final ay4 b;
    public final or c;
    public hq d;

    public mp(android.content.Context r8, android.util.AttributeSet r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp.<init>(android.content.Context, android.util.AttributeSet):void");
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
        or orVar = this.c;
        if (orVar != null) {
            orVar.b();
        }
        ay4 ay4Var = this.b;
        if (ay4Var != null) {
            ay4Var.b();
        }
        np npVar = this.a;
        if (npVar != null) {
            npVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return i9f.d(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCheckMarkTintList() {
        np npVar = this.a;
        if (npVar != null) {
            return (ColorStateList) npVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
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
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        a0e.a(editorInfo, onCreateInputConnection, this);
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
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        np npVar = this.a;
        if (npVar != null) {
            if (npVar.e) {
                npVar.e = false;
                return;
            }
            npVar.e = true;
            npVar.b();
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

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(i9f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        np npVar = this.a;
        if (npVar != null) {
            npVar.a = colorStateList;
            npVar.c = true;
            npVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        np npVar = this.a;
        if (npVar != null) {
            npVar.b = mode;
            npVar.d = true;
            npVar.b();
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
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        or orVar = this.c;
        if (orVar != null) {
            orVar.g(context, i);
        }
    }

    @Override
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(b0e.a(getContext(), i));
    }
}
