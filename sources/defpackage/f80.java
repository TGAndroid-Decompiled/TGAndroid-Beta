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
public final class f80 extends e implements tw7 {
    public e80 a;
    public e80 b;
    public e80 c;
    public e80 d;
    public e80 e;
    public LinearLayout f;
    public final ArrayList h;
    public int n;
    public h9a r;

    public f80() {
        super(null);
        this.h = new ArrayList();
        this.n = 0;
    }

    public final int Z() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((e80) arrayList.get(i)).b.f) {
                    return ((e80) arrayList.get(i)).e;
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
        transitionSet.setInterpolator((TimeInterpolator) a73.f);
        TransitionManager.beginDelayedTransition(this.f, transitionSet);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 < arrayList.size()) {
                if (((e80) arrayList.get(i2)).e == i) {
                    b0((View) arrayList.get(i2), z);
                    return;
                }
                i2++;
            } else {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    if (((e80) arrayList.get(i3)).d) {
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
                    } else if (i < ((e80) arrayList.get(i4)).e) {
                        size = i4 + 1;
                        break;
                    } else {
                        i4++;
                    }
                }
                ?? jd9Var = new jd9(getParentActivity(), null);
                jd9Var.d = true;
                jd9Var.e = i;
                jd9Var.c(wi6.a0("AutoDeleteAfterShort", null, 2131753858, wi6.c0(i * 60)), false, true);
                arrayList.add(size, jd9Var);
                this.f.addView((View) jd9Var, size);
                c0();
                b0(jd9Var, z);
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
                ((e80) arrayList.get(i2)).a(true, this.fragmentBeginToShow);
            } else {
                ((e80) arrayList.get(i2)).a(false, this.fragmentBeginToShow);
            }
            i2++;
        }
        if (z && (i = ((e80) view).e) > 0) {
            o40.w(wi6.a0("AutoDeleteGlobalTimerEnabled", null, 2131753843, wi6.c0(i * 60)), j41.b0(this), 2131624021, 36);
        }
    }

    public final void c0() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                int i2 = p0c.X5;
                int v0 = p0c.v0(null, i2, false);
                int i3 = p0c.c6;
                r1c.R((View) arrayList.get(i), p0c.e0(v0, p0c.v0(null, i3, false)), r1c.M(i2), r1c.M(i3), null);
                ((e80) arrayList.get(i)).setOnClickListener(new k1(this, (byte) 14));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131753836, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(getParentActivity(), (byte) 9);
        h9a h9aVar = new h9a(getParentActivity(), u1Var, this.resourceProvider, true);
        this.r = h9aVar;
        h9aVar.setDrawBackground(true);
        this.r.setOverScrollMode(0);
        u1Var.setOrientation(1);
        this.r.addView(u1Var);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(context);
        ueb uebVar = new ueb(context, this.currentAccount);
        uebVar.setStickerNum(10);
        frameLayout2.addView(uebVar, o6f.e(130, 130, 17));
        frameLayout2.setTag(-33024);
        u1Var.addView(frameLayout2, o6f.o(-1, 170));
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        r1c.h(p0c.X5, null, this.f);
        u1Var.addView(this.f, o6f.o(-1, -2));
        jm5 jm5Var = new jm5(getParentActivity());
        jm5Var.setText(wi6.M0(2131748256, null));
        this.f.addView(jm5Var);
        ?? jd9Var = new jd9(getParentActivity(), null);
        this.a = jd9Var;
        jd9Var.c(wi6.M0(2131744945, null), false, true);
        e80 e80Var = this.a;
        e80Var.e = 0;
        this.f.addView(e80Var);
        ?? jd9Var2 = new jd9(getParentActivity(), null);
        this.b = jd9Var2;
        jd9Var2.c(wi6.M0(2131753861, null), false, true);
        e80 e80Var2 = this.b;
        e80Var2.e = 1440;
        this.f.addView(e80Var2);
        ?? jd9Var3 = new jd9(getParentActivity(), null);
        this.c = jd9Var3;
        jd9Var3.c(wi6.M0(2131753859, null), false, true);
        e80 e80Var3 = this.c;
        e80Var3.e = 10080;
        this.f.addView(e80Var3);
        ?? jd9Var4 = new jd9(getParentActivity(), null);
        this.d = jd9Var4;
        jd9Var4.c(wi6.M0(2131753860, null), false, true);
        e80 e80Var4 = this.d;
        e80Var4.e = 44640;
        this.f.addView(e80Var4);
        ?? jd9Var5 = new jd9(getParentActivity(), null);
        this.e = jd9Var5;
        jd9Var5.c(wi6.M0(2131745118, null), false, false);
        this.e.b.setVisibility(8);
        this.f.addView(this.e);
        e80 e80Var5 = this.a;
        ArrayList arrayList = this.h;
        arrayList.add(e80Var5);
        arrayList.add(this.b);
        arrayList.add(this.c);
        arrayList.add(this.d);
        arrayList.add(this.e);
        c0();
        wxb wxbVar = new wxb(12, this.resourceProvider, context);
        wxbVar.setText(bm.R2(wi6.M0(2131749225, null), -1, 0, new p1(this, (byte) 6), null));
        u1Var.addView(wxbVar, o6f.o(-1, -2));
        a0(this.n, false);
        return this.fragmentView;
    }

    @Override
    public final h9a getScrollViewForSimpleGlass() {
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
        getNotificationCenter().b(this, xw7.A5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.A5);
    }

    @Override
    public final void onPause() {
        super.onPause();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((e80) arrayList.get(i)).b.f) {
                    if (((e80) arrayList.get(i)).e != this.n) {
                        this.n = ((e80) arrayList.get(i)).e;
                        TLMethod_messages_setDefaultHistoryTTL tLMethod_messages_setDefaultHistoryTTL = new TLMethod_messages_setDefaultHistoryTTL();
                        tLMethod_messages_setDefaultHistoryTTL.period = ((e80) arrayList.get(i)).e * 60;
                        getConnectionsManager().sendRequest(tLMethod_messages_setDefaultHistoryTTL, new Object());
                        getUserConfig().q0 = this.n;
                        xw7.f(this.currentAccount).k(xw7.A5, new Object[0]);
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
