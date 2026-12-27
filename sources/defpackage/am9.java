package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class am9 extends e implements a38 {
    public oo9 a;
    public wl9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public t5f h;
    public yl9 n;

    public am9() {
        super(null);
        this.d = -1;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(qo6.M0(2131745951, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        oo9 oo9Var = new oo9(context, null);
        this.a = oo9Var;
        oo9Var.z1();
        this.a.setSectionsDrawBackground(true);
        ((lh3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new xh6());
        oo9 oo9Var2 = this.a;
        wl9 wl9Var = new wl9(this, context);
        this.b = wl9Var;
        oo9Var2.setAdapter(wl9Var);
        this.a.setOnItemClickListener(new ig9(this, (byte) 3));
        frameLayout.addView(this.a, tzg.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        p0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == e38.e5) {
                this.b.f();
            } else if (i == e38.o5) {
                p0();
                this.b.f();
            }
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return c7h.a(new k30(this, (byte) 16), ord.X5, ord.A6, ord.t6, ord.c6, ord.U6, ord.v6, ord.j7, ord.Z5, ord.a6, ord.I6, ord.J6, ord.K6, ord.L6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof pd0) {
            pd0 pd0Var = (pd0) view;
            if (pd0Var.n && !getUserConfig().p()) {
                showDialog(new w19((e) this, 4, true));
                return;
            }
            q57.e0(this.currentAccount).e2(pd0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof zl9) {
            zl9 zl9Var = (zl9) view;
            if (this.n == null) {
                gja[] gjaVarArr = new gja[1];
                nn nnVar = zl9Var.a;
                if (nnVar != null) {
                    nnVar.f();
                    zl9Var.b();
                    Rect rect = an.Q;
                    rect.set(nnVar.getBounds());
                    i2 = (-(zl9Var.getHeight() - rect.centerY())) - an.M(16.0f);
                    i = rect.centerX() - ((an.q.x - an.M(12.0f)) - ((int) Math.min(an.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                xl9 xl9Var = new xl9(this, this, getParentActivity(), Integer.valueOf(i), zl9Var, gjaVarArr);
                String T = getMediaDataController().T();
                if (T != null && T.startsWith("animated_")) {
                    try {
                        xl9Var.setSelected(Long.valueOf(Long.parseLong(T.substring(9))));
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
                xl9Var.setRecentReactions(arrayList2);
                xl9Var.setSaveState(3);
                xl9Var.x(nnVar, zl9Var);
                yl9 yl9Var = new yl9(this, xl9Var);
                this.n = yl9Var;
                gjaVarArr[0] = yl9Var;
                yl9Var.showAsDropDown(zl9Var, 0, i2, 53);
                gjaVarArr[0].a();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        t5f t5fVar = this.h;
        if (t5fVar != null) {
            t5fVar.a();
            this.h = null;
        }
        e38 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        t5f t5fVar2 = new t5f(notificationCenter, this);
        t5fVar2.b(e38.e5);
        t5fVar2.b(e38.o5);
        this.h = t5fVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        t5f t5fVar = this.h;
        if (t5fVar != null) {
            t5fVar.a();
            this.h = null;
        }
    }

    public final void p0() {
        this.f = 2;
        this.c = true;
        if (mfe.h(this.currentAccount).p()) {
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
