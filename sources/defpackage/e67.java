package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class e67 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, w67 {
    public d67 a;
    public qd b;
    public kb6 c;

    @Override
    public final boolean C(d67 d67Var) {
        return false;
    }

    @Override
    public final void f(d67 d67Var, boolean z) {
        qd qdVar;
        if ((z || d67Var == this.a) && (qdVar = this.b) != null) {
            qdVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        d67 d67Var = this.a;
        kb6 kb6Var = this.c;
        jb6 jb6Var = kb6Var.f;
        if (jb6Var == null) {
            jb6Var = new jb6(kb6Var);
            kb6Var.f = jb6Var;
        }
        d67Var.q(jb6Var.getItem(i), null, 0);
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        this.c.f(this.a, true);
    }

    @Override
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        d67 d67Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                d67Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return d67Var.performShortcut(i, keyEvent, 0);
    }
}
