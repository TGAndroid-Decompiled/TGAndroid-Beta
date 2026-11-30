package defpackage;

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class ru2 implements fd, NativeLifecycleLock.NativeDisposer, w6c, ha6 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        b93.b.getClass();
        return o03.a.R((m03) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final void invoke(Object obj) {
        vj vjVar = (vj) obj;
        switch (this.a) {
            case 17:
                vjVar.getClass();
                return;
            case 18:
                vjVar.getClass();
                return;
            case 19:
                vjVar.getClass();
                return;
            case 20:
                vjVar.getClass();
                return;
            case 21:
                vjVar.getClass();
                return;
            case 22:
                vjVar.getClass();
                return;
            case 23:
                vjVar.getClass();
                return;
            case 24:
                vjVar.getClass();
                return;
            case 25:
                vjVar.getClass();
                return;
            case 26:
                vjVar.getClass();
                return;
            case 27:
                vjVar.getClass();
                return;
            case 28:
                vjVar.getClass();
                return;
            default:
                vjVar.getClass();
                return;
        }
    }

    @Override
    public final void u(id idVar, int i) {
        idVar.dismiss();
    }

    public ru2(byte b) {
        this.a = b;
    }
}
