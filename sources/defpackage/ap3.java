package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class ap3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final jp3 c;

    public ap3(boolean z, jp3 jp3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = jp3Var;
    }

    @Override
    public final void run() {
        int i;
        CountDownLatch e;
        boolean z = true;
        int i2 = 0;
        switch (this.a) {
            case 0:
                boolean z2 = this.b;
                jp3 jp3Var = this.c;
                jp3[] jp3VarArr = DictationAsr.a;
                if (jp3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(jp3Var.o);
                    jp3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((kp3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                jp3 jp3Var2 = this.c;
                DictationAsr.u().mkdirs();
                if (nq3.d() && (e = nq3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = nq3.a();
                Future submit = DictationAsr.g.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        jp3[] jp3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.x("silero_vad.onnx", nq3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int x = DictationAsr.x(jp3Var2.b(), nq3.f(a, jp3Var2.c), jp3Var2, z3);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, x};
                boolean z4 = true;
                boolean z5 = false;
                for (int i3 = 0; i3 < 2; i3++) {
                    int i4 = iArr[i3];
                    if (i4 < 0) {
                        z4 = false;
                    }
                    if (i4 > 0) {
                        z5 = true;
                    }
                }
                jp3Var2.m = false;
                if (z4) {
                    lj7.e1().edit().putLong("tinyasr_checked_" + jp3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean C = DictationAsr.C(jp3Var2);
                synchronized (jp3Var2.p) {
                    if (C) {
                        Iterator it = jp3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.U((String) it.next());
                        }
                    }
                    jp3Var2.p.clear();
                }
                if (C) {
                    if (z5 || jp3Var2.f == 0) {
                        jp3Var2.l = true;
                        DictationAsr.e.execute(new xo3(jp3Var2, (byte) 0));
                    }
                } else {
                    bm.f3(new ap3(false, jp3Var2, (byte) 0));
                }
                DictationAsr.p();
                return;
        }
    }
}
