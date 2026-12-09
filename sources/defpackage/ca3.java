package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
public final class ca3 extends s46 implements dv4 {
    public final byte b;
    public final xa3 c;

    public ca3(xa3 xa3Var, byte b) {
        super(0);
        this.b = b;
        this.c = xa3Var;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((pg4) this.c.j.getValue()).c;
            default:
                mg4 mg4Var = this.c.a;
                File canonicalFile = ((File) mg4Var.c.invoke()).getCanonicalFile();
                synchronized (mg4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = mg4.d;
                    if (!linkedHashSet.contains(absolutePath)) {
                        absolutePath.getClass();
                        linkedHashSet.add(absolutePath);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new pg4(canonicalFile, mg4Var.a, (ax5) mg4Var.b.invoke(canonicalFile), new lg4(canonicalFile, (byte) 0));
        }
    }
}
