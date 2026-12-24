package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class rf7 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, jg7 {
    public qf7 a;
    public ff b;
    public sk6 c;

    @Override
    public final boolean P(qf7 qf7Var) {
        return false;
    }

    @Override
    public final void f(qf7 qf7Var, boolean z) {
        ff ffVar;
        if ((z || qf7Var == this.a) && (ffVar = this.b) != null) {
            ffVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        qf7 qf7Var = this.a;
        sk6 sk6Var = this.c;
        rk6 rk6Var = sk6Var.f;
        if (rk6Var == null) {
            rk6Var = new rk6(sk6Var);
            sk6Var.f = rk6Var;
        }
        qf7Var.q(rk6Var.getItem(i), null, 0);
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
        qf7 qf7Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                qf7Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return qf7Var.performShortcut(i, keyEvent, 0);
    }
}
