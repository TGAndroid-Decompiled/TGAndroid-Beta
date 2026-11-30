package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b89 extends e implements hq7 {
    public ra9 a;
    public x79 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public nca h;
    public z79 n;

    public b89() {
        super(null);
        this.d = -1;
    }

    public static int b0(b89 b89Var) {
        return b89Var.currentAccount;
    }

    public static int c0(b89 b89Var) {
        return b89Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(xd6.M0(2131746106, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        ra9 ra9Var = new ra9(context, null);
        this.a = ra9Var;
        ra9Var.u1();
        this.a.setSectionsDrawBackground(true);
        ((lc3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new e76());
        ra9 ra9Var2 = this.a;
        x79 x79Var = new x79(this, context);
        this.b = x79Var;
        ra9Var2.setAdapter(x79Var);
        this.a.setOnItemClickListener(new h79(this, (byte) 1));
        frameLayout.addView(this.a, rwe.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        g0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == lq7.Y4) {
                this.b.f();
            } else if (i == lq7.i5) {
                g0();
                this.b.f();
            }
        }
    }

    public final void f0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof xa0) {
            xa0 xa0Var = (xa0) view;
            if (xa0Var.n && !getUserConfig().p()) {
                showDialog(new io8((e) this, 4, true));
                return;
            }
            qu6.d0(this.currentAccount).d2(xa0Var.f.reaction);
            this.a.getAdapter().l(0, this.a.getAdapter().b());
        } else if (view instanceof a89) {
            a89 a89Var = (a89) view;
            if (this.n == null) {
                v4a[] v4aVarArr = new v4a[1];
                ul ulVar = a89Var.a;
                if (ulVar != null) {
                    ulVar.f();
                    a89Var.b();
                    Rect rect = hl.Q;
                    rect.set(ulVar.getBounds());
                    i2 = (-(a89Var.getHeight() - rect.centerY())) - hl.M(16.0f);
                    i = rect.centerX() - ((hl.q.x - hl.M(12.0f)) - ((int) Math.min(hl.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                y79 y79Var = new y79(this, this, getParentActivity(), Integer.valueOf(i), a89Var, v4aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        y79Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                y79Var.setRecentReactions(arrayList2);
                y79Var.setSaveState(3);
                y79Var.y(ulVar, a89Var);
                z79 z79Var = new z79(this, y79Var);
                this.n = z79Var;
                v4aVarArr[0] = z79Var;
                z79Var.showAsDropDown(a89Var, 0, i2, 53);
                v4aVarArr[0].a();
            }
        }
    }

    public final void g0() {
        this.f = 2;
        this.c = true;
        if (wec.h(this.currentAccount).p()) {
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
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return s3f.a(new t00(this, (byte) 16), xrb.d6, xrb.G6, xrb.z6, xrb.i6, xrb.a7, xrb.B6, xrb.p7, xrb.f6, xrb.g6, xrb.O6, xrb.P6, xrb.Q6, xrb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        nca ncaVar = this.h;
        if (ncaVar != null) {
            ncaVar.a();
            this.h = null;
        }
        lq7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        nca ncaVar2 = new nca(notificationCenter, this);
        ncaVar2.b(lq7.Y4);
        ncaVar2.b(lq7.i5);
        this.h = ncaVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nca ncaVar = this.h;
        if (ncaVar != null) {
            ncaVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
