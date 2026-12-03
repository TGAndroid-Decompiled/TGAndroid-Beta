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
public final class t70 extends e implements zr7 {
    public s70 a;
    public s70 b;
    public s70 c;
    public s70 d;
    public s70 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public x3a r;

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
                ?? r79Var = new r79(getParentActivity(), null);
                r79Var.d = true;
                r79Var.e = i;
                r79Var.c(of6.a0("AutoDeleteAfterShort", null, 2131753857, of6.c0(i * 60)), false, true);
                arrayList.add(size, r79Var);
                this.f.addView((View) r79Var, size);
                c0();
                b0(r79Var, z);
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
            z00.v(of6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753842, of6.c0(i * 60)), b41.b0(this), 2131624021, 36);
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
        this.simpleActionBar.setTitle(of6.M0(2131753835, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(getParentActivity(), (byte) 9);
        x3a x3aVar = new x3a(getParentActivity(), u1Var, this.resourceProvider, true);
        this.r = x3aVar;
        x3aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        u1Var.setOrientation(1);
        this.r.addView(u1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        t8b t8bVar = new t8b(context, this.currentAccount);
        t8bVar.setStickerNum(10);
        frameLayout2.addView(t8bVar, sye.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, sye.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        uub.h(wtb.d6, null, this.f);
        u1Var.addView(this.f, sye.o(-1, -2));
        fj5 fj5Var = new fj5(getParentActivity());
        fj5Var.setText(of6.M0(2131748330, null));
        this.f.addView(fj5Var);
        ?? r79Var = new r79(getParentActivity(), null);
        this.a = r79Var;
        r79Var.c(of6.M0(2131745076, null), false, true);
        s70 s70Var = this.a;
        s70Var.e = 0;
        this.f.addView(s70Var);
        ?? r79Var2 = new r79(getParentActivity(), null);
        this.b = r79Var2;
        r79Var2.c(of6.M0(2131753860, null), false, true);
        s70 s70Var2 = this.b;
        s70Var2.e = 1440;
        this.f.addView(s70Var2);
        ?? r79Var3 = new r79(getParentActivity(), null);
        this.c = r79Var3;
        r79Var3.c(of6.M0(2131753858, null), false, true);
        s70 s70Var3 = this.c;
        s70Var3.e = 10080;
        this.f.addView(s70Var3);
        ?? r79Var4 = new r79(getParentActivity(), null);
        this.d = r79Var4;
        r79Var4.c(of6.M0(2131753859, null), false, true);
        s70 s70Var4 = this.d;
        s70Var4.e = 44640;
        this.f.addView(s70Var4);
        ?? r79Var5 = new r79(getParentActivity(), null);
        this.e = r79Var5;
        r79Var5.c(of6.M0(2131745249, null), false, false);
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
        frb frbVar = new frb(12, this.resourceProvider, context);
        frbVar.setText(ol.O2(of6.M0(2131749299, null), -1, 0, new p1(this, (byte) 6), null));
        u1Var.addView(frbVar, sye.o(-1, -2));
        a0(this.n, false);
        return this.fragmentView;
    }

    @Override
    public final x3a getScrollViewForSimpleGlass() {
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
        getNotificationCenter().b(this, ds7.v5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ds7.v5);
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
                        ds7.f(this.currentAccount).k(ds7.v5, new Object[0]);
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
