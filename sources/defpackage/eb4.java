package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class eb4 {
    public static eb4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public eb4(Context context) {
        this.d = context;
    }

    public static eb4 c() {
        eb4 eb4Var = e;
        if (eb4Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return eb4Var;
    }

    public final fb4 a() {
        boolean z;
        ?? obj = new Object();
        boolean z2 = this.c;
        obj.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        obj.b = z3 ? 1 : 0;
        boolean z4 = false;
        obj.c = 0;
        obj.d = false;
        obj.e = this.b;
        obj.f = -1.0f;
        if (!z2 && z3) {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        } else {
            z = true;
        }
        if (obj.b == 2 && obj.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new fb4(new pud((Context) this.d, (whe) obj));
        }
        vi6.i("Invalid build options");
        return null;
    }

    public final icd b(String str) {
        d();
        icd icdVar = (icd) ((HashMap) this.d).get(str);
        if (icdVar == null) {
            return null;
        }
        icdVar.a = Math.max(icdVar.a, System.currentTimeMillis());
        e();
        return icdVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.b(new fcd(this, (byte) 1));
        }
    }

    public final void e() {
        bm.r(new fcd(this, (byte) 0));
        if (this.c) {
            return;
        }
        fcd fcdVar = new fcd(this, (byte) 0);
        boolean z = l21.a;
        bm.h3(fcdVar, 1000L);
    }

    public final void f(int i) {
        if (i != 0 && i != 1 && i != 2) {
            StringBuilder sb = new StringBuilder(34);
            sb.append("Invalid landmark type: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        this.a = i;
    }

    public final void g(int i) {
        if (i != 0 && i != 1 && i != 2) {
            StringBuilder sb = new StringBuilder(25);
            sb.append("Invalid mode: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        this.c = i;
    }
}
