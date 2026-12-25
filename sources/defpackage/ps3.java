package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class ps3 implements Runnable {
    public final byte a = 1;
    public final ArrayList b;
    public final at3 c;
    public final z63 d;
    public final bt3 e;
    public final hmc f;
    public final boolean[] h;

    public ps3(ArrayList arrayList, at3 at3Var, z63 z63Var, bt3 bt3Var, hmc hmcVar, boolean[] zArr) {
        this.b = arrayList;
        this.c = at3Var;
        this.d = z63Var;
        this.e = bt3Var;
        this.f = hmcVar;
        this.h = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.h;
                final at3 at3Var = this.c;
                final z63 z63Var = this.d;
                final hmc hmcVar = this.f;
                final ArrayList arrayList = this.b;
                final bt3 bt3Var = this.e;
                dt3[] dt3VarArr = DictationAsr.a;
                if (zArr[0]) {
                    if (at3Var != null) {
                        at3Var.close();
                        return;
                    }
                    return;
                } else if (z63Var == null) {
                    if (at3Var != null) {
                        at3Var.close();
                    }
                    qh7 qh7Var = hmcVar.b;
                    Integer valueOf = Integer.valueOf(jmc.v(qh7Var));
                    int i = qh7Var.K1;
                    jmc.q(valueOf);
                    jmc.U.remove(valueOf);
                    jmc.V.remove(valueOf);
                    HashMap hashMap = jmc.R;
                    if (hashMap != null) {
                        hashMap.remove(valueOf);
                    }
                    if (e41.a) {
                        rk4.b("local transcription of msg_id=" + qh7Var.i1() + ": unknown language, no words");
                    }
                    TLRPC.Message message = qh7Var.k;
                    message.voiceTranscription = "";
                    message.voiceTranscriptionWords = null;
                    message.voiceTranscriptionLocal = true;
                    message.voiceTranscriptionFinal = true;
                    message.voiceTranscriptionOpen = true;
                    message.voiceTranscriptionId = 0L;
                    jmc.u(qh7Var);
                    v28 f = v28.f(i);
                    Boolean bool = Boolean.TRUE;
                    f.k(118, qh7Var, null, null, bool, bool);
                    return;
                } else {
                    dt3 dt3Var = (dt3) z63Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.S(dt3Var) && !DictationAsr.N(dt3Var) && !DictationAsr.m0(dt3Var)) {
                        ol7 ol7Var = new ol7(runnableArr, zArr, z63Var, hmcVar, st3.t(z63Var.o()), new long[2]);
                        runnableArr[0] = ol7Var;
                        DictationAsr.p(ol7Var);
                    }
                    DictationAsr.O0(dt3Var, false, new et3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            hmc hmcVar2 = hmcVar;
                            boolean[] zArr2 = zArr;
                            at3 at3Var2 = at3Var;
                            z63 z63Var2 = z63Var;
                            ArrayList arrayList2 = arrayList;
                            bt3 bt3Var2 = bt3Var;
                            dt3[] dt3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.t0(runnable);
                                runnableArr2[0] = null;
                                hmcVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                if (at3Var2 != null) {
                                    at3Var2.close();
                                }
                            } else if (!z) {
                                if (at3Var2 != null) {
                                    at3Var2.close();
                                }
                                if (DictationAsr.m0((dt3) z63Var2.b)) {
                                    String o = z63Var2.o();
                                    HashMap hashMap2 = jmc.V;
                                    Integer num = hmcVar2.a;
                                    hashMap2.remove(num);
                                    jmc.U.remove(num);
                                    jmc.s(hmcVar2.b, o);
                                    return;
                                }
                                hmcVar2.a(null, null, true);
                            } else {
                                new Thread(new ps3(arrayList2, at3Var2, z63Var2, bt3Var2, hmcVar2, zArr2), "DictationAsrFile").start();
                            }
                        }
                    });
                    return;
                }
            default:
                ArrayList arrayList2 = this.b;
                at3 at3Var2 = this.c;
                z63 z63Var2 = this.d;
                bt3 bt3Var2 = this.e;
                hmc hmcVar2 = this.f;
                boolean[] zArr2 = this.h;
                try {
                    DictationAsr.I0(arrayList2, at3Var2, z63Var2, bt3Var2, hmcVar2, zArr2, true);
                    return;
                } catch (Throwable th) {
                    rk4.e("Dictation: tinyasr: transcription failed", th);
                    if (at3Var2 != null) {
                        at3Var2.close();
                    }
                    cn.g3(new os3(zArr2, hmcVar2, (byte) 3));
                    return;
                }
        }
    }

    public ps3(boolean[] zArr, at3 at3Var, z63 z63Var, hmc hmcVar, ArrayList arrayList, bt3 bt3Var) {
        this.h = zArr;
        this.c = at3Var;
        this.d = z63Var;
        this.f = hmcVar;
        this.b = arrayList;
        this.e = bt3Var;
    }
}
