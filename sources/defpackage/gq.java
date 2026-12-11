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
public final class gq extends EditText implements lz7, i1c {
    public final ay4 a;
    public final or b;
    public final gr c;
    public final fvb d;
    public final w27 e;
    public fq f;

    public gq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968776);
        g1c.a(context);
        lzb.a(getContext(), this);
        ay4 ay4Var = new ay4(this);
        this.a = ay4Var;
        ay4Var.h(attributeSet, 2130968776);
        or orVar = new or(this);
        this.b = orVar;
        orVar.f(attributeSet, 2130968776);
        orVar.b();
        ?? obj = new Object();
        obj.a = this;
        this.c = obj;
        this.d = new Object();
        w27 w27Var = new w27(this, (byte) 4);
        this.e = w27Var;
        w27Var.F(attributeSet, 2130968776);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = isFocusable();
            boolean isClickable = isClickable();
            boolean isLongClickable = isLongClickable();
            int inputType = getInputType();
            KeyListener B = w27Var.B(keyListener);
            if (B != keyListener) {
                super.setKeyListener(B);
                setRawInputType(inputType);
                setFocusable(isFocusable);
                setClickable(isClickable);
                setLongClickable(isLongClickable);
            }
        }
    }

    private fq getSuperCaller() {
        fq fqVar = this.f;
        if (fqVar == null) {
            fq fqVar2 = new fq(this);
            this.f = fqVar2;
            return fqVar2;
        }
        return fqVar;
    }

    @Override
    public final fy2 a(fy2 fy2Var) {
        this.d.getClass();
        return fvb.a(this, fy2Var);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.b();
        }
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return i9f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            return ay4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            return ay4Var.g();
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
        gr grVar;
        if (Build.VERSION.SDK_INT < 28 && (grVar = this.c) != null) {
            TextClassifier textClassifier = grVar.b;
            if (textClassifier == null) {
                return fr.a(grVar.a);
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
        or.h(editorInfo, onCreateInputConnection, this);
        a0e.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = qpc.g(this)) != null) {
            ex3.b(editorInfo, g);
            onCreateInputConnection = vye.a(onCreateInputConnection, editorInfo, new c35(this, (byte) 13));
        }
        return this.e.G(onCreateInputConnection, editorInfo);
    }

    @Override
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && qpc.g(this) != null) {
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
                z = pq.a(dragEvent, this, activity);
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
        by2 by2Var;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && qpc.g(this) != null && (i == 16908322 || i == 16908337)) {
            ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager == null) {
                primaryClip = null;
            } else {
                primaryClip = clipboardManager.getPrimaryClip();
            }
            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                if (i3 >= 31) {
                    by2Var = new ay2(primaryClip, 1);
                } else {
                    cy2 cy2Var = new cy2();
                    cy2Var.b = primaryClip;
                    cy2Var.c = (byte) 1;
                    by2Var = cy2Var;
                }
                if (i == 16908322) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                by2Var.d(i2);
                qpc.j(this, by2Var.build());
            }
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.j(i);
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(i9f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.P(z);
    }

    @Override
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.B(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        or orVar = this.b;
        orVar.l(colorStateList);
        orVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        or orVar = this.b;
        orVar.m(mode);
        orVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        or orVar = this.b;
        if (orVar != null) {
            orVar.g(context, i);
        }
    }

    @Override
    public void setTextClassifier(TextClassifier textClassifier) {
        gr grVar;
        if (Build.VERSION.SDK_INT < 28 && (grVar = this.c) != null) {
            grVar.b = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }
}
