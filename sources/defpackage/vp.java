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
public abstract class vp extends ms2 {
    public tp d;
    public final up e;

    public vp(android.view.ContextThemeWrapper r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp.<init>(android.view.ContextThemeWrapper, int):void");
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        tp tpVar = (tp) c();
        tpVar.k();
        ((ViewGroup) tpVar.K.findViewById(16908290)).addView(view, layoutParams);
        tpVar.h.a(tpVar.f.getCallback());
    }

    public final hp c() {
        tp tpVar = this.d;
        if (tpVar == null) {
            int i = hp.a;
            tp tpVar2 = new tp(this, this);
            this.d = tpVar2;
            return tpVar2;
        }
        return tpVar;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public void dismiss() {
        super.dismiss();
        tp tpVar = (tp) c();
        vp vpVar = tpVar.d;
        if (tpVar.i0) {
            tpVar.f.getDecorView().removeCallbacks(tpVar.k0);
        }
        tpVar.a0 = true;
        if (tpVar.c0 != -100) {
            vp vpVar2 = tpVar.d;
        }
        tp.r0.remove(tpVar.d.getClass().getName());
        pp ppVar = tpVar.g0;
        if (ppVar != null) {
            ppVar.c();
        }
        pp ppVar2 = tpVar.h0;
        if (ppVar2 != null) {
            ppVar2.c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return lze.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override
    public final View findViewById(int i) {
        tp tpVar = (tp) c();
        tpVar.k();
        return tpVar.f.findViewById(i);
    }

    @Override
    public final void invalidateOptionsMenu() {
        tp tpVar = (tp) c();
        if (tpVar.n != null) {
            tpVar.p().getClass();
            tpVar.q(0);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        tp tpVar = (tp) c();
        LayoutInflater from = LayoutInflater.from(tpVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(tpVar);
        } else if (!(from.getFactory2() instanceof tp)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override
    public final void onStop() {
        zqc zqcVar;
        super.onStop();
        dad p = ((tp) c()).p();
        if (p != null && (zqcVar = p.s) != null) {
            zqcVar.a();
        }
    }

    @Override
    public final void setContentView(int i) {
        tp tpVar = (tp) c();
        tpVar.k();
        ViewGroup viewGroup = (ViewGroup) tpVar.K.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(tpVar.e).inflate(i, viewGroup);
        tpVar.h.a(tpVar.f.getCallback());
    }

    @Override
    public void setTitle(int i) {
        super.setTitle(i);
        hp c = c();
        String string = getContext().getString(i);
        tp tpVar = (tp) c;
        tpVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = tpVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        dad dadVar = tpVar.n;
        if (dadVar != null) {
            e5c e5cVar = (e5c) dadVar.e;
            if (!e5cVar.g) {
                Toolbar toolbar = e5cVar.a;
                e5cVar.h = string;
                if ((e5cVar.b & 8) != 0) {
                    toolbar.setTitle(string);
                    if (e5cVar.g) {
                        gpc.m(toolbar.getRootView(), string);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = tpVar.L;
        if (textView != null) {
            textView.setText(string);
        }
    }

    @Override
    public final void setContentView(View view) {
        tp tpVar = (tp) c();
        tpVar.k();
        ViewGroup viewGroup = (ViewGroup) tpVar.K.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        tpVar.h.a(tpVar.f.getCallback());
    }

    @Override
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        tp tpVar = (tp) c();
        tpVar.k();
        ViewGroup viewGroup = (ViewGroup) tpVar.K.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        tpVar.h.a(tpVar.f.getCallback());
    }

    @Override
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        tp tpVar = (tp) c();
        tpVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = tpVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        dad dadVar = tpVar.n;
        if (dadVar != null) {
            e5c e5cVar = (e5c) dadVar.e;
            if (e5cVar.g) {
                return;
            }
            Toolbar toolbar = e5cVar.a;
            e5cVar.h = charSequence;
            if ((e5cVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (e5cVar.g) {
                    gpc.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = tpVar.L;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
