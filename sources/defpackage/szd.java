package defpackage;

import java.nio.charset.Charset;
public final class szd {
    public static final cud b = new cud((byte) 1);
    public final g0e a;

    public szd() {
        y1e y1eVar;
        try {
            y1eVar = (y1e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            y1eVar = b;
        }
        y1e[] y1eVarArr = {cud.b, y1eVar};
        ?? obj = new Object();
        obj.a = y1eVarArr;
        Charset charset = oud.a;
        this.a = obj;
    }
}
