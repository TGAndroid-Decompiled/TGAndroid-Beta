package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class ls3 implements Runnable {
    public final byte a = 1;
    public final ArrayList b;
    public final vs3 c;
    public final t63 d;
    public final ws3 e;
    public final t6e f;
    public final boolean[] h;

    public ls3(ArrayList arrayList, vs3 vs3Var, t63 t63Var, ws3 ws3Var, t6e t6eVar, boolean[] zArr) {
        this.b = arrayList;
        this.c = vs3Var;
        this.d = t63Var;
        this.e = ws3Var;
        this.f = t6eVar;
        this.h = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.h;
                final vs3 vs3Var = this.c;
                final t63 t63Var = this.d;
                final t6e t6eVar = this.f;
                final ArrayList arrayList = this.b;
                final ws3 ws3Var = this.e;
                ys3[] ys3VarArr = DictationAsr.a;
                if (zArr[0]) {
                    if (vs3Var != null) {
                        vs3Var.close();
                        return;
                    }
                    return;
                } else if (t63Var == null) {
                    if (vs3Var != null) {
                        vs3Var.close();
                    }
                    vh7 vh7Var = t6eVar.b;
                    Integer valueOf = Integer.valueOf(v6e.v(vh7Var));
                    int i = vh7Var.K1;
                    v6e.q(valueOf);
                    v6e.U.remove(valueOf);
                    v6e.V.remove(valueOf);
                    HashMap hashMap = v6e.R;
                    if (hashMap != null) {
                        hashMap.remove(valueOf);
                    }
                    if (a41.a) {
                        mk4.b("local transcription of msg_id=" + vh7Var.i1() + ": unknown language, no words");
                    }
                    TLRPC.Message message = vh7Var.k;
                    message.voiceTranscription = "";
                    message.voiceTranscriptionWords = null;
                    message.voiceTranscriptionLocal = true;
                    message.voiceTranscriptionFinal = true;
                    message.voiceTranscriptionOpen = true;
                    message.voiceTranscriptionId = 0L;
                    v6e.u(vh7Var);
                    e38 f = e38.f(i);
                    Boolean bool = Boolean.TRUE;
                    f.k(118, vh7Var, null, null, bool, bool);
                    return;
                } else {
                    ys3 ys3Var = (ys3) t63Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.S(ys3Var) && !DictationAsr.N(ys3Var) && !DictationAsr.m0(ys3Var)) {
                        ul7 ul7Var = new ul7(runnableArr, zArr, t63Var, t6eVar, nt3.t(t63Var.o()), new long[2]);
                        runnableArr[0] = ul7Var;
                        DictationAsr.p(ul7Var);
                    }
                    DictationAsr.O0(ys3Var, false, new zs3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            t6e t6eVar2 = t6eVar;
                            boolean[] zArr2 = zArr;
                            vs3 vs3Var2 = vs3Var;
                            t63 t63Var2 = t63Var;
                            ArrayList arrayList2 = arrayList;
                            ws3 ws3Var2 = ws3Var;
                            ys3[] ys3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.t0(runnable);
                                runnableArr2[0] = null;
                                t6eVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                if (vs3Var2 != null) {
                                    vs3Var2.close();
                                }
                            } else if (!z) {
                                if (vs3Var2 != null) {
                                    vs3Var2.close();
                                }
                                if (DictationAsr.m0((ys3) t63Var2.b)) {
                                    String o = t63Var2.o();
                                    HashMap hashMap2 = v6e.V;
                                    Integer num = t6eVar2.a;
                                    hashMap2.remove(num);
                                    v6e.U.remove(num);
                                    v6e.s(t6eVar2.b, o);
                                    return;
                                }
                                t6eVar2.a(null, null, true);
                            } else {
                                new Thread(new ls3(arrayList2, vs3Var2, t63Var2, ws3Var2, t6eVar2, zArr2), "DictationAsrFile").start();
                            }
                        }
                    });
                    return;
                }
            default:
                ArrayList arrayList2 = this.b;
                vs3 vs3Var2 = this.c;
                t63 t63Var2 = this.d;
                ws3 ws3Var2 = this.e;
                t6e t6eVar2 = this.f;
                boolean[] zArr2 = this.h;
                try {
                    DictationAsr.I0(arrayList2, vs3Var2, t63Var2, ws3Var2, t6eVar2, zArr2, true);
                    return;
                } catch (Throwable th) {
                    mk4.e("Dictation: tinyasr: transcription failed", th);
                    if (vs3Var2 != null) {
                        vs3Var2.close();
                    }
                    an.h3(new ks3(zArr2, t6eVar2, (byte) 3));
                    return;
                }
        }
    }

    public ls3(boolean[] zArr, vs3 vs3Var, t63 t63Var, t6e t6eVar, ArrayList arrayList, ws3 ws3Var) {
        this.h = zArr;
        this.c = vs3Var;
        this.d = t63Var;
        this.f = t6eVar;
        this.b = arrayList;
        this.e = ws3Var;
    }
}
