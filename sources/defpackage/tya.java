package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class tya extends g9 implements h87 {
    public Context c;
    public ActionBarContextView d;
    public v37 e;
    public WeakReference f;
    public boolean h;
    public j87 n;

    @Override
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.y(this);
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
        return this.n;
    }

    @Override
    public final xnb e() {
        return new xnb(this.d.getContext());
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
    public final boolean j(j87 j87Var, MenuItem menuItem) {
        return ((ewf) this.e.b).x(this, menuItem);
    }

    @Override
    public final void m(View view) {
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
    public final void n(j87 j87Var) {
        h();
        c9 c9Var = this.d.d;
        if (c9Var != null) {
            c9Var.l();
        }
    }

    @Override
    public final void o(int i) {
        p(this.c.getString(i));
    }

    @Override
    public final void p(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override
    public final void q(int i) {
        r(this.c.getString(i));
    }

    @Override
    public final void r(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override
    public final void s(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }
}
