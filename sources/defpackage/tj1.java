package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class tj1 extends oa {
    public int d = -1;
    public int e = -1;
    public final vj1 f;

    public tj1(vj1 vj1Var) {
        this.f = vj1Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return ((uj1) this.f.y.get(vo9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.f.y.size();
    }

    @Override
    public final int d(int i) {
        return ((uj1) this.f.y.get(i)).a;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        vj1 vj1Var;
        int i2;
        uj1 uj1Var;
        String a0;
        int i3 = vo9Var.f;
        if (i3 != 4) {
            if (i3 != 1 && i3 != 12) {
                if (i3 == 0) {
                    hkb hkbVar = (hkb) vo9Var.a;
                    hkbVar.a(Integer.toString(this.f.d.level), 0, null, uo6.M0(2131753114, null));
                    vj1 vj1Var2 = this.f;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = vj1Var2.d.premium_audience;
                    int i4 = 2131746605;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.f.d.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (fh2.V(this.f.M)) {
                                i4 = 2131746495;
                            }
                            hkbVar.a(str, 1, concat, uo6.M0(i4, null));
                            hkbVar.a(String.valueOf(this.f.d.boosts), 2, null, uo6.M0(2131753117, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                            hkbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, uo6.M0(2131753112, null));
                            return;
                        }
                    }
                    if (fh2.V(vj1Var2.M)) {
                        i4 = 2131746495;
                    }
                    hkbVar.a("≈0", 1, "0%", uo6.M0(i4, null));
                    hkbVar.a(String.valueOf(this.f.d.boosts), 2, null, uo6.M0(2131753117, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                    hkbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, uo6.M0(2131753112, null));
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((uj1) this.f.y.get(i)).d;
                    TLRPC.User b2 = cq7.w1(this.f.b).b2(Long.valueOf(boost.user_id));
                    c95 c95Var = (c95) vo9Var.a;
                    int i5 = boost.multiplier;
                    int i6 = boost.expires;
                    if (i5 > 1) {
                        a0 = uo6.a0("BoostsExpireOn", null, 2131753116, uo6.r(i6, false));
                    } else {
                        a0 = uo6.a0("BoostExpireOn", null, 2131753616, uo6.r(i6, false));
                    }
                    c95Var.d(b2, h03.p(b2), a0, !((uj1) this.f.y.get(i)).f);
                    c95Var.setStatus(boost);
                    c95Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    ((m4c) vo9Var.a).setText(((uj1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 9) {
                    sw6 sw6Var = (sw6) vo9Var.a;
                    vj1 vj1Var3 = this.f;
                    if (vj1Var3.H == 0) {
                        sw6Var.b(2131230875, 5, uo6.G(vj1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        sw6Var.b(2131230875, 5, uo6.G(vj1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((ni6) vo9Var.a).setLink(((uj1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((uj1) this.f.y.get(i)).e;
                    f95 f95Var = (f95) vo9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        f95Var.d(prepaidGiveaway, uo6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), uo6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", uo6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !uj1Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        f95Var.d(prepaidGiveaway, uo6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), uo6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !uj1Var.f);
                    }
                    f95Var.setImage(prepaidGiveaway);
                    f95Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    int i7 = this.d;
                    vj1 vj1Var4 = this.f;
                    int i8 = vj1Var4.S;
                    if (i7 != i8 || this.e != vj1Var4.R) {
                        this.d = i8;
                        this.e = vj1Var4.R;
                        vj1Var4.f.g();
                        vj1 vj1Var5 = this.f;
                        vj1Var5.f.a(0, uo6.G(vj1Var5.S, "BoostingBoostsCount", new Object[0]), null);
                        if (cq7.w1(this.f.b).r4.d2.f && (i2 = (vj1Var = this.f).R) > 0 && i2 != vj1Var.S) {
                            vj1Var.f.a(1, uo6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        vj1 vj1Var6 = this.f;
                        vj1Var6.f.setInitialTabId(vj1Var6.H);
                        this.f.f.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            un1 un1Var = (un1) vo9Var.a;
            un1Var.setTitle(((uj1) this.f.y.get(i)).c);
            un1Var.c(false);
            if (vo9Var.f == 12) {
                un1Var.setPadding(cn.M(3.0f), un1Var.getPaddingTop(), un1Var.getPaddingRight(), un1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        xfa xfaVar;
        int i2;
        vj1 vj1Var = this.f;
        z6c z6cVar = vj1Var.e;
        mkb mkbVar = vj1Var.c;
        switch (i) {
            case 0:
                xfaVar = new hkb(vj1Var.getContext(), 2);
                break;
            case 1:
                View un1Var = new un1(vj1Var.getContext(), null);
                un1Var.setPadding(un1Var.getPaddingLeft(), cn.M(16.0f), un1Var.getRight(), cn.M(16.0f));
                xfaVar = un1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i3 = d7c.U6;
                View quaVar = new qua(context, d7c.v0(null, i3, false), 0);
                f8c.h(i3, null, quaVar);
                xfaVar = quaVar;
                break;
            case 3:
                ni6 ni6Var = new ni6(vj1Var.getContext(), vj1Var.c, null, false, false);
                ni6Var.d.setVisibility(8);
                ni6Var.a.setGravity(17);
                ni6Var.h.setVisibility(8);
                ni6Var.w.setVisibility(8);
                ni6Var.setPadding(cn.M(11.0f), 0, cn.M(11.0f), cn.M(24.0f));
                xfaVar = ni6Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(vj1Var.getContext(), 2131231133, 0, 0, vj1Var.e);
                limitPreviewView.g0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, cn.M(20.0f), 0, cn.M(20.0f));
                limitPreviewView.h(vj1Var.d, false);
                xfaVar = limitPreviewView;
                break;
            case 5:
                xfaVar = new c95(vj1Var.getContext());
                break;
            case 6:
                xfaVar = new m4c(20, z6cVar, viewGroup.getContext());
                break;
            case 7:
                xfaVar = new us4(vj1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(vj1Var.getContext(), (byte) 3);
                TextView textView = new TextView(vj1Var.getContext());
                if (fh2.V(vj1Var.M)) {
                    i2 = 2131747803;
                } else {
                    i2 = 2131747804;
                }
                pl4.u(14.0f, i2, 1, textView, null);
                f8c.X(textView, d7c.s6, null);
                textView.setGravity(17);
                b6Var.addView(textView, eff.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                xfaVar = b6Var;
                break;
            case 9:
                br0 br0Var = new br0(vj1Var.getContext(), null, (byte) 1);
                br0Var.a(d7c.p6, d7c.o6);
                xfaVar = br0Var;
                break;
            case 10:
                w3c w3cVar = new w3c(vj1Var.getContext());
                w3cVar.o(2131232187, uo6.a0("BoostingGetBoostsViaGifts", null, 2131753467, new Object[0]), false);
                w3cVar.s = 64;
                int i4 = d7c.k6;
                w3cVar.g(i4, i4);
                xfaVar = w3cVar;
                break;
            case 11:
                xfaVar = new f95(vj1Var.getContext());
                break;
            case 12:
                View un1Var2 = new un1(vj1Var.getContext(), null);
                un1Var2.setPadding(un1Var2.getPaddingLeft(), cn.M(16.0f), un1Var2.getRight(), cn.M(8.0f));
                xfaVar = un1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(mkbVar.getParentActivity(), z6cVar);
                vj1Var.f = scrollSlidingTextTabStrip;
                int i5 = d7c.oi;
                int i6 = d7c.ni;
                scrollSlidingTextTabStrip.P = i5;
                scrollSlidingTextTabStrip.Q = i6;
                scrollSlidingTextTabStrip.updateColors();
                vj1Var.f.setCompactPills(true);
                xfa xfaVar2 = new xfa(this, mkbVar.getParentActivity());
                vj1Var.f.setDelegate(new m3a(this, (byte) 17));
                xfaVar2.addView(vj1Var.f, eff.c(48.0f, -2));
                xfaVar = xfaVar2;
                break;
            default:
                pod.b();
                return null;
        }
        return jz6.h(xfaVar, xfaVar, -1, -2);
    }
}
