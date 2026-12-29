package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.DtmfSender;
import org.webrtc.EglThread;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class bs3 implements ev3, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, EglThread.ReleaseMonitor, ux4, g05, Vector.TLDeserializer, g1f, qs2, af6, bf6, re, Continuation {
    public final byte a;

    public bs3(byte b) {
        this.a = b;
    }

    public static void c(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static void d(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static void e(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    @Override
    public final o41 a(v41 v41Var) {
        return v41Var.k(false);
    }

    @Override
    public final Object apply(Object obj) {
        uja ujaVar = (uja) obj;
        String r0 = vja.b.r0(ujaVar);
        r0.getClass();
        ujaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = r0.getBytes(am1.a);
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
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final void h(Object obj, dp4 dp4Var) {
        ((fq8) obj).i(new eq8(dp4Var));
    }

    @Override
    public final void invoke(Object obj) {
        fq8 fq8Var = (fq8) obj;
        switch (this.a) {
            case 21:
                fq8Var.G(new o94(2, new qa4(1), 1003));
                return;
            default:
                fq8Var.onRenderedFirstFrame();
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = u54.W2;
        return 0;
    }

    @Override
    public final boolean onRelease(EglThread eglThread) {
        boolean lambda$create$1;
        lambda$create$1 = EglThread.lambda$create$1(eglThread);
        return lambda$create$1;
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        switch (this.a) {
            case 16:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 17:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 18:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                h96 h96Var = ExecutorsRegistrar.a;
                return f7f.a;
        }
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
    public final void u(ze zeVar, int i) {
        zeVar.dismiss();
    }

    public bs3(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void release() {
    }
}
