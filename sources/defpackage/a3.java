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

    public static void c(nk3 nk3Var) {
        if ((Build.VERSION.SDK_INT > 23 && nk3Var == ForkJoinPool.commonPool()) || nk3Var.a.isTerminated()) {
            return;
        }
        nk3Var.shutdown();
        throw null;
    }

    public static void d(qv3 qv3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || qv3Var != ForkJoinPool.commonPool()) && !(isTerminated = qv3Var.isTerminated())) {
            qv3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = qv3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        qv3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(tt7 tt7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || tt7Var != ForkJoinPool.commonPool()) && !(isTerminated = tt7Var.isTerminated())) {
            tt7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = tt7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        tt7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(hu7 hu7Var) {
        boolean isTerminated;
        ExecutorService executorService = hu7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || hu7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            hu7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        hu7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(ku7 ku7Var) {
        boolean isTerminated;
        ExecutorService executorService = ku7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || ku7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            ku7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        ku7Var.shutdownNow();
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

    public static void i(q3g q3gVar) {
        boolean isTerminated;
        ExecutorService executorService = q3gVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || q3gVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            q3gVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        q3gVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(d4g d4gVar) {
        boolean isTerminated;
        ExecutorService executorService = d4gVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || d4gVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            d4gVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        d4gVar.shutdownNow();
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
