package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class co3 implements Runnable {
    public final byte a = 1;
    public final float[] b;
    public final no3 c;
    public final q8c d;
    public final boolean[] e;

    public co3(float[] fArr, no3 no3Var, q8c q8cVar, boolean[] zArr) {
        this.b = fArr;
        this.c = no3Var;
        this.d = q8cVar;
        this.e = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final no3 no3Var = this.c;
                final q8c q8cVar = this.d;
                final float[] fArr = this.b;
                lo3[] lo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (no3Var == null) {
                        t87 t87Var = q8cVar.b;
                        Integer valueOf = Integer.valueOf(s8c.v(t87Var));
                        int i = t87Var.K1;
                        s8c.q(valueOf);
                        s8c.T.remove(valueOf);
                        s8c.U.remove(valueOf);
                        HashMap hashMap = s8c.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (d21.a) {
                            ve4.b("local transcription of msg_id=" + t87Var.e1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = t87Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        s8c.u(t87Var);
                        es7 f = es7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(116, t87Var, null, null, bool, bool);
                        return;
                    }
                    lo3 lo3Var = (lo3) no3Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.D(lo3Var) && !DictationAsr.z(lo3Var) && !DictationAsr.U(lo3Var)) {
                        cd7 cd7Var = new cd7(runnableArr, zArr, no3Var, q8cVar, cp3.t(no3Var.t()), new long[2]);
                        runnableArr[0] = cd7Var;
                        DictationAsr.i(cd7Var);
                    }
                    DictationAsr.s0(lo3Var, false, new mo3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            q8c q8cVar2 = q8cVar;
                            boolean[] zArr2 = zArr;
                            no3 no3Var2 = no3Var;
                            float[] fArr2 = fArr;
                            lo3[] lo3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.a0(runnable);
                                runnableArr2[0] = null;
                                q8cVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                return;
                            }
                            if (!z) {
                                if (DictationAsr.U((lo3) no3Var2.b)) {
                                    String t = no3Var2.t();
                                    HashMap hashMap2 = s8c.U;
                                    Integer num = q8cVar2.a;
                                    hashMap2.remove(num);
                                    s8c.T.remove(num);
                                    s8c.s(q8cVar2.b, t);
                                    return;
                                }
                                q8cVar2.a(null, null, true);
                                return;
                            }
                            new Thread(new co3(fArr2, no3Var2, q8cVar2, zArr2), "DictationAsrFile").start();
                        }
                    });
                    return;
                }
                return;
            default:
                float[] fArr2 = this.b;
                no3 no3Var2 = this.c;
                q8c q8cVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.m0(fArr2, no3Var2, q8cVar2, zArr2);
                    return;
                } catch (Throwable th) {
                    ve4.e("Dictation: tinyasr: transcription failed", th);
                    ol.d3(new bo3(zArr2, q8cVar2, (byte) 1));
                    return;
                }
        }
    }

    public co3(boolean[] zArr, no3 no3Var, q8c q8cVar, float[] fArr) {
        this.e = zArr;
        this.c = no3Var;
        this.d = q8cVar;
        this.b = fArr;
    }
}
