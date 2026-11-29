package defpackage;

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;
public final class j48 implements OnCompleteListener, fe, pz2 {
    public final byte a;
    public final p b;

    public j48(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override
    public final void E(mz2 mz2Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = mz2Var;
                pVar.f[4].setText(mz2Var.a);
                return;
            default:
                pVar.B0 = mz2Var;
                pVar.f[4].setText(mz2Var.a);
                pVar.C0 = mz2Var.d;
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
        fd4.e("isReadyToPay failed", task.getException());
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 1:
                pVar.O0(pVar.S0[0]);
                return;
            case 2:
            default:
                pVar.J0(true);
                pVar.E0();
                return;
            case 3:
                pVar.G0(true);
                return;
        }
    }
}
