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
public final class bp0 extends la {
    public final ip0 d;

    public bp0(ip0 ip0Var) {
        this.d = ip0Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return ((hp0) this.d.d0.get(od9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.d.d0.size();
    }

    @Override
    public final int d(int i) {
        return ((hp0) this.d.d0.get(i)).a;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        ip0 ip0Var;
        int i2;
        hp0 hp0Var;
        String a0;
        int i3 = od9Var.f;
        if (i3 != 4 && i3 != 14 && i3 != 15) {
            if (i3 != 1 && i3 != 12 && i3 != 16) {
                if (i3 == 0) {
                    i7b i7bVar = (i7b) od9Var.a;
                    i7bVar.a(Integer.toString(this.d.U.level), 0, null, of6.M0(2131753144, null));
                    ip0 ip0Var2 = this.d;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = ip0Var2.U.premium_audience;
                    int i4 = 2131746755;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.d.U.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (ne2.V(this.d.j0)) {
                                i4 = 2131746645;
                            }
                            i7bVar.a(str, 1, concat, of6.M0(i4, null));
                            i7bVar.a(String.valueOf(this.d.U.boosts), 2, null, of6.M0(2131753147, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                            i7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, of6.M0(2131753142, null));
                            i7bVar.setPadding(ol.M(23.0f), i7bVar.getPaddingTop(), ol.M(23.0f), i7bVar.getPaddingBottom());
                            return;
                        }
                    }
                    if (ne2.V(ip0Var2.j0)) {
                        i4 = 2131746645;
                    }
                    i7bVar.a("~0", 1, "0%", of6.M0(i4, null));
                    i7bVar.a(String.valueOf(this.d.U.boosts), 2, null, of6.M0(2131753147, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
                    i7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, of6.M0(2131753142, null));
                    i7bVar.setPadding(ol.M(23.0f), i7bVar.getPaddingTop(), ol.M(23.0f), i7bVar.getPaddingBottom());
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((hp0) this.d.d0.get(i)).d;
                    TLRPC.User X1 = yg7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
                    h15 h15Var = (h15) od9Var.a;
                    int i5 = boost.multiplier;
                    long j = boost.expires;
                    if (i5 > 1) {
                        a0 = of6.a0("BoostsExpireOn", null, 2131753146, of6.r(j, false));
                    } else {
                        a0 = of6.a0("BoostExpireOn", null, 2131753646, of6.r(j, false));
                    }
                    h15Var.d(X1, ix2.p(X1), a0, !((hp0) this.d.d0.get(i)).f);
                    h15Var.setStatus(boost);
                    h15Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    frb frbVar = (frb) od9Var.a;
                    frbVar.setText(((hp0) this.d.d0.get(i)).c);
                    frbVar.setTextColor(wtb.p1(0.875f, -1));
                    return;
                } else if (i3 == 9) {
                    hn6 hn6Var = (hn6) od9Var.a;
                    ip0 ip0Var3 = this.d;
                    if (ip0Var3.e0 == 0) {
                        hn6Var.b(2131230874, 5, of6.G(ip0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        hn6Var.b(2131230874, 5, of6.G(ip0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((f96) od9Var.a).setLink(((hp0) this.d.d0.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((hp0) this.d.d0.get(i)).e;
                    k15 k15Var = (k15) od9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        k15Var.d(prepaidGiveaway, of6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), of6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", of6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !hp0Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        k15Var.d(prepaidGiveaway, of6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), of6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !hp0Var.f);
                    }
                    k15Var.setImage(prepaidGiveaway);
                    k15Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                        ip0 ip0Var4 = this.d;
                        ip0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(ip0Var4.p0), Integer.valueOf(this.d.o0))));
                        this.d.W.f();
                        ip0 ip0Var5 = this.d;
                        ip0Var5.W.a(0, of6.G(ip0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                        if (yg7.s1(this.d.T).l4.Y1.f && (i2 = (ip0Var = this.d).o0) > 0 && i2 != ip0Var.p0) {
                            ip0Var.W.a(1, of6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        ip0 ip0Var6 = this.d;
                        ip0Var6.W.setInitialTabId(ip0Var6.e0);
                        this.d.W.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            rl1 rl1Var = (rl1) od9Var.a;
            rl1Var.setTitle(((hp0) this.d.d0.get(i)).c);
            rl1Var.c(false);
            if (od9Var.f == 12) {
                rl1Var.setPadding(ol.M(3.0f), rl1Var.getPaddingTop(), rl1Var.getPaddingRight(), rl1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        ViewGroup i7bVar;
        ViewGroup viewGroup2;
        rtb rtbVar;
        int i2;
        rtb rtbVar2;
        ip0 ip0Var = this.d;
        switch (i) {
            case 0:
                i7bVar = new i7b(ip0Var.getParentActivity(), 2);
                viewGroup2 = i7bVar;
                break;
            case 1:
            case 16:
                ViewGroup rl1Var = new rl1(ip0Var.getParentActivity(), null);
                rl1Var.setPadding(rl1Var.getPaddingLeft(), ol.M(16.0f), rl1Var.getRight(), ol.M(16.0f));
                viewGroup2 = rl1Var;
                break;
            case 2:
                viewGroup2 = new eia(viewGroup.getContext(), 0, 0);
                break;
            case 3:
                f96 f96Var = new f96(ip0Var.getParentActivity(), ip0Var, null, false, false);
                f96Var.d.setVisibility(8);
                f96Var.a.setGravity(17);
                f96Var.h.setVisibility(8);
                f96Var.w.setVisibility(8);
                f96Var.setPadding(ol.M(11.0f), 0, ol.M(11.0f), ol.M(24.0f));
                viewGroup2 = f96Var;
                break;
            case 4:
            default:
                g7d.b();
                return null;
            case 5:
                viewGroup2 = new h15(ip0Var.getParentActivity());
                break;
            case 6:
                Context context = viewGroup.getContext();
                rtbVar = ((e) ip0Var).resourceProvider;
                viewGroup2 = new frb(20, rtbVar, context);
                break;
            case 7:
                viewGroup2 = new sm4(ip0Var.getParentActivity(), 8, (byte) 0);
                break;
            case 8:
                i7bVar = new b6(ip0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(ip0Var.getParentActivity());
                if (ne2.V(ip0Var.j0)) {
                    i2 = 2131747952;
                } else {
                    i2 = 2131747953;
                }
                ig4.u(14.0f, i2, 1, textView, null);
                uub.X(textView, wtb.y6, null);
                textView.setGravity(17);
                i7bVar.addView(textView, sye.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                viewGroup2 = i7bVar;
                break;
            case 9:
                ap0 ap0Var = new ap0(ip0Var.getParentActivity(), (byte) 0);
                ap0Var.a(wtb.v6, wtb.u6);
                viewGroup2 = ap0Var;
                break;
            case 10:
                pqb pqbVar = new pqb(ip0Var.getParentActivity());
                pqbVar.o(2131232180, of6.a0(null, null, 2131753497, new Object[0]), false);
                pqbVar.s = 64;
                int i3 = wtb.q6;
                pqbVar.g(i3, i3);
                viewGroup2 = pqbVar;
                break;
            case 11:
                viewGroup2 = new k15(ip0Var.getParentActivity());
                break;
            case 12:
                rl1 rl1Var2 = new rl1(ip0Var.getParentActivity(), null);
                rl1Var2.setPadding(rl1Var2.getPaddingLeft(), ol.M(16.0f), rl1Var2.getRight(), ol.M(8.0f));
                viewGroup2 = rl1Var2;
                break;
            case 13:
                Activity parentActivity = ip0Var.getParentActivity();
                rtbVar2 = ((e) ip0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, rtbVar2);
                ip0Var.W = scrollSlidingTextTabStrip;
                int i4 = wtb.wi;
                int i5 = wtb.vi;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                eu euVar = new eu(this, ip0Var.getParentActivity());
                ip0Var.W.setDelegate(new rfd(this));
                euVar.addView(ip0Var.W, sye.c(48.0f, -2));
                viewGroup2 = euVar;
                break;
            case 14:
                viewGroup2 = ip0Var.o0(ip0Var.getParentActivity());
                break;
            case 15:
                tb tbVar = new tb((byte) 1, ip0Var.getParentActivity(), this);
                tbVar.setTag(-33024);
                viewGroup2 = tbVar;
                break;
        }
        return my6.h(viewGroup2, viewGroup2, -1, -2);
    }
}
