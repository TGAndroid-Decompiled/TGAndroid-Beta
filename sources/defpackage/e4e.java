package defpackage;

import java.nio.charset.Charset;
public final class e4e {
    public static final oyd b = new oyd((byte) 1);
    public final s4e a;

    public e4e() {
        k6e k6eVar;
        try {
            k6eVar = (k6e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            k6eVar = b;
        }
        k6e[] k6eVarArr = {oyd.b, k6eVar};
        ?? obj = new Object();
        obj.a = k6eVarArr;
        Charset charset = azd.a;
        this.a = obj;
    }
}
