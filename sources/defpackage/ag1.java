package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class ag1 extends e {
    public zf1 a;
    public qx3 b;
    public jva c;
    public m8a d;
    public ule e;
    public int f;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.U6));
        hashSet.add(Integer.valueOf(yle.X5));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.B6));
    }

    @Override
    public final View createView(Context context) {
        zf1 zf1Var;
        ule uleVar = this.e;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(fj6.M0(2131751187, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 19));
        this.c = this.simpleActionBar.D(1, fj6.M0(2131751277, null), null, null);
        k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(t9f.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = t9f.h(this.currentAccount).f();
        }
        k2d k2dVar = b2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 12);
        t1Var.setOrientation(1);
        m8a m8aVar = new m8a(context, t1Var, uleVar, false);
        this.d = m8aVar;
        m8aVar.setFillViewport(true);
        this.d.setVerticalScrollBarEnabled(false);
        ane.h(yle.U6, uleVar, this.d);
        this.d.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.d, euh.c(-1.0f, -1));
        zf1 zf1Var2 = new zf1(this, context, fj6.M0(2131750612, null), uleVar);
        this.a = zf1Var2;
        int i = yle.X5;
        ane.h(i, uleVar, zf1Var2);
        this.a.setDivider(true);
        this.a.d.setInputType(49153);
        this.a.d.setImeOptions(5);
        this.a.d.setOnEditorActionListener(new s6(this, (byte) 4));
        t1Var.addView(this.a, euh.o(-1, -2));
        qx3 qx3Var = new qx3(context, fj6.M0(2131748668, null), false, false, -1, this.e);
        this.b = qx3Var;
        ane.h(i, uleVar, qx3Var);
        this.b.d.setInputType(49153);
        this.b.d(new yf1(this, (byte) 1));
        t1Var.addView(this.b, euh.o(-1, -2));
        if (k2dVar != null) {
            this.a.setText(k2dVar.first_name);
            px3 px3Var = this.a.d;
            px3Var.setSelection(px3Var.length());
            this.b.setText(k2dVar.last_name);
        }
        jva jvaVar = this.c;
        if (jvaVar != null && (zf1Var = this.a) != null) {
            jvaVar.a(!TextUtils.isEmpty(zf1Var.getText()), false);
        }
        return this.fragmentView;
    }

    @Override
    public final ule getResourceProvider() {
        return this.e;
    }

    @Override
    public final m8a getScrollViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0() {
        String str;
        if (TextUtils.isEmpty(this.a.getText())) {
            oy0.APP_ERROR.a();
            zf1 zf1Var = this.a;
            int i = -this.f;
            this.f = i;
            nm.F3(i, zf1Var, null);
            return;
        }
        k2d f = t9f.h(this.currentAccount).f();
        if (f != null && this.b.getText() != null && this.a.getText() != null) {
            String charSequence = this.a.getText().toString();
            String charSequence2 = this.b.getText().toString();
            String str2 = f.first_name;
            if (str2 == null || !str2.equals(charSequence) || (str = f.last_name) == null || !str.equals(charSequence2)) {
                ?? tLMethod = new TLMethod();
                tLMethod.first_name = charSequence;
                f.first_name = charSequence;
                tLMethod.last_name = charSequence2;
                f.last_name = charSequence2;
                k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(t9f.h(this.currentAccount).e()));
                if (b2 != null) {
                    b2.first_name = tLMethod.first_name;
                    b2.last_name = tLMethod.last_name;
                }
                t9f.h(this.currentAccount).u(true);
                ex7.f(this.currentAccount).k(ex7.l0, new Object[0]);
                ex7.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new bg1((byte) 2));
            }
        }
        finishFragment();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final b4g onInsetsInternal(View view, b4g b4gVar) {
        b4g onInsetsInternal = super.onInsetsInternal(view, b4gVar);
        int i = b4gVar.a.f(8).d;
        m8a m8aVar = this.d;
        if (m8aVar != null && i > this.mSystemInsets.d) {
            m8aVar.setPadding(m8aVar.getPaddingLeft(), this.d.getPaddingTop(), this.d.getPaddingRight(), (this.d.getPaddingBottom() + i) - this.mSystemInsets.d);
        }
        return onInsetsInternal;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!mk7.g1().getBoolean("view_animations", true)) {
            this.a.d.requestFocus();
            nm.J3(this.a.d);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            nm.i3(new yf1(this, (byte) 0), 100L);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
