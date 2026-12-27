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
public abstract class cr extends cv2 {
    public ar d;
    public final br e;

    public cr(android.view.ContextThemeWrapper r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.<init>(android.view.ContextThemeWrapper, int):void");
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ar arVar = (ar) c();
        arVar.k();
        ((ViewGroup) arVar.N.findViewById(16908290)).addView(view, layoutParams);
        arVar.h.a(arVar.f.getCallback());
    }

    public final oq c() {
        ar arVar = this.d;
        if (arVar == null) {
            int i = oq.a;
            ar arVar2 = new ar(this, this);
            this.d = arVar2;
            return arVar2;
        }
        return arVar;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public void dismiss() {
        super.dismiss();
        ar arVar = (ar) c();
        cr crVar = arVar.d;
        if (arVar.l0) {
            arVar.f.getDecorView().removeCallbacks(arVar.n0);
        }
        arVar.d0 = true;
        if (arVar.f0 != -100) {
            cr crVar2 = arVar.d;
        }
        ar.u0.remove(arVar.d.getClass().getName());
        wq wqVar = arVar.j0;
        if (wqVar != null) {
            wqVar.c();
        }
        wq wqVar2 = arVar.k0;
        if (wqVar2 != null) {
            wqVar2.c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return lzg.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override
    public final View findViewById(int i) {
        ar arVar = (ar) c();
        arVar.k();
        return arVar.f.findViewById(i);
    }

    @Override
    public final void invalidateOptionsMenu() {
        ar arVar = (ar) c();
        if (arVar.n != null) {
            arVar.p().getClass();
            arVar.q(0);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        ar arVar = (ar) c();
        LayoutInflater from = LayoutInflater.from(arVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(arVar);
        } else if (!(from.getFactory2() instanceof ar)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override
    public final void onStop() {
        lpe lpeVar;
        super.onStop();
        a9f p = ((ar) c()).p();
        if (p != null && (lpeVar = p.s) != null) {
            lpeVar.a();
        }
    }

    @Override
    public final void setContentView(int i) {
        ar arVar = (ar) c();
        arVar.k();
        ViewGroup viewGroup = (ViewGroup) arVar.N.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(arVar.e).inflate(i, viewGroup);
        arVar.h.a(arVar.f.getCallback());
    }

    @Override
    public void setTitle(int i) {
        super.setTitle(i);
        oq c = c();
        String string = getContext().getString(i);
        ar arVar = (ar) c;
        arVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = arVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        a9f a9fVar = arVar.n;
        if (a9fVar != null) {
            m1e m1eVar = (m1e) a9fVar.e;
            if (!m1eVar.g) {
                Toolbar toolbar = m1eVar.a;
                m1eVar.h = string;
                if ((m1eVar.b & 8) != 0) {
                    toolbar.setTitle(string);
                    if (m1eVar.g) {
                        sne.m(toolbar.getRootView(), string);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = arVar.O;
        if (textView != null) {
            textView.setText(string);
        }
    }

    @Override
    public final void setContentView(View view) {
        ar arVar = (ar) c();
        arVar.k();
        ViewGroup viewGroup = (ViewGroup) arVar.N.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        arVar.h.a(arVar.f.getCallback());
    }

    @Override
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ar arVar = (ar) c();
        arVar.k();
        ViewGroup viewGroup = (ViewGroup) arVar.N.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        arVar.h.a(arVar.f.getCallback());
    }

    @Override
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        ar arVar = (ar) c();
        arVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = arVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        a9f a9fVar = arVar.n;
        if (a9fVar != null) {
            m1e m1eVar = (m1e) a9fVar.e;
            if (m1eVar.g) {
                return;
            }
            Toolbar toolbar = m1eVar.a;
            m1eVar.h = charSequence;
            if ((m1eVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (m1eVar.g) {
                    sne.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = arVar.O;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
