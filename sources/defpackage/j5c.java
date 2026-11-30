package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class j5c implements wm3 {
    public final Integer a;
    public final y57 b;
    public final int c;
    public final long d;
    public final long e;

    public j5c(Integer num, y57 y57Var, int i, long j, long j2) {
        this.a = num;
        this.b = y57Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = l5c.T;
            Integer num = this.a;
            hashMap.remove(num);
            l5c.S.remove(num);
        }
        y57 y57Var = this.b;
        if (str == null) {
            l5c.o(y57Var);
            return;
        }
        TLRPC.Message message = y57Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            l5c.r(y57Var);
            ep7.f(this.c).k(ep7.A1, y57Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        gl.e3(new ge(y57Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }
}
