package defpackage;

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class jp2 implements c8f, qs2, re, NativeLifecycleLock.NativeDisposer, dye, i55, we6 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        pa3.b.getClass();
        return z13.a.t0((x13) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final List b(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override
    public final void d(laf lafVar) {
        cdg.e("DebugViewShaderProgram", "Exception caught by errorListener.", lafVar);
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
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

    public jp2(byte b) {
        this.a = b;
    }

    public jp2(al alVar, String str, long j, long j2) {
        this.a = (byte) 27;
    }
}
