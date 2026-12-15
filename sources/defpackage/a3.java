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

    public static void d(wr3 wr3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || wr3Var != ForkJoinPool.commonPool()) && !(isTerminated = wr3Var.isTerminated())) {
            wr3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = wr3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        wr3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(cn7 cn7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || cn7Var != ForkJoinPool.commonPool()) && !(isTerminated = cn7Var.isTerminated())) {
            cn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = cn7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        cn7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(qn7 qn7Var) {
        boolean isTerminated;
        ExecutorService executorService = qn7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || qn7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            qn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        qn7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(tn7 tn7Var) {
        boolean isTerminated;
        ExecutorService executorService = tn7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || tn7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            tn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        tn7Var.shutdownNow();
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

    public static void i(fsf fsfVar) {
        boolean isTerminated;
        ExecutorService executorService = fsfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || fsfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            fsfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        fsfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(ssf ssfVar) {
        boolean isTerminated;
        ExecutorService executorService = ssfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || ssfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            ssfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        ssfVar.shutdownNow();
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
