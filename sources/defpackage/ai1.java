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
public final class ai1 extends na {
    public int d = -1;
    public int e = -1;
    public final ci1 f;

    public ai1(ci1 ci1Var) {
        this.f = ci1Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return ((bi1) this.f.y.get(zf9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.f.y.size();
    }

    @Override
    public final int d(int i) {
        return ((bi1) this.f.y.get(i)).a;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        ci1 ci1Var;
        int i2;
        bi1 bi1Var;
        String a0;
        int i3 = zf9Var.f;
        if (i3 != 4) {
            if (i3 != 1 && i3 != 12) {
                if (i3 == 0) {
                    w9b w9bVar = (w9b) zf9Var.a;
                    w9bVar.a(Integer.toString(this.f.d.level), 0, null, jh6.M0(2131753146, null));
                    ci1 ci1Var2 = this.f;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = ci1Var2.d.premium_audience;
                    int i4 = 2131746699;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.f.d.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (ve2.V(this.f.J)) {
                                i4 = 2131746589;
                            }
                            w9bVar.a(str, 1, concat, jh6.M0(i4, null));
                            w9bVar.a(String.valueOf(this.f.d.boosts), 2, null, jh6.M0(2131753149, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                            w9bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, jh6.M0(2131753144, null));
                            return;
                        }
                    }
                    if (ve2.V(ci1Var2.J)) {
                        i4 = 2131746589;
                    }
                    w9bVar.a("≈0", 1, "0%", jh6.M0(i4, null));
                    w9bVar.a(String.valueOf(this.f.d.boosts), 2, null, jh6.M0(2131753149, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                    w9bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, jh6.M0(2131753144, null));
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((bi1) this.f.y.get(i)).d;
                    TLRPC.User X1 = li7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                    b35 b35Var = (b35) zf9Var.a;
                    int i5 = boost.multiplier;
                    int i6 = boost.expires;
                    if (i5 > 1) {
                        a0 = jh6.a0("BoostsExpireOn", null, 2131753148, jh6.r(i6, false));
                    } else {
                        a0 = jh6.a0("BoostExpireOn", null, 2131753648, jh6.r(i6, false));
                    }
                    b35Var.d(X1, px2.p(X1), a0, !((bi1) this.f.y.get(i)).f);
                    b35Var.setStatus(boost);
                    b35Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    ((rtb) zf9Var.a).setText(((bi1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 9) {
                    fp6 fp6Var = (fp6) zf9Var.a;
                    ci1 ci1Var3 = this.f;
                    if (ci1Var3.E == 0) {
                        fp6Var.b(2131230874, 5, jh6.G(ci1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        fp6Var.b(2131230874, 5, jh6.G(ci1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((bb6) zf9Var.a).setLink(((bi1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((bi1) this.f.y.get(i)).e;
                    f35 f35Var = (f35) zf9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        f35Var.d(prepaidGiveaway, jh6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), jh6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", jh6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !bi1Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        f35Var.d(prepaidGiveaway, jh6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), jh6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !bi1Var.f);
                    }
                    f35Var.setImage(prepaidGiveaway);
                    f35Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    int i7 = this.d;
                    ci1 ci1Var4 = this.f;
                    int i8 = ci1Var4.P;
                    if (i7 != i8 || this.e != ci1Var4.O) {
                        this.d = i8;
                        this.e = ci1Var4.O;
                        ci1Var4.f.g();
                        ci1 ci1Var5 = this.f;
                        ci1Var5.f.a(0, jh6.G(ci1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                        if (li7.s1(this.f.b).n4.Y1.f && (i2 = (ci1Var = this.f).O) > 0 && i2 != ci1Var.P) {
                            ci1Var.f.a(1, jh6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        ci1 ci1Var6 = this.f;
                        ci1Var6.f.setInitialTabId(ci1Var6.E);
                        this.f.f.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            zl1 zl1Var = (zl1) zf9Var.a;
            zl1Var.setTitle(((bi1) this.f.y.get(i)).c);
            zl1Var.c(false);
            if (zf9Var.f == 12) {
                zl1Var.setPadding(am.M(3.0f), zl1Var.getPaddingTop(), zl1Var.getPaddingRight(), zl1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        f6a f6aVar;
        int i2;
        ci1 ci1Var = this.f;
        ewb ewbVar = ci1Var.e;
        cab cabVar = ci1Var.c;
        switch (i) {
            case 0:
                f6aVar = new w9b(ci1Var.getContext(), 2);
                break;
            case 1:
                View zl1Var = new zl1(ci1Var.getContext(), null);
                zl1Var.setPadding(zl1Var.getPaddingLeft(), am.M(16.0f), zl1Var.getRight(), am.M(16.0f));
                f6aVar = zl1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i3 = jwb.a7;
                View mkaVar = new mka(context, jwb.x0(null, i3, false), 0);
                hxb.h(i3, null, mkaVar);
                f6aVar = mkaVar;
                break;
            case 3:
                bb6 bb6Var = new bb6(ci1Var.getContext(), ci1Var.c, null, false, false);
                bb6Var.d.setVisibility(8);
                bb6Var.a.setGravity(17);
                bb6Var.h.setVisibility(8);
                bb6Var.w.setVisibility(8);
                bb6Var.setPadding(am.M(11.0f), 0, am.M(11.0f), am.M(24.0f));
                f6aVar = bb6Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(ci1Var.getContext(), 2131231132, 0, 0, ci1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, am.M(20.0f), 0, am.M(20.0f));
                limitPreviewView.h(ci1Var.d, false);
                f6aVar = limitPreviewView;
                break;
            case 5:
                f6aVar = new b35(ci1Var.getContext());
                break;
            case 6:
                f6aVar = new rtb(20, ewbVar, viewGroup.getContext());
                break;
            case 7:
                f6aVar = new hn4(ci1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(ci1Var.getContext(), (byte) 3);
                TextView textView = new TextView(ci1Var.getContext());
                if (ve2.V(ci1Var.J)) {
                    i2 = 2131747896;
                } else {
                    i2 = 2131747897;
                }
                ah4.u(14.0f, i2, 1, textView, null);
                hxb.X(textView, jwb.y6, null);
                textView.setGravity(17);
                b6Var.addView(textView, b1f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                f6aVar = b6Var;
                break;
            case 9:
                mp0 mp0Var = new mp0(ci1Var.getContext(), null, (byte) 1);
                mp0Var.a(jwb.v6, jwb.u6);
                f6aVar = mp0Var;
                break;
            case 10:
                btb btbVar = new btb(ci1Var.getContext());
                btbVar.o(2131232182, jh6.a0("BoostingGetBoostsViaGifts", null, 2131753499, new Object[0]), false);
                btbVar.s = 64;
                int i4 = jwb.q6;
                btbVar.g(i4, i4);
                f6aVar = btbVar;
                break;
            case 11:
                f6aVar = new f35(ci1Var.getContext());
                break;
            case 12:
                View zl1Var2 = new zl1(ci1Var.getContext(), null);
                zl1Var2.setPadding(zl1Var2.getPaddingLeft(), am.M(16.0f), zl1Var2.getRight(), am.M(8.0f));
                f6aVar = zl1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(cabVar.getParentActivity(), ewbVar);
                ci1Var.f = scrollSlidingTextTabStrip;
                int i5 = jwb.ui;
                int i6 = jwb.ti;
                scrollSlidingTextTabStrip.M = i5;
                scrollSlidingTextTabStrip.N = i6;
                scrollSlidingTextTabStrip.updateColors();
                ci1Var.f.setCompactPills(true);
                f6a f6aVar2 = new f6a(this, cabVar.getParentActivity());
                ci1Var.f.setDelegate(new ou9(this, (byte) 18));
                f6aVar2.addView(ci1Var.f, b1f.c(48.0f, -2));
                f6aVar = f6aVar2;
                break;
            default:
                t8d.b();
                return null;
        }
        return xz6.h(f6aVar, f6aVar, -1, -2);
    }
}
