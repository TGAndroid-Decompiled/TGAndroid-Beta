package defpackage;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;
public final class dm0 implements DialogInterface.OnClickListener {
    public final byte a = 0;
    public final Object b;

    public dm0(em0 em0Var) {
        this.b = new WeakReference(em0Var);
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((em0) weakReference.get()).e(true);
                    return;
                }
                return;
            default:
                ((pq4) obj).G0.e(true);
                return;
        }
    }

    public dm0(pq4 pq4Var) {
        this.b = pq4Var;
    }
}
