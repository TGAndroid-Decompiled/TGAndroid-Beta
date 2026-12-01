package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class i04 extends my3 {
    public final WeakReference a;

    public i04(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        j04.a((EditText) this.a.get(), 1);
    }
}
