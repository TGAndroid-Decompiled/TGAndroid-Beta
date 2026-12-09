package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class vad extends h9 implements w77 {
    public final Context c;
    public final y77 d;
    public jj2 e;
    public WeakReference f;
    public final wad h;

    public vad(wad wadVar, Context context, jj2 jj2Var) {
        this.h = wadVar;
        this.c = context;
        this.e = jj2Var;
        y77 y77Var = new y77(context);
        y77Var.l = true;
        this.d = y77Var;
        y77Var.e = this;
    }

    @Override
    public final boolean A(y77 y77Var, MenuItem menuItem) {
        jj2 jj2Var = this.e;
        if (jj2Var != null) {
            return ((t7d) jj2Var.b).n(this, menuItem);
        }
        return false;
    }

    @Override
    public final void R1(y77 y77Var) {
        if (this.e != null) {
            h();
            d9 d9Var = this.h.f.d;
            if (d9Var != null) {
                d9Var.l();
            }
        }
    }

    @Override
    public final void b() {
        wad wadVar = this.h;
        if (wadVar.i != this) {
            return;
        }
        if (wadVar.p) {
            wadVar.j = this;
            wadVar.k = this.e;
        } else {
            this.e.w(this);
        }
        this.e = null;
        wadVar.a(false);
        ActionBarContextView actionBarContextView = wadVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        wadVar.c.setHideOnContentScrollEnabled(wadVar.t);
        wadVar.i = null;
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
    public final y77 d() {
        return this.d;
    }

    @Override
    public final gob e() {
        return new gob(this.c);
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
        y77 y77Var = this.d;
        y77Var.w();
        try {
            this.e.A(this, y77Var);
        } finally {
            y77Var.v();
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
