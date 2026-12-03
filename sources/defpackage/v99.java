package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class v99 extends e implements zr7 {
    public lc9 a;
    public r99 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public gea h;
    public t99 n;

    public v99() {
        super(null);
        this.d = -1;
    }

    public static int c0(v99 v99Var) {
        return v99Var.currentAccount;
    }

    public static int d0(v99 v99Var) {
        return v99Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(of6.M0(2131746101, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        lc9 lc9Var = new lc9(context, null);
        this.a = lc9Var;
        lc9Var.y1();
        this.a.setSectionsDrawBackground(true);
        ((yd3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new u86());
        lc9 lc9Var2 = this.a;
        r99 r99Var = new r99(this, context);
        this.b = r99Var;
        lc9Var2.setAdapter(r99Var);
        this.a.setOnItemClickListener(new c99(this, (byte) 1));
        frameLayout.addView(this.a, sye.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        h0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ds7.Y4) {
                this.b.f();
            } else if (i == ds7.i5) {
                h0();
                this.b.f();
            }
        }
    }

    public final void g0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof ub0) {
            ub0 ub0Var = (ub0) view;
            if (ub0Var.n && !getUserConfig().p()) {
                showDialog(new cq8((e) this, 4, true));
                return;
            }
            gw6.d0(this.currentAccount).d2(ub0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof u99) {
            u99 u99Var = (u99) view;
            if (this.n == null) {
                n6a[] n6aVarArr = new n6a[1];
                bm bmVar = u99Var.a;
                if (bmVar != null) {
                    bmVar.f();
                    u99Var.b();
                    Rect rect = ol.Q;
                    rect.set(bmVar.getBounds());
                    i2 = (-(u99Var.getHeight() - rect.centerY())) - ol.M(16.0f);
                    i = rect.centerX() - ((ol.q.x - ol.M(12.0f)) - ((int) Math.min(ol.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                s99 s99Var = new s99(this, this, getParentActivity(), Integer.valueOf(i), u99Var, n6aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        s99Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                s99Var.setRecentReactions(arrayList2);
                s99Var.setSaveState(3);
                s99Var.y(bmVar, u99Var);
                t99 t99Var = new t99(this, s99Var);
                this.n = t99Var;
                n6aVarArr[0] = t99Var;
                t99Var.showAsDropDown(u99Var, 0, i2, 53);
                n6aVarArr[0].a();
            }
        }
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return u5f.a(new r10(this, (byte) 16), wtb.d6, wtb.G6, wtb.z6, wtb.i6, wtb.a7, wtb.B6, wtb.p7, wtb.f6, wtb.g6, wtb.O6, wtb.P6, wtb.Q6, wtb.R6);
    }

    public final void h0() {
        this.f = 2;
        this.c = true;
        if (xgc.h(this.currentAccount).p()) {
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
        gea geaVar = this.h;
        if (geaVar != null) {
            geaVar.a();
            this.h = null;
        }
        ds7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        gea geaVar2 = new gea(notificationCenter, this);
        geaVar2.b(ds7.Y4);
        geaVar2.b(ds7.i5);
        this.h = geaVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        gea geaVar = this.h;
        if (geaVar != null) {
            geaVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
