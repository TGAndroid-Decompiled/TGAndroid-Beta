package defpackage;

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
public final class gl4 extends Thread {
    public final byte a = 1;
    public final Object b;

    public gl4(n3b n3bVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = n3bVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(hwa.d0)) {
                    ArrayList f1 = cm.f1();
                    int size = f1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) f1.get(i);
                            if (file.getAbsolutePath().startsWith(hwa.d0)) {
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
                pj4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                cm.f3(new b24(this, (byte) 22));
                return;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        ffa.o(e);
                        return;
                    }
                } while (((n3b) this.b).j());
                return;
        }
    }

    public gl4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
