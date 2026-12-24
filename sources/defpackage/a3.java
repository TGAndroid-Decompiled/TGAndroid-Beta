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

    public static void c(pk3 pk3Var) {
        if ((Build.VERSION.SDK_INT > 23 && pk3Var == ForkJoinPool.commonPool()) || pk3Var.a.isTerminated()) {
            return;
        }
        pk3Var.shutdown();
        throw null;
    }

    public static void d(sv3 sv3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || sv3Var != ForkJoinPool.commonPool()) && !(isTerminated = sv3Var.isTerminated())) {
            sv3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = sv3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        sv3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(hu7 hu7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || hu7Var != ForkJoinPool.commonPool()) && !(isTerminated = hu7Var.isTerminated())) {
            hu7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = hu7Var.awaitTermination(1L, TimeUnit.DAYS);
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

    public static void f(vu7 vu7Var) {
        boolean isTerminated;
        ExecutorService executorService = vu7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || vu7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            vu7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        vu7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(yu7 yu7Var) {
        boolean isTerminated;
        ExecutorService executorService = yu7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || yu7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            yu7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        yu7Var.shutdownNow();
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

    public static void i(z4g z4gVar) {
        boolean isTerminated;
        ExecutorService executorService = z4gVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || z4gVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            z4gVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        z4gVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(m5g m5gVar) {
        boolean isTerminated;
        ExecutorService executorService = m5gVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || m5gVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            m5gVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        m5gVar.shutdownNow();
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
