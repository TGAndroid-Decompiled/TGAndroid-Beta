package defpackage;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;
public final class jk0 implements DialogInterface.OnClickListener {
    public final byte a = 0;
    public final Object b;

    public jk0(kk0 kk0Var) {
        this.b = new WeakReference(kk0Var);
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((kk0) weakReference.get()).e(true);
                    return;
                }
                return;
            default:
                ((tk4) obj).D0.e(true);
                return;
        }
    }

    public jk0(tk4 tk4Var) {
        this.b = tk4Var;
    }
}
