package defpackage;

import java.util.Map;
public final class e06 implements lw7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                mw7 mw7Var = (mw7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                mw7 mw7Var2 = (mw7) obj2;
                mw7Var2.a(s19.f, entry.getKey());
                mw7Var2.a(s19.g, entry.getValue());
                return;
            default:
                mw7 mw7Var3 = (mw7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
