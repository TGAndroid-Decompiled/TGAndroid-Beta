package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class egd extends i9 implements n97 {
    public final Context c;
    public final p97 d;
    public vj2 e;
    public WeakReference f;
    public final fgd h;

    public egd(fgd fgdVar, Context context, vj2 vj2Var) {
        this.h = fgdVar;
        this.c = context;
        this.e = vj2Var;
        p97 p97Var = new p97(context);
        p97Var.l = true;
        this.d = p97Var;
        p97Var.e = this;
    }

    @Override
    public final boolean D(p97 p97Var, MenuItem menuItem) {
        vj2 vj2Var = this.e;
        if (vj2Var != null) {
            return ((xcd) vj2Var.b).j(this, menuItem);
        }
        return false;
    }

    @Override
    public final void b() {
        fgd fgdVar = this.h;
        if (fgdVar.i != this) {
            return;
        }
        if (fgdVar.p) {
            fgdVar.j = this;
            fgdVar.k = this.e;
        } else {
            this.e.P(this);
        }
        this.e = null;
        fgdVar.a(false);
        ActionBarContextView actionBarContextView = fgdVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        fgdVar.c.setHideOnContentScrollEnabled(fgdVar.t);
        fgdVar.i = null;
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
    public final void d2(p97 p97Var) {
        if (this.e != null) {
            h();
            e9 e9Var = this.h.f.d;
            if (e9Var != null) {
                e9Var.l();
            }
        }
    }

    @Override
    public final gsb e() {
        return new gsb(this.c);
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
            this.e.T(this, p97Var);
        } finally {
            p97Var.v();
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
