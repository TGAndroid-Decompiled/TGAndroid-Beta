package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class d9b extends i9 implements ze7 {
    public Context c;
    public ActionBarContextView d;
    public la7 e;
    public WeakReference f;
    public boolean h;
    public bf7 n;

    @Override
    public final void P1(bf7 bf7Var) {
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
    public final bf7 d() {
        return this.n;
    }

    @Override
    public final vyb e() {
        return new vyb(this.d.getContext());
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
    public final boolean m(bf7 bf7Var, MenuItem menuItem) {
        return ((qqa) this.e.b).Q(this, menuItem);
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
