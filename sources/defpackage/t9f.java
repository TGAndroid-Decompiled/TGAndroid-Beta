package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class t9f implements o8f {
    public final f46 a;
    public final k8f b;

    public t9f(Context context, k8f k8fVar) {
        this.b = k8fVar;
        q61 q61Var = q61.e;
        i8c.b(context);
        g8c c = i8c.a().c(q61Var);
        if (q61.d.contains(new s44("json"))) {
            new f46(new j6f(c, (byte) 2));
        }
        this.a = new f46(new j6f(c, (byte) 3));
    }

    @Override
    public final void a(nmb nmbVar) {
        agd agdVar;
        et7 et7Var;
        k8f k8fVar = this.b;
        k8fVar.getClass();
        h8c h8cVar = (h8c) this.a.get();
        k8fVar.getClass();
        iaf iafVar = iaf.n;
        dvd dvdVar = (dvd) nmbVar.b;
        ((p0f) nmbVar.c).h = false;
        p0f p0fVar = (p0f) nmbVar.c;
        p0fVar.f = Boolean.FALSE;
        dvdVar.b = new p4f(p0fVar);
        try {
            iaf.O3();
            fue fueVar = new fue(dvdVar);
            nmb nmbVar2 = new nmb((byte) 11);
            iafVar.g(nmbVar2);
            HashMap hashMap = new HashMap((HashMap) nmbVar2.b);
            HashMap hashMap2 = new HashMap((HashMap) nmbVar2.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                agdVar = new agd(byteArrayOutputStream, hashMap, hashMap2);
                et7Var = (et7) hashMap.get(fue.class);
            } catch (IOException unused) {
            }
            if (et7Var != null) {
                et7Var.a(fueVar, agdVar);
                h8cVar.a(new pa0(null, byteArrayOutputStream.toByteArray(), dp8.b, null), new okb((byte) 19));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(fue.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
