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
public final class po0 extends ka {
    public final wo0 d;

    public po0(wo0 wo0Var) {
        this.d = wo0Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return ((vo0) this.d.d0.get(yc9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.d.d0.size();
    }

    @Override
    public final int d(int i) {
        return ((vo0) this.d.d0.get(i)).a;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        wo0 wo0Var;
        int i2;
        vo0 vo0Var;
        String a0;
        int i3 = yc9Var.f;
        if (i3 != 4 && i3 != 14 && i3 != 15) {
            if (i3 != 1 && i3 != 12 && i3 != 16) {
                if (i3 == 0) {
                    p6b p6bVar = (p6b) yc9Var.a;
                    p6bVar.a(Integer.toString(this.d.U.level), 0, null, ve6.M0(2131753144, null));
                    wo0 wo0Var2 = this.d;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = wo0Var2.U.premium_audience;
                    int i4 = 2131746760;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.d.U.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (ae2.V(this.d.j0)) {
                                i4 = 2131746650;
                            }
                            p6bVar.a(str, 1, concat, ve6.M0(i4, null));
                            p6bVar.a(String.valueOf(this.d.U.boosts), 2, null, ve6.M0(2131753147, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                            p6bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, ve6.M0(2131753142, null));
                            p6bVar.setPadding(gl.M(23.0f), p6bVar.getPaddingTop(), gl.M(23.0f), p6bVar.getPaddingBottom());
                            return;
                        }
                    }
                    if (ae2.V(wo0Var2.j0)) {
                        i4 = 2131746650;
                    }
                    p6bVar.a("~0", 1, "0%", ve6.M0(i4, null));
                    p6bVar.a(String.valueOf(this.d.U.boosts), 2, null, ve6.M0(2131753147, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
                    p6bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, ve6.M0(2131753142, null));
                    p6bVar.setPadding(gl.M(23.0f), p6bVar.getPaddingTop(), gl.M(23.0f), p6bVar.getPaddingBottom());
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((vo0) this.d.d0.get(i)).d;
                    TLRPC.User X1 = fg7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
                    o05 o05Var = (o05) yc9Var.a;
                    int i5 = boost.multiplier;
                    long j = boost.expires;
                    if (i5 > 1) {
                        a0 = ve6.a0("BoostsExpireOn", null, 2131753146, ve6.r(j, false));
                    } else {
                        a0 = ve6.a0("BoostExpireOn", null, 2131753646, ve6.r(j, false));
                    }
                    o05Var.d(X1, pw2.p(X1), a0, !((vo0) this.d.d0.get(i)).f);
                    o05Var.setStatus(boost);
                    o05Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    lqb lqbVar = (lqb) yc9Var.a;
                    lqbVar.setText(((vo0) this.d.d0.get(i)).c);
                    lqbVar.setTextColor(ctb.p1(0.875f, -1));
                    return;
                } else if (i3 == 9) {
                    pm6 pm6Var = (pm6) yc9Var.a;
                    wo0 wo0Var3 = this.d;
                    if (wo0Var3.e0 == 0) {
                        pm6Var.b(2131230874, 5, ve6.G(wo0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        pm6Var.b(2131230874, 5, ve6.G(wo0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((m86) yc9Var.a).setLink(((vo0) this.d.d0.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((vo0) this.d.d0.get(i)).e;
                    r05 r05Var = (r05) yc9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        r05Var.d(prepaidGiveaway, ve6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), ve6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", ve6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !vo0Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        r05Var.d(prepaidGiveaway, ve6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), ve6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !vo0Var.f);
                    }
                    r05Var.setImage(prepaidGiveaway);
                    r05Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                        wo0 wo0Var4 = this.d;
                        wo0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(wo0Var4.p0), Integer.valueOf(this.d.o0))));
                        this.d.W.f();
                        wo0 wo0Var5 = this.d;
                        wo0Var5.W.a(0, ve6.G(wo0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                        if (fg7.s1(this.d.T).l4.X1.f && (i2 = (wo0Var = this.d).o0) > 0 && i2 != wo0Var.p0) {
                            wo0Var.W.a(1, ve6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        wo0 wo0Var6 = this.d;
                        wo0Var6.W.setInitialTabId(wo0Var6.e0);
                        this.d.W.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            el1 el1Var = (el1) yc9Var.a;
            el1Var.setTitle(((vo0) this.d.d0.get(i)).c);
            el1Var.c(false);
            if (yc9Var.f == 12) {
                el1Var.setPadding(gl.M(3.0f), el1Var.getPaddingTop(), el1Var.getPaddingRight(), el1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        ViewGroup p6bVar;
        ViewGroup viewGroup2;
        ysb ysbVar;
        int i2;
        ysb ysbVar2;
        wo0 wo0Var = this.d;
        switch (i) {
            case 0:
                p6bVar = new p6b(wo0Var.getParentActivity(), 2);
                viewGroup2 = p6bVar;
                break;
            case 1:
            case 16:
                ViewGroup el1Var = new el1(wo0Var.getParentActivity(), null);
                el1Var.setPadding(el1Var.getPaddingLeft(), gl.M(16.0f), el1Var.getRight(), gl.M(16.0f));
                viewGroup2 = el1Var;
                break;
            case 2:
                viewGroup2 = new oha(viewGroup.getContext(), 0, 0);
                break;
            case 3:
                m86 m86Var = new m86(wo0Var.getParentActivity(), wo0Var, null, false, false);
                m86Var.d.setVisibility(8);
                m86Var.a.setGravity(17);
                m86Var.h.setVisibility(8);
                m86Var.w.setVisibility(8);
                m86Var.setPadding(gl.M(11.0f), 0, gl.M(11.0f), gl.M(24.0f));
                viewGroup2 = m86Var;
                break;
            case 4:
            default:
                s5d.b();
                return null;
            case 5:
                viewGroup2 = new o05(wo0Var.getParentActivity());
                break;
            case 6:
                Context context = viewGroup.getContext();
                ysbVar = ((e) wo0Var).resourceProvider;
                viewGroup2 = new lqb(20, ysbVar, context);
                break;
            case 7:
                viewGroup2 = new zl4(wo0Var.getParentActivity(), 8, (byte) 0);
                break;
            case 8:
                p6bVar = new b6(wo0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(wo0Var.getParentActivity());
                if (ae2.V(wo0Var.j0)) {
                    i2 = 2131747957;
                } else {
                    i2 = 2131747958;
                }
                of4.v(14.0f, i2, 1, textView, null);
                aub.X(textView, ctb.y6, null);
                textView.setGravity(17);
                p6bVar.addView(textView, uxe.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                viewGroup2 = p6bVar;
                break;
            case 9:
                oo0 oo0Var = new oo0(wo0Var.getParentActivity(), (byte) 0);
                oo0Var.a(ctb.v6, ctb.u6);
                viewGroup2 = oo0Var;
                break;
            case 10:
                vpb vpbVar = new vpb(wo0Var.getParentActivity());
                vpbVar.o(2131232180, ve6.a0(null, null, 2131753497, new Object[0]), false);
                vpbVar.s = 64;
                int i3 = ctb.q6;
                vpbVar.g(i3, i3);
                viewGroup2 = vpbVar;
                break;
            case 11:
                viewGroup2 = new r05(wo0Var.getParentActivity());
                break;
            case 12:
                el1 el1Var2 = new el1(wo0Var.getParentActivity(), null);
                el1Var2.setPadding(el1Var2.getPaddingLeft(), gl.M(16.0f), el1Var2.getRight(), gl.M(8.0f));
                viewGroup2 = el1Var2;
                break;
            case 13:
                Activity parentActivity = wo0Var.getParentActivity();
                ysbVar2 = ((e) wo0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, ysbVar2);
                wo0Var.W = scrollSlidingTextTabStrip;
                int i4 = ctb.wi;
                int i5 = ctb.vi;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                rt rtVar = new rt(this, wo0Var.getParentActivity());
                wo0Var.W.setDelegate(new red(this));
                rtVar.addView(wo0Var.W, uxe.c(48.0f, -2));
                viewGroup2 = rtVar;
                break;
            case 14:
                viewGroup2 = wo0Var.n0(wo0Var.getParentActivity());
                break;
            case 15:
                sb sbVar = new sb((byte) 1, wo0Var.getParentActivity(), this);
                sbVar.setTag(-33024);
                viewGroup2 = sbVar;
                break;
        }
        return sw6.h(viewGroup2, viewGroup2, -1, -2);
    }
}
