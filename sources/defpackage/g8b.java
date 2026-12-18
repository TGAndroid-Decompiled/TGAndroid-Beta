package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class g8b extends i9 implements be7 {
    public Context c;
    public ActionBarContextView d;
    public yk2 e;
    public WeakReference f;
    public boolean h;
    public de7 n;

    @Override
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.N(this);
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
    public final void c1(de7 de7Var) {
        h();
        e9 e9Var = this.d.d;
        if (e9Var != null) {
            e9Var.l();
        }
    }

    @Override
    public final de7 d() {
        return this.n;
    }

    @Override
    public final zxb e() {
        return new zxb(this.d.getContext());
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
        this.e.W(this, this.n);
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

    @Override
    public final boolean x(de7 de7Var, MenuItem menuItem) {
        return ((zpa) this.e.b).Q(this, menuItem);
    }
}
