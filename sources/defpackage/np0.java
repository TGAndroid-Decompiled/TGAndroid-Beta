package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.util.Objects;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class np0 extends oa {
    public final up0 d;

    public np0(up0 up0Var) {
        this.d = up0Var;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return ((tp0) this.d.d0.get(hh9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.d.d0.size();
    }

    @Override
    public final int d(int i) {
        return ((tp0) this.d.d0.get(i)).a;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        up0 up0Var;
        int i2;
        tp0 tp0Var;
        String a0;
        int i3 = hh9Var.f;
        if (i3 != 4 && i3 != 14 && i3 != 15) {
            if (i3 != 1 && i3 != 12 && i3 != 16) {
                if (i3 == 0) {
                    pbb pbbVar = (pbb) hh9Var.a;
                    pbbVar.a(Integer.toString(this.d.U.level), 0, null, ki6.M0(2131753146, null));
                    up0 up0Var2 = this.d;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = up0Var2.U.premium_audience;
                    int i4 = 2131746683;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.d.U.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (bf2.V(this.d.j0)) {
                                i4 = 2131746573;
                            }
                            pbbVar.a(str, 1, concat, ki6.M0(i4, null));
                            pbbVar.a(String.valueOf(this.d.U.boosts), 2, null, ki6.M0(2131753149, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                            pbbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, ki6.M0(2131753144, null));
                            pbbVar.setPadding(bm.M(23.0f), pbbVar.getPaddingTop(), bm.M(23.0f), pbbVar.getPaddingBottom());
                            return;
                        }
                    }
                    if (bf2.V(up0Var2.j0)) {
                        i4 = 2131746573;
                    }
                    pbbVar.a("~0", 1, "0%", ki6.M0(i4, null));
                    pbbVar.a(String.valueOf(this.d.U.boosts), 2, null, ki6.M0(2131753149, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
                    pbbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, ki6.M0(2131753144, null));
                    pbbVar.setPadding(bm.M(23.0f), pbbVar.getPaddingTop(), bm.M(23.0f), pbbVar.getPaddingBottom());
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((tp0) this.d.d0.get(i)).d;
                    TLRPC.User X1 = oj7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
                    t35 t35Var = (t35) hh9Var.a;
                    int i5 = boost.multiplier;
                    long j = boost.expires;
                    if (i5 > 1) {
                        a0 = ki6.a0("BoostsExpireOn", null, 2131753148, ki6.r(j, false));
                    } else {
                        a0 = ki6.a0("BoostExpireOn", null, 2131753648, ki6.r(j, false));
                    }
                    t35Var.d(X1, by2.p(X1), a0, !((tp0) this.d.d0.get(i)).f);
                    t35Var.setStatus(boost);
                    t35Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    qvb qvbVar = (qvb) hh9Var.a;
                    qvbVar.setText(((tp0) this.d.d0.get(i)).c);
                    qvbVar.setTextColor(gyb.p1(0.875f, -1));
                    return;
                } else if (i3 == 9) {
                    eq6 eq6Var = (eq6) hh9Var.a;
                    up0 up0Var3 = this.d;
                    if (up0Var3.e0 == 0) {
                        eq6Var.b(2131230874, 5, ki6.G(up0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        eq6Var.b(2131230874, 5, ki6.G(up0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((cc6) hh9Var.a).setLink(((tp0) this.d.d0.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((tp0) this.d.d0.get(i)).e;
                    w35 w35Var = (w35) hh9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        w35Var.d(prepaidGiveaway, ki6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), ki6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", ki6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !tp0Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        w35Var.d(prepaidGiveaway, ki6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), ki6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !tp0Var.f);
                    }
                    w35Var.setImage(prepaidGiveaway);
                    w35Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                        up0 up0Var4 = this.d;
                        up0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(up0Var4.p0), Integer.valueOf(this.d.o0))));
                        this.d.W.g();
                        up0 up0Var5 = this.d;
                        up0Var5.W.a(0, ki6.G(up0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                        if (oj7.s1(this.d.T).n4.X1.f && (i2 = (up0Var = this.d).o0) > 0 && i2 != up0Var.p0) {
                            up0Var.W.a(1, ki6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        up0 up0Var6 = this.d;
                        up0Var6.W.setInitialTabId(up0Var6.e0);
                        this.d.W.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            cm1 cm1Var = (cm1) hh9Var.a;
            cm1Var.setTitle(((tp0) this.d.d0.get(i)).c);
            cm1Var.c(false);
            if (hh9Var.f == 12) {
                cm1Var.setPadding(bm.M(3.0f), cm1Var.getPaddingTop(), cm1Var.getPaddingRight(), cm1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        ViewGroup pbbVar;
        ViewGroup viewGroup2;
        cyb cybVar;
        int i2;
        cyb cybVar2;
        up0 up0Var = this.d;
        switch (i) {
            case 0:
                pbbVar = new pbb(up0Var.getParentActivity(), 2);
                viewGroup2 = pbbVar;
                break;
            case 1:
            case 16:
                ViewGroup cm1Var = new cm1(up0Var.getParentActivity(), null);
                cm1Var.setPadding(cm1Var.getPaddingLeft(), bm.M(16.0f), cm1Var.getRight(), bm.M(16.0f));
                viewGroup2 = cm1Var;
                break;
            case 2:
                viewGroup2 = new cma(viewGroup.getContext(), 0, 0);
                break;
            case 3:
                cc6 cc6Var = new cc6(up0Var.getParentActivity(), up0Var, null, false, false);
                cc6Var.d.setVisibility(8);
                cc6Var.a.setGravity(17);
                cc6Var.h.setVisibility(8);
                cc6Var.w.setVisibility(8);
                cc6Var.setPadding(bm.M(11.0f), 0, bm.M(11.0f), bm.M(24.0f));
                viewGroup2 = cc6Var;
                break;
            case 4:
            default:
                bbd.b();
                return null;
            case 5:
                viewGroup2 = new t35(up0Var.getParentActivity());
                break;
            case 6:
                Context context = viewGroup.getContext();
                cybVar = ((e) up0Var).resourceProvider;
                viewGroup2 = new qvb(20, cybVar, context);
                break;
            case 7:
                viewGroup2 = new yn4(up0Var.getParentActivity(), 8, (byte) 0);
                break;
            case 8:
                pbbVar = new b6(up0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(up0Var.getParentActivity());
                if (bf2.V(up0Var.j0)) {
                    i2 = 2131747880;
                } else {
                    i2 = 2131747881;
                }
                jo4.u(14.0f, i2, 1, textView, null);
                izb.X(textView, gyb.s6, null);
                textView.setGravity(17);
                pbbVar.addView(textView, l3f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                viewGroup2 = pbbVar;
                break;
            case 9:
                mp0 mp0Var = new mp0(up0Var.getParentActivity(), null, (byte) 0);
                mp0Var.a(gyb.p6, gyb.o6);
                viewGroup2 = mp0Var;
                break;
            case 10:
                avb avbVar = new avb(up0Var.getParentActivity());
                avbVar.o(2131232182, ki6.a0(null, null, 2131753499, new Object[0]), false);
                avbVar.s = 64;
                int i3 = gyb.k6;
                avbVar.g(i3, i3);
                viewGroup2 = avbVar;
                break;
            case 11:
                viewGroup2 = new w35(up0Var.getParentActivity());
                break;
            case 12:
                cm1 cm1Var2 = new cm1(up0Var.getParentActivity(), null);
                cm1Var2.setPadding(cm1Var2.getPaddingLeft(), bm.M(16.0f), cm1Var2.getRight(), bm.M(8.0f));
                viewGroup2 = cm1Var2;
                break;
            case 13:
                Activity parentActivity = up0Var.getParentActivity();
                cybVar2 = ((e) up0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, cybVar2);
                up0Var.W = scrollSlidingTextTabStrip;
                int i4 = gyb.oi;
                int i5 = gyb.ni;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                up0Var.W.setCompactPills(true);
                p7a p7aVar = new p7a(this, up0Var.getParentActivity());
                up0Var.W.setDelegate(new ekd(this));
                p7aVar.addView(up0Var.W, l3f.c(48.0f, -2));
                viewGroup2 = p7aVar;
                break;
            case 14:
                viewGroup2 = up0Var.p0(up0Var.getParentActivity());
                break;
            case 15:
                wb wbVar = new wb((byte) 1, up0Var.getParentActivity(), this);
                wbVar.setTag(-33024);
                viewGroup2 = wbVar;
                break;
        }
        return g37.h(viewGroup2, viewGroup2, -1, -2);
    }
}
