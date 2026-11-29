package defpackage;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;
public final class lk0 implements DialogInterface.OnClickListener {
    public final byte a = 1;
    public final Object b;

    public lk0(mk0 mk0Var) {
        this.b = new WeakReference(mk0Var);
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((mk0) weakReference.get()).e(true);
                    return;
                }
                return;
            default:
                ((gj4) obj).D0.e(true);
                return;
        }
    }

    public lk0(gj4 gj4Var) {
        this.b = gj4Var;
    }
}
