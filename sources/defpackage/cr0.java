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
public final class cr0 extends oa {
    public final jr0 d;

    public cr0(jr0 jr0Var) {
        this.d = jr0Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return ((ir0) this.d.g0.get(vo9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.d.g0.size();
    }

    @Override
    public final int d(int i) {
        return ((ir0) this.d.g0.get(i)).a;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        jr0 jr0Var;
        int i2;
        ir0 ir0Var;
        String a0;
        int i3 = vo9Var.f;
        if (i3 != 4 && i3 != 14 && i3 != 15) {
            if (i3 != 1 && i3 != 12 && i3 != 16) {
                if (i3 == 0) {
                    hkb hkbVar = (hkb) vo9Var.a;
                    hkbVar.a(Integer.toString(this.d.X.level), 0, null, uo6.M0(2131753114, null));
                    jr0 jr0Var2 = this.d;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = jr0Var2.X.premium_audience;
                    int i4 = 2131746605;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.d.X.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (fh2.V(this.d.m0)) {
                                i4 = 2131746495;
                            }
                            hkbVar.a(str, 1, concat, uo6.M0(i4, null));
                            hkbVar.a(String.valueOf(this.d.X.boosts), 2, null, uo6.M0(2131753117, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.X;
                            hkbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, uo6.M0(2131753112, null));
                            hkbVar.setPadding(cn.M(23.0f), hkbVar.getPaddingTop(), cn.M(23.0f), hkbVar.getPaddingBottom());
                            return;
                        }
                    }
                    if (fh2.V(jr0Var2.m0)) {
                        i4 = 2131746495;
                    }
                    hkbVar.a("~0", 1, "0%", uo6.M0(i4, null));
                    hkbVar.a(String.valueOf(this.d.X.boosts), 2, null, uo6.M0(2131753117, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.X;
                    hkbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, uo6.M0(2131753112, null));
                    hkbVar.setPadding(cn.M(23.0f), hkbVar.getPaddingTop(), cn.M(23.0f), hkbVar.getPaddingBottom());
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((ir0) this.d.g0.get(i)).d;
                    TLRPC.User b2 = cq7.w1(this.d.W).b2(Long.valueOf(boost.user_id));
                    c95 c95Var = (c95) vo9Var.a;
                    int i5 = boost.multiplier;
                    long j = boost.expires;
                    if (i5 > 1) {
                        a0 = uo6.a0("BoostsExpireOn", null, 2131753116, uo6.r(j, false));
                    } else {
                        a0 = uo6.a0("BoostExpireOn", null, 2131753616, uo6.r(j, false));
                    }
                    c95Var.d(b2, h03.p(b2), a0, !((ir0) this.d.g0.get(i)).f);
                    c95Var.setStatus(boost);
                    c95Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    m4c m4cVar = (m4c) vo9Var.a;
                    m4cVar.setText(((ir0) this.d.g0.get(i)).c);
                    m4cVar.setTextColor(d7c.q1(0.875f, -1));
                    return;
                } else if (i3 == 9) {
                    sw6 sw6Var = (sw6) vo9Var.a;
                    jr0 jr0Var3 = this.d;
                    if (jr0Var3.h0 == 0) {
                        sw6Var.b(2131230875, 5, uo6.G(jr0Var3.d0, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        sw6Var.b(2131230875, 5, uo6.G(jr0Var3.f0, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((ni6) vo9Var.a).setLink(((ir0) this.d.g0.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((ir0) this.d.g0.get(i)).e;
                    f95 f95Var = (f95) vo9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        f95Var.d(prepaidGiveaway, uo6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), uo6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", uo6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !ir0Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        f95Var.d(prepaidGiveaway, uo6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), uo6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !ir0Var.f);
                    }
                    f95Var.setImage(prepaidGiveaway);
                    f95Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    if (this.d.Z.getTag() == null || ((Integer) this.d.Z.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.s0), Integer.valueOf(this.d.r0))) {
                        jr0 jr0Var4 = this.d;
                        jr0Var4.Z.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(jr0Var4.s0), Integer.valueOf(this.d.r0))));
                        this.d.Z.g();
                        jr0 jr0Var5 = this.d;
                        jr0Var5.Z.a(0, uo6.G(jr0Var5.s0, "BoostingBoostsCount", new Object[0]), null);
                        if (cq7.w1(this.d.W).r4.d2.f && (i2 = (jr0Var = this.d).r0) > 0 && i2 != jr0Var.s0) {
                            jr0Var.Z.a(1, uo6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        jr0 jr0Var6 = this.d;
                        jr0Var6.Z.setInitialTabId(jr0Var6.h0);
                        this.d.Z.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            un1 un1Var = (un1) vo9Var.a;
            un1Var.setTitle(((ir0) this.d.g0.get(i)).c);
            un1Var.c(false);
            if (vo9Var.f == 12) {
                un1Var.setPadding(cn.M(3.0f), un1Var.getPaddingTop(), un1Var.getPaddingRight(), un1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        ViewGroup hkbVar;
        ViewGroup viewGroup2;
        z6c z6cVar;
        int i2;
        z6c z6cVar2;
        jr0 jr0Var = this.d;
        switch (i) {
            case 0:
                hkbVar = new hkb(jr0Var.getParentActivity(), 2);
                viewGroup2 = hkbVar;
                break;
            case 1:
            case 16:
                ViewGroup un1Var = new un1(jr0Var.getParentActivity(), null);
                un1Var.setPadding(un1Var.getPaddingLeft(), cn.M(16.0f), un1Var.getRight(), cn.M(16.0f));
                viewGroup2 = un1Var;
                break;
            case 2:
                viewGroup2 = new qua(viewGroup.getContext(), 0, 0);
                break;
            case 3:
                ni6 ni6Var = new ni6(jr0Var.getParentActivity(), jr0Var, null, false, false);
                ni6Var.d.setVisibility(8);
                ni6Var.a.setGravity(17);
                ni6Var.h.setVisibility(8);
                ni6Var.w.setVisibility(8);
                ni6Var.setPadding(cn.M(11.0f), 0, cn.M(11.0f), cn.M(24.0f));
                viewGroup2 = ni6Var;
                break;
            case 4:
            default:
                pod.b();
                return null;
            case 5:
                viewGroup2 = new c95(jr0Var.getParentActivity());
                break;
            case 6:
                Context context = viewGroup.getContext();
                z6cVar = ((e) jr0Var).resourceProvider;
                viewGroup2 = new m4c(20, z6cVar, context);
                break;
            case 7:
                viewGroup2 = new us4(jr0Var.getParentActivity(), 8, (byte) 0);
                break;
            case 8:
                hkbVar = new b6(jr0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(jr0Var.getParentActivity());
                if (fh2.V(jr0Var.m0)) {
                    i2 = 2131747803;
                } else {
                    i2 = 2131747804;
                }
                pl4.u(14.0f, i2, 1, textView, null);
                f8c.X(textView, d7c.s6, null);
                textView.setGravity(17);
                hkbVar.addView(textView, eff.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                viewGroup2 = hkbVar;
                break;
            case 9:
                br0 br0Var = new br0(jr0Var.getParentActivity(), null, (byte) 0);
                br0Var.a(d7c.p6, d7c.o6);
                viewGroup2 = br0Var;
                break;
            case 10:
                w3c w3cVar = new w3c(jr0Var.getParentActivity());
                w3cVar.o(2131232187, uo6.a0(null, null, 2131753467, new Object[0]), false);
                w3cVar.s = 64;
                int i3 = d7c.k6;
                w3cVar.g(i3, i3);
                viewGroup2 = w3cVar;
                break;
            case 11:
                viewGroup2 = new f95(jr0Var.getParentActivity());
                break;
            case 12:
                un1 un1Var2 = new un1(jr0Var.getParentActivity(), null);
                un1Var2.setPadding(un1Var2.getPaddingLeft(), cn.M(16.0f), un1Var2.getRight(), cn.M(8.0f));
                viewGroup2 = un1Var2;
                break;
            case 13:
                Activity parentActivity = jr0Var.getParentActivity();
                z6cVar2 = ((e) jr0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, z6cVar2);
                jr0Var.Z = scrollSlidingTextTabStrip;
                int i4 = d7c.oi;
                int i5 = d7c.ni;
                scrollSlidingTextTabStrip.P = i4;
                scrollSlidingTextTabStrip.Q = i5;
                scrollSlidingTextTabStrip.updateColors();
                jr0Var.Z.setCompactPills(true);
                xfa xfaVar = new xfa(this, jr0Var.getParentActivity());
                jr0Var.Z.setDelegate(new wvd(this, (byte) 11));
                xfaVar.addView(jr0Var.Z, eff.c(48.0f, -2));
                viewGroup2 = xfaVar;
                break;
            case 14:
                viewGroup2 = jr0Var.w0(jr0Var.getParentActivity());
                break;
            case 15:
                wb wbVar = new wb((byte) 1, jr0Var.getParentActivity(), this);
                wbVar.setTag(-33024);
                viewGroup2 = wbVar;
                break;
        }
        return jz6.h(viewGroup2, viewGroup2, -1, -2);
    }
}
