package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class s70 extends v61 {
    public final long e;

    public s70(File file) {
        super(file);
        this.e = Utilities.getLastUsageFileTime(file.getAbsolutePath());
    }
}
