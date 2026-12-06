package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class v70 extends z61 {
    public final long e;

    public v70(File file) {
        super(file);
        this.e = Utilities.getLastUsageFileTime(file.getAbsolutePath());
    }
}
