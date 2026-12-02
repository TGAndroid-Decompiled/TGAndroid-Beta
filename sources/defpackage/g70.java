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
public final class g70 extends e implements kr7 {
    public f70 a;
    public f70 b;
    public f70 c;
    public f70 d;
    public f70 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public i3a r;

    public g70() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    public final int Z() {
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

    public final void a0(int i, boolean z) {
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
                    b0((View) arrayList.get(i2), z);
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
                ?? a79Var = new a79(getParentActivity(), null);
                a79Var.d = true;
                a79Var.e = i;
                a79Var.c(ue6.a0("AutoDeleteAfterShort", null, 2131753857, ue6.c0(i * 60)), false, true);
                arrayList.add(size, a79Var);
                this.f.addView((View) a79Var, size);
                c0();
                b0(a79Var, z);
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

    public final void c0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = etb.d6;
                int w0 = etb.w0(null, i2, false);
                int i3 = etb.i6;
                cub.R((View) arrayList.get(i), etb.g0(w0, etb.w0(null, i3, false)), cub.M(i2), cub.M(i3), null);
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
        i3a i3aVar = new i3a(getParentActivity(), u1Var, this.resourceProvider, true);
        this.r = i3aVar;
        i3aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        u1Var.setOrientation(1);
        this.r.addView(u1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        b8b b8bVar = new b8b(context, this.currentAccount);
        b8bVar.setStickerNum(10);
        frameLayout2.addView(b8bVar, vxe.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, vxe.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        cub.h(etb.d6, null, this.f);
        u1Var.addView(this.f, vxe.o(-1, -2));
        li5 li5Var = new li5(getParentActivity());
        li5Var.setText(ue6.M0(2131748330, null));
        this.f.addView(li5Var);
        ?? a79Var = new a79(getParentActivity(), null);
        this.a = a79Var;
        a79Var.c(ue6.M0(2131745076, null), false, true);
        f70 f70Var = this.a;
        f70Var.e = 0;
        this.f.addView(f70Var);
        ?? a79Var2 = new a79(getParentActivity(), null);
        this.b = a79Var2;
        a79Var2.c(ue6.M0(2131753860, null), false, true);
        f70 f70Var2 = this.b;
        f70Var2.e = 1440;
        this.f.addView(f70Var2);
        ?? a79Var3 = new a79(getParentActivity(), null);
        this.c = a79Var3;
        a79Var3.c(ue6.M0(2131753858, null), false, true);
        f70 f70Var3 = this.c;
        f70Var3.e = 10080;
        this.f.addView(f70Var3);
        ?? a79Var4 = new a79(getParentActivity(), null);
        this.d = a79Var4;
        a79Var4.c(ue6.M0(2131753859, null), false, true);
        f70 f70Var4 = this.d;
        f70Var4.e = 44640;
        this.f.addView(f70Var4);
        ?? a79Var5 = new a79(getParentActivity(), null);
        this.e = a79Var5;
        a79Var5.c(ue6.M0(2131745249, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        f70 f70Var5 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(f70Var5);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        c0();
        nqb nqbVar = new nqb(12, this.resourceProvider, context);
        nqbVar.setText(gl.O2(ue6.M0(2131749299, null), -1, 0, new p1(this, (byte) 6), null));
        u1Var.addView(nqbVar, vxe.o(-1, -2));
        a0(this.n, false);
        return this.fragmentView;
    }

    @Override
    public final i3a getScrollViewForSimpleGlass() {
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
        getNotificationCenter().b(this, or7.v5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, or7.v5);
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
                        or7.f(this.currentAccount).k(or7.v5, new Object[0]);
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
