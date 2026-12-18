package defpackage;

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class dr2 implements xvc, ku2, wd, NativeLifecycleLock.NativeDisposer, tlc, h85, yj6 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        qc3.b.getClass();
        return z33.a.B0((x33) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void c(kyc kycVar) {
        v0e.e("DebugViewShaderProgram", "Exception caught by errorListener.", kycVar);
    }

    @Override
    public final List d(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final void invoke(Object obj) {
        qk qkVar = (qk) obj;
        switch (this.a) {
            case 21:
                qkVar.getClass();
                return;
            case 22:
                qkVar.getClass();
                return;
            case 23:
                qkVar.getClass();
                return;
            case 24:
                qkVar.getClass();
                return;
            case 25:
                qkVar.getClass();
                return;
            case 26:
                qkVar.getClass();
                return;
            case 27:
                qkVar.getClass();
                return;
            case 28:
                qkVar.getClass();
                return;
            default:
                qkVar.getClass();
                return;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        eeVar.dismiss();
    }

    public dr2(byte b) {
        this.a = b;
    }

    public dr2(pk pkVar, String str, long j, long j2) {
        this.a = (byte) 27;
    }
}
