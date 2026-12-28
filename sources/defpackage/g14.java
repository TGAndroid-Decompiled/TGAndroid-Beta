package defpackage;

import android.text.Editable;
public final class g14 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile g14 b;
    public static Class c;

    @Override
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        if (cls != null) {
            return new lwa(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
