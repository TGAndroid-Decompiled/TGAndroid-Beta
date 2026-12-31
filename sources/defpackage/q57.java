package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class q57 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, i67 {
    public p57 a;
    public cf b;
    public xa6 c;

    @Override
    public final void d(p57 p57Var, boolean z) {
        cf cfVar;
        if ((z || p57Var == this.a) && (cfVar = this.b) != null) {
            cfVar.dismiss();
        }
    }

    @Override
    public final boolean l0(p57 p57Var) {
        return false;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        p57 p57Var = this.a;
        xa6 xa6Var = this.c;
        wa6 wa6Var = xa6Var.f;
        if (wa6Var == null) {
            wa6Var = new wa6(xa6Var);
            xa6Var.f = wa6Var;
        }
        p57Var.q(wa6Var.getItem(i), null, 0);
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        this.c.d(this.a, true);
    }

    @Override
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        p57 p57Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                p57Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return p57Var.performShortcut(i, keyEvent, 0);
    }
}
