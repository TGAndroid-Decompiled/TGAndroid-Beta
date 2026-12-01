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
public abstract class cp extends ur2 {
    public ap d;
    public final bp e;

    public cp(android.view.ContextThemeWrapper r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cp.<init>(android.view.ContextThemeWrapper, int):void");
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ap apVar = (ap) c();
        apVar.k();
        ((ViewGroup) apVar.K.findViewById(16908290)).addView(view, layoutParams);
        apVar.h.a(apVar.f.getCallback());
    }

    public final oo c() {
        ap apVar = this.d;
        if (apVar == null) {
            int i = oo.a;
            ap apVar2 = new ap(this, this);
            this.d = apVar2;
            return apVar2;
        }
        return apVar;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public void dismiss() {
        super.dismiss();
        ap apVar = (ap) c();
        cp cpVar = apVar.d;
        if (apVar.i0) {
            apVar.f.getDecorView().removeCallbacks(apVar.k0);
        }
        apVar.a0 = true;
        if (apVar.c0 != -100) {
            cp cpVar2 = apVar.d;
        }
        ap.r0.remove(apVar.d.getClass().getName());
        wo woVar = apVar.g0;
        if (woVar != null) {
            woVar.c();
        }
        wo woVar2 = apVar.h0;
        if (woVar2 != null) {
            woVar2.c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return twe.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override
    public final View findViewById(int i) {
        ap apVar = (ap) c();
        apVar.k();
        return apVar.f.findViewById(i);
    }

    @Override
    public final void invalidateOptionsMenu() {
        ap apVar = (ap) c();
        if (apVar.n != null) {
            apVar.p().getClass();
            apVar.q(0);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        ap apVar = (ap) c();
        LayoutInflater from = LayoutInflater.from(apVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(apVar);
        } else if (!(from.getFactory2() instanceof ap)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override
    public final void onStop() {
        ioc iocVar;
        super.onStop();
        j7d p = ((ap) c()).p();
        if (p != null && (iocVar = p.s) != null) {
            iocVar.a();
        }
    }

    @Override
    public final void setContentView(int i) {
        ap apVar = (ap) c();
        apVar.k();
        ViewGroup viewGroup = (ViewGroup) apVar.K.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(apVar.e).inflate(i, viewGroup);
        apVar.h.a(apVar.f.getCallback());
    }

    @Override
    public void setTitle(int i) {
        super.setTitle(i);
        oo c = c();
        String string = getContext().getString(i);
        ap apVar = (ap) c;
        apVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = apVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        j7d j7dVar = apVar.n;
        if (j7dVar != null) {
            q2c q2cVar = (q2c) j7dVar.e;
            if (!q2cVar.g) {
                Toolbar toolbar = q2cVar.a;
                q2cVar.h = string;
                if ((q2cVar.b & 8) != 0) {
                    toolbar.setTitle(string);
                    if (q2cVar.g) {
                        pmc.m(toolbar.getRootView(), string);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = apVar.L;
        if (textView != null) {
            textView.setText(string);
        }
    }

    @Override
    public final void setContentView(View view) {
        ap apVar = (ap) c();
        apVar.k();
        ViewGroup viewGroup = (ViewGroup) apVar.K.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        apVar.h.a(apVar.f.getCallback());
    }

    @Override
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ap apVar = (ap) c();
        apVar.k();
        ViewGroup viewGroup = (ViewGroup) apVar.K.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        apVar.h.a(apVar.f.getCallback());
    }

    @Override
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        ap apVar = (ap) c();
        apVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = apVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        j7d j7dVar = apVar.n;
        if (j7dVar != null) {
            q2c q2cVar = (q2c) j7dVar.e;
            if (q2cVar.g) {
                return;
            }
            Toolbar toolbar = q2cVar.a;
            q2cVar.h = charSequence;
            if ((q2cVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (q2cVar.g) {
                    pmc.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = apVar.L;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
