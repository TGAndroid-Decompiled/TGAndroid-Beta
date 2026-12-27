package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ih1 extends e {
    public hh1 a;
    public q04 b;
    public q4b c;
    public lga d;
    public krd e;
    public int f;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.U6));
        hashSet.add(Integer.valueOf(ord.X5));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.B6));
    }

    @Override
    public final View createView(Context context) {
        hh1 hh1Var;
        krd krdVar = this.e;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131751187, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 19));
        this.c = this.simpleActionBar.D(1, qo6.M0(2131751277, null), null, null);
        TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(mfe.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = mfe.h(this.currentAccount).f();
        }
        TLRPC.User user = b2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 9);
        t1Var.setOrientation(1);
        lga lgaVar = new lga(context, t1Var, krdVar, false);
        this.d = lgaVar;
        lgaVar.setFillViewport(true);
        this.d.setVerticalScrollBarEnabled(false);
        qsd.h(ord.U6, krdVar, this.d);
        this.d.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.d, tzg.c(-1.0f, -1));
        hh1 hh1Var2 = new hh1(this, context, qo6.M0(2131750612, null), krdVar);
        this.a = hh1Var2;
        int i = ord.X5;
        qsd.h(i, krdVar, hh1Var2);
        this.a.setDivider(true);
        this.a.d.setInputType(49153);
        this.a.d.setImeOptions(5);
        this.a.d.setOnEditorActionListener(new t6(this, (byte) 4));
        t1Var.addView(this.a, tzg.o(-1, -2));
        q04 q04Var = new q04(context, qo6.M0(2131748671, null), false, false, -1, this.e);
        this.b = q04Var;
        qsd.h(i, krdVar, q04Var);
        this.b.d.setInputType(49153);
        this.b.d(new gh1(this, (byte) 1));
        t1Var.addView(this.b, tzg.o(-1, -2));
        if (user != null) {
            this.a.setText(user.first_name);
            p04 p04Var = this.a.d;
            p04Var.setSelection(p04Var.length());
            this.b.setText(user.last_name);
        }
        q4b q4bVar = this.c;
        if (q4bVar != null && (hh1Var = this.a) != null) {
            q4bVar.a(!TextUtils.isEmpty(hh1Var.getText()), false);
        }
        return this.fragmentView;
    }

    @Override
    public final krd getResourceProvider() {
        return this.e;
    }

    @Override
    public final lga getScrollViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0() {
        String str;
        if (TextUtils.isEmpty(this.a.getText())) {
            oz0.APP_ERROR.a();
            hh1 hh1Var = this.a;
            int i = -this.f;
            this.f = i;
            an.F3(i, hh1Var, null);
            return;
        }
        TLRPC.User f = mfe.h(this.currentAccount).f();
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
                TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(mfe.h(this.currentAccount).e()));
                if (b2 != null) {
                    b2.first_name = tLMethod.first_name;
                    b2.last_name = tLMethod.last_name;
                }
                mfe.h(this.currentAccount).u(true);
                e38.f(this.currentAccount).k(e38.l0, new Object[0]);
                e38.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new cj2((byte) 0));
            }
        }
        finishFragment();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final w9f onInsetsInternal(View view, w9f w9fVar) {
        w9f onInsetsInternal = super.onInsetsInternal(view, w9fVar);
        int i = w9fVar.a.f(8).d;
        lga lgaVar = this.d;
        if (lgaVar != null && i > this.mSystemInsets.d) {
            lgaVar.setPadding(lgaVar.getPaddingLeft(), this.d.getPaddingTop(), this.d.getPaddingRight(), (this.d.getPaddingBottom() + i) - this.mSystemInsets.d);
        }
        return onInsetsInternal;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!kq7.g1().getBoolean("view_animations", true)) {
            this.a.d.requestFocus();
            an.J3(this.a.d);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            an.i3(new gh1(this, (byte) 0), 100L);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
