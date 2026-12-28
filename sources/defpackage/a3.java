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

    public static void c(lh3 lh3Var) {
        if ((Build.VERSION.SDK_INT > 23 && lh3Var == ForkJoinPool.commonPool()) || lh3Var.a.isTerminated()) {
            return;
        }
        lh3Var.shutdown();
        throw null;
    }

    public static void d(ls3 ls3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || ls3Var != ForkJoinPool.commonPool()) && !(isTerminated = ls3Var.isTerminated())) {
            ls3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = ls3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        ls3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(an7 an7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || an7Var != ForkJoinPool.commonPool()) && !(isTerminated = an7Var.isTerminated())) {
            an7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = an7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        an7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(on7 on7Var) {
        boolean isTerminated;
        ExecutorService executorService = on7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || on7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            on7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        on7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(rn7 rn7Var) {
        boolean isTerminated;
        ExecutorService executorService = rn7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || rn7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            rn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        rn7Var.shutdownNow();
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

    public static void i(nei neiVar) {
        boolean isTerminated;
        ExecutorService executorService = neiVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || neiVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            neiVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        neiVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(afi afiVar) {
        boolean isTerminated;
        ExecutorService executorService = afiVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || afiVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            afiVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        afiVar.shutdownNow();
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
