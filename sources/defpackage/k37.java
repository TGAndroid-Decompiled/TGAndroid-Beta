package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class k37 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, c47 {
    public j37 a;
    public id b;
    public p86 c;

    @Override
    public final void f(j37 j37Var, boolean z) {
        id idVar;
        if ((z || j37Var == this.a) && (idVar = this.b) != null) {
            idVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        j37 j37Var = this.a;
        p86 p86Var = this.c;
        o86 o86Var = p86Var.f;
        if (o86Var == null) {
            o86Var = new o86(p86Var);
            p86Var.f = o86Var;
        }
        j37Var.q(o86Var.getItem(i), null, 0);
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
        j37 j37Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                j37Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return j37Var.performShortcut(i, keyEvent, 0);
    }

    @Override
    public final boolean z0(j37 j37Var) {
        return false;
    }
}
