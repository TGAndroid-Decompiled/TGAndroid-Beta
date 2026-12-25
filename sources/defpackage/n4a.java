package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_videomessage;
public abstract class n4a {
    public static File a(qh7 qh7Var, File file, AtomicBoolean atomicBoolean, cxc cxcVar) {
        int i;
        n6a n6aVar;
        n6a n6aVar2;
        if (qh7Var != null && qh7Var.s4() && qh7Var.n2() != null && file.exists()) {
            long[] d = khf.d(file);
            if (d != null) {
                i = (int) d[0];
            } else {
                i = 0;
            }
            if (i > 0) {
                TL_videomessage.TL_videoMessageDisplayMetadata n2 = qh7Var.n2();
                if (i <= 0) {
                    i = 30;
                }
                TLRPC.TL_documentAttributeVideo U1 = qh7.U1(qh7Var.I0());
                if (n2 != null && U1 != null) {
                    n6aVar2 = n6a.c(n2, U1.w, U1.h, i);
                } else {
                    n6aVar2 = null;
                }
                n6aVar = n6aVar2;
            } else {
                n6aVar = null;
            }
            if (n6aVar != null) {
                File file2 = new File(cn.F0(), "round_export_" + qh7Var.I0().id + "_" + System.nanoTime() + ".mp4");
                HandlerThread handlerThread = new HandlerThread("RoundVideoExport");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                CountDownLatch countDownLatch = new CountDownLatch(1);
                boolean[] zArr = new boolean[1];
                qmc[] qmcVarArr = new qmc[1];
                handler.post(new yf5(file, n6aVar, qmcVarArr, handlerThread, zArr, countDownLatch, file2, handler, new l4a(qmcVarArr, countDownLatch, atomicBoolean, cxcVar, new Object(), handler), (byte) 4));
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                    handler.post(new ov9(qmcVarArr, (byte) 11));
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
