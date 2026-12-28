package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class hz5 extends jf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final kz5 n;

    public hz5(kz5 kz5Var, Context context) {
        this.n = kz5Var;
        this.c = context;
    }

    @Override
    public final void A(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof l06) {
            ((l06) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f != 2) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new d03(this, str, (byte) 1), 200L, 300L);
    }

    @Override
    public final int b() {
        if (this.h) {
            return this.d.size();
        }
        return this.n.w.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (!this.h) {
            if (i == 0) {
                return 1;
            }
            if (i == 1) {
                return 2;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void f() {
        int i;
        super.f();
        kz5 kz5Var = this.n;
        hz5 hz5Var = kz5Var.s;
        if (hz5Var != null && !kz5Var.y) {
            int b = hz5Var.b();
            zab zabVar = kz5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            zabVar.setVisibility(i);
        }
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        ex2 ex2Var;
        CharSequence charSequence;
        if (kg9Var.f == 0) {
            l06 l06Var = (l06) kg9Var.a;
            boolean z = this.h;
            kz5 kz5Var = this.n;
            if (z) {
                ex2Var = (ex2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                ex2Var = (ex2) kz5Var.w.get(i - 2);
                charSequence = null;
            }
            l06Var.a(ex2Var, charSequence);
            boolean containsKey = kz5Var.H.containsKey(ex2Var.b);
            ji2 ji2Var = l06Var.e;
            if (ji2Var != null) {
                ji2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        tfe tfeVar;
        Context context = this.c;
        if (i == 1) {
            tfe tfeVar2 = new tfe(context);
            int i2 = aje.A6;
            tfeVar2.g(i2, i2);
            tfeVar2.u(ki6.M0(2131744983, null), "", false, 2131232380, false);
            tfeVar = tfeVar2;
        } else if (i == 2) {
            tfeVar = new yka(context, (g59) null);
        } else {
            tfeVar = new l06(context, true);
        }
        return new kg9(tfeVar);
    }
}
