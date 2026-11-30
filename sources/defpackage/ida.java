package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
public final class ida implements lca {
    public final sda a;

    public ida(sda sdaVar) {
        sdaVar.getClass();
        this.a = sdaVar;
    }

    @Override
    public final Object e() {
        return new hda(this.a.a(null), null, null);
    }

    @Override
    public final void n(Object obj, ncc nccVar) {
        byte[] bytes = uy5.d.b(hda.Companion.serializer(), (hda) obj).getBytes(mk1.a);
        bytes.getClass();
        nccVar.a.write(bytes);
    }

    @Override
    public final Object p(FileInputStream fileInputStream) {
        try {
            uy5 uy5Var = uy5.d;
            String str = new String(ozd.b(fileInputStream), mk1.a);
            hof hofVar = uy5Var.b;
            return (hda) uy5Var.a(hda.Companion.serializer(), str);
        } catch (Exception e) {
            throw new IOException("Cannot parse session data", e);
        }
    }
}
