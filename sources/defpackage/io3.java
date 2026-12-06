package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class io3 implements Runnable {
    public final byte a = 1;
    public final float[] b;
    public final uo3 c;
    public final kac d;
    public final boolean[] e;

    public io3(float[] fArr, uo3 uo3Var, kac kacVar, boolean[] zArr) {
        this.b = fArr;
        this.c = uo3Var;
        this.d = kacVar;
        this.e = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final uo3 uo3Var = this.c;
                final kac kacVar = this.d;
                final float[] fArr = this.b;
                so3[] so3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (uo3Var == null) {
                        k97 k97Var = kacVar.b;
                        Integer valueOf = Integer.valueOf(mac.v(k97Var));
                        int i = k97Var.K1;
                        mac.q(valueOf);
                        mac.T.remove(valueOf);
                        mac.U.remove(valueOf);
                        HashMap hashMap = mac.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (j21.a) {
                            if4.b("local transcription of msg_id=" + k97Var.f1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = k97Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        mac.u(k97Var);
                        yt7 f = yt7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(118, k97Var, null, null, bool, bool);
                        return;
                    }
                    so3 so3Var = (so3) uo3Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.F(so3Var) && !DictationAsr.B(so3Var) && !DictationAsr.Y(so3Var)) {
                        ge7 ge7Var = new ge7(runnableArr, zArr, uo3Var, kacVar, ip3.t(uo3Var.t()), new long[2]);
                        runnableArr[0] = ge7Var;
                        DictationAsr.j(ge7Var);
                    }
                    DictationAsr.x0(so3Var, false, new to3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            kac kacVar2 = kacVar;
                            boolean[] zArr2 = zArr;
                            uo3 uo3Var2 = uo3Var;
                            float[] fArr2 = fArr;
                            so3[] so3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.e0(runnable);
                                runnableArr2[0] = null;
                                kacVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                return;
                            }
                            if (!z) {
                                if (DictationAsr.Y((so3) uo3Var2.b)) {
                                    String t = uo3Var2.t();
                                    HashMap hashMap2 = mac.U;
                                    Integer num = kacVar2.a;
                                    hashMap2.remove(num);
                                    mac.T.remove(num);
                                    mac.s(kacVar2.b, t);
                                    return;
                                }
                                kacVar2.a(null, null, true);
                                return;
                            }
                            new Thread(new io3(fArr2, uo3Var2, kacVar2, zArr2), "DictationAsrFile").start();
                        }
                    });
                    return;
                }
                return;
            default:
                float[] fArr2 = this.b;
                uo3 uo3Var2 = this.c;
                kac kacVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.r0(fArr2, uo3Var2, kacVar2, zArr2, true);
                    return;
                } catch (Throwable th) {
                    if4.e("Dictation: tinyasr: transcription failed", th);
                    ul.e3(new ho3(zArr2, kacVar2, (byte) 1));
                    return;
                }
        }
    }

    public io3(boolean[] zArr, uo3 uo3Var, kac kacVar, float[] fArr) {
        this.e = zArr;
        this.c = uo3Var;
        this.d = kacVar;
        this.b = fArr;
    }
}
