package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Dictation.DictationAsr;
public final class vn3 implements Runnable {
    public final byte a = 1;
    public final ArrayList b;
    public final fo3 c;
    public final oh2 d;
    public final go3 e;
    public final i9f f;
    public final boolean[] h;

    public vn3(ArrayList arrayList, fo3 fo3Var, oh2 oh2Var, go3 go3Var, i9f i9fVar, boolean[] zArr) {
        this.b = arrayList;
        this.c = fo3Var;
        this.d = oh2Var;
        this.e = go3Var;
        this.f = i9fVar;
        this.h = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.h;
                final fo3 fo3Var = this.c;
                final oh2 oh2Var = this.d;
                final i9f i9fVar = this.f;
                final ArrayList arrayList = this.b;
                final go3 go3Var = this.e;
                io3[] io3VarArr = DictationAsr.a;
                if (zArr[0]) {
                    if (fo3Var != null) {
                        fo3Var.close();
                        return;
                    }
                    return;
                } else if (oh2Var == null) {
                    if (fo3Var != null) {
                        fo3Var.close();
                    }
                    z77 z77Var = i9fVar.b;
                    Integer valueOf = Integer.valueOf(k9f.v(z77Var));
                    int i = z77Var.K1;
                    k9f.q(valueOf);
                    k9f.U.remove(valueOf);
                    k9f.V.remove(valueOf);
                    HashMap hashMap = k9f.R;
                    if (hashMap != null) {
                        hashMap.remove(valueOf);
                    }
                    if (n21.a) {
                        qe4.b("local transcription of msg_id=" + z77Var.j1() + ": unknown language, no words");
                    }
                    fac facVar = z77Var.k;
                    facVar.voiceTranscription = "";
                    facVar.voiceTranscriptionWords = null;
                    facVar.voiceTranscriptionLocal = true;
                    facVar.voiceTranscriptionFinal = true;
                    facVar.voiceTranscriptionOpen = true;
                    facVar.voiceTranscriptionId = 0L;
                    k9f.u(z77Var);
                    ws7 f = ws7.f(i);
                    Boolean bool = Boolean.TRUE;
                    f.k(118, z77Var, null, null, bool, bool);
                    return;
                } else {
                    io3 io3Var = (io3) oh2Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.S(io3Var) && !DictationAsr.N(io3Var) && !DictationAsr.m0(io3Var)) {
                        vb7 vb7Var = new vb7(runnableArr, zArr, oh2Var, i9fVar, xo3.u(oh2Var.o()), new long[2]);
                        runnableArr[0] = vb7Var;
                        DictationAsr.p(vb7Var);
                    }
                    DictationAsr.O0(io3Var, false, new jo3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            i9f i9fVar2 = i9fVar;
                            boolean[] zArr2 = zArr;
                            fo3 fo3Var2 = fo3Var;
                            oh2 oh2Var2 = oh2Var;
                            ArrayList arrayList2 = arrayList;
                            go3 go3Var2 = go3Var;
                            io3[] io3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.t0(runnable);
                                runnableArr2[0] = null;
                                i9fVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                if (fo3Var2 != null) {
                                    fo3Var2.close();
                                }
                            } else if (!z) {
                                if (fo3Var2 != null) {
                                    fo3Var2.close();
                                }
                                if (DictationAsr.m0((io3) oh2Var2.b)) {
                                    String o = oh2Var2.o();
                                    HashMap hashMap2 = k9f.V;
                                    Integer num = i9fVar2.a;
                                    hashMap2.remove(num);
                                    k9f.U.remove(num);
                                    k9f.s(i9fVar2.b, o);
                                    return;
                                }
                                i9fVar2.a(null, null, true);
                            } else {
                                new Thread(new vn3(arrayList2, fo3Var2, oh2Var2, go3Var2, i9fVar2, zArr2), "DictationAsrFile").start();
                            }
                        }
                    });
                    return;
                }
            default:
                ArrayList arrayList2 = this.b;
                fo3 fo3Var2 = this.c;
                oh2 oh2Var2 = this.d;
                go3 go3Var2 = this.e;
                i9f i9fVar2 = this.f;
                boolean[] zArr2 = this.h;
                try {
                    DictationAsr.I0(arrayList2, fo3Var2, oh2Var2, go3Var2, i9fVar2, zArr2, true);
                    return;
                } catch (Throwable th) {
                    qe4.e("Dictation: tinyasr: transcription failed", th);
                    if (fo3Var2 != null) {
                        fo3Var2.close();
                    }
                    pm.h3(new un3(zArr2, i9fVar2, (byte) 3));
                    return;
                }
        }
    }

    public vn3(boolean[] zArr, fo3 fo3Var, oh2 oh2Var, i9f i9fVar, ArrayList arrayList, go3 go3Var) {
        this.h = zArr;
        this.c = fo3Var;
        this.d = oh2Var;
        this.f = i9fVar;
        this.b = arrayList;
        this.e = go3Var;
    }
}
