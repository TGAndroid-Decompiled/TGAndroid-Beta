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
public final class hq extends EditText implements d28, b6c {
    public final xy4 a;
    public final pr b;
    public final hr c;
    public final kzb d;
    public final a57 e;
    public gq f;

    public hq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968776);
        z5c.a(context);
        x3c.a(getContext(), this);
        xy4 xy4Var = new xy4(this);
        this.a = xy4Var;
        xy4Var.h(attributeSet, 2130968776);
        pr prVar = new pr(this);
        this.b = prVar;
        prVar.f(attributeSet, 2130968776);
        prVar.b();
        ?? obj = new Object();
        obj.a = this;
        this.c = obj;
        this.d = new Object();
        a57 a57Var = new a57(this);
        this.e = a57Var;
        a57Var.z(attributeSet, 2130968776);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = isFocusable();
            boolean isClickable = isClickable();
            boolean isLongClickable = isLongClickable();
            int inputType = getInputType();
            KeyListener x = a57Var.x(keyListener);
            if (x != keyListener) {
                super.setKeyListener(x);
                setRawInputType(inputType);
                setFocusable(isFocusable);
                setClickable(isClickable);
                setLongClickable(isLongClickable);
            }
        }
    }

    private gq getSuperCaller() {
        gq gqVar = this.f;
        if (gqVar == null) {
            gq gqVar2 = new gq(this);
            this.f = gqVar2;
            return gqVar2;
        }
        return gqVar;
    }

    @Override
    public final oy2 a(oy2 oy2Var) {
        this.d.getClass();
        return kzb.a(this, oy2Var);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        xy4 xy4Var = this.a;
        if (xy4Var != null) {
            xy4Var.b();
        }
        pr prVar = this.b;
        if (prVar != null) {
            prVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return xef.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        xy4 xy4Var = this.a;
        if (xy4Var != null) {
            return xy4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        xy4 xy4Var = this.a;
        if (xy4Var != null) {
            return xy4Var.g();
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
        hr hrVar;
        if (Build.VERSION.SDK_INT < 28 && (hrVar = this.c) != null) {
            TextClassifier textClassifier = hrVar.b;
            if (textClassifier == null) {
                return gr.a(hrVar.a);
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
        pr.h(editorInfo, onCreateInputConnection, this);
        m5e.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = cvc.g(this)) != null) {
            wx3.b(editorInfo, g);
            onCreateInputConnection = k4f.a(onCreateInputConnection, editorInfo, new c45(this, (byte) 13));
        }
        return this.e.D(onCreateInputConnection, editorInfo);
    }

    @Override
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && cvc.g(this) != null) {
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
                z = qq.a(dragEvent, this, activity);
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
        ky2 ky2Var;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && cvc.g(this) != null && (i == 16908322 || i == 16908337)) {
            ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager == null) {
                primaryClip = null;
            } else {
                primaryClip = clipboardManager.getPrimaryClip();
            }
            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                if (i3 >= 31) {
                    ky2Var = new jy2(primaryClip, 1);
                } else {
                    ly2 ly2Var = new ly2();
                    ly2Var.b = primaryClip;
                    ly2Var.c = (byte) 1;
                    ky2Var = ly2Var;
                }
                if (i == 16908322) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                ky2Var.d(i2);
                cvc.j(this, ky2Var.build());
            }
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        xy4 xy4Var = this.a;
        if (xy4Var != null) {
            xy4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        xy4 xy4Var = this.a;
        if (xy4Var != null) {
            xy4Var.j(i);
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
        super.setCustomSelectionActionModeCallback(xef.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.S(z);
    }

    @Override
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.x(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        xy4 xy4Var = this.a;
        if (xy4Var != null) {
            xy4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        xy4 xy4Var = this.a;
        if (xy4Var != null) {
            xy4Var.q(mode);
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

    @Override
    public void setTextClassifier(TextClassifier textClassifier) {
        hr hrVar;
        if (Build.VERSION.SDK_INT < 28 && (hrVar = this.c) != null) {
            hrVar.b = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }
}
