package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.ProfileActivity;
public final class kq0 extends yb5 implements r18 {
    public final long V;
    public final int W;
    public TL_stories.TL_premium_boostsStatus X;
    public cj1 Y;
    public ScrollSlidingTextTabStrip Z;
    public final ArrayList a0;
    public final ArrayList b0;
    public boolean c0;
    public int d0;
    public boolean e0;
    public int f0;
    public final ArrayList g0;
    public int h0;
    public LimitPreviewView i0;
    public final dq0 j0;
    public boolean k0;
    public LinearLayout l0;
    public final TLRPC.Chat m0;
    public String n0;
    public String o0;
    public byte p0;
    public byte q0;
    public int r0;
    public int s0;

    public kq0(long j) {
        int i = ztc.w0;
        this.W = i;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = 0;
        this.j0 = new dq0(this);
        this.n0 = "";
        this.o0 = "";
        this.p0 = (byte) 5;
        this.q0 = (byte) 5;
        this.V = j;
        this.m0 = ep7.s1(i).M0(Long.valueOf(-j));
    }

    public final void M0(Context context, View view, int i) {
        boolean z = false;
        if (view instanceof v75) {
            v75 v75Var = (v75) view;
            TL_stories.Boost boost = v75Var.getBoost();
            boolean z2 = boost.giveaway;
            if (z2 && boost.stars > 0) {
                fhb.q1(context, this.W, this.V, boost, getResourceProvider());
            } else {
                boolean z3 = boost.gift;
                if (((!z3 && !z2) || boost.user_id < 0) && !boost.unclaimed) {
                    if (z2 && boost.user_id == -1) {
                        d41 d41Var = new d41(getParentActivity(), getResourceProvider());
                        d41Var.g(2131623982, 36, 36, new String[0]);
                        d41Var.b.setText(on6.M0(2131753290, null));
                        d41Var.b.setSingleLine(false);
                        d41Var.b.setMaxLines(2);
                        w41.g(this, d41Var, 2750).j();
                    } else if (!z3 && !z2) {
                        presentFragment(ProfileActivity.i3(v75Var.getDialogId()));
                    }
                } else {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                    tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                    tL_payments_checkedGiftCode.to_id = boost.user_id;
                    tL_payments_checkedGiftCode.from_id = ep7.s1(ztc.w0).y1(-this.m0.id);
                    int i2 = boost.date;
                    tL_payments_checkedGiftCode.date = i2;
                    tL_payments_checkedGiftCode.via_giveaway = boost.giveaway;
                    int i3 = boost.expires - i2;
                    tL_payments_checkedGiftCode.days = i3 / 86400;
                    tL_payments_checkedGiftCode.months = (i3 / 30) / 86400;
                    if (boost.unclaimed) {
                        tL_payments_checkedGiftCode.to_id = -1L;
                        tL_payments_checkedGiftCode.flags = -1;
                    } else {
                        tL_payments_checkedGiftCode.boost = boost;
                    }
                    new p45(this, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                }
            }
        }
        boolean z4 = view instanceof b3c;
        long j = this.V;
        if (z4) {
            cp0.x0(this, this.resourceProvider, j, null);
        }
        if (view instanceof y75) {
            cp0.x0(this, this.resourceProvider, j, ((y75) view).getPrepaidGiveaway());
        }
        if (((jq0) this.g0.get(i)).a == 9) {
            if (this.h0 == 1) {
                z = true;
            }
            P0(Boolean.valueOf(z));
        }
    }

    public final void N0(CountDownLatch countDownLatch, aq0 aq0Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.q0;
        tL_premium_getBoostsList.offset = this.n0;
        int i = this.W;
        tL_premium_getBoostsList.peer = ep7.s1(i).j1(this.V);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new ep0(this, countDownLatch, aq0Var, (byte) 4), 2);
    }

    public final void O0(CountDownLatch countDownLatch, aq0 aq0Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.p0;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.o0;
        int i = this.W;
        tL_premium_getBoostsList.peer = ep7.s1(i).j1(this.V);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new ep0(this, countDownLatch, aq0Var, (byte) 5), 2);
    }

    public final void P0(Boolean bool) {
        if (this.k0) {
            return;
        }
        this.k0 = true;
        if (bool == null) {
            Utilities.e.b(new aq0(this, (byte) 1));
        } else if (bool.booleanValue()) {
            O0(null, new aq0(this, (byte) 2));
        } else {
            N0(null, new aq0(this, (byte) 3));
        }
    }

    public final void Q0(boolean z) {
        int i;
        int i2;
        View view;
        float f;
        if (getParentActivity() == null) {
            return;
        }
        if (this.i0 == null) {
            LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231132, 0, 0, this.resourceProvider);
            this.i0 = limitPreviewView;
            limitPreviewView.g0 = true;
            limitPreviewView.setDarkGradientProvider(new xh0(this, (byte) 8));
        }
        if (this.i0.getParent() != null) {
            ((ViewGroup) this.i0.getParent()).removeView(this.i0);
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X;
        if (tL_premium_boostsStatus != null) {
            this.i0.h(tL_premium_boostsStatus, false);
            if (z) {
                this.i0.setAlpha(0.0f);
                this.i0.animate().alpha(1.0f).start();
            }
        }
        TLRPC.Chat chat = this.m0;
        if (dg2.V(chat)) {
            i = 2131753576;
        } else {
            i = 2131753574;
        }
        String M0 = on6.M0(i, null);
        if (dg2.V(chat)) {
            i2 = 2131753575;
        } else {
            i2 = 2131753573;
        }
        SpannableStringBuilder V2 = cm.V2(on6.M0(i2, null));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        if (this.X != null) {
            view = this.i0;
        } else {
            view = new View(frameLayout.getContext());
        }
        if (this.X != null) {
            f = -2.0f;
        } else {
            f = 110.0f;
        }
        frameLayout.addView(view, zdf.d(-1, f, 0, 8.0f, 46.0f, 8.0f, 33.0f));
        q0(M0, V2, frameLayout, new hq0(this, getParentActivity()));
    }

    public final void R0(boolean z) {
        boolean z2;
        int i;
        int i2;
        boolean z3;
        boolean z4;
        ArrayList arrayList = new ArrayList(this.g0);
        this.g0.clear();
        this.g0.add(new na(14, false));
        if (this.X != null) {
            this.g0.add(new jq0(16, on6.M0(2131744419, null)));
            this.g0.add(new na(0, false));
            this.g0.add(new na(2, false));
            if (this.X.prepaid_giveaways.size() > 0) {
                this.g0.add(new jq0(12, on6.M0(2131753311, null)));
                for (int i3 = 0; i3 < this.X.prepaid_giveaways.size(); i3++) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.X.prepaid_giveaways.get(i3);
                    ArrayList arrayList2 = this.g0;
                    if (i3 == this.X.prepaid_giveaways.size() - 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ?? naVar = new na(11, true);
                    naVar.e = prepaidGiveaway;
                    naVar.f = z4;
                    arrayList2.add(naVar);
                }
                this.g0.add(new jq0(6, on6.M0(2131753273, null)));
            }
            this.g0.add(new jq0(13, on6.M0(2131753593, null)));
            int i4 = 2131753591;
            if (this.h0 == 0) {
                if (this.a0.isEmpty()) {
                    this.g0.add(new na(8, false));
                    this.g0.add(new na(2, false));
                } else {
                    for (int i5 = 0; i5 < this.a0.size(); i5++) {
                        ArrayList arrayList3 = this.g0;
                        TL_stories.Boost boost = (TL_stories.Boost) this.a0.get(i5);
                        if (i5 == this.a0.size() - 1 && !this.c0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        arrayList3.add(new jq0(boost, z3, this.h0));
                    }
                    boolean z5 = this.c0;
                    ArrayList arrayList4 = this.g0;
                    if (z5) {
                        arrayList4.add(new na(9, true));
                    } else {
                        arrayList4.add(new na(7, false));
                    }
                    ArrayList arrayList5 = this.g0;
                    if (dg2.V(this.m0)) {
                        i4 = 2131753592;
                    }
                    arrayList5.add(new jq0(6, on6.M0(i4, null)));
                }
            } else if (this.b0.isEmpty()) {
                this.g0.add(new na(8, false));
                this.g0.add(new na(2, false));
            } else {
                for (int i6 = 0; i6 < this.b0.size(); i6++) {
                    ArrayList arrayList6 = this.g0;
                    TL_stories.Boost boost2 = (TL_stories.Boost) this.b0.get(i6);
                    if (i6 == this.b0.size() - 1 && !this.e0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList6.add(new jq0(boost2, z2, this.h0));
                }
                boolean z6 = this.e0;
                ArrayList arrayList7 = this.g0;
                if (z6) {
                    arrayList7.add(new na(9, true));
                } else {
                    arrayList7.add(new na(7, false));
                }
                ArrayList arrayList8 = this.g0;
                if (dg2.V(this.m0)) {
                    i4 = 2131753592;
                }
                arrayList8.add(new jq0(6, on6.M0(i4, null)));
            }
            this.g0.add(new jq0(1, on6.M0(2131748596, null)));
            this.g0.add(new jq0(3, this.X.boost_url));
            if (ep7.s1(this.W).q4.Y1.f && dg2.N(this.m0)) {
                ArrayList arrayList9 = this.g0;
                if (dg2.V(this.m0)) {
                    i = 2131753256;
                } else {
                    i = 2131753255;
                }
                arrayList9.add(new jq0(6, on6.M0(i, null)));
                this.g0.add(new na(10, true));
                ArrayList arrayList10 = this.g0;
                if (dg2.V(this.m0)) {
                    i2 = 2131753490;
                } else {
                    i2 = 2131753489;
                }
                arrayList10.add(new jq0(6, on6.M0(i2, null)));
            } else {
                this.g0.add(new jq0(6, ""));
            }
            this.g0.add(new na(15, false));
        }
        dq0 dq0Var = this.j0;
        if (z) {
            dq0Var.E(arrayList, this.g0);
        } else {
            dq0Var.f();
        }
    }

    @Override
    public final View createView(Context context) {
        View createView = super.createView(context);
        Q0(false);
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        this.c.setItemAnimator(pg3Var);
        this.c.setOnItemClickListener(new k0(this, context, (byte) 2));
        Activity parentActivity = getParentActivity();
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.l0 = linearLayout;
        linearLayout.setOrientation(1);
        this.l0.addView(new eq0(parentActivity), zdf.t(100, 100, 17, 0, 120, 0, 0));
        ((ViewGroup) this.fragmentView).addView(this.l0, zdf.e(-1, -2, 17));
        this.l0.setAlpha(0.0f);
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X;
        LinearLayout linearLayout2 = this.l0;
        if (tL_premium_boostsStatus == null) {
            linearLayout2.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
            getMessagesController().G0().a(this.V, new bq0(this, (byte) 1));
        } else {
            linearLayout2.setVisibility(8);
            P0(null);
        }
        R0(false);
        return createView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e eVar;
        e eVar2;
        if (i == v18.Y2) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            List fragmentStack = getParentLayout().getFragmentStack();
            e eVar3 = null;
            if (fragmentStack.size() >= 2) {
                eVar = (e) fr1.n(2, fragmentStack);
            } else {
                eVar = null;
            }
            if (eVar instanceof ic2) {
                ((ActionBarLayout) getParentLayout()).b0(eVar, false);
            }
            List fragmentStack2 = getParentLayout().getFragmentStack();
            if (fragmentStack2.size() >= 2) {
                eVar2 = (e) fr1.n(2, fragmentStack2);
            } else {
                eVar2 = null;
            }
            if (booleanValue) {
                if (fragmentStack2.size() >= 3) {
                    eVar3 = (e) fr1.n(3, fragmentStack2);
                }
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).b0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof zw1) {
                    xo0.f(eVar3, chat, true);
                }
                if (eVar2 instanceof zw1) {
                    xo0.f(eVar2, chat, true);
                    return;
                }
                return;
            }
            finishFragment();
            if ((eVar2 instanceof ProfileActivity) || (eVar2 instanceof zw1)) {
                xo0.f(eVar2, chat, false);
            }
        } else if (i == v18.s3) {
            if (this.V == ((Long) objArr[2]).longValue()) {
                this.X = (TL_stories.TL_premium_boostsStatus) objArr[0];
                this.Y = (cj1) objArr[1];
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.Y2);
        getNotificationCenter().b(this, v18.s3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.Y2);
        getNotificationCenter().n(this, v18.s3);
        super.onFragmentDestroy();
    }

    @Override
    public final gn9 r0() {
        return this.j0;
    }
}
