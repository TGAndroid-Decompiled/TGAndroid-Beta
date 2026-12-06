package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nb9 extends e implements ut7 {
    public ce9 a;
    public jb9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public zfa h;
    public lb9 n;

    public nb9() {
        super(null);
        this.d = -1;
    }

    public static int c0(nb9 nb9Var) {
        return nb9Var.currentAccount;
    }

    public static int d0(nb9 nb9Var) {
        return nb9Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(fg6.M0(2131746062, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        ce9 ce9Var = new ce9(context, null);
        this.a = ce9Var;
        ce9Var.y1();
        this.a.setSectionsDrawBackground(true);
        ((ee3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new l96());
        ce9 ce9Var2 = this.a;
        jb9 jb9Var = new jb9(this, context);
        this.b = jb9Var;
        ce9Var2.setAdapter(jb9Var);
        this.a.setOnItemClickListener(new ua9(this, (byte) 1));
        frameLayout.addView(this.a, n0f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        h0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == yt7.a5) {
                this.b.f();
            } else if (i == yt7.k5) {
                h0();
                this.b.f();
            }
        }
    }

    public final void g0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof ac0) {
            ac0 ac0Var = (ac0) view;
            if (ac0Var.n && !getUserConfig().p()) {
                showDialog(new tr8((e) this, 4, true));
                return;
            }
            yw6.d0(this.currentAccount).d2(ac0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof mb9) {
            mb9 mb9Var = (mb9) view;
            if (this.n == null) {
                h8a[] h8aVarArr = new h8a[1];
                hm hmVar = mb9Var.a;
                if (hmVar != null) {
                    hmVar.f();
                    mb9Var.b();
                    Rect rect = ul.Q;
                    rect.set(hmVar.getBounds());
                    i2 = (-(mb9Var.getHeight() - rect.centerY())) - ul.M(16.0f);
                    i = rect.centerX() - ((ul.q.x - ul.M(12.0f)) - ((int) Math.min(ul.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                kb9 kb9Var = new kb9(this, this, getParentActivity(), Integer.valueOf(i), mb9Var, h8aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        kb9Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                kb9Var.setRecentReactions(arrayList2);
                kb9Var.setSaveState(3);
                kb9Var.y(hmVar, mb9Var);
                lb9 lb9Var = new lb9(this, kb9Var);
                this.n = lb9Var;
                h8aVarArr[0] = lb9Var;
                lb9Var.showAsDropDown(mb9Var, 0, i2, 53);
                h8aVarArr[0].a();
            }
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return r7f.a(new x10(this, (byte) 16), svb.d6, svb.G6, svb.z6, svb.i6, svb.a7, svb.B6, svb.p7, svb.f6, svb.g6, svb.O6, svb.P6, svb.Q6, svb.R6);
    }

    public final void h0() {
        this.f = 2;
        this.c = true;
        if (uic.h(this.currentAccount).p()) {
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
        zfa zfaVar = this.h;
        if (zfaVar != null) {
            zfaVar.a();
            this.h = null;
        }
        yt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zfa zfaVar2 = new zfa(notificationCenter, this);
        zfaVar2.b(yt7.a5);
        zfaVar2.b(yt7.k5);
        this.h = zfaVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        zfa zfaVar = this.h;
        if (zfaVar != null) {
            zfaVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
