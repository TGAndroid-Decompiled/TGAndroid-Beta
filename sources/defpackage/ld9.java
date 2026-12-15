package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ld9 extends e implements kv7 {
    public ag9 a;
    public hd9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public f9d h;
    public jd9 n;

    public ld9() {
        super(null);
        this.d = -1;
    }

    public static int d0(ld9 ld9Var) {
        return ld9Var.currentAccount;
    }

    public static int e0(ld9 ld9Var) {
        return ld9Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(fi6.M0(2131746029, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        ag9 ag9Var = new ag9(context, null);
        this.a = ag9Var;
        ag9Var.y1();
        this.a.setSectionsDrawBackground(true);
        ((ve3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new lb6());
        ag9 ag9Var2 = this.a;
        hd9 hd9Var = new hd9(this, context);
        this.b = hd9Var;
        ag9Var2.setAdapter(hd9Var);
        this.a.setOnItemClickListener(new dc9(this, (byte) 2));
        frameLayout.addView(this.a, x2f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        i0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ov7.a5) {
                this.b.f();
            } else if (i == ov7.k5) {
                i0();
                this.b.f();
            }
        }
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return z9f.a(new b20(this, (byte) 16), vxb.X5, vxb.A6, vxb.t6, vxb.c6, vxb.U6, vxb.v6, vxb.j7, vxb.Z5, vxb.a6, vxb.I6, vxb.J6, vxb.K6, vxb.L6);
    }

    public final void h0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof gc0) {
            gc0 gc0Var = (gc0) view;
            if (gc0Var.n && !getUserConfig().p()) {
                showDialog(new ot8((e) this, 4, true));
                return;
            }
            my6.d0(this.currentAccount).d2(gc0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof kd9) {
            kd9 kd9Var = (kd9) view;
            if (this.n == null) {
                y9a[] y9aVarArr = new y9a[1];
                om omVar = kd9Var.a;
                if (omVar != null) {
                    omVar.f();
                    kd9Var.b();
                    Rect rect = bm.Q;
                    rect.set(omVar.getBounds());
                    i2 = (-(kd9Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                    i = rect.centerX() - ((bm.q.x - bm.M(12.0f)) - ((int) Math.min(bm.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                id9 id9Var = new id9(this, this, getParentActivity(), Integer.valueOf(i), kd9Var, y9aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        id9Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                id9Var.setRecentReactions(arrayList2);
                id9Var.setSaveState(3);
                id9Var.y(omVar, kd9Var);
                jd9 jd9Var = new jd9(this, id9Var);
                this.n = jd9Var;
                y9aVarArr[0] = jd9Var;
                jd9Var.showAsDropDown(kd9Var, 0, i2, 53);
                y9aVarArr[0].a();
            }
        }
    }

    public final void i0() {
        this.f = 2;
        this.c = true;
        if (wkc.h(this.currentAccount).p()) {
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
        f9d f9dVar = this.h;
        if (f9dVar != null) {
            f9dVar.a();
            this.h = null;
        }
        ov7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        f9d f9dVar2 = new f9d(notificationCenter, this);
        f9dVar2.b(ov7.a5);
        f9dVar2.b(ov7.k5);
        this.h = f9dVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        f9d f9dVar = this.h;
        if (f9dVar != null) {
            f9dVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
