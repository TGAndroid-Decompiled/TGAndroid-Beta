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
public final class ai1 extends oa {
    public int d = -1;
    public int e = -1;
    public final ci1 f;

    public ai1(ci1 ci1Var) {
        this.f = ci1Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return ((bi1) this.f.y.get(cj9Var.b())).b;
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
    public final void t(cj9 cj9Var, int i) {
        ci1 ci1Var;
        int i2;
        bi1 bi1Var;
        String a0;
        int i3 = cj9Var.f;
        if (i3 != 4) {
            if (i3 != 1 && i3 != 12) {
                if (i3 == 0) {
                    jdb jdbVar = (jdb) cj9Var.a;
                    jdbVar.a(Integer.toString(this.f.d.level), 0, null, wi6.M0(2131753146, null));
                    ci1 ci1Var2 = this.f;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = ci1Var2.d.premium_audience;
                    int i4 = 2131746633;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.f.d.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (bf2.V(this.f.J)) {
                                i4 = 2131746523;
                            }
                            jdbVar.a(str, 1, concat, wi6.M0(i4, null));
                            jdbVar.a(String.valueOf(this.f.d.boosts), 2, null, wi6.M0(2131753149, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                            jdbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, wi6.M0(2131753144, null));
                            return;
                        }
                    }
                    if (bf2.V(ci1Var2.J)) {
                        i4 = 2131746523;
                    }
                    jdbVar.a("≈0", 1, "0%", wi6.M0(i4, null));
                    jdbVar.a(String.valueOf(this.f.d.boosts), 2, null, wi6.M0(2131753149, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                    jdbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, wi6.M0(2131753144, null));
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((bi1) this.f.y.get(i)).d;
                    TLRPC.User Z1 = pk7.u1(this.f.b).Z1(Long.valueOf(boost.user_id));
                    b45 b45Var = (b45) cj9Var.a;
                    int i5 = boost.multiplier;
                    int i6 = boost.expires;
                    if (i5 > 1) {
                        a0 = wi6.a0("BoostsExpireOn", null, 2131753148, wi6.r(i6, false));
                    } else {
                        a0 = wi6.a0("BoostExpireOn", null, 2131753648, wi6.r(i6, false));
                    }
                    b45Var.d(Z1, yx2.p(Z1), a0, !((bi1) this.f.y.get(i)).f);
                    b45Var.setStatus(boost);
                    b45Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    ((wxb) cj9Var.a).setText(((bi1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 9) {
                    uq6 uq6Var = (uq6) cj9Var.a;
                    ci1 ci1Var3 = this.f;
                    if (ci1Var3.E == 0) {
                        uq6Var.b(2131230874, 5, wi6.G(ci1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        uq6Var.b(2131230874, 5, wi6.G(ci1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((oc6) cj9Var.a).setLink(((bi1) this.f.y.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((bi1) this.f.y.get(i)).e;
                    f45 f45Var = (f45) cj9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        f45Var.d(prepaidGiveaway, wi6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), wi6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", wi6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !bi1Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        f45Var.d(prepaidGiveaway, wi6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), wi6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !bi1Var.f);
                    }
                    f45Var.setImage(prepaidGiveaway);
                    f45Var.setAvatarPadding(5);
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
                        ci1Var5.f.a(0, wi6.G(ci1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                        if (pk7.u1(this.f.b).n4.d2.f && (i2 = (ci1Var = this.f).O) > 0 && i2 != ci1Var.P) {
                            ci1Var.f.a(1, wi6.G(i2, "BoostingGiftsCount", new Object[0]), null);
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
            zl1 zl1Var = (zl1) cj9Var.a;
            zl1Var.setTitle(((bi1) this.f.y.get(i)).c);
            zl1Var.c(false);
            if (cj9Var.f == 12) {
                zl1Var.setPadding(bm.M(3.0f), zl1Var.getPaddingTop(), zl1Var.getPaddingRight(), zl1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        k9a k9aVar;
        int i2;
        ci1 ci1Var = this.f;
        k0c k0cVar = ci1Var.e;
        pdb pdbVar = ci1Var.c;
        switch (i) {
            case 0:
                k9aVar = new jdb(ci1Var.getContext(), 2);
                break;
            case 1:
                View zl1Var = new zl1(ci1Var.getContext(), null);
                zl1Var.setPadding(zl1Var.getPaddingLeft(), bm.M(16.0f), zl1Var.getRight(), bm.M(16.0f));
                k9aVar = zl1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i3 = p0c.U6;
                View aoaVar = new aoa(context, p0c.v0(null, i3, false), 0);
                r1c.h(i3, null, aoaVar);
                k9aVar = aoaVar;
                break;
            case 3:
                oc6 oc6Var = new oc6(ci1Var.getContext(), ci1Var.c, null, false, false);
                oc6Var.d.setVisibility(8);
                oc6Var.a.setGravity(17);
                oc6Var.h.setVisibility(8);
                oc6Var.w.setVisibility(8);
                oc6Var.setPadding(bm.M(11.0f), 0, bm.M(11.0f), bm.M(24.0f));
                k9aVar = oc6Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(ci1Var.getContext(), 2131231132, 0, 0, ci1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, bm.M(20.0f), 0, bm.M(20.0f));
                limitPreviewView.h(ci1Var.d, false);
                k9aVar = limitPreviewView;
                break;
            case 5:
                k9aVar = new b45(ci1Var.getContext());
                break;
            case 6:
                k9aVar = new wxb(20, k0cVar, viewGroup.getContext());
                break;
            case 7:
                k9aVar = new vn4(ci1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(ci1Var.getContext(), (byte) 3);
                TextView textView = new TextView(ci1Var.getContext());
                if (bf2.V(ci1Var.J)) {
                    i2 = 2131747831;
                } else {
                    i2 = 2131747832;
                }
                ho4.u(14.0f, i2, 1, textView, null);
                r1c.X(textView, p0c.s6, null);
                textView.setGravity(17);
                b6Var.addView(textView, o6f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                k9aVar = b6Var;
                break;
            case 9:
                kp0 kp0Var = new kp0(ci1Var.getContext(), null, (byte) 1);
                kp0Var.a(p0c.p6, p0c.o6);
                k9aVar = kp0Var;
                break;
            case 10:
                gxb gxbVar = new gxb(ci1Var.getContext());
                gxbVar.o(2131232186, wi6.a0("BoostingGetBoostsViaGifts", null, 2131753499, new Object[0]), false);
                gxbVar.s = 64;
                int i4 = p0c.k6;
                gxbVar.g(i4, i4);
                k9aVar = gxbVar;
                break;
            case 11:
                k9aVar = new f45(ci1Var.getContext());
                break;
            case 12:
                View zl1Var2 = new zl1(ci1Var.getContext(), null);
                zl1Var2.setPadding(zl1Var2.getPaddingLeft(), bm.M(16.0f), zl1Var2.getRight(), bm.M(8.0f));
                k9aVar = zl1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(pdbVar.getParentActivity(), k0cVar);
                ci1Var.f = scrollSlidingTextTabStrip;
                int i5 = p0c.oi;
                int i6 = p0c.ni;
                scrollSlidingTextTabStrip.M = i5;
                scrollSlidingTextTabStrip.N = i6;
                scrollSlidingTextTabStrip.updateColors();
                ci1Var.f.setCompactPills(true);
                k9a k9aVar2 = new k9a(this, pdbVar.getParentActivity());
                ci1Var.f.setDelegate(new vx9(this, (byte) 18));
                k9aVar2.addView(ci1Var.f, o6f.c(48.0f, -2));
                k9aVar = k9aVar2;
                break;
            default:
                hed.b();
                return null;
        }
        return j47.h(k9aVar, k9aVar, -1, -2);
    }
}
