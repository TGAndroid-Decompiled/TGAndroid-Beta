package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class t6e implements xs3 {
    public final Integer a;
    public final vh7 b;
    public final int c;
    public final long d;
    public final long e;

    public t6e(Integer num, vh7 vh7Var, int i, long j, long j2) {
        this.a = num;
        this.b = vh7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = v6e.V;
            Integer num = this.a;
            hashMap.remove(num);
            v6e.U.remove(num);
        }
        vh7 vh7Var = this.b;
        if (str == null) {
            v6e.r(vh7Var);
            return;
        }
        TLRPC.Message message = vh7Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            v6e.u(vh7Var);
            e38.f(this.c).k(e38.C1, vh7Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        an.i3(new cg(vh7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        ff1 ff1Var;
        vh7 vh7Var = this.b;
        Integer valueOf = Integer.valueOf(v6e.v(vh7Var));
        if (!z) {
            v6e.q(valueOf);
        } else if (v6e.U.containsKey(valueOf)) {
            v6e.W.put(valueOf, vh7Var);
            ff1 ff1Var2 = v6e.X;
            if (ff1Var2 == null) {
                e T = LaunchActivity.T();
                if (T != null && T.getContext() != null) {
                    ff1 ff1Var3 = new ff1(T, str, new wbb((byte) 9));
                    v6e.X = ff1Var3;
                    ff1Var = ff1Var3;
                } else {
                    return;
                }
            } else {
                ff1Var = ff1Var2;
            }
            ff1Var.h(j, j2, true);
        }
    }
}
