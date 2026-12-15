package defpackage;

import java.nio.charset.Charset;
public final class a4e {
    public static final kyd b = new kyd((byte) 1);
    public final o4e a;

    public a4e() {
        g6e g6eVar;
        try {
            g6eVar = (g6e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            g6eVar = b;
        }
        g6e[] g6eVarArr = {kyd.b, g6eVar};
        ?? obj = new Object();
        obj.a = g6eVarArr;
        Charset charset = wyd.a;
        this.a = obj;
    }
}
