package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class v67 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, n77 {
    public u67 a;
    public xd b;
    public ac6 c;

    @Override
    public final boolean I0(u67 u67Var) {
        return false;
    }

    @Override
    public final void e(u67 u67Var, boolean z) {
        xd xdVar;
        if ((z || u67Var == this.a) && (xdVar = this.b) != null) {
            xdVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        u67 u67Var = this.a;
        ac6 ac6Var = this.c;
        zb6 zb6Var = ac6Var.f;
        if (zb6Var == null) {
            zb6Var = new zb6(ac6Var);
            ac6Var.f = zb6Var;
        }
        u67Var.q(zb6Var.getItem(i), null, 0);
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        this.c.e(this.a, true);
    }

    @Override
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        u67 u67Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                u67Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return u67Var.performShortcut(i, keyEvent, 0);
    }
}
