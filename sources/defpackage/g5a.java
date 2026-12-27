package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public abstract class g5a {
    public static File a(vh7 vh7Var, File file, AtomicBoolean atomicBoolean, qhe qheVar) {
        int i;
        g7a g7aVar;
        g7a g7aVar2;
        if (vh7Var != null && vh7Var.s4() && vh7Var.n2() != null && file.exists()) {
            long[] d = z1h.d(file);
            if (d != null) {
                i = (int) d[0];
            } else {
                i = 0;
            }
            if (i > 0) {
                dgc n2 = vh7Var.n2();
                if (i <= 0) {
                    i = 30;
                }
                TLRPC.TL_documentAttributeVideo U1 = vh7.U1(vh7Var.I0());
                if (n2 != null && U1 != null) {
                    g7aVar2 = g7a.c(n2, U1.w, U1.h, i);
                } else {
                    g7aVar2 = null;
                }
                g7aVar = g7aVar2;
            } else {
                g7aVar = null;
            }
            if (g7aVar != null) {
                File file2 = new File(an.F0(), "round_export_" + vh7Var.I0().id + "_" + System.nanoTime() + ".mp4");
                HandlerThread handlerThread = new HandlerThread("RoundVideoExport");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                CountDownLatch countDownLatch = new CountDownLatch(1);
                boolean[] zArr = new boolean[1];
                c7e[] c7eVarArr = new c7e[1];
                handler.post(new vf5(file, g7aVar, c7eVarArr, handlerThread, zArr, countDownLatch, file2, handler, new e5a(c7eVarArr, countDownLatch, atomicBoolean, qheVar, new Object(), handler), (byte) 4));
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                    handler.post(new ay9(c7eVarArr, (byte) 9));
                    Thread.currentThread().interrupt();
                }
                handlerThread.quitSafely();
                if (!zArr[0]) {
                    file2.delete();
                    return null;
                }
                return file2;
            }
        }
        return null;
    }
}
