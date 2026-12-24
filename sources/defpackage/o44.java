package defpackage;

import android.text.Editable;
public final class o44 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile o44 b;
    public static Class c;

    @Override
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        if (cls != null) {
            return new u7b(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
