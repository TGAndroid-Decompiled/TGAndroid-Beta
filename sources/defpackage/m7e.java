package defpackage;

import java.nio.charset.Charset;
public final class m7e {
    public static final y1e b = new y1e((byte) 1);
    public final a8e a;

    public m7e() {
        s9e s9eVar;
        try {
            s9eVar = (s9e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            s9eVar = b;
        }
        s9e[] s9eVarArr = {y1e.b, s9eVar};
        ?? obj = new Object();
        obj.a = s9eVarArr;
        Charset charset = k2e.a;
        this.a = obj;
    }
}
