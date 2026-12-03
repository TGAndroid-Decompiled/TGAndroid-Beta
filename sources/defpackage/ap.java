package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
public final class ap extends CheckedTextView implements xyb {
    public final bp a;
    public final kx4 b;
    public final cr c;
    public vp d;

    public ap(android.content.Context r8, android.util.AttributeSet r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private vp getEmojiTextViewHelper() {
        vp vpVar = this.d;
        if (vpVar == null) {
            vp vpVar2 = new vp(this);
            this.d = vpVar2;
            return vpVar2;
        }
        return vpVar;
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        cr crVar = this.c;
        if (crVar != null) {
            crVar.b();
        }
        kx4 kx4Var = this.b;
        if (kx4Var != null) {
            kx4Var.b();
        }
        bp bpVar = this.a;
        if (bpVar != null) {
            bpVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return x6f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        kx4 kx4Var = this.b;
        if (kx4Var != null) {
            return kx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        kx4 kx4Var = this.b;
        if (kx4Var != null) {
            return kx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        bp bpVar = this.a;
        if (bpVar != null) {
            return (ColorStateList) bpVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        bp bpVar = this.a;
        if (bpVar != null) {
            return (PorterDuff.Mode) bpVar.b;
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
        uxd.a(editorInfo, onCreateInputConnection, this);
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
        kx4 kx4Var = this.b;
        if (kx4Var != null) {
            kx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        kx4 kx4Var = this.b;
        if (kx4Var != null) {
            kx4Var.j(i);
        }
    }

    @Override
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        bp bpVar = this.a;
        if (bpVar != null) {
            if (bpVar.e) {
                bpVar.e = false;
                return;
            }
            bpVar.e = true;
            bpVar.b();
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.c;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.c;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(x6f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        kx4 kx4Var = this.b;
        if (kx4Var != null) {
            kx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        kx4 kx4Var = this.b;
        if (kx4Var != null) {
            kx4Var.q(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        bp bpVar = this.a;
        if (bpVar != null) {
            bpVar.a = colorStateList;
            bpVar.c = true;
            bpVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        bp bpVar = this.a;
        if (bpVar != null) {
            bpVar.b = mode;
            bpVar.d = true;
            bpVar.b();
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        cr crVar = this.c;
        crVar.l(colorStateList);
        crVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        cr crVar = this.c;
        crVar.m(mode);
        crVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        cr crVar = this.c;
        if (crVar != null) {
            crVar.g(context, i);
        }
    }

    @Override
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(vxd.a(getContext(), i));
    }
}
