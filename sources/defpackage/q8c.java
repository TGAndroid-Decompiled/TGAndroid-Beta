package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q8c implements lo3 {
    public final Integer a;
    public final u87 b;
    public final int c;
    public final long d;
    public final long e;

    public q8c(Integer num, u87 u87Var, int i, long j, long j2) {
        this.a = num;
        this.b = u87Var;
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
        u87 u87Var = this.b;
        if (str == null) {
            s8c.r(u87Var);
            return;
        }
        TLRPC.Message message = u87Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            s8c.u(u87Var);
            es7.f(this.c).k(es7.A1, u87Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        pl.f3(new pe(u87Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        hd1 hd1Var;
        u87 u87Var = this.b;
        Integer valueOf = Integer.valueOf(s8c.v(u87Var));
        if (!z) {
            s8c.q(valueOf);
        } else if (s8c.T.containsKey(valueOf)) {
            s8c.V.put(valueOf, u87Var);
            hd1 hd1Var2 = s8c.W;
            if (hd1Var2 == null) {
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    hd1 hd1Var3 = new hd1(S, str, new hya((byte) 9));
                    s8c.W = hd1Var3;
                    hd1Var = hd1Var3;
                } else {
                    return;
                }
            } else {
                hd1Var = hd1Var2;
            }
            hd1Var.h(j, j2, true);
        }
    }
}
