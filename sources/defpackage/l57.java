package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class l57 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, d67 {
    public k57 a;
    public id b;
    public qa6 c;

    @Override
    public final boolean L(k57 k57Var) {
        return false;
    }

    @Override
    public final void f(k57 k57Var, boolean z) {
        id idVar;
        if ((z || k57Var == this.a) && (idVar = this.b) != null) {
            idVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        k57 k57Var = this.a;
        qa6 qa6Var = this.c;
        pa6 pa6Var = qa6Var.f;
        if (pa6Var == null) {
            pa6Var = new pa6(qa6Var);
            qa6Var.f = pa6Var;
        }
        k57Var.q(pa6Var.getItem(i), null, 0);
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
        k57 k57Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                k57Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return k57Var.performShortcut(i, keyEvent, 0);
    }
}
