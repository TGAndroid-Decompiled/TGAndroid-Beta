package defpackage;

import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
public abstract class pq extends os2 {
    public nq d;
    public final oq e;

    public pq(android.view.ContextThemeWrapper r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq.<init>(android.view.ContextThemeWrapper, int):void");
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        nq nqVar = (nq) c();
        nqVar.l();
        ((ViewGroup) nqVar.N.findViewById(16908290)).addView(view, layoutParams);
        nqVar.h.a(nqVar.f.getCallback());
    }

    public final bq c() {
        nq nqVar = this.d;
        if (nqVar == null) {
            int i = bq.a;
            nq nqVar2 = new nq(this, this);
            this.d = nqVar2;
            return nqVar2;
        }
        return nqVar;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public void dismiss() {
        super.dismiss();
        nq nqVar = (nq) c();
        pq pqVar = nqVar.d;
        if (nqVar.l0) {
            nqVar.f.getDecorView().removeCallbacks(nqVar.n0);
        }
        nqVar.d0 = true;
        if (nqVar.f0 != -100) {
            pq pqVar2 = nqVar.d;
        }
        nq.u0.remove(nqVar.d.getClass().getName());
        jq jqVar = nqVar.j0;
        if (jqVar != null) {
            jqVar.c();
        }
        jq jqVar2 = nqVar.k0;
        if (jqVar2 != null) {
            jqVar2.c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return uth.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override
    public final View findViewById(int i) {
        nq nqVar = (nq) c();
        nqVar.l();
        return nqVar.f.findViewById(i);
    }

    @Override
    public final void invalidateOptionsMenu() {
        nq nqVar = (nq) c();
        if (nqVar.n != null) {
            nqVar.r().getClass();
            nqVar.s(0);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        nq nqVar = (nq) c();
        LayoutInflater from = LayoutInflater.from(nqVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(nqVar);
        } else if (!(from.getFactory2() instanceof nq)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override
    public final void onStop() {
        wjf wjfVar;
        super.onStop();
        e3g r = ((nq) c()).r();
        if (r != null && (wjfVar = r.s) != null) {
            wjfVar.a();
        }
    }

    @Override
    public final void setContentView(int i) {
        nq nqVar = (nq) c();
        nqVar.l();
        ViewGroup viewGroup = (ViewGroup) nqVar.N.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(nqVar.e).inflate(i, viewGroup);
        nqVar.h.a(nqVar.f.getCallback());
    }

    @Override
    public void setTitle(int i) {
        super.setTitle(i);
        bq c = c();
        String string = getContext().getString(i);
        nq nqVar = (nq) c;
        nqVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = nqVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        e3g e3gVar = nqVar.n;
        if (e3gVar != null) {
            nve nveVar = (nve) e3gVar.e;
            if (!nveVar.g) {
                Toolbar toolbar = nveVar.a;
                nveVar.h = string;
                if ((nveVar.b & 8) != 0) {
                    toolbar.setTitle(string);
                    if (nveVar.g) {
                        cif.m(toolbar.getRootView(), string);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = nqVar.O;
        if (textView != null) {
            textView.setText(string);
        }
    }

    @Override
    public final void setContentView(View view) {
        nq nqVar = (nq) c();
        nqVar.l();
        ViewGroup viewGroup = (ViewGroup) nqVar.N.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        nqVar.h.a(nqVar.f.getCallback());
    }

    @Override
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        nq nqVar = (nq) c();
        nqVar.l();
        ViewGroup viewGroup = (ViewGroup) nqVar.N.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        nqVar.h.a(nqVar.f.getCallback());
    }

    @Override
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        nq nqVar = (nq) c();
        nqVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = nqVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        e3g e3gVar = nqVar.n;
        if (e3gVar != null) {
            nve nveVar = (nve) e3gVar.e;
            if (nveVar.g) {
                return;
            }
            Toolbar toolbar = nveVar.a;
            nveVar.h = charSequence;
            if ((nveVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (nveVar.g) {
                    cif.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = nqVar.O;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
