package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class n77 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, f87 {
    public m77 a;
    public de b;
    public ed6 c;

    @Override
    public final boolean K(m77 m77Var) {
        return false;
    }

    @Override
    public final void e(m77 m77Var, boolean z) {
        de deVar;
        if ((z || m77Var == this.a) && (deVar = this.b) != null) {
            deVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        m77 m77Var = this.a;
        ed6 ed6Var = this.c;
        dd6 dd6Var = ed6Var.f;
        if (dd6Var == null) {
            dd6Var = new dd6(ed6Var);
            ed6Var.f = dd6Var;
        }
        m77Var.q(dd6Var.getItem(i), null, 0);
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
        m77 m77Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                m77Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return m77Var.performShortcut(i, keyEvent, 0);
    }
}
