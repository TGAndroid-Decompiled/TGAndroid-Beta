package defpackage;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;
public final class vk0 implements DialogInterface.OnClickListener {
    public final byte a = 1;
    public final Object b;

    public vk0(wk0 wk0Var) {
        this.b = new WeakReference(wk0Var);
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((wk0) weakReference.get()).e(true);
                    return;
                }
                return;
            default:
                ((am4) obj).D0.e(true);
                return;
        }
    }

    public vk0(am4 am4Var) {
        this.b = am4Var;
    }
}
