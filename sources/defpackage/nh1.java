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
public final class nh1 extends e {
    public e71 a;
    public v04 b;
    public y4b c;
    public sga d;
    public h8c e;
    public int f;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.U6));
        hashSet.add(Integer.valueOf(l8c.X5));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.B6));
    }

    @Override
    public final View createView(Context context) {
        e71 e71Var;
        h8c h8cVar = this.e;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131751187, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 19));
        this.c = this.simpleActionBar.D(1, xo6.M0(2131751277, null), null, null);
        TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(hwc.h(this.currentAccount).e()));
        if (a2 == null) {
            a2 = hwc.h(this.currentAccount).f();
        }
        TLRPC.User user = a2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 9);
        t1Var.setOrientation(1);
        sga sgaVar = new sga(context, t1Var, h8cVar, false);
        this.d = sgaVar;
        sgaVar.setFillViewport(true);
        this.d.setVerticalScrollBarEnabled(false);
        n9c.h(l8c.U6, h8cVar, this.d);
        this.d.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.d, mgf.c(-1.0f, -1));
        e71 e71Var2 = new e71(this, context, xo6.M0(2131750612, null), h8cVar);
        this.a = e71Var2;
        int i = l8c.X5;
        n9c.h(i, h8cVar, e71Var2);
        this.a.setDivider(true);
        this.a.d.setInputType(49153);
        this.a.d.setImeOptions(5);
        this.a.d.setOnEditorActionListener(new t6(this, (byte) 4));
        t1Var.addView(this.a, mgf.o(-1, -2));
        v04 v04Var = new v04(context, xo6.M0(2131748668, null), false, false, -1, this.e);
        this.b = v04Var;
        n9c.h(i, h8cVar, v04Var);
        this.b.d.setInputType(49153);
        this.b.d(new mh1(this, (byte) 1));
        t1Var.addView(this.b, mgf.o(-1, -2));
        if (user != null) {
            this.a.setText(user.first_name);
            u04 u04Var = this.a.d;
            u04Var.setSelection(u04Var.length());
            this.b.setText(user.last_name);
        }
        y4b y4bVar = this.c;
        if (y4bVar != null && (e71Var = this.a) != null) {
            y4bVar.a(!TextUtils.isEmpty(e71Var.getText()), false);
        }
        return this.fragmentView;
    }

    public final void g0() {
        String str;
        if (TextUtils.isEmpty(this.a.getText())) {
            tz0.APP_ERROR.a();
            e71 e71Var = this.a;
            int i = -this.f;
            this.f = i;
            cn.E3(i, e71Var, null);
            return;
        }
        TLRPC.User f = hwc.h(this.currentAccount).f();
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
                TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(hwc.h(this.currentAccount).e()));
                if (a2 != null) {
                    a2.first_name = tLMethod_account_updateProfile.first_name;
                    a2.last_name = tLMethod_account_updateProfile.last_name;
                }
                hwc.h(this.currentAccount).u(true);
                j38.f(this.currentAccount).k(j38.l0, new Object[0]);
                j38.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updateProfile, new lj2((byte) 0));
            }
        }
        finishFragment();
    }

    @Override
    public final h8c getResourceProvider() {
        return this.e;
    }

    @Override
    public final sga getScrollViewForSimpleGlass() {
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
    public final rqd onInsetsInternal(View view, rqd rqdVar) {
        rqd onInsetsInternal = super.onInsetsInternal(view, rqdVar);
        int i = rqdVar.a.f(8).d;
        sga sgaVar = this.d;
        if (sgaVar != null && i > this.mSystemInsets.d) {
            sgaVar.setPadding(sgaVar.getPaddingLeft(), this.d.getPaddingTop(), this.d.getPaddingRight(), (this.d.getPaddingBottom() + i) - this.mSystemInsets.d);
        }
        return onInsetsInternal;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!pq7.f1().getBoolean("view_animations", true)) {
            this.a.d.requestFocus();
            cn.I3(this.a.d);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            cn.h3(new mh1(this, (byte) 0), 100L);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
