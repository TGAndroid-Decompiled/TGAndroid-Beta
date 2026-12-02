package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class do3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final lo3 c;

    public do3(boolean z, lo3 lo3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = lo3Var;
    }

    @Override
    public final void run() {
        int i;
        CountDownLatch e;
        int i2 = 0;
        boolean z = true;
        switch (this.a) {
            case 0:
                boolean z2 = this.b;
                lo3 lo3Var = this.c;
                lo3[] lo3VarArr = DictationAsr.a;
                if (lo3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(lo3Var.l);
                    lo3Var.l.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((mo3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                lo3 lo3Var2 = this.c;
                DictationAsr.s().mkdirs();
                if (qp3.d() && (e = qp3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = qp3.a();
                Future submit = DictationAsr.g.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        lo3[] lo3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.v("silero_vad.onnx", qp3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int v = DictationAsr.v(lo3Var2.b(), qp3.f(a, lo3Var2.c), lo3Var2, z3);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, v};
                boolean z4 = false;
                boolean z5 = true;
                for (int i3 = 0; i3 < 2; i3++) {
                    int i4 = iArr[i3];
                    if (i4 < 0) {
                        z5 = false;
                    }
                    if (i4 > 0) {
                        z4 = true;
                    }
                }
                lo3Var2.j = false;
                if (z5) {
                    zg7.e1().edit().putLong("tinyasr_checked_" + lo3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean z6 = DictationAsr.z(lo3Var2);
                synchronized (lo3Var2.m) {
                    if (z6) {
                        Iterator it = lo3Var2.m.iterator();
                        while (it.hasNext()) {
                            DictationAsr.N((String) it.next());
                        }
                    }
                    lo3Var2.m.clear();
                }
                if (z6) {
                    if (z4 || lo3Var2.f == 0) {
                        lo3Var2.i = true;
                        DictationAsr.e.execute(new ho3(lo3Var2, (byte) 1));
                    }
                } else {
                    ol.d3(new do3(false, lo3Var2, (byte) 0));
                }
                DictationAsr.o();
                return;
        }
    }
}
