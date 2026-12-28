package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class np3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final xp3 c;

    public np3(boolean z, xp3 xp3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = xp3Var;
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
                xp3 xp3Var = this.c;
                xp3[] xp3VarArr = DictationAsr.a;
                if (xp3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(xp3Var.o);
                    xp3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((yp3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                xp3 xp3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (cr3.d() && (e = cr3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = cr3.a();
                Future submit = DictationAsr.g.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        xp3[] xp3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", cr3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int G = DictationAsr.G(xp3Var2.b(), cr3.f(a, xp3Var2.c), xp3Var2, z3);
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
                xp3Var2.m = false;
                if (z4) {
                    gj7.g1().edit().putLong("tinyasr_checked_" + xp3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(xp3Var2);
                synchronized (xp3Var2.p) {
                    if (N) {
                        Iterator it = xp3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    xp3Var2.p.clear();
                }
                if (N) {
                    if (z5 || xp3Var2.f == 0) {
                        xp3Var2.l = true;
                        DictationAsr.e.execute(new sp3(xp3Var2, (byte) 0));
                    }
                } else {
                    nm.h3(new np3(false, xp3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
