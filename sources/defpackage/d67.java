package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class d67 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, v67 {
    public c67 a;
    public qd b;
    public jb6 c;

    @Override
    public final boolean C(c67 c67Var) {
        return false;
    }

    @Override
    public final void f(c67 c67Var, boolean z) {
        qd qdVar;
        if ((z || c67Var == this.a) && (qdVar = this.b) != null) {
            qdVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        c67 c67Var = this.a;
        jb6 jb6Var = this.c;
        ib6 ib6Var = jb6Var.f;
        if (ib6Var == null) {
            ib6Var = new ib6(jb6Var);
            jb6Var.f = ib6Var;
        }
        c67Var.q(ib6Var.getItem(i), null, 0);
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
        c67 c67Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                c67Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return c67Var.performShortcut(i, keyEvent, 0);
    }
}
