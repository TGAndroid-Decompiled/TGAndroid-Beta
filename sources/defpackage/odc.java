package defpackage;

import android.media.AudioRecordingConfiguration;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TurnCustomizer;
public final class odc implements ss2, NativeLifecycleLock.NativeDisposer, Vector.TLDeserializer, ud, h4d {
    public final byte a;

    public odc(byte b) {
        this.a = b;
    }

    public static AudioRecordingConfiguration b(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static void d() {
        throw new ClassCastException();
    }

    public static void e(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static void f(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void g(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static void h(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static void j(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override
    public final InputStream a() {
        return a.b.getResources().openRawResource(2131623998);
    }

    @Override
    public final Object d0(ao2 ao2Var) {
        ldc lambda$getComponents$2;
        lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(ao2Var);
        return lambda$getComponents$2;
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.Int.TLDeserialize(inputSerializedData, i, z);
    }

    @Override
    public final void dispose(long j) {
        TurnCustomizer.lambda$dispose$0(j);
    }

    @Override
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 11:
                ceVar.dismiss();
                return;
            default:
                ceVar.dismiss();
                return;
        }
    }
}
