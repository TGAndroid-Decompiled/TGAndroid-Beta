package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TurnCustomizer;
public final class v8f implements yve, zve, r26, Vector.TLDeserializer, pcf, ar2, NativeLifecycleLock.NativeDisposer, qx4, te, r4g {
    public final byte a;

    public v8f(byte b) {
        this.a = b;
    }

    public static void e() {
        throw new ClassCastException();
    }

    public static void g(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static void h(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static void i(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static void l(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override
    public final InputStream a() {
        return a.b.getResources().openRawResource(2131623998);
    }

    @Override
    public final void b(int i, View view) {
        b9f b9fVar = (b9f) view;
        ShapeDrawable shapeDrawable = b9fVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            b9fVar.m0.invalidateSelf();
        }
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 7:
                return toc.a(inputSerializedData, i, z);
            case 18:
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
    public final int f(View view) {
        ShapeDrawable shapeDrawable = ((b9f) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = ugf.W1;
        return 0;
    }

    @Override
    public final void m(Exception exc) {
        qe4.g(exc, true);
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        lcf lambda$getComponents$0;
        lcf lambda$getComponents$1;
        lcf lambda$getComponents$2;
        switch (this.a) {
            case 9:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(hm2Var);
                return lambda$getComponents$0;
            case 10:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(hm2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(hm2Var);
                return lambda$getComponents$2;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 24:
                bfVar.dismiss();
                return;
            default:
                bfVar.dismiss();
                return;
        }
    }

    @Override
    public final void c(Exception exc) {
    }
}
