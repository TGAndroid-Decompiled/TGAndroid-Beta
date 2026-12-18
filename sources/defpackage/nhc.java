package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.media.AudioRecordingConfiguration;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TurnCustomizer;
public final class nhc implements wd, j7c, k7c, ya6, Vector.TLDeserializer, joc, ju2, NativeLifecycleLock.NativeDisposer, h35, wgd {
    public final byte a;

    public nhc(byte b) {
        this.a = b;
    }

    public static AudioRecordingConfiguration b(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static void g() {
        throw new ClassCastException();
    }

    public static void h(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static void i(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void k(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static void l(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static void n(Throwable th) {
        throw new RuntimeException(th);
    }

    public static void q(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override
    public final InputStream a() {
        return a.b.getResources().openRawResource(2131623998);
    }

    @Override
    public final void d(int i, View view) {
        elc elcVar = (elc) view;
        ShapeDrawable shapeDrawable = elcVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            elcVar.m0.invalidateSelf();
        }
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 6:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            default:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final void dispose(long j) {
        TurnCustomizer.lambda$dispose$0(j);
    }

    @Override
    public final int f(View view) {
        ShapeDrawable shapeDrawable = ((elc) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override
    public final void j(Exception exc) {
        pj4.g(exc, true);
    }

    @Override
    public final Object m(Object obj) {
        Integer num = (Integer) obj;
        int i = wsc.W1;
        return 0;
    }

    @Override
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 0:
                eeVar.dismiss();
                return;
            case 1:
                eeVar.dismiss();
                return;
            case 22:
                eeVar.dismiss();
                return;
            default:
                eeVar.dismiss();
                return;
        }
    }

    @Override
    public final Object x(pp2 pp2Var) {
        foc lambda$getComponents$0;
        foc lambda$getComponents$1;
        foc lambda$getComponents$2;
        switch (this.a) {
            case 8:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(pp2Var);
                return lambda$getComponents$0;
            case 9:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(pp2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(pp2Var);
                return lambda$getComponents$2;
        }
    }

    @Override
    public final void c(Exception exc) {
    }
}
