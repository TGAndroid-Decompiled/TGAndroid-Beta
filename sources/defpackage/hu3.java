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
public final class hu3 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, EglThread.ReleaseMonitor, cw4, py4, Vector.TLDeserializer, kbc, ts2, ud6, vd6, vd, Continuation {
    public final byte a;

    public hu3(byte b) {
        this.a = b;
    }

    public static void c(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static void d(String str) {
        throw new IOException(str);
    }

    public static void e(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static void g(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    @Override
    public final e41 a(m41 m41Var) {
        return m41Var.k(false);
    }

    @Override
    public final Object apply(Object obj) {
        uha uhaVar = (uha) obj;
        String v = vha.b.v(uhaVar);
        v.getClass();
        uhaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = v.getBytes(wl1.a);
        bytes.getClass();
        return bytes;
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
    public final Object e0(ao2 ao2Var) {
        switch (this.a) {
            case 12:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 13:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 14:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                b86 b86Var = ExecutorsRegistrar.a;
                return chc.a;
        }
    }

    @Override
    public final void f(Object obj, tn4 tn4Var) {
        ((co8) obj).e(new bo8(tn4Var));
    }

    @Override
    public final Object h(Object obj) {
        Integer num = (Integer) obj;
        int i = a54.U2;
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        co8 co8Var = (co8) obj;
        switch (this.a) {
            case 17:
                co8Var.F(new n84(2, new RuntimeException("Player release timed out."), 1003));
                return;
            default:
                co8Var.onRenderedFirstFrame();
                return;
        }
    }

    @Override
    public final void m(de deVar, int i) {
        deVar.dismiss();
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
            case 21:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    public hu3(Object obj, byte b) {
        this.a = b;
    }
}
