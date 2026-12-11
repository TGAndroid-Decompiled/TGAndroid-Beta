package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.a;
public final class sf4 {
    public static final HashSet i = new HashSet(0);
    public static final ConcurrentHashMap j = new ConcurrentHashMap();
    public static final ThreadLocal k = new ThreadLocal();
    public cr3 a;
    public final int b;
    public SQLiteDatabase c;
    public File d;
    public File e;
    public final ConcurrentHashMap f = new ConcurrentHashMap();
    public final rf4 g = new Object();
    public boolean h;

    public sf4(int i2) {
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
            qf4 qf4Var = (qf4) concurrentHashMap.get(absolutePath);
            if (!hashSet.contains(absolutePath)) {
                hashSet.add(absolutePath);
                long lastModified = parentFile.lastModified();
                if (qf4Var == null || lastModified == 0 || qf4Var.a != lastModified) {
                    String[] list = parentFile.list();
                    if (list != null) {
                        HashSet hashSet2 = new HashSet(Math.max(16, ((int) (list.length / 0.75f)) + 1));
                        Collections.addAll(hashSet2, list);
                        if (concurrentHashMap.size() > 32) {
                            concurrentHashMap.clear();
                        }
                        qf4Var = new qf4(lastModified, hashSet2);
                        concurrentHashMap.put(absolutePath, qf4Var);
                    } else if (lastModified == 0 && !parentFile.exists()) {
                        qf4Var = new qf4(0L, i);
                        concurrentHashMap.put(absolutePath, qf4Var);
                    } else {
                        concurrentHashMap.remove(absolutePath);
                        qf4Var = null;
                    }
                }
            }
            if (qf4Var != null && !qf4Var.b.contains(file.getName())) {
                return false;
            }
        }
        return file.exists();
    }

    public final void a() {
        File h = a.h();
        int i2 = this.b;
        if (i2 != 0) {
            File file = new File(h, ah4.n(i2, "account", "/"));
            file.mkdirs();
            h = file;
        }
        File file2 = new File(h, "file_to_path_backup.db");
        try {
            am.E(this.d, file2);
            lf4.b("file db backup created " + file2.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final void b(int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf4.b(int, boolean):void");
    }

    public final void c() {
        if (!this.h) {
            if (!dq7.a) {
                int i2 = 0;
                while (!dq7.a) {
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
                    cr3 cr3Var = new cr3("files_database_queue_" + this.b);
                    this.a = cr3Var;
                    cr3Var.setPriority(10);
                }
            }
        }
    }

    public final defpackage.rf4 f(java.io.File r10, defpackage.rf4 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf4.f(java.io.File, rf4):rf4");
    }

    public final java.lang.String g(final int r22, final int r23, final long r24, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf4.g(int, int, long, boolean):java.lang.String");
    }

    public final void h(int i2) {
        if (i2 == 1) {
            ku2.w(this.c, "CREATE INDEX IF NOT EXISTS path_in_paths ON paths(path);");
            ku2.w(this.c, "PRAGMA user_version = 2");
            i2 = 2;
        }
        if (i2 == 2) {
            ku2.w(this.c, "CREATE TABLE paths_by_dialog_id(path TEXT PRIMARY KEY, dialog_id INTEGER);");
            ku2.w(this.c, "PRAGMA user_version = 3");
            i2 = 3;
        }
        if (i2 == 3) {
            ku2.w(this.c, "ALTER TABLE paths_by_dialog_id ADD COLUMN message_id INTEGER default 0");
            ku2.w(this.c, "ALTER TABLE paths_by_dialog_id ADD COLUMN message_type INTEGER default 0");
            ku2.w(this.c, "PRAGMA user_version = 4");
            i2 = 4;
        }
        if (i2 != 4 && i2 != 5 && i2 != 6) {
            return;
        }
        try {
            this.c.executeFast("ALTER TABLE paths ADD COLUMN flags INTEGER default 0").stepThis().dispose();
        } catch (Throwable th) {
            lf4.g(th, true);
        }
        ku2.w(this.c, "PRAGMA user_version = 7");
    }

    public final void i(Runnable runnable) {
        d();
        this.a.b(runnable);
    }
}
