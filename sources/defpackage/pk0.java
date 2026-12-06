package defpackage;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;
public final class pk0 implements DialogInterface.OnClickListener {
    public final byte a = 1;
    public final Object b;

    public pk0(qk0 qk0Var) {
        this.b = new WeakReference(qk0Var);
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((qk0) weakReference.get()).e(true);
                    return;
                }
                return;
            default:
                ((gl4) obj).D0.e(true);
                return;
        }
    }

    public pk0(gl4 gl4Var) {
        this.b = gl4Var;
    }
}
