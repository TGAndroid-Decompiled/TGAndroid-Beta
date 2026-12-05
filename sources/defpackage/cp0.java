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
public final class cp0 extends la {
    public final jp0 d;

    public cp0(jp0 jp0Var) {
        this.d = jp0Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return ((ip0) this.d.d0.get(ue9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.d.d0.size();
    }

    @Override
    public final int d(int i) {
        return ((ip0) this.d.d0.get(i)).a;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        jp0 jp0Var;
        int i2;
        ip0 ip0Var;
        String a0;
        int i3 = ue9Var.f;
        if (i3 != 4 && i3 != 14 && i3 != 15) {
            if (i3 != 1 && i3 != 12 && i3 != 16) {
                if (i3 == 0) {
                    w8b w8bVar = (w8b) ue9Var.a;
                    w8bVar.a(Integer.toString(this.d.U.level), 0, null, ag6.M0(2131753144, null));
                    jp0 jp0Var2 = this.d;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = jp0Var2.U.premium_audience;
                    int i4 = 2131746715;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.d.U.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (ne2.V(this.d.j0)) {
                                i4 = 2131746605;
                            }
                            w8bVar.a(str, 1, concat, ag6.M0(i4, null));
                            w8bVar.a(String.valueOf(this.d.U.boosts), 2, null, ag6.M0(2131753147, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                            w8bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, ag6.M0(2131753142, null));
                            w8bVar.setPadding(pl.M(23.0f), w8bVar.getPaddingTop(), pl.M(23.0f), w8bVar.getPaddingBottom());
                            return;
                        }
                    }
                    if (ne2.V(jp0Var2.j0)) {
                        i4 = 2131746605;
                    }
                    w8bVar.a("~0", 1, "0%", ag6.M0(i4, null));
                    w8bVar.a(String.valueOf(this.d.U.boosts), 2, null, ag6.M0(2131753147, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
                    w8bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, ag6.M0(2131753142, null));
                    w8bVar.setPadding(pl.M(23.0f), w8bVar.getPaddingTop(), pl.M(23.0f), w8bVar.getPaddingBottom());
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((ip0) this.d.d0.get(i)).d;
                    TLRPC.User X1 = kh7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
                    r15 r15Var = (r15) ue9Var.a;
                    int i5 = boost.multiplier;
                    long j = boost.expires;
                    if (i5 > 1) {
                        a0 = ag6.a0("BoostsExpireOn", null, 2131753146, ag6.r(j, false));
                    } else {
                        a0 = ag6.a0("BoostExpireOn", null, 2131753646, ag6.r(j, false));
                    }
                    r15Var.d(X1, ix2.p(X1), a0, !((ip0) this.d.d0.get(i)).f);
                    r15Var.setStatus(boost);
                    r15Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    tsb tsbVar = (tsb) ue9Var.a;
                    tsbVar.setText(((ip0) this.d.d0.get(i)).c);
                    tsbVar.setTextColor(lvb.p1(0.875f, -1));
                    return;
                } else if (i3 == 9) {
                    tn6 tn6Var = (tn6) ue9Var.a;
                    jp0 jp0Var3 = this.d;
                    if (jp0Var3.e0 == 0) {
                        tn6Var.b(2131230874, 5, ag6.G(jp0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        tn6Var.b(2131230874, 5, ag6.G(jp0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((r96) ue9Var.a).setLink(((ip0) this.d.d0.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((ip0) this.d.d0.get(i)).e;
                    u15 u15Var = (u15) ue9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        u15Var.d(prepaidGiveaway, ag6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), ag6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", ag6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !ip0Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        u15Var.d(prepaidGiveaway, ag6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), ag6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !ip0Var.f);
                    }
                    u15Var.setImage(prepaidGiveaway);
                    u15Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                        jp0 jp0Var4 = this.d;
                        jp0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(jp0Var4.p0), Integer.valueOf(this.d.o0))));
                        this.d.W.f();
                        jp0 jp0Var5 = this.d;
                        jp0Var5.W.a(0, ag6.G(jp0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                        if (kh7.s1(this.d.T).n4.Z1.f && (i2 = (jp0Var = this.d).o0) > 0 && i2 != jp0Var.p0) {
                            jp0Var.W.a(1, ag6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        jp0 jp0Var6 = this.d;
                        jp0Var6.W.setInitialTabId(jp0Var6.e0);
                        this.d.W.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            rl1 rl1Var = (rl1) ue9Var.a;
            rl1Var.setTitle(((ip0) this.d.d0.get(i)).c);
            rl1Var.c(false);
            if (ue9Var.f == 12) {
                rl1Var.setPadding(pl.M(3.0f), rl1Var.getPaddingTop(), rl1Var.getPaddingRight(), rl1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        ViewGroup w8bVar;
        ViewGroup viewGroup2;
        hvb hvbVar;
        int i2;
        hvb hvbVar2;
        jp0 jp0Var = this.d;
        switch (i) {
            case 0:
                w8bVar = new w8b(jp0Var.getParentActivity(), 2);
                viewGroup2 = w8bVar;
                break;
            case 1:
            case 16:
                ViewGroup rl1Var = new rl1(jp0Var.getParentActivity(), null);
                rl1Var.setPadding(rl1Var.getPaddingLeft(), pl.M(16.0f), rl1Var.getRight(), pl.M(16.0f));
                viewGroup2 = rl1Var;
                break;
            case 2:
                viewGroup2 = new mja(viewGroup.getContext(), 0, 0);
                break;
            case 3:
                r96 r96Var = new r96(jp0Var.getParentActivity(), jp0Var, null, false, false);
                r96Var.d.setVisibility(8);
                r96Var.a.setGravity(17);
                r96Var.h.setVisibility(8);
                r96Var.w.setVisibility(8);
                r96Var.setPadding(pl.M(11.0f), 0, pl.M(11.0f), pl.M(24.0f));
                viewGroup2 = r96Var;
                break;
            case 4:
            default:
                b8d.b();
                return null;
            case 5:
                viewGroup2 = new r15(jp0Var.getParentActivity());
                break;
            case 6:
                Context context = viewGroup.getContext();
                hvbVar = ((e) jp0Var).resourceProvider;
                viewGroup2 = new tsb(20, hvbVar, context);
                break;
            case 7:
                viewGroup2 = new cn4(jp0Var.getParentActivity(), 8, (byte) 0);
                break;
            case 8:
                w8bVar = new b6(jp0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(jp0Var.getParentActivity());
                if (ne2.V(jp0Var.j0)) {
                    i2 = 2131747912;
                } else {
                    i2 = 2131747913;
                }
                tg4.v(14.0f, i2, 1, textView, null);
                jwb.X(textView, lvb.y6, null);
                textView.setGravity(17);
                w8bVar.addView(textView, j0f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                viewGroup2 = w8bVar;
                break;
            case 9:
                bp0 bp0Var = new bp0(jp0Var.getParentActivity(), (byte) 0);
                bp0Var.a(lvb.v6, lvb.u6);
                viewGroup2 = bp0Var;
                break;
            case 10:
                dsb dsbVar = new dsb(jp0Var.getParentActivity());
                dsbVar.o(2131232180, ag6.a0(null, null, 2131753497, new Object[0]), false);
                dsbVar.s = 64;
                int i3 = lvb.q6;
                dsbVar.g(i3, i3);
                viewGroup2 = dsbVar;
                break;
            case 11:
                viewGroup2 = new u15(jp0Var.getParentActivity());
                break;
            case 12:
                rl1 rl1Var2 = new rl1(jp0Var.getParentActivity(), null);
                rl1Var2.setPadding(rl1Var2.getPaddingLeft(), pl.M(16.0f), rl1Var2.getRight(), pl.M(8.0f));
                viewGroup2 = rl1Var2;
                break;
            case 13:
                Activity parentActivity = jp0Var.getParentActivity();
                hvbVar2 = ((e) jp0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, hvbVar2);
                jp0Var.W = scrollSlidingTextTabStrip;
                int i4 = lvb.wi;
                int i5 = lvb.vi;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                fu fuVar = new fu(this, jp0Var.getParentActivity());
                jp0Var.W.setDelegate(new ghd(this));
                fuVar.addView(jp0Var.W, j0f.c(48.0f, -2));
                viewGroup2 = fuVar;
                break;
            case 14:
                viewGroup2 = jp0Var.o0(jp0Var.getParentActivity());
                break;
            case 15:
                tb tbVar = new tb((byte) 1, jp0Var.getParentActivity(), this);
                tbVar.setTag(-33024);
                viewGroup2 = tbVar;
                break;
        }
        return wx6.h(viewGroup2, viewGroup2, -1, -2);
    }
}
