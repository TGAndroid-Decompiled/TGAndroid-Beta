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
public final class sh1 extends la {
    public int d = -1;
    public int e = -1;
    public final uh1 f;

    public sh1(uh1 uh1Var) {
        this.f = uh1Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return ((th1) this.f.y.get(od9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.f.y.size();
    }

    @Override
    public final int d(int i) {
        return ((th1) this.f.y.get(i)).a;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        uh1 uh1Var;
        int i2;
        th1 th1Var;
        String a0;
        int i3 = od9Var.f;
        if (i3 != 4) {
            if (i3 != 1 && i3 != 12) {
                if (i3 == 0) {
                    i7b i7bVar = (i7b) od9Var.a;
                    i7bVar.a(Integer.toString(this.f.d.level), 0, null, of6.M0(2131753144, null));
                    uh1 uh1Var2 = this.f;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = uh1Var2.d.premium_audience;
                    int i4 = 2131746755;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.f.d.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (ne2.V(this.f.J)) {
                                i4 = 2131746645;
                            }
                            i7bVar.a(str, 1, concat, of6.M0(i4, null));
                            i7bVar.a(String.valueOf(this.f.d.boosts), 2, null, of6.M0(2131753147, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                            i7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, of6.M0(2131753142, null));
                            return;
                        }
                    }
                    if (ne2.V(uh1Var2.J)) {
                        i4 = 2131746645;
                    }
                    i7bVar.a("≈0", 1, "0%", of6.M0(i4, null));
                    i7bVar.a(String.valueOf(this.f.d.boosts), 2, null, of6.M0(2131753147, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                    i7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, of6.M0(2131753142, null));
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((th1) this.f.y.get(i)).d;
                    TLRPC.User X1 = yg7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                    h15 h15Var = (h15) od9Var.a;
                    int i5 = boost.multiplier;
                    int i6 = boost.expires;
                    if (i5 > 1) {
                        a0 = of6.a0("BoostsExpireOn", null, 2131753146, of6.r(i6, false));
                    } else {
                        a0 = of6.a0("BoostExpireOn", null, 2131753646, of6.r(i6, false));
                    }
                    h15Var.d(X1, ix2.p(X1), a0, !((th1) this.f.y.get(i)).f);
                    h15Var.setStatus(boost);
                    h15Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    ((frb) od9Var.a).setText(((th1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 9) {
                    hn6 hn6Var = (hn6) od9Var.a;
                    uh1 uh1Var3 = this.f;
                    if (uh1Var3.E == 0) {
                        hn6Var.b(2131230874, 5, of6.G(uh1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        hn6Var.b(2131230874, 5, of6.G(uh1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((f96) od9Var.a).setLink(((th1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((th1) this.f.y.get(i)).e;
                    k15 k15Var = (k15) od9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        k15Var.d(prepaidGiveaway, of6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), of6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", of6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !th1Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        k15Var.d(prepaidGiveaway, of6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), of6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !th1Var.f);
                    }
                    k15Var.setImage(prepaidGiveaway);
                    k15Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    int i7 = this.d;
                    uh1 uh1Var4 = this.f;
                    int i8 = uh1Var4.P;
                    if (i7 != i8 || this.e != uh1Var4.O) {
                        this.d = i8;
                        this.e = uh1Var4.O;
                        uh1Var4.f.f();
                        uh1 uh1Var5 = this.f;
                        uh1Var5.f.a(0, of6.G(uh1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                        if (yg7.s1(this.f.b).l4.Y1.f && (i2 = (uh1Var = this.f).O) > 0 && i2 != uh1Var.P) {
                            uh1Var.f.a(1, of6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        uh1 uh1Var6 = this.f;
                        uh1Var6.f.setInitialTabId(uh1Var6.E);
                        this.f.f.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            rl1 rl1Var = (rl1) od9Var.a;
            rl1Var.setTitle(((th1) this.f.y.get(i)).c);
            rl1Var.c(false);
            if (od9Var.f == 12) {
                rl1Var.setPadding(ol.M(3.0f), rl1Var.getPaddingTop(), rl1Var.getPaddingRight(), rl1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        eu euVar;
        int i2;
        uh1 uh1Var = this.f;
        rtb rtbVar = uh1Var.e;
        o7b o7bVar = uh1Var.c;
        switch (i) {
            case 0:
                euVar = new i7b(uh1Var.getContext(), 2);
                break;
            case 1:
                View rl1Var = new rl1(uh1Var.getContext(), null);
                rl1Var.setPadding(rl1Var.getPaddingLeft(), ol.M(16.0f), rl1Var.getRight(), ol.M(16.0f));
                euVar = rl1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i3 = wtb.a7;
                View eiaVar = new eia(context, wtb.w0(null, i3, false), 0);
                uub.h(i3, null, eiaVar);
                euVar = eiaVar;
                break;
            case 3:
                f96 f96Var = new f96(uh1Var.getContext(), uh1Var.c, null, false, false);
                f96Var.d.setVisibility(8);
                f96Var.a.setGravity(17);
                f96Var.h.setVisibility(8);
                f96Var.w.setVisibility(8);
                f96Var.setPadding(ol.M(11.0f), 0, ol.M(11.0f), ol.M(24.0f));
                euVar = f96Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(uh1Var.getContext(), 2131231132, 0, 0, uh1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, ol.M(20.0f), 0, ol.M(20.0f));
                limitPreviewView.h(uh1Var.d, false);
                euVar = limitPreviewView;
                break;
            case 5:
                euVar = new h15(uh1Var.getContext());
                break;
            case 6:
                euVar = new frb(20, rtbVar, viewGroup.getContext());
                break;
            case 7:
                euVar = new sm4(uh1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(uh1Var.getContext(), (byte) 3);
                TextView textView = new TextView(uh1Var.getContext());
                if (ne2.V(uh1Var.J)) {
                    i2 = 2131747952;
                } else {
                    i2 = 2131747953;
                }
                ig4.u(14.0f, i2, 1, textView, null);
                uub.X(textView, wtb.y6, null);
                textView.setGravity(17);
                b6Var.addView(textView, sye.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                euVar = b6Var;
                break;
            case 9:
                ap0 ap0Var = new ap0(uh1Var.getContext(), (byte) 1);
                ap0Var.a(wtb.v6, wtb.u6);
                euVar = ap0Var;
                break;
            case 10:
                pqb pqbVar = new pqb(uh1Var.getContext());
                pqbVar.o(2131232180, of6.a0("BoostingGetBoostsViaGifts", null, 2131753497, new Object[0]), false);
                pqbVar.s = 64;
                int i4 = wtb.q6;
                pqbVar.g(i4, i4);
                euVar = pqbVar;
                break;
            case 11:
                euVar = new k15(uh1Var.getContext());
                break;
            case 12:
                View rl1Var2 = new rl1(uh1Var.getContext(), null);
                rl1Var2.setPadding(rl1Var2.getPaddingLeft(), ol.M(16.0f), rl1Var2.getRight(), ol.M(8.0f));
                euVar = rl1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(o7bVar.getParentActivity(), rtbVar);
                uh1Var.f = scrollSlidingTextTabStrip;
                int i5 = wtb.wi;
                int i6 = wtb.vi;
                scrollSlidingTextTabStrip.M = i5;
                scrollSlidingTextTabStrip.N = i6;
                scrollSlidingTextTabStrip.updateColors();
                eu euVar2 = new eu(this, o7bVar.getParentActivity());
                uh1Var.f.setDelegate(new ks9(this, (byte) 15));
                euVar2.addView(uh1Var.f, sye.c(48.0f, -2));
                euVar = euVar2;
                break;
            default:
                g7d.b();
                return null;
        }
        return my6.h(euVar, euVar, -1, -2);
    }
}
