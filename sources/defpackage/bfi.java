package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class bfi implements xdi {
    public final w56 a;
    public final sdi b;

    public bfi(Context context, sdi sdiVar) {
        this.b = sdiVar;
        y61 y61Var = y61.e;
        ocf.b(context);
        mcf c = ocf.a().c(y61Var);
        if (y61.d.contains(new y44("json"))) {
            new w56(new sbi(c, (byte) 2));
        }
        this.a = new w56(new sbi(c, (byte) 3));
    }

    @Override
    public final void a(mqg mqgVar) {
        qlg qlgVar;
        lw7 lw7Var;
        sdi sdiVar = this.b;
        sdiVar.getClass();
        ncf ncfVar = (ncf) this.a.get();
        sdiVar.getClass();
        jri jriVar = jri.n;
        qqf qqfVar = (qqf) mqgVar.a;
        ((rlf) mqgVar.b).i = false;
        rlf rlfVar = (rlf) mqgVar.b;
        rlfVar.g = Boolean.FALSE;
        qqfVar.b = new y9i(rlfVar);
        try {
            rfi.k();
            ozh ozhVar = new ozh(qqfVar);
            k49 k49Var = new k49((byte) 28);
            jriVar.E(k49Var);
            HashMap hashMap = new HashMap((HashMap) k49Var.b);
            HashMap hashMap2 = new HashMap((HashMap) k49Var.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                qlgVar = new qlg(byteArrayOutputStream, hashMap, hashMap2);
                lw7Var = (lw7) hashMap.get(ozh.class);
            } catch (IOException unused) {
            }
            if (lw7Var != null) {
                lw7Var.a(ozhVar, qlgVar);
                ncfVar.a(new mb0(null, byteArrayOutputStream.toByteArray(), xr8.b, null), new v8f((byte) 8));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(ozh.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
