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
public abstract class rq extends yq2 {
    public pq d;
    public final qq e;

    public rq(android.view.ContextThemeWrapper r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq.<init>(android.view.ContextThemeWrapper, int):void");
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        pq pqVar = (pq) c();
        pqVar.l();
        ((ViewGroup) pqVar.N.findViewById(16908290)).addView(view, layoutParams);
        pqVar.h.a(pqVar.f.getCallback());
    }

    public final dq c() {
        pq pqVar = this.d;
        if (pqVar == null) {
            int i = dq.a;
            pq pqVar2 = new pq(this, this);
            this.d = pqVar2;
            return pqVar2;
        }
        return pqVar;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override
    public void dismiss() {
        super.dismiss();
        pq pqVar = (pq) c();
        rq rqVar = pqVar.d;
        if (pqVar.l0) {
            pqVar.f.getDecorView().removeCallbacks(pqVar.n0);
        }
        pqVar.d0 = true;
        if (pqVar.f0 != -100) {
            rq rqVar2 = pqVar.d;
        }
        pq.u0.remove(pqVar.d.getClass().getName());
        lq lqVar = pqVar.j0;
        if (lqVar != null) {
            lqVar.c();
        }
        lq lqVar2 = pqVar.k0;
        if (lqVar2 != null) {
            lqVar2.c();
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return y1i.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override
    public final View findViewById(int i) {
        pq pqVar = (pq) c();
        pqVar.l();
        return pqVar.f.findViewById(i);
    }

    @Override
    public final void invalidateOptionsMenu() {
        pq pqVar = (pq) c();
        if (pqVar.n != null) {
            pqVar.r().getClass();
            pqVar.s(0);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        pq pqVar = (pq) c();
        LayoutInflater from = LayoutInflater.from(pqVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(pqVar);
        } else if (!(from.getFactory2() instanceof pq)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override
    public final void onStop() {
        asf asfVar;
        super.onStop();
        uag r = ((pq) c()).r();
        if (r != null && (asfVar = r.s) != null) {
            asfVar.a();
        }
    }

    @Override
    public final void setContentView(int i) {
        pq pqVar = (pq) c();
        pqVar.l();
        ViewGroup viewGroup = (ViewGroup) pqVar.N.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(pqVar.e).inflate(i, viewGroup);
        pqVar.h.a(pqVar.f.getCallback());
    }

    @Override
    public void setTitle(int i) {
        super.setTitle(i);
        dq c = c();
        String string = getContext().getString(i);
        pq pqVar = (pq) c;
        pqVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = pqVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        uag uagVar = pqVar.n;
        if (uagVar != null) {
            j4f j4fVar = (j4f) uagVar.e;
            if (!j4fVar.g) {
                Toolbar toolbar = j4fVar.a;
                j4fVar.h = string;
                if ((j4fVar.b & 8) != 0) {
                    toolbar.setTitle(string);
                    if (j4fVar.g) {
                        fqf.m(toolbar.getRootView(), string);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = pqVar.O;
        if (textView != null) {
            textView.setText(string);
        }
    }

    @Override
    public final void setContentView(View view) {
        pq pqVar = (pq) c();
        pqVar.l();
        ViewGroup viewGroup = (ViewGroup) pqVar.N.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        pqVar.h.a(pqVar.f.getCallback());
    }

    @Override
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        pq pqVar = (pq) c();
        pqVar.l();
        ViewGroup viewGroup = (ViewGroup) pqVar.N.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        pqVar.h.a(pqVar.f.getCallback());
    }

    @Override
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        pq pqVar = (pq) c();
        pqVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = pqVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        uag uagVar = pqVar.n;
        if (uagVar != null) {
            j4f j4fVar = (j4f) uagVar.e;
            if (j4fVar.g) {
                return;
            }
            Toolbar toolbar = j4fVar.a;
            j4fVar.h = charSequence;
            if ((j4fVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (j4fVar.g) {
                    fqf.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = pqVar.O;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
