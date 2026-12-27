package defpackage;
public final class uje {
    public static final uje e = new uje(-1, -1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public uje(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof uje) {
                uje ujeVar = (uje) obj;
                if (this.a == ujeVar.a && this.b == ujeVar.b && this.c == ujeVar.c && this.d == ujeVar.d) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((((((((((((((((217 + this.a) * 31) + 1) * 31) - 1) * 31) - 1) * 31) + 1065353216) * 31) - 1) * 31) - 1) * 961) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "VideoEncoderSettings{bitrate=" + this.a + ", bitrateMode=1, profile=-1, level=-1, iFrameIntervalSeconds=1.0, operatingRate=-1, priority=-1, repeatPreviousFrameIntervalUs=-1, maxBFrames=" + this.b + ", numNonBidirectionalTemporalLayers=" + this.c + ", numBidirectionalTemporalLayers=" + this.d + '}';
    }
}
