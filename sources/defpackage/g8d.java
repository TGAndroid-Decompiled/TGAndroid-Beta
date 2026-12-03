package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class g8d extends f9 implements a67 {
    public final Context c;
    public final c67 d;
    public aj2 e;
    public WeakReference f;
    public final h8d h;

    public g8d(h8d h8dVar, Context context, aj2 aj2Var) {
        this.h = h8dVar;
        this.c = context;
        this.e = aj2Var;
        c67 c67Var = new c67(context);
        c67Var.l = true;
        this.d = c67Var;
        c67Var.e = this;
    }

    @Override
    public final boolean B(c67 c67Var, MenuItem menuItem) {
        aj2 aj2Var = this.e;
        if (aj2Var != null) {
            return ((gea) aj2Var.b).z(this, menuItem);
        }
        return false;
    }

    @Override
    public final void Q1(c67 c67Var) {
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
        h8d h8dVar = this.h;
        if (h8dVar.i != this) {
            return;
        }
        if (h8dVar.p) {
            h8dVar.j = this;
            h8dVar.k = this.e;
        } else {
            this.e.G(this);
        }
        this.e = null;
        h8dVar.a(false);
        ActionBarContextView actionBarContextView = h8dVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        h8dVar.c.setHideOnContentScrollEnabled(h8dVar.t);
        h8dVar.i = null;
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
    public final c67 d() {
        return this.d;
    }

    @Override
    public final olb e() {
        return new olb(this.c);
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
        c67 c67Var = this.d;
        c67Var.w();
        try {
            this.e.K(this, c67Var);
        } finally {
            c67Var.v();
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
