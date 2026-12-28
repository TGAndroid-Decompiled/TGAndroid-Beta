package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class e93 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public e93(g16 g16Var, boolean z, mu7 mu7Var, String str) {
        this.a = (byte) 1;
        this.d = g16Var;
        this.b = z;
        this.e = mu7Var;
        this.c = str;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e93.onClick(android.view.View):void");
    }

    public e93(u98 u98Var, cnc cncVar, ArrayList arrayList, boolean z) {
        this.a = (byte) 2;
        this.d = u98Var;
        this.c = arrayList;
        this.e = cncVar;
        this.b = z;
    }

    public e93(gab gabVar, qzc qzcVar, int i, wie wieVar) {
        this.a = (byte) 7;
        this.d = gabVar;
        this.c = qzcVar;
        this.b = i;
        this.e = wieVar;
    }

    public e93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
