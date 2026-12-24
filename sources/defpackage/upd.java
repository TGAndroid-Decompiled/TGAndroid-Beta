package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class upd extends i9 implements of7 {
    public final Context c;
    public final qf7 d;
    public ab7 e;
    public WeakReference f;
    public final vpd h;

    public upd(vpd vpdVar, Context context, ab7 ab7Var) {
        this.h = vpdVar;
        this.c = context;
        this.e = ab7Var;
        qf7 qf7Var = new qf7(context);
        qf7Var.l = true;
        this.d = qf7Var;
        qf7Var.e = this;
    }

    @Override
    public final void P1(qf7 qf7Var) {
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
        vpd vpdVar = this.h;
        if (vpdVar.i != this) {
            return;
        }
        if (vpdVar.p) {
            vpdVar.j = this;
            vpdVar.k = this.e;
        } else {
            this.e.u(this);
        }
        this.e = null;
        vpdVar.a(false);
        ActionBarContextView actionBarContextView = vpdVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        vpdVar.c.setHideOnContentScrollEnabled(vpdVar.t);
        vpdVar.i = null;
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
    public final qf7 d() {
        return this.d;
    }

    @Override
    public final c0c e() {
        return new c0c(this.c);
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
        qf7 qf7Var = this.d;
        qf7Var.w();
        try {
            this.e.E(this, qf7Var);
        } finally {
            qf7Var.v();
        }
    }

    @Override
    public final boolean i() {
        return this.h.f.M;
    }

    @Override
    public final void l(View view) {
        this.h.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override
    public final boolean m(qf7 qf7Var, MenuItem menuItem) {
        ab7 ab7Var = this.e;
        if (ab7Var != null) {
            return ((qra) ab7Var.b).Q(this, menuItem);
        }
        return false;
    }

    @Override
    public final void n(int i) {
        o(this.h.a.getResources().getString(i));
    }

    @Override
    public final void o(CharSequence charSequence) {
        this.h.f.setSubtitle(charSequence);
    }

    @Override
    public final void p(int i) {
        q(this.h.a.getResources().getString(i));
    }

    @Override
    public final void q(CharSequence charSequence) {
        this.h.f.setTitle(charSequence);
    }

    @Override
    public final void r(boolean z) {
        this.a = z;
        this.h.f.setTitleOptional(z);
    }
}
