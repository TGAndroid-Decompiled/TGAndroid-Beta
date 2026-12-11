package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jc9 extends e implements nu7 {
    public ye9 a;
    public fc9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public k7d h;
    public hc9 n;

    public jc9() {
        super(null);
        this.d = -1;
    }

    public static int d0(jc9 jc9Var) {
        return jc9Var.currentAccount;
    }

    public static int e0(jc9 jc9Var) {
        return jc9Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(jh6.M0(2131746045, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        ye9 ye9Var = new ye9(context, null);
        this.a = ye9Var;
        ye9Var.y1();
        this.a.setSectionsDrawBackground(true);
        ((he3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new pa6());
        ye9 ye9Var2 = this.a;
        fc9 fc9Var = new fc9(this, context);
        this.b = fc9Var;
        ye9Var2.setAdapter(fc9Var);
        this.a.setOnItemClickListener(new cb9(this, (byte) 2));
        frameLayout.addView(this.a, b1f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        i0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ru7.a5) {
                this.b.f();
            } else if (i == ru7.k5) {
                i0();
                this.b.f();
            }
        }
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return f8f.a(new b20(this, (byte) 16), jwb.d6, jwb.G6, jwb.z6, jwb.i6, jwb.a7, jwb.B6, jwb.p7, jwb.f6, jwb.g6, jwb.O6, jwb.P6, jwb.Q6, jwb.R6);
    }

    public final void h0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof fc0) {
            fc0 fc0Var = (fc0) view;
            if (fc0Var.n && !getUserConfig().p()) {
                showDialog(new os8((e) this, 4, true));
                return;
            }
            rx6.d0(this.currentAccount).d2(fc0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof ic9) {
            ic9 ic9Var = (ic9) view;
            if (this.n == null) {
                u8a[] u8aVarArr = new u8a[1];
                nm nmVar = ic9Var.a;
                if (nmVar != null) {
                    nmVar.f();
                    ic9Var.b();
                    Rect rect = am.Q;
                    rect.set(nmVar.getBounds());
                    i2 = (-(ic9Var.getHeight() - rect.centerY())) - am.M(16.0f);
                    i = rect.centerX() - ((am.q.x - am.M(12.0f)) - ((int) Math.min(am.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                gc9 gc9Var = new gc9(this, this, getParentActivity(), Integer.valueOf(i), ic9Var, u8aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        gc9Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
                    } catch (Exception unused) {
                    }
                }
                ArrayList arrayList = getMediaDataController().h;
                ArrayList arrayList2 = new ArrayList(20);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ?? obj = new Object();
                    obj.f = ((TLRPC.TL_availableReaction) arrayList.get(i3)).reaction;
                    arrayList2.add(obj);
                }
                gc9Var.setRecentReactions(arrayList2);
                gc9Var.setSaveState(3);
                gc9Var.y(nmVar, ic9Var);
                hc9 hc9Var = new hc9(this, gc9Var);
                this.n = hc9Var;
                u8aVarArr[0] = hc9Var;
                hc9Var.showAsDropDown(ic9Var, 0, i2, 53);
                u8aVarArr[0].a();
            }
        }
    }

    public final void i0() {
        this.f = 2;
        this.c = true;
        if (djc.h(this.currentAccount).p()) {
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
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        k7d k7dVar = this.h;
        if (k7dVar != null) {
            k7dVar.a();
            this.h = null;
        }
        ru7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        k7d k7dVar2 = new k7d(notificationCenter, this);
        k7dVar2.b(ru7.a5);
        k7dVar2.b(ru7.k5);
        this.h = k7dVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        k7d k7dVar = this.h;
        if (k7dVar != null) {
            k7dVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
