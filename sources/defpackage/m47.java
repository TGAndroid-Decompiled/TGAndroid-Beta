package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class m47 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, e57 {
    public l47 a;
    public jd b;
    public s96 c;

    @Override
    public final void f(l47 l47Var, boolean z) {
        jd jdVar;
        if ((z || l47Var == this.a) && (jdVar = this.b) != null) {
            jdVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        l47 l47Var = this.a;
        s96 s96Var = this.c;
        r96 r96Var = s96Var.f;
        if (r96Var == null) {
            r96Var = new r96(s96Var);
            s96Var.f = r96Var;
        }
        l47Var.q(r96Var.getItem(i), null, 0);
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
        l47 l47Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                l47Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return l47Var.performShortcut(i, keyEvent, 0);
    }

    @Override
    public final boolean x0(l47 l47Var) {
        return false;
    }
}
