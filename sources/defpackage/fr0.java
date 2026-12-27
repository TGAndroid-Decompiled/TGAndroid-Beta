package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.ProfileActivity;
public final class fr0 extends bd5 implements a38 {
    public final long V;
    public final int W;
    public opc X;
    public uj1 Y;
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
    public final zq0 j0;
    public boolean k0;
    public LinearLayout l0;
    public final TLRPC.Chat m0;
    public String n0;
    public String o0;
    public byte p0;
    public byte q0;
    public int r0;
    public int s0;

    public fr0(long j) {
        int i = mfe.w0;
        this.W = i;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = 0;
        this.j0 = new zq0(this);
        this.n0 = "";
        this.o0 = "";
        this.p0 = (byte) 5;
        this.q0 = (byte) 5;
        this.V = j;
        this.m0 = kq7.w1(i).O0(Long.valueOf(-j));
    }

    public final void M0(Context context, View view, int i) {
        boolean z = false;
        if (view instanceof y85) {
            y85 y85Var = (y85) view;
            TL_stories.Boost boost = y85Var.getBoost();
            boolean z2 = boost.giveaway;
            if (z2 && boost.stars > 0) {
                wib.q1(context, this.W, this.V, boost, getResourceProvider());
            } else {
                boolean z3 = boost.gift;
                if (((!z3 && !z2) || boost.user_id < 0) && !boost.unclaimed) {
                    if (z2 && boost.user_id == -1) {
                        x41 x41Var = new x41(getParentActivity(), getResourceProvider());
                        x41Var.g(2131623982, 36, 36, new String[0]);
                        x41Var.b.setText(qo6.M0(2131753258, null));
                        x41Var.b.setSingleLine(false);
                        x41Var.b.setMaxLines(2);
                        q51.g(this, x41Var, 2750).j();
                    } else if (!z3 && !z2) {
                        presentFragment(ProfileActivity.m3(y85Var.getDialogId()));
                    }
                } else {
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                    tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                    tL_payments_checkedGiftCode.to_id = boost.user_id;
                    tL_payments_checkedGiftCode.from_id = kq7.w1(mfe.w0).C1(-this.m0.id);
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
                    new q55(this, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                }
            }
        }
        boolean z4 = view instanceof hod;
        long j = this.V;
        if (z4) {
            yp0.z0(this, this.resourceProvider, j, null);
        }
        if (view instanceof b95) {
            yp0.z0(this, this.resourceProvider, j, ((b95) view).getPrepaidGiveaway());
        }
        if (((er0) this.g0.get(i)).a == 9) {
            if (this.h0 == 1) {
                z = true;
            }
            P0(Boolean.valueOf(z));
        }
    }

    public final void N0(CountDownLatch countDownLatch, wq0 wq0Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.limit = this.q0;
        tLMethod.offset = this.n0;
        int i = this.W;
        tLMethod.peer = kq7.w1(i).n1(this.V);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new aq0(this, countDownLatch, wq0Var, (byte) 4), 2);
    }

    public final void O0(CountDownLatch countDownLatch, wq0 wq0Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.limit = this.p0;
        tLMethod.gifts = true;
        tLMethod.offset = this.o0;
        int i = this.W;
        tLMethod.peer = kq7.w1(i).n1(this.V);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new aq0(this, countDownLatch, wq0Var, (byte) 5), 2);
    }

    public final void P0(Boolean bool) {
        if (this.k0) {
            return;
        }
        this.k0 = true;
        if (bool == null) {
            Utilities.e.b(new wq0(this, (byte) 1));
        } else if (bool.booleanValue()) {
            O0(null, new wq0(this, (byte) 2));
        } else {
            N0(null, new wq0(this, (byte) 3));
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
            LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231133, 0, 0, this.resourceProvider);
            this.i0 = limitPreviewView;
            limitPreviewView.g0 = true;
            limitPreviewView.setDarkGradientProvider(new tg0(this, (byte) 10));
        }
        if (this.i0.getParent() != null) {
            ((ViewGroup) this.i0.getParent()).removeView(this.i0);
        }
        opc opcVar = this.X;
        if (opcVar != null) {
            this.i0.h(opcVar, false);
            if (z) {
                this.i0.setAlpha(0.0f);
                this.i0.animate().alpha(1.0f).start();
            }
        }
        TLRPC.Chat chat = this.m0;
        if (yg2.V(chat)) {
            i = 2131753544;
        } else {
            i = 2131753542;
        }
        String M0 = qo6.M0(i, null);
        if (yg2.V(chat)) {
            i2 = 2131753543;
        } else {
            i2 = 2131753541;
        }
        SpannableStringBuilder X2 = an.X2(qo6.M0(i2, null));
        b6 b6Var = new b6(getParentActivity(), (byte) 3);
        if (this.X != null) {
            view = this.i0;
        } else {
            view = new View(b6Var.getContext());
        }
        if (this.X != null) {
            f = -2.0f;
        } else {
            f = 110.0f;
        }
        b6Var.addView(view, tzg.d(-1, f, 0, 8.0f, 46.0f, 8.0f, 33.0f));
        r0(M0, X2, b6Var, new cr0(this, getParentActivity()));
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
            this.g0.add(new er0(16, qo6.M0(2131744348, null)));
            this.g0.add(new na(0, false));
            this.g0.add(new na(2, false));
            if (this.X.prepaid_giveaways.size() > 0) {
                this.g0.add(new er0(12, qo6.M0(2131753279, null)));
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
                this.g0.add(new er0(6, qo6.M0(2131753241, null)));
            }
            this.g0.add(new er0(13, qo6.M0(2131753561, null)));
            int i4 = 2131753559;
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
                        arrayList3.add(new er0(boost, z3, this.h0));
                    }
                    boolean z5 = this.c0;
                    ArrayList arrayList4 = this.g0;
                    if (z5) {
                        arrayList4.add(new na(9, true));
                    } else {
                        arrayList4.add(new na(7, false));
                    }
                    ArrayList arrayList5 = this.g0;
                    if (yg2.V(this.m0)) {
                        i4 = 2131753560;
                    }
                    arrayList5.add(new er0(6, qo6.M0(i4, null)));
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
                    arrayList6.add(new er0(boost2, z2, this.h0));
                }
                boolean z6 = this.e0;
                ArrayList arrayList7 = this.g0;
                if (z6) {
                    arrayList7.add(new na(9, true));
                } else {
                    arrayList7.add(new na(7, false));
                }
                ArrayList arrayList8 = this.g0;
                if (yg2.V(this.m0)) {
                    i4 = 2131753560;
                }
                arrayList8.add(new er0(6, qo6.M0(i4, null)));
            }
            this.g0.add(new er0(1, qo6.M0(2131748553, null)));
            this.g0.add(new er0(3, this.X.boost_url));
            if (kq7.w1(this.W).r4.f2.f && yg2.N(this.m0)) {
                ArrayList arrayList9 = this.g0;
                if (yg2.V(this.m0)) {
                    i = 2131753224;
                } else {
                    i = 2131753223;
                }
                arrayList9.add(new er0(6, qo6.M0(i, null)));
                this.g0.add(new na(10, true));
                ArrayList arrayList10 = this.g0;
                if (yg2.V(this.m0)) {
                    i2 = 2131753458;
                } else {
                    i2 = 2131753457;
                }
                arrayList10.add(new er0(6, qo6.M0(i2, null)));
            } else {
                this.g0.add(new er0(6, ""));
            }
            this.g0.add(new na(15, false));
        }
        zq0 zq0Var = this.j0;
        if (z) {
            zq0Var.E(arrayList, this.g0);
        } else {
            zq0Var.f();
        }
    }

    @Override
    public final View createView(Context context) {
        View createView = super.createView(context);
        Q0(false);
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        this.c.setItemAnimator(lh3Var);
        this.c.setOnItemClickListener(new k0(this, context, (byte) 2));
        Activity parentActivity = getParentActivity();
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.l0 = linearLayout;
        linearLayout.setOrientation(1);
        this.l0.addView(new ar0(parentActivity), tzg.t(100, 100, 17, 0, 120, 0, 0));
        ((ViewGroup) this.fragmentView).addView(this.l0, tzg.e(-1, -2, 17));
        this.l0.setAlpha(0.0f);
        opc opcVar = this.X;
        LinearLayout linearLayout2 = this.l0;
        if (opcVar == null) {
            linearLayout2.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
            getMessagesController().I0().a(this.V, new xq0(this, (byte) 1));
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
        if (i == e38.Y2) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            List fragmentStack = getParentLayout().getFragmentStack();
            e eVar3 = null;
            if (fragmentStack.size() >= 2) {
                eVar = (e) xr1.n(2, fragmentStack);
            } else {
                eVar = null;
            }
            if (eVar instanceof cd2) {
                ((ActionBarLayout) getParentLayout()).c0(eVar, false);
            }
            List fragmentStack2 = getParentLayout().getFragmentStack();
            if (fragmentStack2.size() >= 2) {
                eVar2 = (e) xr1.n(2, fragmentStack2);
            } else {
                eVar2 = null;
            }
            if (booleanValue) {
                if (fragmentStack2.size() >= 3) {
                    eVar3 = (e) xr1.n(3, fragmentStack2);
                }
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof rx1) {
                    tp0.f(eVar3, chat, true);
                }
                if (eVar2 instanceof rx1) {
                    tp0.f(eVar2, chat, true);
                    return;
                }
                return;
            }
            finishFragment();
            if ((eVar2 instanceof ProfileActivity) || (eVar2 instanceof rx1)) {
                tp0.f(eVar2, chat, false);
            }
        } else if (i == e38.v3) {
            if (this.V == ((Long) objArr[2]).longValue()) {
                this.X = (opc) objArr[0];
                this.Y = (uj1) objArr[1];
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.Y2);
        getNotificationCenter().b(this, e38.v3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.Y2);
        getNotificationCenter().n(this, e38.v3);
        super.onFragmentDestroy();
    }

    @Override
    public final to9 s0() {
        return this.j0;
    }
}
