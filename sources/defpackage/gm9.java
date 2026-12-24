package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gm9 extends e implements f38 {
    public uo9 a;
    public cm9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public qra h;
    public em9 n;

    public gm9() {
        super(null);
        this.d = -1;
    }

    public static int j0(gm9 gm9Var) {
        return gm9Var.currentAccount;
    }

    public static int k0(gm9 gm9Var) {
        return gm9Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(xo6.M0(2131745948, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        uo9 uo9Var = new uo9(context, null);
        this.a = uo9Var;
        uo9Var.z1();
        this.a.setSectionsDrawBackground(true);
        ((th3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new di6());
        uo9 uo9Var2 = this.a;
        cm9 cm9Var = new cm9(this, context);
        this.b = cm9Var;
        uo9Var2.setAdapter(cm9Var);
        this.a.setOnItemClickListener(new ng9(this, (byte) 3));
        frameLayout.addView(this.a, mgf.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        o0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == j38.e5) {
                this.b.f();
            } else if (i == j38.o5) {
                o0();
                this.b.f();
            }
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return qnf.a(new m30(this, (byte) 16), l8c.X5, l8c.A6, l8c.t6, l8c.c6, l8c.U6, l8c.v6, l8c.j7, l8c.Z5, l8c.a6, l8c.I6, l8c.J6, l8c.K6, l8c.L6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof rd0) {
            rd0 rd0Var = (rd0) view;
            if (rd0Var.n && !getUserConfig().p()) {
                showDialog(new z19((e) this, 4, true));
                return;
            }
            x57.e0(this.currentAccount).e2(rd0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof fm9) {
            fm9 fm9Var = (fm9) view;
            if (this.n == null) {
                oja[] ojaVarArr = new oja[1];
                pn pnVar = fm9Var.a;
                if (pnVar != null) {
                    pnVar.f();
                    fm9Var.b();
                    Rect rect = cn.Q;
                    rect.set(pnVar.getBounds());
                    i2 = (-(fm9Var.getHeight() - rect.centerY())) - cn.M(16.0f);
                    i = rect.centerX() - ((cn.q.x - cn.M(12.0f)) - ((int) Math.min(cn.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                dm9 dm9Var = new dm9(this, this, getParentActivity(), Integer.valueOf(i), fm9Var, ojaVarArr);
                String T = getMediaDataController().T();
                if (T != null && T.startsWith("animated_")) {
                    try {
                        dm9Var.setSelected(Long.valueOf(Long.parseLong(T.substring(9))));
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
                dm9Var.setRecentReactions(arrayList2);
                dm9Var.setSaveState(3);
                dm9Var.x(pnVar, fm9Var);
                em9 em9Var = new em9(this, dm9Var);
                this.n = em9Var;
                ojaVarArr[0] = em9Var;
                em9Var.showAsDropDown(fm9Var, 0, i2, 53);
                ojaVarArr[0].a();
            }
        }
    }

    public final void o0() {
        this.f = 2;
        this.c = true;
        if (hwc.h(this.currentAccount).p()) {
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
        qra qraVar = this.h;
        if (qraVar != null) {
            qraVar.a();
            this.h = null;
        }
        j38 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        qra qraVar2 = new qra(notificationCenter, this);
        qraVar2.b(j38.e5);
        qraVar2.b(j38.o5);
        this.h = qraVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        qra qraVar = this.h;
        if (qraVar != null) {
            qraVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
