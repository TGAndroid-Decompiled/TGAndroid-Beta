package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class o87 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, g97 {
    public n87 a;
    public ee b;
    public fe6 c;

    @Override
    public final boolean I(n87 n87Var) {
        return false;
    }

    @Override
    public final void e(n87 n87Var, boolean z) {
        ee eeVar;
        if ((z || n87Var == this.a) && (eeVar = this.b) != null) {
            eeVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        n87 n87Var = this.a;
        fe6 fe6Var = this.c;
        ee6 ee6Var = fe6Var.f;
        if (ee6Var == null) {
            ee6Var = new ee6(fe6Var);
            fe6Var.f = ee6Var;
        }
        n87Var.q(ee6Var.getItem(i), null, 0);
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
        n87 n87Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                n87Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return n87Var.performShortcut(i, keyEvent, 0);
    }
}
