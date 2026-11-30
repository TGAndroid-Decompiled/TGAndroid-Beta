package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class mz3 extends px3 {
    public final WeakReference a;

    public mz3(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        nz3.a((EditText) this.a.get(), 1);
    }
}
