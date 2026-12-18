package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class pr3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final yr3 c;

    public pr3(boolean z, yr3 yr3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = yr3Var;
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
                yr3 yr3Var = this.c;
                yr3[] yr3VarArr = DictationAsr.a;
                if (yr3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(yr3Var.o);
                    yr3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((zr3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                yr3 yr3Var2 = this.c;
                DictationAsr.u().mkdirs();
                if (ct3.d() && (e = ct3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = ct3.a();
                Future submit = DictationAsr.g.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        yr3[] yr3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.x("silero_vad.onnx", ct3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int x = DictationAsr.x(yr3Var2.b(), ct3.f(a, yr3Var2.c), yr3Var2, z3);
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
                yr3Var2.m = false;
                if (z4) {
                    ep7.e1().edit().putLong("tinyasr_checked_" + yr3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean D = DictationAsr.D(yr3Var2);
                synchronized (yr3Var2.p) {
                    if (D) {
                        Iterator it = yr3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.V((String) it.next());
                        }
                    }
                    yr3Var2.p.clear();
                }
                if (D) {
                    if (z5 || yr3Var2.f == 0) {
                        yr3Var2.l = true;
                        DictationAsr.e.execute(new lr3(yr3Var2, (byte) 0));
                    }
                } else {
                    cm.f3(new pr3(false, yr3Var2, (byte) 0));
                }
                DictationAsr.p();
                return;
        }
    }
}
