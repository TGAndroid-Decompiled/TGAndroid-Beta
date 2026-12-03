package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class t93 extends y26 implements lu4 {
    public final byte b;
    public final oa3 c;

    public t93(oa3 oa3Var, byte b) {
        super(0);
        this.b = b;
        this.c = oa3Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((yf4) this.c.j.getValue()).c;
            default:
                vf4 vf4Var = this.c.a;
                File canonicalFile = ((File) vf4Var.c.invoke()).getCanonicalFile();
                synchronized (vf4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = vf4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new yf4(canonicalFile, vf4Var.a, (jv5) vf4Var.b.invoke(canonicalFile), new uf4(canonicalFile, (byte) 0));
        }
    }
}
