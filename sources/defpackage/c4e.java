package defpackage;

import java.nio.charset.Charset;
public final class c4e {
    public static final myd b = new myd((byte) 1);
    public final q4e a;

    public c4e() {
        i6e i6eVar;
        try {
            i6eVar = (i6e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            i6eVar = b;
        }
        i6e[] i6eVarArr = {myd.b, i6eVar};
        ?? obj = new Object();
        obj.a = i6eVarArr;
        Charset charset = yyd.a;
        this.a = obj;
    }
}
