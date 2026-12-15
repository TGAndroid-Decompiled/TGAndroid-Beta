package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class b24 extends f04 {
    public final WeakReference a;

    public b24(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        c24.a((EditText) this.a.get(), 1);
    }
}
