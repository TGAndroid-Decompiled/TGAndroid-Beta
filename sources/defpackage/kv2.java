package defpackage;

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class kv2 implements ed, NativeLifecycleLock.NativeDisposer, y7c, fb6 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        v93.b.getClass();
        return h13.a.N((f13) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final void invoke(Object obj) {
        uj ujVar = (uj) obj;
        switch (this.a) {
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

    @Override
    public final void r(hd hdVar, int i) {
        hdVar.dismiss();
    }

    public kv2(byte b) {
        this.a = b;
    }
}
