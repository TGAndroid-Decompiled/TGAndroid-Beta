package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class f67 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, x67 {
    public e67 a;
    public rd b;
    public lb6 c;

    @Override
    public final boolean C(e67 e67Var) {
        return false;
    }

    @Override
    public final void f(e67 e67Var, boolean z) {
        rd rdVar;
        if ((z || e67Var == this.a) && (rdVar = this.b) != null) {
            rdVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        e67 e67Var = this.a;
        lb6 lb6Var = this.c;
        kb6 kb6Var = lb6Var.f;
        if (kb6Var == null) {
            kb6Var = new kb6(lb6Var);
            lb6Var.f = kb6Var;
        }
        e67Var.q(kb6Var.getItem(i), null, 0);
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
        e67 e67Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                e67Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return e67Var.performShortcut(i, keyEvent, 0);
    }
}
