package defpackage;

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
public final class te4 extends Thread {
    public final byte a = 0;
    public final Object b;

    public te4(rpa rpaVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = rpaVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(qia.e0)) {
                    ArrayList d1 = hl.d1();
                    int size = d1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) d1.get(i);
                            if (file.getAbsolutePath().startsWith(qia.e0)) {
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
                ed4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                hl.d3(new xw3(this, (byte) 19));
                return;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        qja.k(e);
                        return;
                    }
                } while (((rpa) this.b).j());
                return;
        }
    }

    public te4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
