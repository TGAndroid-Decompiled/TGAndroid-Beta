package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class f83 extends f16 implements us4 {
    public final byte b;
    public final a93 c;

    public f83(a93 a93Var, byte b) {
        super(0);
        this.b = b;
        this.c = a93Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((ge4) this.c.j.getValue()).c;
            default:
                de4 de4Var = this.c.a;
                File canonicalFile = ((File) de4Var.c.invoke()).getCanonicalFile();
                synchronized (de4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = de4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new ge4(canonicalFile, de4Var.a, (qt5) de4Var.b.invoke(canonicalFile), new ce4(canonicalFile, (byte) 0));
        }
    }
}
