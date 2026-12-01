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
public final class g70 extends e implements jr7 {
    public f70 a;
    public f70 b;
    public f70 c;
    public f70 d;
    public f70 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public h3a r;

    public g70() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    public final int Y() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((f70) arrayList.get(i)).b.f) {
                    return ((f70) arrayList.get(i)).e;
                }
                i++;
            } else {
                return this.n;
            }
        }
    }

    public final void Z(int i, boolean z) {
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        Fade fade = new Fade(1);
        fade.setDuration(150L);
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(changeBounds).addTransition(fade);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) q53.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                if (((f70) arrayList.get(i2)).e == i) {
                    a0((View) arrayList.get(i2), z);
                    return;
                }
                i2++;
            } else {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((f70) arrayList.get(i3)).d) {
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
                    } else if (i < ((f70) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    } else {
                        i4++;
                    }
                }
                ?? y69Var = new y69(getParentActivity(), null);
                y69Var.d = true;
                y69Var.e = i;
                y69Var.c(ve6.a0("AutoDeleteAfterShort", null, 2131753857, ve6.c0(i * 60)), false, true);
                arrayList.add(size, y69Var);
                this.f.addView((View) y69Var, size);
                b0();
                a0(y69Var, z);
                return;
            }
        }
    }

    public final void a0(View view, boolean z) {
        int i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i2) == view) {
                ((f70) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((f70) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (z && (i = ((f70) view).e) > 0) {
            m00.v(ve6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753842, ve6.c0(i * 60)), p31.b0(this), 2131624021, 36);
        }
    }

    public final void b0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = ctb.d6;
                int w0 = ctb.w0(null, i2, false);
                int i3 = ctb.i6;
                aub.R((View) arrayList.get(i), ctb.g0(w0, ctb.w0(null, i3, false)), aub.M(i2), aub.M(i3), null);
                ((f70) arrayList.get(i)).setOnClickListener(new k1(this, (byte) 13));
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
        this.simpleActionBar.setTitle(ve6.M0(2131753835, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(getParentActivity(), (byte) 9);
        h3a h3aVar = new h3a(getParentActivity(), u1Var, this.resourceProvider, true);
        this.r = h3aVar;
        h3aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        u1Var.setOrientation(1);
        this.r.addView(u1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        a8b a8bVar = new a8b(context, this.currentAccount);
        a8bVar.setStickerNum(10);
        frameLayout2.addView(a8bVar, uxe.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, uxe.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        aub.h(ctb.d6, null, this.f);
        u1Var.addView(this.f, uxe.o(-1, -2));
        mi5 mi5Var = new mi5(getParentActivity());
        mi5Var.setText(ve6.M0(2131748333, null));
        this.f.addView(mi5Var);
        ?? y69Var = new y69(getParentActivity(), null);
        this.a = y69Var;
        y69Var.c(ve6.M0(2131745081, null), false, true);
        f70 f70Var = this.a;
        f70Var.e = 0;
        this.f.addView(f70Var);
        ?? y69Var2 = new y69(getParentActivity(), null);
        this.b = y69Var2;
        y69Var2.c(ve6.M0(2131753860, null), false, true);
        f70 f70Var2 = this.b;
        f70Var2.e = 1440;
        this.f.addView(f70Var2);
        ?? y69Var3 = new y69(getParentActivity(), null);
        this.c = y69Var3;
        y69Var3.c(ve6.M0(2131753858, null), false, true);
        f70 f70Var3 = this.c;
        f70Var3.e = 10080;
        this.f.addView(f70Var3);
        ?? y69Var4 = new y69(getParentActivity(), null);
        this.d = y69Var4;
        y69Var4.c(ve6.M0(2131753859, null), false, true);
        f70 f70Var4 = this.d;
        f70Var4.e = 44640;
        this.f.addView(f70Var4);
        ?? y69Var5 = new y69(getParentActivity(), null);
        this.e = y69Var5;
        y69Var5.c(ve6.M0(2131745254, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        f70 f70Var5 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(f70Var5);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        b0();
        lqb lqbVar = new lqb(12, this.resourceProvider, context);
        lqbVar.setText(gl.O2(ve6.M0(2131749299, null), -1, 0, new p1(this, (byte) 6), null));
        u1Var.addView(lqbVar, uxe.o(-1, -2));
        Z(this.n, false);
        return this.fragmentView;
    }

    @Override
    public final h3a getScrollViewForSimpleGlass() {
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
        getNotificationCenter().b(this, nr7.v5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, nr7.v5);
    }

    @Override
    public final void onPause() {
        super.onPause();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((f70) arrayList.get(i)).b.f) {
                    if (((f70) arrayList.get(i)).e != this.n) {
                        this.n = ((f70) arrayList.get(i)).e;
                        TLRPC.TL_messages_setDefaultHistoryTTL tL_messages_setDefaultHistoryTTL = new TLRPC.TL_messages_setDefaultHistoryTTL();
                        tL_messages_setDefaultHistoryTTL.period = ((f70) arrayList.get(i)).e * 60;
                        getConnectionsManager().sendRequest(tL_messages_setDefaultHistoryTTL, new Object());
                        getUserConfig().q0 = this.n;
                        nr7.f(this.currentAccount).k(nr7.v5, new Object[0]);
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
