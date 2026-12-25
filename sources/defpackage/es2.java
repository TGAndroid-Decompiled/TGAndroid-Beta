package defpackage;

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class es2 implements bxc, lv2, we, NativeLifecycleLock.NativeDisposer, pmc, o95, fl6 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        sd3.b.getClass();
        return a53.a.H0((y43) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void c(jzc jzcVar) {
        b2e.e("DebugViewShaderProgram", "Exception caught by errorListener.", jzcVar);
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
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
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

    public es2(byte b) {
        this.a = b;
    }
}
