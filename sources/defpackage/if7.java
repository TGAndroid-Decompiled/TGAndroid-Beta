package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
public final class if7 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, ag7 {
    public hf7 a;
    public ef b;
    public mk6 c;

    @Override
    public final boolean C0(hf7 hf7Var) {
        return false;
    }

    @Override
    public final void e(hf7 hf7Var, boolean z) {
        ef efVar;
        if ((z || hf7Var == this.a) && (efVar = this.b) != null) {
            efVar.dismiss();
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        hf7 hf7Var = this.a;
        mk6 mk6Var = this.c;
        lk6 lk6Var = mk6Var.f;
        if (lk6Var == null) {
            lk6Var = new lk6(mk6Var);
            mk6Var.f = lk6Var;
        }
        hf7Var.q(lk6Var.getItem(i), null, 0);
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
        hf7 hf7Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                hf7Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return hf7Var.performShortcut(i, keyEvent, 0);
    }
}
