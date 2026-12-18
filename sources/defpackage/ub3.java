package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class ub3 extends va6 implements vz4 {
    public final byte b;
    public final pc3 c;

    public ub3(pc3 pc3Var, byte b) {
        super(0);
        this.b = b;
        this.c = pc3Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((uk4) this.c.j.getValue()).c;
            default:
                rk4 rk4Var = this.c.a;
                File canonicalFile = ((File) rk4Var.c.invoke()).getCanonicalFile();
                synchronized (rk4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = rk4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new uk4(canonicalFile, rk4Var.a, (c36) rk4Var.b.invoke(canonicalFile), new qk4(canonicalFile, (byte) 0));
        }
    }
}
