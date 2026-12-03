package defpackage;

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
public final class jg4 extends Thread {
    public final byte a = 1;
    public final Object b;

    public jg4(nra nraVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = nraVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(lka.d0)) {
                    ArrayList d1 = ol.d1();
                    int size = d1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) d1.get(i);
                            if (file.getAbsolutePath().startsWith(lka.d0)) {
                                externalStorageDirectory = file;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                File file2 = new File(a.b.getExternalFilesDir(null), "Telegram");
                File file3 = new File(externalStorageDirectory, "Telegram");
                filesMigrationService.a = FilesMigrationService.b(file3);
                long currentTimeMillis = System.currentTimeMillis();
                if (file3.canRead() && file3.canWrite()) {
                    filesMigrationService.c(file3, file2);
                }
                ue4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                ol.d3(new xx3(this, (byte) 21));
                return;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        bqa.k(e);
                        return;
                    }
                } while (((nra) this.b).j());
                return;
        }
    }

    public jg4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
