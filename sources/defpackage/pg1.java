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
public final class pg1 extends e {
    public e61 a;
    public nz3 b;
    public c3b c;
    public cfa d;
    public f6c e;
    public int f;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.U6));
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.B6));
    }

    @Override
    public final View createView(Context context) {
        e61 e61Var;
        f6c f6cVar = this.e;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131751223, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 19));
        this.c = this.simpleActionBar.B(1, on6.M0(2131751313, null), null, null);
        TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(ztc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = ztc.h(this.currentAccount).f();
        }
        TLRPC.User user = X1;
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 9);
        t1Var.setOrientation(1);
        cfa cfaVar = new cfa(context, t1Var, f6cVar, false);
        this.d = cfaVar;
        cfaVar.setFillViewport(true);
        this.d.setVerticalScrollBarEnabled(false);
        m7c.h(j6c.U6, f6cVar, this.d);
        this.d.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.d, zdf.c(-1.0f, -1));
        e61 e61Var2 = new e61(this, context, on6.M0(2131750648, null), f6cVar);
        this.a = e61Var2;
        int i = j6c.X5;
        m7c.h(i, f6cVar, e61Var2);
        this.a.setDivider(true);
        this.a.d.setInputType(49153);
        this.a.d.setImeOptions(5);
        this.a.d.setOnEditorActionListener(new t6(this, (byte) 3));
        t1Var.addView(this.a, zdf.o(-1, -2));
        nz3 nz3Var = new nz3(context, on6.M0(2131748714, null), false, false, -1, this.e);
        this.b = nz3Var;
        m7c.h(i, f6cVar, nz3Var);
        this.b.d.setInputType(49153);
        this.b.d(new og1(this, (byte) 1));
        t1Var.addView(this.b, zdf.o(-1, -2));
        if (user != null) {
            this.a.setText(user.first_name);
            mz3 mz3Var = this.a.d;
            mz3Var.setSelection(mz3Var.length());
            this.b.setText(user.last_name);
        }
        c3b c3bVar = this.c;
        if (c3bVar != null && (e61Var = this.a) != null) {
            c3bVar.a(!TextUtils.isEmpty(e61Var.getText()), false);
        }
        return this.fragmentView;
    }

    public final void g0() {
        String str;
        if (TextUtils.isEmpty(this.a.getText())) {
            uy0.APP_ERROR.a();
            e61 e61Var = this.a;
            int i = -this.f;
            this.f = i;
            cm.D3(i, e61Var, null);
            return;
        }
        TLRPC.User f = ztc.h(this.currentAccount).f();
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
                TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(ztc.h(this.currentAccount).e()));
                if (X1 != null) {
                    X1.first_name = updateprofile.first_name;
                    X1.last_name = updateprofile.last_name;
                }
                ztc.h(this.currentAccount).u(true);
                v18.f(this.currentAccount).k(v18.l0, new Object[0]);
                v18.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new hi2((byte) 0));
            }
        }
        finishFragment();
    }

    @Override
    public final f6c getResourceProvider() {
        return this.e;
    }

    @Override
    public final cfa getScrollViewForSimpleGlass() {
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
    public final cod onInsetsInternal(View view, cod codVar) {
        cod onInsetsInternal = super.onInsetsInternal(view, codVar);
        int i = codVar.a.f(8).d;
        cfa cfaVar = this.d;
        if (cfaVar != null && i > this.mSystemInsets.d) {
            cfaVar.setPadding(cfaVar.getPaddingLeft(), this.d.getPaddingTop(), this.d.getPaddingRight(), (this.d.getPaddingBottom() + i) - this.mSystemInsets.d);
        }
        return onInsetsInternal;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!ep7.e1().getBoolean("view_animations", true)) {
            this.a.d.requestFocus();
            cm.H3(this.a.d);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            cm.g3(new og1(this, (byte) 0), 100L);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
