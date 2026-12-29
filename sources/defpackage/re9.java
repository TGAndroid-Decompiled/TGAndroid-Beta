package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class re9 extends e implements ax7 {
    public ch9 a;
    public n82 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public zia h;
    public pe9 n;

    public re9() {
        super(null);
        this.d = -1;
    }

    public static lr5 h0(re9 re9Var) {
        return re9Var.parentLayout;
    }

    public static int i0(re9 re9Var) {
        return re9Var.currentAccount;
    }

    public static int j0(re9 re9Var) {
        return re9Var.currentAccount;
    }

    public static int k0(re9 re9Var) {
        return re9Var.currentAccount;
    }

    public static int l0(re9 re9Var) {
        return re9Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(fj6.M0(2131745918, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 10));
        FrameLayout frameLayout = new FrameLayout(context);
        ch9 ch9Var = new ch9(context, null);
        this.a = ch9Var;
        ch9Var.z1();
        this.a.setSectionsDrawBackground(true);
        ((re3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new xb6());
        ch9 ch9Var2 = this.a;
        n82 n82Var = new n82(this, context, false, (byte) 22);
        this.b = n82Var;
        ch9Var2.setAdapter(n82Var);
        this.a.setOnItemClickListener(new c99(this, (byte) 3));
        frameLayout.addView(this.a, euh.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        p0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ex7.e5) {
                this.b.f();
            } else if (i == ex7.o5) {
                p0();
                this.b.f();
            }
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return i1i.a(new v20(this, (byte) 16), yle.X5, yle.A6, yle.t6, yle.c6, yle.U6, yle.v6, yle.j7, yle.Z5, yle.a6, yle.I6, yle.J6, yle.K6, yle.L6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof zc0) {
            zc0 zc0Var = (zc0) view;
            if (zc0Var.n && !getUserConfig().p()) {
                showDialog(new dv8((e) this, 4, true));
                return;
            }
            zz6.e0(this.currentAccount).e2(zc0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof qe9) {
            qe9 qe9Var = (qe9) view;
            if (this.n == null) {
                hba[] hbaVarArr = new hba[1];
                an anVar = qe9Var.a;
                if (anVar != null) {
                    anVar.f();
                    qe9Var.b();
                    Rect rect = nm.Q;
                    rect.set(anVar.getBounds());
                    i2 = (-(qe9Var.getHeight() - rect.centerY())) - nm.M(16.0f);
                    i = rect.centerX() - ((nm.q.x - nm.M(12.0f)) - ((int) Math.min(nm.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                oe9 oe9Var = new oe9(this, this, getParentActivity(), Integer.valueOf(i), qe9Var, hbaVarArr);
                String T = getMediaDataController().T();
                if (T != null && T.startsWith("animated_")) {
                    try {
                        oe9Var.setSelected(Long.valueOf(Long.parseLong(T.substring(9))));
                    } catch (Exception unused) {
                    }
                }
                ArrayList arrayList = getMediaDataController().h;
                ArrayList arrayList2 = new ArrayList(20);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ?? obj = new Object();
                    obj.f = ((lsb) arrayList.get(i3)).reaction;
                    arrayList2.add(obj);
                }
                oe9Var.setRecentReactions(arrayList2);
                oe9Var.setSaveState(3);
                oe9Var.x(anVar, qe9Var);
                pe9 pe9Var = new pe9(this, oe9Var);
                this.n = pe9Var;
                hbaVarArr[0] = pe9Var;
                pe9Var.showAsDropDown(qe9Var, 0, i2, 53);
                hbaVarArr[0].a();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        zia ziaVar = this.h;
        if (ziaVar != null) {
            ziaVar.a();
            this.h = null;
        }
        ex7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zia ziaVar2 = new zia(notificationCenter, this);
        ziaVar2.b(ex7.e5);
        ziaVar2.b(ex7.o5);
        this.h = ziaVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        zia ziaVar = this.h;
        if (ziaVar != null) {
            ziaVar.a();
            this.h = null;
        }
    }

    public final void p0() {
        this.f = 2;
        this.c = true;
        if (t9f.h(this.currentAccount).p()) {
            this.d = -1;
            int i = this.f;
            this.f = i + 1;
            this.e = i;
            return;
        }
        this.e = -1;
        this.d = this.f;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
