package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class cp3 implements Runnable {
    public final byte a = 1;
    public final float[] b;
    public final lp3 c;
    public final adc d;
    public final boolean[] e;

    public cp3(float[] fArr, lp3 lp3Var, adc adcVar, boolean[] zArr) {
        this.b = fArr;
        this.c = lp3Var;
        this.d = adcVar;
        this.e = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final lp3 lp3Var = this.c;
                final adc adcVar = this.d;
                final float[] fArr = this.b;
                jp3[] jp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (lp3Var == null) {
                        bb7 bb7Var = adcVar.b;
                        Integer valueOf = Integer.valueOf(cdc.v(bb7Var));
                        int i = bb7Var.K1;
                        cdc.q(valueOf);
                        cdc.T.remove(valueOf);
                        cdc.U.remove(valueOf);
                        HashMap hashMap = cdc.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (o21.a) {
                            cg4.b("local transcription of msg_id=" + bb7Var.f1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = bb7Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        cdc.u(bb7Var);
                        sv7 f = sv7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(118, bb7Var, null, null, bool, bool);
                        return;
                    }
                    jp3 jp3Var = (jp3) lp3Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.I(jp3Var) && !DictationAsr.D(jp3Var) && !DictationAsr.c0(jp3Var)) {
                        ag7 ag7Var = new ag7(runnableArr, zArr, lp3Var, adcVar, zp3.t(lp3Var.s()), new long[2]);
                        runnableArr[0] = ag7Var;
                        DictationAsr.j(ag7Var);
                    }
                    DictationAsr.C0(jp3Var, false, new kp3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            adc adcVar2 = adcVar;
                            boolean[] zArr2 = zArr;
                            lp3 lp3Var2 = lp3Var;
                            float[] fArr2 = fArr;
                            jp3[] jp3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.i0(runnable);
                                runnableArr2[0] = null;
                                adcVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                return;
                            }
                            if (!z) {
                                if (DictationAsr.c0((jp3) lp3Var2.b)) {
                                    String s = lp3Var2.s();
                                    HashMap hashMap2 = cdc.U;
                                    Integer num = adcVar2.a;
                                    hashMap2.remove(num);
                                    cdc.T.remove(num);
                                    cdc.s(adcVar2.b, s);
                                    return;
                                }
                                adcVar2.a(null, null, true);
                                return;
                            }
                            new Thread(new cp3(fArr2, lp3Var2, adcVar2, zArr2), "DictationAsrFile").start();
                        }
                    });
                    return;
                }
                return;
            default:
                float[] fArr2 = this.b;
                lp3 lp3Var2 = this.c;
                adc adcVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.w0(fArr2, lp3Var2, adcVar2, zArr2, true);
                    return;
                } catch (Throwable th) {
                    cg4.e("Dictation: tinyasr: transcription failed", th);
                    bm.f3(new bp3(zArr2, adcVar2, (byte) 1));
                    return;
                }
        }
    }

    public cp3(boolean[] zArr, lp3 lp3Var, adc adcVar, float[] fArr) {
        this.e = zArr;
        this.c = lp3Var;
        this.d = adcVar;
        this.b = fArr;
    }
}
