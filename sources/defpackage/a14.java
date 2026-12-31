package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class a14 extends jz3 {
    public final WeakReference a;

    public a14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        b14.a((EditText) this.a.get(), 1);
    }
}
