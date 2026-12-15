package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class l0b extends i9 implements j87 {
    public Context c;
    public ActionBarContextView d;
    public vj2 e;
    public WeakReference f;
    public boolean h;
    public l87 n;

    @Override
    public final boolean C(l87 l87Var, MenuItem menuItem) {
        return ((q9d) this.e.b).n(this, menuItem);
    }

    @Override
    public final void R1(l87 l87Var) {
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
        this.e.A(this);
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
    public final l87 d() {
        return this.n;
    }

    @Override
    public final ypb e() {
        return new ypb(this.d.getContext());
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
        this.e.I(this, this.n);
    }

    @Override
    public final boolean i() {
        return this.d.J;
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
    public final void m(int i) {
        n(this.c.getString(i));
    }

    @Override
    public final void n(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override
    public final void o(int i) {
        p(this.c.getString(i));
    }

    @Override
    public final void p(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override
    public final void q(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }
}
