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
public abstract class go0 {
    public static void a(de deVar, boolean z) {
        dya dyaVar = deVar.f;
        if (dyaVar != null) {
            dyaVar.setTextSize(1, 20.0f);
        }
        hx3 hx3Var = deVar.n;
        if (hx3Var != null) {
            hx3Var.setTextSize(1, 14.0f);
        }
        hx3 hx3Var2 = deVar.n;
        if (hx3Var2 != null) {
            hx3Var2.setLineSpacing(bm.M(2.5f), 1.0f);
        }
        if (!z) {
            ((ViewGroup.MarginLayoutParams) deVar.u0.getLayoutParams()).topMargin = bm.M(-14.0f);
        }
    }

    public static String b(pa7 pa7Var) {
        if (pa7Var == null) {
            return "";
        }
        String Z0 = pa7Var.Z0();
        if (Z0 == null) {
            TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(-pa7.C1(pa7Var.k.peer_id)));
            if (M0 == null) {
                return "";
            }
            return M0.title;
        }
        return Z0;
    }

    public static void c(TLRPC.TL_error tL_error, FrameLayout frameLayout, iwb iwbVar, Runnable runnable) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null) {
            if (str.contains("PREMIUM_SUB_ACTIVE_UNTIL_")) {
                String format = kh6.D0().n0().format(new Date(Long.parseLong(tL_error.text.replace("PREMIUM_SUB_ACTIVE_UNTIL_", "")) * 1000));
                SpannableStringBuilder Q2 = bm.Q2(kh6.M0(2131749450, "GiftPremiumActivateErrorText"), nwb.vj, 0, runnable, null);
                m41 m41Var = new m41(frameLayout, iwbVar);
                String M0 = kh6.M0(2131749449, null);
                m41Var.I(2131623982, M0, bm.J2(Q2, bm.V2("**" + format + "**"), "%1$s")).j();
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

    public static void d(boolean z, String str, TLRPC.TL_payments_giveawayInfo tL_payments_giveawayInfo, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, iwb iwbVar) {
        Object[] objArr;
        Object[] objArr2;
        int i;
        String str2;
        String str3;
        ?? r12;
        String str4;
        int i2;
        String str5;
        int i3 = tL_messageMediaGiveaway.quantity;
        String G = kh6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = kh6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = kh6.D0().o0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        String format3 = kh6.D0().t0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        if (tL_messageMediaGiveaway.channels.size() > 1) {
            objArr = 1;
        } else {
            objArr = null;
        }
        if ((tL_messageMediaGiveaway.flags & 32) != 0) {
            objArr2 = 1;
        } else {
            objArr2 = null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, activity);
        String M0 = kh6.M0(2131753480, "BoostingGiveAwayAbout");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (objArr2 != null) {
            if (z) {
                str5 = "BoostingStarsGiveawayHowItWorksText";
            } else {
                str5 = "BoostingStarsGiveawayHowItWorksTextGroup";
            }
            str2 = format;
            i = 0;
            spannableStringBuilder.append((CharSequence) bm.V2(kh6.K(str5, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            i = 0;
            str2 = format;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksText";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextGroup";
            }
            spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str6 = tL_messageMediaGiveaway.prize_description;
        if (str6 != null && !str6.isEmpty()) {
            String str7 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr3 = new Object[2];
            objArr3[i] = str;
            objArr3[1] = str7;
            spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr3)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (objArr != null) {
                Object[] objArr4 = new Object[2];
                objArr4[i] = format2;
                objArr4[1] = format3;
                String G2 = kh6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr4);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr5 = new Object[4];
                objArr5[i] = str2;
                objArr5[1] = valueOf;
                objArr5[2] = str;
                objArr5[3] = G2;
                spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveral1", objArr5)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr6 = new Object[5];
                objArr6[i] = str2;
                objArr6[1] = valueOf2;
                objArr6[2] = str;
                objArr6[3] = format2;
                objArr6[4] = format3;
                spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(i3, "BoostingGiveawayHowItWorksSubTextDate", objArr6)));
            }
        } else if (objArr != null) {
            int i4 = i;
            String G3 = kh6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[i4]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr7 = new Object[4];
            objArr7[i4] = str2;
            objArr7[1] = valueOf3;
            objArr7[2] = str;
            objArr7[3] = G3;
            spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveral1", objArr7)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr8 = new Object[3];
            objArr8[i] = str2;
            objArr8[1] = valueOf4;
            objArr8[2] = str;
            spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(i3, "BoostingGiveawayHowItWorksSubText", objArr8)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        if (tL_payments_giveawayInfo.participating) {
            if (objArr != null) {
                r12 = 0;
                spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayParticipantMultiPlural", str)));
            } else {
                j07.s("BoostingGiveawayParticipant", null, 2131753387, new Object[]{str}, spannableStringBuilder);
                r12 = 0;
            }
        } else {
            String str8 = tL_payments_giveawayInfo.disallowed_country;
            if (str8 != null && !str8.isEmpty()) {
                spannableStringBuilder.append((CharSequence) bm.V2(kh6.M0(2131753388, "BoostingGiveawayNotEligibleCountry")));
            } else if (tL_payments_giveawayInfo.admin_disallowed_chat_id != 0) {
                TLRPC.Chat M02 = xi7.s1(njc.t0).M0(Long.valueOf(tL_payments_giveawayInfo.admin_disallowed_chat_id));
                if (M02 != null) {
                    str4 = M02.title;
                } else {
                    str4 = "";
                }
                if (z) {
                    i2 = 2131753390;
                } else {
                    i2 = 2131753389;
                }
                j07.s(null, null, i2, new Object[]{str4}, spannableStringBuilder);
            } else if (tL_payments_giveawayInfo.joined_too_early_date != 0) {
                r12 = 0;
                j07.s("BoostingGiveawayNotEligible", null, 2131753391, new Object[]{kh6.D0().t0().format(new Date(tL_payments_giveawayInfo.joined_too_early_date * 1000))}, spannableStringBuilder);
            } else {
                r12 = 0;
                r12 = 0;
                if (objArr != null) {
                    spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayTakePartMultiPlural", str, str2)));
                } else {
                    j07.s("BoostingGiveawayTakePart", null, 2131753352, new Object[]{str, str2}, spannableStringBuilder);
                }
            }
            r12 = 0;
        }
        deVar.U = spannableStringBuilder;
        alertDialog$Builder.j(kh6.M0(2131747497, "OK"), new zma((byte) r12));
        a(alertDialog$Builder.o(), r12);
    }

    public static void e(boolean z, String str, TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, iwb iwbVar) {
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
        String G = kh6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = kh6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = kh6.D0().o0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        String format3 = kh6.D0().t0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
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
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, activity);
        String M02 = kh6.M0(2131753464, "BoostingGiveawayEnd");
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
            i2 = 2;
            i = 1;
            spannableStringBuilder.append((CharSequence) bm.V2(kh6.K(str4, (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            str2 = format;
            i = 1;
            i2 = 2;
            if (z) {
                str3 = "BoostingGiveawayHowItWorksTextEnd";
            } else {
                str3 = "BoostingGiveawayHowItWorksTextEndGroup";
            }
            spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(i3, str3, str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str5 = tL_messageMediaGiveaway.prize_description;
        if (str5 != null && !str5.isEmpty()) {
            String str6 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[i2];
            objArr[0] = str;
            objArr[i] = str6;
            spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                Object[] objArr2 = new Object[2];
                objArr2[0] = format2;
                objArr2[i] = format3;
                String G2 = kh6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[0] = str2;
                objArr3[i] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveralEnd1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[0] = str2;
                objArr4[i] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(i3, "BoostingGiveawayHowItWorksSubTextDateEnd", objArr4)));
            }
        } else if (z2) {
            String G3 = kh6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[0]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[0] = str2;
            objArr5[i] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveralEnd1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[0] = str2;
            objArr6[i] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(i3, "BoostingGiveawayHowItWorksSubTextEnd", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) " ");
        int i4 = tL_payments_giveawayInfoResults.activated_count;
        if (i4 > 0) {
            spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(i4, "BoostingGiveawayUsedLinksPlural", new Object[0])));
        }
        if (tL_payments_giveawayInfoResults.refunded) {
            String M03 = kh6.M0(2131753469, "BoostingGiveawayCanceledByPayment");
            TextView textView = new TextView(activity);
            textView.setTextSize(i, 14.0f);
            textView.setTypeface(bm.o());
            textView.setGravity(17);
            textView.setText(M03);
            int i5 = nwb.p7;
            lxb.X(textView, i5, iwbVar);
            ShapeDrawable c0 = nwb.c0(bm.M(10.0f), bm.M(10.0f), nwb.r1(0.1f, nwb.w0(i5, iwbVar)));
            hxb K = lxb.K(0.1f, i5);
            textView.setBackground(c0);
            lxb.j(textView, c0, K, null, iwbVar);
            textView.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
            deVar.c = textView;
            deVar.U = spannableStringBuilder;
            alertDialog$Builder.j(kh6.M0(2131751999, "Close"), new zma((byte) 0));
            a(alertDialog$Builder.o(), true);
            return;
        }
        deVar.U = spannableStringBuilder;
        if (tL_payments_giveawayInfoResults.winner) {
            M0 = kh6.M0(2131753343, null);
            if ((tL_payments_giveawayInfoResults.flags & 16) == 0) {
                alertDialog$Builder.j(kh6.M0(2131753345, "BoostingGiveawayViewPrize"), new lh0(tL_payments_giveawayInfoResults, (byte) 7));
            }
            alertDialog$Builder.g(kh6.M0(2131751999, "Close"), new zma((byte) 0));
        } else {
            M0 = kh6.M0(2131753344, "BoostingGiveawayYouNotWon");
            alertDialog$Builder.j(kh6.M0(2131751999, "Close"), new zma((byte) 0));
        }
        hx3 hx3Var = new hx3(activity);
        dv7.i(hx3Var);
        lxb.X(hx3Var, nwb.j5, iwbVar);
        hx3Var.setTextSize(1, 14.0f);
        hx3Var.setGravity(17);
        hx3Var.setText(M0);
        int M = bm.M(8.0f);
        int M2 = bm.M(8.0f);
        int i6 = nwb.ni;
        ShapeDrawable c02 = nwb.c0(M, M2, nwb.w0(i6, iwbVar));
        hxb M3 = lxb.M(i6);
        hx3Var.setBackground(c02);
        lxb.j(hx3Var, c02, M3, null, iwbVar);
        hx3Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(9.0f));
        deVar.d = hx3Var;
        a(alertDialog$Builder.o(), false);
    }

    public static void f(e eVar, TLRPC.Chat chat, boolean z) {
        if (eVar == null) {
            return;
        }
        bm.g3(new fh(m41.b0(eVar), z, chat, eVar.getResourceProvider()), 300L);
    }

    public static void g(int i) {
        String str;
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (i < 60) {
            str = kh6.G(i, "Seconds", new Object[0]);
        } else if (i < 3600) {
            str = kh6.G(i / 60, "Minutes", new Object[0]);
        } else {
            int i2 = (i / 60) / 60;
            if (i2 > 2) {
                str = kh6.G(i2, "Hours", new Object[0]);
            } else {
                str = kh6.G(i2, "Hours", new Object[0]) + " " + kh6.G(i % 60, "Minutes", new Object[0]);
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
        String M0 = kh6.M0(2131752539, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(kh6.a0("CantBoostTooOftenDescription", null, 2131752538, str));
        alertDialog$Builder.j(kh6.M0(2131747497, null), new zn0((byte) 2));
        alertDialog$Builder.o();
    }

    public static void h(long j) {
        SpannableStringBuilder V2;
        if (j == njc.h(njc.t0).n) {
            V2 = bm.V2(kh6.M0(2131753484, null));
        } else {
            boolean y = gi3.y(j);
            int i = njc.t0;
            if (y) {
                V2 = bm.V2(kh6.a0("BoostingGiftLinkForwardedTo", null, 2131753485, xi7.s1(i).M0(Long.valueOf(-j)).title));
            } else {
                V2 = bm.V2(kh6.a0("BoostingGiftLinkForwardedTo", null, 2131753485, bkc.k(xi7.s1(i).X1(Long.valueOf(j)), true)));
            }
        }
        bm.g3(new wn0(V2, (byte) 0), 450L);
    }

    public static void i(long j, vy0 vy0Var) {
        TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(-j));
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
        String M02 = kh6.M0(2131753324, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        deVar.U = bm.V2(kh6.G(wo0.b(), "BoostingGetMoreBoostByGiftingCount", M0.title));
        alertDialog$Builder.g(kh6.M0(2131749453, "GiftPremium"), new bo0(vy0Var));
        alertDialog$Builder.j(kh6.M0(2131751999, "Close"), new zma((byte) 0));
        alertDialog$Builder.o();
    }

    public static void j(Context context, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error != null && (str = tL_error.text) != null && !TextUtils.isEmpty(str)) {
            Toast.makeText(context, tL_error.text, 1).show();
        }
    }
}
