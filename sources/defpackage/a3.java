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

    public static void c(hf3 hf3Var) {
        if ((Build.VERSION.SDK_INT > 23 && hf3Var == ForkJoinPool.commonPool()) || hf3Var.a.isTerminated()) {
            return;
        }
        hf3Var.shutdown();
        throw null;
    }

    public static void d(cq3 cq3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || cq3Var != ForkJoinPool.commonPool()) && !(isTerminated = cq3Var.isTerminated())) {
            cq3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = cq3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        cq3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(wj7 wj7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || wj7Var != ForkJoinPool.commonPool()) && !(isTerminated = wj7Var.isTerminated())) {
            wj7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = wj7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        wj7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(lk7 lk7Var) {
        boolean isTerminated;
        ExecutorService executorService = lk7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || lk7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            lk7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        lk7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(ok7 ok7Var) {
        boolean isTerminated;
        ExecutorService executorService = ok7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || ok7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            ok7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        ok7Var.shutdownNow();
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

    public static void i(rmf rmfVar) {
        boolean isTerminated;
        ExecutorService executorService = rmfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || rmfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            rmfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        rmfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(enf enfVar) {
        boolean isTerminated;
        ExecutorService executorService = enfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || enfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            enfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        enfVar.shutdownNow();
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
