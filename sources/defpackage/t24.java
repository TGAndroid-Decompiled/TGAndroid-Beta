package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class t24 extends z04 {
    public final WeakReference a;

    public t24(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        u24.a((EditText) this.a.get(), 1);
    }
}
