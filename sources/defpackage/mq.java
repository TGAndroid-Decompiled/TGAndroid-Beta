package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
public final class mq extends CheckedTextView implements exd {
    public final nq a;
    public final t35 b;
    public final os c;
    public hr d;

    public mq(android.content.Context r8, android.util.AttributeSet r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private hr getEmojiTextViewHelper() {
        hr hrVar = this.d;
        if (hrVar == null) {
            hr hrVar2 = new hr(this);
            this.d = hrVar2;
            return hrVar2;
        }
        return hrVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        os osVar = this.c;
        if (osVar != null) {
            osVar.b();
        }
        t35 t35Var = this.b;
        if (t35Var != null) {
            t35Var.b();
        }
        nq nqVar = this.a;
        if (nqVar != null) {
            nqVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return g9h.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        t35 t35Var = this.b;
        if (t35Var != null) {
            return t35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        t35 t35Var = this.b;
        if (t35Var != null) {
            return t35Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        nq nqVar = this.a;
        if (nqVar != null) {
            return (ColorStateList) nqVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        nq nqVar = this.a;
        if (nqVar != null) {
            return (PorterDuff.Mode) nqVar.b;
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
        qyf.a(editorInfo, onCreateInputConnection, this);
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
        t35 t35Var = this.b;
        if (t35Var != null) {
            t35Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        t35 t35Var = this.b;
        if (t35Var != null) {
            t35Var.j(i);
        }
    }

    @Override
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        nq nqVar = this.a;
        if (nqVar != null) {
            if (nqVar.e) {
                nqVar.e = false;
                return;
            }
            nqVar.e = true;
            nqVar.b();
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        os osVar = this.c;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        os osVar = this.c;
        if (osVar != null) {
            osVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(g9h.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        t35 t35Var = this.b;
        if (t35Var != null) {
            t35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        t35 t35Var = this.b;
        if (t35Var != null) {
            t35Var.q(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        nq nqVar = this.a;
        if (nqVar != null) {
            nqVar.a = colorStateList;
            nqVar.c = true;
            nqVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        nq nqVar = this.a;
        if (nqVar != null) {
            nqVar.b = mode;
            nqVar.d = true;
            nqVar.b();
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        os osVar = this.c;
        osVar.l(colorStateList);
        osVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        os osVar = this.c;
        osVar.m(mode);
        osVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        os osVar = this.c;
        if (osVar != null) {
            osVar.g(context, i);
        }
    }

    @Override
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(uyf.a(getContext(), i));
    }
}
