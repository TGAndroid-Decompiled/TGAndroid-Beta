package defpackage;

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class kp2 implements tbf, rs2, re, NativeLifecycleLock.NativeDisposer, g1f, j55, af6 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        qa3.b.getClass();
        return a23.a.r0((y13) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final List b(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override
    public final void d(hef hefVar) {
        tgg.e("DebugViewShaderProgram", "Exception caught by errorListener.", hefVar);
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final void invoke(Object obj) {
        bl blVar = (bl) obj;
        switch (this.a) {
            case 21:
                blVar.getClass();
                return;
            case 22:
                blVar.getClass();
                return;
            case 23:
                blVar.getClass();
                return;
            case 24:
                blVar.getClass();
                return;
            case 25:
                blVar.getClass();
                return;
            case 26:
                blVar.getClass();
                return;
            case 27:
                blVar.getClass();
                return;
            case 28:
                blVar.getClass();
                return;
            default:
                blVar.getClass();
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        zeVar.dismiss();
    }

    public kp2(byte b) {
        this.a = b;
    }
}
