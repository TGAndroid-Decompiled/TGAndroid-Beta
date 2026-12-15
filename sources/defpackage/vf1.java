package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class vf1 extends e {
    public n51 a;
    public zw3 b;
    public eva c;
    public j7a d;
    public yxb e;
    public int f;

    public final void a0() {
        String str;
        if (TextUtils.isEmpty(this.a.getText())) {
            gy0.APP_ERROR.a();
            n51 n51Var = this.a;
            int i = -this.f;
            this.f = i;
            bm.D3(i, n51Var, null);
            return;
        }
        TLRPC.User f = dlc.h(this.currentAccount).f();
        if (f != null && this.b.getText() != null && this.a.getText() != null) {
            String charSequence = this.a.getText().toString();
            String charSequence2 = this.b.getText().toString();
            String str2 = f.first_name;
            if (str2 == null || !str2.equals(charSequence) || (str = f.last_name) == null || !str.equals(charSequence2)) {
                TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                updateprofile.flags = 3;
                updateprofile.first_name = charSequence;
                f.first_name = charSequence;
                updateprofile.last_name = charSequence2;
                f.last_name = charSequence2;
                TLRPC.User X1 = lj7.s1(this.currentAccount).X1(Long.valueOf(dlc.h(this.currentAccount).e()));
                if (X1 != null) {
                    X1.first_name = updateprofile.first_name;
                    X1.last_name = updateprofile.last_name;
                }
                dlc.h(this.currentAccount).u(true);
                rv7.f(this.currentAccount).k(rv7.l0, new Object[0]);
                rv7.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new eh2((byte) 0));
            }
        }
        finishFragment();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.U6));
        hashSet.add(Integer.valueOf(cyb.X5));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.B6));
    }

    @Override
    public final View createView(Context context) {
        n51 n51Var;
        yxb yxbVar = this.e;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(hi6.M0(2131751223, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 19));
        this.c = this.simpleActionBar.C(1, hi6.M0(2131751313, null), null, null);
        TLRPC.User X1 = lj7.s1(this.currentAccount).X1(Long.valueOf(dlc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = dlc.h(this.currentAccount).f();
        }
        TLRPC.User user = X1;
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(context, (byte) 9);
        u1Var.setOrientation(1);
        j7a j7aVar = new j7a(context, u1Var, yxbVar, false);
        this.d = j7aVar;
        j7aVar.setFillViewport(true);
        this.d.setVerticalScrollBarEnabled(false);
        ezb.h(cyb.U6, yxbVar, this.d);
        this.d.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.d, h3f.c(-1.0f, -1));
        n51 n51Var2 = new n51(this, context, hi6.M0(2131750648, null), yxbVar);
        this.a = n51Var2;
        int i = cyb.X5;
        ezb.h(i, yxbVar, n51Var2);
        this.a.setDivider(true);
        this.a.d.setInputType(49153);
        this.a.d.setImeOptions(5);
        this.a.d.setOnEditorActionListener(new t6(this, (byte) 3));
        u1Var.addView(this.a, h3f.o(-1, -2));
        zw3 zw3Var = new zw3(context, hi6.M0(2131748750, null), false, false, -1, this.e);
        this.b = zw3Var;
        ezb.h(i, yxbVar, zw3Var);
        this.b.d.setInputType(49153);
        this.b.d(new uf1(this, (byte) 1));
        u1Var.addView(this.b, h3f.o(-1, -2));
        if (user != null) {
            this.a.setText(user.first_name);
            yw3 yw3Var = this.a.d;
            yw3Var.setSelection(yw3Var.length());
            this.b.setText(user.last_name);
        }
        eva evaVar = this.c;
        if (evaVar != null && (n51Var = this.a) != null) {
            evaVar.a(!TextUtils.isEmpty(n51Var.getText()), false);
        }
        return this.fragmentView;
    }

    @Override
    public final yxb getResourceProvider() {
        return this.e;
    }

    @Override
    public final j7a getScrollViewForSimpleGlass() {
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
    public final ndd onInsetsInternal(View view, ndd nddVar) {
        ndd onInsetsInternal = super.onInsetsInternal(view, nddVar);
        int i = nddVar.a.f(8).d;
        j7a j7aVar = this.d;
        if (j7aVar != null && i > this.mSystemInsets.d) {
            j7aVar.setPadding(j7aVar.getPaddingLeft(), this.d.getPaddingTop(), this.d.getPaddingRight(), (this.d.getPaddingBottom() + i) - this.mSystemInsets.d);
        }
        return onInsetsInternal;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!lj7.e1().getBoolean("view_animations", true)) {
            this.a.d.requestFocus();
            bm.H3(this.a.d);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            bm.g3(new uf1(this, (byte) 0), 100L);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
