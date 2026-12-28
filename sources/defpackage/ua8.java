package defpackage;

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.m;
public final class ua8 implements OnCompleteListener, re, e03 {
    public final byte a;
    public final m b;

    public ua8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override
    public final void B0(b03 b03Var) {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 2:
                mVar.E0 = b03Var;
                mVar.f[4].setText(b03Var.a);
                return;
            default:
                mVar.E0 = b03Var;
                mVar.f[4].setText(b03Var.a);
                mVar.F0 = b03Var.d;
                return;
        }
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
        tg4.e("isReadyToPay failed", task.getException());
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
}
