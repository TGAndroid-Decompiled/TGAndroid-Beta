package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.a;
public final class lf4 {
    public static final HashSet i = new HashSet(0);
    public static final ConcurrentHashMap j = new ConcurrentHashMap();
    public static final ThreadLocal k = new ThreadLocal();
    public vq3 a;
    public final int b;
    public SQLiteDatabase c;
    public File d;
    public File e;
    public final ConcurrentHashMap f = new ConcurrentHashMap();
    public final kf4 g = new Object();
    public boolean h;

    public lf4(int i2) {
        this.b = i2;
    }

    public static boolean e(File file) {
        File parentFile;
        if (file == null) {
            return false;
        }
        HashSet hashSet = (HashSet) k.get();
        if (hashSet != null && (parentFile = file.getParentFile()) != null) {
            String absolutePath = parentFile.getAbsolutePath();
            ConcurrentHashMap concurrentHashMap = j;
            jf4 jf4Var = (jf4) concurrentHashMap.get(absolutePath);
            if (!hashSet.contains(absolutePath)) {
                hashSet.add(absolutePath);
                long lastModified = parentFile.lastModified();
                if (jf4Var == null || lastModified == 0 || jf4Var.a != lastModified) {
                    String[] list = parentFile.list();
                    if (list != null) {
                        HashSet hashSet2 = new HashSet(Math.max(16, ((int) (list.length / 0.75f)) + 1));
                        Collections.addAll(hashSet2, list);
                        if (concurrentHashMap.size() > 32) {
                            concurrentHashMap.clear();
                        }
                        jf4Var = new jf4(lastModified, hashSet2);
                        concurrentHashMap.put(absolutePath, jf4Var);
                    } else if (lastModified == 0 && !parentFile.exists()) {
                        jf4Var = new jf4(0L, i);
                        concurrentHashMap.put(absolutePath, jf4Var);
                    } else {
                        concurrentHashMap.remove(absolutePath);
                        jf4Var = null;
                    }
                }
            }
            if (jf4Var != null && !jf4Var.b.contains(file.getName())) {
                return false;
            }
        }
        return file.exists();
    }

    public final void a() {
        File h = a.h();
        int i2 = this.b;
        if (i2 != 0) {
            File file = new File(h, tg4.o(i2, "account", "/"));
            file.mkdirs();
            h = file;
        }
        File file2 = new File(h, "file_to_path_backup.db");
        try {
            pl.E(this.d, file2);
            ef4.b("file db backup created " + file2.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final void b(int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf4.b(int, boolean):void");
    }

    public final void c() {
        if (!this.h) {
            if (!cp7.a) {
                int i2 = 0;
                while (!cp7.a) {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    i2++;
                    if (i2 > 5) {
                        break;
                    }
                }
            }
            b(0, false);
            this.h = true;
        }
    }

    public final void d() {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    vq3 vq3Var = new vq3("files_database_queue_" + this.b);
                    this.a = vq3Var;
                    vq3Var.setPriority(10);
                }
            }
        }
    }

    public final defpackage.kf4 f(java.io.File r10, defpackage.kf4 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf4.f(java.io.File, kf4):kf4");
    }

    public final java.lang.String g(final int r22, final int r23, final long r24, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf4.g(int, int, long, boolean):java.lang.String");
    }

    public final void h(int i2) {
        if (i2 == 1) {
            zt2.w(this.c, "CREATE INDEX IF NOT EXISTS path_in_paths ON paths(path);");
            zt2.w(this.c, "PRAGMA user_version = 2");
            i2 = 2;
        }
        if (i2 == 2) {
            zt2.w(this.c, "CREATE TABLE paths_by_dialog_id(path TEXT PRIMARY KEY, dialog_id INTEGER);");
            zt2.w(this.c, "PRAGMA user_version = 3");
            i2 = 3;
        }
        if (i2 == 3) {
            zt2.w(this.c, "ALTER TABLE paths_by_dialog_id ADD COLUMN message_id INTEGER default 0");
            zt2.w(this.c, "ALTER TABLE paths_by_dialog_id ADD COLUMN message_type INTEGER default 0");
            zt2.w(this.c, "PRAGMA user_version = 4");
            i2 = 4;
        }
        if (i2 != 4 && i2 != 5 && i2 != 6) {
            return;
        }
        try {
            this.c.executeFast("ALTER TABLE paths ADD COLUMN flags INTEGER default 0").stepThis().dispose();
        } catch (Throwable th) {
            ef4.g(th, true);
        }
        zt2.w(this.c, "PRAGMA user_version = 7");
    }

    public final void i(Runnable runnable) {
        d();
        this.a.b(runnable);
    }
}
