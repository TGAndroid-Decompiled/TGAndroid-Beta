package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class pnc implements et3 {
    public final Integer a;
    public final fi7 b;
    public final int c;
    public final long d;
    public final long e;

    public pnc(Integer num, fi7 fi7Var, int i, long j, long j2) {
        this.a = num;
        this.b = fi7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = rnc.V;
            Integer num = this.a;
            hashMap.remove(num);
            rnc.U.remove(num);
        }
        fi7 fi7Var = this.b;
        if (str == null) {
            rnc.r(fi7Var);
            return;
        }
        TLRPC.Message message = fi7Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            rnc.u(fi7Var);
            j38.f(this.c).k(j38.C1, fi7Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        cn.h3(new dg(fi7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        lf1 lf1Var;
        fi7 fi7Var = this.b;
        Integer valueOf = Integer.valueOf(rnc.v(fi7Var));
        if (!z) {
            rnc.q(valueOf);
        } else if (rnc.U.containsKey(valueOf)) {
            rnc.W.put(valueOf, fi7Var);
            lf1 lf1Var2 = rnc.X;
            if (lf1Var2 == null) {
                e T = LaunchActivity.T();
                if (T != null && T.getContext() != null) {
                    lf1 lf1Var3 = new lf1(T, str, new ccb((byte) 10));
                    rnc.X = lf1Var3;
                    lf1Var = lf1Var3;
                } else {
                    return;
                }
            } else {
                lf1Var = lf1Var2;
            }
            lf1Var.h(j, j2, true);
        }
    }
}
