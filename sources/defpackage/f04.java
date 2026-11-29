package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class f04 extends jy3 {
    public final WeakReference a;

    public f04(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        g04.a((EditText) this.a.get(), 1);
    }
}
