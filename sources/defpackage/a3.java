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

    public static void c(wg3 wg3Var) {
        if ((Build.VERSION.SDK_INT > 23 && wg3Var == ForkJoinPool.commonPool()) || wg3Var.a.isTerminated()) {
            return;
        }
        wg3Var.shutdown();
        throw null;
    }

    public static void d(tr3 tr3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || tr3Var != ForkJoinPool.commonPool()) && !(isTerminated = tr3Var.isTerminated())) {
            tr3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = tr3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        tr3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(ym7 ym7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || ym7Var != ForkJoinPool.commonPool()) && !(isTerminated = ym7Var.isTerminated())) {
            ym7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = ym7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        ym7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(mn7 mn7Var) {
        boolean isTerminated;
        ExecutorService executorService = mn7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || mn7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            mn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        mn7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(pn7 pn7Var) {
        boolean isTerminated;
        ExecutorService executorService = pn7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || pn7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            pn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        pn7Var.shutdownNow();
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

    public static void i(trf trfVar) {
        boolean isTerminated;
        ExecutorService executorService = trfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || trfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            trfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        trfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(gsf gsfVar) {
        boolean isTerminated;
        ExecutorService executorService = gsfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || gsfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            gsfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        gsfVar.shutdownNow();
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
