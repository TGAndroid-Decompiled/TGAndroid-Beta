package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class hff implements def {
    public final z76 a;
    public final ydf b;

    public hff(Context context, ydf ydfVar) {
        this.b = ydfVar;
        z61 z61Var = z61.e;
        pdc.b(context);
        mdc c = pdc.a().c(z61Var);
        if (z61.d.contains(new x54("json"))) {
            new z76(new xbf(c, (byte) 2));
        }
        this.a = new z76(new xbf(c, (byte) 3));
    }

    @Override
    public final void a(qec qecVar) {
        pld pldVar;
        fy7 fy7Var;
        ydf ydfVar = this.b;
        ydfVar.getClass();
        ndc ndcVar = (ndc) this.a.get();
        ydfVar.getClass();
        wff wffVar = wff.n;
        r0e r0eVar = (r0e) qecVar.b;
        ((c6f) qecVar.c).h = false;
        c6f c6fVar = (c6f) qecVar.c;
        c6fVar.f = Boolean.FALSE;
        r0eVar.b = new caf(c6fVar);
        try {
            wff.M3();
            sze szeVar = new sze(r0eVar);
            r49 r49Var = new r49();
            wffVar.j(r49Var);
            HashMap hashMap = new HashMap(r49Var.a);
            HashMap hashMap2 = new HashMap(r49Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                pldVar = new pld(byteArrayOutputStream, hashMap, hashMap2);
                fy7Var = (fy7) hashMap.get(sze.class);
            } catch (IOException unused) {
            }
            if (fy7Var != null) {
                fy7Var.a(szeVar, pldVar);
                ndcVar.a(new xa0(null, byteArrayOutputStream.toByteArray(), ju8.b, null), new xpb((byte) 27));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(sze.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
