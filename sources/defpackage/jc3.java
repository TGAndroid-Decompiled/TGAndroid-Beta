package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jc3 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jc3(g76 g76Var, boolean z, x18 x18Var, String str) {
        this.a = (byte) 1;
        this.d = g76Var;
        this.b = z;
        this.e = x18Var;
        this.c = str;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc3.onClick(android.view.View):void");
    }

    public jc3(wh8 wh8Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = wh8Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    public jc3(vlb vlbVar, TLRPC.User user, int i, h8c h8cVar) {
        this.a = (byte) 7;
        this.d = vlbVar;
        this.c = user;
        this.b = i;
        this.e = h8cVar;
    }

    public jc3(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
