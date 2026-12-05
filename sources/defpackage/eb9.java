package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class eb9 extends e implements nt7 {
    public td9 a;
    public ab9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public ofa h;
    public cb9 n;

    public eb9() {
        super(null);
        this.d = -1;
    }

    public static int c0(eb9 eb9Var) {
        return eb9Var.currentAccount;
    }

    public static int d0(eb9 eb9Var) {
        return eb9Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ag6.M0(2131746061, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        td9 td9Var = new td9(context, null);
        this.a = td9Var;
        td9Var.x1();
        this.a.setSectionsDrawBackground(true);
        ((yd3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new g96());
        td9 td9Var2 = this.a;
        ab9 ab9Var = new ab9(this, context);
        this.b = ab9Var;
        td9Var2.setAdapter(ab9Var);
        this.a.setOnItemClickListener(new la9(this, (byte) 1));
        frameLayout.addView(this.a, j0f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        h0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == rt7.a5) {
                this.b.f();
            } else if (i == rt7.k5) {
                h0();
                this.b.f();
            }
        }
    }

    public final void g0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof vb0) {
            vb0 vb0Var = (vb0) view;
            if (vb0Var.n && !getUserConfig().p()) {
                showDialog(new mr8((e) this, 4, true));
                return;
            }
            sw6.d0(this.currentAccount).d2(vb0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof db9) {
            db9 db9Var = (db9) view;
            if (this.n == null) {
                w7a[] w7aVarArr = new w7a[1];
                cm cmVar = db9Var.a;
                if (cmVar != null) {
                    cmVar.f();
                    db9Var.b();
                    Rect rect = pl.Q;
                    rect.set(cmVar.getBounds());
                    i2 = (-(db9Var.getHeight() - rect.centerY())) - pl.M(16.0f);
                    i = rect.centerX() - ((pl.q.x - pl.M(12.0f)) - ((int) Math.min(pl.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                bb9 bb9Var = new bb9(this, this, getParentActivity(), Integer.valueOf(i), db9Var, w7aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        bb9Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                bb9Var.setRecentReactions(arrayList2);
                bb9Var.setSaveState(3);
                bb9Var.y(cmVar, db9Var);
                cb9 cb9Var = new cb9(this, bb9Var);
                this.n = cb9Var;
                w7aVarArr[0] = cb9Var;
                cb9Var.showAsDropDown(db9Var, 0, i2, 53);
                w7aVarArr[0].a();
            }
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return m7f.a(new s10(this, (byte) 16), lvb.d6, lvb.G6, lvb.z6, lvb.i6, lvb.a7, lvb.B6, lvb.p7, lvb.f6, lvb.g6, lvb.O6, lvb.P6, lvb.Q6, lvb.R6);
    }

    public final void h0() {
        this.f = 2;
        this.c = true;
        if (nic.h(this.currentAccount).p()) {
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
        ofa ofaVar = this.h;
        if (ofaVar != null) {
            ofaVar.a();
            this.h = null;
        }
        rt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        ofa ofaVar2 = new ofa(notificationCenter, this);
        ofaVar2.b(rt7.a5);
        ofaVar2.b(rt7.k5);
        this.h = ofaVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ofa ofaVar = this.h;
        if (ofaVar != null) {
            ofaVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
