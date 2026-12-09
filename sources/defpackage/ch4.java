package defpackage;

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
public final class ch4 extends Thread {
    public final byte a = 1;
    public final Object b;

    public ch4(kua kuaVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = kuaVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(bna.d0)) {
                    ArrayList f1 = bm.f1();
                    int size = f1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) f1.get(i);
                            if (file.getAbsolutePath().startsWith(bna.d0)) {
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
                mf4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                bm.f3(new ux3(this, (byte) 24));
                return;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        zma.k(e);
                        return;
                    }
                } while (((kua) this.b).j());
                return;
        }
    }

    public ch4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
