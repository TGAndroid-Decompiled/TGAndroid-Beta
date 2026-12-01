package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class h7d extends f9 implements i57 {
    public final Context c;
    public final k57 d;
    public ni2 e;
    public WeakReference f;
    public final i7d h;

    public h7d(i7d i7dVar, Context context, ni2 ni2Var) {
        this.h = i7dVar;
        this.c = context;
        this.e = ni2Var;
        k57 k57Var = new k57(context);
        k57Var.l = true;
        this.d = k57Var;
        k57Var.e = this;
    }

    @Override
    public final boolean B(k57 k57Var, MenuItem menuItem) {
        ni2 ni2Var = this.e;
        if (ni2Var != null) {
            return ((rda) ni2Var.b).z(this, menuItem);
        }
        return false;
    }

    @Override
    public final void T1(k57 k57Var) {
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
        i7d i7dVar = this.h;
        if (i7dVar.i != this) {
            return;
        }
        if (i7dVar.p) {
            i7dVar.j = this;
            i7dVar.k = this.e;
        } else {
            this.e.A(this);
        }
        this.e = null;
        i7dVar.a(false);
        ActionBarContextView actionBarContextView = i7dVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        i7dVar.c.setHideOnContentScrollEnabled(i7dVar.t);
        i7dVar.i = null;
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
    public final k57 d() {
        return this.d;
    }

    @Override
    public final vkb e() {
        return new vkb(this.c);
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
        k57 k57Var = this.d;
        k57Var.w();
        try {
            this.e.I(this, k57Var);
        } finally {
            k57Var.v();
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
