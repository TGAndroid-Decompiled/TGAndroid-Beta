package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;
import org.webrtc.TurnCustomizer;
public final class qac implements NativeLifecycleLock.NativeDisposer, we, c8c, d8c, dc6, Vector.TLDeserializer, gpc, kv2, j45 {
    public final byte a;

    public qac(byte b) {
        this.a = b;
    }

    public static void e() {
        throw new IllegalStateException();
    }

    public static void f(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static void g(String str) {
        throw new IllegalStateException(str);
    }

    public static void h(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static void i(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static void k(Throwable th) {
        throw new RuntimeException(th);
    }

    public static void n() {
        throw new ClassCastException();
    }

    public static void o(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override
    public final void a(int i, View view) {
        amc amcVar = (amc) view;
        ShapeDrawable shapeDrawable = amcVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            amcVar.m0.invalidateSelf();
        }
    }

    @Override
    public final int d(View view) {
        ShapeDrawable shapeDrawable = ((amc) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 9:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
            default:
                return Vector.Long.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final void dispose(long j) {
        switch (this.a) {
            case 2:
                TimestampAligner.lambda$dispose$1(j);
                return;
            default:
                TurnCustomizer.lambda$dispose$0(j);
                return;
        }
    }

    @Override
    public final void j(Exception exc) {
        rk4.g(exc, true);
    }

    @Override
    public final Object l(Object obj) {
        Integer num = (Integer) obj;
        int i = vtc.W1;
        return 0;
    }

    @Override
    public final Object w(pq2 pq2Var) {
        cpc lambda$getComponents$0;
        cpc lambda$getComponents$1;
        cpc lambda$getComponents$2;
        switch (this.a) {
            case 11:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(pq2Var);
                return lambda$getComponents$0;
            case 12:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(pq2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(pq2Var);
                return lambda$getComponents$2;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 3:
                efVar.dismiss();
                return;
            case 4:
                efVar.dismiss();
                return;
            default:
                efVar.dismiss();
                return;
        }
    }

    @Override
    public final void c(Exception exc) {
    }
}
