package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class d3g extends g9 implements n97 {
    public final Context c;
    public final p97 d;
    public c57 e;
    public WeakReference f;
    public final e3g h;

    public d3g(e3g e3gVar, Context context, c57 c57Var) {
        this.h = e3gVar;
        this.c = context;
        this.e = c57Var;
        p97 p97Var = new p97(context);
        p97Var.l = true;
        this.d = p97Var;
        p97Var.e = this;
    }

    @Override
    public final void b() {
        e3g e3gVar = this.h;
        if (e3gVar.i != this) {
            return;
        }
        if (e3gVar.p) {
            e3gVar.j = this;
            e3gVar.k = this.e;
        } else {
            this.e.y(this);
        }
        this.e = null;
        e3gVar.a(false);
        ActionBarContextView actionBarContextView = e3gVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        e3gVar.c.setHideOnContentScrollEnabled(e3gVar.t);
        e3gVar.i = null;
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
    public final p97 d() {
        return this.d;
    }

    @Override
    public final fqb e() {
        return new fqb(this.c);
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
        p97 p97Var = this.d;
        p97Var.w();
        try {
            this.e.E(this, p97Var);
        } finally {
            p97Var.v();
        }
    }

    @Override
    public final boolean i() {
        return this.h.f.M;
    }

    @Override
    public final boolean j(p97 p97Var, MenuItem menuItem) {
        c57 c57Var = this.e;
        if (c57Var != null) {
            return ((zzf) c57Var.b).x(this, menuItem);
        }
        return false;
    }

    @Override
    public final void m(View view) {
        this.h.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override
    public final void n(p97 p97Var) {
        if (this.e != null) {
            h();
            c9 c9Var = this.h.f.d;
            if (c9Var != null) {
                c9Var.l();
            }
        }
    }

    @Override
    public final void o(int i) {
        p(this.h.a.getResources().getString(i));
    }

    @Override
    public final void p(CharSequence charSequence) {
        this.h.f.setSubtitle(charSequence);
    }

    @Override
    public final void q(int i) {
        r(this.h.a.getResources().getString(i));
    }

    @Override
    public final void r(CharSequence charSequence) {
        this.h.f.setTitle(charSequence);
    }

    @Override
    public final void s(boolean z) {
        this.a = z;
        this.h.f.setTitleOptional(z);
    }
}
