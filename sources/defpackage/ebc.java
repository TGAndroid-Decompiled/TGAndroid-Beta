package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ebc implements uo3 {
    public final Integer a;
    public final pa7 b;
    public final int c;
    public final long d;
    public final long e;

    public ebc(Integer num, pa7 pa7Var, int i, long j, long j2) {
        this.a = num;
        this.b = pa7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = gbc.U;
            Integer num = this.a;
            hashMap.remove(num);
            gbc.T.remove(num);
        }
        pa7 pa7Var = this.b;
        if (str == null) {
            gbc.r(pa7Var);
            return;
        }
        TLRPC.Message message = pa7Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            gbc.u(pa7Var);
            dv7.f(this.c).k(dv7.C1, pa7Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        bm.g3(new bf(pa7Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        rd1 rd1Var;
        pa7 pa7Var = this.b;
        Integer valueOf = Integer.valueOf(gbc.v(pa7Var));
        if (!z) {
            gbc.q(valueOf);
        } else if (gbc.T.containsKey(valueOf)) {
            gbc.V.put(valueOf, pa7Var);
            rd1 rd1Var2 = gbc.W;
            if (rd1Var2 == null) {
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    rd1 rd1Var3 = new rd1(S, str, new mta((byte) 12));
                    gbc.W = rd1Var3;
                    rd1Var = rd1Var3;
                } else {
                    return;
                }
            } else {
                rd1Var = rd1Var2;
            }
            rd1Var.h(j, j2, true);
        }
    }
}
