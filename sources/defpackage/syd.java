package defpackage;

import java.nio.charset.Charset;
public final class syd {
    public static final dtd b = new dtd((byte) 1);
    public final gzd a;

    public syd() {
        y0e y0eVar;
        try {
            y0eVar = (y0e) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            y0eVar = b;
        }
        y0e[] y0eVarArr = {dtd.b, y0eVar};
        ?? obj = new Object();
        obj.a = y0eVarArr;
        Charset charset = ptd.a;
        this.a = obj;
    }
}
