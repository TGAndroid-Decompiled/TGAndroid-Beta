package defpackage;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;
public final class gl0 implements DialogInterface.OnClickListener {
    public final byte a = 0;
    public final Object b;

    public gl0(hl0 hl0Var) {
        this.b = new WeakReference(hl0Var);
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((hl0) weakReference.get()).e(true);
                    return;
                }
                return;
            default:
                ((sp4) obj).G0.e(true);
                return;
        }
    }

    public gl0(sp4 sp4Var) {
        this.b = sp4Var;
    }
}
