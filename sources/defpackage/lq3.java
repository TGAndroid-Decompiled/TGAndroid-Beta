package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
import org.webrtc.DtmfSender;
import org.webrtc.EglThread;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class lq3 implements ot3, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, EglThread.ReleaseMonitor, ev4, qx4, Vector.TLDeserializer, q9f, ar2, mb6, nb6, te, Continuation {
    public final byte a;

    public lq3(byte b) {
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
    public final c41 a(j41 j41Var) {
        return j41Var.k(false);
    }

    @Override
    public final Object apply(Object obj) {
        mda mdaVar = (mda) obj;
        String m = nda.b.m(mdaVar);
        m.getClass();
        mdaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = m.getBytes(hl1.a);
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
        return ihc.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final void h(Object obj, rm4 rm4Var) {
        ((ll8) obj).i(new kl8(rm4Var));
    }

    @Override
    public final void invoke(Object obj) {
        ll8 ll8Var = (ll8) obj;
        switch (this.a) {
            case 21:
                ll8Var.F(new n74(2, new p84(1), 1003));
                return;
            default:
                ll8Var.onRenderedFirstFrame();
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = w34.W2;
        return 0;
    }

    @Override
    public final boolean onRelease(EglThread eglThread) {
        boolean lambda$create$1;
        lambda$create$1 = EglThread.lambda$create$1(eglThread);
        return lambda$create$1;
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        switch (this.a) {
            case 16:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 17:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 18:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                w56 w56Var = ExecutorsRegistrar.a;
                return kff.a;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        bfVar.dismiss();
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

    public lq3(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void release() {
    }
}
