package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class o7i implements j6i {
    public final h96 a;
    public final e6i b;

    public o7i(Context context, e6i e6iVar) {
        this.b = e6iVar;
        k71 k71Var = k71.e;
        h4f.b(context);
        f4f c = h4f.a().c(k71Var);
        if (k71.d.contains(new w64("json"))) {
            new h96(new e4i(c, (byte) 2));
        }
        this.a = new h96(new e4i(c, (byte) 3));
    }

    @Override
    public final void a(ul9 ul9Var) {
        beg begVar;
        s08 s08Var;
        e6i e6iVar = this.b;
        e6iVar.getClass();
        g4f g4fVar = (g4f) this.a.get();
        e6iVar.getClass();
        yji yjiVar = yji.n;
        sbg sbgVar = (sbg) ul9Var.b;
        ((odf) ul9Var.c).i = false;
        odf odfVar = (odf) ul9Var.c;
        odfVar.g = Boolean.FALSE;
        sbgVar.b = new k2i(odfVar);
        try {
            d8i.k();
            ash ashVar = new ash(sbgVar);
            b79 b79Var = new b79();
            yjiVar.y(b79Var);
            HashMap hashMap = new HashMap(b79Var.a);
            HashMap hashMap2 = new HashMap(b79Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                begVar = new beg(byteArrayOutputStream, hashMap, hashMap2);
                s08Var = (s08) hashMap.get(ash.class);
            } catch (IOException unused) {
            }
            if (s08Var != null) {
                s08Var.a(ashVar, begVar);
                g4fVar.a(new rb0(null, byteArrayOutputStream.toByteArray(), ww8.b, null), new cze((byte) 10));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(ash.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
