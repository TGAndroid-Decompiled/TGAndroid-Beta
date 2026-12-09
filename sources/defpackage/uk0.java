package defpackage;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;
public final class uk0 implements DialogInterface.OnClickListener {
    public final byte a = 1;
    public final Object b;

    public uk0(vk0 vk0Var) {
        this.b = new WeakReference(vk0Var);
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((vk0) weakReference.get()).e(true);
                    return;
                }
                return;
            default:
                ((kl4) obj).D0.e(true);
                return;
        }
    }

    public uk0(kl4 kl4Var) {
        this.b = kl4Var;
    }
}
