package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q6c implements zm3 {
    public final Integer a;
    public final a77 b;
    public final int c;
    public final long d;
    public final long e;

    public q6c(Integer num, a77 a77Var, int i, long j, long j2) {
        this.a = num;
        this.b = a77Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = s6c.U;
            Integer num = this.a;
            hashMap.remove(num);
            s6c.T.remove(num);
        }
        a77 a77Var = this.b;
        if (str == null) {
            s6c.r(a77Var);
            return;
        }
        TLRPC.Message message = a77Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            s6c.u(a77Var);
            lq7.f(this.c).k(lq7.A1, a77Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        hl.e3(new he(a77Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        jc1 jc1Var;
        a77 a77Var = this.b;
        Integer valueOf = Integer.valueOf(s6c.v(a77Var));
        if (!z) {
            s6c.q(valueOf);
        } else if (s6c.T.containsKey(valueOf)) {
            s6c.V.put(valueOf, a77Var);
            jc1 jc1Var2 = s6c.W;
            if (jc1Var2 == null) {
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    jc1 jc1Var3 = new jc1(S, str, new jwa((byte) 9));
                    s6c.W = jc1Var3;
                    jc1Var = jc1Var3;
                } else {
                    return;
                }
            } else {
                jc1Var = jc1Var2;
            }
            jc1Var.h(j, j2, true);
        }
    }
}
