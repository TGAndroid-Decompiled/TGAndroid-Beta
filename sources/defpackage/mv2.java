package defpackage;

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class mv2 implements fe, NativeLifecycleLock.NativeDisposer, z5c, z96 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        x93.b.getClass();
        return j13.a.P((h13) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final void invoke(Object obj) {
        vk vkVar = (vk) obj;
        switch (this.a) {
            case 17:
                vkVar.getClass();
                return;
            case 18:
                vkVar.getClass();
                return;
            case 19:
                vkVar.getClass();
                return;
            case 20:
                vkVar.getClass();
                return;
            case 21:
                vkVar.getClass();
                return;
            case 22:
                vkVar.getClass();
                return;
            case 23:
                vkVar.getClass();
                return;
            case 24:
                vkVar.getClass();
                return;
            case 25:
                vkVar.getClass();
                return;
            case 26:
                vkVar.getClass();
                return;
            case 27:
                vkVar.getClass();
                return;
            case 28:
                vkVar.getClass();
                return;
            default:
                vkVar.getClass();
                return;
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        ieVar.dismiss();
    }

    public mv2(byte b) {
        this.a = b;
    }
}
