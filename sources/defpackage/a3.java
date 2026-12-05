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

    public static void e(cl7 cl7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || cl7Var != ForkJoinPool.commonPool()) && !(isTerminated = cl7Var.isTerminated())) {
            cl7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = cl7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        cl7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(ql7 ql7Var) {
        boolean isTerminated;
        ExecutorService executorService = ql7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || ql7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            ql7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        ql7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(tl7 tl7Var) {
        boolean isTerminated;
        ExecutorService executorService = tl7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || tl7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            tl7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        tl7Var.shutdownNow();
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

    public static void i(jpf jpfVar) {
        boolean isTerminated;
        ExecutorService executorService = jpfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || jpfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            jpfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        jpfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(wpf wpfVar) {
        boolean isTerminated;
        ExecutorService executorService = wpfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || wpfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            wpfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        wpfVar.shutdownNow();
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
