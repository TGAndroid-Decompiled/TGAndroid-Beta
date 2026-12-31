package defpackage;

import android.content.Context;
import android.content.Intent;
import android.view.View;
public final class ce3 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ce3(j4f j4fVar) {
        this.a = (byte) 3;
        this.c = j4fVar;
        Context context = j4fVar.a.getContext();
        CharSequence charSequence = j4fVar.h;
        ?? obj = new Object();
        obj.e = 4096;
        obj.g = 4096;
        obj.l = null;
        obj.m = null;
        obj.n = false;
        obj.o = false;
        obj.p = 16;
        obj.i = context;
        obj.a = charSequence;
        this.b = obj;
    }

    @Override
    public final void onClick(android.view.View r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce3.onClick(android.view.View):void");
    }

    public ce3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ce3(Context context, Intent intent) {
        this.a = (byte) 4;
        this.b = context;
        this.c = intent;
    }

    public ce3(rd5 rd5Var) {
        this.a = (byte) 1;
        this.c = rd5Var;
        this.b = new bt3(this, (byte) 14);
    }
}
