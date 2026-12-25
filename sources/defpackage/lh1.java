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
public final class lh1 extends e {
    public c71 a;
    public t04 b;
    public y3b c;
    public tfa d;
    public z6c e;
    public int f;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.U6));
        hashSet.add(Integer.valueOf(d7c.X5));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.B6));
    }

    @Override
    public final View createView(Context context) {
        c71 c71Var;
        z6c z6cVar = this.e;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131751187, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 19));
        this.c = this.simpleActionBar.E(1, uo6.M0(2131751277, null), null, null);
        TLRPC.User b2 = cq7.w1(this.currentAccount).b2(Long.valueOf(yuc.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = yuc.h(this.currentAccount).f();
        }
        TLRPC.User user = b2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 9);
        t1Var.setOrientation(1);
        tfa tfaVar = new tfa(context, t1Var, z6cVar, false);
        this.d = tfaVar;
        tfaVar.setFillViewport(true);
        this.d.setVerticalScrollBarEnabled(false);
        f8c.h(d7c.U6, z6cVar, this.d);
        this.d.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.d, eff.c(-1.0f, -1));
        c71 c71Var2 = new c71(this, context, uo6.M0(2131750612, null), z6cVar);
        this.a = c71Var2;
        int i = d7c.X5;
        f8c.h(i, z6cVar, c71Var2);
        this.a.setDivider(true);
        this.a.d.setInputType(49153);
        this.a.d.setImeOptions(5);
        this.a.d.setOnEditorActionListener(new t6(this, (byte) 4));
        t1Var.addView(this.a, eff.o(-1, -2));
        t04 t04Var = new t04(context, uo6.M0(2131748671, null), false, false, -1, this.e);
        this.b = t04Var;
        f8c.h(i, z6cVar, t04Var);
        this.b.d.setInputType(49153);
        this.b.d(new kh1(this, (byte) 1));
        t1Var.addView(this.b, eff.o(-1, -2));
        if (user != null) {
            this.a.setText(user.first_name);
            s04 s04Var = this.a.d;
            s04Var.setSelection(s04Var.length());
            this.b.setText(user.last_name);
        }
        y3b y3bVar = this.c;
        if (y3bVar != null && (c71Var = this.a) != null) {
            y3bVar.a(!TextUtils.isEmpty(c71Var.getText()), false);
        }
        return this.fragmentView;
    }

    public final void g0() {
        String str;
        if (TextUtils.isEmpty(this.a.getText())) {
            sz0.APP_ERROR.a();
            c71 c71Var = this.a;
            int i = -this.f;
            this.f = i;
            cn.E3(i, c71Var, null);
            return;
        }
        TLRPC.User f = yuc.h(this.currentAccount).f();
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
                TLRPC.User b2 = cq7.w1(this.currentAccount).b2(Long.valueOf(yuc.h(this.currentAccount).e()));
                if (b2 != null) {
                    b2.first_name = tLMethod_account_updateProfile.first_name;
                    b2.last_name = tLMethod_account_updateProfile.last_name;
                }
                yuc.h(this.currentAccount).u(true);
                v28.f(this.currentAccount).k(v28.l0, new Object[0]);
                v28.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updateProfile, new jj2((byte) 0));
            }
        }
        finishFragment();
    }

    @Override
    public final z6c getResourceProvider() {
        return this.e;
    }

    @Override
    public final tfa getScrollViewForSimpleGlass() {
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
    public final ipd onInsetsInternal(View view, ipd ipdVar) {
        ipd onInsetsInternal = super.onInsetsInternal(view, ipdVar);
        int i = ipdVar.a.f(8).d;
        tfa tfaVar = this.d;
        if (tfaVar != null && i > this.mSystemInsets.d) {
            tfaVar.setPadding(tfaVar.getPaddingLeft(), this.d.getPaddingTop(), this.d.getPaddingRight(), (this.d.getPaddingBottom() + i) - this.mSystemInsets.d);
        }
        return onInsetsInternal;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!cq7.g1().getBoolean("view_animations", true)) {
            this.a.d.requestFocus();
            cn.I3(this.a.d);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            cn.h3(new kh1(this, (byte) 0), 100L);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
