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
public final class hp0 extends na {
    public final op0 d;

    public hp0(op0 op0Var) {
        this.d = op0Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return ((np0) this.d.d0.get(ef9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.d.d0.size();
    }

    @Override
    public final int d(int i) {
        return ((np0) this.d.d0.get(i)).a;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        op0 op0Var;
        int i2;
        np0 np0Var;
        String a0;
        int i3 = ef9Var.f;
        if (i3 != 4 && i3 != 14 && i3 != 15) {
            if (i3 != 1 && i3 != 12 && i3 != 16) {
                if (i3 == 0) {
                    f9b f9bVar = (f9b) ef9Var.a;
                    f9bVar.a(Integer.toString(this.d.U.level), 0, null, fg6.M0(2131753145, null));
                    op0 op0Var2 = this.d;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = op0Var2.U.premium_audience;
                    int i4 = 2131746716;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.d.U.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (se2.V(this.d.j0)) {
                                i4 = 2131746606;
                            }
                            f9bVar.a(str, 1, concat, fg6.M0(i4, null));
                            f9bVar.a(String.valueOf(this.d.U.boosts), 2, null, fg6.M0(2131753148, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                            f9bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, fg6.M0(2131753143, null));
                            f9bVar.setPadding(ul.M(23.0f), f9bVar.getPaddingTop(), ul.M(23.0f), f9bVar.getPaddingBottom());
                            return;
                        }
                    }
                    if (se2.V(op0Var2.j0)) {
                        i4 = 2131746606;
                    }
                    f9bVar.a("~0", 1, "0%", fg6.M0(i4, null));
                    f9bVar.a(String.valueOf(this.d.U.boosts), 2, null, fg6.M0(2131753148, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
                    f9bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, fg6.M0(2131753143, null));
                    f9bVar.setPadding(ul.M(23.0f), f9bVar.getPaddingTop(), ul.M(23.0f), f9bVar.getPaddingBottom());
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((np0) this.d.d0.get(i)).d;
                    TLRPC.User X1 = qh7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
                    x15 x15Var = (x15) ef9Var.a;
                    int i5 = boost.multiplier;
                    long j = boost.expires;
                    if (i5 > 1) {
                        a0 = fg6.a0("BoostsExpireOn", null, 2131753147, fg6.r(j, false));
                    } else {
                        a0 = fg6.a0("BoostExpireOn", null, 2131753647, fg6.r(j, false));
                    }
                    x15Var.d(X1, nx2.p(X1), a0, !((np0) this.d.d0.get(i)).f);
                    x15Var.setStatus(boost);
                    x15Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    atb atbVar = (atb) ef9Var.a;
                    atbVar.setText(((np0) this.d.d0.get(i)).c);
                    atbVar.setTextColor(svb.r1(0.875f, -1));
                    return;
                } else if (i3 == 9) {
                    zn6 zn6Var = (zn6) ef9Var.a;
                    op0 op0Var3 = this.d;
                    if (op0Var3.e0 == 0) {
                        zn6Var.b(2131230874, 5, fg6.G(op0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        zn6Var.b(2131230874, 5, fg6.G(op0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((w96) ef9Var.a).setLink(((np0) this.d.d0.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((np0) this.d.d0.get(i)).e;
                    a25 a25Var = (a25) ef9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        a25Var.d(prepaidGiveaway, fg6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), fg6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", fg6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !np0Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        a25Var.d(prepaidGiveaway, fg6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), fg6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !np0Var.f);
                    }
                    a25Var.setImage(prepaidGiveaway);
                    a25Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                        op0 op0Var4 = this.d;
                        op0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(op0Var4.p0), Integer.valueOf(this.d.o0))));
                        this.d.W.f();
                        op0 op0Var5 = this.d;
                        op0Var5.W.a(0, fg6.G(op0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                        if (qh7.s1(this.d.T).n4.Z1.f && (i2 = (op0Var = this.d).o0) > 0 && i2 != op0Var.p0) {
                            op0Var.W.a(1, fg6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        op0 op0Var6 = this.d;
                        op0Var6.W.setInitialTabId(op0Var6.e0);
                        this.d.W.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            xl1 xl1Var = (xl1) ef9Var.a;
            xl1Var.setTitle(((np0) this.d.d0.get(i)).c);
            xl1Var.c(false);
            if (ef9Var.f == 12) {
                xl1Var.setPadding(ul.M(3.0f), xl1Var.getPaddingTop(), xl1Var.getPaddingRight(), xl1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        ViewGroup f9bVar;
        ViewGroup viewGroup2;
        nvb nvbVar;
        int i2;
        nvb nvbVar2;
        op0 op0Var = this.d;
        switch (i) {
            case 0:
                f9bVar = new f9b(op0Var.getParentActivity(), 2);
                viewGroup2 = f9bVar;
                break;
            case 1:
            case 16:
                ViewGroup xl1Var = new xl1(op0Var.getParentActivity(), null);
                xl1Var.setPadding(xl1Var.getPaddingLeft(), ul.M(16.0f), xl1Var.getRight(), ul.M(16.0f));
                viewGroup2 = xl1Var;
                break;
            case 2:
                viewGroup2 = new xja(viewGroup.getContext(), 0, 0);
                break;
            case 3:
                w96 w96Var = new w96(op0Var.getParentActivity(), op0Var, null, false, false);
                w96Var.d.setVisibility(8);
                w96Var.a.setGravity(17);
                w96Var.h.setVisibility(8);
                w96Var.w.setVisibility(8);
                w96Var.setPadding(ul.M(11.0f), 0, ul.M(11.0f), ul.M(24.0f));
                viewGroup2 = w96Var;
                break;
            case 4:
            default:
                i8d.b();
                return null;
            case 5:
                viewGroup2 = new x15(op0Var.getParentActivity());
                break;
            case 6:
                Context context = viewGroup.getContext();
                nvbVar = ((e) op0Var).resourceProvider;
                viewGroup2 = new atb(20, nvbVar, context);
                break;
            case 7:
                viewGroup2 = new en4(op0Var.getParentActivity(), 8, (byte) 0);
                break;
            case 8:
                f9bVar = new b6(op0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(op0Var.getParentActivity());
                if (se2.V(op0Var.j0)) {
                    i2 = 2131747913;
                } else {
                    i2 = 2131747914;
                }
                xg4.u(14.0f, i2, 1, textView, null);
                qwb.X(textView, svb.y6, null);
                textView.setGravity(17);
                f9bVar.addView(textView, n0f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                viewGroup2 = f9bVar;
                break;
            case 9:
                gp0 gp0Var = new gp0(op0Var.getParentActivity(), null, (byte) 0);
                gp0Var.a(svb.v6, svb.u6);
                viewGroup2 = gp0Var;
                break;
            case 10:
                ksb ksbVar = new ksb(op0Var.getParentActivity());
                ksbVar.o(2131232180, fg6.a0(null, null, 2131753498, new Object[0]), false);
                ksbVar.s = 64;
                int i3 = svb.q6;
                ksbVar.g(i3, i3);
                viewGroup2 = ksbVar;
                break;
            case 11:
                viewGroup2 = new a25(op0Var.getParentActivity());
                break;
            case 12:
                xl1 xl1Var2 = new xl1(op0Var.getParentActivity(), null);
                xl1Var2.setPadding(xl1Var2.getPaddingLeft(), ul.M(16.0f), xl1Var2.getRight(), ul.M(8.0f));
                viewGroup2 = xl1Var2;
                break;
            case 13:
                Activity parentActivity = op0Var.getParentActivity();
                nvbVar2 = ((e) op0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, nvbVar2);
                op0Var.W = scrollSlidingTextTabStrip;
                int i4 = svb.ui;
                int i5 = svb.ti;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                ku kuVar = new ku(this, op0Var.getParentActivity());
                op0Var.W.setDelegate(new in6(this));
                kuVar.addView(op0Var.W, n0f.c(48.0f, -2));
                viewGroup2 = kuVar;
                break;
            case 14:
                viewGroup2 = op0Var.o0(op0Var.getParentActivity());
                break;
            case 15:
                vb vbVar = new vb((byte) 1, op0Var.getParentActivity(), this);
                vbVar.setTag(-33024);
                viewGroup2 = vbVar;
                break;
        }
        return ez6.h(viewGroup2, viewGroup2, -1, -2);
    }
}
