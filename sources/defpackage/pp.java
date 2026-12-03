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
public abstract class pp extends hs2 {
    public np d;
    public final op e;

    public pp(android.view.ContextThemeWrapper r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp.<init>(android.view.ContextThemeWrapper, int):void");
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        np npVar = (np) c();
        npVar.k();
        ((ViewGroup) npVar.K.findViewById(16908290)).addView(view, layoutParams);
        npVar.h.a(npVar.f.getCallback());
    }

    public final bp c() {
        np npVar = this.d;
        if (npVar == null) {
            int i = bp.a;
            np npVar2 = new np(this, this);
            this.d = npVar2;
            return npVar2;
        }
        return npVar;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public void dismiss() {
        super.dismiss();
        np npVar = (np) c();
        pp ppVar = npVar.d;
        if (npVar.i0) {
            npVar.f.getDecorView().removeCallbacks(npVar.k0);
        }
        npVar.a0 = true;
        if (npVar.c0 != -100) {
            pp ppVar2 = npVar.d;
        }
        np.r0.remove(npVar.d.getClass().getName());
        jp jpVar = npVar.g0;
        if (jpVar != null) {
            jpVar.c();
        }
        jp jpVar2 = npVar.h0;
        if (jpVar2 != null) {
            jpVar2.c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return qxe.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override
    public final View findViewById(int i) {
        np npVar = (np) c();
        npVar.k();
        return npVar.f.findViewById(i);
    }

    @Override
    public final void invalidateOptionsMenu() {
        np npVar = (np) c();
        if (npVar.n != null) {
            npVar.p().getClass();
            npVar.q(0);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        np npVar = (np) c();
        LayoutInflater from = LayoutInflater.from(npVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(npVar);
        } else if (!(from.getFactory2() instanceof np)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override
    public final void onStop() {
        cpc cpcVar;
        super.onStop();
        h8d p = ((np) c()).p();
        if (p != null && (cpcVar = p.s) != null) {
            cpcVar.a();
        }
    }

    @Override
    public final void setContentView(int i) {
        np npVar = (np) c();
        npVar.k();
        ViewGroup viewGroup = (ViewGroup) npVar.K.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(npVar.e).inflate(i, viewGroup);
        npVar.h.a(npVar.f.getCallback());
    }

    @Override
    public void setTitle(int i) {
        super.setTitle(i);
        bp c = c();
        String string = getContext().getString(i);
        np npVar = (np) c;
        npVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = npVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        h8d h8dVar = npVar.n;
        if (h8dVar != null) {
            i3c i3cVar = (i3c) h8dVar.e;
            if (!i3cVar.g) {
                Toolbar toolbar = i3cVar.a;
                i3cVar.h = string;
                if ((i3cVar.b & 8) != 0) {
                    toolbar.setTitle(string);
                    if (i3cVar.g) {
                        jnc.m(toolbar.getRootView(), string);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = npVar.L;
        if (textView != null) {
            textView.setText(string);
        }
    }

    @Override
    public final void setContentView(View view) {
        np npVar = (np) c();
        npVar.k();
        ViewGroup viewGroup = (ViewGroup) npVar.K.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        npVar.h.a(npVar.f.getCallback());
    }

    @Override
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        np npVar = (np) c();
        npVar.k();
        ViewGroup viewGroup = (ViewGroup) npVar.K.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        npVar.h.a(npVar.f.getCallback());
    }

    @Override
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        np npVar = (np) c();
        npVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = npVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        h8d h8dVar = npVar.n;
        if (h8dVar != null) {
            i3c i3cVar = (i3c) h8dVar.e;
            if (i3cVar.g) {
                return;
            }
            Toolbar toolbar = i3cVar.a;
            i3cVar.h = charSequence;
            if ((i3cVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (i3cVar.g) {
                    jnc.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = npVar.L;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
