package defpackage;

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;
public final class k88 implements OnCompleteListener, nd, g03 {
    public final byte a;
    public final p b;

    public k88(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override
    public final void F(d03 d03Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = d03Var;
                pVar.f[4].setText(d03Var.a);
                return;
            default:
                pVar.B0 = d03Var;
                pVar.f[4].setText(d03Var.a);
                pVar.C0 = d03Var.d;
                return;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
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
        ef4.e("isReadyToPay failed", task.getException());
    }
}
