package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mf9 extends e implements tw7 {
    public bi9 a;
    public if9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public xcd h;
    public kf9 n;

    public mf9() {
        super(null);
        this.d = -1;
    }

    public static int c0(mf9 mf9Var) {
        return mf9Var.currentAccount;
    }

    public static int d0(mf9 mf9Var) {
        return mf9Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(wi6.M0(2131745979, null));
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        bi9 bi9Var = new bi9(context, null);
        this.a = bi9Var;
        bi9Var.z1();
        this.a.setSectionsDrawBackground(true);
        ((qe3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new cc6());
        bi9 bi9Var2 = this.a;
        if9 if9Var = new if9(this, context);
        this.b = if9Var;
        bi9Var2.setAdapter(if9Var);
        this.a.setOnItemClickListener(new fe9(this, (byte) 2));
        frameLayout.addView(this.a, n6f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        h0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == xw7.d5) {
                this.b.f();
            } else if (i == xw7.n5) {
                h0();
                this.b.f();
            }
        }
    }

    public final void g0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof gc0) {
            gc0 gc0Var = (gc0) view;
            if (gc0Var.n && !getUserConfig().p()) {
                showDialog(new lv8((e) this, 4, true));
                return;
            }
            uz6.e0(this.currentAccount).e2(gc0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof lf9) {
            lf9 lf9Var = (lf9) view;
            if (this.n == null) {
                zba[] zbaVarArr = new zba[1];
                om omVar = lf9Var.a;
                if (omVar != null) {
                    omVar.f();
                    lf9Var.b();
                    Rect rect = bm.Q;
                    rect.set(omVar.getBounds());
                    i2 = (-(lf9Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                    i = rect.centerX() - ((bm.q.x - bm.M(12.0f)) - ((int) Math.min(bm.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                jf9 jf9Var = new jf9(this, this, getParentActivity(), Integer.valueOf(i), lf9Var, zbaVarArr);
                String T = getMediaDataController().T();
                if (T != null && T.startsWith("animated_")) {
                    try {
                        jf9Var.setSelected(Long.valueOf(Long.parseLong(T.substring(9))));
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
                jf9Var.setRecentReactions(arrayList2);
                jf9Var.setSaveState(3);
                jf9Var.x(omVar, lf9Var);
                kf9 kf9Var = new kf9(this, jf9Var);
                this.n = kf9Var;
                zbaVarArr[0] = kf9Var;
                kf9Var.showAsDropDown(lf9Var, 0, i2, 53);
                zbaVarArr[0].a();
            }
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return rdf.a(new b20(this, (byte) 16), p0c.X5, p0c.A6, p0c.t6, p0c.c6, p0c.U6, p0c.v6, p0c.j7, p0c.Z5, p0c.a6, p0c.I6, p0c.J6, p0c.K6, p0c.L6);
    }

    public final void h0() {
        this.f = 2;
        this.c = true;
        if (znc.h(this.currentAccount).p()) {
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
        xcd xcdVar = this.h;
        if (xcdVar != null) {
            xcdVar.a();
            this.h = null;
        }
        xw7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        xcd xcdVar2 = new xcd(notificationCenter, this);
        xcdVar2.b(xw7.d5);
        xcdVar2.b(xw7.n5);
        this.h = xcdVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xcd xcdVar = this.h;
        if (xcdVar != null) {
            xcdVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
