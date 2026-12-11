package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class l14 extends oz3 {
    public final WeakReference a;

    public l14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        m14.a((EditText) this.a.get(), 1);
    }
}
