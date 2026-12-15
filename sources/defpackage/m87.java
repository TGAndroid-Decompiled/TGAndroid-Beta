package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class m87 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, e97 {
    public l87 a;
    public ee b;
    public de6 c;

    @Override
    public final boolean I(l87 l87Var) {
        return false;
    }

    @Override
    public final void e(l87 l87Var, boolean z) {
        ee eeVar;
        if ((z || l87Var == this.a) && (eeVar = this.b) != null) {
            eeVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        l87 l87Var = this.a;
        de6 de6Var = this.c;
        ce6 ce6Var = de6Var.f;
        if (ce6Var == null) {
            ce6Var = new ce6(de6Var);
            de6Var.f = ce6Var;
        }
        l87Var.q(ce6Var.getItem(i), null, 0);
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
        l87 l87Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                l87Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return l87Var.performShortcut(i, keyEvent, 0);
    }
}
