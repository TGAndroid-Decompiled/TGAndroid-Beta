package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class cf7 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, uf7 {
    public bf7 a;
    public ff b;
    public qk6 c;

    @Override
    public final boolean P(bf7 bf7Var) {
        return false;
    }

    @Override
    public final void f(bf7 bf7Var, boolean z) {
        ff ffVar;
        if ((z || bf7Var == this.a) && (ffVar = this.b) != null) {
            ffVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        bf7 bf7Var = this.a;
        qk6 qk6Var = this.c;
        pk6 pk6Var = qk6Var.f;
        if (pk6Var == null) {
            pk6Var = new pk6(qk6Var);
            qk6Var.f = pk6Var;
        }
        bf7Var.q(pk6Var.getItem(i), null, 0);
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
        bf7 bf7Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                bf7Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return bf7Var.performShortcut(i, keyEvent, 0);
    }
}
