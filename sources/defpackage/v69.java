package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class v69 extends e implements ap7 {
    public l99 a;
    public r69 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public hba h;
    public t69 n;

    public v69() {
        super(null);
        this.d = -1;
    }

    public static int a0(v69 v69Var) {
        return v69Var.currentAccount;
    }

    public static int b0(v69 v69Var) {
        return v69Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(sc6.M0(2131746106, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        l99 l99Var = new l99(context, null);
        this.a = l99Var;
        l99Var.u1();
        this.a.setSectionsDrawBackground(true);
        ((ic3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new a66());
        l99 l99Var2 = this.a;
        r69 r69Var = new r69(this, context);
        this.b = r69Var;
        l99Var2.setAdapter(r69Var);
        this.a.setOnItemClickListener(new b69(this, (byte) 1));
        frameLayout.addView(this.a, que.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        f0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ep7.Y4) {
                this.b.f();
            } else if (i == ep7.i5) {
                f0();
                this.b.f();
            }
        }
    }

    public final void e0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof xa0) {
            xa0 xa0Var = (xa0) view;
            if (xa0Var.n && !getUserConfig().p()) {
                showDialog(new an8((e) this, 4, true));
                return;
            }
            ot6.d0(this.currentAccount).d2(xa0Var.f.reaction);
            this.a.getAdapter().l(0, this.a.getAdapter().b());
        } else if (view instanceof u69) {
            u69 u69Var = (u69) view;
            if (this.n == null) {
                o3a[] o3aVarArr = new o3a[1];
                tl tlVar = u69Var.a;
                if (tlVar != null) {
                    tlVar.f();
                    u69Var.b();
                    Rect rect = gl.Q;
                    rect.set(tlVar.getBounds());
                    i2 = (-(u69Var.getHeight() - rect.centerY())) - gl.M(16.0f);
                    i = rect.centerX() - ((gl.q.x - gl.M(12.0f)) - ((int) Math.min(gl.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                s69 s69Var = new s69(this, this, getParentActivity(), Integer.valueOf(i), u69Var, o3aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        s69Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                s69Var.setRecentReactions(arrayList2);
                s69Var.setSaveState(3);
                s69Var.y(tlVar, u69Var);
                t69 t69Var = new t69(this, s69Var);
                this.n = t69Var;
                o3aVarArr[0] = t69Var;
                t69Var.showAsDropDown(u69Var, 0, i2, 53);
                o3aVarArr[0].a();
            }
        }
    }

    public final void f0() {
        this.f = 2;
        this.c = true;
        if (pdc.h(this.currentAccount).p()) {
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
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return x1f.a(new t00(this, (byte) 16), pqb.d6, pqb.G6, pqb.z6, pqb.i6, pqb.a7, pqb.B6, pqb.p7, pqb.f6, pqb.g6, pqb.O6, pqb.P6, pqb.Q6, pqb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        hba hbaVar = this.h;
        if (hbaVar != null) {
            hbaVar.a();
            this.h = null;
        }
        ep7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        hba hbaVar2 = new hba(notificationCenter, this);
        hbaVar2.b(ep7.Y4);
        hbaVar2.b(ep7.i5);
        this.h = hbaVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hba hbaVar = this.h;
        if (hbaVar != null) {
            hbaVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
