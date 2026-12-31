package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class eo3 implements fo3 {
    public long a;

    @Override
    public final int c(int i, int i2, float[] fArr) {
        int nativeDecodeRead;
        long j = this.a;
        if (j != 0) {
            nativeDecodeRead = DictationAsr.nativeDecodeRead(j, fArr, i, i2);
            return Math.max(0, nativeDecodeRead);
        }
        return 0;
    }

    @Override
    public final synchronized void close() {
        long j = this.a;
        if (j != 0) {
            DictationAsr.nativeDecodeClose(j);
            this.a = 0L;
        }
    }
}
