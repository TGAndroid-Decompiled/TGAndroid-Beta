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

    public static void c(lg3 lg3Var) {
        if ((Build.VERSION.SDK_INT > 23 && lg3Var == ForkJoinPool.commonPool()) || lg3Var.a.isTerminated()) {
            return;
        }
        lg3Var.shutdown();
        throw null;
    }

    public static void d(gr3 gr3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || gr3Var != ForkJoinPool.commonPool()) && !(isTerminated = gr3Var.isTerminated())) {
            gr3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = gr3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        gr3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(om7 om7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || om7Var != ForkJoinPool.commonPool()) && !(isTerminated = om7Var.isTerminated())) {
            om7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = om7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        om7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(cn7 cn7Var) {
        boolean isTerminated;
        ExecutorService executorService = cn7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || cn7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            cn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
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

    public static void g(fn7 fn7Var) {
        boolean isTerminated;
        ExecutorService executorService = fn7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || fn7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            fn7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        fn7Var.shutdownNow();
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

    public static void i(iqf iqfVar) {
        boolean isTerminated;
        ExecutorService executorService = iqfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || iqfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            iqfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        iqfVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(vqf vqfVar) {
        boolean isTerminated;
        ExecutorService executorService = vqfVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || vqfVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            vqfVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        vqfVar.shutdownNow();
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
