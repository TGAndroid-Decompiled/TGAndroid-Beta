package defpackage;

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;
public final class m98 implements OnCompleteListener, ud, n03 {
    public final byte a;
    public final p b;

    public m98(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override
    public final void D(k03 k03Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = k03Var;
                pVar.f[4].setText(k03Var.a);
                return;
            default:
                pVar.B0 = k03Var;
                pVar.f[4].setText(k03Var.a);
                pVar.C0 = k03Var.d;
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        if (task.isSuccessful()) {
            FrameLayout frameLayout = this.b.P;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
                return;
            }
            return;
        }
        lf4.e("isReadyToPay failed", task.getException());
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 1:
                pVar.P0(pVar.S0[0]);
                return;
            case 2:
            default:
                pVar.K0(true);
                pVar.F0();
                return;
            case 3:
                pVar.H0(true);
                return;
        }
    }
}
