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
public final class js3 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, EglThread.ReleaseMonitor, tt4, fw4, Vector.TLDeserializer, w6c, dr2, ha6, ia6, fd, Continuation {
    public final byte a;

    public js3(byte b) {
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
    public final void a(Object obj, ml4 ml4Var) {
        ((lj8) obj).c(new kj8(ml4Var));
    }

    @Override
    public final Object apply(Object obj) {
        nda ndaVar = (nda) obj;
        String R = oda.b.R(ndaVar);
        R.getClass();
        ndaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = R.getBytes(mk1.a);
        bytes.getClass();
        return bytes;
    }

    @Override
    public final w21 b(e31 e31Var) {
        return e31Var.k(false);
    }

    @Override
    public final Object b0(km2 km2Var) {
        switch (this.a) {
            case 12:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 13:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 14:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                n46 n46Var = ExecutorsRegistrar.a;
                return kcc.a;
        }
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
        lj8 lj8Var = (lj8) obj;
        switch (this.a) {
            case 17:
                lj8Var.F(new p64(2, new RuntimeException("Player release timed out."), 1003));
                return;
            default:
                lj8Var.onRenderedFirstFrame();
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = a34.U2;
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
            case 21:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    @Override
    public final void u(id idVar, int i) {
        idVar.dismiss();
    }

    public js3(Object obj, byte b) {
        this.a = b;
    }
}
