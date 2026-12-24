package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_videomessage;
public abstract class o5a {
    public static File a(fi7 fi7Var, File file, AtomicBoolean atomicBoolean, kyc kycVar) {
        int i;
        n7a n7aVar;
        n7a n7aVar2;
        if (fi7Var != null && fi7Var.s4() && fi7Var.n2() != null && file.exists()) {
            long[] d = sif.d(file);
            if (d != null) {
                i = (int) d[0];
            } else {
                i = 0;
            }
            if (i > 0) {
                TL_videomessage.TL_videoMessageDisplayMetadata n2 = fi7Var.n2();
                if (i <= 0) {
                    i = 30;
                }
                TLRPC.TL_documentAttributeVideo U1 = fi7.U1(fi7Var.I0());
                if (n2 != null && U1 != null) {
                    n7aVar2 = n7a.c(n2, U1.w, U1.h, i);
                } else {
                    n7aVar2 = null;
                }
                n7aVar = n7aVar2;
            } else {
                n7aVar = null;
            }
            if (n7aVar != null) {
                File file2 = new File(cn.F0(), "round_export_" + fi7Var.I0().id + "_" + System.nanoTime() + ".mp4");
                HandlerThread handlerThread = new HandlerThread("RoundVideoExport");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                CountDownLatch countDownLatch = new CountDownLatch(1);
                boolean[] zArr = new boolean[1];
                ync[] yncVarArr = new ync[1];
                handler.post(new cg5(file, n7aVar, yncVarArr, handlerThread, zArr, countDownLatch, file2, handler, new m5a(yncVarArr, countDownLatch, atomicBoolean, kycVar, new Object(), handler), (byte) 4));
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                    handler.post(new hy9(yncVarArr, (byte) 9));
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
