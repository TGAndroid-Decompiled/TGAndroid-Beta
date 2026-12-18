package defpackage;

import java.util.Map;
public final class l86 implements j58 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                k58 k58Var = (k58) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                k58 k58Var2 = (k58) obj2;
                k58Var2.a(qc9.f, entry.getKey());
                k58Var2.a(qc9.g, entry.getValue());
                return;
            default:
                k58 k58Var3 = (k58) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
