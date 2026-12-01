package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
public final class py3 {
    public static final Object i = new Object();
    public static volatile py3 j;
    public final ReentrantReadWriteLock a;
    public final qs b;
    public volatile byte c;
    public final Handler d;
    public final sj e;
    public final oy3 f;
    public final boolean g;
    public final kc3 h;

    public py3(vp4 vp4Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = (byte) 3;
        oy3 oy3Var = vp4Var.a;
        this.f = oy3Var;
        boolean z = vp4Var.b;
        this.g = z;
        this.h = vp4Var.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new qs(0);
        sj sjVar = new sj(this);
        this.e = sjVar;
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
                oy3Var.b(new ly3(sjVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static py3 a() {
        py3 py3Var;
        boolean z;
        synchronized (i) {
            py3Var = j;
            if (py3Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
            }
        }
        return py3Var;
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
                sj sjVar = this.e;
                py3 py3Var = (py3) sjVar.b;
                try {
                    py3Var.f.b(new ly3(sjVar));
                    return;
                } catch (Throwable th) {
                    py3Var.d(th);
                    return;
                }
            } finally {
                this.a.writeLock().unlock();
            }
        }
        nmb.g("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = (byte) 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new ny3(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final java.lang.CharSequence e(int r11, int r12, java.lang.CharSequence r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py3.e(int, int, java.lang.CharSequence):java.lang.CharSequence");
    }

    public final void f(my3 my3Var) {
        y1f.a(my3Var, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c != 1 && this.c != 2) {
                this.b.add(my3Var);
            } else {
                this.d.post(new ny3(Arrays.asList(my3Var), this.c, null));
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }
}
