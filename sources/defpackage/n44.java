package defpackage;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
public final class n44 implements KeyListener {
    public final KeyListener a;

    public n44(KeyListener keyListener) {
        this.a = keyListener;
    }

    @Override
    public final void clearMetaKeyState(View view, Editable editable, int i) {
        this.a.clearMetaKeyState(view, editable, i);
    }

    @Override
    public final int getInputType() {
        return this.a.getInputType();
    }

    @Override
    public final boolean onKeyDown(View view, Editable editable, int i, KeyEvent keyEvent) {
        boolean e;
        if (i != 67) {
            if (i != 112) {
                e = false;
            } else {
                e = sa7.e(editable, keyEvent, true);
            }
        } else {
            e = sa7.e(editable, keyEvent, false);
        }
        if (e) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            return true;
        } else if (this.a.onKeyDown(view, editable, i, keyEvent)) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.a.onKeyOther(view, editable, keyEvent);
    }

    @Override
    public final boolean onKeyUp(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.a.onKeyUp(view, editable, i, keyEvent);
    }
}
