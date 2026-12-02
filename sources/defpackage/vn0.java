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
public abstract class vn0 {
    public static void a(pd pdVar, boolean z) {
        lva lvaVar = pdVar.f;
        if (lvaVar != null) {
            lvaVar.setTextSize(1, 20.0f);
        }
        xw3 xw3Var = pdVar.n;
        if (xw3Var != null) {
            xw3Var.setTextSize(1, 14.0f);
        }
        xw3 xw3Var2 = pdVar.n;
        if (xw3Var2 != null) {
            xw3Var2.setLineSpacing(ol.M(2.5f), 1.0f);
        }
        if (!z) {
            ((ViewGroup.MarginLayoutParams) pdVar.u0.getLayoutParams()).topMargin = ol.M(-14.0f);
        }
    }

    public static String b(t87 t87Var) {
        if (t87Var == null) {
            return "";
        }
        String Y0 = t87Var.Y0();
        if (Y0 == null) {
            TLRPC.Chat M0 = zg7.s1(ygc.t0).M0(Long.valueOf(-t87.B1(t87Var.k.peer_id)));
            if (M0 == null) {
                return "";
            }
            return M0.title;
        }
        return Y0;
    }

    public static void c(TLRPC.TL_error tL_error, FrameLayout frameLayout, stb stbVar, Runnable runnable) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null) {
            if (str.contains("PREMIUM_SUB_ACTIVE_UNTIL_")) {
                String format = pf6.D0().n0().format(new Date(Long.parseLong(tL_error.text.replace("PREMIUM_SUB_ACTIVE_UNTIL_", "")) * 1000));
                SpannableStringBuilder O2 = ol.O2(pf6.M0(2131749458, "GiftPremiumActivateErrorText"), xtb.xj, 0, runnable, null);
                b41 b41Var = new b41(frameLayout, stbVar);
                String M0 = pf6.M0(2131749457, null);
                b41Var.I(2131623982, M0, ol.H2(O2, ol.T2("**" + format + "**"), "%1$s")).j();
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

    public static void d(boolean z, String str, TLRPC.TL_payments_giveawayInfo tL_payments_giveawayInfo, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, stb stbVar) {
        boolean z2;
        boolean z3;
        int i;
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        int i3 = tL_messageMediaGiveaway.quantity;
        String G = pf6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = pf6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = pf6.D0().o0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        String format3 = pf6.D0().t0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        String M0 = pf6.M0(2131753479, "BoostingGiveAwayAbout");
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            if (z) {
                str5 = "BoostingStarsGiveawayHowItWorksText";
            } else {
                str5 = "BoostingStarsGiveawayHowItWorksTextGroup";
            }
            str2 = format;
            i = 0;
            spannableStringBuilder.append((CharSequence) ol.T2(pf6.K(str5, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            i = 0;
            str2 = format;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksText";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextGroup";
            }
            spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str6 = tL_messageMediaGiveaway.prize_description;
        if (str6 != null && !str6.isEmpty()) {
            String str7 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[2];
            objArr[i] = str;
            objArr[1] = str7;
            spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[i] = format2;
                objArr2[1] = format3;
                String G2 = pf6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[i] = str2;
                objArr3[1] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveral1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[i] = str2;
                objArr4[1] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(i3, "BoostingGiveawayHowItWorksSubTextDate", objArr4)));
            }
        } else if (z2) {
            int i4 = i;
            String G3 = pf6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[i4]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[i4] = str2;
            objArr5[1] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveral1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[i] = str2;
            objArr6[1] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(i3, "BoostingGiveawayHowItWorksSubText", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        if (tL_payments_giveawayInfo.participating) {
            if (z2) {
                spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayParticipantMultiPlural", str)));
            } else {
                ny6.s("BoostingGiveawayParticipant", null, 2131753386, new Object[]{str}, spannableStringBuilder);
            }
        } else {
            String str8 = tL_payments_giveawayInfo.disallowed_country;
            if (str8 != null && !str8.isEmpty()) {
                spannableStringBuilder.append((CharSequence) ol.T2(pf6.M0(2131753387, "BoostingGiveawayNotEligibleCountry")));
            } else if (tL_payments_giveawayInfo.admin_disallowed_chat_id != 0) {
                TLRPC.Chat M02 = zg7.s1(ygc.t0).M0(Long.valueOf(tL_payments_giveawayInfo.admin_disallowed_chat_id));
                if (M02 != null) {
                    str4 = M02.title;
                } else {
                    str4 = "";
                }
                if (z) {
                    i2 = 2131753389;
                } else {
                    i2 = 2131753388;
                }
                ny6.s(null, null, i2, new Object[]{str4}, spannableStringBuilder);
            } else if (tL_payments_giveawayInfo.joined_too_early_date != 0) {
                ny6.s("BoostingGiveawayNotEligible", null, 2131753390, new Object[]{pf6.D0().t0().format(new Date(tL_payments_giveawayInfo.joined_too_early_date * 1000))}, spannableStringBuilder);
            } else if (z2) {
                spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayTakePartMultiPlural", str, str2)));
            } else {
                ny6.s("BoostingGiveawayTakePart", null, 2131753351, new Object[]{str, str2}, spannableStringBuilder);
            }
        }
        pdVar.U = spannableStringBuilder;
        alertDialog$Builder.j(pf6.M0(2131747545, "OK"), new dx9((byte) 26));
        a(alertDialog$Builder.o(), false);
    }

    public static void e(boolean z, String str, TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, stb stbVar) {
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
        String G = pf6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = pf6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = pf6.D0().o0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        String format3 = pf6.D0().t0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        String M02 = pf6.M0(2131753463, "BoostingGiveawayEnd");
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M02;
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
            spannableStringBuilder.append((CharSequence) ol.T2(pf6.K(str4, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            str2 = format;
            i = 1;
            i2 = 2;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksTextEnd";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextEndGroup";
            }
            spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str5 = tL_messageMediaGiveaway.prize_description;
        if (str5 != null && !str5.isEmpty()) {
            String str6 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[i2];
            objArr[0] = str;
            objArr[i] = str6;
            spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[0] = format2;
                objArr2[i] = format3;
                String G2 = pf6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[0] = str2;
                objArr3[i] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveralEnd1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[0] = str2;
                objArr4[i] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(i3, "BoostingGiveawayHowItWorksSubTextDateEnd", objArr4)));
            }
        } else if (z2) {
            String G3 = pf6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[0]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[0] = str2;
            objArr5[i] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveralEnd1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[0] = str2;
            objArr6[i] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(i3, "BoostingGiveawayHowItWorksSubTextEnd", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) " ");
        int i4 = tL_payments_giveawayInfoResults.activated_count;
        if (i4 > 0) {
            spannableStringBuilder.append((CharSequence) ol.T2(pf6.G(i4, "BoostingGiveawayUsedLinksPlural", new Object[0])));
        }
        if (tL_payments_giveawayInfoResults.refunded) {
            String M03 = pf6.M0(2131753468, "BoostingGiveawayCanceledByPayment");
            TextView textView = new TextView(activity);
            textView.setTextSize(i, 14.0f);
            textView.setTypeface(ol.o());
            textView.setGravity(17);
            textView.setText(M03);
            int i5 = xtb.p7;
            vub.X(textView, i5, stbVar);
            ShapeDrawable c0 = xtb.c0(ol.M(10.0f), ol.M(10.0f), xtb.p1(0.1f, xtb.v0(i5, stbVar)));
            rub K = vub.K(0.1f, i5);
            textView.setBackground(c0);
            vub.j(textView, c0, K, null, stbVar);
            textView.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
            pdVar.c = textView;
            pdVar.U = spannableStringBuilder;
            alertDialog$Builder.j(pf6.M0(2131751998, "Close"), new dx9((byte) 26));
            a(alertDialog$Builder.o(), true);
            return;
        }
        pdVar.U = spannableStringBuilder;
        if (tL_payments_giveawayInfoResults.winner) {
            M0 = pf6.M0(2131753342, null);
            if ((tL_payments_giveawayInfoResults.flags & 16) == 0) {
                alertDialog$Builder.j(pf6.M0(2131753344, "BoostingGiveawayViewPrize"), new ah0(tL_payments_giveawayInfoResults, (byte) 7));
            }
            alertDialog$Builder.g(pf6.M0(2131751998, "Close"), new dx9((byte) 26));
        } else {
            M0 = pf6.M0(2131753343, "BoostingGiveawayYouNotWon");
            alertDialog$Builder.j(pf6.M0(2131751998, "Close"), new dx9((byte) 26));
        }
        xw3 xw3Var = new xw3(activity);
        es7.i(xw3Var);
        vub.X(xw3Var, xtb.j5, stbVar);
        xw3Var.setTextSize(1, 14.0f);
        xw3Var.setGravity(17);
        xw3Var.setText(M0);
        int M = ol.M(8.0f);
        int M2 = ol.M(8.0f);
        int i6 = xtb.pi;
        ShapeDrawable c02 = xtb.c0(M, M2, xtb.v0(i6, stbVar));
        rub M3 = vub.M(i6);
        xw3Var.setBackground(c02);
        vub.j(xw3Var, c02, M3, null, stbVar);
        xw3Var.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(9.0f));
        pdVar.d = xw3Var;
        a(alertDialog$Builder.o(), false);
    }

    public static void f(e eVar, TLRPC.Chat chat, boolean z) {
        if (eVar == null) {
            return;
        }
        ol.e3(new sg(b41.b0(eVar), z, chat, eVar.getResourceProvider()), 300L);
    }

    public static void g(int i) {
        String str;
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (i < 60) {
            str = pf6.G(i, "Seconds", new Object[0]);
        } else if (i < 3600) {
            str = pf6.G(i / 60, "Minutes", new Object[0]);
        } else {
            int i2 = (i / 60) / 60;
            if (i2 > 2) {
                str = pf6.G(i2, "Hours", new Object[0]);
            } else {
                str = pf6.G(i2, "Hours", new Object[0]) + " " + pf6.G(i % 60, "Minutes", new Object[0]);
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
        String M0 = pf6.M0(2131752538, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = ol.T2(pf6.a0("CantBoostTooOftenDescription", null, 2131752537, str));
        alertDialog$Builder.j(pf6.M0(2131747545, null), new on0((byte) 2));
        alertDialog$Builder.o();
    }

    public static void h(long j) {
        SpannableStringBuilder T2;
        if (j == ygc.h(ygc.t0).n) {
            T2 = ol.T2(pf6.M0(2131753483, null));
        } else {
            boolean y = uh3.y(j);
            int i = ygc.t0;
            if (y) {
                T2 = ol.T2(pf6.a0("BoostingGiftLinkForwardedTo", null, 2131753484, zg7.s1(i).M0(Long.valueOf(-j)).title));
            } else {
                T2 = ol.T2(pf6.a0("BoostingGiftLinkForwardedTo", null, 2131753484, mhc.k(zg7.s1(i).X1(Long.valueOf(j)), true)));
            }
        }
        ol.e3(new ln0(T2, (byte) 0), 450L);
    }

    public static void i(long j, ky0 ky0Var) {
        TLRPC.Chat M0 = zg7.s1(ygc.t0).M0(Long.valueOf(-j));
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
        String M02 = pf6.M0(2131753323, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M02;
        pdVar.U = ol.T2(pf6.G(lo0.b(), "BoostingGetMoreBoostByGiftingCount", M0.title));
        alertDialog$Builder.g(pf6.M0(2131749461, "GiftPremium"), new qn0(ky0Var));
        alertDialog$Builder.j(pf6.M0(2131751998, "Close"), new dx9((byte) 26));
        alertDialog$Builder.o();
    }

    public static void j(Context context, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null && !TextUtils.isEmpty(str)) {
            Toast.makeText(context, tL_error.text, 1).show();
        }
    }
}
