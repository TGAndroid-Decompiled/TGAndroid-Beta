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
public final class ci1 extends oa {
    public int d = -1;
    public int e = -1;
    public final ei1 f;

    public ci1(ei1 ei1Var) {
        this.f = ei1Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return ((di1) this.f.y.get(ig9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.f.y.size();
    }

    @Override
    public final int d(int i) {
        return ((di1) this.f.y.get(i)).a;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        ei1 ei1Var;
        int i2;
        di1 di1Var;
        String a0;
        int i3 = ig9Var.f;
        if (i3 != 4) {
            if (i3 != 1 && i3 != 12) {
                if (i3 == 0) {
                    bab babVar = (bab) ig9Var.a;
                    babVar.a(Integer.toString(this.f.d.level), 0, null, kh6.M0(2131753145, null));
                    ei1 ei1Var2 = this.f;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = ei1Var2.d.premium_audience;
                    int i4 = 2131746707;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.f.d.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (we2.V(this.f.J)) {
                                i4 = 2131746597;
                            }
                            babVar.a(str, 1, concat, kh6.M0(i4, null));
                            babVar.a(String.valueOf(this.f.d.boosts), 2, null, kh6.M0(2131753148, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                            babVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, kh6.M0(2131753143, null));
                            return;
                        }
                    }
                    if (we2.V(ei1Var2.J)) {
                        i4 = 2131746597;
                    }
                    babVar.a("≈0", 1, "0%", kh6.M0(i4, null));
                    babVar.a(String.valueOf(this.f.d.boosts), 2, null, kh6.M0(2131753148, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                    babVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, kh6.M0(2131753143, null));
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((di1) this.f.y.get(i)).d;
                    TLRPC.User X1 = xi7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                    b35 b35Var = (b35) ig9Var.a;
                    int i5 = boost.multiplier;
                    int i6 = boost.expires;
                    if (i5 > 1) {
                        a0 = kh6.a0("BoostsExpireOn", null, 2131753147, kh6.r(i6, false));
                    } else {
                        a0 = kh6.a0("BoostExpireOn", null, 2131753647, kh6.r(i6, false));
                    }
                    b35Var.d(X1, sx2.p(X1), a0, !((di1) this.f.y.get(i)).f);
                    b35Var.setStatus(boost);
                    b35Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    ((wtb) ig9Var.a).setText(((di1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 9) {
                    gp6 gp6Var = (gp6) ig9Var.a;
                    ei1 ei1Var3 = this.f;
                    if (ei1Var3.E == 0) {
                        gp6Var.b(2131230874, 5, kh6.G(ei1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        gp6Var.b(2131230874, 5, kh6.G(ei1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((cb6) ig9Var.a).setLink(((di1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((di1) this.f.y.get(i)).e;
                    f35 f35Var = (f35) ig9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        f35Var.d(prepaidGiveaway, kh6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), kh6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", kh6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !di1Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        f35Var.d(prepaidGiveaway, kh6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), kh6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !di1Var.f);
                    }
                    f35Var.setImage(prepaidGiveaway);
                    f35Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    int i7 = this.d;
                    ei1 ei1Var4 = this.f;
                    int i8 = ei1Var4.P;
                    if (i7 != i8 || this.e != ei1Var4.O) {
                        this.d = i8;
                        this.e = ei1Var4.O;
                        ei1Var4.f.f();
                        ei1 ei1Var5 = this.f;
                        ei1Var5.f.a(0, kh6.G(ei1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                        if (xi7.s1(this.f.b).n4.Z1.f && (i2 = (ei1Var = this.f).O) > 0 && i2 != ei1Var.P) {
                            ei1Var.f.a(1, kh6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        ei1 ei1Var6 = this.f;
                        ei1Var6.f.setInitialTabId(ei1Var6.E);
                        this.f.f.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            cm1 cm1Var = (cm1) ig9Var.a;
            cm1Var.setTitle(((di1) this.f.y.get(i)).c);
            cm1Var.c(false);
            if (ig9Var.f == 12) {
                cm1Var.setPadding(bm.M(3.0f), cm1Var.getPaddingTop(), cm1Var.getPaddingRight(), cm1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        pu puVar;
        int i2;
        ei1 ei1Var = this.f;
        iwb iwbVar = ei1Var.e;
        hab habVar = ei1Var.c;
        switch (i) {
            case 0:
                puVar = new bab(ei1Var.getContext(), 2);
                break;
            case 1:
                View cm1Var = new cm1(ei1Var.getContext(), null);
                cm1Var.setPadding(cm1Var.getPaddingLeft(), bm.M(16.0f), cm1Var.getRight(), bm.M(16.0f));
                puVar = cm1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i3 = nwb.a7;
                View skaVar = new ska(context, nwb.x0(null, i3, false), 0);
                lxb.h(i3, null, skaVar);
                puVar = skaVar;
                break;
            case 3:
                cb6 cb6Var = new cb6(ei1Var.getContext(), ei1Var.c, null, false, false);
                cb6Var.d.setVisibility(8);
                cb6Var.a.setGravity(17);
                cb6Var.h.setVisibility(8);
                cb6Var.w.setVisibility(8);
                cb6Var.setPadding(bm.M(11.0f), 0, bm.M(11.0f), bm.M(24.0f));
                puVar = cb6Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(ei1Var.getContext(), 2131231132, 0, 0, ei1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, bm.M(20.0f), 0, bm.M(20.0f));
                limitPreviewView.h(ei1Var.d, false);
                puVar = limitPreviewView;
                break;
            case 5:
                puVar = new b35(ei1Var.getContext());
                break;
            case 6:
                puVar = new wtb(20, iwbVar, viewGroup.getContext());
                break;
            case 7:
                puVar = new in4(ei1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(ei1Var.getContext(), (byte) 3);
                TextView textView = new TextView(ei1Var.getContext());
                if (we2.V(ei1Var.J)) {
                    i2 = 2131747904;
                } else {
                    i2 = 2131747905;
                }
                bh4.u(14.0f, i2, 1, textView, null);
                lxb.X(textView, nwb.y6, null);
                textView.setGravity(17);
                b6Var.addView(textView, k1f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                puVar = b6Var;
                break;
            case 9:
                lp0 lp0Var = new lp0(ei1Var.getContext(), null, (byte) 1);
                lp0Var.a(nwb.v6, nwb.u6);
                puVar = lp0Var;
                break;
            case 10:
                gtb gtbVar = new gtb(ei1Var.getContext());
                gtbVar.o(2131232182, kh6.a0("BoostingGetBoostsViaGifts", null, 2131753498, new Object[0]), false);
                gtbVar.s = 64;
                int i4 = nwb.q6;
                gtbVar.g(i4, i4);
                puVar = gtbVar;
                break;
            case 11:
                puVar = new f35(ei1Var.getContext());
                break;
            case 12:
                View cm1Var2 = new cm1(ei1Var.getContext(), null);
                cm1Var2.setPadding(cm1Var2.getPaddingLeft(), bm.M(16.0f), cm1Var2.getRight(), bm.M(8.0f));
                puVar = cm1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(habVar.getParentActivity(), iwbVar);
                ei1Var.f = scrollSlidingTextTabStrip;
                int i5 = nwb.ui;
                int i6 = nwb.ti;
                scrollSlidingTextTabStrip.M = i5;
                scrollSlidingTextTabStrip.N = i6;
                scrollSlidingTextTabStrip.updateColors();
                pu puVar2 = new pu(this, habVar.getParentActivity());
                ei1Var.f.setDelegate(new fid(this, (byte) 16));
                puVar2.addView(ei1Var.f, k1f.c(48.0f, -2));
                puVar = puVar2;
                break;
            default:
                c9d.b();
                return null;
        }
        return j07.h(puVar, puVar, -1, -2);
    }
}
