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
public final class nfc implements qfc, et2, NativeLifecycleLock.NativeDisposer, Vector.TLDeserializer, vd, k6d {
    public final byte a;

    public nfc(byte b) {
        this.a = b;
    }

    public static AudioRecordingConfiguration b(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static void e() {
        throw new ClassCastException();
    }

    public static void f(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static void g(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void h(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static void i(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static void k(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override
    public final Object H(mo2 mo2Var) {
        lfc lambda$getComponents$0;
        lfc lambda$getComponents$1;
        lfc lambda$getComponents$2;
        switch (this.a) {
            case 1:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(mo2Var);
                return lambda$getComponents$0;
            case 2:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(mo2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(mo2Var);
                return lambda$getComponents$2;
        }
    }

    @Override
    public final InputStream a() {
        return a.b.getResources().openRawResource(2131623998);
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
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 14:
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void d(Exception exc) {
    }
}
