package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class c79 extends e implements kp7 {
    public u99 a;
    public y69 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public nba h;
    public a79 n;

    public c79() {
        super(null);
        this.d = -1;
    }

    public static int c0(c79 c79Var) {
        return c79Var.currentAccount;
    }

    public static int d0(c79 c79Var) {
        return c79Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(nd6.M0(2131746082, null));
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        u99 u99Var = new u99(context, null);
        this.a = u99Var;
        u99Var.t1();
        this.a.setSectionsDrawBackground(true);
        ((hd3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new v66());
        u99 u99Var2 = this.a;
        y69 y69Var = new y69(this, context);
        this.b = y69Var;
        u99Var2.setAdapter(y69Var);
        this.a.setOnItemClickListener(new u59(this, (byte) 2));
        frameLayout.addView(this.a, dve.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        h0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == op7.Y4) {
                this.b.f();
            } else if (i == op7.i5) {
                h0();
                this.b.f();
            }
        }
    }

    public final void g0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof xb0) {
            xb0 xb0Var = (xb0) view;
            if (xb0Var.n && !getUserConfig().p()) {
                showDialog(new jn8((e) this, 4, true));
                return;
            }
            iu6.d0(this.currentAccount).d2(xb0Var.f.reaction);
            this.a.getAdapter().l(0, this.a.getAdapter().b());
        } else if (view instanceof b79) {
            b79 b79Var = (b79) view;
            if (this.n == null) {
                w3a[] w3aVarArr = new w3a[1];
                um umVar = b79Var.a;
                if (umVar != null) {
                    umVar.f();
                    b79Var.b();
                    Rect rect = hm.Q;
                    rect.set(umVar.getBounds());
                    i2 = (-(b79Var.getHeight() - rect.centerY())) - hm.L(16.0f);
                    i = rect.centerX() - ((hm.q.x - hm.L(12.0f)) - ((int) Math.min(hm.L(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                z69 z69Var = new z69(this, this, getParentActivity(), Integer.valueOf(i), b79Var, w3aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        z69Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                z69Var.setRecentReactions(arrayList2);
                z69Var.setSaveState(3);
                z69Var.y(umVar, b79Var);
                a79 a79Var = new a79(this, z69Var);
                this.n = a79Var;
                w3aVarArr[0] = a79Var;
                a79Var.showAsDropDown(b79Var, 0, i2, 53);
                w3aVarArr[0].a();
            }
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return j2f.a(new t10(this, (byte) 16), brb.d6, brb.G6, brb.z6, brb.i6, brb.a7, brb.B6, brb.p7, brb.f6, brb.g6, brb.O6, brb.P6, brb.Q6, brb.R6);
    }

    public final void h0() {
        this.f = 2;
        this.c = true;
        if (aec.h(this.currentAccount).p()) {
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
        nba nbaVar = this.h;
        if (nbaVar != null) {
            nbaVar.a();
            this.h = null;
        }
        op7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        nba nbaVar2 = new nba(notificationCenter, this);
        nbaVar2.b(op7.Y4);
        nbaVar2.b(op7.i5);
        this.h = nbaVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nba nbaVar = this.h;
        if (nbaVar != null) {
            nbaVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
