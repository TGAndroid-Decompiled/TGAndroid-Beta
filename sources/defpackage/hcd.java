package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class hcd extends i9 implements f87 {
    public final Context c;
    public final h87 d;
    public vj2 e;
    public WeakReference f;
    public final icd h;

    public hcd(icd icdVar, Context context, vj2 vj2Var) {
        this.h = icdVar;
        this.c = context;
        this.e = vj2Var;
        h87 h87Var = new h87(context);
        h87Var.l = true;
        this.d = h87Var;
        h87Var.e = this;
    }

    @Override
    public final boolean C(h87 h87Var, MenuItem menuItem) {
        vj2 vj2Var = this.e;
        if (vj2Var != null) {
            return ((f9d) vj2Var.b).n(this, menuItem);
        }
        return false;
    }

    @Override
    public final void R1(h87 h87Var) {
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
        icd icdVar = this.h;
        if (icdVar.i != this) {
            return;
        }
        if (icdVar.p) {
            icdVar.j = this;
            icdVar.k = this.e;
        } else {
            this.e.A(this);
        }
        this.e = null;
        icdVar.a(false);
        ActionBarContextView actionBarContextView = icdVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        icdVar.c.setHideOnContentScrollEnabled(icdVar.t);
        icdVar.i = null;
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
    public final h87 d() {
        return this.d;
    }

    @Override
    public final npb e() {
        return new npb(this.c);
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
        h87 h87Var = this.d;
        h87Var.w();
        try {
            this.e.I(this, h87Var);
        } finally {
            h87Var.v();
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
