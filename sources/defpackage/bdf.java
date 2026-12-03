package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class bdf implements wbf {
    public final e66 a;
    public final sbf b;

    public bdf(Context context, sbf sbfVar) {
        this.b = sbfVar;
        o61 o61Var = o61.e;
        fbc.b(context);
        dbc c = fbc.a().c(o61Var);
        if (o61.d.contains(new q54("json"))) {
            new e66(new r9f(c, (byte) 2));
        }
        this.a = new e66(new r9f(c, (byte) 3));
    }

    @Override
    public final void a(pib pibVar) {
        ijd ijdVar;
        wv7 wv7Var;
        sbf sbfVar = this.b;
        sbfVar.getClass();
        ebc ebcVar = (ebc) this.a.get();
        sbfVar.getClass();
        qdf qdfVar = qdf.n;
        myd mydVar = (myd) pibVar.b;
        ((w3f) pibVar.c).h = false;
        w3f w3fVar = (w3f) pibVar.c;
        w3fVar.f = Boolean.FALSE;
        mydVar.b = new w7f(w3fVar);
        try {
            qdf.O3();
            mxe mxeVar = new mxe(mydVar);
            a29 a29Var = new a29();
            qdfVar.m(a29Var);
            HashMap hashMap = new HashMap(a29Var.a);
            HashMap hashMap2 = new HashMap(a29Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ijdVar = new ijd(byteArrayOutputStream, hashMap, hashMap2);
                wv7Var = (wv7) hashMap.get(mxe.class);
            } catch (IOException unused) {
            }
            if (wv7Var != null) {
                wv7Var.a(mxeVar, ijdVar);
                ebcVar.a(new ma0(null, byteArrayOutputStream.toByteArray(), vr8.b, null), new jnb((byte) 20));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(mxe.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
