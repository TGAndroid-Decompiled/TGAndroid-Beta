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
public class lq extends AutoCompleteTextView implements zdc {
    public static final int[] d = {16843126};
    public final y35 a;
    public final qs b;
    public final bm2 c;

    public lq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968624);
        xdc.a(context);
        ubc.a(getContext(), this);
        xh8 R = xh8.R(getContext(), attributeSet, d, 2130968624);
        if (((TypedArray) R.c).hasValue(0)) {
            setDropDownBackgroundDrawable(R.G(0));
        }
        R.X();
        y35 y35Var = new y35(this);
        this.a = y35Var;
        y35Var.h(attributeSet, 2130968624);
        qs qsVar = new qs(this);
        this.b = qsVar;
        qsVar.f(attributeSet, 2130968624);
        qsVar.b();
        bm2 bm2Var = new bm2(this);
        this.c = bm2Var;
        bm2Var.V(attributeSet, 2130968624);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = super.isFocusable();
            boolean isClickable = super.isClickable();
            boolean isLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener R2 = bm2Var.R(keyListener);
            if (R2 != keyListener) {
                super.setKeyListener(R2);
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
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.b();
        }
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return qpf.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        y35 y35Var = this.a;
        if (y35Var != null) {
            return y35Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        y35 y35Var = this.a;
        if (y35Var != null) {
            return y35Var.g();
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
        jfe.a(editorInfo, onCreateInputConnection, this);
        return this.c.W(onCreateInputConnection, editorInfo);
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.j(i);
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(qpf.e(callback, this));
    }

    @Override
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(kfe.a(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.c.b0(z);
    }

    @Override
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.c.R(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        y35 y35Var = this.a;
        if (y35Var != null) {
            y35Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        qs qsVar = this.b;
        qsVar.l(colorStateList);
        qsVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        qs qsVar = this.b;
        qsVar.m(mode);
        qsVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        qs qsVar = this.b;
        if (qsVar != null) {
            qsVar.g(context, i);
        }
    }
}
