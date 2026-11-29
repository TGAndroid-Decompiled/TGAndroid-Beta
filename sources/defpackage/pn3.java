package defpackage;

import java.util.HashMap;
import org.telegram.ui.Dictation.DictationAsr;
public final class pn3 implements vn3 {
    public final byte a = 1;
    public final boolean[] b;
    public final float[] c;
    public final wn3 d;
    public final tn3 e;

    public pn3(boolean[] zArr, wn3 wn3Var, t5c t5cVar, float[] fArr) {
        this.b = zArr;
        this.d = wn3Var;
        this.e = t5cVar;
        this.c = fArr;
    }

    @Override
    public final void a(boolean z) {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                wn3 wn3Var = this.d;
                t5c t5cVar = (t5c) this.e;
                float[] fArr = this.c;
                un3[] un3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (!z) {
                        un3 un3Var = (un3) wn3Var.b;
                        if (un3Var != null && un3Var.f == 0 && !DictationAsr.z(un3Var) && !xo3.b()) {
                            HashMap hashMap = v5c.T;
                            Integer num = t5cVar.a;
                            hashMap.remove(num);
                            v5c.S.remove(num);
                            v5c.p(t5cVar.b);
                            return;
                        }
                        t5cVar.a(null, null, true);
                        return;
                    }
                    new Thread(new mn3(fArr, wn3Var, t5cVar, zArr), "DictationAsrFile").start();
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                hab habVar = (hab) this.e;
                float[] fArr2 = this.c;
                wn3 wn3Var2 = this.d;
                un3[] un3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    if (!z) {
                        habVar.a(null, null, true);
                        return;
                    } else {
                        new Thread(new bp1(fArr2, wn3Var2, habVar, zArr2, (byte) 13), "DictationAsrFile").start();
                        return;
                    }
                }
                return;
        }
    }

    public pn3(boolean[] zArr, hab habVar, float[] fArr, wn3 wn3Var) {
        this.b = zArr;
        this.e = habVar;
        this.c = fArr;
        this.d = wn3Var;
    }
}
