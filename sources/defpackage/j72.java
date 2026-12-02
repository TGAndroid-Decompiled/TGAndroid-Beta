package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
public final class j72 {
    public float a;
    public int b;
    public int c;
    public int d;
    public final Object e;
    public final Object f;
    public Object g;
    public final Object h;

    public j72(Context context, zo3 zo3Var) {
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.h = new int[]{Integer.MAX_VALUE, 0};
        this.e = context;
        this.f = zo3Var;
    }

    public static float b(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return 1000.0f / f;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j72.a():void");
    }

    public j72(p72 p72Var, ArrayList arrayList) {
        this.h = p72Var;
        this.e = new ArrayList();
        this.g = new HashMap();
        this.f = arrayList;
        a();
    }
}
