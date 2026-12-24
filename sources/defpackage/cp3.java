package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class cp3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final np3 c;

    public cp3(boolean z, np3 np3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = np3Var;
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
                np3 np3Var = this.c;
                np3[] np3VarArr = DictationAsr.a;
                if (np3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(np3Var.o);
                    np3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((op3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                np3 np3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (rq3.d() && (e = rq3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = rq3.a();
                Future submit = DictationAsr.g.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        np3[] np3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", rq3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int G = DictationAsr.G(np3Var2.b(), rq3.f(a, np3Var2.c), np3Var2, z3);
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
                np3Var2.m = false;
                if (z4) {
                    pk7.e1().edit().putLong("tinyasr_checked_" + np3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(np3Var2);
                synchronized (np3Var2.p) {
                    if (N) {
                        Iterator it = np3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    np3Var2.p.clear();
                }
                if (N) {
                    if (z5 || np3Var2.f == 0) {
                        np3Var2.l = true;
                        DictationAsr.e.execute(new xo3(np3Var2, (byte) 0));
                    }
                } else {
                    bm.g3(new cp3(false, np3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
