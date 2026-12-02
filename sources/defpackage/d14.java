package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class d14 extends gz3 {
    public final WeakReference a;

    public d14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        e14.a((EditText) this.a.get(), 1);
    }
}
