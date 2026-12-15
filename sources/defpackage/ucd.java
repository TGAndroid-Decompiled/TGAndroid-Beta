package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class ucd extends i9 implements l87 {
    public final Context c;
    public final n87 d;
    public vj2 e;
    public WeakReference f;
    public final vcd h;

    public ucd(vcd vcdVar, Context context, vj2 vj2Var) {
        this.h = vcdVar;
        this.c = context;
        this.e = vj2Var;
        n87 n87Var = new n87(context);
        n87Var.l = true;
        this.d = n87Var;
        n87Var.e = this;
    }

    @Override
    public final boolean C(n87 n87Var, MenuItem menuItem) {
        vj2 vj2Var = this.e;
        if (vj2Var != null) {
            return ((s9d) vj2Var.b).n(this, menuItem);
        }
        return false;
    }

    @Override
    public final void R1(n87 n87Var) {
        if (this.e != null) {
            h();
            e9 e9Var = this.h.f.d;
            if (e9Var != null) {
                e9Var.l();
            }
        }
    }

    @Override
    public final void b() {
        vcd vcdVar = this.h;
        if (vcdVar.i != this) {
            return;
        }
        if (vcdVar.p) {
            vcdVar.j = this;
            vcdVar.k = this.e;
        } else {
            this.e.A(this);
        }
        this.e = null;
        vcdVar.a(false);
        ActionBarContextView actionBarContextView = vcdVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        vcdVar.c.setHideOnContentScrollEnabled(vcdVar.t);
        vcdVar.i = null;
    }

    @Override
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override
    public final n87 d() {
        return this.d;
    }

    @Override
    public final aqb e() {
        return new aqb(this.c);
    }

    @Override
    public final CharSequence f() {
        return this.h.f.getSubtitle();
    }

    @Override
    public final CharSequence g() {
        return this.h.f.getTitle();
    }

    @Override
    public final void h() {
        if (this.h.i != this) {
            return;
        }
        n87 n87Var = this.d;
        n87Var.w();
        try {
            this.e.I(this, n87Var);
        } finally {
            n87Var.v();
        }
    }

    @Override
    public final boolean i() {
        return this.h.f.J;
    }

    @Override
    public final void l(View view) {
        this.h.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override
    public final void m(int i) {
        n(this.h.a.getResources().getString(i));
    }

    @Override
    public final void n(CharSequence charSequence) {
        this.h.f.setSubtitle(charSequence);
    }

    @Override
    public final void o(int i) {
        p(this.h.a.getResources().getString(i));
    }

    @Override
    public final void p(CharSequence charSequence) {
        this.h.f.setTitle(charSequence);
    }

    @Override
    public final void q(boolean z) {
        this.a = z;
        this.h.f.setTitleOptional(z);
    }
}
