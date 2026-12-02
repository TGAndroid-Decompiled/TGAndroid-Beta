package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q8c implements ko3 {
    public final Integer a;
    public final t87 b;
    public final int c;
    public final long d;
    public final long e;

    public q8c(Integer num, t87 t87Var, int i, long j, long j2) {
        this.a = num;
        this.b = t87Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = s8c.U;
            Integer num = this.a;
            hashMap.remove(num);
            s8c.T.remove(num);
        }
        t87 t87Var = this.b;
        if (str == null) {
            s8c.r(t87Var);
            return;
        }
        TLRPC.Message message = t87Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            s8c.u(t87Var);
            es7.f(this.c).k(es7.A1, t87Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        ol.e3(new oe(t87Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        gd1 gd1Var;
        t87 t87Var = this.b;
        Integer valueOf = Integer.valueOf(s8c.v(t87Var));
        if (!z) {
            s8c.q(valueOf);
        } else if (s8c.T.containsKey(valueOf)) {
            s8c.V.put(valueOf, t87Var);
            gd1 gd1Var2 = s8c.W;
            if (gd1Var2 == null) {
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    gd1 gd1Var3 = new gd1(S, str, new hya((byte) 9));
                    s8c.W = gd1Var3;
                    gd1Var = gd1Var3;
                } else {
                    return;
                }
            } else {
                gd1Var = gd1Var2;
            }
            gd1Var.h(j, j2, true);
        }
    }
}
