package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sc9 extends e implements zu7 {
    public hf9 a;
    public oc9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public t7d h;
    public qc9 n;

    public sc9() {
        super(null);
        this.d = -1;
    }

    public static int c0(sc9 sc9Var) {
        return sc9Var.currentAccount;
    }

    public static int d0(sc9 sc9Var) {
        return sc9Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(kh6.M0(2131746053, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        hf9 hf9Var = new hf9(context, null);
        this.a = hf9Var;
        hf9Var.y1();
        this.a.setSectionsDrawBackground(true);
        ((je3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new ra6());
        hf9 hf9Var2 = this.a;
        oc9 oc9Var = new oc9(this, context);
        this.b = oc9Var;
        hf9Var2.setAdapter(oc9Var);
        this.a.setOnItemClickListener(new lb9(this, (byte) 2));
        frameLayout.addView(this.a, k1f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        h0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == dv7.a5) {
                this.b.f();
            } else if (i == dv7.k5) {
                h0();
                this.b.f();
            }
        }
    }

    public final void g0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof fc0) {
            fc0 fc0Var = (fc0) view;
            if (fc0Var.n && !getUserConfig().p()) {
                showDialog(new ys8((e) this, 4, true));
                return;
            }
            dy6.d0(this.currentAccount).d2(fc0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof rc9) {
            rc9 rc9Var = (rc9) view;
            if (this.n == null) {
                c9a[] c9aVarArr = new c9a[1];
                om omVar = rc9Var.a;
                if (omVar != null) {
                    omVar.f();
                    rc9Var.b();
                    Rect rect = bm.Q;
                    rect.set(omVar.getBounds());
                    i2 = (-(rc9Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                    i = rect.centerX() - ((bm.q.x - bm.M(12.0f)) - ((int) Math.min(bm.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                pc9 pc9Var = new pc9(this, this, getParentActivity(), Integer.valueOf(i), rc9Var, c9aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        pc9Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                pc9Var.setRecentReactions(arrayList2);
                pc9Var.setSaveState(3);
                pc9Var.y(omVar, rc9Var);
                qc9 qc9Var = new qc9(this, pc9Var);
                this.n = qc9Var;
                c9aVarArr[0] = qc9Var;
                qc9Var.showAsDropDown(rc9Var, 0, i2, 53);
                c9aVarArr[0].a();
            }
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return o8f.a(new c20(this, (byte) 16), nwb.d6, nwb.G6, nwb.z6, nwb.i6, nwb.a7, nwb.B6, nwb.p7, nwb.f6, nwb.g6, nwb.O6, nwb.P6, nwb.Q6, nwb.R6);
    }

    public final void h0() {
        this.f = 2;
        this.c = true;
        if (njc.h(this.currentAccount).p()) {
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
        t7d t7dVar = this.h;
        if (t7dVar != null) {
            t7dVar.a();
            this.h = null;
        }
        dv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        t7d t7dVar2 = new t7d(notificationCenter, this);
        t7dVar2.b(dv7.a5);
        t7dVar2.b(dv7.k5);
        this.h = t7dVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        t7d t7dVar = this.h;
        if (t7dVar != null) {
            t7dVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
