package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class s7c implements rn3 {
    public final Integer a;
    public final z77 b;
    public final int c;
    public final long d;
    public final long e;

    public s7c(Integer num, z77 z77Var, int i, long j, long j2) {
        this.a = num;
        this.b = z77Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = u7c.U;
            Integer num = this.a;
            hashMap.remove(num);
            u7c.T.remove(num);
        }
        z77 z77Var = this.b;
        if (str == null) {
            u7c.r(z77Var);
            return;
        }
        TLRPC.Message message = z77Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            u7c.u(z77Var);
            kr7.f(this.c).k(kr7.A1, z77Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        gl.e3(new ge(z77Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        uc1 uc1Var;
        z77 z77Var = this.b;
        Integer valueOf = Integer.valueOf(u7c.v(z77Var));
        if (!z) {
            u7c.q(valueOf);
        } else if (u7c.T.containsKey(valueOf)) {
            u7c.V.put(valueOf, z77Var);
            uc1 uc1Var2 = u7c.W;
            if (uc1Var2 == null) {
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    uc1 uc1Var3 = new uc1(S, str, new kxa((byte) 9));
                    u7c.W = uc1Var3;
                    uc1Var = uc1Var3;
                } else {
                    return;
                }
            } else {
                uc1Var = uc1Var2;
            }
            uc1Var.h(j, j2, true);
        }
    }
}
