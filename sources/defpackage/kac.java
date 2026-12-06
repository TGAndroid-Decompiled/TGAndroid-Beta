package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class kac implements ro3 {
    public final Integer a;
    public final k97 b;
    public final int c;
    public final long d;
    public final long e;

    public kac(Integer num, k97 k97Var, int i, long j, long j2) {
        this.a = num;
        this.b = k97Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = mac.U;
            Integer num = this.a;
            hashMap.remove(num);
            mac.T.remove(num);
        }
        k97 k97Var = this.b;
        if (str == null) {
            mac.r(k97Var);
            return;
        }
        TLRPC.Message message = k97Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            mac.u(k97Var);
            yt7.f(this.c).k(yt7.C1, k97Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        ul.f3(new ve(k97Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        md1 md1Var;
        k97 k97Var = this.b;
        Integer valueOf = Integer.valueOf(mac.v(k97Var));
        if (!z) {
            mac.q(valueOf);
        } else if (mac.T.containsKey(valueOf)) {
            mac.V.put(valueOf, k97Var);
            md1 md1Var2 = mac.W;
            if (md1Var2 == null) {
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    md1 md1Var3 = new md1(S, str, new eva((byte) 11));
                    mac.W = md1Var3;
                    md1Var = md1Var3;
                } else {
                    return;
                }
            } else {
                md1Var = md1Var2;
            }
            md1Var.h(j, j2, true);
        }
    }
}
