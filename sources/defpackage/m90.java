package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class m90 extends w81 {
    public final long e;

    public m90(File file) {
        super(file);
        this.e = Utilities.getLastUsageFileTime(file.getAbsolutePath());
    }
}
