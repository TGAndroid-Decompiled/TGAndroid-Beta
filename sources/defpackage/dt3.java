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
public final class dt3 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, EglThread.ReleaseMonitor, pu4, bx4, Vector.TLDeserializer, d8c, wr2, fb6, gb6, ed, Continuation {
    public final byte a;

    public dt3(byte b) {
        this.a = b;
    }

    public static void d(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static void e(String str) {
        throw new IOException(str);
    }

    public static void f(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static void g(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    @Override
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 12:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 13:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 14:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                k56 k56Var = ExecutorsRegistrar.a;
                return rdc.a;
        }
    }

    @Override
    public final h31 a(p31 p31Var) {
        return p31Var.k(false);
    }

    @Override
    public final Object apply(Object obj) {
        sea seaVar = (sea) obj;
        String N = tea.b.N(seaVar);
        N.getClass();
        seaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = N.getBytes(yk1.a);
        bytes.getClass();
        return bytes;
    }

    @Override
    public final void b(Object obj, jm4 jm4Var) {
        ((rk8) obj).c(new qk8(jm4Var));
    }

    @Override
    public final Object call(long j) {
        Integer lambda$interToneGap$4;
        lambda$interToneGap$4 = DtmfSender.lambda$interToneGap$4(j);
        return lambda$interToneGap$4;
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
        rk8 rk8Var = (rk8) obj;
        switch (this.a) {
            case 17:
                rk8Var.F(new k74(2, new RuntimeException("Player release timed out."), 1003));
                return;
            default:
                rk8Var.onRenderedFirstFrame();
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        Integer num = (Integer) obj;
        int i = w34.U2;
        return 0;
    }

    @Override
    public final boolean onRelease(EglThread eglThread) {
        boolean lambda$create$1;
        lambda$create$1 = EglThread.lambda$create$1(eglThread);
        return lambda$create$1;
    }

    @Override
    public final void r(hd hdVar, int i) {
        hdVar.dismiss();
    }

    @Override
    public final Object then(Task task) {
        int i;
        switch (this.a) {
            case 21:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    public dt3(Object obj, byte b) {
        this.a = b;
    }
}
