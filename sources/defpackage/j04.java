package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class j04 extends ny3 {
    public final WeakReference a;

    public j04(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        k04.a((EditText) this.a.get(), 1);
    }
}
