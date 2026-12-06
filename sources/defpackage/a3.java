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

    public static void c(gg3 gg3Var) {
        if ((Build.VERSION.SDK_INT > 23 && gg3Var == ForkJoinPool.commonPool()) || gg3Var.a.isTerminated()) {
            return;
        }
        gg3Var.shutdown();
        throw null;
    }

    public static void d(dr3 dr3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || dr3Var != ForkJoinPool.commonPool()) && !(isTerminated = dr3Var.isTerminated())) {
            dr3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = dr3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        dr3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(il7 il7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || il7Var != ForkJoinPool.commonPool()) && !(isTerminated = il7Var.isTerminated())) {
            il7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = il7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        il7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(wl7 wl7Var) {
        boolean isTerminated;
        ExecutorService executorService = wl7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || wl7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            wl7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        wl7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(zl7 zl7Var) {
        boolean isTerminated;
        ExecutorService executorService = zl7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || zl7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            zl7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        zl7Var.shutdownNow();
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

    public static void i(ppf ppfVar) {
        boolean isTerminated;
        ExecutorService executorService = ppfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || ppfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            ppfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        ppfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(cqf cqfVar) {
        boolean isTerminated;
        ExecutorService executorService = cqfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || cqfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            cqfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        cqfVar.shutdownNow();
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
