package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class cp3 implements Runnable {
    public final byte a = 1;
    public final float[] b;
    public final lp3 c;
    public final cdc d;
    public final boolean[] e;

    public cp3(float[] fArr, lp3 lp3Var, cdc cdcVar, boolean[] zArr) {
        this.b = fArr;
        this.c = lp3Var;
        this.d = cdcVar;
        this.e = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final lp3 lp3Var = this.c;
                final cdc cdcVar = this.d;
                final float[] fArr = this.b;
                jp3[] jp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (lp3Var == null) {
                        db7 db7Var = cdcVar.b;
                        Integer valueOf = Integer.valueOf(edc.v(db7Var));
                        int i = db7Var.K1;
                        edc.q(valueOf);
                        edc.T.remove(valueOf);
                        edc.U.remove(valueOf);
                        HashMap hashMap = edc.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (o21.a) {
                            cg4.b("local transcription of msg_id=" + db7Var.f1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = db7Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        edc.u(db7Var);
                        uv7 f = uv7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(118, db7Var, null, null, bool, bool);
                        return;
                    }
                    jp3 jp3Var = (jp3) lp3Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.I(jp3Var) && !DictationAsr.D(jp3Var) && !DictationAsr.c0(jp3Var)) {
                        cg7 cg7Var = new cg7(runnableArr, zArr, lp3Var, cdcVar, zp3.t(lp3Var.s()), new long[2]);
                        runnableArr[0] = cg7Var;
                        DictationAsr.j(cg7Var);
                    }
                    DictationAsr.C0(jp3Var, false, new kp3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            cdc cdcVar2 = cdcVar;
                            boolean[] zArr2 = zArr;
                            lp3 lp3Var2 = lp3Var;
                            float[] fArr2 = fArr;
                            jp3[] jp3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.i0(runnable);
                                runnableArr2[0] = null;
                                cdcVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                return;
                            }
                            if (!z) {
                                if (DictationAsr.c0((jp3) lp3Var2.b)) {
                                    String s = lp3Var2.s();
                                    HashMap hashMap2 = edc.U;
                                    Integer num = cdcVar2.a;
                                    hashMap2.remove(num);
                                    edc.T.remove(num);
                                    edc.s(cdcVar2.b, s);
                                    return;
                                }
                                cdcVar2.a(null, null, true);
                                return;
                            }
                            new Thread(new cp3(fArr2, lp3Var2, cdcVar2, zArr2), "DictationAsrFile").start();
                        }
                    });
                    return;
                }
                return;
            default:
                float[] fArr2 = this.b;
                lp3 lp3Var2 = this.c;
                cdc cdcVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.w0(fArr2, lp3Var2, cdcVar2, zArr2, true);
                    return;
                } catch (Throwable th) {
                    cg4.e("Dictation: tinyasr: transcription failed", th);
                    bm.f3(new bp3(zArr2, cdcVar2, (byte) 1));
                    return;
                }
        }
    }

    public cp3(boolean[] zArr, lp3 lp3Var, cdc cdcVar, float[] fArr) {
        this.e = zArr;
        this.c = lp3Var;
        this.d = cdcVar;
        this.b = fArr;
    }
}
