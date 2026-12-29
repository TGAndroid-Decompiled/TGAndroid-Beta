package defpackage;
public final class aef {
    public static final aef e = new aef(-1, -1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public aef(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof aef) {
                aef aefVar = (aef) obj;
                if (this.a == aefVar.a && this.b == aefVar.b && this.c == aefVar.c && this.d == aefVar.d) {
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
