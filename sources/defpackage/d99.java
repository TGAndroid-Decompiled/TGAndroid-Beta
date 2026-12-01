package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d99 extends e implements jr7 {
    public tb9 a;
    public z89 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public rda h;
    public b99 n;

    public d99() {
        super(null);
        this.d = -1;
    }

    public static int b0(d99 d99Var) {
        return d99Var.currentAccount;
    }

    public static int c0(d99 d99Var) {
        return d99Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ve6.M0(2131746106, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        tb9 tb9Var = new tb9(context, null);
        this.a = tb9Var;
        tb9Var.x1();
        this.a.setSectionsDrawBackground(true);
        ((fd3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new b86());
        tb9 tb9Var2 = this.a;
        z89 z89Var = new z89(this, context);
        this.b = z89Var;
        tb9Var2.setAdapter(z89Var);
        this.a.setOnItemClickListener(new k89(this, (byte) 1));
        frameLayout.addView(this.a, uxe.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        g0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == nr7.Y4) {
                this.b.f();
            } else if (i == nr7.i5) {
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
                showDialog(new np8((e) this, 4, true));
                return;
            }
            ov6.d0(this.currentAccount).d2(hb0Var.f.reaction);
            this.a.getAdapter().l(0, this.a.getAdapter().b());
        } else if (view instanceof c99) {
            c99 c99Var = (c99) view;
            if (this.n == null) {
                x5a[] x5aVarArr = new x5a[1];
                tl tlVar = c99Var.a;
                if (tlVar != null) {
                    tlVar.f();
                    c99Var.b();
                    Rect rect = gl.Q;
                    rect.set(tlVar.getBounds());
                    i2 = (-(c99Var.getHeight() - rect.centerY())) - gl.M(16.0f);
                    i = rect.centerX() - ((gl.q.x - gl.M(12.0f)) - ((int) Math.min(gl.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                a99 a99Var = new a99(this, this, getParentActivity(), Integer.valueOf(i), c99Var, x5aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        a99Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                a99Var.setRecentReactions(arrayList2);
                a99Var.setSaveState(3);
                a99Var.y(tlVar, c99Var);
                b99 b99Var = new b99(this, a99Var);
                this.n = b99Var;
                x5aVarArr[0] = b99Var;
                b99Var.showAsDropDown(c99Var, 0, i2, 53);
                x5aVarArr[0].a();
            }
        }
    }

    public final void g0() {
        this.f = 2;
        this.c = true;
        if (bgc.h(this.currentAccount).p()) {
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
    public final tb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return v4f.a(new e10(this, (byte) 16), ctb.d6, ctb.G6, ctb.z6, ctb.i6, ctb.a7, ctb.B6, ctb.p7, ctb.f6, ctb.g6, ctb.O6, ctb.P6, ctb.Q6, ctb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        rda rdaVar = this.h;
        if (rdaVar != null) {
            rdaVar.a();
            this.h = null;
        }
        nr7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        rda rdaVar2 = new rda(notificationCenter, this);
        rdaVar2.b(nr7.Y4);
        rdaVar2.b(nr7.i5);
        this.h = rdaVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rda rdaVar = this.h;
        if (rdaVar != null) {
            rdaVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
