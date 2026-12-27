package defpackage;

import android.text.Editable;
public final class j44 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile j44 b;
    public static Class c;

    @Override
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        if (cls != null) {
            return new n7b(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
