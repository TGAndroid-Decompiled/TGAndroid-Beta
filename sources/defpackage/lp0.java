package defpackage;

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
public final class lp0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public lp0(UserInfoActivity userInfoActivity, TLRPC.TL_error tL_error, TLMethod tLMethod, gqb gqbVar, rzc rzcVar, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        this.a = (byte) 12;
        this.h = userInfoActivity;
        this.b = tL_error;
        this.n = tLMethod;
        this.d = gqbVar;
        this.e = rzcVar;
        this.c = tLObject;
        this.f = iArr;
        this.r = arrayList;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp0.run():void");
    }

    public lp0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.h = obj;
        this.b = tL_error;
        this.c = tLObject;
        this.n = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.r = obj6;
    }

    public lp0(TLObject tLObject, ix8 ix8Var, fk0 fk0Var, w7f w7fVar, Activity activity, m8c m8cVar, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = ix8Var;
        this.e = fk0Var;
        this.n = w7fVar;
        this.f = activity;
        this.r = m8cVar;
        this.d = list;
        this.b = tL_error;
    }

    public lp0(TLRPC.TL_error tL_error, d8f d8fVar, TLObject tLObject, List list, fk0 fk0Var, d8f d8fVar2, e eVar, m8c m8cVar, byte b) {
        this.a = b;
        this.b = tL_error;
        this.h = d8fVar;
        this.c = tLObject;
        this.d = list;
        this.e = fk0Var;
        this.n = d8fVar2;
        this.f = eVar;
        this.r = m8cVar;
    }

    public lp0(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.n = obj3;
        this.c = serializable;
        this.d = obj4;
        this.e = obj5;
        this.f = obj6;
        this.r = obj7;
    }
}
