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
public final class lf1 extends e {
    public kf1 a;
    public zv3 b;
    public soa c;
    public l2a d;
    public wue e;
    public int f;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.U6));
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.B6));
    }

    @Override
    public final View createView(Context context) {
        kf1 kf1Var;
        wue wueVar = this.e;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131751187, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 19));
        this.c = this.simpleActionBar.D(1, rf6.M0(2131751277, null), null, null);
        s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(zhf.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = zhf.h(this.currentAccount).f();
        }
        s8d s8dVar = b2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 12);
        t1Var.setOrientation(1);
        l2a l2aVar = new l2a(context, t1Var, wueVar, false);
        this.d = l2aVar;
        l2aVar.setFillViewport(true);
        this.d.setVerticalScrollBarEnabled(false);
        bwe.h(ave.U6, wueVar, this.d);
        this.d.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.d, g2i.c(-1.0f, -1));
        kf1 kf1Var2 = new kf1(this, context, rf6.M0(2131750612, null), wueVar);
        this.a = kf1Var2;
        int i = ave.X5;
        bwe.h(i, wueVar, kf1Var2);
        this.a.setDivider(true);
        this.a.d.setInputType(49153);
        this.a.d.setImeOptions(5);
        this.a.d.setOnEditorActionListener(new u6(this, (byte) 4));
        t1Var.addView(this.a, g2i.o(-1, -2));
        zv3 zv3Var = new zv3(context, rf6.M0(2131748668, null), false, false, -1, this.e);
        this.b = zv3Var;
        bwe.h(i, wueVar, zv3Var);
        this.b.d.setInputType(49153);
        this.b.d(new jf1(this, (byte) 1));
        t1Var.addView(this.b, g2i.o(-1, -2));
        if (s8dVar != null) {
            this.a.setText(s8dVar.first_name);
            yv3 yv3Var = this.a.d;
            yv3Var.setSelection(yv3Var.length());
            this.b.setText(s8dVar.last_name);
        }
        soa soaVar = this.c;
        if (soaVar != null && (kf1Var = this.a) != null) {
            soaVar.a(!TextUtils.isEmpty(kf1Var.getText()), false);
        }
        return this.fragmentView;
    }

    public final void e0() {
        String str;
        if (TextUtils.isEmpty(this.a.getText())) {
            dy0.APP_ERROR.a();
            kf1 kf1Var = this.a;
            int i = -this.f;
            this.f = i;
            pm.F3(i, kf1Var, null);
            return;
        }
        s8d f = zhf.h(this.currentAccount).f();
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
                s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(zhf.h(this.currentAccount).e()));
                if (b2 != null) {
                    b2.first_name = tLMethod.first_name;
                    b2.last_name = tLMethod.last_name;
                }
                zhf.h(this.currentAccount).u(true);
                ws7.f(this.currentAccount).k(ws7.l0, new Object[0]);
                ws7.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mf1((byte) 2));
            }
        }
        finishFragment();
    }

    @Override
    public final wue getResourceProvider() {
        return this.e;
    }

    @Override
    public final l2a getScrollViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final qbg onInsetsInternal(View view, qbg qbgVar) {
        qbg onInsetsInternal = super.onInsetsInternal(view, qbgVar);
        int i = qbgVar.a.f(8).d;
        l2a l2aVar = this.d;
        if (l2aVar != null && i > this.mSystemInsets.d) {
            l2aVar.setPadding(l2aVar.getPaddingLeft(), this.d.getPaddingTop(), this.d.getPaddingRight(), (this.d.getPaddingBottom() + i) - this.mSystemInsets.d);
        }
        return onInsetsInternal;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!gg7.g1().getBoolean("view_animations", true)) {
            this.a.d.requestFocus();
            pm.J3(this.a.d);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            pm.i3(new jf1(this, (byte) 0), 100L);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
