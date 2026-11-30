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

    public static void c(ke3 ke3Var) {
        if ((Build.VERSION.SDK_INT > 23 && ke3Var == ForkJoinPool.commonPool()) || ke3Var.a.isTerminated()) {
            return;
        }
        ke3Var.shutdown();
        throw null;
    }

    public static void d(gp3 gp3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || gp3Var != ForkJoinPool.commonPool()) && !(isTerminated = gp3Var.isTerminated())) {
            gp3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = gp3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        gp3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(th7 th7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || th7Var != ForkJoinPool.commonPool()) && !(isTerminated = th7Var.isTerminated())) {
            th7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = th7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        th7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(ii7 ii7Var) {
        boolean isTerminated;
        ExecutorService executorService = ii7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || ii7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            ii7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        ii7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(li7 li7Var) {
        boolean isTerminated;
        ExecutorService executorService = li7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || li7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            li7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        li7Var.shutdownNow();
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

    public static void i(akf akfVar) {
        boolean isTerminated;
        ExecutorService executorService = akfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || akfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            akfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        akfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(nkf nkfVar) {
        boolean isTerminated;
        ExecutorService executorService = nkfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || nkfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            nkfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        nkfVar.shutdownNow();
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
