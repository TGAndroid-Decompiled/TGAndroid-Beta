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
public final class q80 extends e implements r18 {
    public p80 a;
    public p80 b;
    public p80 c;
    public p80 d;
    public p80 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public cfa r;

    public q80() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131753836, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(getParentActivity(), (byte) 9);
        cfa cfaVar = new cfa(getParentActivity(), t1Var, this.resourceProvider, true);
        this.r = cfaVar;
        cfaVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        t1Var.setOrientation(1);
        this.r.addView(t1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        skb skbVar = new skb(context, this.currentAccount);
        skbVar.setStickerNum(10);
        frameLayout2.addView(skbVar, zdf.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        t1Var.addView(frameLayout2, zdf.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        m7c.h(j6c.X5, null, this.f);
        t1Var.addView(this.f, zdf.o(-1, -2));
        qq5 qq5Var = new qq5(getParentActivity());
        qq5Var.setText(on6.M0(2131748269, null));
        this.f.addView(qq5Var);
        ?? ii9Var = new ii9(getParentActivity(), null);
        this.a = ii9Var;
        ii9Var.c(on6.M0(2131744959, null), false, true);
        p80 p80Var = this.a;
        p80Var.e = 0;
        this.f.addView(p80Var);
        ?? ii9Var2 = new ii9(getParentActivity(), null);
        this.b = ii9Var2;
        ii9Var2.c(on6.M0(2131753861, null), false, true);
        p80 p80Var2 = this.b;
        p80Var2.e = 1440;
        this.f.addView(p80Var2);
        ?? ii9Var3 = new ii9(getParentActivity(), null);
        this.c = ii9Var3;
        ii9Var3.c(on6.M0(2131753859, null), false, true);
        p80 p80Var3 = this.c;
        p80Var3.e = 10080;
        this.f.addView(p80Var3);
        ?? ii9Var4 = new ii9(getParentActivity(), null);
        this.d = ii9Var4;
        ii9Var4.c(on6.M0(2131753860, null), false, true);
        p80 p80Var4 = this.d;
        p80Var4.e = 44640;
        this.f.addView(p80Var4);
        ?? ii9Var5 = new ii9(getParentActivity(), null);
        this.e = ii9Var5;
        ii9Var5.c(on6.M0(2131745132, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        p80 p80Var5 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(p80Var5);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        j0();
        r3c r3cVar = new r3c(12, this.resourceProvider, context);
        r3cVar.setText(cm.Q2(on6.M0(2131749238, null), -1, 0, new o1(this, (byte) 6), null));
        t1Var.addView(r3cVar, zdf.o(-1, -2));
        h0(this.n, false);
        return this.fragmentView;
    }

    public final int g0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((p80) arrayList.get(i)).b.f) {
                    return ((p80) arrayList.get(i)).e;
                }
                i++;
            } else {
                return this.n;
            }
        }
    }

    @Override
    public final cfa getScrollViewForSimpleGlass() {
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
        transitionSet.setInterpolator((TimeInterpolator) i83.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                if (((p80) arrayList.get(i2)).e == i) {
                    i0((View) arrayList.get(i2), z);
                    return;
                }
                i2++;
            } else {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((p80) arrayList.get(i3)).d) {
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
                    } else if (i < ((p80) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    } else {
                        i4++;
                    }
                }
                ?? ii9Var = new ii9(getParentActivity(), null);
                ii9Var.d = true;
                ii9Var.e = i;
                ii9Var.c(on6.a0("AutoDeleteAfterShort", null, 2131753858, on6.c0(i * 60)), false, true);
                arrayList.add(size, ii9Var);
                this.f.addView((View) ii9Var, size);
                j0();
                i0(ii9Var, z);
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
                ((p80) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((p80) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (z && (i = ((p80) view).e) > 0) {
            y40.w(on6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753843, on6.c0(i * 60)), d51.b0(this), 2131624021, 36);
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
                int i2 = j6c.X5;
                int v0 = j6c.v0(null, i2, false);
                int i3 = j6c.c6;
                m7c.R((View) arrayList.get(i), j6c.d0(v0, j6c.v0(null, i3, false)), m7c.M(i2), m7c.M(i3), null);
                ((p80) arrayList.get(i)).setOnClickListener(new j1(this, (byte) 14));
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
        getNotificationCenter().b(this, v18.x5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.x5);
    }

    @Override
    public final void onPause() {
        super.onPause();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((p80) arrayList.get(i)).b.f) {
                    if (((p80) arrayList.get(i)).e != this.n) {
                        this.n = ((p80) arrayList.get(i)).e;
                        TLRPC.TL_messages_setDefaultHistoryTTL tL_messages_setDefaultHistoryTTL = new TLRPC.TL_messages_setDefaultHistoryTTL();
                        tL_messages_setDefaultHistoryTTL.period = ((p80) arrayList.get(i)).e * 60;
                        getConnectionsManager().sendRequest(tL_messages_setDefaultHistoryTTL, new Object());
                        getUserConfig().t0 = this.n;
                        v18.f(this.currentAccount).k(v18.x5, new Object[0]);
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
