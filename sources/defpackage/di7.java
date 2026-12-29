package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class di7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public di7(ua8 ua8Var, TLObject tLObject, String str, upc upcVar, l01 l01Var, TLRPC.TL_error tL_error, kf4 kf4Var) {
        this.a = (byte) 15;
        this.b = ua8Var;
        this.f = tLObject;
        this.h = str;
        this.c = upcVar;
        this.e = l01Var;
        this.d = tL_error;
        this.n = kf4Var;
    }

    private final void a() {
        h7b h7bVar = (h7b) this.b;
        List list = (List) this.f;
        b15 b15Var = (b15) this.h;
        jbc jbcVar = (jbc) this.c;
        dtc dtcVar = (dtc) this.d;
        fk0 fk0Var = (fk0) this.e;
        Activity activity = (Activity) this.n;
        if (list.isEmpty()) {
            nm.h3(new y5b(b15Var, (byte) 0));
            return;
        }
        zy8 zy8Var = (zy8) list.get(0);
        wy8 a = zy8Var.a();
        if (a == null) {
            nm.h3(new y5b(b15Var, (byte) 1));
            return;
        }
        jbcVar.currency = a.c;
        jbcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
        ?? tLMethod = new TLMethod();
        tLMethod.purpose = jbcVar;
        ConnectionsManager.getInstance(h7bVar.a).sendRequest(tLMethod, new ip0(zy8Var, fk0Var, (nbf) b15Var, activity, (dbc) jbcVar, list, (byte) 6));
    }

    private final void b() {
        String str;
        h7b h7bVar = (h7b) this.b;
        TLObject tLObject = (TLObject) this.f;
        dc7 dc7Var = (dc7) this.h;
        c7c c7cVar = (c7c) this.c;
        ubf ubfVar = (ubf) this.e;
        v41 v41Var = (v41) this.n;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        if (tLObject instanceof vhd) {
            h7bVar.Y(dc7Var, c7cVar, (vhd) tLObject, ubfVar);
            return;
        }
        ubfVar.a(Boolean.FALSE);
        if (tL_error != null) {
            str = tL_error.text;
        } else {
            str = "FAILED_GETTING_FORM";
        }
        v41Var.Q(2131624012, 36, fj6.a0(null, null, 2131743293, str)).j();
    }

    private final void c() {
        cab cabVar = (cab) this.b;
        hg6[] hg6VarArr = (hg6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        bf9 bf9Var = (bf9) this.e;
        ye9 ye9Var = (ye9) this.n;
        if (cabVar.m1) {
            hg6 hg6Var = hg6VarArr[0];
            if (hg6Var == null) {
                hg6Var = cabVar.I1.c(cabVar.J1);
                hg6VarArr[0] = hg6Var;
            }
            if (hg6Var != null) {
                hg6Var.setDrawStar(false);
                hg6Var.getLocationInWindow(iArr);
                TextView textView = hg6Var.I;
                to2[] to2VarArr = hg6Var.K;
                if (to2VarArr[0] != null && textView.getLayout() != null) {
                    float x = textView.getX() + textView.getPaddingLeft() + to2VarArr[0].r;
                    float y = textView.getY() + textView.getPaddingTop();
                    to2 to2Var = to2VarArr[0];
                    float f = y + to2Var.s;
                    rectF.set(x, f, to2Var.c.getBounds().width() + x, to2VarArr[0].c.getBounds().height() + f);
                }
                rectF.offset(iArr[0], iArr[1]);
                return;
            }
            return;
        }
        view.getLocationInWindow(iArr);
        rectF.set(nm.M(4.0f) + iArr[0] + bf9Var.b + ye9Var.w, ((ye9Var.A - nm.M(22.0f)) / 2.0f) + iArr[1] + bf9Var.c + ye9Var.x, nm.M(26.0f) + iArr[0] + bf9Var.b + ye9Var.w, ((nm.M(22.0f) + ye9Var.A) / 2.0f) + iArr[1] + bf9Var.c + ye9Var.x);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.di7.run():void");
    }

    public di7(yv1 yv1Var, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, ao1 ao1Var, String str, mr1 mr1Var) {
        this.a = (byte) 6;
        this.b = yv1Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = ao1Var;
        this.e = str;
        this.n = mr1Var;
    }

    public di7(kv1 kv1Var, ze zeVar, TLObject tLObject, HashSet hashSet, a7c a7cVar, dc7 dc7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = kv1Var;
        this.c = zeVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = a7cVar;
        this.n = dc7Var;
        this.d = tL_error;
    }

    public di7(h7b h7bVar, TLObject tLObject, dc7 dc7Var, c7c c7cVar, ubf ubfVar, v41 v41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 19;
        this.b = h7bVar;
        this.f = tLObject;
        this.h = dc7Var;
        this.c = c7cVar;
        this.e = ubfVar;
        this.n = v41Var;
        this.d = tL_error;
    }

    public di7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public di7(TLRPC.TL_error tL_error, ubf ubfVar, TLObject tLObject, mk7 mk7Var, g7c g7cVar, e eVar, ubf ubfVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = ubfVar;
        this.h = tLObject;
        this.b = mk7Var;
        this.c = g7cVar;
        this.e = eVar;
        this.n = ubfVar2;
    }

    public di7(LaunchActivity launchActivity, ze zeVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, cpd cpdVar) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = zeVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = cpdVar;
    }
}
