package defpackage;

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
public final class ug4 extends Thread {
    public final byte a = 1;
    public final Object b;

    public ug4(ata ataVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = ataVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(tla.d0)) {
                    ArrayList e1 = pl.e1();
                    int size = e1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) e1.get(i);
                            if (file.getAbsolutePath().startsWith(tla.d0)) {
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
                ef4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                pl.e3(new zx3(this, (byte) 22));
                return;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        rla.l(e);
                        return;
                    }
                } while (((ata) this.b).j());
                return;
        }
    }

    public ug4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
