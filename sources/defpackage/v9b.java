package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class v9b extends i9 implements ff7 {
    public Context c;
    public ActionBarContextView d;
    public sa7 e;
    public WeakReference f;
    public boolean h;
    public hf7 n;

    @Override
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.t(this);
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
    public final hf7 d() {
        return this.n;
    }

    @Override
    public final vzb e() {
        return new vzb(this.d.getContext());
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
        this.e.A(this, this.n);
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
    public final boolean s(hf7 hf7Var, MenuItem menuItem) {
        return ((t5f) this.e.b).D(this, menuItem);
    }

    @Override
    public final void u0(hf7 hf7Var) {
        h();
        e9 e9Var = this.d.d;
        if (e9Var != null) {
            e9Var.l();
        }
    }
}
