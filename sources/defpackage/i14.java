package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class i14 extends mz3 {
    public final WeakReference a;

    public i14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        j14.a((EditText) this.a.get(), 1);
    }
}
