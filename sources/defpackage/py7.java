package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class py7 implements k8, nfc {
    public final mz7 a;

    public py7(mz7 mz7Var) {
        this.a = mz7Var;
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        mz7 mz7Var = this.a;
        mz7Var.f2 = true;
        dz7 k0 = mz7Var.k0(obj, document);
        if (bool.booleanValue()) {
            k0.setScale(1.5f);
        }
        mz7Var.a0(k0);
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        mz7 mz7Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (mz7Var = this.a).x1) != null && m8Var.isShowing()) {
            mz7Var.x1.d(true);
        }
    }
}
