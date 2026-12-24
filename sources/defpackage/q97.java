package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class q97 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, ia7 {
    public p97 a;
    public ee b;
    public re6 c;

    @Override
    public final void g(p97 p97Var, boolean z) {
        ee eeVar;
        if ((z || p97Var == this.a) && (eeVar = this.b) != null) {
            eeVar.dismiss();
        }
    }

    @Override
    public final boolean g0(p97 p97Var) {
        return false;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        p97 p97Var = this.a;
        re6 re6Var = this.c;
        qe6 qe6Var = re6Var.f;
        if (qe6Var == null) {
            qe6Var = new qe6(re6Var);
            re6Var.f = qe6Var;
        }
        p97Var.q(qe6Var.getItem(i), null, 0);
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        this.c.g(this.a, true);
    }

    @Override
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        p97 p97Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                p97Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return p97Var.performShortcut(i, keyEvent, 0);
    }
}
