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
public abstract class er extends iv2 {
    public cr d;
    public final dr e;

    public er(android.view.ContextThemeWrapper r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er.<init>(android.view.ContextThemeWrapper, int):void");
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        cr crVar = (cr) c();
        crVar.k();
        ((ViewGroup) crVar.N.findViewById(16908290)).addView(view, layoutParams);
        crVar.h.a(crVar.f.getCallback());
    }

    public final qq c() {
        cr crVar = this.d;
        if (crVar == null) {
            int i = qq.a;
            cr crVar2 = new cr(this, this);
            this.d = crVar2;
            return crVar2;
        }
        return crVar;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public void dismiss() {
        super.dismiss();
        cr crVar = (cr) c();
        er erVar = crVar.d;
        if (crVar.l0) {
            crVar.f.getDecorView().removeCallbacks(crVar.n0);
        }
        crVar.d0 = true;
        if (crVar.f0 != -100) {
            er erVar2 = crVar.d;
        }
        cr.u0.remove(crVar.d.getClass().getName());
        yq yqVar = crVar.j0;
        if (yqVar != null) {
            yqVar.c();
        }
        yq yqVar2 = crVar.k0;
        if (yqVar2 != null) {
            yqVar2.c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return wef.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override
    public final View findViewById(int i) {
        cr crVar = (cr) c();
        crVar.k();
        return crVar.f.findViewById(i);
    }

    @Override
    public final void invalidateOptionsMenu() {
        cr crVar = (cr) c();
        if (crVar.n != null) {
            crVar.q().getClass();
            crVar.r(0);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        cr crVar = (cr) c();
        LayoutInflater from = LayoutInflater.from(crVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(crVar);
        } else if (!(from.getFactory2() instanceof cr)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override
    public final void onStop() {
        u4d u4dVar;
        super.onStop();
        lod q = ((cr) c()).q();
        if (q != null && (u4dVar = q.s) != null) {
            u4dVar.a();
        }
    }

    @Override
    public final void setContentView(int i) {
        cr crVar = (cr) c();
        crVar.k();
        ViewGroup viewGroup = (ViewGroup) crVar.N.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(crVar.e).inflate(i, viewGroup);
        crVar.h.a(crVar.f.getCallback());
    }

    @Override
    public void setTitle(int i) {
        super.setTitle(i);
        qq c = c();
        String string = getContext().getString(i);
        cr crVar = (cr) c;
        crVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = crVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        lod lodVar = crVar.n;
        if (lodVar != null) {
            zgc zgcVar = (zgc) lodVar.e;
            if (!zgcVar.g) {
                Toolbar toolbar = zgcVar.a;
                zgcVar.h = string;
                if ((zgcVar.b & 8) != 0) {
                    toolbar.setTitle(string);
                    if (zgcVar.g) {
                        b3d.m(toolbar.getRootView(), string);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = crVar.O;
        if (textView != null) {
            textView.setText(string);
        }
    }

    @Override
    public final void setContentView(View view) {
        cr crVar = (cr) c();
        crVar.k();
        ViewGroup viewGroup = (ViewGroup) crVar.N.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        crVar.h.a(crVar.f.getCallback());
    }

    @Override
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        cr crVar = (cr) c();
        crVar.k();
        ViewGroup viewGroup = (ViewGroup) crVar.N.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        crVar.h.a(crVar.f.getCallback());
    }

    @Override
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        cr crVar = (cr) c();
        crVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = crVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        lod lodVar = crVar.n;
        if (lodVar != null) {
            zgc zgcVar = (zgc) lodVar.e;
            if (zgcVar.g) {
                return;
            }
            Toolbar toolbar = zgcVar.a;
            zgcVar.h = charSequence;
            if ((zgcVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (zgcVar.g) {
                    b3d.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = crVar.O;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
