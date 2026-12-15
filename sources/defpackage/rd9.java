package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rd9 extends e implements qv7 {
    public gg9 a;
    public nd9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public s9d h;
    public pd9 n;

    public rd9() {
        super(null);
        this.d = -1;
    }

    public static int d0(rd9 rd9Var) {
        return rd9Var.currentAccount;
    }

    public static int e0(rd9 rd9Var) {
        return rd9Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ki6.M0(2131746029, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        gg9 gg9Var = new gg9(context, null);
        this.a = gg9Var;
        gg9Var.y1();
        this.a.setSectionsDrawBackground(true);
        ((ve3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new qb6());
        gg9 gg9Var2 = this.a;
        nd9 nd9Var = new nd9(this, context);
        this.b = nd9Var;
        gg9Var2.setAdapter(nd9Var);
        this.a.setOnItemClickListener(new jc9(this, (byte) 2));
        frameLayout.addView(this.a, l3f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        i0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == uv7.a5) {
                this.b.f();
            } else if (i == uv7.k5) {
                i0();
                this.b.f();
            }
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return naf.a(new b20(this, (byte) 16), gyb.X5, gyb.A6, gyb.t6, gyb.c6, gyb.U6, gyb.v6, gyb.j7, gyb.Z5, gyb.a6, gyb.I6, gyb.J6, gyb.K6, gyb.L6);
    }

    public final void h0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof gc0) {
            gc0 gc0Var = (gc0) view;
            if (gc0Var.n && !getUserConfig().p()) {
                showDialog(new ut8((e) this, 4, true));
                return;
            }
            sy6.d0(this.currentAccount).d2(gc0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof qd9) {
            qd9 qd9Var = (qd9) view;
            if (this.n == null) {
                eaa[] eaaVarArr = new eaa[1];
                om omVar = qd9Var.a;
                if (omVar != null) {
                    omVar.f();
                    qd9Var.b();
                    Rect rect = bm.Q;
                    rect.set(omVar.getBounds());
                    i2 = (-(qd9Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                    i = rect.centerX() - ((bm.q.x - bm.M(12.0f)) - ((int) Math.min(bm.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                od9 od9Var = new od9(this, this, getParentActivity(), Integer.valueOf(i), qd9Var, eaaVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        od9Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                od9Var.setRecentReactions(arrayList2);
                od9Var.setSaveState(3);
                od9Var.y(omVar, qd9Var);
                pd9 pd9Var = new pd9(this, od9Var);
                this.n = pd9Var;
                eaaVarArr[0] = pd9Var;
                pd9Var.showAsDropDown(qd9Var, 0, i2, 53);
                eaaVarArr[0].a();
            }
        }
    }

    public final void i0() {
        this.f = 2;
        this.c = true;
        if (ilc.h(this.currentAccount).p()) {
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
        s9d s9dVar = this.h;
        if (s9dVar != null) {
            s9dVar.a();
            this.h = null;
        }
        uv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        s9d s9dVar2 = new s9d(notificationCenter, this);
        s9dVar2.b(uv7.a5);
        s9dVar2.b(uv7.k5);
        this.h = s9dVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        s9d s9dVar = this.h;
        if (s9dVar != null) {
            s9dVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
