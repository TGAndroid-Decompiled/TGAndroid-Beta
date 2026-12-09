package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class n14 extends qz3 {
    public final WeakReference a;

    public n14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        o14.a((EditText) this.a.get(), 1);
    }
}
