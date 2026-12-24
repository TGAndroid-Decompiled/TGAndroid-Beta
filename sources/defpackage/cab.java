package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class cab extends i9 implements of7 {
    public Context c;
    public ActionBarContextView d;
    public ab7 e;
    public WeakReference f;
    public boolean h;
    public qf7 n;

    @Override
    public final void P1(qf7 qf7Var) {
        h();
        e9 e9Var = this.d.d;
        if (e9Var != null) {
            e9Var.l();
        }
    }

    @Override
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.u(this);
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
    public final qf7 d() {
        return this.n;
    }

    @Override
    public final c0c e() {
        return new c0c(this.d.getContext());
    }

    @Override
    public final CharSequence f() {
        return this.d.getSubtitle();
    }

    @Override
    public final CharSequence g() {
        return this.d.getTitle();
    }

    @Override
    public final void h() {
        this.e.E(this, this.n);
    }

    @Override
    public final boolean i() {
        return this.d.M;
    }

    @Override
    public final void l(View view) {
        WeakReference weakReference;
        this.d.setCustomView(view);
        if (view != null) {
            weakReference = new WeakReference(view);
        } else {
            weakReference = null;
        }
        this.f = weakReference;
    }

    @Override
    public final boolean m(qf7 qf7Var, MenuItem menuItem) {
        return ((qra) this.e.b).Q(this, menuItem);
    }

    @Override
    public final void n(int i) {
        o(this.c.getString(i));
    }

    @Override
    public final void o(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override
    public final void p(int i) {
        q(this.c.getString(i));
    }

    @Override
    public final void q(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override
    public final void r(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }
}
