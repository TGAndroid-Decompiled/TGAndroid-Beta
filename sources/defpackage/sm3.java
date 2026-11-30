package defpackage;

import java.util.HashMap;
import org.telegram.ui.Dictation.DictationAsr;
public final class sm3 implements ym3 {
    public final byte a = 1;
    public final boolean[] b;
    public final float[] c;
    public final zm3 d;
    public final wm3 e;

    public sm3(boolean[] zArr, zm3 zm3Var, j5c j5cVar, float[] fArr) {
        this.b = zArr;
        this.d = zm3Var;
        this.e = j5cVar;
        this.c = fArr;
    }

    @Override
    public final void a(boolean z) {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                zm3 zm3Var = this.d;
                j5c j5cVar = (j5c) this.e;
                float[] fArr = this.c;
                xm3[] xm3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (!z) {
                        xm3 xm3Var = (xm3) zm3Var.b;
                        if (xm3Var != null && xm3Var.f == 0 && !DictationAsr.z(xm3Var) && !ao3.b()) {
                            HashMap hashMap = l5c.T;
                            Integer num = j5cVar.a;
                            hashMap.remove(num);
                            l5c.S.remove(num);
                            l5c.p(j5cVar.b);
                            return;
                        }
                        j5cVar.a(null, null, true);
                        return;
                    }
                    new Thread(new pm3(fArr, zm3Var, j5cVar, zArr), "DictationAsrFile").start();
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                y9b y9bVar = (y9b) this.e;
                float[] fArr2 = this.c;
                zm3 zm3Var2 = this.d;
                xm3[] xm3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    if (!z) {
                        y9bVar.a(null, null, true);
                        return;
                    } else {
                        new Thread(new co1(fArr2, zm3Var2, y9bVar, zArr2, (byte) 13), "DictationAsrFile").start();
                        return;
                    }
                }
                return;
        }
    }

    public sm3(boolean[] zArr, y9b y9bVar, float[] fArr, zm3 zm3Var) {
        this.b = zArr;
        this.e = y9bVar;
        this.c = fArr;
        this.d = zm3Var;
    }
}
