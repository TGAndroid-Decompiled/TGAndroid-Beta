package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class ue4 {
    public static ue4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public ue4(Context context) {
        this.d = context;
    }

    public static ue4 c() {
        ue4 ue4Var = e;
        if (ue4Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return ue4Var;
    }

    public final ve4 a() {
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
            return new ve4(new p1e((Context) this.d, (toe) obj));
        }
        nn6.k("Invalid build options");
        return null;
    }

    public final kjd b(String str) {
        d();
        kjd kjdVar = (kjd) ((HashMap) this.d).get(str);
        if (kjdVar == null) {
            return null;
        }
        kjdVar.a = Math.max(kjdVar.a, System.currentTimeMillis());
        e();
        return kjdVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.b(new hjd(this, (byte) 1));
        }
    }

    public final void e() {
        cm.r(new hjd(this, (byte) 0));
        if (this.c) {
            return;
        }
        hjd hjdVar = new hjd(this, (byte) 0);
        boolean z = g31.a;
        cm.g3(hjdVar, 1000L);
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
