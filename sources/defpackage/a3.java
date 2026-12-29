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

    public static void c(mh3 mh3Var) {
        if ((Build.VERSION.SDK_INT > 23 && mh3Var == ForkJoinPool.commonPool()) || mh3Var.a.isTerminated()) {
            return;
        }
        mh3Var.shutdown();
        throw null;
    }

    public static void d(ms3 ms3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || ms3Var != ForkJoinPool.commonPool()) && !(isTerminated = ms3Var.isTerminated())) {
            ms3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = ms3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        ms3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(fo7 fo7Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || fo7Var != ForkJoinPool.commonPool()) && !(isTerminated = fo7Var.isTerminated())) {
            fo7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = fo7Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        fo7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(to7 to7Var) {
        boolean isTerminated;
        ExecutorService executorService = to7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || to7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            to7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        to7Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void g(wo7 wo7Var) {
        boolean isTerminated;
        ExecutorService executorService = wo7Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || wo7Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            wo7Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        wo7Var.shutdownNow();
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

    public static void i(hii hiiVar) {
        boolean isTerminated;
        ExecutorService executorService = hiiVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || hiiVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            hiiVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        hiiVar.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void j(uii uiiVar) {
        boolean isTerminated;
        ExecutorService executorService = uiiVar.a;
        if ((Build.VERSION.SDK_INT <= 23 || uiiVar != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            uiiVar.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        uiiVar.shutdownNow();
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
