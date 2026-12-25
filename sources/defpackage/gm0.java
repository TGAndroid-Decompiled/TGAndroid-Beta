package defpackage;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;
public final class gm0 implements DialogInterface.OnClickListener {
    public final byte a = 0;
    public final Object b;

    public gm0(hm0 hm0Var) {
        this.b = new WeakReference(hm0Var);
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((hm0) weakReference.get()).e(true);
                    return;
                }
                return;
            default:
                ((wq4) obj).G0.e(true);
                return;
        }
    }

    public gm0(wq4 wq4Var) {
        this.b = wq4Var;
    }
}
