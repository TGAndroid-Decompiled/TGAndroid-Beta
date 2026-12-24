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

    public static void c(tg3 tg3Var) {
        if ((Build.VERSION.SDK_INT > 23 && tg3Var == ForkJoinPool.commonPool()) || tg3Var.a.isTerminated()) {
            return;
        }
        tg3Var.shutdown();
        throw null;
    }

    public static void d(zr3 zr3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || zr3Var != ForkJoinPool.commonPool()) && !(isTerminated = zr3Var.isTerminated())) {
            zr3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = zr3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        zr3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(go7 go7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || go7Var != ForkJoinPool.commonPool()) && !(isTerminated = go7Var.isTerminated())) {
            go7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = go7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        go7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(uo7 uo7Var) {
        boolean isTerminated;
        ExecutorService executorService = uo7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || uo7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            uo7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        uo7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(xo7 xo7Var) {
        boolean isTerminated;
        ExecutorService executorService = xo7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || xo7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            xo7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        xo7Var.shutdownNow();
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

    public static void i(pvf pvfVar) {
        boolean isTerminated;
        ExecutorService executorService = pvfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || pvfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            pvfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        pvfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(cwf cwfVar) {
        boolean isTerminated;
        ExecutorService executorService = cwfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || cwfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            cwfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        cwfVar.shutdownNow();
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
