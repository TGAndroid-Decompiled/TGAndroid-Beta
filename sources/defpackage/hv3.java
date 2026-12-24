package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.DtmfSender;
import org.webrtc.EglThread;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class hv3 implements ky3, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, EglThread.ReleaseMonitor, z15, l45, Vector.TLDeserializer, xnc, mv2, hl6, il6, we, Continuation {
    public final byte a;

    public hv3(byte b) {
        this.a = b;
    }

    public static void c(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static void e(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static void f(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    @Override
    public final w51 a(d61 d61Var) {
        return d61Var.k(false);
    }

    @Override
    public final Object apply(Object obj) {
        qsa qsaVar = (qsa) obj;
        String H0 = rsa.b.H0(qsaVar);
        H0.getClass();
        qsaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = H0.getBytes(qn1.a);
        bytes.getClass();
        return bytes;
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$canInsertDtmf$0;
        String lambda$tones$2;
        Integer lambda$duration$3;
        Integer lambda$interToneGap$4;
        switch (this.a) {
            case 2:
                lambda$canInsertDtmf$0 = DtmfSender.lambda$canInsertDtmf$0(j);
                return lambda$canInsertDtmf$0;
            case 3:
                lambda$tones$2 = DtmfSender.lambda$tones$2(j);
                return lambda$tones$2;
            case 4:
                lambda$duration$3 = DtmfSender.lambda$duration$3(j);
                return lambda$duration$3;
            default:
                lambda$interToneGap$4 = DtmfSender.lambda$interToneGap$4(j);
                return lambda$interToneGap$4;
        }
    }

    @Override
    public final void d(Object obj, ht4 ht4Var) {
        ((cx8) obj).d(new bx8(ht4Var));
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final void invoke(Object obj) {
        cx8 cx8Var = (cx8) obj;
        switch (this.a) {
            case 21:
                cx8Var.G(new jd4(2, new le4(1), 1003));
                return;
            default:
                cx8Var.onRenderedFirstFrame();
                return;
        }
    }

    @Override
    public final Object l(Object obj) {
        Integer num = (Integer) obj;
        int i = p94.W2;
        return 0;
    }

    @Override
    public final boolean onRelease(EglThread eglThread) {
        boolean lambda$create$1;
        lambda$create$1 = EglThread.lambda$create$1(eglThread);
        return lambda$create$1;
    }

    @Override
    public final Object then(Task task) {
        int i;
        switch (this.a) {
            case 25:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    @Override
    public final Object w(rq2 rq2Var) {
        switch (this.a) {
            case 16:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 17:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 18:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                nf6 nf6Var = ExecutorsRegistrar.a;
                return rtc.a;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        efVar.dismiss();
    }

    public hv3(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void release() {
    }
}
