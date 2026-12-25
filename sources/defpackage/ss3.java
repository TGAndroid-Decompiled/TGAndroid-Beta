package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class ss3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final dt3 c;

    public ss3(boolean z, dt3 dt3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = dt3Var;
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
                dt3 dt3Var = this.c;
                dt3[] dt3VarArr = DictationAsr.a;
                if (dt3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(dt3Var.o);
                    dt3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((et3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                dt3 dt3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (hu3.d() && (e = hu3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = hu3.a();
                Future submit = DictationAsr.g.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        dt3[] dt3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", hu3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int G = DictationAsr.G(dt3Var2.b(), hu3.f(a, dt3Var2.c), dt3Var2, z3);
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
                dt3Var2.m = false;
                if (z4) {
                    cq7.g1().edit().putLong("tinyasr_checked_" + dt3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(dt3Var2);
                synchronized (dt3Var2.p) {
                    if (N) {
                        Iterator it = dt3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    dt3Var2.p.clear();
                }
                if (N) {
                    if (z5 || dt3Var2.f == 0) {
                        dt3Var2.l = true;
                        DictationAsr.e.execute(new ys3(dt3Var2, (byte) 0));
                    }
                } else {
                    cn.g3(new ss3(false, dt3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
