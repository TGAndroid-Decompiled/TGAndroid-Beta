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
public final class tq extends EditText implements v08, foe {
    public final sz4 a;
    public final bs b;
    public final tr c;
    public final whe d;
    public final fj2 e;
    public sq f;

    public tq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968776);
        doe.a(context);
        dme.a(getContext(), this);
        sz4 sz4Var = new sz4(this);
        this.a = sz4Var;
        sz4Var.h(attributeSet, 2130968776);
        bs bsVar = new bs(this);
        this.b = bsVar;
        bsVar.f(attributeSet, 2130968776);
        bsVar.b();
        ?? obj = new Object();
        obj.a = this;
        this.c = obj;
        this.d = new Object();
        fj2 fj2Var = new fj2(this);
        this.e = fj2Var;
        fj2Var.V(attributeSet, 2130968776);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = isFocusable();
            boolean isClickable = isClickable();
            boolean isLongClickable = isLongClickable();
            int inputType = getInputType();
            KeyListener O = fj2Var.O(keyListener);
            if (O != keyListener) {
                super.setKeyListener(O);
                setRawInputType(inputType);
                setFocusable(isFocusable);
                setClickable(isClickable);
                setLongClickable(isLongClickable);
            }
        }
    }

    private sq getSuperCaller() {
        sq sqVar = this.f;
        if (sqVar == null) {
            sq sqVar2 = new sq(this);
            this.f = sqVar2;
            return sqVar2;
        }
        return sqVar;
    }

    @Override
    public final xx2 a(xx2 xx2Var) {
        this.d.getClass();
        return whe.a(this, xx2Var);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.b();
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    @Override
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return f0i.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            return sz4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            return sz4Var.g();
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
        tr trVar;
        if (Build.VERSION.SDK_INT < 28 && (trVar = this.c) != null) {
            TextClassifier textClassifier = trVar.b;
            if (textClassifier == null) {
                return sr.a(trVar.a);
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
        bs.h(editorInfo, onCreateInputConnection, this);
        cpg.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = fef.g(this)) != null) {
            oy3.b(editorInfo, g);
            onCreateInputConnection = koh.a(onCreateInputConnection, editorInfo, new s15(this, (byte) 17));
        }
        return this.e.Y(onCreateInputConnection, editorInfo);
    }

    @Override
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && fef.g(this) != null) {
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
                z = cr.a(dragEvent, this, activity);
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
        tx2 tx2Var;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && fef.g(this) != null && (i == 16908322 || i == 16908337)) {
            ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager == null) {
                primaryClip = null;
            } else {
                primaryClip = clipboardManager.getPrimaryClip();
            }
            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                if (i3 >= 31) {
                    tx2Var = new sx2(primaryClip, 1);
                } else {
                    ux2 ux2Var = new ux2();
                    ux2Var.b = primaryClip;
                    ux2Var.c = (byte) 1;
                    tx2Var = ux2Var;
                }
                if (i == 16908322) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                tx2Var.d(i2);
                fef.j(this, tx2Var.build());
            }
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.i();
        }
    }

    @Override
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.j(i);
        }
    }

    @Override
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    @Override
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    @Override
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(f0i.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.k0(z);
    }

    @Override
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.O(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        sz4 sz4Var = this.a;
        if (sz4Var != null) {
            sz4Var.q(mode);
        }
    }

    @Override
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        bs bsVar = this.b;
        bsVar.l(colorStateList);
        bsVar.b();
    }

    @Override
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        bs bsVar = this.b;
        bsVar.m(mode);
        bsVar.b();
    }

    @Override
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.g(context, i);
        }
    }

    @Override
    public void setTextClassifier(TextClassifier textClassifier) {
        tr trVar;
        if (Build.VERSION.SDK_INT < 28 && (trVar = this.c) != null) {
            trVar.b = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }
}
