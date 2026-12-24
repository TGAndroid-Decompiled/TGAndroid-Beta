package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rfc implements mp3 {
    public final Integer a;
    public final fc7 b;
    public final int c;
    public final long d;
    public final long e;

    public rfc(Integer num, fc7 fc7Var, int i, long j, long j2) {
        this.a = num;
        this.b = fc7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = tfc.V;
            Integer num = this.a;
            hashMap.remove(num);
            tfc.U.remove(num);
        }
        fc7 fc7Var = this.b;
        if (str == null) {
            tfc.r(fc7Var);
            return;
        }
        TLRPC.Message message = fc7Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            tfc.u(fc7Var);
            xw7.f(this.c).k(xw7.C1, fc7Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        bm.h3(new bf(fc7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        rd1 rd1Var;
        fc7 fc7Var = this.b;
        Integer valueOf = Integer.valueOf(tfc.v(fc7Var));
        if (!z) {
            tfc.q(valueOf);
        } else if (tfc.U.containsKey(valueOf)) {
            tfc.W.put(valueOf, fc7Var);
            rd1 rd1Var2 = tfc.X;
            if (rd1Var2 == null) {
                e T = LaunchActivity.T();
                if (T != null && T.getContext() != null) {
                    rd1 rd1Var3 = new rd1(T, str, new g4b((byte) 10));
                    tfc.X = rd1Var3;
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
