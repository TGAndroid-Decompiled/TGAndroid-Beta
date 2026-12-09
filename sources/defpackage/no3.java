package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class no3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final vo3 c;

    public no3(boolean z, vo3 vo3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = vo3Var;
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
                vo3 vo3Var = this.c;
                vo3[] vo3VarArr = DictationAsr.a;
                if (vo3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(vo3Var.o);
                    vo3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((wo3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                vo3 vo3Var2 = this.c;
                DictationAsr.t().mkdirs();
                if (zp3.d() && (e = zp3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = zp3.a();
                Future submit = DictationAsr.g.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        vo3[] vo3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.w("silero_vad.onnx", zp3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int w = DictationAsr.w(vo3Var2.b(), zp3.f(a, vo3Var2.c), vo3Var2, z3);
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
                vo3Var2.m = false;
                if (z5) {
                    xi7.e1().edit().putLong("tinyasr_checked_" + vo3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean B = DictationAsr.B(vo3Var2);
                synchronized (vo3Var2.p) {
                    if (B) {
                        Iterator it = vo3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.R((String) it.next());
                        }
                    }
                    vo3Var2.p.clear();
                }
                if (B) {
                    if (z4 || vo3Var2.f == 0) {
                        vo3Var2.l = true;
                        DictationAsr.e.execute(new ro3(vo3Var2, (byte) 1));
                    }
                } else {
                    bm.f3(new no3(false, vo3Var2, (byte) 0));
                }
                DictationAsr.p();
                return;
        }
    }
}
