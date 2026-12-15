package defpackage;

import java.util.Map;
public final class h36 implements iz7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                jz7 jz7Var = (jz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                jz7 jz7Var2 = (jz7) obj2;
                jz7Var2.a(y59.f, entry.getKey());
                jz7Var2.a(y59.g, entry.getValue());
                return;
            default:
                jz7 jz7Var3 = (jz7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
