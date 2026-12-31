package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class i9f implements ho3 {
    public final Integer a;
    public final z77 b;
    public final int c;
    public final long d;
    public final long e;

    public i9f(Integer num, z77 z77Var, int i, long j, long j2) {
        this.a = num;
        this.b = z77Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = k9f.V;
            Integer num = this.a;
            hashMap.remove(num);
            k9f.U.remove(num);
        }
        z77 z77Var = this.b;
        if (str == null) {
            k9f.r(z77Var);
            return;
        }
        fac facVar = z77Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            facVar.voiceTranscription = str;
            facVar.voiceTranscriptionWords = iArr;
            facVar.voiceTranscriptionLocal = true;
            facVar.voiceTranscriptionFinal = false;
            facVar.voiceTranscriptionOpen = true;
            k9f.u(z77Var);
            ws7.f(this.c).k(ws7.C1, z77Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        pm.i3(new yi(z77Var, facVar, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        id1 id1Var;
        z77 z77Var = this.b;
        Integer valueOf = Integer.valueOf(k9f.v(z77Var));
        if (!z) {
            k9f.q(valueOf);
        } else if (k9f.U.containsKey(valueOf)) {
            k9f.W.put(valueOf, z77Var);
            id1 id1Var2 = k9f.X;
            if (id1Var2 == null) {
                e T = LaunchActivity.T();
                if (T != null && T.getContext() != null) {
                    id1 id1Var3 = new id1(T, str, new doa((byte) 13));
                    k9f.X = id1Var3;
                    id1Var = id1Var3;
                } else {
                    return;
                }
            } else {
                id1Var = id1Var2;
            }
            id1Var.f(j, j2, true);
        }
    }
}
