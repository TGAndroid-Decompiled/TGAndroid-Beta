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

    public static void c(lj3 lj3Var) {
        if ((Build.VERSION.SDK_INT > 23 && lj3Var == ForkJoinPool.commonPool()) || lj3Var.a.isTerminated()) {
            return;
        }
        lj3Var.shutdown();
        throw null;
    }

    public static void d(lu3 lu3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || lu3Var != ForkJoinPool.commonPool()) && !(isTerminated = lu3Var.isTerminated())) {
            lu3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = lu3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        lu3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(vs7 vs7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || vs7Var != ForkJoinPool.commonPool()) && !(isTerminated = vs7Var.isTerminated())) {
            vs7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = vs7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        vs7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(jt7 jt7Var) {
        boolean isTerminated;
        ExecutorService executorService = jt7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || jt7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            jt7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        jt7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(mt7 mt7Var) {
        boolean isTerminated;
        ExecutorService executorService = mt7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || mt7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            mt7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        mt7Var.shutdownNow();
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

    public static void i(n2g n2gVar) {
        boolean isTerminated;
        ExecutorService executorService = n2gVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || n2gVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            n2gVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        n2gVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(a3g a3gVar) {
        boolean isTerminated;
        ExecutorService executorService = a3gVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || a3gVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            a3gVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        a3gVar.shutdownNow();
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
