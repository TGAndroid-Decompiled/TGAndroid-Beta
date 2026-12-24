package defpackage;

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class gs2 implements jyc, nv2, we, NativeLifecycleLock.NativeDisposer, xnc, q95, hl6 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        ud3.b.getClass();
        return c53.a.H0((a53) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void c(v0d v0dVar) {
        j3e.e("DebugViewShaderProgram", "Exception caught by errorListener.", v0dVar);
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
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final void invoke(Object obj) {
        ql qlVar = (ql) obj;
        switch (this.a) {
            case 21:
                qlVar.getClass();
                return;
            case 22:
                qlVar.getClass();
                return;
            case 23:
                qlVar.getClass();
                return;
            case 24:
                qlVar.getClass();
                return;
            case 25:
                qlVar.getClass();
                return;
            case 26:
                qlVar.getClass();
                return;
            case 27:
                qlVar.getClass();
                return;
            case 28:
                qlVar.getClass();
                return;
            default:
                qlVar.getClass();
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        efVar.dismiss();
    }

    public gs2(byte b) {
        this.a = b;
    }
}
