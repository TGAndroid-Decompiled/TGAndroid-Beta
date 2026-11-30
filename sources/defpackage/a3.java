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

    public static void c(ne3 ne3Var) {
        if ((Build.VERSION.SDK_INT > 23 && ne3Var == ForkJoinPool.commonPool()) || ne3Var.a.isTerminated()) {
            return;
        }
        ne3Var.shutdown();
        throw null;
    }

    public static void d(jp3 jp3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || jp3Var != ForkJoinPool.commonPool()) && !(isTerminated = jp3Var.isTerminated())) {
            jp3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = jp3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        jp3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(wi7 wi7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || wi7Var != ForkJoinPool.commonPool()) && !(isTerminated = wi7Var.isTerminated())) {
            wi7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = wi7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        wi7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(lj7 lj7Var) {
        boolean isTerminated;
        ExecutorService executorService = lj7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || lj7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            lj7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        lj7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(oj7 oj7Var) {
        boolean isTerminated;
        ExecutorService executorService = oj7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || oj7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            oj7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        oj7Var.shutdownNow();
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

    public static void i(slf slfVar) {
        boolean isTerminated;
        ExecutorService executorService = slfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || slfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            slfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        slfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(fmf fmfVar) {
        boolean isTerminated;
        ExecutorService executorService = fmfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || fmfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            fmfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        fmfVar.shutdownNow();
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
