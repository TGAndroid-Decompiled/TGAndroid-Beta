package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class co3 implements Runnable {
    public final byte a = 1;
    public final float[] b;
    public final no3 c;
    public final p8c d;
    public final boolean[] e;

    public co3(float[] fArr, no3 no3Var, p8c p8cVar, boolean[] zArr) {
        this.b = fArr;
        this.c = no3Var;
        this.d = p8cVar;
        this.e = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final no3 no3Var = this.c;
                final p8c p8cVar = this.d;
                final float[] fArr = this.b;
                lo3[] lo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (no3Var == null) {
                        s87 s87Var = p8cVar.b;
                        Integer valueOf = Integer.valueOf(r8c.v(s87Var));
                        int i = s87Var.K1;
                        r8c.q(valueOf);
                        r8c.T.remove(valueOf);
                        r8c.U.remove(valueOf);
                        HashMap hashMap = r8c.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (d21.a) {
                            ue4.b("local transcription of msg_id=" + s87Var.e1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = s87Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        r8c.u(s87Var);
                        ds7 f = ds7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(116, s87Var, null, null, bool, bool);
                        return;
                    }
                    lo3 lo3Var = (lo3) no3Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.D(lo3Var) && !DictationAsr.z(lo3Var) && !DictationAsr.U(lo3Var)) {
                        bd7 bd7Var = new bd7(runnableArr, zArr, no3Var, p8cVar, cp3.t(no3Var.t()), new long[2]);
                        runnableArr[0] = bd7Var;
                        DictationAsr.i(bd7Var);
                    }
                    DictationAsr.s0(lo3Var, false, new mo3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            p8c p8cVar2 = p8cVar;
                            boolean[] zArr2 = zArr;
                            no3 no3Var2 = no3Var;
                            float[] fArr2 = fArr;
                            lo3[] lo3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.a0(runnable);
                                runnableArr2[0] = null;
                                p8cVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                return;
                            }
                            if (!z) {
                                if (DictationAsr.U((lo3) no3Var2.b)) {
                                    String t = no3Var2.t();
                                    HashMap hashMap2 = r8c.U;
                                    Integer num = p8cVar2.a;
                                    hashMap2.remove(num);
                                    r8c.T.remove(num);
                                    r8c.s(p8cVar2.b, t);
                                    return;
                                }
                                p8cVar2.a(null, null, true);
                                return;
                            }
                            new Thread(new co3(fArr2, no3Var2, p8cVar2, zArr2), "DictationAsrFile").start();
                        }
                    });
                    return;
                }
                return;
            default:
                float[] fArr2 = this.b;
                no3 no3Var2 = this.c;
                p8c p8cVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.m0(fArr2, no3Var2, p8cVar2, zArr2);
                    return;
                } catch (Throwable th) {
                    ue4.e("Dictation: tinyasr: transcription failed", th);
                    ol.d3(new bo3(zArr2, p8cVar2, (byte) 1));
                    return;
                }
        }
    }

    public co3(boolean[] zArr, no3 no3Var, p8c p8cVar, float[] fArr) {
        this.e = zArr;
        this.c = no3Var;
        this.d = p8cVar;
        this.b = fArr;
    }
}
