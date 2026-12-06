package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class cad extends h9 implements s67 {
    public final Context c;
    public final u67 d;
    public fj2 e;
    public WeakReference f;
    public final dad h;

    public cad(dad dadVar, Context context, fj2 fj2Var) {
        this.h = dadVar;
        this.c = context;
        this.e = fj2Var;
        u67 u67Var = new u67(context);
        u67Var.l = true;
        this.d = u67Var;
        u67Var.e = this;
    }

    @Override
    public final boolean B(u67 u67Var, MenuItem menuItem) {
        fj2 fj2Var = this.e;
        if (fj2Var != null) {
            return ((zfa) fj2Var.b).B(this, menuItem);
        }
        return false;
    }

    @Override
    public final void P1(u67 u67Var) {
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
        dad dadVar = this.h;
        if (dadVar.i != this) {
            return;
        }
        if (dadVar.p) {
            dadVar.j = this;
            dadVar.k = this.e;
        } else {
            this.e.C(this);
        }
        this.e = null;
        dadVar.a(false);
        ActionBarContextView actionBarContextView = dadVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        dadVar.c.setHideOnContentScrollEnabled(dadVar.t);
        dadVar.i = null;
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
    public final u67 d() {
        return this.d;
    }

    @Override
    public final knb e() {
        return new knb(this.c);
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
        u67 u67Var = this.d;
        u67Var.w();
        try {
            this.e.H(this, u67Var);
        } finally {
            u67Var.v();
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
