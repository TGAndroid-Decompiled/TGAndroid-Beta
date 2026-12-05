package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class p67 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, h77 {
    public o67 a;
    public rd b;
    public vb6 c;

    @Override
    public final boolean L(o67 o67Var) {
        return false;
    }

    @Override
    public final void f(o67 o67Var, boolean z) {
        rd rdVar;
        if ((z || o67Var == this.a) && (rdVar = this.b) != null) {
            rdVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        o67 o67Var = this.a;
        vb6 vb6Var = this.c;
        ub6 ub6Var = vb6Var.f;
        if (ub6Var == null) {
            ub6Var = new ub6(vb6Var);
            vb6Var.f = ub6Var;
        }
        o67Var.q(ub6Var.getItem(i), null, 0);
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
        o67 o67Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                o67Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return o67Var.performShortcut(i, keyEvent, 0);
    }
}
