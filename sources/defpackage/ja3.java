package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class ja3 extends c66 implements yv4 {
    public final byte b;
    public final eb3 c;

    public ja3(eb3 eb3Var, byte b) {
        super(0);
        this.b = b;
        this.c = eb3Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((ch4) this.c.j.getValue()).c;
            default:
                zg4 zg4Var = this.c.a;
                File canonicalFile = ((File) zg4Var.c.invoke()).getCanonicalFile();
                synchronized (zg4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = zg4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new ch4(canonicalFile, zg4Var.a, (ky5) zg4Var.b.invoke(canonicalFile), new yg4(canonicalFile, (byte) 0));
        }
    }
}
