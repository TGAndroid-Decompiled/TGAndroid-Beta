package defpackage;

import android.util.Log;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class pm3 implements Runnable {
    public final byte a = 1;
    public final float[] b;
    public final zm3 c;
    public final j5c d;
    public final boolean[] e;

    public pm3(float[] fArr, zm3 zm3Var, j5c j5cVar, boolean[] zArr) {
        this.b = fArr;
        this.c = zm3Var;
        this.d = j5cVar;
        this.e = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.e;
                zm3 zm3Var = this.c;
                j5c j5cVar = this.d;
                float[] fArr = this.b;
                xm3[] xm3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (zm3Var == null) {
                        y57 y57Var = j5cVar.b;
                        Integer valueOf = Integer.valueOf(l5c.s(y57Var));
                        int i = y57Var.K1;
                        l5c.S.remove(valueOf);
                        l5c.T.remove(valueOf);
                        HashMap hashMap = l5c.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (g11.a) {
                            yc4.b("local transcription of msg_id=" + y57Var.e1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = y57Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        l5c.r(y57Var);
                        ep7 f = ep7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(116, y57Var, null, null, bool, bool);
                        return;
                    }
                    DictationAsr.k0((xm3) zm3Var.b, false, new sm3(zArr, zm3Var, j5cVar, fArr));
                    return;
                }
                return;
            default:
                float[] fArr2 = this.b;
                zm3 zm3Var2 = this.c;
                j5c j5cVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.f0(fArr2, zm3Var2, j5cVar2, zArr2);
                    return;
                } catch (Throwable th) {
                    Log.e("Dictation", "tinyasr: transcription failed", th);
                    gl.d3(new om3(zArr2, j5cVar2, (byte) 1));
                    return;
                }
        }
    }

    public pm3(boolean[] zArr, zm3 zm3Var, j5c j5cVar, float[] fArr) {
        this.e = zArr;
        this.c = zm3Var;
        this.d = j5cVar;
        this.b = fArr;
    }
}
