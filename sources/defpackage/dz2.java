package defpackage;

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class dz2 implements NativeLifecycleLock.NativeDisposer, p5c, e96 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        y83.b.getClass();
        return n03.a.O((l03) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final void invoke(Object obj) {
        uj ujVar = (uj) obj;
        switch (this.a) {
            case 15:
                ujVar.getClass();
                return;
            case 16:
                ujVar.getClass();
                return;
            case 17:
                ujVar.getClass();
                return;
            case 18:
                ujVar.getClass();
                return;
            case 19:
                ujVar.getClass();
                return;
            case 20:
                ujVar.getClass();
                return;
            case 21:
                ujVar.getClass();
                return;
            case 22:
                ujVar.getClass();
                return;
            case 23:
                ujVar.getClass();
                return;
            case 24:
                ujVar.getClass();
                return;
            case 25:
                ujVar.getClass();
                return;
            case 26:
                ujVar.getClass();
                return;
            case 27:
                ujVar.getClass();
                return;
            case 28:
                ujVar.getClass();
                return;
            default:
                ujVar.getClass();
                return;
        }
    }

    public dz2(tj tjVar, int i, byte b) {
        this.a = b;
    }

    public dz2(byte b) {
        this.a = b;
    }
}
