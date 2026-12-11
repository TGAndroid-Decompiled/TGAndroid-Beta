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
public final class fu3 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, EglThread.ReleaseMonitor, aw4, ny4, Vector.TLDeserializer, ebc, ss2, td6, ud6, ud, Continuation {
    public final byte a;

    public fu3(byte b) {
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
        mha mhaVar = (mha) obj;
        String k = nha.b.k(mhaVar);
        k.getClass();
        mhaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = k.getBytes(tl1.a);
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
    public final Object d0(ao2 ao2Var) {
        switch (this.a) {
            case 12:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 13:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 14:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                z76 z76Var = ExecutorsRegistrar.a;
                return qgc.a;
        }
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
    public final void f(Object obj, sn4 sn4Var) {
        ((sn8) obj).e(new rn8(sn4Var));
    }

    @Override
    public final void invoke(Object obj) {
        sn8 sn8Var = (sn8) obj;
        switch (this.a) {
            case 17:
                sn8Var.F(new m84(2, new RuntimeException("Player release timed out."), 1003));
                return;
            default:
                sn8Var.onRenderedFirstFrame();
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        Integer num = (Integer) obj;
        int i = y44.U2;
        return 0;
    }

    @Override
    public final boolean onRelease(EglThread eglThread) {
        boolean lambda$create$1;
        lambda$create$1 = EglThread.lambda$create$1(eglThread);
        return lambda$create$1;
    }

    @Override
    public final void p(ce ceVar, int i) {
        ceVar.dismiss();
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

    public fu3(Object obj, byte b) {
        this.a = b;
    }
}
