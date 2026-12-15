package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pd9 extends e implements ov7 {
    public eg9 a;
    public ld9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public q9d h;
    public nd9 n;

    public pd9() {
        super(null);
        this.d = -1;
    }

    public static int d0(pd9 pd9Var) {
        return pd9Var.currentAccount;
    }

    public static int e0(pd9 pd9Var) {
        return pd9Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ii6.M0(2131746029, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        eg9 eg9Var = new eg9(context, null);
        this.a = eg9Var;
        eg9Var.y1();
        this.a.setSectionsDrawBackground(true);
        ((ve3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new ob6());
        eg9 eg9Var2 = this.a;
        ld9 ld9Var = new ld9(this, context);
        this.b = ld9Var;
        eg9Var2.setAdapter(ld9Var);
        this.a.setOnItemClickListener(new hc9(this, (byte) 2));
        frameLayout.addView(this.a, j3f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        i0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == sv7.a5) {
                this.b.f();
            } else if (i == sv7.k5) {
                i0();
                this.b.f();
            }
        }
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return laf.a(new b20(this, (byte) 16), eyb.X5, eyb.A6, eyb.t6, eyb.c6, eyb.U6, eyb.v6, eyb.j7, eyb.Z5, eyb.a6, eyb.I6, eyb.J6, eyb.K6, eyb.L6);
    }

    public final void h0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof gc0) {
            gc0 gc0Var = (gc0) view;
            if (gc0Var.n && !getUserConfig().p()) {
                showDialog(new st8((e) this, 4, true));
                return;
            }
            qy6.d0(this.currentAccount).d2(gc0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof od9) {
            od9 od9Var = (od9) view;
            if (this.n == null) {
                caa[] caaVarArr = new caa[1];
                om omVar = od9Var.a;
                if (omVar != null) {
                    omVar.f();
                    od9Var.b();
                    Rect rect = bm.Q;
                    rect.set(omVar.getBounds());
                    i2 = (-(od9Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                    i = rect.centerX() - ((bm.q.x - bm.M(12.0f)) - ((int) Math.min(bm.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                md9 md9Var = new md9(this, this, getParentActivity(), Integer.valueOf(i), od9Var, caaVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        md9Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                md9Var.setRecentReactions(arrayList2);
                md9Var.setSaveState(3);
                md9Var.y(omVar, od9Var);
                nd9 nd9Var = new nd9(this, md9Var);
                this.n = nd9Var;
                caaVarArr[0] = nd9Var;
                nd9Var.showAsDropDown(od9Var, 0, i2, 53);
                caaVarArr[0].a();
            }
        }
    }

    public final void i0() {
        this.f = 2;
        this.c = true;
        if (glc.h(this.currentAccount).p()) {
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
        q9d q9dVar = this.h;
        if (q9dVar != null) {
            q9dVar.a();
            this.h = null;
        }
        sv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        q9d q9dVar2 = new q9d(notificationCenter, this);
        q9dVar2.b(sv7.a5);
        q9dVar2.b(sv7.k5);
        this.h = q9dVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q9d q9dVar = this.h;
        if (q9dVar != null) {
            q9dVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
