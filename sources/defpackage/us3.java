package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class us3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final ft3 c;

    public us3(boolean z, ft3 ft3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = ft3Var;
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
                ft3 ft3Var = this.c;
                ft3[] ft3VarArr = DictationAsr.a;
                if (ft3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(ft3Var.o);
                    ft3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((gt3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                ft3 ft3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (ju3.d() && (e = ju3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = ju3.a();
                Future submit = DictationAsr.g.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        ft3[] ft3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", ju3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int G = DictationAsr.G(ft3Var2.b(), ju3.f(a, ft3Var2.c), ft3Var2, z3);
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
                ft3Var2.m = false;
                if (z4) {
                    pq7.f1().edit().putLong("tinyasr_checked_" + ft3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(ft3Var2);
                synchronized (ft3Var2.p) {
                    if (N) {
                        Iterator it = ft3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    ft3Var2.p.clear();
                }
                if (N) {
                    if (z5 || ft3Var2.f == 0) {
                        ft3Var2.l = true;
                        DictationAsr.e.execute(new at3(ft3Var2, (byte) 0));
                    }
                } else {
                    cn.g3(new us3(false, ft3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
