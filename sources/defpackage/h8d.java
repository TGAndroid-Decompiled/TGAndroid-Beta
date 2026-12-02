package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class h8d extends f9 implements b67 {
    public final Context c;
    public final d67 d;
    public aj2 e;
    public WeakReference f;
    public final i8d h;

    public h8d(i8d i8dVar, Context context, aj2 aj2Var) {
        this.h = i8dVar;
        this.c = context;
        this.e = aj2Var;
        d67 d67Var = new d67(context);
        d67Var.l = true;
        this.d = d67Var;
        d67Var.e = this;
    }

    @Override
    public final boolean B(d67 d67Var, MenuItem menuItem) {
        aj2 aj2Var = this.e;
        if (aj2Var != null) {
            return ((hea) aj2Var.b).z(this, menuItem);
        }
        return false;
    }

    @Override
    public final void Q1(d67 d67Var) {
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
        i8d i8dVar = this.h;
        if (i8dVar.i != this) {
            return;
        }
        if (i8dVar.p) {
            i8dVar.j = this;
            i8dVar.k = this.e;
        } else {
            this.e.G(this);
        }
        this.e = null;
        i8dVar.a(false);
        ActionBarContextView actionBarContextView = i8dVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        i8dVar.c.setHideOnContentScrollEnabled(i8dVar.t);
        i8dVar.i = null;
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
    public final d67 d() {
        return this.d;
    }

    @Override
    public final plb e() {
        return new plb(this.c);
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
        d67 d67Var = this.d;
        d67Var.w();
        try {
            this.e.K(this, d67Var);
        } finally {
            d67Var.v();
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
