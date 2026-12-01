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
public final class g70 extends e implements gr7 {
    public f70 a;
    public f70 b;
    public f70 c;
    public f70 d;
    public f70 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public e3a r;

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
                ?? v69Var = new v69(getParentActivity(), null);
                v69Var.d = true;
                v69Var.e = i;
                v69Var.c(ue6.a0("AutoDeleteAfterShort", null, 2131753857, ue6.c0(i * 60)), false, true);
                arrayList.add(size, v69Var);
                this.f.addView((View) v69Var, size);
                b0();
                a0(v69Var, z);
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
            m00.v(ue6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753842, ue6.c0(i * 60)), p31.b0(this), 2131624021, 36);
        }
    }

    public final void b0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = zsb.d6;
                int w0 = zsb.w0(null, i2, false);
                int i3 = zsb.i6;
                xtb.R((View) arrayList.get(i), zsb.g0(w0, zsb.w0(null, i3, false)), xtb.M(i2), xtb.M(i3), null);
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
        this.simpleActionBar.setTitle(ue6.M0(2131753835, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(getParentActivity(), (byte) 9);
        e3a e3aVar = new e3a(getParentActivity(), u1Var, this.resourceProvider, true);
        this.r = e3aVar;
        e3aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        u1Var.setOrientation(1);
        this.r.addView(u1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        x7b x7bVar = new x7b(context, this.currentAccount);
        x7bVar.setStickerNum(10);
        frameLayout2.addView(x7bVar, rxe.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, rxe.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        xtb.h(zsb.d6, null, this.f);
        u1Var.addView(this.f, rxe.o(-1, -2));
        li5 li5Var = new li5(getParentActivity());
        li5Var.setText(ue6.M0(2131748333, null));
        this.f.addView(li5Var);
        ?? v69Var = new v69(getParentActivity(), null);
        this.a = v69Var;
        v69Var.c(ue6.M0(2131745081, null), false, true);
        f70 f70Var = this.a;
        f70Var.e = 0;
        this.f.addView(f70Var);
        ?? v69Var2 = new v69(getParentActivity(), null);
        this.b = v69Var2;
        v69Var2.c(ue6.M0(2131753860, null), false, true);
        f70 f70Var2 = this.b;
        f70Var2.e = 1440;
        this.f.addView(f70Var2);
        ?? v69Var3 = new v69(getParentActivity(), null);
        this.c = v69Var3;
        v69Var3.c(ue6.M0(2131753858, null), false, true);
        f70 f70Var3 = this.c;
        f70Var3.e = 10080;
        this.f.addView(f70Var3);
        ?? v69Var4 = new v69(getParentActivity(), null);
        this.d = v69Var4;
        v69Var4.c(ue6.M0(2131753859, null), false, true);
        f70 f70Var4 = this.d;
        f70Var4.e = 44640;
        this.f.addView(f70Var4);
        ?? v69Var5 = new v69(getParentActivity(), null);
        this.e = v69Var5;
        v69Var5.c(ue6.M0(2131745254, null), false, false);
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
        iqb iqbVar = new iqb(12, this.resourceProvider, context);
        iqbVar.setText(gl.O2(ue6.M0(2131749299, null), -1, 0, new p1(this, (byte) 6), null));
        u1Var.addView(iqbVar, rxe.o(-1, -2));
        Z(this.n, false);
        return this.fragmentView;
    }

    @Override
    public final e3a getScrollViewForSimpleGlass() {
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
        getNotificationCenter().b(this, kr7.v5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, kr7.v5);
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
                        kr7.f(this.currentAccount).k(kr7.v5, new Object[0]);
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
