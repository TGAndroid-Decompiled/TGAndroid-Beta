package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class k57 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, c67 {
    public j57 a;
    public id b;
    public qa6 c;

    @Override
    public final boolean L(j57 j57Var) {
        return false;
    }

    @Override
    public final void f(j57 j57Var, boolean z) {
        id idVar;
        if ((z || j57Var == this.a) && (idVar = this.b) != null) {
            idVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        j57 j57Var = this.a;
        qa6 qa6Var = this.c;
        pa6 pa6Var = qa6Var.f;
        if (pa6Var == null) {
            pa6Var = new pa6(qa6Var);
            qa6Var.f = pa6Var;
        }
        j57Var.q(pa6Var.getItem(i), null, 0);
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
        j57 j57Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                j57Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return j57Var.performShortcut(i, keyEvent, 0);
    }
}
