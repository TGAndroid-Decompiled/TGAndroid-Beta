package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
public class kp extends AutoCompleteTextView implements a3c {
    public static final int[] d = {16843126};
    public final oy4 a;
    public final pr b;
    public final r37 c;

    public kp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968624);
        y2c.a(context);
        c1c.a(getContext(), this);
        ym9 v = ym9.v(getContext(), attributeSet, d, 2130968624);
        if (((TypedArray) v.c).hasValue(0)) {
            setDropDownBackgroundDrawable(v.o(0));
        }
        v.z();
        oy4 oy4Var = new oy4(this);
        this.a = oy4Var;
        oy4Var.h(attributeSet, 2130968624);
        pr prVar = new pr(this);
        this.b = prVar;
        prVar.f(attributeSet, 2130968624);
        prVar.b();
        r37 r37Var = new r37(this, (byte) 4);
        this.c = r37Var;
        r37Var.D(attributeSet, 2130968624);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = super.isFocusable();
            boolean isClickable = super.isClickable();
            boolean isLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener C = r37Var.C(keyListener);
            if (C != keyListener) {
                super.setKeyListener(C);
                super.setRawInputType(inputType);
                super.setFocusable(isFocusable);
                super.setClickable(isClickable);
                super.setLongClickable(isLongClickable);
            }
        }
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            oy4Var.b();
        }
        pr prVar = this.b;
        if (prVar != null) {
            prVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return cbf.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            return oy4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            return oy4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        t1e.a(editorInfo, onCreateInputConnection, this);
        return this.c.I(onCreateInputConnection, editorInfo);
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            oy4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            oy4Var.j(i);
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        pr prVar = this.b;
        if (prVar != null) {
            prVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        pr prVar = this.b;
        if (prVar != null) {
            prVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(cbf.e(callback, this));
    }

    @Override
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(u1e.a(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.c.Q(z);
    }

    @Override
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.c.C(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            oy4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        oy4 oy4Var = this.a;
        if (oy4Var != null) {
            oy4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        pr prVar = this.b;
        prVar.l(colorStateList);
        prVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        pr prVar = this.b;
        prVar.m(mode);
        prVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        pr prVar = this.b;
        if (prVar != null) {
            prVar.g(context, i);
        }
    }
}
