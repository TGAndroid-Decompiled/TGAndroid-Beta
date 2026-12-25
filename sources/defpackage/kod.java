package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class kod extends i9 implements ze7 {
    public final Context c;
    public final bf7 d;
    public la7 e;
    public WeakReference f;
    public final lod h;

    public kod(lod lodVar, Context context, la7 la7Var) {
        this.h = lodVar;
        this.c = context;
        this.e = la7Var;
        bf7 bf7Var = new bf7(context);
        bf7Var.l = true;
        this.d = bf7Var;
        bf7Var.e = this;
    }

    @Override
    public final void P1(bf7 bf7Var) {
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
        lod lodVar = this.h;
        if (lodVar.i != this) {
            return;
        }
        if (lodVar.p) {
            lodVar.j = this;
            lodVar.k = this.e;
        } else {
            this.e.u(this);
        }
        this.e = null;
        lodVar.a(false);
        ActionBarContextView actionBarContextView = lodVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        lodVar.c.setHideOnContentScrollEnabled(lodVar.t);
        lodVar.i = null;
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
    public final bf7 d() {
        return this.d;
    }

    @Override
    public final vyb e() {
        return new vyb(this.c);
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
        bf7 bf7Var = this.d;
        bf7Var.w();
        try {
            this.e.E(this, bf7Var);
        } finally {
            bf7Var.v();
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
    public final boolean m(bf7 bf7Var, MenuItem menuItem) {
        la7 la7Var = this.e;
        if (la7Var != null) {
            return ((qqa) la7Var.b).Q(this, menuItem);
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
