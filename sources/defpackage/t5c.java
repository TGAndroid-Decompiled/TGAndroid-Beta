package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class t5c implements tn3 {
    public final Integer a;
    public final s67 b;
    public final int c;
    public final long d;
    public final long e;

    public t5c(Integer num, s67 s67Var, int i, long j, long j2) {
        this.a = num;
        this.b = s67Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = v5c.T;
            Integer num = this.a;
            hashMap.remove(num);
            v5c.S.remove(num);
        }
        s67 s67Var = this.b;
        if (str == null) {
            v5c.o(s67Var);
            return;
        }
        TLRPC.Message message = s67Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            v5c.r(s67Var);
            op7.f(this.c).k(op7.A1, s67Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        hm.d3(new hf(s67Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }
}
