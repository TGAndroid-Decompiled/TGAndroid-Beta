package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class v3i implements q2i {
    public final d96 a;
    public final l2i b;

    public v3i(Context context, l2i l2iVar) {
        this.b = l2iVar;
        j71 j71Var = j71.e;
        p0f.b(context);
        n0f c = p0f.a().c(j71Var);
        if (j71.d.contains(new v64("json"))) {
            new d96(new l0i(c, (byte) 2));
        }
        this.a = new d96(new l0i(c, (byte) 3));
    }

    @Override
    public final void a(uyh uyhVar) {
        hag hagVar;
        mz7 mz7Var;
        l2i l2iVar = this.b;
        l2iVar.getClass();
        o0f o0fVar = (o0f) this.a.get();
        l2iVar.getClass();
        egi egiVar = egi.n;
        y7g y7gVar = (y7g) uyhVar.a;
        ((quh) uyhVar.b).h = false;
        quh quhVar = (quh) uyhVar.b;
        quhVar.f = Boolean.FALSE;
        y7gVar.b = new qyh(quhVar);
        try {
            k4i.k();
            goh gohVar = new goh(y7gVar);
            j59 j59Var = new j59();
            egiVar.y(j59Var);
            HashMap hashMap = new HashMap(j59Var.a);
            HashMap hashMap2 = new HashMap(j59Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                hagVar = new hag(byteArrayOutputStream, hashMap, hashMap2);
                mz7Var = (mz7) hashMap.get(goh.class);
            } catch (IOException unused) {
            }
            if (mz7Var != null) {
                mz7Var.a(gohVar, hagVar);
                o0fVar.a(new rb0(null, byteArrayOutputStream.toByteArray(), dv8.b, null), new wte((byte) 7));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(goh.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
