package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class f93 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public f93(h16 h16Var, boolean z, uv7 uv7Var, String str) {
        this.a = (byte) 1;
        this.d = h16Var;
        this.b = z;
        this.e = uv7Var;
        this.c = str;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f93.onClick(android.view.View):void");
    }

    public f93(mb8 mb8Var, upc upcVar, ArrayList arrayList, boolean z) {
        this.a = (byte) 2;
        this.d = mb8Var;
        this.c = arrayList;
        this.e = upcVar;
        this.b = z;
    }

    public f93(zbb zbbVar, k2d k2dVar, int i, ule uleVar) {
        this.a = (byte) 7;
        this.d = zbbVar;
        this.c = k2dVar;
        this.b = i;
        this.e = uleVar;
    }

    public f93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
