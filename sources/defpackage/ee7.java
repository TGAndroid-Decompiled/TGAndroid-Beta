package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class ee7 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, we7 {
    public de7 a;
    public fe b;
    public jj6 c;

    @Override
    public final boolean P(de7 de7Var) {
        return false;
    }

    @Override
    public final void f(de7 de7Var, boolean z) {
        fe feVar;
        if ((z || de7Var == this.a) && (feVar = this.b) != null) {
            feVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        de7 de7Var = this.a;
        jj6 jj6Var = this.c;
        ij6 ij6Var = jj6Var.f;
        if (ij6Var == null) {
            ij6Var = new ij6(jj6Var);
            jj6Var.f = ij6Var;
        }
        de7Var.q(ij6Var.getItem(i), null, 0);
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
        de7 de7Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                de7Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return de7Var.performShortcut(i, keyEvent, 0);
    }
}
