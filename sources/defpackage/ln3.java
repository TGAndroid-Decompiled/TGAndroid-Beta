package defpackage;

import android.util.Log;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class ln3 implements Runnable {
    public final byte a = 1;
    public final float[] b;
    public final vn3 c;
    public final v7c d;
    public final boolean[] e;

    public ln3(float[] fArr, vn3 vn3Var, v7c v7cVar, boolean[] zArr) {
        this.b = fArr;
        this.c = vn3Var;
        this.d = v7cVar;
        this.e = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final vn3 vn3Var = this.c;
                final v7c v7cVar = this.d;
                final float[] fArr = this.b;
                tn3[] tn3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (vn3Var == null) {
                        a87 a87Var = v7cVar.b;
                        Integer valueOf = Integer.valueOf(x7c.v(a87Var));
                        int i = a87Var.K1;
                        x7c.q(valueOf);
                        x7c.T.remove(valueOf);
                        x7c.U.remove(valueOf);
                        HashMap hashMap = x7c.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (r11.a) {
                            ae4.b("local transcription of msg_id=" + a87Var.e1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = a87Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        x7c.u(a87Var);
                        nr7 f = nr7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(116, a87Var, null, null, bool, bool);
                        return;
                    }
                    tn3 tn3Var = (tn3) vn3Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.B(tn3Var) && !DictationAsr.z(tn3Var) && !DictationAsr.Q(tn3Var)) {
                        jc7 jc7Var = new jc7(runnableArr, zArr, vn3Var, v7cVar, io3.t(vn3Var.u()), new long[2]);
                        runnableArr[0] = jc7Var;
                        DictationAsr.i(jc7Var);
                    }
                    DictationAsr.l0(tn3Var, false, new un3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            v7c v7cVar2 = v7cVar;
                            boolean[] zArr2 = zArr;
                            vn3 vn3Var2 = vn3Var;
                            float[] fArr2 = fArr;
                            tn3[] tn3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.W(runnable);
                                runnableArr2[0] = null;
                                v7cVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                return;
                            }
                            if (!z) {
                                if (DictationAsr.Q((tn3) vn3Var2.b)) {
                                    HashMap hashMap2 = x7c.U;
                                    Integer num = v7cVar2.a;
                                    hashMap2.remove(num);
                                    x7c.T.remove(num);
                                    x7c.s(v7cVar2.b);
                                    return;
                                }
                                v7cVar2.a(null, null, true);
                                return;
                            }
                            new Thread(new ln3(fArr2, vn3Var2, v7cVar2, zArr2), "DictationAsrFile").start();
                        }
                    });
                    return;
                }
                return;
            default:
                float[] fArr2 = this.b;
                vn3 vn3Var2 = this.c;
                v7c v7cVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.g0(fArr2, vn3Var2, v7cVar2, zArr2);
                    return;
                } catch (Throwable th) {
                    Log.e("Dictation", "tinyasr: transcription failed", th);
                    gl.d3(new kn3(zArr2, v7cVar2, (byte) 1));
                    return;
                }
        }
    }

    public ln3(boolean[] zArr, vn3 vn3Var, v7c v7cVar, float[] fArr) {
        this.e = zArr;
        this.c = vn3Var;
        this.d = v7cVar;
        this.b = fArr;
    }
}
