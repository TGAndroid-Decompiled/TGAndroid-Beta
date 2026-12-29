package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class u24 extends a14 {
    public final WeakReference a;

    public u24(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        v24.a((EditText) this.a.get(), 1);
    }
}
