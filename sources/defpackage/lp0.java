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
public final class lp0 extends oa {
    public final sp0 d;

    public lp0(sp0 sp0Var) {
        this.d = sp0Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return ((rp0) this.d.d0.get(cj9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.d.d0.size();
    }

    @Override
    public final int d(int i) {
        return ((rp0) this.d.d0.get(i)).a;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        sp0 sp0Var;
        int i2;
        rp0 rp0Var;
        String a0;
        int i3 = cj9Var.f;
        if (i3 != 4 && i3 != 14 && i3 != 15) {
            if (i3 != 1 && i3 != 12 && i3 != 16) {
                if (i3 == 0) {
                    jdb jdbVar = (jdb) cj9Var.a;
                    jdbVar.a(Integer.toString(this.d.U.level), 0, null, wi6.M0(2131753146, null));
                    sp0 sp0Var2 = this.d;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = sp0Var2.U.premium_audience;
                    int i4 = 2131746633;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.d.U.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (bf2.V(this.d.j0)) {
                                i4 = 2131746523;
                            }
                            jdbVar.a(str, 1, concat, wi6.M0(i4, null));
                            jdbVar.a(String.valueOf(this.d.U.boosts), 2, null, wi6.M0(2131753149, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                            jdbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, wi6.M0(2131753144, null));
                            jdbVar.setPadding(bm.M(23.0f), jdbVar.getPaddingTop(), bm.M(23.0f), jdbVar.getPaddingBottom());
                            return;
                        }
                    }
                    if (bf2.V(sp0Var2.j0)) {
                        i4 = 2131746523;
                    }
                    jdbVar.a("~0", 1, "0%", wi6.M0(i4, null));
                    jdbVar.a(String.valueOf(this.d.U.boosts), 2, null, wi6.M0(2131753149, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
                    jdbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, wi6.M0(2131753144, null));
                    jdbVar.setPadding(bm.M(23.0f), jdbVar.getPaddingTop(), bm.M(23.0f), jdbVar.getPaddingBottom());
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((rp0) this.d.d0.get(i)).d;
                    TLRPC.User Z1 = pk7.u1(this.d.T).Z1(Long.valueOf(boost.user_id));
                    b45 b45Var = (b45) cj9Var.a;
                    int i5 = boost.multiplier;
                    long j = boost.expires;
                    if (i5 > 1) {
                        a0 = wi6.a0("BoostsExpireOn", null, 2131753148, wi6.r(j, false));
                    } else {
                        a0 = wi6.a0("BoostExpireOn", null, 2131753648, wi6.r(j, false));
                    }
                    b45Var.d(Z1, yx2.p(Z1), a0, !((rp0) this.d.d0.get(i)).f);
                    b45Var.setStatus(boost);
                    b45Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    wxb wxbVar = (wxb) cj9Var.a;
                    wxbVar.setText(((rp0) this.d.d0.get(i)).c);
                    wxbVar.setTextColor(p0c.p1(0.875f, -1));
                    return;
                } else if (i3 == 9) {
                    uq6 uq6Var = (uq6) cj9Var.a;
                    sp0 sp0Var3 = this.d;
                    if (sp0Var3.e0 == 0) {
                        uq6Var.b(2131230874, 5, wi6.G(sp0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        uq6Var.b(2131230874, 5, wi6.G(sp0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((oc6) cj9Var.a).setLink(((rp0) this.d.d0.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((rp0) this.d.d0.get(i)).e;
                    f45 f45Var = (f45) cj9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        f45Var.d(prepaidGiveaway, wi6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), wi6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", wi6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !rp0Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        f45Var.d(prepaidGiveaway, wi6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), wi6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !rp0Var.f);
                    }
                    f45Var.setImage(prepaidGiveaway);
                    f45Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                        sp0 sp0Var4 = this.d;
                        sp0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(sp0Var4.p0), Integer.valueOf(this.d.o0))));
                        this.d.W.g();
                        sp0 sp0Var5 = this.d;
                        sp0Var5.W.a(0, wi6.G(sp0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                        if (pk7.u1(this.d.T).n4.d2.f && (i2 = (sp0Var = this.d).o0) > 0 && i2 != sp0Var.p0) {
                            sp0Var.W.a(1, wi6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        sp0 sp0Var6 = this.d;
                        sp0Var6.W.setInitialTabId(sp0Var6.e0);
                        this.d.W.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            zl1 zl1Var = (zl1) cj9Var.a;
            zl1Var.setTitle(((rp0) this.d.d0.get(i)).c);
            zl1Var.c(false);
            if (cj9Var.f == 12) {
                zl1Var.setPadding(bm.M(3.0f), zl1Var.getPaddingTop(), zl1Var.getPaddingRight(), zl1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        ViewGroup jdbVar;
        ViewGroup viewGroup2;
        k0c k0cVar;
        int i2;
        k0c k0cVar2;
        sp0 sp0Var = this.d;
        switch (i) {
            case 0:
                jdbVar = new jdb(sp0Var.getParentActivity(), 2);
                viewGroup2 = jdbVar;
                break;
            case 1:
            case 16:
                ViewGroup zl1Var = new zl1(sp0Var.getParentActivity(), null);
                zl1Var.setPadding(zl1Var.getPaddingLeft(), bm.M(16.0f), zl1Var.getRight(), bm.M(16.0f));
                viewGroup2 = zl1Var;
                break;
            case 2:
                viewGroup2 = new aoa(viewGroup.getContext(), 0, 0);
                break;
            case 3:
                oc6 oc6Var = new oc6(sp0Var.getParentActivity(), sp0Var, null, false, false);
                oc6Var.d.setVisibility(8);
                oc6Var.a.setGravity(17);
                oc6Var.h.setVisibility(8);
                oc6Var.w.setVisibility(8);
                oc6Var.setPadding(bm.M(11.0f), 0, bm.M(11.0f), bm.M(24.0f));
                viewGroup2 = oc6Var;
                break;
            case 4:
            default:
                hed.b();
                return null;
            case 5:
                viewGroup2 = new b45(sp0Var.getParentActivity());
                break;
            case 6:
                Context context = viewGroup.getContext();
                k0cVar = ((e) sp0Var).resourceProvider;
                viewGroup2 = new wxb(20, k0cVar, context);
                break;
            case 7:
                viewGroup2 = new vn4(sp0Var.getParentActivity(), 8, (byte) 0);
                break;
            case 8:
                jdbVar = new b6(sp0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(sp0Var.getParentActivity());
                if (bf2.V(sp0Var.j0)) {
                    i2 = 2131747831;
                } else {
                    i2 = 2131747832;
                }
                ho4.u(14.0f, i2, 1, textView, null);
                r1c.X(textView, p0c.s6, null);
                textView.setGravity(17);
                jdbVar.addView(textView, n6f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                viewGroup2 = jdbVar;
                break;
            case 9:
                kp0 kp0Var = new kp0(sp0Var.getParentActivity(), null, (byte) 0);
                kp0Var.a(p0c.p6, p0c.o6);
                viewGroup2 = kp0Var;
                break;
            case 10:
                gxb gxbVar = new gxb(sp0Var.getParentActivity());
                gxbVar.o(2131232186, wi6.a0(null, null, 2131753499, new Object[0]), false);
                gxbVar.s = 64;
                int i3 = p0c.k6;
                gxbVar.g(i3, i3);
                viewGroup2 = gxbVar;
                break;
            case 11:
                viewGroup2 = new f45(sp0Var.getParentActivity());
                break;
            case 12:
                zl1 zl1Var2 = new zl1(sp0Var.getParentActivity(), null);
                zl1Var2.setPadding(zl1Var2.getPaddingLeft(), bm.M(16.0f), zl1Var2.getRight(), bm.M(8.0f));
                viewGroup2 = zl1Var2;
                break;
            case 13:
                Activity parentActivity = sp0Var.getParentActivity();
                k0cVar2 = ((e) sp0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, k0cVar2);
                sp0Var.W = scrollSlidingTextTabStrip;
                int i4 = p0c.oi;
                int i5 = p0c.ni;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                sp0Var.W.setCompactPills(true);
                k9a k9aVar = new k9a(this, sp0Var.getParentActivity());
                sp0Var.W.setDelegate(new mnd(this, (byte) 11));
                k9aVar.addView(sp0Var.W, n6f.c(48.0f, -2));
                viewGroup2 = k9aVar;
                break;
            case 14:
                viewGroup2 = sp0Var.p0(sp0Var.getParentActivity());
                break;
            case 15:
                wb wbVar = new wb((byte) 1, sp0Var.getParentActivity(), this);
                wbVar.setTag(-33024);
                viewGroup2 = wbVar;
                break;
        }
        return j47.h(viewGroup2, viewGroup2, -1, -2);
    }
}
