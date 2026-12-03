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
public final class u70 extends e implements as7 {
    public t70 a;
    public t70 b;
    public t70 c;
    public t70 d;
    public t70 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public y3a r;

    public u70() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    public final int Z() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((t70) arrayList.get(i)).b.f) {
                    return ((t70) arrayList.get(i)).e;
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
        transitionSet.setInterpolator((TimeInterpolator) k63.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                if (((t70) arrayList.get(i2)).e == i) {
                    b0((View) arrayList.get(i2), z);
                    return;
                }
                i2++;
            } else {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((t70) arrayList.get(i3)).d) {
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
                    } else if (i < ((t70) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    } else {
                        i4++;
                    }
                }
                ?? s79Var = new s79(getParentActivity(), null);
                s79Var.d = true;
                s79Var.e = i;
                s79Var.c(qf6.a0("AutoDeleteAfterShort", null, 2131753857, qf6.c0(i * 60)), false, true);
                arrayList.add(size, s79Var);
                this.f.addView((View) s79Var, size);
                c0();
                b0(s79Var, z);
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
                ((t70) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((t70) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (z && (i = ((t70) view).e) > 0) {
            a10.v(qf6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753842, qf6.c0(i * 60)), c41.b0(this), 2131624021, 36);
        }
    }

    public final void c0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = wtb.d6;
                int w0 = wtb.w0(null, i2, false);
                int i3 = wtb.i6;
                uub.R((View) arrayList.get(i), wtb.g0(w0, wtb.w0(null, i3, false)), uub.M(i2), uub.M(i3), null);
                ((t70) arrayList.get(i)).setOnClickListener(new k1(this, (byte) 13));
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
        this.simpleActionBar.setTitle(qf6.M0(2131753835, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(getParentActivity(), (byte) 9);
        y3a y3aVar = new y3a(getParentActivity(), u1Var, this.resourceProvider, true);
        this.r = y3aVar;
        y3aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        u1Var.setOrientation(1);
        this.r.addView(u1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        u8b u8bVar = new u8b(context, this.currentAccount);
        u8bVar.setStickerNum(10);
        frameLayout2.addView(u8bVar, sye.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, sye.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        uub.h(wtb.d6, null, this.f);
        u1Var.addView(this.f, sye.o(-1, -2));
        hj5 hj5Var = new hj5(getParentActivity());
        hj5Var.setText(qf6.M0(2131748330, null));
        this.f.addView(hj5Var);
        ?? s79Var = new s79(getParentActivity(), null);
        this.a = s79Var;
        s79Var.c(qf6.M0(2131745074, null), false, true);
        t70 t70Var = this.a;
        t70Var.e = 0;
        this.f.addView(t70Var);
        ?? s79Var2 = new s79(getParentActivity(), null);
        this.b = s79Var2;
        s79Var2.c(qf6.M0(2131753860, null), false, true);
        t70 t70Var2 = this.b;
        t70Var2.e = 1440;
        this.f.addView(t70Var2);
        ?? s79Var3 = new s79(getParentActivity(), null);
        this.c = s79Var3;
        s79Var3.c(qf6.M0(2131753858, null), false, true);
        t70 t70Var3 = this.c;
        t70Var3.e = 10080;
        this.f.addView(t70Var3);
        ?? s79Var4 = new s79(getParentActivity(), null);
        this.d = s79Var4;
        s79Var4.c(qf6.M0(2131753859, null), false, true);
        t70 t70Var4 = this.d;
        t70Var4.e = 44640;
        this.f.addView(t70Var4);
        ?? s79Var5 = new s79(getParentActivity(), null);
        this.e = s79Var5;
        s79Var5.c(qf6.M0(2131745247, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        t70 t70Var5 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(t70Var5);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        c0();
        grb grbVar = new grb(12, this.resourceProvider, context);
        grbVar.setText(pl.P2(qf6.M0(2131749299, null), -1, 0, new p1(this, (byte) 6), null));
        u1Var.addView(grbVar, sye.o(-1, -2));
        a0(this.n, false);
        return this.fragmentView;
    }

    @Override
    public final y3a getScrollViewForSimpleGlass() {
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
        getNotificationCenter().b(this, es7.v5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.v5);
    }

    @Override
    public final void onPause() {
        super.onPause();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((t70) arrayList.get(i)).b.f) {
                    if (((t70) arrayList.get(i)).e != this.n) {
                        this.n = ((t70) arrayList.get(i)).e;
                        TLRPC.TL_messages_setDefaultHistoryTTL tL_messages_setDefaultHistoryTTL = new TLRPC.TL_messages_setDefaultHistoryTTL();
                        tL_messages_setDefaultHistoryTTL.period = ((t70) arrayList.get(i)).e * 60;
                        getConnectionsManager().sendRequest(tL_messages_setDefaultHistoryTTL, new Object());
                        getUserConfig().q0 = this.n;
                        es7.f(this.currentAccount).k(es7.v5, new Object[0]);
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
