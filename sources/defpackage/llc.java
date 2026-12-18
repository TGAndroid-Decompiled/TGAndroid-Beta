package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class llc implements xr3 {
    public final Integer a;
    public final ug7 b;
    public final int c;
    public final long d;
    public final long e;

    public llc(Integer num, ug7 ug7Var, int i, long j, long j2) {
        this.a = num;
        this.b = ug7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = nlc.U;
            Integer num = this.a;
            hashMap.remove(num);
            nlc.T.remove(num);
        }
        ug7 ug7Var = this.b;
        if (str == null) {
            nlc.r(ug7Var);
            return;
        }
        TLRPC.Message message = ug7Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            nlc.u(ug7Var);
            v18.f(this.c).k(v18.C1, ug7Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        cm.g3(new cf(ug7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        le1 le1Var;
        ug7 ug7Var = this.b;
        Integer valueOf = Integer.valueOf(nlc.v(ug7Var));
        if (!z) {
            nlc.q(valueOf);
        } else if (nlc.T.containsKey(valueOf)) {
            nlc.V.put(valueOf, ug7Var);
            le1 le1Var2 = nlc.W;
            if (le1Var2 == null) {
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    le1 le1Var3 = new le1(S, str, new f5b((byte) 11));
                    nlc.W = le1Var3;
                    le1Var = le1Var3;
                } else {
                    return;
                }
            } else {
                le1Var = le1Var2;
            }
            le1Var.i(j, j2, true);
        }
    }
}
