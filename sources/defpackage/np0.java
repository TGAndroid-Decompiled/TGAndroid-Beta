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
public final class np0 extends oa {
    public final up0 d;

    public np0(up0 up0Var) {
        this.d = up0Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return ((tp0) this.d.d0.get(fh9Var.b())).b;
    }

    @Override
    public final int b() {
        return this.d.d0.size();
    }

    @Override
    public final int d(int i) {
        return ((tp0) this.d.d0.get(i)).a;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        up0 up0Var;
        int i2;
        tp0 tp0Var;
        String a0;
        int i3 = fh9Var.f;
        if (i3 != 4 && i3 != 14 && i3 != 15) {
            if (i3 != 1 && i3 != 12 && i3 != 16) {
                if (i3 == 0) {
                    nbb nbbVar = (nbb) fh9Var.a;
                    nbbVar.a(Integer.toString(this.d.U.level), 0, null, ii6.M0(2131753146, null));
                    up0 up0Var2 = this.d;
                    TL_stats.TL_statsPercentValue tL_statsPercentValue = up0Var2.U.premium_audience;
                    int i4 = 2131746683;
                    if (tL_statsPercentValue != null) {
                        double d = tL_statsPercentValue.total;
                        if (d != 0.0d) {
                            String str = "≈" + ((int) this.d.U.premium_audience.part);
                            String concat = String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%");
                            if (bf2.V(this.d.j0)) {
                                i4 = 2131746573;
                            }
                            nbbVar.a(str, 1, concat, ii6.M0(i4, null));
                            nbbVar.a(String.valueOf(this.d.U.boosts), 2, null, ii6.M0(2131753149, null));
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                            nbbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, ii6.M0(2131753144, null));
                            nbbVar.setPadding(bm.M(23.0f), nbbVar.getPaddingTop(), bm.M(23.0f), nbbVar.getPaddingBottom());
                            return;
                        }
                    }
                    if (bf2.V(up0Var2.j0)) {
                        i4 = 2131746573;
                    }
                    nbbVar.a("~0", 1, "0%", ii6.M0(i4, null));
                    nbbVar.a(String.valueOf(this.d.U.boosts), 2, null, ii6.M0(2131753149, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
                    nbbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, ii6.M0(2131753144, null));
                    nbbVar.setPadding(bm.M(23.0f), nbbVar.getPaddingTop(), bm.M(23.0f), nbbVar.getPaddingBottom());
                    return;
                } else if (i3 == 5) {
                    TL_stories.Boost boost = ((tp0) this.d.d0.get(i)).d;
                    TLRPC.User X1 = mj7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
                    r35 r35Var = (r35) fh9Var.a;
                    int i5 = boost.multiplier;
                    long j = boost.expires;
                    if (i5 > 1) {
                        a0 = ii6.a0("BoostsExpireOn", null, 2131753148, ii6.r(j, false));
                    } else {
                        a0 = ii6.a0("BoostExpireOn", null, 2131753648, ii6.r(j, false));
                    }
                    r35Var.d(X1, by2.p(X1), a0, !((tp0) this.d.d0.get(i)).f);
                    r35Var.setStatus(boost);
                    r35Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 6) {
                    ovb ovbVar = (ovb) fh9Var.a;
                    ovbVar.setText(((tp0) this.d.d0.get(i)).c);
                    ovbVar.setTextColor(eyb.p1(0.875f, -1));
                    return;
                } else if (i3 == 9) {
                    cq6 cq6Var = (cq6) fh9Var.a;
                    up0 up0Var3 = this.d;
                    if (up0Var3.e0 == 0) {
                        cq6Var.b(2131230874, 5, ii6.G(up0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                        return;
                    } else {
                        cq6Var.b(2131230874, 5, ii6.G(up0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                        return;
                    }
                } else if (i3 == 3) {
                    ((ac6) fh9Var.a).setLink(((tp0) this.d.d0.get(i)).c);
                    return;
                } else if (i3 == 11) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = ((tp0) this.d.d0.get(i)).e;
                    u35 u35Var = (u35) fh9Var.a;
                    if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                        u35Var.d(prepaidGiveaway, ii6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), ii6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", ii6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !tp0Var.f);
                    } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        u35Var.d(prepaidGiveaway, ii6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), ii6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !tp0Var.f);
                    }
                    u35Var.setImage(prepaidGiveaway);
                    u35Var.setAvatarPadding(5);
                    return;
                } else if (i3 == 13) {
                    if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                        up0 up0Var4 = this.d;
                        up0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(up0Var4.p0), Integer.valueOf(this.d.o0))));
                        this.d.W.g();
                        up0 up0Var5 = this.d;
                        up0Var5.W.a(0, ii6.G(up0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                        if (mj7.s1(this.d.T).n4.X1.f && (i2 = (up0Var = this.d).o0) > 0 && i2 != up0Var.p0) {
                            up0Var.W.a(1, ii6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                        }
                        up0 up0Var6 = this.d;
                        up0Var6.W.setInitialTabId(up0Var6.e0);
                        this.d.W.c();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            cm1 cm1Var = (cm1) fh9Var.a;
            cm1Var.setTitle(((tp0) this.d.d0.get(i)).c);
            cm1Var.c(false);
            if (fh9Var.f == 12) {
                cm1Var.setPadding(bm.M(3.0f), cm1Var.getPaddingTop(), cm1Var.getPaddingRight(), cm1Var.getPaddingBottom());
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbbVar;
        ViewGroup viewGroup2;
        ayb aybVar;
        int i2;
        ayb aybVar2;
        up0 up0Var = this.d;
        switch (i) {
            case 0:
                nbbVar = new nbb(up0Var.getParentActivity(), 2);
                viewGroup2 = nbbVar;
                break;
            case 1:
            case 16:
                ViewGroup cm1Var = new cm1(up0Var.getParentActivity(), null);
                cm1Var.setPadding(cm1Var.getPaddingLeft(), bm.M(16.0f), cm1Var.getRight(), bm.M(16.0f));
                viewGroup2 = cm1Var;
                break;
            case 2:
                viewGroup2 = new ama(viewGroup.getContext(), 0, 0);
                break;
            case 3:
                ac6 ac6Var = new ac6(up0Var.getParentActivity(), up0Var, null, false, false);
                ac6Var.d.setVisibility(8);
                ac6Var.a.setGravity(17);
                ac6Var.h.setVisibility(8);
                ac6Var.w.setVisibility(8);
                ac6Var.setPadding(bm.M(11.0f), 0, bm.M(11.0f), bm.M(24.0f));
                viewGroup2 = ac6Var;
                break;
            case 4:
            default:
                zad.b();
                return null;
            case 5:
                viewGroup2 = new r35(up0Var.getParentActivity());
                break;
            case 6:
                Context context = viewGroup.getContext();
                aybVar = ((e) up0Var).resourceProvider;
                viewGroup2 = new ovb(20, aybVar, context);
                break;
            case 7:
                viewGroup2 = new yn4(up0Var.getParentActivity(), 8, (byte) 0);
                break;
            case 8:
                nbbVar = new b6(up0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(up0Var.getParentActivity());
                if (bf2.V(up0Var.j0)) {
                    i2 = 2131747880;
                } else {
                    i2 = 2131747881;
                }
                jo4.u(14.0f, i2, 1, textView, null);
                gzb.X(textView, eyb.s6, null);
                textView.setGravity(17);
                nbbVar.addView(textView, j3f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                viewGroup2 = nbbVar;
                break;
            case 9:
                mp0 mp0Var = new mp0(up0Var.getParentActivity(), null, (byte) 0);
                mp0Var.a(eyb.p6, eyb.o6);
                viewGroup2 = mp0Var;
                break;
            case 10:
                yub yubVar = new yub(up0Var.getParentActivity());
                yubVar.o(2131232182, ii6.a0(null, null, 2131753499, new Object[0]), false);
                yubVar.s = 64;
                int i3 = eyb.k6;
                yubVar.g(i3, i3);
                viewGroup2 = yubVar;
                break;
            case 11:
                viewGroup2 = new u35(up0Var.getParentActivity());
                break;
            case 12:
                cm1 cm1Var2 = new cm1(up0Var.getParentActivity(), null);
                cm1Var2.setPadding(cm1Var2.getPaddingLeft(), bm.M(16.0f), cm1Var2.getRight(), bm.M(8.0f));
                viewGroup2 = cm1Var2;
                break;
            case 13:
                Activity parentActivity = up0Var.getParentActivity();
                aybVar2 = ((e) up0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, aybVar2);
                up0Var.W = scrollSlidingTextTabStrip;
                int i4 = eyb.oi;
                int i5 = eyb.ni;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                up0Var.W.setCompactPills(true);
                n7a n7aVar = new n7a(this, up0Var.getParentActivity());
                up0Var.W.setDelegate(new ckd(this));
                n7aVar.addView(up0Var.W, j3f.c(48.0f, -2));
                viewGroup2 = n7aVar;
                break;
            case 14:
                viewGroup2 = up0Var.p0(up0Var.getParentActivity());
                break;
            case 15:
                wb wbVar = new wb((byte) 1, up0Var.getParentActivity(), this);
                wbVar.setTag(-33024);
                viewGroup2 = wbVar;
                break;
        }
        return e37.h(viewGroup2, viewGroup2, -1, -2);
    }
}
