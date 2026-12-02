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

    public static void c(ag3 ag3Var) {
        if ((Build.VERSION.SDK_INT > 23 && ag3Var == ForkJoinPool.commonPool()) || ag3Var.a.isTerminated()) {
            return;
        }
        ag3Var.shutdown();
        throw null;
    }

    public static void d(xq3 xq3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || xq3Var != ForkJoinPool.commonPool()) && !(isTerminated = xq3Var.isTerminated())) {
            xq3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = xq3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        xq3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(rk7 rk7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || rk7Var != ForkJoinPool.commonPool()) && !(isTerminated = rk7Var.isTerminated())) {
            rk7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = rk7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        rk7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(fl7 fl7Var) {
        boolean isTerminated;
        ExecutorService executorService = fl7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || fl7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            fl7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        fl7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(il7 il7Var) {
        boolean isTerminated;
        ExecutorService executorService = il7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || il7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            il7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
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

    public static void i(vnf vnfVar) {
        boolean isTerminated;
        ExecutorService executorService = vnfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || vnfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            vnfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        vnfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(iof iofVar) {
        boolean isTerminated;
        ExecutorService executorService = iofVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || iofVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            iofVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        iofVar.shutdownNow();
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
