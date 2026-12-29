package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TurnCustomizer;
public final class cze implements re, xme, yme, c66, Vector.TLDeserializer, i4f, qs2, NativeLifecycleLock.NativeDisposer, g05 {
    public final byte a;

    public cze(byte b) {
        this.a = b;
    }

    public static void e() {
        throw new ClassCastException();
    }

    public static void f(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static void g(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static void h(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static void i(Throwable th) {
        throw new RuntimeException(th);
    }

    public static void m(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override
    public final void a(int i, View view) {
        r0f r0fVar = (r0f) view;
        ShapeDrawable shapeDrawable = r0fVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            r0fVar.m0.invalidateSelf();
        }
    }

    @Override
    public final int b(View view) {
        ShapeDrawable shapeDrawable = ((r0f) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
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
        TurnCustomizer.lambda$dispose$0(j);
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = r8f.W1;
        return 0;
    }

    @Override
    public final void l(Exception exc) {
        ug4.g(exc, true);
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        e4f lambda$getComponents$0;
        e4f lambda$getComponents$1;
        e4f lambda$getComponents$2;
        switch (this.a) {
            case 11:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(vn2Var);
                return lambda$getComponents$0;
            case 12:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(vn2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(vn2Var);
                return lambda$getComponents$2;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 0:
                zeVar.dismiss();
                return;
            default:
                zeVar.dismiss();
                return;
        }
    }

    @Override
    public final void c(Exception exc) {
    }
}
