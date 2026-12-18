package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class rr3 implements Runnable {
    public final byte a = 1;
    public final float[] b;
    public final re3 c;
    public final llc d;
    public final boolean[] e;

    public rr3(float[] fArr, re3 re3Var, llc llcVar, boolean[] zArr) {
        this.b = fArr;
        this.c = re3Var;
        this.d = llcVar;
        this.e = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final re3 re3Var = this.c;
                final llc llcVar = this.d;
                final float[] fArr = this.b;
                yr3[] yr3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (re3Var == null) {
                        ug7 ug7Var = llcVar.b;
                        Integer valueOf = Integer.valueOf(nlc.v(ug7Var));
                        int i = ug7Var.K1;
                        nlc.q(valueOf);
                        nlc.T.remove(valueOf);
                        nlc.U.remove(valueOf);
                        HashMap hashMap = nlc.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (g31.a) {
                            pj4.b("local transcription of msg_id=" + ug7Var.f1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = ug7Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        nlc.u(ug7Var);
                        v18 f = v18.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(118, ug7Var, null, null, bool, bool);
                        return;
                    }
                    yr3 yr3Var = (yr3) re3Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.I(yr3Var) && !DictationAsr.D(yr3Var) && !DictationAsr.c0(yr3Var)) {
                        rl7 rl7Var = new rl7(runnableArr, zArr, re3Var, llcVar, ns3.t(re3Var.q()), new long[2]);
                        runnableArr[0] = rl7Var;
                        DictationAsr.j(rl7Var);
                    }
                    DictationAsr.C0(yr3Var, false, new zr3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            llc llcVar2 = llcVar;
                            boolean[] zArr2 = zArr;
                            re3 re3Var2 = re3Var;
                            float[] fArr2 = fArr;
                            yr3[] yr3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.i0(runnable);
                                runnableArr2[0] = null;
                                llcVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                return;
                            }
                            if (!z) {
                                if (DictationAsr.c0((yr3) re3Var2.b)) {
                                    String q = re3Var2.q();
                                    HashMap hashMap2 = nlc.U;
                                    Integer num = llcVar2.a;
                                    hashMap2.remove(num);
                                    nlc.T.remove(num);
                                    nlc.s(llcVar2.b, q);
                                    return;
                                }
                                llcVar2.a(null, null, true);
                                return;
                            }
                            new Thread(new rr3(fArr2, re3Var2, llcVar2, zArr2), "DictationAsrFile").start();
                        }
                    });
                    return;
                }
                return;
            default:
                float[] fArr2 = this.b;
                re3 re3Var2 = this.c;
                llc llcVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.w0(fArr2, re3Var2, llcVar2, zArr2, true);
                    return;
                } catch (Throwable th) {
                    pj4.e("Dictation: tinyasr: transcription failed", th);
                    cm.f3(new qr3(zArr2, llcVar2, (byte) 1));
                    return;
                }
        }
    }

    public rr3(boolean[] zArr, re3 re3Var, llc llcVar, float[] fArr) {
        this.e = zArr;
        this.c = re3Var;
        this.d = llcVar;
        this.b = fArr;
    }
}
