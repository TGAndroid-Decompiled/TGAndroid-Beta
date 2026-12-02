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
public final class tp extends EditText implements dx7, yyb {
    public final jx4 a;
    public final br b;
    public final tq c;
    public final tsb d;
    public final n17 e;
    public sp f;

    public tp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968776);
        wyb.a(context);
        zwb.a(getContext(), this);
        jx4 jx4Var = new jx4(this);
        this.a = jx4Var;
        jx4Var.h(attributeSet, 2130968776);
        br brVar = new br(this);
        this.b = brVar;
        brVar.f(attributeSet, 2130968776);
        brVar.b();
        ?? obj = new Object();
        obj.a = this;
        this.c = obj;
        this.d = new Object();
        n17 n17Var = new n17(this, (byte) 4);
        this.e = n17Var;
        n17Var.G(attributeSet, 2130968776);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = isFocusable();
            boolean isClickable = isClickable();
            boolean isLongClickable = isLongClickable();
            int inputType = getInputType();
            KeyListener F = n17Var.F(keyListener);
            if (F != keyListener) {
                super.setKeyListener(F);
                setRawInputType(inputType);
                setFocusable(isFocusable);
                setClickable(isClickable);
                setLongClickable(isLongClickable);
            }
        }
    }

    private sp getSuperCaller() {
        sp spVar = this.f;
        if (spVar == null) {
            sp spVar2 = new sp(this);
            this.f = spVar2;
            return spVar2;
        }
        return spVar;
    }

    @Override
    public final yx2 a(yx2 yx2Var) {
        this.d.getClass();
        return tsb.a(this, yx2Var);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.b();
        }
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return y6f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            return jx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            return jx4Var.g();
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
        tq tqVar;
        if (Build.VERSION.SDK_INT < 28 && (tqVar = this.c) != null) {
            TextClassifier textClassifier = tqVar.b;
            if (textClassifier == null) {
                return sq.a(tqVar.a);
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
        br.h(editorInfo, onCreateInputConnection, this);
        vxd.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = knc.g(this)) != null) {
            ww3.b(editorInfo, g);
            onCreateInputConnection = pwe.a(onCreateInputConnection, editorInfo, new o35(this, (byte) 12));
        }
        return this.e.H(onCreateInputConnection, editorInfo);
    }

    @Override
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && knc.g(this) != null) {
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
                z = cq.a(dragEvent, this, activity);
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
        ux2 ux2Var;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && knc.g(this) != null && (i == 16908322 || i == 16908337)) {
            ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager == null) {
                primaryClip = null;
            } else {
                primaryClip = clipboardManager.getPrimaryClip();
            }
            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                if (i3 >= 31) {
                    ux2Var = new tx2(primaryClip, 1);
                } else {
                    vx2 vx2Var = new vx2();
                    vx2Var.b = primaryClip;
                    vx2Var.c = (byte) 1;
                    ux2Var = vx2Var;
                }
                if (i == 16908322) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                ux2Var.d(i2);
                knc.j(this, ux2Var.build());
            }
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.j(i);
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(y6f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.R(z);
    }

    @Override
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.F(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        br brVar = this.b;
        brVar.l(colorStateList);
        brVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        br brVar = this.b;
        brVar.m(mode);
        brVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        br brVar = this.b;
        if (brVar != null) {
            brVar.g(context, i);
        }
    }

    @Override
    public void setTextClassifier(TextClassifier textClassifier) {
        tq tqVar;
        if (Build.VERSION.SDK_INT < 28 && (tqVar = this.c) != null) {
            tqVar.b = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }
}
