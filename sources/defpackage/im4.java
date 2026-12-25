package defpackage;

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
public final class im4 extends Thread {
    public final byte a = 1;
    public final Object b;

    public im4(k4b k4bVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = k4bVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(xwa.c0)) {
                    ArrayList g1 = cn.g1();
                    int size = g1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) g1.get(i);
                            if (file.getAbsolutePath().startsWith(xwa.c0)) {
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
                rk4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                cn.g3(new b24(this, (byte) 27));
                return;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        wfa.q(e);
                        return;
                    }
                } while (((k4b) this.b).j());
                return;
        }
    }

    public im4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
