package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class a24 extends f04 {
    public final WeakReference a;

    public a24(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        b24.a((EditText) this.a.get(), 1);
    }
}
