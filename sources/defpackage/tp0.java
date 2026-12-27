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
public abstract class tp0 {
    public static void a(df dfVar, boolean z) {
        x8b x8bVar = dfVar.f;
        if (x8bVar != null) {
            x8bVar.setTextSize(1, 20.0f);
        }
        t14 t14Var = dfVar.n;
        if (t14Var != null) {
            t14Var.setTextSize(1, 14.0f);
        }
        t14 t14Var2 = dfVar.n;
        if (t14Var2 != null) {
            t14Var2.setLineSpacing(an.M(2.5f), 1.0f);
        }
        if (!z) {
            ((ViewGroup.MarginLayoutParams) dfVar.x0.getLayoutParams()).topMargin = an.M(-14.0f);
        }
    }

    public static String b(vh7 vh7Var) {
        if (vh7Var == null) {
            return "";
        }
        String c1 = vh7Var.c1();
        if (c1 == null) {
            TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(-vh7.F1(vh7Var.k.peer_id)));
            if (O0 == null) {
                return "";
            }
            return O0.title;
        }
        return c1;
    }

    public static void c(TLRPC.TL_error tL_error, FrameLayout frameLayout, krd krdVar, Runnable runnable) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null) {
            if (str.contains("PREMIUM_SUB_ACTIVE_UNTIL_")) {
                String format = qo6.D0().n0().format(new Date(Long.parseLong(tL_error.text.replace("PREMIUM_SUB_ACTIVE_UNTIL_", "")) * 1000));
                SpannableStringBuilder S2 = an.S2(qo6.M0(2131749366, "GiftPremiumActivateErrorText"), ord.pj, 0, runnable, null);
                x51 x51Var = new x51(frameLayout, krdVar);
                String M0 = qo6.M0(2131749365, null);
                x51Var.I(2131623982, M0, an.L2(S2, an.X2("**" + format + "**"), "%1$s")).j();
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

    public static void d(boolean z, String str, TLRPC.TL_payments_giveawayInfo tL_payments_giveawayInfo, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, krd krdVar) {
        boolean z2;
        boolean z3;
        int i;
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        int i3 = tL_messageMediaGiveaway.quantity;
        String G = qo6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = qo6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = qo6.D0().o0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        String format3 = qo6.D0().t0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        String M0 = qo6.M0(2131753449, "BoostingGiveAwayAbout");
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            if (z) {
                str5 = "BoostingStarsGiveawayHowItWorksText";
            } else {
                str5 = "BoostingStarsGiveawayHowItWorksTextGroup";
            }
            str2 = format;
            i = 0;
            spannableStringBuilder.append((CharSequence) an.X2(qo6.K(str5, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            i = 0;
            str2 = format;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksText";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextGroup";
            }
            spannableStringBuilder.append((CharSequence) an.X2(qo6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str6 = tL_messageMediaGiveaway.prize_description;
        if (str6 != null && !str6.isEmpty()) {
            String str7 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[2];
            objArr[i] = str;
            objArr[1] = str7;
            spannableStringBuilder.append((CharSequence) an.X2(qo6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[i] = format2;
                objArr2[1] = format3;
                String G2 = qo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[i] = str2;
                objArr3[1] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) an.X2(qo6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveral1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[i] = str2;
                objArr4[1] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) an.X2(qo6.G(i3, "BoostingGiveawayHowItWorksSubTextDate", objArr4)));
            }
        } else if (z2) {
            int i4 = i;
            String G3 = qo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[i4]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[i4] = str2;
            objArr5[1] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) an.X2(qo6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveral1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[i] = str2;
            objArr6[1] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) an.X2(qo6.G(i3, "BoostingGiveawayHowItWorksSubText", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        if (tL_payments_giveawayInfo.participating) {
            if (z2) {
                spannableStringBuilder.append((CharSequence) an.X2(qo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayParticipantMultiPlural", str)));
            } else {
                qz6.u("BoostingGiveawayParticipant", null, 2131753356, new Object[]{str}, spannableStringBuilder);
            }
        } else {
            String str8 = tL_payments_giveawayInfo.disallowed_country;
            if (str8 != null && !str8.isEmpty()) {
                spannableStringBuilder.append((CharSequence) an.X2(qo6.M0(2131753357, "BoostingGiveawayNotEligibleCountry")));
            } else if (tL_payments_giveawayInfo.admin_disallowed_chat_id != 0) {
                TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(tL_payments_giveawayInfo.admin_disallowed_chat_id));
                if (O0 != null) {
                    str4 = O0.title;
                } else {
                    str4 = "";
                }
                if (z) {
                    i2 = 2131753359;
                } else {
                    i2 = 2131753358;
                }
                qz6.u(null, null, i2, new Object[]{str4}, spannableStringBuilder);
            } else if (tL_payments_giveawayInfo.joined_too_early_date != 0) {
                qz6.u("BoostingGiveawayNotEligible", null, 2131753360, new Object[]{qo6.D0().t0().format(new Date(tL_payments_giveawayInfo.joined_too_early_date * 1000))}, spannableStringBuilder);
            } else if (z2) {
                spannableStringBuilder.append((CharSequence) an.X2(qo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayTakePartMultiPlural", str, str2)));
            } else {
                qz6.u("BoostingGiveawayTakePart", null, 2131753321, new Object[]{str, str2}, spannableStringBuilder);
            }
        }
        dfVar.X = spannableStringBuilder;
        alertDialog$Builder.j(qo6.M0(2131747396, "OK"), new oga((byte) 8));
        a(alertDialog$Builder.o(), false);
    }

    public static void e(boolean z, String str, TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, krd krdVar) {
        boolean z2;
        boolean z3;
        String str2;
        int i;
        int i2;
        String str3;
        String M0;
        String str4;
        if (tL_messageMediaGiveaway.until_date == 0) {
            tL_messageMediaGiveaway.until_date = tL_payments_giveawayInfoResults.finish_date;
        }
        int i3 = tL_messageMediaGiveaway.quantity;
        String G = qo6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = qo6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = qo6.D0().o0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        String format3 = qo6.D0().t0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        String M02 = qo6.M0(2131753433, "BoostingGiveawayEnd");
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M02;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            if (z) {
                str4 = "BoostingStarsGiveawayHowItWorksTextEnd";
            } else {
                str4 = "BoostingStarsGiveawayHowItWorksTextEndGroup";
            }
            str2 = format;
            i2 = 2;
            i = 1;
            spannableStringBuilder.append((CharSequence) an.X2(qo6.K(str4, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            str2 = format;
            i = 1;
            i2 = 2;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksTextEnd";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextEndGroup";
            }
            spannableStringBuilder.append((CharSequence) an.X2(qo6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str5 = tL_messageMediaGiveaway.prize_description;
        if (str5 != null && !str5.isEmpty()) {
            String str6 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[i2];
            objArr[0] = str;
            objArr[i] = str6;
            spannableStringBuilder.append((CharSequence) an.X2(qo6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[0] = format2;
                objArr2[i] = format3;
                String G2 = qo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[0] = str2;
                objArr3[i] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) an.X2(qo6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveralEnd1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[0] = str2;
                objArr4[i] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) an.X2(qo6.G(i3, "BoostingGiveawayHowItWorksSubTextDateEnd", objArr4)));
            }
        } else if (z2) {
            String G3 = qo6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[0]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[0] = str2;
            objArr5[i] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) an.X2(qo6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveralEnd1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[0] = str2;
            objArr6[i] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) an.X2(qo6.G(i3, "BoostingGiveawayHowItWorksSubTextEnd", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) " ");
        int i4 = tL_payments_giveawayInfoResults.activated_count;
        if (i4 > 0) {
            spannableStringBuilder.append((CharSequence) an.X2(qo6.G(i4, "BoostingGiveawayUsedLinksPlural", new Object[0])));
        }
        if (tL_payments_giveawayInfoResults.refunded) {
            String M03 = qo6.M0(2131753438, "BoostingGiveawayCanceledByPayment");
            TextView textView = new TextView(activity);
            textView.setTextSize(i, 14.0f);
            textView.setTypeface(an.o());
            textView.setGravity(17);
            textView.setText(M03);
            int i5 = ord.j7;
            qsd.X(textView, i5, krdVar);
            ShapeDrawable a0 = ord.a0(an.M(10.0f), an.M(10.0f), ord.q1(0.1f, ord.u0(i5, krdVar)));
            msd K = qsd.K(0.1f, i5);
            textView.setBackground(a0);
            qsd.j(textView, a0, K, null, krdVar);
            textView.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
            dfVar.c = textView;
            dfVar.X = spannableStringBuilder;
            alertDialog$Builder.j(qo6.M0(2131751964, "Close"), new oga((byte) 8));
            a(alertDialog$Builder.o(), true);
            return;
        }
        dfVar.X = spannableStringBuilder;
        if (tL_payments_giveawayInfoResults.winner) {
            M0 = qo6.M0(2131753312, null);
            if ((tL_payments_giveawayInfoResults.flags & 16) == 0) {
                alertDialog$Builder.j(qo6.M0(2131753314, "BoostingGiveawayViewPrize"), new tg0(tL_payments_giveawayInfoResults, (byte) 9));
            }
            alertDialog$Builder.g(qo6.M0(2131751964, "Close"), new oga((byte) 8));
        } else {
            M0 = qo6.M0(2131753313, "BoostingGiveawayYouNotWon");
            alertDialog$Builder.j(qo6.M0(2131751964, "Close"), new oga((byte) 8));
        }
        t14 t14Var = new t14(activity);
        e38.i(t14Var);
        qsd.X(t14Var, ord.d5, krdVar);
        t14Var.setTextSize(1, 14.0f);
        t14Var.setGravity(17);
        t14Var.setText(M0);
        int M = an.M(8.0f);
        int M2 = an.M(8.0f);
        int i6 = ord.hi;
        ShapeDrawable a02 = ord.a0(M, M2, ord.u0(i6, krdVar));
        msd M3 = qsd.M(i6);
        t14Var.setBackground(a02);
        qsd.j(t14Var, a02, M3, null, krdVar);
        t14Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(9.0f));
        dfVar.d = t14Var;
        a(alertDialog$Builder.o(), false);
    }

    public static void f(e eVar, TLRPC.Chat chat, boolean z) {
        if (eVar == null) {
            return;
        }
        an.i3(new fi(x51.b0(eVar), z, chat, eVar.getResourceProvider()), 300L);
    }

    public static void g(int i) {
        String str;
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (i < 60) {
            str = qo6.G(i, "Seconds", new Object[0]);
        } else if (i < 3600) {
            str = qo6.G(i / 60, "Minutes", new Object[0]);
        } else {
            int i2 = (i / 60) / 60;
            if (i2 > 2) {
                str = qo6.G(i2, "Hours", new Object[0]);
            } else {
                str = qo6.G(i2, "Hours", new Object[0]) + " " + qo6.G(i % 60, "Minutes", new Object[0]);
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M0 = qo6.M0(2131752508, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(qo6.a0("CantBoostTooOftenDescription", null, 2131752507, str));
        alertDialog$Builder.j(qo6.M0(2131747396, null), new lo0((byte) 4));
        alertDialog$Builder.o();
    }

    public static void h(long j) {
        SpannableStringBuilder X2;
        if (j == mfe.h(mfe.w0).n) {
            X2 = an.X2(qo6.M0(2131753453, null));
        } else {
            boolean y = dm3.y(j);
            int i = mfe.w0;
            if (y) {
                X2 = an.X2(qo6.a0("BoostingGiftLinkForwardedTo", null, 2131753454, kq7.w1(i).O0(Long.valueOf(-j)).title));
            } else {
                X2 = an.X2(qo6.a0("BoostingGiftLinkForwardedTo", null, 2131753454, zfe.k(kq7.w1(i).b2(Long.valueOf(j)), true)));
            }
        }
        an.i3(new kp0(X2, (byte) 0), 450L);
    }

    public static void i(long j, d01 d01Var) {
        TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(-j));
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
        String M0 = qo6.M0(2131753293, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(qo6.G(jq0.b(), "BoostingGetMoreBoostByGiftingCount", O0.title));
        alertDialog$Builder.g(qo6.M0(2131749369, "GiftPremium"), new op0(d01Var));
        alertDialog$Builder.j(qo6.M0(2131751964, "Close"), new oga((byte) 8));
        alertDialog$Builder.o();
    }

    public static void j(Context context, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null && !TextUtils.isEmpty(str)) {
            Toast.makeText(context, tL_error.text, 1).show();
        }
    }
}
