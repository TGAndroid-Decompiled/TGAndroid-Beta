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
public final class ir extends EditText implements q88, zdc {
    public final y35 a;
    public final qs b;
    public final is c;
    public final g7c d;
    public final bm2 e;
    public hr f;

    public ir(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968776);
        xdc.a(context);
        ubc.a(getContext(), this);
        y35 y35Var = new y35(this);
        this.a = y35Var;
        y35Var.h(attributeSet, 2130968776);
        qs qsVar = new qs(this);
        this.b = qsVar;
        qsVar.f(attributeSet, 2130968776);
        qsVar.b();
        ?? obj = new Object();
        obj.a = this;
        this.c = obj;
        this.d = new Object();
        bm2 bm2Var = new bm2(this);
        this.e = bm2Var;
        bm2Var.V(attributeSet, 2130968776);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = isFocusable();
            boolean isClickable = isClickable();
            boolean isLongClickable = isLongClickable();
            int inputType = getInputType();
            KeyListener R = bm2Var.R(keyListener);
            if (R != keyListener) {
                super.setKeyListener(R);
                setRawInputType(inputType);
                setFocusable(isFocusable);
                setClickable(isClickable);
                setLongClickable(isLongClickable);
            }
        }
    }

    private hr getSuperCaller() {
        hr hrVar = this.f;
        if (hrVar == null) {
            hr hrVar2 = new hr(this);
            this.f = hrVar2;
            return hrVar2;
        }
        return hrVar;
    }

    @Override
    public final z03 a(z03 z03Var) {
        this.d.getClass();
        return g7c.a(this, z03Var);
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
    public Editable getText() {
        if (Build.VERSION.SDK_INT >= 28) {
            return super.getText();
        }
        return getEditableText();
    }

    @Override
    public TextClassifier getTextClassifier() {
        is isVar;
        if (Build.VERSION.SDK_INT < 28 && (isVar = this.c) != null) {
            TextClassifier textClassifier = isVar.b;
            if (textClassifier == null) {
                return hs.a(isVar.a);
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
        qs.h(editorInfo, onCreateInputConnection, this);
        jfe.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = m4d.g(this)) != null) {
            v14.b(editorInfo, g);
            onCreateInputConnection = eef.a(onCreateInputConnection, editorInfo, new g75(this, (byte) 16));
        }
        return this.e.W(onCreateInputConnection, editorInfo);
    }

    @Override
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && m4d.g(this) != null) {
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
                z = rr.a(dragEvent, this, activity);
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
        v03 v03Var;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && m4d.g(this) != null && (i == 16908322 || i == 16908337)) {
            ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager == null) {
                primaryClip = null;
            } else {
                primaryClip = clipboardManager.getPrimaryClip();
            }
            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                if (i3 >= 31) {
                    v03Var = new u03(primaryClip, 1);
                } else {
                    w03 w03Var = new w03();
                    w03Var.b = primaryClip;
                    w03Var.c = (byte) 1;
                    v03Var = w03Var;
                }
                if (i == 16908322) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                v03Var.d(i2);
                m4d.j(this, v03Var.build());
            }
            return true;
        }
        return super.onTextContextMenuItem(i);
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

    public void setEmojiCompatEnabled(boolean z) {
        this.e.b0(z);
    }

    @Override
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.R(keyListener));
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

    @Override
    public void setTextClassifier(TextClassifier textClassifier) {
        is isVar;
        if (Build.VERSION.SDK_INT < 28 && (isVar = this.c) != null) {
            isVar.b = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }
}
