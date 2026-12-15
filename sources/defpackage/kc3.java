package defpackage;

import java.util.Locale;
public final class kc3 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long k;
    public int l;

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        int i5 = this.e;
        int i6 = this.f;
        int i7 = this.g;
        int i8 = this.h;
        int i9 = this.i;
        int i10 = this.j;
        long j = this.k;
        int i11 = this.l;
        String str = smc.a;
        Locale locale = Locale.US;
        StringBuilder n = zu2.n("DecoderCounters {\n decoderInits=", i, ",\n decoderReleases=", i2, "\n queuedInputBuffers=");
        zu2.v(n, i3, "\n skippedInputBuffers=", i4, "\n renderedOutputBuffers=");
        zu2.v(n, i5, "\n skippedOutputBuffers=", i6, "\n droppedBuffers=");
        zu2.v(n, i7, "\n droppedInputBuffers=", i8, "\n maxConsecutiveDroppedBuffers=");
        zu2.v(n, i9, "\n droppedToKeyframeEvents=", i10, "\n totalVideoFrameProcessingOffsetUs=");
        n.append(j);
        n.append("\n videoFrameProcessingOffsetCount=");
        n.append(i11);
        n.append("\n}");
        return n.toString();
    }
}
