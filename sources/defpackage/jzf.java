package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class jzf extends g9 implements h87 {
    public final Context c;
    public final j87 d;
    public v37 e;
    public WeakReference f;
    public final kzf h;

    public jzf(kzf kzfVar, Context context, v37 v37Var) {
        this.h = kzfVar;
        this.c = context;
        this.e = v37Var;
        j87 j87Var = new j87(context);
        j87Var.l = true;
        this.d = j87Var;
        j87Var.e = this;
    }

    @Override
    public final void b() {
        kzf kzfVar = this.h;
        if (kzfVar.i != this) {
            return;
        }
        if (kzfVar.p) {
            kzfVar.j = this;
            kzfVar.k = this.e;
        } else {
            this.e.y(this);
        }
        this.e = null;
        kzfVar.a(false);
        ActionBarContextView actionBarContextView = kzfVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        kzfVar.c.setHideOnContentScrollEnabled(kzfVar.t);
        kzfVar.i = null;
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
    public final j87 d() {
        return this.d;
    }

    @Override
    public final xnb e() {
        return new xnb(this.c);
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
        j87 j87Var = this.d;
        j87Var.w();
        try {
            this.e.E(this, j87Var);
        } finally {
            j87Var.v();
        }
    }

    @Override
    public final boolean i() {
        return this.h.f.M;
    }

    @Override
    public final boolean j(j87 j87Var, MenuItem menuItem) {
        v37 v37Var = this.e;
        if (v37Var != null) {
            return ((ewf) v37Var.b).x(this, menuItem);
        }
        return false;
    }

    @Override
    public final void m(View view) {
        this.h.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override
    public final void n(j87 j87Var) {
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
