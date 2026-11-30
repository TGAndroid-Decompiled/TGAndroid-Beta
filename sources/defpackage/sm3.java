package defpackage;

import android.util.Log;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class sm3 implements Runnable {
    public final byte a = 1;
    public final float[] b;
    public final cn3 c;
    public final q6c d;
    public final boolean[] e;

    public sm3(float[] fArr, cn3 cn3Var, q6c q6cVar, boolean[] zArr) {
        this.b = fArr;
        this.c = cn3Var;
        this.d = q6cVar;
        this.e = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final cn3 cn3Var = this.c;
                final q6c q6cVar = this.d;
                final float[] fArr = this.b;
                an3[] an3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (cn3Var == null) {
                        a77 a77Var = q6cVar.b;
                        Integer valueOf = Integer.valueOf(s6c.v(a77Var));
                        int i = a77Var.K1;
                        s6c.q(valueOf);
                        s6c.T.remove(valueOf);
                        s6c.U.remove(valueOf);
                        HashMap hashMap = s6c.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (g11.a) {
                            ed4.b("local transcription of msg_id=" + a77Var.e1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = a77Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        s6c.u(a77Var);
                        lq7 f = lq7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(116, a77Var, null, null, bool, bool);
                        return;
                    }
                    an3 an3Var = (an3) cn3Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.B(an3Var) && !DictationAsr.z(an3Var) && !DictationAsr.Q(an3Var)) {
                        ib7 ib7Var = new ib7(runnableArr, zArr, cn3Var, q6cVar, on3.t(cn3Var.t()), new long[2]);
                        runnableArr[0] = ib7Var;
                        DictationAsr.i(ib7Var);
                    }
                    DictationAsr.l0(an3Var, false, new bn3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            q6c q6cVar2 = q6cVar;
                            boolean[] zArr2 = zArr;
                            cn3 cn3Var2 = cn3Var;
                            float[] fArr2 = fArr;
                            an3[] an3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.W(runnable);
                                runnableArr2[0] = null;
                                q6cVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                return;
                            }
                            if (!z) {
                                if (DictationAsr.Q((an3) cn3Var2.b)) {
                                    HashMap hashMap2 = s6c.U;
                                    Integer num = q6cVar2.a;
                                    hashMap2.remove(num);
                                    s6c.T.remove(num);
                                    s6c.s(q6cVar2.b);
                                    return;
                                }
                                q6cVar2.a(null, null, true);
                                return;
                            }
                            new Thread(new sm3(fArr2, cn3Var2, q6cVar2, zArr2), "DictationAsrFile").start();
                        }
                    });
                    return;
                }
                return;
            default:
                float[] fArr2 = this.b;
                cn3 cn3Var2 = this.c;
                q6c q6cVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.g0(fArr2, cn3Var2, q6cVar2, zArr2);
                    return;
                } catch (Throwable th) {
                    Log.e("Dictation", "tinyasr: transcription failed", th);
                    hl.d3(new rm3(zArr2, q6cVar2, (byte) 1));
                    return;
                }
        }
    }

    public sm3(boolean[] zArr, cn3 cn3Var, q6c q6cVar, float[] fArr) {
        this.e = zArr;
        this.c = cn3Var;
        this.d = q6cVar;
        this.b = fArr;
    }
}
