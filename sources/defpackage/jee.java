package defpackage;

import java.nio.charset.Charset;
public final class jee {
    public static final u8e b = new u8e((byte) 1);
    public final xee a;

    public jee() {
        pge pgeVar;
        try {
            pgeVar = (pge) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            pgeVar = b;
        }
        pge[] pgeVarArr = {u8e.b, pgeVar};
        ?? obj = new Object();
        obj.a = pgeVarArr;
        Charset charset = g9e.a;
        this.a = obj;
    }
}
