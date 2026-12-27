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

    public static void c(gk3 gk3Var) {
        if ((Build.VERSION.SDK_INT > 23 && gk3Var == ForkJoinPool.commonPool()) || gk3Var.a.isTerminated()) {
            return;
        }
        gk3Var.shutdown();
        throw null;
    }

    public static void d(mv3 mv3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || mv3Var != ForkJoinPool.commonPool()) && !(isTerminated = mv3Var.isTerminated())) {
            mv3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = mv3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        mv3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(du7 du7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || du7Var != ForkJoinPool.commonPool()) && !(isTerminated = du7Var.isTerminated())) {
            du7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = du7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        du7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(ru7 ru7Var) {
        boolean isTerminated;
        ExecutorService executorService = ru7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || ru7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            ru7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        ru7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(uu7 uu7Var) {
        boolean isTerminated;
        ExecutorService executorService = uu7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || uu7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            uu7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        uu7Var.shutdownNow();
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

    public static void i(foh fohVar) {
        boolean isTerminated;
        ExecutorService executorService = fohVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || fohVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            fohVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        fohVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(soh sohVar) {
        boolean isTerminated;
        ExecutorService executorService = sohVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || sohVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            sohVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        sohVar.shutdownNow();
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
