package defpackage;

import android.text.Editable;
public final class oz3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile oz3 b;
    public static Class c;

    @Override
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        if (cls != null) {
            return new bua(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
