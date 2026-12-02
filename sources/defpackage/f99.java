package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f99 extends e implements kr7 {
    public ub9 a;
    public b99 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public sda h;
    public d99 n;

    public f99() {
        super(null);
        this.d = -1;
    }

    public static int c0(f99 f99Var) {
        return f99Var.currentAccount;
    }

    public static int d0(f99 f99Var) {
        return f99Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ue6.M0(2131746101, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        ub9 ub9Var = new ub9(context, null);
        this.a = ub9Var;
        ub9Var.x1();
        this.a.setSectionsDrawBackground(true);
        ((fd3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new a86());
        ub9 ub9Var2 = this.a;
        b99 b99Var = new b99(this, context);
        this.b = b99Var;
        ub9Var2.setAdapter(b99Var);
        this.a.setOnItemClickListener(new l89(this, (byte) 1));
        frameLayout.addView(this.a, vxe.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        h0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == or7.Y4) {
                this.b.f();
            } else if (i == or7.i5) {
                h0();
                this.b.f();
            }
        }
    }

    public final void g0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof hb0) {
            hb0 hb0Var = (hb0) view;
            if (hb0Var.n && !getUserConfig().p()) {
                showDialog(new op8((e) this, 4, true));
                return;
            }
            nv6.d0(this.currentAccount).d2(hb0Var.f.reaction);
            this.a.getAdapter().l(0, this.a.getAdapter().b());
        } else if (view instanceof e99) {
            e99 e99Var = (e99) view;
            if (this.n == null) {
                y5a[] y5aVarArr = new y5a[1];
                tl tlVar = e99Var.a;
                if (tlVar != null) {
                    tlVar.f();
                    e99Var.b();
                    Rect rect = gl.Q;
                    rect.set(tlVar.getBounds());
                    i2 = (-(e99Var.getHeight() - rect.centerY())) - gl.M(16.0f);
                    i = rect.centerX() - ((gl.q.x - gl.M(12.0f)) - ((int) Math.min(gl.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                c99 c99Var = new c99(this, this, getParentActivity(), Integer.valueOf(i), e99Var, y5aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        c99Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                c99Var.setRecentReactions(arrayList2);
                c99Var.setSaveState(3);
                c99Var.y(tlVar, e99Var);
                d99 d99Var = new d99(this, c99Var);
                this.n = d99Var;
                y5aVarArr[0] = d99Var;
                d99Var.showAsDropDown(e99Var, 0, i2, 53);
                y5aVarArr[0].a();
            }
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return w4f.a(new e10(this, (byte) 16), etb.d6, etb.G6, etb.z6, etb.i6, etb.a7, etb.B6, etb.p7, etb.f6, etb.g6, etb.O6, etb.P6, etb.Q6, etb.R6);
    }

    public final void h0() {
        this.f = 2;
        this.c = true;
        if (dgc.h(this.currentAccount).p()) {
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
        sda sdaVar = this.h;
        if (sdaVar != null) {
            sdaVar.a();
            this.h = null;
        }
        or7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        sda sdaVar2 = new sda(notificationCenter, this);
        sdaVar2.b(or7.Y4);
        sdaVar2.b(or7.i5);
        this.h = sdaVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sda sdaVar = this.h;
        if (sdaVar != null) {
            sdaVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
