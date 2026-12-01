package defpackage;

import android.util.Log;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class kn3 implements Runnable {
    public final byte a = 1;
    public final float[] b;
    public final un3 c;
    public final s7c d;
    public final boolean[] e;

    public kn3(float[] fArr, un3 un3Var, s7c s7cVar, boolean[] zArr) {
        this.b = fArr;
        this.c = un3Var;
        this.d = s7cVar;
        this.e = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final un3 un3Var = this.c;
                final s7c s7cVar = this.d;
                final float[] fArr = this.b;
                sn3[] sn3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (un3Var == null) {
                        z77 z77Var = s7cVar.b;
                        Integer valueOf = Integer.valueOf(u7c.v(z77Var));
                        int i = z77Var.K1;
                        u7c.q(valueOf);
                        u7c.T.remove(valueOf);
                        u7c.U.remove(valueOf);
                        HashMap hashMap = u7c.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (r11.a) {
                            zd4.b("local transcription of msg_id=" + z77Var.e1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = z77Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        u7c.u(z77Var);
                        kr7 f = kr7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(116, z77Var, null, null, bool, bool);
                        return;
                    }
                    sn3 sn3Var = (sn3) un3Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.B(sn3Var) && !DictationAsr.z(sn3Var) && !DictationAsr.Q(sn3Var)) {
                        jc7 jc7Var = new jc7(runnableArr, zArr, un3Var, s7cVar, ho3.t(un3Var.u()), new long[2]);
                        runnableArr[0] = jc7Var;
                        DictationAsr.i(jc7Var);
                    }
                    DictationAsr.l0(sn3Var, false, new tn3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            s7c s7cVar2 = s7cVar;
                            boolean[] zArr2 = zArr;
                            un3 un3Var2 = un3Var;
                            float[] fArr2 = fArr;
                            sn3[] sn3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.W(runnable);
                                runnableArr2[0] = null;
                                s7cVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                return;
                            }
                            if (!z) {
                                if (DictationAsr.Q((sn3) un3Var2.b)) {
                                    HashMap hashMap2 = u7c.U;
                                    Integer num = s7cVar2.a;
                                    hashMap2.remove(num);
                                    u7c.T.remove(num);
                                    u7c.s(s7cVar2.b);
                                    return;
                                }
                                s7cVar2.a(null, null, true);
                                return;
                            }
                            new Thread(new kn3(fArr2, un3Var2, s7cVar2, zArr2), "DictationAsrFile").start();
                        }
                    });
                    return;
                }
                return;
            default:
                float[] fArr2 = this.b;
                un3 un3Var2 = this.c;
                s7c s7cVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.g0(fArr2, un3Var2, s7cVar2, zArr2);
                    return;
                } catch (Throwable th) {
                    Log.e("Dictation", "tinyasr: transcription failed", th);
                    gl.d3(new jn3(zArr2, s7cVar2, (byte) 1));
                    return;
                }
        }
    }

    public kn3(boolean[] zArr, un3 un3Var, s7c s7cVar, float[] fArr) {
        this.e = zArr;
        this.c = un3Var;
        this.d = s7cVar;
        this.b = fArr;
    }
}
