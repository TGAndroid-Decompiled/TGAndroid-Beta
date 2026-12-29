package defpackage;

import android.text.Editable;
public final class h14 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile h14 b;
    public static Class c;

    @Override
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        if (cls != null) {
            return new gya(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
