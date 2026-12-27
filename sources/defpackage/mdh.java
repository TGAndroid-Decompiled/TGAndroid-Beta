package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class mdh implements ich {
    public final ff6 a;
    public final dch b;

    public mdh(Context context, dch dchVar) {
        this.b = dchVar;
        n81 n81Var = n81.e;
        s9e.b(context);
        q9e c = s9e.a().c(n81Var);
        if (n81.d.contains(new la4("json"))) {
            new ff6(new dah(c, (byte) 2));
        }
        this.a = new ff6(new dah(c, (byte) 3));
    }

    @Override
    public final void a(l8b l8bVar) {
        akf akfVar;
        t68 t68Var;
        dch dchVar = this.b;
        dchVar.getClass();
        r9e r9eVar = (r9e) this.a.get();
        dchVar.getClass();
        wph wphVar = wph.n;
        nof nofVar = (nof) l8bVar.b;
        ((j4h) l8bVar.c).h = false;
        j4h j4hVar = (j4h) l8bVar.c;
        j4hVar.f = Boolean.FALSE;
        nofVar.b = new j8h(j4hVar);
        try {
            ceh.I1();
            zxg zxgVar = new zxg(nofVar);
            l8b l8bVar2 = new l8b((byte) 16);
            wphVar.f(l8bVar2);
            HashMap hashMap = new HashMap((HashMap) l8bVar2.b);
            HashMap hashMap2 = new HashMap((HashMap) l8bVar2.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                akfVar = new akf(byteArrayOutputStream, hashMap, hashMap2);
                t68Var = (t68) hashMap.get(zxg.class);
            } catch (IOException unused) {
            }
            if (t68Var != null) {
                t68Var.a(zxgVar, akfVar);
                r9eVar.a(new hc0(null, byteArrayOutputStream.toByteArray(), q39.b, null), new zwd((byte) 8));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(zxg.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
