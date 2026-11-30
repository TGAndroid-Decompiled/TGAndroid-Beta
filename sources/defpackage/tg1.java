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
public final class tg1 extends la {
    public int d = -1;
    public int e = -1;
    public final vg1 f;

    public tg1(vg1 vg1Var) {
        this.f = vg1Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return ((ug1) this.f.y.get(ub9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.f.y.size();
    }

    @Override
    public final int d(int i) {
        return ((ug1) this.f.y.get(i)).a;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        vg1 vg1Var;
        int i2;
        ug1 ug1Var;
        String a0;
        int i3 = ub9Var.f;
        if (i3 != 4) {
            if (i3 != 1 && i3 != 12) {
                if (i3 == 0) {
                    k5b k5bVar = (k5b) ub9Var.a;
                    k5bVar.a(Integer.toString(this.f.d.level), 0, null, xd6.M0(2131753144, null));
                    vg1 vg1Var2 = this.f;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = vg1Var2.d.premium_audience;
                    int i4 = 2131746760;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.f.d.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (gd2.V(this.f.J)) {
                                i4 = 2131746650;
                            }
                            k5bVar.a(str, 1, concat, xd6.M0(i4, null));
                            k5bVar.a(String.valueOf(this.f.d.boosts), 2, null, xd6.M0(2131753147, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                            k5bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, xd6.M0(2131753142, null));
                            return;
                        }
                    }
                    if (gd2.V(vg1Var2.J)) {
                        i4 = 2131746650;
                    }
                    k5bVar.a("≈0", 1, "0%", xd6.M0(i4, null));
                    k5bVar.a(String.valueOf(this.f.d.boosts), 2, null, xd6.M0(2131753147, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                    k5bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, xd6.M0(2131753142, null));
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((ug1) this.f.y.get(i)).d;
                    TLRPC.User X1 = ef7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                    rz4 rz4Var = (rz4) ub9Var.a;
                    int i5 = boost.multiplier;
                    int i6 = boost.expires;
                    if (i5 > 1) {
                        a0 = xd6.a0("BoostsExpireOn", null, 2131753146, xd6.r(i6, false));
                    } else {
                        a0 = xd6.a0("BoostExpireOn", null, 2131753646, xd6.r(i6, false));
                    }
                    rz4Var.d(X1, wv2.p(X1), a0, !((ug1) this.f.y.get(i)).f);
                    rz4Var.setStatus(boost);
                    rz4Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    ((fpb) ub9Var.a).setText(((ug1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 9) {
                    rl6 rl6Var = (rl6) ub9Var.a;
                    vg1 vg1Var3 = this.f;
                    if (vg1Var3.E == 0) {
                        rl6Var.b(2131230874, 5, xd6.G(vg1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        rl6Var.b(2131230874, 5, xd6.G(vg1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((p76) ub9Var.a).setLink(((ug1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((ug1) this.f.y.get(i)).e;
                    uz4 uz4Var = (uz4) ub9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        uz4Var.d(prepaidGiveaway, xd6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), xd6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", xd6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !ug1Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        uz4Var.d(prepaidGiveaway, xd6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), xd6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !ug1Var.f);
                    }
                    uz4Var.setImage(prepaidGiveaway);
                    uz4Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    int i7 = this.d;
                    vg1 vg1Var4 = this.f;
                    int i8 = vg1Var4.P;
                    if (i7 != i8 || this.e != vg1Var4.O) {
                        this.d = i8;
                        this.e = vg1Var4.O;
                        vg1Var4.f.f();
                        vg1 vg1Var5 = this.f;
                        vg1Var5.f.a(0, xd6.G(vg1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                        if (ef7.s1(this.f.b).l4.X1.f && (i2 = (vg1Var = this.f).O) > 0 && i2 != vg1Var.P) {
                            vg1Var.f.a(1, xd6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        vg1 vg1Var6 = this.f;
                        vg1Var6.f.setInitialTabId(vg1Var6.E);
                        this.f.f.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            sk1 sk1Var = (sk1) ub9Var.a;
            sk1Var.setTitle(((ug1) this.f.y.get(i)).c);
            sk1Var.c(false);
            if (ub9Var.f == 12) {
                sk1Var.setPadding(hl.M(3.0f), sk1Var.getPaddingTop(), sk1Var.getPaddingRight(), sk1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        st stVar;
        int i2;
        vg1 vg1Var = this.f;
        trb trbVar = vg1Var.e;
        q5b q5bVar = vg1Var.c;
        switch (i) {
            case 0:
                stVar = new k5b(vg1Var.getContext(), 2);
                break;
            case 1:
                View sk1Var = new sk1(vg1Var.getContext(), null);
                sk1Var.setPadding(sk1Var.getPaddingLeft(), hl.M(16.0f), sk1Var.getRight(), hl.M(16.0f));
                stVar = sk1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i3 = xrb.a7;
                View kgaVar = new kga(context, xrb.w0(null, i3, false), 0);
                vsb.h(i3, null, kgaVar);
                stVar = kgaVar;
                break;
            case 3:
                p76 p76Var = new p76(vg1Var.getContext(), vg1Var.c, null, false, false);
                p76Var.d.setVisibility(8);
                p76Var.a.setGravity(17);
                p76Var.h.setVisibility(8);
                p76Var.w.setVisibility(8);
                p76Var.setPadding(hl.M(11.0f), 0, hl.M(11.0f), hl.M(24.0f));
                stVar = p76Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(vg1Var.getContext(), 2131231132, 0, 0, vg1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, hl.M(20.0f), 0, hl.M(20.0f));
                limitPreviewView.h(vg1Var.d, false);
                stVar = limitPreviewView;
                break;
            case 5:
                stVar = new rz4(vg1Var.getContext());
                break;
            case 6:
                stVar = new fpb(20, trbVar, viewGroup.getContext());
                break;
            case 7:
                stVar = new bl4(vg1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(vg1Var.getContext(), (byte) 3);
                TextView textView = new TextView(vg1Var.getContext());
                if (gd2.V(vg1Var.J)) {
                    i2 = 2131747957;
                } else {
                    i2 = 2131747958;
                }
                se4.v(14.0f, i2, 1, textView, null);
                vsb.X(textView, xrb.y6, null);
                textView.setGravity(17);
                b6Var.addView(textView, rwe.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                stVar = b6Var;
                break;
            case 9:
                do0 do0Var = new do0(vg1Var.getContext(), (byte) 1);
                do0Var.a(xrb.v6, xrb.u6);
                stVar = do0Var;
                break;
            case 10:
                pob pobVar = new pob(vg1Var.getContext());
                pobVar.o(2131232180, xd6.a0("BoostingGetBoostsViaGifts", null, 2131753497, new Object[0]), false);
                pobVar.s = 64;
                int i4 = xrb.q6;
                pobVar.g(i4, i4);
                stVar = pobVar;
                break;
            case 11:
                stVar = new uz4(vg1Var.getContext());
                break;
            case 12:
                View sk1Var2 = new sk1(vg1Var.getContext(), null);
                sk1Var2.setPadding(sk1Var2.getPaddingLeft(), hl.M(16.0f), sk1Var2.getRight(), hl.M(8.0f));
                stVar = sk1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(q5bVar.getParentActivity(), trbVar);
                vg1Var.f = scrollSlidingTextTabStrip;
                int i5 = xrb.wi;
                int i6 = xrb.vi;
                scrollSlidingTextTabStrip.M = i5;
                scrollSlidingTextTabStrip.N = i6;
                scrollSlidingTextTabStrip.updateColors();
                st stVar2 = new st(this, q5bVar.getParentActivity());
                vg1Var.f.setDelegate(new rq9(this, (byte) 16));
                stVar2.addView(vg1Var.f, rwe.c(48.0f, -2));
                stVar = stVar2;
                break;
            default:
                p4d.b();
                return null;
        }
        return uv6.h(stVar, stVar, -1, -2);
    }
}
