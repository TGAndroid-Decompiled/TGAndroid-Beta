package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class c83 extends c06 implements ps4 {
    public final byte b;
    public final x83 c;

    public c83(x83 x83Var, byte b) {
        super(0);
        this.b = b;
        this.c = x83Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((ae4) this.c.j.getValue()).c;
            default:
                xd4 xd4Var = this.c.a;
                File canonicalFile = ((File) xd4Var.c.invoke()).getCanonicalFile();
                synchronized (xd4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = xd4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new ae4(canonicalFile, xd4Var.a, (ns5) xd4Var.b.invoke(canonicalFile), new wd4(canonicalFile, (byte) 0));
        }
    }
}
