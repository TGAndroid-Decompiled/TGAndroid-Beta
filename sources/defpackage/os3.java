package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class os3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final ys3 c;

    public os3(boolean z, ys3 ys3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = ys3Var;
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
                ys3 ys3Var = this.c;
                ys3[] ys3VarArr = DictationAsr.a;
                if (ys3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(ys3Var.o);
                    ys3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((zs3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                ys3 ys3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (du3.d() && (e = du3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = du3.a();
                Future submit = DictationAsr.g.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        ys3[] ys3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", du3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int G = DictationAsr.G(ys3Var2.b(), du3.f(a, ys3Var2.c), ys3Var2, z3);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, G};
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
                ys3Var2.m = false;
                if (z4) {
                    kq7.g1().edit().putLong("tinyasr_checked_" + ys3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(ys3Var2);
                synchronized (ys3Var2.p) {
                    if (N) {
                        Iterator it = ys3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    ys3Var2.p.clear();
                }
                if (N) {
                    if (z5 || ys3Var2.f == 0) {
                        ys3Var2.l = true;
                        DictationAsr.e.execute(new ts3(ys3Var2, (byte) 0));
                    }
                } else {
                    an.h3(new os3(false, ys3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
