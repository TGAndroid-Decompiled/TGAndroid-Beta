package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f80 extends e implements ov7 {
    public e80 a;
    public e80 b;
    public e80 c;
    public e80 d;
    public e80 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public k7a r;

    public f80() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    public final int a0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((e80) arrayList.get(i)).b.f) {
                    return ((e80) arrayList.get(i)).e;
                }
                i++;
            } else {
                return this.n;
            }
        }
    }

    public final void b0(int i, boolean z) {
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        Fade fade = new Fade(1);
        fade.setDuration(150L);
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(changeBounds).addTransition(fade);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) f73.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                if (((e80) arrayList.get(i2)).e == i) {
                    c0((View) arrayList.get(i2), z);
                    return;
                }
                i2++;
            } else {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((e80) arrayList.get(i3)).d) {
                        this.f.removeView((View) arrayList.get(i3));
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                int size = arrayList.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        break;
                    } else if (i < ((e80) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    } else {
                        i4++;
                    }
                }
                ?? lb9Var = new lb9(getParentActivity(), null);
                lb9Var.d = true;
                lb9Var.e = i;
                lb9Var.c(ii6.a0("AutoDeleteAfterShort", null, 2131753858, ii6.c0(i * 60)), false, true);
                arrayList.add(size, lb9Var);
                this.f.addView((View) lb9Var, size);
                d0();
                c0(lb9Var, z);
                return;
            }
        }
    }

    public final void c0(View view, boolean z) {
        int i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) == view) {
                ((e80) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((e80) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (z && (i = ((e80) view).e) > 0) {
            o40.w(ii6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753843, ii6.c0(i * 60)), m41.b0(this), 2131624021, 36);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ii6.M0(2131753836, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(getParentActivity(), (byte) 9);
        k7a k7aVar = new k7a(getParentActivity(), u1Var, this.resourceProvider, true);
        this.r = k7aVar;
        k7aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        u1Var.setOrientation(1);
        this.r.addView(u1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        ycb ycbVar = new ycb(context, this.currentAccount);
        ycbVar.setStickerNum(10);
        frameLayout2.addView(ycbVar, j3f.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, j3f.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        gzb.h(eyb.X5, null, this.f);
        u1Var.addView(this.f, j3f.o(-1, -2));
        wl5 wl5Var = new wl5(getParentActivity());
        wl5Var.setText(ii6.M0(2131748305, null));
        this.f.addView(wl5Var);
        ?? lb9Var = new lb9(getParentActivity(), null);
        this.a = lb9Var;
        lb9Var.c(ii6.M0(2131744995, null), false, true);
        e80 e80Var = this.a;
        e80Var.e = 0;
        this.f.addView(e80Var);
        ?? lb9Var2 = new lb9(getParentActivity(), null);
        this.b = lb9Var2;
        lb9Var2.c(ii6.M0(2131753861, null), false, true);
        e80 e80Var2 = this.b;
        e80Var2.e = 1440;
        this.f.addView(e80Var2);
        ?? lb9Var3 = new lb9(getParentActivity(), null);
        this.c = lb9Var3;
        lb9Var3.c(ii6.M0(2131753859, null), false, true);
        e80 e80Var3 = this.c;
        e80Var3.e = 10080;
        this.f.addView(e80Var3);
        ?? lb9Var4 = new lb9(getParentActivity(), null);
        this.d = lb9Var4;
        lb9Var4.c(ii6.M0(2131753860, null), false, true);
        e80 e80Var4 = this.d;
        e80Var4.e = 44640;
        this.f.addView(e80Var4);
        ?? lb9Var5 = new lb9(getParentActivity(), null);
        this.e = lb9Var5;
        lb9Var5.c(ii6.M0(2131745168, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        e80 e80Var5 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(e80Var5);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        d0();
        ovb ovbVar = new ovb(12, this.resourceProvider, context);
        ovbVar.setText(bm.Q2(ii6.M0(2131749274, null), -1, 0, new p1(this, (byte) 6), null));
        u1Var.addView(ovbVar, j3f.o(-1, -2));
        b0(this.n, false);
        return this.fragmentView;
    }

    public final void d0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = eyb.X5;
                int v0 = eyb.v0(null, i2, false);
                int i3 = eyb.c6;
                gzb.R((View) arrayList.get(i), eyb.d0(v0, eyb.v0(null, i3, false)), gzb.M(i2), gzb.M(i3), null);
                ((e80) arrayList.get(i)).setOnClickListener(new k1(this, (byte) 14));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final k7a getScrollViewForSimpleGlass() {
        return this.r;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        int i = getUserConfig().q0;
        this.n = i;
        if (i < 0) {
            this.n = 0;
        }
        getUserConfig().s();
        getNotificationCenter().b(this, sv7.x5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, sv7.x5);
    }

    @Override
    public final void onPause() {
        super.onPause();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((e80) arrayList.get(i)).b.f) {
                    if (((e80) arrayList.get(i)).e != this.n) {
                        this.n = ((e80) arrayList.get(i)).e;
                        TLRPC.TL_messages_setDefaultHistoryTTL tL_messages_setDefaultHistoryTTL = new TLRPC.TL_messages_setDefaultHistoryTTL();
                        tL_messages_setDefaultHistoryTTL.period = ((e80) arrayList.get(i)).e * 60;
                        getConnectionsManager().sendRequest(tL_messages_setDefaultHistoryTTL, new Object());
                        getUserConfig().q0 = this.n;
                        sv7.f(this.currentAccount).k(sv7.x5, new Object[0]);
                        return;
                    }
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
