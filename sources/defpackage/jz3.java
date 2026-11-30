package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class jz3 extends mx3 {
    public final WeakReference a;

    public jz3(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        kz3.a((EditText) this.a.get(), 1);
    }
}
