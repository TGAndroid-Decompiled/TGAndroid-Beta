package defpackage;

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;
public final class lh8 implements OnCompleteListener, wd, f23 {
    public final byte a;
    public final p b;

    public lh8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override
    public final void onComplete(Task task) {
        if (task.isSuccessful()) {
            FrameLayout frameLayout = this.b.S;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
                return;
            }
            return;
        }
        pj4.e("isReadyToPay failed", task.getException());
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 1:
                pVar.W0(pVar.V0[0]);
                return;
            case 2:
            default:
                pVar.R0(true);
                pVar.M0();
                return;
            case 3:
                pVar.O0(true);
                return;
        }
    }

    @Override
    public final void q0(c23 c23Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.E0 = c23Var;
                pVar.f[4].setText(c23Var.a);
                return;
            default:
                pVar.E0 = c23Var;
                pVar.f[4].setText(c23Var.a);
                pVar.F0 = c23Var.d;
                return;
        }
    }
}
