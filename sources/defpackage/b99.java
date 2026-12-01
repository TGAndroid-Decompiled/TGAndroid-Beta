package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b99 extends e implements gr7 {
    public qb9 a;
    public x89 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public oda h;
    public z89 n;

    public b99() {
        super(null);
        this.d = -1;
    }

    public static int b0(b99 b99Var) {
        return b99Var.currentAccount;
    }

    public static int c0(b99 b99Var) {
        return b99Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ue6.M0(2131746106, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new is8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        qb9 qb9Var = new qb9(context, null);
        this.a = qb9Var;
        qb9Var.x1();
        this.a.setSectionsDrawBackground(true);
        ((fd3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new a86());
        qb9 qb9Var2 = this.a;
        x89 x89Var = new x89(this, context);
        this.b = x89Var;
        qb9Var2.setAdapter(x89Var);
        this.a.setOnItemClickListener(new h89(this, (byte) 1));
        frameLayout.addView(this.a, rxe.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        g0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == kr7.Y4) {
                this.b.f();
            } else if (i == kr7.i5) {
                g0();
                this.b.f();
            }
        }
    }

    public final void f0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof hb0) {
            hb0 hb0Var = (hb0) view;
            if (hb0Var.n && !getUserConfig().p()) {
                showDialog(new kp8((e) this, 4, true));
                return;
            }
            nv6.d0(this.currentAccount).d2(hb0Var.f.reaction);
            this.a.getAdapter().l(0, this.a.getAdapter().b());
        } else if (view instanceof a99) {
            a99 a99Var = (a99) view;
            if (this.n == null) {
                u5a[] u5aVarArr = new u5a[1];
                tl tlVar = a99Var.a;
                if (tlVar != null) {
                    tlVar.f();
                    a99Var.b();
                    Rect rect = gl.Q;
                    rect.set(tlVar.getBounds());
                    i2 = (-(a99Var.getHeight() - rect.centerY())) - gl.M(16.0f);
                    i = rect.centerX() - ((gl.q.x - gl.M(12.0f)) - ((int) Math.min(gl.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                y89 y89Var = new y89(this, this, getParentActivity(), Integer.valueOf(i), a99Var, u5aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        y89Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                y89Var.setRecentReactions(arrayList2);
                y89Var.setSaveState(3);
                y89Var.y(tlVar, a99Var);
                z89 z89Var = new z89(this, y89Var);
                this.n = z89Var;
                u5aVarArr[0] = z89Var;
                z89Var.showAsDropDown(a99Var, 0, i2, 53);
                u5aVarArr[0].a();
            }
        }
    }

    public final void g0() {
        this.f = 2;
        this.c = true;
        if (yfc.h(this.currentAccount).p()) {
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
    public final qb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return s4f.a(new e10(this, (byte) 16), zsb.d6, zsb.G6, zsb.z6, zsb.i6, zsb.a7, zsb.B6, zsb.p7, zsb.f6, zsb.g6, zsb.O6, zsb.P6, zsb.Q6, zsb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        oda odaVar = this.h;
        if (odaVar != null) {
            odaVar.a();
            this.h = null;
        }
        kr7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        oda odaVar2 = new oda(notificationCenter, this);
        odaVar2.b(kr7.Y4);
        odaVar2.b(kr7.i5);
        this.h = odaVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        oda odaVar = this.h;
        if (odaVar != null) {
            odaVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
