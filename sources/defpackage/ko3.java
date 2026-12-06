package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class ko3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final so3 c;

    public ko3(boolean z, so3 so3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = so3Var;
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
                so3 so3Var = this.c;
                so3[] so3VarArr = DictationAsr.a;
                if (so3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(so3Var.o);
                    so3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((to3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                so3 so3Var2 = this.c;
                DictationAsr.t().mkdirs();
                if (wp3.d() && (e = wp3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = wp3.a();
                Future submit = DictationAsr.g.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        so3[] so3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.w("silero_vad.onnx", wp3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int w = DictationAsr.w(so3Var2.b(), wp3.f(a, so3Var2.c), so3Var2, z3);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, w};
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
                so3Var2.m = false;
                if (z5) {
                    qh7.e1().edit().putLong("tinyasr_checked_" + so3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean B = DictationAsr.B(so3Var2);
                synchronized (so3Var2.p) {
                    if (B) {
                        Iterator it = so3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.R((String) it.next());
                        }
                    }
                    so3Var2.p.clear();
                }
                if (B) {
                    if (z4 || so3Var2.f == 0) {
                        so3Var2.l = true;
                        DictationAsr.e.execute(new oo3(so3Var2, (byte) 1));
                    }
                } else {
                    ul.e3(new ko3(false, so3Var2, (byte) 0));
                }
                DictationAsr.p();
                return;
        }
    }
}
