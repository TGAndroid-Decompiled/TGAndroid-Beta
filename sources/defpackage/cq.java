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
public abstract class cq extends rs2 {
    public aq d;
    public final bq e;

    public cq(android.view.ContextThemeWrapper r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq.<init>(android.view.ContextThemeWrapper, int):void");
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        aq aqVar = (aq) c();
        aqVar.k();
        ((ViewGroup) aqVar.K.findViewById(16908290)).addView(view, layoutParams);
        aqVar.h.a(aqVar.f.getCallback());
    }

    public final op c() {
        aq aqVar = this.d;
        if (aqVar == null) {
            int i = op.a;
            aq aqVar2 = new aq(this, this);
            this.d = aqVar2;
            return aqVar2;
        }
        return aqVar;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public void dismiss() {
        super.dismiss();
        aq aqVar = (aq) c();
        cq cqVar = aqVar.d;
        if (aqVar.i0) {
            aqVar.f.getDecorView().removeCallbacks(aqVar.k0);
        }
        aqVar.a0 = true;
        if (aqVar.c0 != -100) {
            cq cqVar2 = aqVar.d;
        }
        aq.r0.remove(aqVar.d.getClass().getName());
        wp wpVar = aqVar.g0;
        if (wpVar != null) {
            wpVar.c();
        }
        wp wpVar2 = aqVar.h0;
        if (wpVar2 != null) {
            wpVar2.c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return j0f.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override
    public final View findViewById(int i) {
        aq aqVar = (aq) c();
        aqVar.k();
        return aqVar.f.findViewById(i);
    }

    @Override
    public final void invalidateOptionsMenu() {
        aq aqVar = (aq) c();
        if (aqVar.n != null) {
            aqVar.p().getClass();
            aqVar.q(0);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        aq aqVar = (aq) c();
        LayoutInflater from = LayoutInflater.from(aqVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(aqVar);
        } else if (!(from.getFactory2() instanceof aq)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override
    public final void onStop() {
        src srcVar;
        super.onStop();
        wad p = ((aq) c()).p();
        if (p != null && (srcVar = p.s) != null) {
            srcVar.a();
        }
    }

    @Override
    public final void setContentView(int i) {
        aq aqVar = (aq) c();
        aqVar.k();
        ViewGroup viewGroup = (ViewGroup) aqVar.K.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(aqVar.e).inflate(i, viewGroup);
        aqVar.h.a(aqVar.f.getCallback());
    }

    @Override
    public void setTitle(int i) {
        super.setTitle(i);
        op c = c();
        String string = getContext().getString(i);
        aq aqVar = (aq) c;
        aqVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = aqVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        wad wadVar = aqVar.n;
        if (wadVar != null) {
            y5c y5cVar = (y5c) wadVar.e;
            if (!y5cVar.g) {
                Toolbar toolbar = y5cVar.a;
                y5cVar.h = string;
                if ((y5cVar.b & 8) != 0) {
                    toolbar.setTitle(string);
                    if (y5cVar.g) {
                        aqc.m(toolbar.getRootView(), string);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = aqVar.L;
        if (textView != null) {
            textView.setText(string);
        }
    }

    @Override
    public final void setContentView(View view) {
        aq aqVar = (aq) c();
        aqVar.k();
        ViewGroup viewGroup = (ViewGroup) aqVar.K.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        aqVar.h.a(aqVar.f.getCallback());
    }

    @Override
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        aq aqVar = (aq) c();
        aqVar.k();
        ViewGroup viewGroup = (ViewGroup) aqVar.K.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        aqVar.h.a(aqVar.f.getCallback());
    }

    @Override
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        aq aqVar = (aq) c();
        aqVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = aqVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        wad wadVar = aqVar.n;
        if (wadVar != null) {
            y5c y5cVar = (y5c) wadVar.e;
            if (y5cVar.g) {
                return;
            }
            Toolbar toolbar = y5cVar.a;
            y5cVar.h = charSequence;
            if ((y5cVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (y5cVar.g) {
                    aqc.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = aqVar.L;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
