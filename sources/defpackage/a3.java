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

    public static void d(cq3 cq3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || cq3Var != ForkJoinPool.commonPool()) && !(isTerminated = cq3Var.isTerminated())) {
            cq3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = cq3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        cq3Var.shutdownNow();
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

    public static void i(vmf vmfVar) {
        boolean isTerminated;
        ExecutorService executorService = vmfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || vmfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            vmfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        vmfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(inf infVar) {
        boolean isTerminated;
        ExecutorService executorService = infVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || infVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            infVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        infVar.shutdownNow();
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
