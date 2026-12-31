package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class g99 extends e implements ss7 {
    public rb9 a;
    public st b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public r7g h;
    public e99 n;

    public g99() {
        super(null);
        this.d = -1;
    }

    public static fo5 e0(g99 g99Var) {
        return g99Var.parentLayout;
    }

    public static int f0(g99 g99Var) {
        return g99Var.currentAccount;
    }

    public static int i0(g99 g99Var) {
        return g99Var.currentAccount;
    }

    public static int j0(g99 g99Var) {
        return g99Var.currentAccount;
    }

    public static int k0(g99 g99Var) {
        return g99Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(rf6.M0(2131745918, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 12));
        FrameLayout frameLayout = new FrameLayout(context);
        rb9 rb9Var = new rb9(context, null);
        this.a = rb9Var;
        rb9Var.z1();
        this.a.setSectionsDrawBackground(true);
        ((ad3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new l86());
        rb9 rb9Var2 = this.a;
        st stVar = new st(this, context, (byte) 27);
        this.b = stVar;
        rb9Var2.setAdapter(stVar);
        this.a.setOnItemClickListener(new t39(this, (byte) 3));
        frameLayout.addView(this.a, g2i.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        o0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ws7.e5) {
                this.b.f();
            } else if (i == ws7.o5) {
                o0();
                this.b.f();
            }
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return eai.a(new q20(this, (byte) 16), ave.X5, ave.A6, ave.t6, ave.c6, ave.U6, ave.v6, ave.j7, ave.Z5, ave.a6, ave.I6, ave.J6, ave.K6, ave.L6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof uc0) {
            uc0 uc0Var = (uc0) view;
            if (uc0Var.n && !getUserConfig().p()) {
                showDialog(new gq8((e) this, 4, true));
                return;
            }
            cw6.e0(this.currentAccount).e2(uc0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof f99) {
            f99 f99Var = (f99) view;
            if (this.n == null) {
                h5a[] h5aVarArr = new h5a[1];
                cn cnVar = f99Var.a;
                if (cnVar != null) {
                    cnVar.f();
                    f99Var.b();
                    Rect rect = pm.Q;
                    rect.set(cnVar.getBounds());
                    i2 = (-(f99Var.getHeight() - rect.centerY())) - pm.M(16.0f);
                    i = rect.centerX() - ((pm.q.x - pm.M(12.0f)) - ((int) Math.min(pm.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                d99 d99Var = new d99(this, this, getParentActivity(), Integer.valueOf(i), f99Var, h5aVarArr);
                String T = getMediaDataController().T();
                if (T != null && T.startsWith("animated_")) {
                    try {
                        d99Var.setSelected(Long.valueOf(Long.parseLong(T.substring(9))));
                    } catch (Exception unused) {
                    }
                }
                ArrayList arrayList = getMediaDataController().h;
                ArrayList arrayList2 = new ArrayList(20);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ?? obj = new Object();
                    obj.f = ((blb) arrayList.get(i3)).reaction;
                    arrayList2.add(obj);
                }
                d99Var.setRecentReactions(arrayList2);
                d99Var.setSaveState(3);
                d99Var.x(cnVar, f99Var);
                e99 e99Var = new e99(this, d99Var);
                this.n = e99Var;
                h5aVarArr[0] = e99Var;
                e99Var.showAsDropDown(f99Var, 0, i2, 53);
                h5aVarArr[0].a();
            }
        }
    }

    public final void o0() {
        this.f = 2;
        this.c = true;
        if (zhf.h(this.currentAccount).p()) {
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
        r7g r7gVar = this.h;
        if (r7gVar != null) {
            r7gVar.a();
            this.h = null;
        }
        ws7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        r7g r7gVar2 = new r7g(notificationCenter, this);
        r7gVar2.b(ws7.e5);
        r7gVar2.b(ws7.o5);
        this.h = r7gVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        r7g r7gVar = this.h;
        if (r7gVar != null) {
            r7gVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
