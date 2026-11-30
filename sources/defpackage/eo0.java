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
public final class eo0 extends ka {
    public final lo0 d;

    public eo0(lo0 lo0Var) {
        this.d = lo0Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return ((ko0) this.d.d0.get(na9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.d.d0.size();
    }

    @Override
    public final int d(int i) {
        return ((ko0) this.d.d0.get(i)).a;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        lo0 lo0Var;
        int i2;
        ko0 ko0Var;
        String a0;
        int i3 = na9Var.f;
        if (i3 != 4 && i3 != 14 && i3 != 15) {
            if (i3 != 1 && i3 != 12 && i3 != 16) {
                if (i3 == 0) {
                    e4b e4bVar = (e4b) na9Var.a;
                    e4bVar.a(Integer.toString(this.d.U.level), 0, null, sc6.M0(2131753144, null));
                    lo0 lo0Var2 = this.d;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = lo0Var2.U.premium_audience;
                    int i4 = 2131746760;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.d.U.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (fd2.V(this.d.j0)) {
                                i4 = 2131746650;
                            }
                            e4bVar.a(str, 1, concat, sc6.M0(i4, null));
                            e4bVar.a(String.valueOf(this.d.U.boosts), 2, null, sc6.M0(2131753147, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                            e4bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, sc6.M0(2131753142, null));
                            e4bVar.setPadding(gl.M(23.0f), e4bVar.getPaddingTop(), gl.M(23.0f), e4bVar.getPaddingBottom());
                            return;
                        }
                    }
                    if (fd2.V(lo0Var2.j0)) {
                        i4 = 2131746650;
                    }
                    e4bVar.a("~0", 1, "0%", sc6.M0(i4, null));
                    e4bVar.a(String.valueOf(this.d.U.boosts), 2, null, sc6.M0(2131753147, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
                    e4bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, sc6.M0(2131753142, null));
                    e4bVar.setPadding(gl.M(23.0f), e4bVar.getPaddingTop(), gl.M(23.0f), e4bVar.getPaddingBottom());
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((ko0) this.d.d0.get(i)).d;
                    TLRPC.User X1 = ce7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
                    wy4 wy4Var = (wy4) na9Var.a;
                    int i5 = boost.multiplier;
                    long j = boost.expires;
                    if (i5 > 1) {
                        a0 = sc6.a0("BoostsExpireOn", null, 2131753146, sc6.r(j, false));
                    } else {
                        a0 = sc6.a0("BoostExpireOn", null, 2131753646, sc6.r(j, false));
                    }
                    wy4Var.d(X1, uv2.p(X1), a0, !((ko0) this.d.d0.get(i)).f);
                    wy4Var.setStatus(boost);
                    wy4Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    xnb xnbVar = (xnb) na9Var.a;
                    xnbVar.setText(((ko0) this.d.d0.get(i)).c);
                    xnbVar.setTextColor(pqb.p1(0.875f, -1));
                    return;
                } else if (i3 == 9) {
                    nk6 nk6Var = (nk6) na9Var.a;
                    lo0 lo0Var3 = this.d;
                    if (lo0Var3.e0 == 0) {
                        nk6Var.b(2131230874, 5, sc6.G(lo0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        nk6Var.b(2131230874, 5, sc6.G(lo0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((l66) na9Var.a).setLink(((ko0) this.d.d0.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((ko0) this.d.d0.get(i)).e;
                    zy4 zy4Var = (zy4) na9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        zy4Var.d(prepaidGiveaway, sc6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), sc6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", sc6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !ko0Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        zy4Var.d(prepaidGiveaway, sc6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), sc6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !ko0Var.f);
                    }
                    zy4Var.setImage(prepaidGiveaway);
                    zy4Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                        lo0 lo0Var4 = this.d;
                        lo0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(lo0Var4.p0), Integer.valueOf(this.d.o0))));
                        this.d.W.f();
                        lo0 lo0Var5 = this.d;
                        lo0Var5.W.a(0, sc6.G(lo0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                        if (ce7.s1(this.d.T).l4.W1.f && (i2 = (lo0Var = this.d).o0) > 0 && i2 != lo0Var.p0) {
                            lo0Var.W.a(1, sc6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        lo0 lo0Var6 = this.d;
                        lo0Var6.W.setInitialTabId(lo0Var6.e0);
                        this.d.W.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            sk1 sk1Var = (sk1) na9Var.a;
            sk1Var.setTitle(((ko0) this.d.d0.get(i)).c);
            sk1Var.c(false);
            if (na9Var.f == 12) {
                sk1Var.setPadding(gl.M(3.0f), sk1Var.getPaddingTop(), sk1Var.getPaddingRight(), sk1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        ViewGroup e4bVar;
        ViewGroup viewGroup2;
        kqb kqbVar;
        int i2;
        kqb kqbVar2;
        lo0 lo0Var = this.d;
        switch (i) {
            case 0:
                e4bVar = new e4b(lo0Var.getParentActivity(), 2);
                viewGroup2 = e4bVar;
                break;
            case 1:
            case 16:
                ViewGroup sk1Var = new sk1(lo0Var.getParentActivity(), null);
                sk1Var.setPadding(sk1Var.getPaddingLeft(), gl.M(16.0f), sk1Var.getRight(), gl.M(16.0f));
                viewGroup2 = sk1Var;
                break;
            case 2:
                viewGroup2 = new efa(viewGroup.getContext(), 0, 0);
                break;
            case 3:
                l66 l66Var = new l66(lo0Var.getParentActivity(), lo0Var, null, false, false);
                l66Var.d.setVisibility(8);
                l66Var.a.setGravity(17);
                l66Var.h.setVisibility(8);
                l66Var.w.setVisibility(8);
                l66Var.setPadding(gl.M(11.0f), 0, gl.M(11.0f), gl.M(24.0f));
                viewGroup2 = l66Var;
                break;
            case 4:
            default:
                m6d.a();
                return null;
            case 5:
                viewGroup2 = new wy4(lo0Var.getParentActivity());
                break;
            case 6:
                Context context = viewGroup.getContext();
                kqbVar = ((e) lo0Var).resourceProvider;
                viewGroup2 = new xnb(20, kqbVar, context);
                break;
            case 7:
                viewGroup2 = new wk4(lo0Var.getParentActivity(), 8, (byte) 0);
                break;
            case 8:
                e4bVar = new b6(lo0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(lo0Var.getParentActivity());
                if (fd2.V(lo0Var.j0)) {
                    i2 = 2131747957;
                } else {
                    i2 = 2131747958;
                }
                me4.u(14.0f, i2, 1, textView, null);
                nrb.X(textView, pqb.y6, null);
                textView.setGravity(17);
                e4bVar.addView(textView, que.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                viewGroup2 = e4bVar;
                break;
            case 9:
                do0 do0Var = new do0(lo0Var.getParentActivity(), (byte) 0);
                do0Var.a(pqb.v6, pqb.u6);
                viewGroup2 = do0Var;
                break;
            case 10:
                hnb hnbVar = new hnb(lo0Var.getParentActivity());
                hnbVar.o(2131232180, sc6.a0(null, null, 2131753497, new Object[0]), false);
                hnbVar.s = 64;
                int i3 = pqb.q6;
                hnbVar.g(i3, i3);
                viewGroup2 = hnbVar;
                break;
            case 11:
                viewGroup2 = new zy4(lo0Var.getParentActivity());
                break;
            case 12:
                sk1 sk1Var2 = new sk1(lo0Var.getParentActivity(), null);
                sk1Var2.setPadding(sk1Var2.getPaddingLeft(), gl.M(16.0f), sk1Var2.getRight(), gl.M(8.0f));
                viewGroup2 = sk1Var2;
                break;
            case 13:
                Activity parentActivity = lo0Var.getParentActivity();
                kqbVar2 = ((e) lo0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, kqbVar2);
                lo0Var.W = scrollSlidingTextTabStrip;
                int i4 = pqb.wi;
                int i5 = pqb.vi;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                st stVar = new st(this, lo0Var.getParentActivity());
                lo0Var.W.setDelegate(new wbd(this, (byte) 12));
                stVar.addView(lo0Var.W, que.c(48.0f, -2));
                viewGroup2 = stVar;
                break;
            case 14:
                viewGroup2 = lo0Var.m0(lo0Var.getParentActivity());
                break;
            case 15:
                sb sbVar = new sb((byte) 1, lo0Var.getParentActivity(), this);
                sbVar.setTag(-33024);
                viewGroup2 = sbVar;
                break;
        }
        return uv6.h(viewGroup2, viewGroup2, -1, -2);
    }
}
