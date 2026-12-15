package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class adc implements ip3 {
    public final Integer a;
    public final bb7 b;
    public final int c;
    public final long d;
    public final long e;

    public adc(Integer num, bb7 bb7Var, int i, long j, long j2) {
        this.a = num;
        this.b = bb7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = cdc.U;
            Integer num = this.a;
            hashMap.remove(num);
            cdc.T.remove(num);
        }
        bb7 bb7Var = this.b;
        if (str == null) {
            cdc.r(bb7Var);
            return;
        }
        TLRPC.Message message = bb7Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            cdc.u(bb7Var);
            sv7.f(this.c).k(sv7.C1, bb7Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        bm.g3(new bf(bb7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        ud1 ud1Var;
        bb7 bb7Var = this.b;
        Integer valueOf = Integer.valueOf(cdc.v(bb7Var));
        if (!z) {
            cdc.q(valueOf);
        } else if (cdc.T.containsKey(valueOf)) {
            cdc.V.put(valueOf, bb7Var);
            ud1 ud1Var2 = cdc.W;
            if (ud1Var2 == null) {
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    ud1 ud1Var3 = new ud1(S, str, new hxa((byte) 11));
                    cdc.W = ud1Var3;
                    ud1Var = ud1Var3;
                } else {
                    return;
                }
            } else {
                ud1Var = ud1Var2;
            }
            ud1Var.i(j, j2, true);
        }
    }
}
