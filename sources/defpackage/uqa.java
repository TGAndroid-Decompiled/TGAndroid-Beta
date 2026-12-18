package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class uqa implements spa {
    public final era a;

    public uqa(era eraVar) {
        eraVar.getClass();
        this.a = eraVar;
    }

    @Override
    public final Object c() {
        return new tqa(this.a.a(null), null, null);
    }

    @Override
    public final void e(Object obj, mrc mrcVar) {
        byte[] bytes = j86.d.b(tqa.Companion.serializer(), (tqa) obj).getBytes(sm1.a);
        bytes.getClass();
        mrcVar.a.write(bytes);
    }

    @Override
    public final Object f(FileInputStream fileInputStream) {
        try {
            j86 j86Var = j86.d;
            String str = new String(wge.b(fileInputStream), sm1.a);
            e4g e4gVar = j86Var.b;
            return (tqa) j86Var.a(tqa.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
