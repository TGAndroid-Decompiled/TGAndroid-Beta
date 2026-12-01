package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class c70 extends h61 {
    public final long e;

    public c70(File file) {
        super(file);
        this.e = Utilities.getLastUsageFileTime(file.getAbsolutePath());
    }
}
