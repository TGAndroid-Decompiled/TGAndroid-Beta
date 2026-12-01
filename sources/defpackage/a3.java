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

    public static void c(hf3 hf3Var) {
        if ((Build.VERSION.SDK_INT > 23 && hf3Var == ForkJoinPool.commonPool()) || hf3Var.a.isTerminated()) {
            return;
        }
        hf3Var.shutdown();
        throw null;
    }

    public static void d(dq3 dq3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || dq3Var != ForkJoinPool.commonPool()) && !(isTerminated = dq3Var.isTerminated())) {
            dq3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = dq3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        dq3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(xj7 xj7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || xj7Var != ForkJoinPool.commonPool()) && !(isTerminated = xj7Var.isTerminated())) {
            xj7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = xj7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        xj7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(mk7 mk7Var) {
        boolean isTerminated;
        ExecutorService executorService = mk7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || mk7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            mk7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        mk7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(pk7 pk7Var) {
        boolean isTerminated;
        ExecutorService executorService = pk7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || pk7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            pk7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        pk7Var.shutdownNow();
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

    public static void i(umf umfVar) {
        boolean isTerminated;
        ExecutorService executorService = umfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || umfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            umfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        umfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(hnf hnfVar) {
        boolean isTerminated;
        ExecutorService executorService = hnfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || hnfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            hnfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        hnfVar.shutdownNow();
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
