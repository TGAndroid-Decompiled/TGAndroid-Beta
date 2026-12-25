package defpackage;

import android.content.Context;
import android.content.Intent;
import android.view.View;
public final class ui3 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ui3(zgc zgcVar) {
        this.a = (byte) 2;
        this.c = zgcVar;
        Context context = zgcVar.a.getContext();
        CharSequence charSequence = zgcVar.h;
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
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui3.onClick(android.view.View):void");
    }

    public ui3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ui3(Context context, Intent intent) {
        this.a = (byte) 3;
        this.b = context;
        this.c = intent;
    }
}
