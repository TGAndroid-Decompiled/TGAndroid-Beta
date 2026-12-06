package defpackage;

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class iw2 implements td, NativeLifecycleLock.NativeDisposer, qac, pc6 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        ta3.b.getClass();
        return f23.a.z((d23) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final void invoke(Object obj) {
        jk jkVar = (jk) obj;
        switch (this.a) {
            case 17:
                jkVar.getClass();
                return;
            case 18:
                jkVar.getClass();
                return;
            case 19:
                jkVar.getClass();
                return;
            case 20:
                jkVar.getClass();
                return;
            case 21:
                jkVar.getClass();
                return;
            case 22:
                jkVar.getClass();
                return;
            case 23:
                jkVar.getClass();
                return;
            case 24:
                jkVar.getClass();
                return;
            case 25:
                jkVar.getClass();
                return;
            case 26:
                jkVar.getClass();
                return;
            case 27:
                jkVar.getClass();
                return;
            case 28:
                jkVar.getClass();
                return;
            default:
                jkVar.getClass();
                return;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        wdVar.dismiss();
    }

    public iw2(byte b) {
        this.a = b;
    }

    public iw2(ik ikVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
