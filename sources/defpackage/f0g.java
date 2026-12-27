package defpackage;

import java.nio.charset.Charset;
public final class f0g {
    public static final ruf b = new ruf((byte) 1);
    public final t0g a;

    public f0g() {
        l2g l2gVar;
        try {
            l2gVar = (l2g) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            l2gVar = b;
        }
        l2g[] l2gVarArr = {ruf.b, l2gVar};
        ?? obj = new Object();
        obj.a = l2gVarArr;
        Charset charset = dvf.a;
        this.a = obj;
    }
}
