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
    public final boolean D(pd9 pd9Var) {
        return ((ip0) this.d.d0.get(pd9Var.b())).b;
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
    public final void t(pd9 pd9Var, int i) {
        jp0 jp0Var;
        int i2;
        ip0 ip0Var;
        String a0;
        int i3 = pd9Var.f;
        if (i3 != 4 && i3 != 14 && i3 != 15) {
            if (i3 != 1 && i3 != 12 && i3 != 16) {
                if (i3 == 0) {
                    j7b j7bVar = (j7b) pd9Var.a;
                    j7bVar.a(Integer.toString(this.d.U.level), 0, null, qf6.M0(2131753144, null));
                    jp0 jp0Var2 = this.d;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = jp0Var2.U.premium_audience;
                    int i4 = 2131746755;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.d.U.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (oe2.V(this.d.j0)) {
                                i4 = 2131746645;
                            }
                            j7bVar.a(str, 1, concat, qf6.M0(i4, null));
                            j7bVar.a(String.valueOf(this.d.U.boosts), 2, null, qf6.M0(2131753147, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                            j7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, qf6.M0(2131753142, null));
                            j7bVar.setPadding(pl.M(23.0f), j7bVar.getPaddingTop(), pl.M(23.0f), j7bVar.getPaddingBottom());
                            return;
                        }
                    }
                    if (oe2.V(jp0Var2.j0)) {
                        i4 = 2131746645;
                    }
                    j7bVar.a("~0", 1, "0%", qf6.M0(i4, null));
                    j7bVar.a(String.valueOf(this.d.U.boosts), 2, null, qf6.M0(2131753147, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
                    j7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, qf6.M0(2131753142, null));
                    j7bVar.setPadding(pl.M(23.0f), j7bVar.getPaddingTop(), pl.M(23.0f), j7bVar.getPaddingBottom());
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((ip0) this.d.d0.get(i)).d;
                    TLRPC.User X1 = ah7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
                    j15 j15Var = (j15) pd9Var.a;
                    int i5 = boost.multiplier;
                    long j = boost.expires;
                    if (i5 > 1) {
                        a0 = qf6.a0("BoostsExpireOn", null, 2131753146, qf6.r(j, false));
                    } else {
                        a0 = qf6.a0("BoostExpireOn", null, 2131753646, qf6.r(j, false));
                    }
                    j15Var.d(X1, jx2.p(X1), a0, !((ip0) this.d.d0.get(i)).f);
                    j15Var.setStatus(boost);
                    j15Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    grb grbVar = (grb) pd9Var.a;
                    grbVar.setText(((ip0) this.d.d0.get(i)).c);
                    grbVar.setTextColor(wtb.p1(0.875f, -1));
                    return;
                } else if (i3 == 9) {
                    jn6 jn6Var = (jn6) pd9Var.a;
                    jp0 jp0Var3 = this.d;
                    if (jp0Var3.e0 == 0) {
                        jn6Var.b(2131230874, 5, qf6.G(jp0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        jn6Var.b(2131230874, 5, qf6.G(jp0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((h96) pd9Var.a).setLink(((ip0) this.d.d0.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((ip0) this.d.d0.get(i)).e;
                    m15 m15Var = (m15) pd9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        m15Var.d(prepaidGiveaway, qf6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), qf6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", qf6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !ip0Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        m15Var.d(prepaidGiveaway, qf6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), qf6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !ip0Var.f);
                    }
                    m15Var.setImage(prepaidGiveaway);
                    m15Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                        jp0 jp0Var4 = this.d;
                        jp0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(jp0Var4.p0), Integer.valueOf(this.d.o0))));
                        this.d.W.f();
                        jp0 jp0Var5 = this.d;
                        jp0Var5.W.a(0, qf6.G(jp0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                        if (ah7.s1(this.d.T).n4.Y1.f && (i2 = (jp0Var = this.d).o0) > 0 && i2 != jp0Var.p0) {
                            jp0Var.W.a(1, qf6.G(i2, "BoostingGiftsCount", new Object[0]), null);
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
            sl1 sl1Var = (sl1) pd9Var.a;
            sl1Var.setTitle(((ip0) this.d.d0.get(i)).c);
            sl1Var.c(false);
            if (pd9Var.f == 12) {
                sl1Var.setPadding(pl.M(3.0f), sl1Var.getPaddingTop(), sl1Var.getPaddingRight(), sl1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ViewGroup j7bVar;
        ViewGroup viewGroup2;
        stb stbVar;
        int i2;
        stb stbVar2;
        jp0 jp0Var = this.d;
        switch (i) {
            case 0:
                j7bVar = new j7b(jp0Var.getParentActivity(), 2);
                viewGroup2 = j7bVar;
                break;
            case 1:
            case 16:
                ViewGroup sl1Var = new sl1(jp0Var.getParentActivity(), null);
                sl1Var.setPadding(sl1Var.getPaddingLeft(), pl.M(16.0f), sl1Var.getRight(), pl.M(16.0f));
                viewGroup2 = sl1Var;
                break;
            case 2:
                viewGroup2 = new fia(viewGroup.getContext(), 0, 0);
                break;
            case 3:
                h96 h96Var = new h96(jp0Var.getParentActivity(), jp0Var, null, false, false);
                h96Var.d.setVisibility(8);
                h96Var.a.setGravity(17);
                h96Var.h.setVisibility(8);
                h96Var.w.setVisibility(8);
                h96Var.setPadding(pl.M(11.0f), 0, pl.M(11.0f), pl.M(24.0f));
                viewGroup2 = h96Var;
                break;
            case 4:
            default:
                h7d.b();
                return null;
            case 5:
                viewGroup2 = new j15(jp0Var.getParentActivity());
                break;
            case 6:
                Context context = viewGroup.getContext();
                stbVar = ((e) jp0Var).resourceProvider;
                viewGroup2 = new grb(20, stbVar, context);
                break;
            case 7:
                viewGroup2 = new tm4(jp0Var.getParentActivity(), 8, (byte) 0);
                break;
            case 8:
                j7bVar = new b6(jp0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(jp0Var.getParentActivity());
                if (oe2.V(jp0Var.j0)) {
                    i2 = 2131747952;
                } else {
                    i2 = 2131747953;
                }
                en4.u(14.0f, i2, 1, textView, null);
                uub.X(textView, wtb.y6, null);
                textView.setGravity(17);
                j7bVar.addView(textView, sye.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                viewGroup2 = j7bVar;
                break;
            case 9:
                bp0 bp0Var = new bp0(jp0Var.getParentActivity(), (byte) 0);
                bp0Var.a(wtb.v6, wtb.u6);
                viewGroup2 = bp0Var;
                break;
            case 10:
                qqb qqbVar = new qqb(jp0Var.getParentActivity());
                qqbVar.o(2131232180, qf6.a0(null, null, 2131753497, new Object[0]), false);
                qqbVar.s = 64;
                int i3 = wtb.q6;
                qqbVar.g(i3, i3);
                viewGroup2 = qqbVar;
                break;
            case 11:
                viewGroup2 = new m15(jp0Var.getParentActivity());
                break;
            case 12:
                sl1 sl1Var2 = new sl1(jp0Var.getParentActivity(), null);
                sl1Var2.setPadding(sl1Var2.getPaddingLeft(), pl.M(16.0f), sl1Var2.getRight(), pl.M(8.0f));
                viewGroup2 = sl1Var2;
                break;
            case 13:
                Activity parentActivity = jp0Var.getParentActivity();
                stbVar2 = ((e) jp0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, stbVar2);
                jp0Var.W = scrollSlidingTextTabStrip;
                int i4 = wtb.wi;
                int i5 = wtb.vi;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                fu fuVar = new fu(this, jp0Var.getParentActivity());
                jp0Var.W.setDelegate(new rfd(this));
                fuVar.addView(jp0Var.W, sye.c(48.0f, -2));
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
        return x07.h(viewGroup2, viewGroup2, -1, -2);
    }
}
