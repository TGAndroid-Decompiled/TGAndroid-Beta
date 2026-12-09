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
public final class e80 extends e implements zu7 {
    public d80 a;
    public d80 b;
    public d80 c;
    public d80 d;
    public d80 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public k6a r;

    public e80() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    public final int Z() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((d80) arrayList.get(i)).b.f) {
                    return ((d80) arrayList.get(i)).e;
                }
                i++;
            } else {
                return this.n;
            }
        }
    }

    public final void a0(int i, boolean z) {
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        Fade fade = new Fade(1);
        fade.setDuration(150L);
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(changeBounds).addTransition(fade);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) t63.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                if (((d80) arrayList.get(i2)).e == i) {
                    b0((View) arrayList.get(i2), z);
                    return;
                }
                i2++;
            } else {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((d80) arrayList.get(i3)).d) {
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
                    } else if (i < ((d80) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    } else {
                        i4++;
                    }
                }
                ?? pa9Var = new pa9(getParentActivity(), null);
                pa9Var.d = true;
                pa9Var.e = i;
                pa9Var.c(kh6.a0("AutoDeleteAfterShort", null, 2131753857, kh6.c0(i * 60)), false, true);
                arrayList.add(size, pa9Var);
                this.f.addView((View) pa9Var, size);
                c0();
                b0(pa9Var, z);
                return;
            }
        }
    }

    public final void b0(View view, boolean z) {
        int i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) == view) {
                ((d80) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((d80) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (z && (i = ((d80) view).e) > 0) {
            k10.v(kh6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753842, kh6.c0(i * 60)), m41.b0(this), 2131624021, 36);
        }
    }

    public final void c0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = nwb.d6;
                int x0 = nwb.x0(null, i2, false);
                int i3 = nwb.i6;
                lxb.R((View) arrayList.get(i), nwb.g0(x0, nwb.x0(null, i3, false)), lxb.M(i2), lxb.M(i3), null);
                ((d80) arrayList.get(i)).setOnClickListener(new k1(this, (byte) 14));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(kh6.M0(2131753835, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(getParentActivity(), (byte) 9);
        k6a k6aVar = new k6a(getParentActivity(), u1Var, this.resourceProvider, true);
        this.r = k6aVar;
        k6aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        u1Var.setOrientation(1);
        this.r.addView(u1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        lbb lbbVar = new lbb(context, this.currentAccount);
        lbbVar.setStickerNum(10);
        frameLayout2.addView(lbbVar, k1f.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, k1f.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        lxb.h(nwb.d6, null, this.f);
        u1Var.addView(this.f, k1f.o(-1, -2));
        zk5 zk5Var = new zk5(getParentActivity());
        zk5Var.setText(kh6.M0(2131748322, null));
        this.f.addView(zk5Var);
        ?? pa9Var = new pa9(getParentActivity(), null);
        this.a = pa9Var;
        pa9Var.c(kh6.M0(2131745025, null), false, true);
        d80 d80Var = this.a;
        d80Var.e = 0;
        this.f.addView(d80Var);
        ?? pa9Var2 = new pa9(getParentActivity(), null);
        this.b = pa9Var2;
        pa9Var2.c(kh6.M0(2131753860, null), false, true);
        d80 d80Var2 = this.b;
        d80Var2.e = 1440;
        this.f.addView(d80Var2);
        ?? pa9Var3 = new pa9(getParentActivity(), null);
        this.c = pa9Var3;
        pa9Var3.c(kh6.M0(2131753858, null), false, true);
        d80 d80Var3 = this.c;
        d80Var3.e = 10080;
        this.f.addView(d80Var3);
        ?? pa9Var4 = new pa9(getParentActivity(), null);
        this.d = pa9Var4;
        pa9Var4.c(kh6.M0(2131753859, null), false, true);
        d80 d80Var4 = this.d;
        d80Var4.e = 44640;
        this.f.addView(d80Var4);
        ?? pa9Var5 = new pa9(getParentActivity(), null);
        this.e = pa9Var5;
        pa9Var5.c(kh6.M0(2131745198, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        d80 d80Var5 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(d80Var5);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        c0();
        wtb wtbVar = new wtb(12, this.resourceProvider, context);
        wtbVar.setText(bm.Q2(kh6.M0(2131749291, null), -1, 0, new p1(this, (byte) 6), null));
        u1Var.addView(wtbVar, k1f.o(-1, -2));
        a0(this.n, false);
        return this.fragmentView;
    }

    @Override
    public final k6a getScrollViewForSimpleGlass() {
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
        getNotificationCenter().b(this, dv7.x5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.x5);
    }

    @Override
    public final void onPause() {
        super.onPause();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((d80) arrayList.get(i)).b.f) {
                    if (((d80) arrayList.get(i)).e != this.n) {
                        this.n = ((d80) arrayList.get(i)).e;
                        TLRPC.TL_messages_setDefaultHistoryTTL tL_messages_setDefaultHistoryTTL = new TLRPC.TL_messages_setDefaultHistoryTTL();
                        tL_messages_setDefaultHistoryTTL.period = ((d80) arrayList.get(i)).e * 60;
                        getConnectionsManager().sendRequest(tL_messages_setDefaultHistoryTTL, new Object());
                        getUserConfig().q0 = this.n;
                        dv7.f(this.currentAccount).k(dv7.x5, new Object[0]);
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
