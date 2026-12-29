package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class op3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final yp3 c;

    public op3(boolean z, yp3 yp3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = yp3Var;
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
                yp3 yp3Var = this.c;
                yp3[] yp3VarArr = DictationAsr.a;
                if (yp3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(yp3Var.o);
                    yp3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((zp3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                yp3 yp3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (dr3.d() && (e = dr3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = dr3.a();
                Future submit = DictationAsr.g.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        yp3[] yp3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", dr3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int G = DictationAsr.G(yp3Var2.b(), dr3.f(a, yp3Var2.c), yp3Var2, z3);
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
                yp3Var2.m = false;
                if (z4) {
                    mk7.g1().edit().putLong("tinyasr_checked_" + yp3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(yp3Var2);
                synchronized (yp3Var2.p) {
                    if (N) {
                        Iterator it = yp3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    yp3Var2.p.clear();
                }
                if (N) {
                    if (z5 || yp3Var2.f == 0) {
                        yp3Var2.l = true;
                        DictationAsr.e.execute(new tp3(yp3Var2, (byte) 0));
                    }
                } else {
                    nm.h3(new op3(false, yp3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
