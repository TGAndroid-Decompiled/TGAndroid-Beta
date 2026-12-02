package defpackage;

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class dw2 implements md, NativeLifecycleLock.NativeDisposer, w8c, zb6 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        oa3.b.getClass();
        return a23.a.P((y13) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final void invoke(Object obj) {
        ck ckVar = (ck) obj;
        switch (this.a) {
            case 17:
                ckVar.getClass();
                return;
            case 18:
                ckVar.getClass();
                return;
            case 19:
                ckVar.getClass();
                return;
            case 20:
                ckVar.getClass();
                return;
            case 21:
                ckVar.getClass();
                return;
            case 22:
                ckVar.getClass();
                return;
            case 23:
                ckVar.getClass();
                return;
            case 24:
                ckVar.getClass();
                return;
            case 25:
                ckVar.getClass();
                return;
            case 26:
                ckVar.getClass();
                return;
            case 27:
                ckVar.getClass();
                return;
            case 28:
                ckVar.getClass();
                return;
            default:
                ckVar.getClass();
                return;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        pdVar.dismiss();
    }

    public dw2(byte b) {
        this.a = b;
    }

    public dw2(bk bkVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
