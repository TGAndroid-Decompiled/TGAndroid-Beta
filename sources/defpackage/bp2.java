package defpackage;

import android.text.Spannable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
public final class bp2 {
    public final WeakReference a;
    public final HashMap b = new HashMap();

    public bp2(Spannable spannable) {
        this.a = new WeakReference(spannable);
    }
}
