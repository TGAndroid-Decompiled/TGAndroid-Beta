package defpackage;

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class lw2 implements ud, NativeLifecycleLock.NativeDisposer, ebc, td6 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        wa3.b.getClass();
        return i23.a.k((g23) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final void invoke(Object obj) {
        ok okVar = (ok) obj;
        switch (this.a) {
            case 17:
                okVar.getClass();
                return;
            case 18:
                okVar.getClass();
                return;
            case 19:
                okVar.getClass();
                return;
            case 20:
                okVar.getClass();
                return;
            case 21:
                okVar.getClass();
                return;
            case 22:
                okVar.getClass();
                return;
            case 23:
                okVar.getClass();
                return;
            case 24:
                okVar.getClass();
                return;
            case 25:
                okVar.getClass();
                return;
            case 26:
                okVar.getClass();
                return;
            case 27:
                okVar.getClass();
                return;
            case 28:
                okVar.getClass();
                return;
            default:
                okVar.getClass();
                return;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        ceVar.dismiss();
    }

    public lw2(byte b) {
        this.a = b;
    }
}
