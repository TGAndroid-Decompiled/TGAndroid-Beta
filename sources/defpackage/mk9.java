package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mk9 extends e implements r18 {
    public bn9 a;
    public ik9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public zpa h;
    public kk9 n;

    public mk9() {
        super(null);
        this.d = -1;
    }

    public static int j0(mk9 mk9Var) {
        return mk9Var.currentAccount;
    }

    public static int k0(mk9 mk9Var) {
        return mk9Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(on6.M0(2131745993, null));
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        bn9 bn9Var = new bn9(context, null);
        this.a = bn9Var;
        bn9Var.y1();
        this.a.setSectionsDrawBackground(true);
        ((pg3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new ug6());
        bn9 bn9Var2 = this.a;
        ik9 ik9Var = new ik9(this, context);
        this.b = ik9Var;
        bn9Var2.setAdapter(ik9Var);
        this.a.setOnItemClickListener(new fj9(this, (byte) 2));
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        o0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == v18.a5) {
                this.b.f();
            } else if (i == v18.k5) {
                o0();
                this.b.f();
            }
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return dlf.a(new l20(this, (byte) 16), j6c.X5, j6c.A6, j6c.t6, j6c.c6, j6c.U6, j6c.v6, j6c.j7, j6c.Z5, j6c.a6, j6c.I6, j6c.J6, j6c.K6, j6c.L6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof rc0) {
            rc0 rc0Var = (rc0) view;
            if (rc0Var.n && !getUserConfig().p()) {
                showDialog(new m09((e) this, 4, true));
                return;
            }
            l47.d0(this.currentAccount).d2(rc0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof lk9) {
            lk9 lk9Var = (lk9) view;
            if (this.n == null) {
                zha[] zhaVarArr = new zha[1];
                pm pmVar = lk9Var.a;
                if (pmVar != null) {
                    pmVar.f();
                    lk9Var.b();
                    Rect rect = cm.Q;
                    rect.set(pmVar.getBounds());
                    i2 = (-(lk9Var.getHeight() - rect.centerY())) - cm.M(16.0f);
                    i = rect.centerX() - ((cm.q.x - cm.M(12.0f)) - ((int) Math.min(cm.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                jk9 jk9Var = new jk9(this, this, getParentActivity(), Integer.valueOf(i), lk9Var, zhaVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        jk9Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                jk9Var.setRecentReactions(arrayList2);
                jk9Var.setSaveState(3);
                jk9Var.x(pmVar, lk9Var);
                kk9 kk9Var = new kk9(this, jk9Var);
                this.n = kk9Var;
                zhaVarArr[0] = kk9Var;
                kk9Var.showAsDropDown(lk9Var, 0, i2, 53);
                zhaVarArr[0].a();
            }
        }
    }

    public final void o0() {
        this.f = 2;
        this.c = true;
        if (ztc.h(this.currentAccount).p()) {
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
    public final boolean onFragmentCreate() {
        zpa zpaVar = this.h;
        if (zpaVar != null) {
            zpaVar.a();
            this.h = null;
        }
        v18 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zpa zpaVar2 = new zpa(notificationCenter, this);
        zpaVar2.c(v18.a5);
        zpaVar2.c(v18.k5);
        this.h = zpaVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        zpa zpaVar = this.h;
        if (zpaVar != null) {
            zpaVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
