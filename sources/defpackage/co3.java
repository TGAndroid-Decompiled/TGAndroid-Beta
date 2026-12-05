package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class co3 implements Runnable {
    public final byte a = 1;
    public final float[] b;
    public final oo3 c;
    public final eac d;
    public final boolean[] e;

    public co3(float[] fArr, oo3 oo3Var, eac eacVar, boolean[] zArr) {
        this.b = fArr;
        this.c = oo3Var;
        this.d = eacVar;
        this.e = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final oo3 oo3Var = this.c;
                final eac eacVar = this.d;
                final float[] fArr = this.b;
                mo3[] mo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (oo3Var == null) {
                        e97 e97Var = eacVar.b;
                        Integer valueOf = Integer.valueOf(gac.v(e97Var));
                        int i = e97Var.K1;
                        gac.q(valueOf);
                        gac.T.remove(valueOf);
                        gac.U.remove(valueOf);
                        HashMap hashMap = gac.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (e21.a) {
                            ef4.b("local transcription of msg_id=" + e97Var.f1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = e97Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        gac.u(e97Var);
                        rt7 f = rt7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(118, e97Var, null, null, bool, bool);
                        return;
                    }
                    mo3 mo3Var = (mo3) oo3Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.F(mo3Var) && !DictationAsr.B(mo3Var) && !DictationAsr.Y(mo3Var)) {
                        nd7 nd7Var = new nd7(runnableArr, zArr, oo3Var, eacVar, dp3.t(oo3Var.t()), new long[2]);
                        runnableArr[0] = nd7Var;
                        DictationAsr.j(nd7Var);
                    }
                    DictationAsr.x0(mo3Var, false, new no3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            eac eacVar2 = eacVar;
                            boolean[] zArr2 = zArr;
                            oo3 oo3Var2 = oo3Var;
                            float[] fArr2 = fArr;
                            mo3[] mo3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.e0(runnable);
                                runnableArr2[0] = null;
                                eacVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                return;
                            }
                            if (!z) {
                                if (DictationAsr.Y((mo3) oo3Var2.b)) {
                                    String t = oo3Var2.t();
                                    HashMap hashMap2 = gac.U;
                                    Integer num = eacVar2.a;
                                    hashMap2.remove(num);
                                    gac.T.remove(num);
                                    gac.s(eacVar2.b, t);
                                    return;
                                }
                                eacVar2.a(null, null, true);
                                return;
                            }
                            new Thread(new co3(fArr2, oo3Var2, eacVar2, zArr2), "DictationAsrFile").start();
                        }
                    });
                    return;
                }
                return;
            default:
                float[] fArr2 = this.b;
                oo3 oo3Var2 = this.c;
                eac eacVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.r0(fArr2, oo3Var2, eacVar2, zArr2, true);
                    return;
                } catch (Throwable th) {
                    ef4.e("Dictation: tinyasr: transcription failed", th);
                    pl.e3(new bo3(zArr2, eacVar2, (byte) 1));
                    return;
                }
        }
    }

    public co3(boolean[] zArr, oo3 oo3Var, eac eacVar, float[] fArr) {
        this.e = zArr;
        this.c = oo3Var;
        this.d = eacVar;
        this.b = fArr;
    }
}
