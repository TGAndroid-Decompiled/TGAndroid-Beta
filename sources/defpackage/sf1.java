package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateProfile;
import org.telegram.ui.ActionBar.e;
public final class sf1 extends e {
    public k51 a;
    public bx3 b;
    public gxa c;
    public h9a d;
    public k0c e;
    public int f;

    public final void Z() {
        String str;
        if (TextUtils.isEmpty(this.a.getText())) {
            cy0.APP_ERROR.a();
            k51 k51Var = this.a;
            int i = -this.f;
            this.f = i;
            bm.E3(i, k51Var, null);
            return;
        }
        TLRPC.User f = znc.h(this.currentAccount).f();
        if (f != null && this.b.getText() != null && this.a.getText() != null) {
            String charSequence = this.a.getText().toString();
            String charSequence2 = this.b.getText().toString();
            String str2 = f.first_name;
            if (str2 == null || !str2.equals(charSequence) || (str = f.last_name) == null || !str.equals(charSequence2)) {
                TLMethod_account_updateProfile tLMethod_account_updateProfile = new TLMethod_account_updateProfile();
                tLMethod_account_updateProfile.first_name = charSequence;
                f.first_name = charSequence;
                tLMethod_account_updateProfile.last_name = charSequence2;
                f.last_name = charSequence2;
                TLRPC.User Z1 = pk7.u1(this.currentAccount).Z1(Long.valueOf(znc.h(this.currentAccount).e()));
                if (Z1 != null) {
                    Z1.first_name = tLMethod_account_updateProfile.first_name;
                    Z1.last_name = tLMethod_account_updateProfile.last_name;
                }
                znc.h(this.currentAccount).u(true);
                xw7.f(this.currentAccount).k(xw7.l0, new Object[0]);
                xw7.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updateProfile, new eh2((byte) 0));
            }
        }
        finishFragment();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.U6));
        hashSet.add(Integer.valueOf(p0c.X5));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.B6));
    }

    @Override
    public final View createView(Context context) {
        k51 k51Var;
        k0c k0cVar = this.e;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131751220, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 19));
        this.c = this.simpleActionBar.C(1, wi6.M0(2131751310, null), null, null);
        TLRPC.User Z1 = pk7.u1(this.currentAccount).Z1(Long.valueOf(znc.h(this.currentAccount).e()));
        if (Z1 == null) {
            Z1 = znc.h(this.currentAccount).f();
        }
        TLRPC.User user = Z1;
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(context, (byte) 9);
        u1Var.setOrientation(1);
        h9a h9aVar = new h9a(context, u1Var, k0cVar, false);
        this.d = h9aVar;
        h9aVar.setFillViewport(true);
        this.d.setVerticalScrollBarEnabled(false);
        r1c.h(p0c.U6, k0cVar, this.d);
        this.d.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.d, n6f.c(-1.0f, -1));
        k51 k51Var2 = new k51(this, context, wi6.M0(2131750645, null), k0cVar);
        this.a = k51Var2;
        int i = p0c.X5;
        r1c.h(i, k0cVar, k51Var2);
        this.a.setDivider(true);
        this.a.d.setInputType(49153);
        this.a.d.setImeOptions(5);
        this.a.d.setOnEditorActionListener(new t6(this, (byte) 3));
        u1Var.addView(this.a, n6f.o(-1, -2));
        bx3 bx3Var = new bx3(context, wi6.M0(2131748701, null), false, false, -1, this.e);
        this.b = bx3Var;
        r1c.h(i, k0cVar, bx3Var);
        this.b.d.setInputType(49153);
        this.b.d(new rf1(this, (byte) 1));
        u1Var.addView(this.b, n6f.o(-1, -2));
        if (user != null) {
            this.a.setText(user.first_name);
            ax3 ax3Var = this.a.d;
            ax3Var.setSelection(ax3Var.length());
            this.b.setText(user.last_name);
        }
        gxa gxaVar = this.c;
        if (gxaVar != null && (k51Var = this.a) != null) {
            gxaVar.a(!TextUtils.isEmpty(k51Var.getText()), false);
        }
        return this.fragmentView;
    }

    @Override
    public final k0c getResourceProvider() {
        return this.e;
    }

    @Override
    public final h9a getScrollViewForSimpleGlass() {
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
    public final bhd onInsetsInternal(View view, bhd bhdVar) {
        bhd onInsetsInternal = super.onInsetsInternal(view, bhdVar);
        int i = bhdVar.a.f(8).d;
        h9a h9aVar = this.d;
        if (h9aVar != null && i > this.mSystemInsets.d) {
            h9aVar.setPadding(h9aVar.getPaddingLeft(), this.d.getPaddingTop(), this.d.getPaddingRight(), (this.d.getPaddingBottom() + i) - this.mSystemInsets.d);
        }
        return onInsetsInternal;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!pk7.e1().getBoolean("view_animations", true)) {
            this.a.d.requestFocus();
            bm.I3(this.a.d);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            bm.h3(new rf1(this, (byte) 0), 100L);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
