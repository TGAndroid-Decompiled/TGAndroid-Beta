package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class e47 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, w47 {
    public d47 a;
    public je b;
    public k96 c;

    @Override
    public final void f(d47 d47Var, boolean z) {
        je jeVar;
        if ((z || d47Var == this.a) && (jeVar = this.b) != null) {
            jeVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        d47 d47Var = this.a;
        k96 k96Var = this.c;
        j96 j96Var = k96Var.f;
        if (j96Var == null) {
            j96Var = new j96(k96Var);
            k96Var.f = j96Var;
        }
        d47Var.q(j96Var.getItem(i), null, 0);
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
        d47 d47Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                d47Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return d47Var.performShortcut(i, keyEvent, 0);
    }

    @Override
    public final boolean x0(d47 d47Var) {
        return false;
    }
}
