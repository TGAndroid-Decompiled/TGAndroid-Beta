package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class d64 extends h44 {
    public final WeakReference a;

    public d64(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        e64.a((EditText) this.a.get(), 1);
    }
}
