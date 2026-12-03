package defpackage;

import java.nio.charset.Charset;
public final class rzd {
    public static final bud b = new bud((byte) 1);
    public final f0e a;

    public rzd() {
        x1e x1eVar;
        try {
            x1eVar = (x1e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            x1eVar = b;
        }
        x1e[] x1eVarArr = {bud.b, x1eVar};
        ?? obj = new Object();
        obj.a = x1eVarArr;
        Charset charset = nud.a;
        this.a = obj;
    }
}
