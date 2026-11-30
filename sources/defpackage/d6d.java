package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class d6d extends f9 implements j47 {
    public final Context c;
    public final l47 d;
    public uh2 e;
    public WeakReference f;
    public final e6d h;

    public d6d(e6d e6dVar, Context context, uh2 uh2Var) {
        this.h = e6dVar;
        this.c = context;
        this.e = uh2Var;
        l47 l47Var = new l47(context);
        l47Var.l = true;
        this.d = l47Var;
        l47Var.e = this;
    }

    @Override
    public final boolean B(l47 l47Var, MenuItem menuItem) {
        uh2 uh2Var = this.e;
        if (uh2Var != null) {
            return ((nca) uh2Var.b).B(this, menuItem);
        }
        return false;
    }

    @Override
    public final void Q1(l47 l47Var) {
        if (this.e != null) {
            h();
            b9 b9Var = this.h.f.d;
            if (b9Var != null) {
                b9Var.l();
            }
        }
    }

    @Override
    public final void b() {
        e6d e6dVar = this.h;
        if (e6dVar.i != this) {
            return;
        }
        if (e6dVar.p) {
            e6dVar.j = this;
            e6dVar.k = this.e;
        } else {
            this.e.M(this);
        }
        this.e = null;
        e6dVar.a(false);
        ActionBarContextView actionBarContextView = e6dVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        e6dVar.c.setHideOnContentScrollEnabled(e6dVar.t);
        e6dVar.i = null;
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
    public final l47 d() {
        return this.d;
    }

    @Override
    public final qjb e() {
        return new qjb(this.c);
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
        l47 l47Var = this.d;
        l47Var.w();
        try {
            this.e.T(this, l47Var);
        } finally {
            l47Var.v();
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
