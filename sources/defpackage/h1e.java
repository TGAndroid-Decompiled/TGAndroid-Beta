package defpackage;

import java.nio.charset.Charset;
public final class h1e {
    public static final rvd b = new rvd((byte) 1);
    public final v1e a;

    public h1e() {
        n3e n3eVar;
        try {
            n3eVar = (n3e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            n3eVar = b;
        }
        n3e[] n3eVarArr = {rvd.b, n3eVar};
        ?? obj = new Object();
        obj.a = n3eVarArr;
        Charset charset = dwd.a;
        this.a = obj;
    }
}
