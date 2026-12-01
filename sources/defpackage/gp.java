package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
public final class gp extends EditText implements nw7, fyb {
    public final ow4 a;
    public final oq b;
    public final gq c;
    public final asb d;
    public final t07 e;
    public fp f;

    public gp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968776);
        dyb.a(context);
        gwb.a(getContext(), this);
        ow4 ow4Var = new ow4(this);
        this.a = ow4Var;
        ow4Var.h(attributeSet, 2130968776);
        oq oqVar = new oq(this);
        this.b = oqVar;
        oqVar.f(attributeSet, 2130968776);
        oqVar.b();
        ?? obj = new Object();
        obj.a = this;
        this.c = obj;
        this.d = new Object();
        t07 t07Var = new t07(this, (byte) 4);
        this.e = t07Var;
        t07Var.K(attributeSet, 2130968776);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = isFocusable();
            boolean isClickable = isClickable();
            boolean isLongClickable = isLongClickable();
            int inputType = getInputType();
            KeyListener J = t07Var.J(keyListener);
            if (J != keyListener) {
                super.setKeyListener(J);
                setRawInputType(inputType);
                setFocusable(isFocusable);
                setClickable(isClickable);
                setLongClickable(isLongClickable);
            }
        }
    }

    private fp getSuperCaller() {
        fp fpVar = this.f;
        if (fpVar == null) {
            fp fpVar2 = new fp(this);
            this.f = fpVar2;
            return fpVar2;
        }
        return fpVar;
    }

    @Override
    public final fx2 a(fx2 fx2Var) {
        this.d.getClass();
        return asb.a(this, fx2Var);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.b();
        }
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return z5f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            return ow4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            return ow4Var.g();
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
    public Editable getText() {
        if (Build.VERSION.SDK_INT >= 28) {
            return super.getText();
        }
        return getEditableText();
    }

    @Override
    public TextClassifier getTextClassifier() {
        gq gqVar;
        if (Build.VERSION.SDK_INT < 28 && (gqVar = this.c) != null) {
            TextClassifier textClassifier = gqVar.b;
            if (textClassifier == null) {
                return fq.a(gqVar.a);
            }
            return textClassifier;
        }
        return super.getTextClassifier();
    }

    @Override
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] g;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        oq.h(editorInfo, onCreateInputConnection, this);
        vwd.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = pmc.g(this)) != null) {
            cw3.b(editorInfo, g);
            onCreateInputConnection = rve.a(onCreateInputConnection, editorInfo, new t25(this, (byte) 12));
        }
        return this.e.L(onCreateInputConnection, editorInfo);
    }

    @Override
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && pmc.g(this) != null) {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    activity = null;
                    break;
                }
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z = pp.a(dragEvent, this, activity);
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        ClipData primaryClip;
        bx2 bx2Var;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && pmc.g(this) != null && (i == 16908322 || i == 16908337)) {
            ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager == null) {
                primaryClip = null;
            } else {
                primaryClip = clipboardManager.getPrimaryClip();
            }
            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                if (i3 >= 31) {
                    bx2Var = new ax2(primaryClip, 1);
                } else {
                    cx2 cx2Var = new cx2();
                    cx2Var.b = primaryClip;
                    cx2Var.c = (byte) 1;
                    bx2Var = cx2Var;
                }
                if (i == 16908322) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                bx2Var.d(i2);
                pmc.j(this, bx2Var.build());
            }
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.j(i);
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(z5f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.S(z);
    }

    @Override
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.J(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ow4 ow4Var = this.a;
        if (ow4Var != null) {
            ow4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        oq oqVar = this.b;
        oqVar.l(colorStateList);
        oqVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        oq oqVar = this.b;
        oqVar.m(mode);
        oqVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        oq oqVar = this.b;
        if (oqVar != null) {
            oqVar.g(context, i);
        }
    }

    @Override
    public void setTextClassifier(TextClassifier textClassifier) {
        gq gqVar;
        if (Build.VERSION.SDK_INT < 28 && (gqVar = this.c) != null) {
            gqVar.b = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }
}
