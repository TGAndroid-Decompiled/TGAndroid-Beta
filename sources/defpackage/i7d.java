package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class i7d extends f9 implements h57 {
    public final Context c;
    public final j57 d;
    public ni2 e;
    public WeakReference f;
    public final j7d h;

    public i7d(j7d j7dVar, Context context, ni2 ni2Var) {
        this.h = j7dVar;
        this.c = context;
        this.e = ni2Var;
        j57 j57Var = new j57(context);
        j57Var.l = true;
        this.d = j57Var;
        j57Var.e = this;
    }

    @Override
    public final boolean B(j57 j57Var, MenuItem menuItem) {
        ni2 ni2Var = this.e;
        if (ni2Var != null) {
            return ((sda) ni2Var.b).z(this, menuItem);
        }
        return false;
    }

    @Override
    public final void T1(j57 j57Var) {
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
        j7d j7dVar = this.h;
        if (j7dVar.i != this) {
            return;
        }
        if (j7dVar.p) {
            j7dVar.j = this;
            j7dVar.k = this.e;
        } else {
            this.e.A(this);
        }
        this.e = null;
        j7dVar.a(false);
        ActionBarContextView actionBarContextView = j7dVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        j7dVar.c.setHideOnContentScrollEnabled(j7dVar.t);
        j7dVar.i = null;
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
    public final j57 d() {
        return this.d;
    }

    @Override
    public final wkb e() {
        return new wkb(this.c);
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
        j57 j57Var = this.d;
        j57Var.w();
        try {
            this.e.I(this, j57Var);
        } finally {
            j57Var.v();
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
