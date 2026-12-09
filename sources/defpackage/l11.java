package defpackage;

import java.util.Iterator;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import org.webrtc.VideoSource;
public final class l11 implements VideoSink {
    public final byte a;
    public final Object b;

    public l11(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                m11 m11Var = (m11) obj;
                VideoSink incomingVideoSink = m11Var.v.a.getIncomingVideoSink(m11Var.a);
                if (incomingVideoSink != null) {
                    incomingVideoSink.onFrame(videoFrame);
                    return;
                }
                return;
            case 1:
                Iterator it = ((qz9) obj).a.iterator();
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
