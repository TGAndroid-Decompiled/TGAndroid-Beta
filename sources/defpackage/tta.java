package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
public final class tta extends ai9 {
    public final Context c;
    public final int d;
    public final k0c e;
    public final rta f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public tra r;
    public final kua s;

    public tta(kua kuaVar, Context context, int i, k0c k0cVar) {
        this.s = kuaVar;
        this.c = context;
        this.d = i;
        this.e = k0cVar;
        this.f = new rta(this, i, k0cVar);
        E();
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.s.f1[8].a;
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            fc7 fc7Var = (fc7) arrayList2.get(i2);
            if (fc7Var.X != i) {
                int i3 = fc7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = wi6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                fc7 fc7Var2 = new fc7(this.d, tL_message, false, false);
                fc7Var2.D = 10;
                fc7Var2.U = ac2.b;
                fc7Var2.l0 = true;
                arrayList.add(fc7Var2);
                i = fc7Var.X;
            }
            arrayList.add(fc7Var);
        }
    }

    @Override
    public final int b() {
        return this.n.size();
    }

    @Override
    public final int d(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                return ac2.c((fc7) arrayList.get(i)).ordinal();
            }
        }
        ac2 ac2Var = ac2.a;
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                fc7 fc7Var = (fc7) arrayList.get(i);
                ac2 ac2Var = ac2.M[cj9Var.f];
                ac2 ac2Var2 = ac2.a;
                View view = cj9Var.a;
                if (ac2Var == ac2Var2) {
                    ((yd2) view).K3(fc7Var, null, false, false, false);
                } else {
                    ((im1) view).setMessageObject(fc7Var);
                }
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        ac2 ac2Var = ac2.M[i];
        if (ac2Var == ac2.a) {
            sta staVar = new sta(this.c, this.d, false, null, this.e);
            staVar.setDelegate(this.f);
            return new cj9(staVar);
        }
        return new cj9(im1.B(this.c, ac2Var, false, this.e));
    }
}
