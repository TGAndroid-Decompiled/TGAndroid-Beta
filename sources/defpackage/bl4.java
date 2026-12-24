package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.a;
public final class bl4 {
    public static final HashSet i = new HashSet(0);
    public static final ConcurrentHashMap j = new ConcurrentHashMap();
    public static final ThreadLocal k = new ThreadLocal();
    public pv3 a;
    public final int b;
    public SQLiteDatabase c;
    public File d;
    public File e;
    public final ConcurrentHashMap f = new ConcurrentHashMap();
    public final al4 g = new Object();
    public boolean h;

    public bl4(int i2) {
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
            zk4 zk4Var = (zk4) concurrentHashMap.get(absolutePath);
            if (!hashSet.contains(absolutePath)) {
                hashSet.add(absolutePath);
                long lastModified = parentFile.lastModified();
                if (zk4Var == null || lastModified == 0 || zk4Var.a != lastModified) {
                    String[] list = parentFile.list();
                    if (list != null) {
                        HashSet hashSet2 = new HashSet(Math.max(16, ((int) (list.length / 0.75f)) + 1));
                        Collections.addAll(hashSet2, list);
                        if (concurrentHashMap.size() > 32) {
                            concurrentHashMap.clear();
                        }
                        zk4Var = new zk4(lastModified, hashSet2);
                        concurrentHashMap.put(absolutePath, zk4Var);
                    } else if (lastModified == 0 && !parentFile.exists()) {
                        zk4Var = new zk4(0L, i);
                        concurrentHashMap.put(absolutePath, zk4Var);
                    } else {
                        concurrentHashMap.remove(absolutePath);
                        zk4Var = null;
                    }
                }
            }
            if (zk4Var != null && !zk4Var.b.contains(file.getName())) {
                return false;
            }
        }
        return file.exists();
    }

    public final void a() {
        File h = a.h();
        int i2 = this.b;
        if (i2 != 0) {
            File file = new File(h, rl4.p(i2, "account", "/"));
            file.mkdirs();
            h = file;
        }
        File file2 = new File(h, "file_to_path_backup.db");
        try {
            cn.E(this.d, file2);
            tk4.b("file db backup created " + file2.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final void b(int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl4.b(int, boolean):void");
    }

    public final void c() {
        if (!this.h) {
            if (!ty7.a) {
                int i2 = 0;
                while (!ty7.a) {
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
                    pv3 pv3Var = new pv3("files_database_queue_" + this.b);
                    this.a = pv3Var;
                    pv3Var.setPriority(10);
                }
            }
        }
    }

    public final defpackage.al4 f(java.io.File r10, defpackage.al4 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl4.f(java.io.File, al4):al4");
    }

    public final java.lang.String g(final int r22, final int r23, final long r24, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl4.g(int, int, long, boolean):java.lang.String");
    }

    public final void h(int i2) {
        if (i2 == 1) {
            ax2.x(this.c, "CREATE INDEX IF NOT EXISTS path_in_paths ON paths(path);");
            ax2.x(this.c, "PRAGMA user_version = 2");
            i2 = 2;
        }
        if (i2 == 2) {
            ax2.x(this.c, "CREATE TABLE paths_by_dialog_id(path TEXT PRIMARY KEY, dialog_id INTEGER);");
            ax2.x(this.c, "PRAGMA user_version = 3");
            i2 = 3;
        }
        if (i2 == 3) {
            ax2.x(this.c, "ALTER TABLE paths_by_dialog_id ADD COLUMN message_id INTEGER default 0");
            ax2.x(this.c, "ALTER TABLE paths_by_dialog_id ADD COLUMN message_type INTEGER default 0");
            ax2.x(this.c, "PRAGMA user_version = 4");
            i2 = 4;
        }
        if (i2 != 4 && i2 != 5 && i2 != 6) {
            return;
        }
        try {
            this.c.executeFast("ALTER TABLE paths ADD COLUMN flags INTEGER default 0").stepThis().dispose();
        } catch (Throwable th) {
            tk4.g(th, true);
        }
        ax2.x(this.c, "PRAGMA user_version = 7");
    }

    public final void i(Runnable runnable) {
        d();
        this.a.b(runnable);
    }
}
