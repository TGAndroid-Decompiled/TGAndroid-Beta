package defpackage;

import android.app.Activity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
public final class ep0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public ep0(UserInfoActivity userInfoActivity, jxb jxbVar, TLMethod tLMethod, elb elbVar, t8d t8dVar, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        this.a = (byte) 12;
        this.h = userInfoActivity;
        this.b = jxbVar;
        this.n = tLMethod;
        this.d = elbVar;
        this.e = t8dVar;
        this.c = tLObject;
        this.f = iArr;
        this.r = arrayList;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep0.run():void");
    }

    public ep0(Object obj, jxb jxbVar, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.h = obj;
        this.b = jxbVar;
        this.c = tLObject;
        this.n = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.r = obj6;
    }

    public ep0(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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

    public ep0(TLObject tLObject, zt8 zt8Var, zj0 zj0Var, rjf rjfVar, Activity activity, h7c h7cVar, List list, jxb jxbVar, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = zt8Var;
        this.e = zj0Var;
        this.n = rjfVar;
        this.f = activity;
        this.r = h7cVar;
        this.d = list;
        this.b = jxbVar;
    }

    public ep0(jxb jxbVar, yjf yjfVar, TLObject tLObject, List list, zj0 zj0Var, yjf yjfVar2, e eVar, h7c h7cVar, byte b) {
        this.a = b;
        this.b = jxbVar;
        this.h = yjfVar;
        this.c = tLObject;
        this.d = list;
        this.e = zj0Var;
        this.n = yjfVar2;
        this.f = eVar;
        this.r = h7cVar;
    }
}
