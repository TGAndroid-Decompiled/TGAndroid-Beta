package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Date;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class fo0 {
    public static void a(de deVar, boolean z) {
        j1b j1bVar = deVar.f;
        if (j1bVar != null) {
            j1bVar.setTextSize(1, 20.0f);
        }
        xx3 xx3Var = deVar.n;
        if (xx3Var != null) {
            xx3Var.setTextSize(1, 14.0f);
        }
        xx3 xx3Var2 = deVar.n;
        if (xx3Var2 != null) {
            xx3Var2.setLineSpacing(bm.M(2.5f), 1.0f);
        }
        if (!z) {
            ((ViewGroup.MarginLayoutParams) deVar.u0.getLayoutParams()).topMargin = bm.M(-14.0f);
        }
    }

    public static String b(fc7 fc7Var) {
        if (fc7Var == null) {
            return "";
        }
        String c1 = fc7Var.c1();
        if (c1 == null) {
            TLRPC.Chat M0 = pk7.u1(znc.t0).M0(Long.valueOf(-fc7.F1(fc7Var.k.peer_id)));
            if (M0 == null) {
                return "";
            }
            return M0.title;
        }
        return c1;
    }

    public static void c(TLRPC.TL_error tL_error, FrameLayout frameLayout, k0c k0cVar, Runnable runnable) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null) {
            if (str.contains("PREMIUM_SUB_ACTIVE_UNTIL_")) {
                String format = wi6.D0().n0().format(new Date(Long.parseLong(tL_error.text.replace("PREMIUM_SUB_ACTIVE_UNTIL_", "")) * 1000));
                SpannableStringBuilder R2 = bm.R2(wi6.M0(2131749396, "GiftPremiumActivateErrorText"), p0c.pj, 0, runnable, null);
                j41 j41Var = new j41(frameLayout, k0cVar);
                String M0 = wi6.M0(2131749395, null);
                j41Var.I(2131623982, M0, bm.K2(R2, bm.W2("**" + format + "**"), "%1$s")).j();
                try {
                    frameLayout.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            j(frameLayout.getContext(), tL_error);
        }
    }

    public static void d(boolean z, String str, TLRPC.TL_payments_giveawayInfo tL_payments_giveawayInfo, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, k0c k0cVar) {
        boolean z2;
        boolean z3;
        int i;
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        int i3 = tL_messageMediaGiveaway.quantity;
        String G = wi6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = wi6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = wi6.D0().o0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        String format3 = wi6.D0().t0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        if (tL_messageMediaGiveaway.channels.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((tL_messageMediaGiveaway.flags & 32) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, activity);
        String M0 = wi6.M0(2131753481, "BoostingGiveAwayAbout");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            if (z) {
                str5 = "BoostingStarsGiveawayHowItWorksText";
            } else {
                str5 = "BoostingStarsGiveawayHowItWorksTextGroup";
            }
            str2 = format;
            i = 0;
            spannableStringBuilder.append((CharSequence) bm.W2(wi6.K(str5, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            i = 0;
            str2 = format;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksText";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextGroup";
            }
            spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str6 = tL_messageMediaGiveaway.prize_description;
        if (str6 != null && !str6.isEmpty()) {
            String str7 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[2];
            objArr[i] = str;
            objArr[1] = str7;
            spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[i] = format2;
                objArr2[1] = format3;
                String G2 = wi6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[i] = str2;
                objArr3[1] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveral1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[i] = str2;
                objArr4[1] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(i3, "BoostingGiveawayHowItWorksSubTextDate", objArr4)));
            }
        } else if (z2) {
            int i4 = i;
            String G3 = wi6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[i4]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[i4] = str2;
            objArr5[1] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveral1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[i] = str2;
            objArr6[1] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(i3, "BoostingGiveawayHowItWorksSubText", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        if (tL_payments_giveawayInfo.participating) {
            if (z2) {
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayParticipantMultiPlural", str)));
            } else {
                j47.s("BoostingGiveawayParticipant", null, 2131753388, new Object[]{str}, spannableStringBuilder);
            }
        } else {
            String str8 = tL_payments_giveawayInfo.disallowed_country;
            if (str8 != null && !str8.isEmpty()) {
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.M0(2131753389, "BoostingGiveawayNotEligibleCountry")));
            } else if (tL_payments_giveawayInfo.admin_disallowed_chat_id != 0) {
                TLRPC.Chat M02 = pk7.u1(znc.t0).M0(Long.valueOf(tL_payments_giveawayInfo.admin_disallowed_chat_id));
                if (M02 != null) {
                    str4 = M02.title;
                } else {
                    str4 = "";
                }
                if (z) {
                    i2 = 2131753391;
                } else {
                    i2 = 2131753390;
                }
                j47.s(null, null, i2, new Object[]{str4}, spannableStringBuilder);
            } else if (tL_payments_giveawayInfo.joined_too_early_date != 0) {
                j47.s("BoostingGiveawayNotEligible", null, 2131753392, new Object[]{wi6.D0().t0().format(new Date(tL_payments_giveawayInfo.joined_too_early_date * 1000))}, spannableStringBuilder);
            } else if (z2) {
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayTakePartMultiPlural", str, str2)));
            } else {
                j47.s("BoostingGiveawayTakePart", null, 2131753353, new Object[]{str, str2}, spannableStringBuilder);
            }
        }
        deVar.U = spannableStringBuilder;
        alertDialog$Builder.j(wi6.M0(2131747424, "OK"), new ila((byte) 3));
        a(alertDialog$Builder.o(), false);
    }

    public static void e(boolean z, String str, TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, k0c k0cVar) {
        boolean z2;
        boolean z3;
        String str2;
        int i;
        String str3;
        String M0;
        String str4;
        if (tL_messageMediaGiveaway.until_date == 0) {
            tL_messageMediaGiveaway.until_date = tL_payments_giveawayInfoResults.finish_date;
        }
        int i2 = tL_messageMediaGiveaway.quantity;
        String G = wi6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = wi6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = wi6.D0().o0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        String format3 = wi6.D0().t0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        if (tL_messageMediaGiveaway.channels.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((tL_messageMediaGiveaway.flags & 32) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, activity);
        String M02 = wi6.M0(2131753465, "BoostingGiveawayEnd");
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            if (z) {
                str4 = "BoostingStarsGiveawayHowItWorksTextEnd";
            } else {
                str4 = "BoostingStarsGiveawayHowItWorksTextEndGroup";
            }
            str2 = format;
            i = 1;
            spannableStringBuilder.append((CharSequence) bm.W2(wi6.K(str4, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            str2 = format;
            i = 1;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksTextEnd";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextEndGroup";
            }
            spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(i2, str3, str, Integer.valueOf(i2), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str5 = tL_messageMediaGiveaway.prize_description;
        if (str5 != null && !str5.isEmpty()) {
            String str6 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[2];
            objArr[0] = str;
            objArr[i] = str6;
            spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(i2, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[0] = format2;
                objArr2[i] = format3;
                String G2 = wi6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i2);
                Object[] objArr3 = new Object[4];
                objArr3[0] = str2;
                objArr3[i] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(i2, "BoostingGiveawayHowItWorksSubTextDateSeveralEnd1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i2);
                Object[] objArr4 = new Object[5];
                objArr4[0] = str2;
                objArr4[i] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(i2, "BoostingGiveawayHowItWorksSubTextDateEnd", objArr4)));
            }
        } else if (z2) {
            String G3 = wi6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[0]);
            Integer valueOf3 = Integer.valueOf(i2);
            Object[] objArr5 = new Object[4];
            objArr5[0] = str2;
            objArr5[i] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(i2, "BoostingGiveawayHowItWorksSubTextSeveralEnd1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i2);
            Object[] objArr6 = new Object[3];
            objArr6[0] = str2;
            objArr6[i] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(i2, "BoostingGiveawayHowItWorksSubTextEnd", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) " ");
        int i3 = tL_payments_giveawayInfoResults.activated_count;
        if (i3 > 0) {
            spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(i3, "BoostingGiveawayUsedLinksPlural", new Object[0])));
        }
        if (tL_payments_giveawayInfoResults.refunded) {
            String M03 = wi6.M0(2131753470, "BoostingGiveawayCanceledByPayment");
            TextView textView = new TextView(activity);
            textView.setTextSize(i, 14.0f);
            textView.setTypeface(bm.o());
            textView.setGravity(17);
            textView.setText(M03);
            int i4 = p0c.j7;
            r1c.X(textView, i4, k0cVar);
            ShapeDrawable a0 = p0c.a0(bm.M(10.0f), bm.M(10.0f), p0c.p1(0.1f, p0c.u0(i4, k0cVar)));
            n1c K = r1c.K(0.1f, i4);
            textView.setBackground(a0);
            r1c.j(textView, a0, K, null, k0cVar);
            textView.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
            deVar.c = textView;
            deVar.U = spannableStringBuilder;
            alertDialog$Builder.j(wi6.M0(2131751997, "Close"), new ila((byte) 3));
            a(alertDialog$Builder.o(), true);
            return;
        }
        deVar.U = spannableStringBuilder;
        if (tL_payments_giveawayInfoResults.winner) {
            M0 = wi6.M0(2131753344, null);
            if ((tL_payments_giveawayInfoResults.flags & 16) == 0) {
                alertDialog$Builder.j(wi6.M0(2131753346, "BoostingGiveawayViewPrize"), new mh0(tL_payments_giveawayInfoResults, (byte) 7));
            }
            alertDialog$Builder.g(wi6.M0(2131751997, "Close"), new ila((byte) 3));
        } else {
            M0 = wi6.M0(2131753345, "BoostingGiveawayYouNotWon");
            alertDialog$Builder.j(wi6.M0(2131751997, "Close"), new ila((byte) 3));
        }
        xx3 xx3Var = new xx3(activity);
        xw7.i(xx3Var);
        r1c.X(xx3Var, p0c.d5, k0cVar);
        xx3Var.setTextSize(1, 14.0f);
        xx3Var.setGravity(17);
        xx3Var.setText(M0);
        int M = bm.M(8.0f);
        int M2 = bm.M(8.0f);
        int i5 = p0c.hi;
        ShapeDrawable a02 = p0c.a0(M, M2, p0c.u0(i5, k0cVar));
        n1c M3 = r1c.M(i5);
        xx3Var.setBackground(a02);
        r1c.j(xx3Var, a02, M3, null, k0cVar);
        xx3Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(9.0f));
        deVar.d = xx3Var;
        a(alertDialog$Builder.o(), false);
    }

    public static void f(e eVar, TLRPC.Chat chat, boolean z) {
        if (eVar == null) {
            return;
        }
        bm.h3(new fh(j41.b0(eVar), z, chat, eVar.getResourceProvider()), 300L);
    }

    public static void g(int i) {
        String str;
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (i < 60) {
            str = wi6.G(i, "Seconds", new Object[0]);
        } else if (i < 3600) {
            str = wi6.G(i / 60, "Minutes", new Object[0]);
        } else {
            int i2 = (i / 60) / 60;
            if (i2 > 2) {
                str = wi6.G(i2, "Hours", new Object[0]);
            } else {
                str = wi6.G(i2, "Hours", new Object[0]) + " " + wi6.G(i % 60, "Minutes", new Object[0]);
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M0 = wi6.M0(2131752540, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.W2(wi6.a0("CantBoostTooOftenDescription", null, 2131752539, str));
        alertDialog$Builder.j(wi6.M0(2131747424, null), new yn0((byte) 2));
        alertDialog$Builder.o();
    }

    public static void h(long j) {
        SpannableStringBuilder W2;
        if (j == znc.h(znc.t0).n) {
            W2 = bm.W2(wi6.M0(2131753485, null));
        } else {
            boolean y = qi3.y(j);
            int i = znc.t0;
            if (y) {
                W2 = bm.W2(wi6.a0("BoostingGiftLinkForwardedTo", null, 2131753486, pk7.u1(i).M0(Long.valueOf(-j)).title));
            } else {
                W2 = bm.W2(wi6.a0("BoostingGiftLinkForwardedTo", null, 2131753486, moc.k(pk7.u1(i).Z1(Long.valueOf(j)), true)));
            }
        }
        bm.h3(new vn0(W2, (byte) 0), 450L);
    }

    public static void i(long j, ry0 ry0Var) {
        TLRPC.Chat M0 = pk7.u1(znc.t0).M0(Long.valueOf(-j));
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M02 = wi6.M0(2131753325, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        deVar.U = bm.W2(wi6.G(vo0.b(), "BoostingGetMoreBoostByGiftingCount", M0.title));
        alertDialog$Builder.g(wi6.M0(2131749399, "GiftPremium"), new ao0(ry0Var));
        alertDialog$Builder.j(wi6.M0(2131751997, "Close"), new ila((byte) 3));
        alertDialog$Builder.o();
    }

    public static void j(Context context, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null && !TextUtils.isEmpty(str)) {
            Toast.makeText(context, tL_error.text, 1).show();
        }
    }
}
