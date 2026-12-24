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
public final class dr0 extends oa {
    public final kr0 d;

    public dr0(kr0 kr0Var) {
        this.d = kr0Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return ((jr0) this.d.g0.get(vp9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.d.g0.size();
    }

    @Override
    public final int d(int i) {
        return ((jr0) this.d.g0.get(i)).a;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        kr0 kr0Var;
        int i2;
        jr0 jr0Var;
        String a0;
        int i3 = vp9Var.f;
        if (i3 != 4 && i3 != 14 && i3 != 15) {
            if (i3 != 1 && i3 != 12 && i3 != 16) {
                if (i3 == 0) {
                    glb glbVar = (glb) vp9Var.a;
                    glbVar.a(Integer.toString(this.d.X.level), 0, null, xo6.M0(2131753114, null));
                    kr0 kr0Var2 = this.d;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = kr0Var2.X.premium_audience;
                    int i4 = 2131746602;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.d.X.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (hh2.V(this.d.m0)) {
                                i4 = 2131746492;
                            }
                            glbVar.a(str, 1, concat, xo6.M0(i4, null));
                            glbVar.a(String.valueOf(this.d.X.boosts), 2, null, xo6.M0(2131753117, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.X;
                            glbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, xo6.M0(2131753112, null));
                            glbVar.setPadding(cn.M(23.0f), glbVar.getPaddingTop(), cn.M(23.0f), glbVar.getPaddingBottom());
                            return;
                        }
                    }
                    if (hh2.V(kr0Var2.m0)) {
                        i4 = 2131746492;
                    }
                    glbVar.a("~0", 1, "0%", xo6.M0(i4, null));
                    glbVar.a(String.valueOf(this.d.X.boosts), 2, null, xo6.M0(2131753117, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.X;
                    glbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, xo6.M0(2131753112, null));
                    glbVar.setPadding(cn.M(23.0f), glbVar.getPaddingTop(), cn.M(23.0f), glbVar.getPaddingBottom());
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((jr0) this.d.g0.get(i)).d;
                    TLRPC.User a2 = pq7.v1(this.d.W).a2(Long.valueOf(boost.user_id));
                    d95 d95Var = (d95) vp9Var.a;
                    int i5 = boost.multiplier;
                    long j = boost.expires;
                    if (i5 > 1) {
                        a0 = xo6.a0("BoostsExpireOn", null, 2131753116, xo6.r(j, false));
                    } else {
                        a0 = xo6.a0("BoostExpireOn", null, 2131753616, xo6.r(j, false));
                    }
                    d95Var.d(a2, j03.p(a2), a0, !((jr0) this.d.g0.get(i)).f);
                    d95Var.setStatus(boost);
                    d95Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    s5c s5cVar = (s5c) vp9Var.a;
                    s5cVar.setText(((jr0) this.d.g0.get(i)).c);
                    s5cVar.setTextColor(l8c.q1(0.875f, -1));
                    return;
                } else if (i3 == 9) {
                    vw6 vw6Var = (vw6) vp9Var.a;
                    kr0 kr0Var3 = this.d;
                    if (kr0Var3.h0 == 0) {
                        vw6Var.b(2131230875, 5, xo6.G(kr0Var3.d0, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        vw6Var.b(2131230875, 5, xo6.G(kr0Var3.f0, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((pi6) vp9Var.a).setLink(((jr0) this.d.g0.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((jr0) this.d.g0.get(i)).e;
                    h95 h95Var = (h95) vp9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        h95Var.d(prepaidGiveaway, xo6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), xo6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", xo6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !jr0Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        h95Var.d(prepaidGiveaway, xo6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), xo6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !jr0Var.f);
                    }
                    h95Var.setImage(prepaidGiveaway);
                    h95Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    if (this.d.Z.getTag() == null || ((Integer) this.d.Z.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.s0), Integer.valueOf(this.d.r0))) {
                        kr0 kr0Var4 = this.d;
                        kr0Var4.Z.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(kr0Var4.s0), Integer.valueOf(this.d.r0))));
                        this.d.Z.g();
                        kr0 kr0Var5 = this.d;
                        kr0Var5.Z.a(0, xo6.G(kr0Var5.s0, "BoostingBoostsCount", new Object[0]), null);
                        if (pq7.v1(this.d.W).r4.d2.f && (i2 = (kr0Var = this.d).r0) > 0 && i2 != kr0Var.s0) {
                            kr0Var.Z.a(1, xo6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        kr0 kr0Var6 = this.d;
                        kr0Var6.Z.setInitialTabId(kr0Var6.h0);
                        this.d.Z.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            wn1 wn1Var = (wn1) vp9Var.a;
            wn1Var.setTitle(((jr0) this.d.g0.get(i)).c);
            wn1Var.c(false);
            if (vp9Var.f == 12) {
                wn1Var.setPadding(cn.M(3.0f), wn1Var.getPaddingTop(), wn1Var.getPaddingRight(), wn1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        ViewGroup glbVar;
        ViewGroup viewGroup2;
        h8c h8cVar;
        int i2;
        h8c h8cVar2;
        kr0 kr0Var = this.d;
        switch (i) {
            case 0:
                glbVar = new glb(kr0Var.getParentActivity(), 2);
                viewGroup2 = glbVar;
                break;
            case 1:
            case 16:
                ViewGroup wn1Var = new wn1(kr0Var.getParentActivity(), null);
                wn1Var.setPadding(wn1Var.getPaddingLeft(), cn.M(16.0f), wn1Var.getRight(), cn.M(16.0f));
                viewGroup2 = wn1Var;
                break;
            case 2:
                viewGroup2 = new qva(viewGroup.getContext(), 0, 0);
                break;
            case 3:
                pi6 pi6Var = new pi6(kr0Var.getParentActivity(), kr0Var, null, false, false);
                pi6Var.d.setVisibility(8);
                pi6Var.a.setGravity(17);
                pi6Var.h.setVisibility(8);
                pi6Var.w.setVisibility(8);
                pi6Var.setPadding(cn.M(11.0f), 0, cn.M(11.0f), cn.M(24.0f));
                viewGroup2 = pi6Var;
                break;
            case 4:
            default:
                uod.b();
                return null;
            case 5:
                viewGroup2 = new d95(kr0Var.getParentActivity());
                break;
            case 6:
                Context context = viewGroup.getContext();
                h8cVar = ((e) kr0Var).resourceProvider;
                viewGroup2 = new s5c(20, h8cVar, context);
                break;
            case 7:
                viewGroup2 = new ws4(kr0Var.getParentActivity(), 8, (byte) 0);
                break;
            case 8:
                glbVar = new b6(kr0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(kr0Var.getParentActivity());
                if (hh2.V(kr0Var.m0)) {
                    i2 = 2131747800;
                } else {
                    i2 = 2131747801;
                }
                rl4.u(14.0f, i2, 1, textView, null);
                n9c.X(textView, l8c.s6, null);
                textView.setGravity(17);
                glbVar.addView(textView, mgf.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                viewGroup2 = glbVar;
                break;
            case 9:
                cr0 cr0Var = new cr0(kr0Var.getParentActivity(), null, (byte) 0);
                cr0Var.a(l8c.p6, l8c.o6);
                viewGroup2 = cr0Var;
                break;
            case 10:
                c5c c5cVar = new c5c(kr0Var.getParentActivity());
                c5cVar.o(2131232187, xo6.a0(null, null, 2131753467, new Object[0]), false);
                c5cVar.s = 64;
                int i3 = l8c.k6;
                c5cVar.g(i3, i3);
                viewGroup2 = c5cVar;
                break;
            case 11:
                viewGroup2 = new h95(kr0Var.getParentActivity());
                break;
            case 12:
                wn1 wn1Var2 = new wn1(kr0Var.getParentActivity(), null);
                wn1Var2.setPadding(wn1Var2.getPaddingLeft(), cn.M(16.0f), wn1Var2.getRight(), cn.M(8.0f));
                viewGroup2 = wn1Var2;
                break;
            case 13:
                Activity parentActivity = kr0Var.getParentActivity();
                h8cVar2 = ((e) kr0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, h8cVar2);
                kr0Var.Z = scrollSlidingTextTabStrip;
                int i4 = l8c.oi;
                int i5 = l8c.ni;
                scrollSlidingTextTabStrip.P = i4;
                scrollSlidingTextTabStrip.Q = i5;
                scrollSlidingTextTabStrip.updateColors();
                kr0Var.Z.setCompactPills(true);
                wga wgaVar = new wga(this, kr0Var.getParentActivity());
                kr0Var.Z.setDelegate(new fxd(this, (byte) 11));
                wgaVar.addView(kr0Var.Z, mgf.c(48.0f, -2));
                viewGroup2 = wgaVar;
                break;
            case 14:
                viewGroup2 = kr0Var.w0(kr0Var.getParentActivity());
                break;
            case 15:
                wb wbVar = new wb((byte) 1, kr0Var.getParentActivity(), this);
                wbVar.setTag(-33024);
                viewGroup2 = wbVar;
                break;
        }
        return yz6.g(viewGroup2, viewGroup2, -1, -2);
    }
}
