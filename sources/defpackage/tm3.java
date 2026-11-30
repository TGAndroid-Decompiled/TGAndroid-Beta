package defpackage;

import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;
public final class tm3 implements Runnable {
    public final byte a;
    public final boolean b;
    public final an3 c;

    public tm3(boolean z, an3 an3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = an3Var;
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
                an3 an3Var = this.c;
                an3[] an3VarArr = DictationAsr.a;
                if (an3Var.f == 0) {
                    z = false;
                }
                if (z2 == z) {
                    ArrayList arrayList = new ArrayList(an3Var.l);
                    an3Var.l.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((bn3) obj).a(z2);
                    }
                    return;
                }
                return;
            default:
                final boolean z3 = this.b;
                an3 an3Var2 = this.c;
                DictationAsr.s().mkdirs();
                if (do3.d() && (e = do3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = do3.a();
                Future submit = DictationAsr.f.submit(new Callable() {
                    @Override
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z4 = z3;
                        an3[] an3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.v("silero_vad.onnx", do3.f(arrayList2, "silero-vad"), null, z4));
                    }
                });
                int v = DictationAsr.v(an3Var2.b(), do3.f(a, an3Var2.c), an3Var2, z3);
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
                an3Var2.j = false;
                if (z5) {
                    ef7.e1().edit().putLong("tinyasr_checked_" + an3Var2.a, System.currentTimeMillis()).apply();
                }
                if (DictationAsr.z(an3Var2) && (z4 || an3Var2.f == 0)) {
                    an3Var2.i = true;
                    DictationAsr.d.execute(new xm3(an3Var2, (byte) 1));
                } else if (!DictationAsr.z(an3Var2)) {
                    hl.d3(new tm3(false, an3Var2, (byte) 0));
                }
                DictationAsr.o();
                return;
        }
    }
}
