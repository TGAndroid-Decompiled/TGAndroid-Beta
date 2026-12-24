package defpackage;
public final class p0d {
    public static final p0d e = new p0d(-1, -1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public p0d(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p0d) {
                p0d p0dVar = (p0d) obj;
                if (this.a == p0dVar.a && this.b == p0dVar.b && this.c == p0dVar.c && this.d == p0dVar.d) {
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
