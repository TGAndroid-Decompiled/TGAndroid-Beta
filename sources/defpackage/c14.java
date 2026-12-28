package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
public final class c14 {
    public static final Object i = new Object();
    public static volatile c14 j;
    public final ReentrantReadWriteLock a;
    public final du b;
    public volatile byte c;
    public final Handler d;
    public final zk e;
    public final b14 f;
    public final boolean g;
    public final ud3 h;

    public c14(ps4 ps4Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = (byte) 3;
        b14 b14Var = ps4Var.a;
        this.f = b14Var;
        boolean z = ps4Var.b;
        this.g = z;
        this.h = ps4Var.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new du(0);
        zk zkVar = new zk(this);
        this.e = zkVar;
        reentrantReadWriteLock.writeLock().lock();
        if (!z) {
            try {
                this.c = (byte) 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                b14Var.a(new y04(zkVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static c14 a() {
        c14 c14Var;
        boolean z;
        synchronized (i) {
            c14Var = j;
            if (c14Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
            }
        }
        return c14Var;
    }

    public final int b() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void c() {
        boolean z;
        if (this.g) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (b() == 1) {
                return;
            }
            this.a.writeLock().lock();
            try {
                if (this.c == 0) {
                    return;
                }
                this.c = (byte) 0;
                this.a.writeLock().unlock();
                zk zkVar = this.e;
                c14 c14Var = (c14) zkVar.b;
                try {
                    c14Var.f.a(new y04(zkVar));
                    return;
                } catch (Throwable th) {
                    c14Var.d(th);
                    return;
                }
            } finally {
                this.a.writeLock().unlock();
            }
        }
        vce.b("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = (byte) 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new a14(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final java.lang.CharSequence e(int r11, int r12, java.lang.CharSequence r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c14.e(int, int, java.lang.CharSequence):java.lang.CharSequence");
    }

    public final void f(z04 z04Var) {
        kvh.a(z04Var, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c != 1 && this.c != 2) {
                this.b.add(z04Var);
            } else {
                this.d.post(new a14(Arrays.asList(z04Var), this.c, null));
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }
}
