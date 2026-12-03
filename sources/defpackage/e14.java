package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class e14 extends hz3 {
    public final WeakReference a;

    public e14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        f14.a((EditText) this.a.get(), 1);
    }
}
