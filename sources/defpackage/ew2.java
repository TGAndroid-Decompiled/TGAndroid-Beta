package defpackage;

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class ew2 implements nd, NativeLifecycleLock.NativeDisposer, w8c, ac6 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        pa3.b.getClass();
        return b23.a.P((z13) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final void invoke(Object obj) {
        dk dkVar = (dk) obj;
        switch (this.a) {
            case 17:
                dkVar.getClass();
                return;
            case 18:
                dkVar.getClass();
                return;
            case 19:
                dkVar.getClass();
                return;
            case 20:
                dkVar.getClass();
                return;
            case 21:
                dkVar.getClass();
                return;
            case 22:
                dkVar.getClass();
                return;
            case 23:
                dkVar.getClass();
                return;
            case 24:
                dkVar.getClass();
                return;
            case 25:
                dkVar.getClass();
                return;
            case 26:
                dkVar.getClass();
                return;
            case 27:
                dkVar.getClass();
                return;
            case 28:
                dkVar.getClass();
                return;
            default:
                dkVar.getClass();
                return;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        qdVar.dismiss();
    }

    public ew2(byte b) {
        this.a = b;
    }

    public ew2(ck ckVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
