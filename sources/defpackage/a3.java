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

    public static void c(bg3 bg3Var) {
        if ((Build.VERSION.SDK_INT > 23 && bg3Var == ForkJoinPool.commonPool()) || bg3Var.a.isTerminated()) {
            return;
        }
        bg3Var.shutdown();
        throw null;
    }

    public static void d(yq3 yq3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || yq3Var != ForkJoinPool.commonPool()) && !(isTerminated = yq3Var.isTerminated())) {
            yq3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = yq3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        yq3Var.shutdownNow();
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

    public static void i(unf unfVar) {
        boolean isTerminated;
        ExecutorService executorService = unfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || unfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            unfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        unfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(hof hofVar) {
        boolean isTerminated;
        ExecutorService executorService = hofVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || hofVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            hofVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        hofVar.shutdownNow();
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
