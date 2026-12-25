package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class b64 extends f44 {
    public final WeakReference a;

    public b64(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        c64.a((EditText) this.a.get(), 1);
    }
}
