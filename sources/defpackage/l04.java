package defpackage;

import android.text.Editable;
public final class l04 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile l04 b;
    public static Class c;

    @Override
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        if (cls != null) {
            return new zxa(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
