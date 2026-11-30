package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.EglThread;
public final class bv3 implements EglThread.ReleaseMonitor, ot4, kv4, Vector.TLDeserializer, p5c, cr2, e96, f96, ed, Continuation, OnFailureListener {
    public final byte a;

    public bv3(byte b) {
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
    public final w21 a(e31 e31Var) {
        return e31Var.k(false);
    }

    @Override
    public final Object apply(Object obj) {
        hca hcaVar = (hca) obj;
        String O = ica.b.O(hcaVar);
        O.getClass();
        hcaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = O.getBytes(mk1.a);
        bytes.getClass();
        return bytes;
    }

    @Override
    public final void b(Object obj, hl4 hl4Var) {
        ((di8) obj).c(new ci8(hl4Var));
    }

    @Override
    public final Object b0(jm2 jm2Var) {
        oj4 lambda$getComponents$0;
        switch (this.a) {
            case 10:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 11:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 12:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            case 13:
                k36 k36Var = ExecutorsRegistrar.a;
                return dbc.a;
            default:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(jm2Var);
                return lambda$getComponents$0;
        }
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final void invoke(Object obj) {
        di8 di8Var = (di8) obj;
        switch (this.a) {
            case 15:
                di8Var.F(new n64(2, new RuntimeException("Player release timed out."), 1003));
                return;
            default:
                di8Var.onRenderedFirstFrame();
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        Integer num = (Integer) obj;
        int i = x24.U2;
        return 0;
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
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
            case 19:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    @Override
    public final void w(hd hdVar, int i) {
        hdVar.dismiss();
    }

    public bv3(Object obj, byte b) {
        this.a = b;
    }
}
