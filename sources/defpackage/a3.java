package defpackage;

import android.icu.util.ULocale;
import android.media.MediaCodec;
import android.os.Build;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
public abstract class a3 {
    public static ULocale a(String str) {
        return new ULocale(str);
    }

    public static MediaCodec.CryptoInfo.Pattern b() {
        return new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public static void c(wg3 wg3Var) {
        if ((Build.VERSION.SDK_INT > 23 && wg3Var == ForkJoinPool.commonPool()) || wg3Var.a.isTerminated()) {
            return;
        }
        wg3Var.shutdown();
        throw null;
    }

    public static void d(wr3 wr3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || wr3Var != ForkJoinPool.commonPool()) && !(isTerminated = wr3Var.isTerminated())) {
            wr3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = wr3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        wr3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(en7 en7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || en7Var != ForkJoinPool.commonPool()) && !(isTerminated = en7Var.isTerminated())) {
            en7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = en7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        en7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(sn7 sn7Var) {
        boolean isTerminated;
        ExecutorService executorService = sn7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || sn7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            sn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        sn7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(vn7 vn7Var) {
        boolean isTerminated;
        ExecutorService executorService = vn7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || vn7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            vn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        vn7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void h(ExecutorService executorService) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || executorService != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            executorService.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void i(hsf hsfVar) {
        boolean isTerminated;
        ExecutorService executorService = hsfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || hsfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            hsfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        hsfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(usf usfVar) {
        boolean isTerminated;
        ExecutorService executorService = usfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || usfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            usfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        usfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void k(ExecutorService executorService) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || executorService != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            executorService.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
