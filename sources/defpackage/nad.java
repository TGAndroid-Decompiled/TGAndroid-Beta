package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class nad extends h9 implements k77 {
    public final Context c;
    public final m77 d;
    public jj2 e;
    public WeakReference f;
    public final oad h;

    public nad(oad oadVar, Context context, jj2 jj2Var) {
        this.h = oadVar;
        this.c = context;
        this.e = jj2Var;
        m77 m77Var = new m77(context);
        m77Var.l = true;
        this.d = m77Var;
        m77Var.e = this;
    }

    @Override
    public final boolean A(m77 m77Var, MenuItem menuItem) {
        jj2 jj2Var = this.e;
        if (jj2Var != null) {
            return ((k7d) jj2Var.b).m(this, menuItem);
        }
        return false;
    }

    @Override
    public final void Q1(m77 m77Var) {
        if (this.e != null) {
            h();
            d9 d9Var = this.h.f.d;
            if (d9Var != null) {
                d9Var.l();
            }
        }
    }

    @Override
    public final void b() {
        oad oadVar = this.h;
        if (oadVar.i != this) {
            return;
        }
        if (oadVar.p) {
            oadVar.j = this;
            oadVar.k = this.e;
        } else {
            this.e.C(this);
        }
        this.e = null;
        oadVar.a(false);
        ActionBarContextView actionBarContextView = oadVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        oadVar.c.setHideOnContentScrollEnabled(oadVar.t);
        oadVar.i = null;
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
    public final m77 d() {
        return this.d;
    }

    @Override
    public final cob e() {
        return new cob(this.c);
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
        m77 m77Var = this.d;
        m77Var.w();
        try {
            this.e.I(this, m77Var);
        } finally {
            m77Var.v();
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
