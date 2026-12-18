package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class m80 extends y71 {
    public final long e;

    public m80(File file) {
        super(file);
        this.e = Utilities.getLastUsageFileTime(file.getAbsolutePath());
    }
}
