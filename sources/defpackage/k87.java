package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class k87 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, c97 {
    public j87 a;
    public af b;
    public he6 c;

    @Override
    public final boolean A0(j87 j87Var) {
        return false;
    }

    @Override
    public final void e(j87 j87Var, boolean z) {
        af afVar;
        if ((z || j87Var == this.a) && (afVar = this.b) != null) {
            afVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        j87 j87Var = this.a;
        he6 he6Var = this.c;
        ge6 ge6Var = he6Var.f;
        if (ge6Var == null) {
            ge6Var = new ge6(he6Var);
            he6Var.f = ge6Var;
        }
        j87Var.q(ge6Var.getItem(i), null, 0);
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
        j87 j87Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                j87Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return j87Var.performShortcut(i, keyEvent, 0);
    }
}
