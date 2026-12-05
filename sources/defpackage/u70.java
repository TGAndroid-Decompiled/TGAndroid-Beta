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
public final class u70 extends e implements nt7 {
    public t70 a;
    public t70 b;
    public t70 c;
    public t70 d;
    public t70 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public g5a r;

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
        transitionSet.setInterpolator((TimeInterpolator) j63.f);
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
                ?? b99Var = new b99(getParentActivity(), null);
                b99Var.d = true;
                b99Var.e = i;
                b99Var.c(ag6.a0("AutoDeleteAfterShort", null, 2131753857, ag6.c0(i * 60)), false, true);
                arrayList.add(size, b99Var);
                this.f.addView((View) b99Var, size);
                c0();
                b0(b99Var, z);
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
            a10.v(ag6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753842, ag6.c0(i * 60)), c41.b0(this), 2131624021, 36);
        }
    }

    public final void c0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = lvb.d6;
                int w0 = lvb.w0(null, i2, false);
                int i3 = lvb.i6;
                jwb.R((View) arrayList.get(i), lvb.g0(w0, lvb.w0(null, i3, false)), jwb.M(i2), jwb.M(i3), null);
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
        this.simpleActionBar.setTitle(ag6.M0(2131753835, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(getParentActivity(), (byte) 9);
        g5a g5aVar = new g5a(getParentActivity(), u1Var, this.resourceProvider, true);
        this.r = g5aVar;
        g5aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        u1Var.setOrientation(1);
        this.r.addView(u1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        hab habVar = new hab(context, this.currentAccount);
        habVar.setStickerNum(10);
        frameLayout2.addView(habVar, j0f.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, j0f.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        jwb.h(lvb.d6, null, this.f);
        u1Var.addView(this.f, j0f.o(-1, -2));
        pj5 pj5Var = new pj5(getParentActivity());
        pj5Var.setText(ag6.M0(2131748330, null));
        this.f.addView(pj5Var);
        ?? b99Var = new b99(getParentActivity(), null);
        this.a = b99Var;
        b99Var.c(ag6.M0(2131745033, null), false, true);
        t70 t70Var = this.a;
        t70Var.e = 0;
        this.f.addView(t70Var);
        ?? b99Var2 = new b99(getParentActivity(), null);
        this.b = b99Var2;
        b99Var2.c(ag6.M0(2131753860, null), false, true);
        t70 t70Var2 = this.b;
        t70Var2.e = 1440;
        this.f.addView(t70Var2);
        ?? b99Var3 = new b99(getParentActivity(), null);
        this.c = b99Var3;
        b99Var3.c(ag6.M0(2131753858, null), false, true);
        t70 t70Var3 = this.c;
        t70Var3.e = 10080;
        this.f.addView(t70Var3);
        ?? b99Var4 = new b99(getParentActivity(), null);
        this.d = b99Var4;
        b99Var4.c(ag6.M0(2131753859, null), false, true);
        t70 t70Var4 = this.d;
        t70Var4.e = 44640;
        this.f.addView(t70Var4);
        ?? b99Var5 = new b99(getParentActivity(), null);
        this.e = b99Var5;
        b99Var5.c(ag6.M0(2131745206, null), false, false);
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
        tsb tsbVar = new tsb(12, this.resourceProvider, context);
        tsbVar.setText(pl.P2(ag6.M0(2131749299, null), -1, 0, new p1(this, (byte) 6), null));
        u1Var.addView(tsbVar, j0f.o(-1, -2));
        a0(this.n, false);
        return this.fragmentView;
    }

    @Override
    public final g5a getScrollViewForSimpleGlass() {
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
        getNotificationCenter().b(this, rt7.x5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rt7.x5);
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
                        rt7.f(this.currentAccount).k(rt7.x5, new Object[0]);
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
