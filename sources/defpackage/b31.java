package defpackage;

import java.util.Iterator;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import org.webrtc.VideoSource;
public final class b31 implements VideoSink {
    public final byte a;
    public final Object b;

    public b31(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c31 c31Var = (c31) obj;
                VideoSink incomingVideoSink = c31Var.v.a.getIncomingVideoSink(c31Var.a);
                if (incomingVideoSink != null) {
                    incomingVideoSink.onFrame(videoFrame);
                    return;
                }
                return;
            case 1:
                Iterator it = ((t9a) obj).a.iterator();
                while (it.hasNext()) {
                    ((VideoSink) it.next()).onFrame(videoFrame);
                }
                return;
            default:
                ((VideoSource) obj).lambda$setVideoProcessor$3(videoFrame);
                return;
        }
    }
}
