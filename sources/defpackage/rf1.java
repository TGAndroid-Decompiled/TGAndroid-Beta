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
public final class rf1 extends e {
    public n51 a;
    public jw3 b;
    public tta c;
    public c6a d;
    public ewb e;
    public int f;

    public final void a0() {
        String str;
        if (TextUtils.isEmpty(this.a.getText())) {
            gy0.APP_ERROR.a();
            n51 n51Var = this.a;
            int i = -this.f;
            this.f = i;
            am.D3(i, n51Var, null);
            return;
        }
        TLRPC.User f = djc.h(this.currentAccount).f();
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
                TLRPC.User X1 = li7.s1(this.currentAccount).X1(Long.valueOf(djc.h(this.currentAccount).e()));
                if (X1 != null) {
                    X1.first_name = updateprofile.first_name;
                    X1.last_name = updateprofile.last_name;
                }
                djc.h(this.currentAccount).u(true);
                ru7.f(this.currentAccount).k(ru7.l0, new Object[0]);
                ru7.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new vg2((byte) 0));
            }
        }
        finishFragment();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.a7));
        hashSet.add(Integer.valueOf(jwb.d6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.H6));
    }

    @Override
    public final View createView(Context context) {
        n51 n51Var;
        ewb ewbVar = this.e;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(jh6.M0(2131751223, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 19));
        this.c = this.simpleActionBar.C(1, jh6.M0(2131751313, null), null, null);
        TLRPC.User X1 = li7.s1(this.currentAccount).X1(Long.valueOf(djc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = djc.h(this.currentAccount).f();
        }
        TLRPC.User user = X1;
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(context, (byte) 9);
        u1Var.setOrientation(1);
        c6a c6aVar = new c6a(context, u1Var, ewbVar, false);
        this.d = c6aVar;
        c6aVar.setFillViewport(true);
        this.d.setVerticalScrollBarEnabled(false);
        hxb.h(jwb.a7, ewbVar, this.d);
        this.d.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.d, b1f.c(-1.0f, -1));
        n51 n51Var2 = new n51(this, context, jh6.M0(2131750648, null), ewbVar);
        this.a = n51Var2;
        int i = jwb.d6;
        hxb.h(i, ewbVar, n51Var2);
        this.a.setDivider(true);
        this.a.d.setInputType(49153);
        this.a.d.setImeOptions(5);
        this.a.d.setOnEditorActionListener(new t6(this, (byte) 3));
        u1Var.addView(this.a, b1f.o(-1, -2));
        jw3 jw3Var = new jw3(context, jh6.M0(2131748759, null), false, false, -1, this.e);
        this.b = jw3Var;
        hxb.h(i, ewbVar, jw3Var);
        this.b.d.setInputType(49153);
        this.b.d(new qf1(this, (byte) 1));
        u1Var.addView(this.b, b1f.o(-1, -2));
        if (user != null) {
            this.a.setText(user.first_name);
            iw3 iw3Var = this.a.d;
            iw3Var.setSelection(iw3Var.length());
            this.b.setText(user.last_name);
        }
        tta ttaVar = this.c;
        if (ttaVar != null && (n51Var = this.a) != null) {
            ttaVar.a(!TextUtils.isEmpty(n51Var.getText()), false);
        }
        return this.fragmentView;
    }

    @Override
    public final ewb getResourceProvider() {
        return this.e;
    }

    @Override
    public final c6a getScrollViewForSimpleGlass() {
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
    public final kbd onInsetsInternal(View view, kbd kbdVar) {
        kbd onInsetsInternal = super.onInsetsInternal(view, kbdVar);
        int i = kbdVar.a.f(8).d;
        c6a c6aVar = this.d;
        if (c6aVar != null && i > this.mSystemInsets.d) {
            c6aVar.setPadding(c6aVar.getPaddingLeft(), this.d.getPaddingTop(), this.d.getPaddingRight(), (this.d.getPaddingBottom() + i) - this.mSystemInsets.d);
        }
        return onInsetsInternal;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!li7.e1().getBoolean("view_animations", true)) {
            this.a.d.requestFocus();
            am.H3(this.a.d);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            am.g3(new qf1(this, (byte) 0), 100L);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
