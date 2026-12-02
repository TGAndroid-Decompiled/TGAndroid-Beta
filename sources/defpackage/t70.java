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
public final class t70 extends e implements as7 {
    public s70 a;
    public s70 b;
    public s70 c;
    public s70 d;
    public s70 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public y3a r;

    public t70() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    public final int Z() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((s70) arrayList.get(i)).b.f) {
                    return ((s70) arrayList.get(i)).e;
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
        transitionSet.setInterpolator((TimeInterpolator) j63.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                if (((s70) arrayList.get(i2)).e == i) {
                    b0((View) arrayList.get(i2), z);
                    return;
                }
                i2++;
            } else {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((s70) arrayList.get(i3)).d) {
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
                    } else if (i < ((s70) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    } else {
                        i4++;
                    }
                }
                ?? s79Var = new s79(getParentActivity(), null);
                s79Var.d = true;
                s79Var.e = i;
                s79Var.c(pf6.a0("AutoDeleteAfterShort", null, 2131753857, pf6.c0(i * 60)), false, true);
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
                ((s70) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((s70) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (z && (i = ((s70) view).e) > 0) {
            z00.v(pf6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753842, pf6.c0(i * 60)), b41.b0(this), 2131624021, 36);
        }
    }

    public final void c0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = xtb.d6;
                int w0 = xtb.w0(null, i2, false);
                int i3 = xtb.i6;
                vub.R((View) arrayList.get(i), xtb.g0(w0, xtb.w0(null, i3, false)), vub.M(i2), vub.M(i3), null);
                ((s70) arrayList.get(i)).setOnClickListener(new k1(this, (byte) 13));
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
        this.simpleActionBar.setTitle(pf6.M0(2131753835, null));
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
        frameLayout2.addView(u8bVar, tye.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, tye.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        vub.h(xtb.d6, null, this.f);
        u1Var.addView(this.f, tye.o(-1, -2));
        gj5 gj5Var = new gj5(getParentActivity());
        gj5Var.setText(pf6.M0(2131748330, null));
        this.f.addView(gj5Var);
        ?? s79Var = new s79(getParentActivity(), null);
        this.a = s79Var;
        s79Var.c(pf6.M0(2131745076, null), false, true);
        s70 s70Var = this.a;
        s70Var.e = 0;
        this.f.addView(s70Var);
        ?? s79Var2 = new s79(getParentActivity(), null);
        this.b = s79Var2;
        s79Var2.c(pf6.M0(2131753860, null), false, true);
        s70 s70Var2 = this.b;
        s70Var2.e = 1440;
        this.f.addView(s70Var2);
        ?? s79Var3 = new s79(getParentActivity(), null);
        this.c = s79Var3;
        s79Var3.c(pf6.M0(2131753858, null), false, true);
        s70 s70Var3 = this.c;
        s70Var3.e = 10080;
        this.f.addView(s70Var3);
        ?? s79Var4 = new s79(getParentActivity(), null);
        this.d = s79Var4;
        s79Var4.c(pf6.M0(2131753859, null), false, true);
        s70 s70Var4 = this.d;
        s70Var4.e = 44640;
        this.f.addView(s70Var4);
        ?? s79Var5 = new s79(getParentActivity(), null);
        this.e = s79Var5;
        s79Var5.c(pf6.M0(2131745249, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        s70 s70Var5 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(s70Var5);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        c0();
        grb grbVar = new grb(12, this.resourceProvider, context);
        grbVar.setText(ol.O2(pf6.M0(2131749299, null), -1, 0, new p1(this, (byte) 6), null));
        u1Var.addView(grbVar, tye.o(-1, -2));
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
                if (((s70) arrayList.get(i)).b.f) {
                    if (((s70) arrayList.get(i)).e != this.n) {
                        this.n = ((s70) arrayList.get(i)).e;
                        TLRPC.TL_messages_setDefaultHistoryTTL tL_messages_setDefaultHistoryTTL = new TLRPC.TL_messages_setDefaultHistoryTTL();
                        tL_messages_setDefaultHistoryTTL.period = ((s70) arrayList.get(i)).e * 60;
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
