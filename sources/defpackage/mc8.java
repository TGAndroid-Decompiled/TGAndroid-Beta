package defpackage;

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.m;
public final class mc8 implements OnCompleteListener, re, g03 {
    public final byte a;
    public final m b;

    public mc8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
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
        ug4.e("isReadyToPay failed", task.getException());
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 1:
                mVar.W0(mVar.V0[0]);
                return;
            case 2:
            default:
                mVar.R0(true);
                mVar.M0();
                return;
            case 3:
                mVar.O0(true);
                return;
        }
    }

    @Override
    public final void z0(d03 d03Var) {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 2:
                mVar.E0 = d03Var;
                mVar.f[4].setText(d03Var.a);
                return;
            default:
                mVar.E0 = d03Var;
                mVar.f[4].setText(d03Var.a);
                mVar.F0 = d03Var.d;
                return;
        }
    }
}
