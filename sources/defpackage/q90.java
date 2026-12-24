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
import org.telegram.tlgen.TLMethod_messages_setDefaultHistoryTTL;
import org.telegram.ui.ActionBar.e;
public final class q90 extends e implements f38 {
    public p90 a;
    public p90 b;
    public p90 c;
    public p90 d;
    public p90 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public sga r;

    public q90() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131753804, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(getParentActivity(), (byte) 9);
        sga sgaVar = new sga(getParentActivity(), t1Var, this.resourceProvider, true);
        this.r = sgaVar;
        sgaVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        t1Var.setOrientation(1);
        this.r.addView(t1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        pmb pmbVar = new pmb(context, this.currentAccount);
        pmbVar.setStickerNum(10);
        frameLayout2.addView(pmbVar, mgf.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        t1Var.addView(frameLayout2, mgf.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        n9c.h(l8c.X5, null, this.f);
        t1Var.addView(this.f, mgf.o(-1, -2));
        xr5 xr5Var = new xr5(getParentActivity());
        xr5Var.setText(xo6.M0(2131748223, null));
        this.f.addView(xr5Var);
        ?? ck9Var = new ck9(getParentActivity(), null);
        this.a = ck9Var;
        ck9Var.c(xo6.M0(2131744914, null), false, true);
        p90 p90Var = this.a;
        p90Var.e = 0;
        this.f.addView(p90Var);
        ?? ck9Var2 = new ck9(getParentActivity(), null);
        this.b = ck9Var2;
        ck9Var2.c(xo6.M0(2131753829, null), false, true);
        p90 p90Var2 = this.b;
        p90Var2.e = 1440;
        this.f.addView(p90Var2);
        ?? ck9Var3 = new ck9(getParentActivity(), null);
        this.c = ck9Var3;
        ck9Var3.c(xo6.M0(2131753827, null), false, true);
        p90 p90Var3 = this.c;
        p90Var3.e = 10080;
        this.f.addView(p90Var3);
        ?? ck9Var4 = new ck9(getParentActivity(), null);
        this.d = ck9Var4;
        ck9Var4.c(xo6.M0(2131753828, null), false, true);
        p90 p90Var4 = this.d;
        p90Var4.e = 44640;
        this.f.addView(p90Var4);
        ?? ck9Var5 = new ck9(getParentActivity(), null);
        this.e = ck9Var5;
        ck9Var5.c(xo6.M0(2131745087, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        p90 p90Var5 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(p90Var5);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        j0();
        s5c s5cVar = new s5c(12, this.resourceProvider, context);
        s5cVar.setText(cn.R2(xo6.M0(2131749192, null), -1, 0, new o1(this, (byte) 6), null));
        t1Var.addView(s5cVar, mgf.o(-1, -2));
        h0(this.n, false);
        return this.fragmentView;
    }

    public final int g0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((p90) arrayList.get(i)).b.f) {
                    return ((p90) arrayList.get(i)).e;
                }
                i++;
            } else {
                return this.n;
            }
        }
    }

    @Override
    public final sga getScrollViewForSimpleGlass() {
        return this.r;
    }

    public final void h0(int i, boolean z) {
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        Fade fade = new Fade(1);
        fade.setDuration(150L);
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(changeBounds).addTransition(fade);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) m93.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                if (((p90) arrayList.get(i2)).e == i) {
                    i0((View) arrayList.get(i2), z);
                    return;
                }
                i2++;
            } else {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((p90) arrayList.get(i3)).d) {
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
                    } else if (i < ((p90) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    } else {
                        i4++;
                    }
                }
                ?? ck9Var = new ck9(getParentActivity(), null);
                ck9Var.d = true;
                ck9Var.e = i;
                ck9Var.c(xo6.a0("AutoDeleteAfterShort", null, 2131753826, xo6.c0(i * 60)), false, true);
                arrayList.add(size, ck9Var);
                this.f.addView((View) ck9Var, size);
                j0();
                i0(ck9Var, z);
                return;
            }
        }
    }

    public final void i0(View view, boolean z) {
        int i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) == view) {
                ((p90) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((p90) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (z && (i = ((p90) view).e) > 0) {
            y50.w(xo6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753811, xo6.c0(i * 60)), d61.b0(this), 2131624021, 36);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = l8c.X5;
                int v0 = l8c.v0(null, i2, false);
                int i3 = l8c.c6;
                n9c.R((View) arrayList.get(i), l8c.e0(v0, l8c.v0(null, i3, false)), n9c.M(i2), n9c.M(i3), null);
                ((p90) arrayList.get(i)).setOnClickListener(new j1(this, (byte) 15));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i = getUserConfig().t0;
        this.n = i;
        if (i < 0) {
            this.n = 0;
        }
        getUserConfig().s();
        getNotificationCenter().b(this, j38.B5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, j38.B5);
    }

    @Override
    public final void onPause() {
        super.onPause();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((p90) arrayList.get(i)).b.f) {
                    if (((p90) arrayList.get(i)).e != this.n) {
                        this.n = ((p90) arrayList.get(i)).e;
                        TLMethod_messages_setDefaultHistoryTTL tLMethod_messages_setDefaultHistoryTTL = new TLMethod_messages_setDefaultHistoryTTL();
                        tLMethod_messages_setDefaultHistoryTTL.period = ((p90) arrayList.get(i)).e * 60;
                        getConnectionsManager().sendRequest(tLMethod_messages_setDefaultHistoryTTL, new Object());
                        getUserConfig().t0 = this.n;
                        j38.f(this.currentAccount).k(j38.B5, new Object[0]);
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
