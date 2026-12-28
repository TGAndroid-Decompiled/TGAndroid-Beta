package defpackage;

import java.nio.charset.Charset;
public final class mqg {
    public static final ykg b = new ykg((byte) 1);
    public final arg a;

    public mqg() {
        ssg ssgVar;
        try {
            ssgVar = (ssg) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            ssgVar = b;
        }
        ssg[] ssgVarArr = {ykg.b, ssgVar};
        ?? obj = new Object();
        obj.a = ssgVarArr;
        Charset charset = klg.a;
        this.a = obj;
    }
}
