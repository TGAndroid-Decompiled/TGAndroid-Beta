package defpackage;

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;
public final class ua8 implements OnCompleteListener, vd, a13 {
    public final byte a;
    public final p b;

    public ua8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override
    public final void m(x03 x03Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = x03Var;
                pVar.f[4].setText(x03Var.a);
                return;
            default:
                pVar.B0 = x03Var;
                pVar.f[4].setText(x03Var.a);
                pVar.C0 = x03Var.d;
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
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
        cg4.e("isReadyToPay failed", task.getException());
    }
}
