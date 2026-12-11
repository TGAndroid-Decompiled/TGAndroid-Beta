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

    public static void c(kg3 kg3Var) {
        if ((Build.VERSION.SDK_INT > 23 && kg3Var == ForkJoinPool.commonPool()) || kg3Var.a.isTerminated()) {
            return;
        }
        kg3Var.shutdown();
        throw null;
    }

    public static void d(fr3 fr3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || fr3Var != ForkJoinPool.commonPool()) && !(isTerminated = fr3Var.isTerminated())) {
            fr3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = fr3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        fr3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(bm7 bm7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || bm7Var != ForkJoinPool.commonPool()) && !(isTerminated = bm7Var.isTerminated())) {
            bm7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = bm7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        bm7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(pm7 pm7Var) {
        boolean isTerminated;
        ExecutorService executorService = pm7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || pm7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            pm7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        pm7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(sm7 sm7Var) {
        boolean isTerminated;
        ExecutorService executorService = sm7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || sm7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            sm7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        sm7Var.shutdownNow();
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

    public static void i(aqf aqfVar) {
        boolean isTerminated;
        ExecutorService executorService = aqfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || aqfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            aqfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        aqfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(nqf nqfVar) {
        boolean isTerminated;
        ExecutorService executorService = nqfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || nqfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            nqfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        nqfVar.shutdownNow();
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
