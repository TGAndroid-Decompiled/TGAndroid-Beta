package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class t7b extends p65 implements nu7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public rw4 T;
    public s7b U;
    public vsa V;
    public ly8 W;
    public View X;
    public on0 Y;
    public on0 Z;
    public on0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public ly8 h0;
    public an4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public io l0;
    public TextView m0;
    public l61 n0;
    public u76 o0;
    public l61 p0;
    public xwb q0;
    public l61 r0;
    public l61 s0;
    public boolean t0;
    public boolean u0;
    public yb v0;
    public int b0 = -1;
    public final jia g0 = new jia(this, (byte) 24);

    public t7b() {
        this.N = true;
    }

    public static void D0(qrb qrbVar, int i, TL_stars.StarGift starGift, ewb ewbVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((nrb) qrbVar.g(jh6.M0(2131750255, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        sg6 sg6Var = new sg6(textView, am.M(90.0f), 0, ewbVar);
        sg6Var.a(jwb.r1(0.21f, textView.getPaint().getColor()), jwb.r1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(sg6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final o5b v = o5b.v(i, false);
            final long j = starGift.id;
            final ox9 ox9Var = new ox9(textView, (byte) 12);
            final boolean[] zArr = {false};
            final nu7[] nu7VarArr = {new nu7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    o5b o5bVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = ru7.I3) && (G = (o5bVar = o5b.this).G(j)) != null) {
                        zArr2[0] = true;
                        ru7.f(o5bVar.a).n(nu7VarArr[0], i4);
                        ox9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            ru7 f = ru7.f(i2);
            nu7 nu7Var = nu7VarArr[0];
            int i3 = ru7.I3;
            f.a(nu7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                ru7.f(i2).n(nu7VarArr[0], i3);
                ox9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = jh6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = jh6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(jh6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = jh6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = jh6.K("Gift2Availability4Value", i4, ',', jh6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void E0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new w6b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder H0(TL_stars.StarsAmount starsAmount) {
        return I0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder I0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (x0 == null) {
            x0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str = "";
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            long j = starsAmount.amount;
            if (j % 1000000000 != 0) {
                String format = x0.format(j / 1.0E9d);
                spannableStringBuilder.append((CharSequence) format);
                int indexOf = format.indexOf(".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(f), indexOf, spannableStringBuilder.length(), 33);
                    return spannableStringBuilder;
                }
            } else {
                if (starsAmount.negative()) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) str.concat(jh6.E(Math.abs(starsAmount.amount / 1000000000), c)));
                return spannableStringBuilder;
            }
        } else {
            long j2 = starsAmount.amount;
            int i2 = starsAmount.nanos;
            boolean z = false;
            if (i2 < 0 && j2 > 0) {
                i = -1;
                d = 1.0E9d;
            } else if (i2 > 0 && j2 < 0) {
                d = 1.0E9d;
                i = 1;
            } else {
                d = 1.0E9d;
                i = 0;
            }
            long j3 = i + j2;
            int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i3 != 0 ? i3 < 0 : i2 < 0) {
                z = true;
            }
            if (i2 != 0) {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) str.concat(jh6.E(Math.abs(j3), c)));
                DecimalFormat decimalFormat = x0;
                int i4 = starsAmount.nanos;
                double d2 = i4;
                if (i4 < 0) {
                    d2 += d;
                }
                String format2 = decimalFormat.format(d2 / d);
                int indexOf2 = format2.indexOf(".");
                if (indexOf2 >= 0) {
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) format2.substring(indexOf2));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(f), length + 1, spannableStringBuilder.length(), 33);
                }
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) str.concat(jh6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder J0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        boolean z;
        if (x0 == null) {
            x0 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            String format = x0.format(starsAmount.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(f), indexOf, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        } else {
            long j = starsAmount.amount;
            int i2 = starsAmount.nanos;
            if (i2 < 0 && j > 0) {
                i = -1;
                d = 1.0E9d;
            } else if (i2 > 0 && j < 0) {
                d = 1.0E9d;
                i = 1;
            } else {
                d = 1.0E9d;
                i = 0;
            }
            long j2 = i + j;
            int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i3 != 0 ? i3 < 0 : i2 < 0) {
                z = true;
            } else {
                z = false;
            }
            String str = "";
            if (Math.abs(j2) <= 1000 && starsAmount.nanos != 0) {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) str.concat(jh6.E(Math.abs(j2), c)));
                DecimalFormat decimalFormat = x0;
                int i4 = starsAmount.nanos;
                double d2 = i4;
                if (i4 < 0) {
                    d2 += d;
                }
                String format2 = decimalFormat.format(d2 / d);
                int indexOf2 = format2.indexOf(".");
                if (indexOf2 >= 0) {
                    int length = spannableStringBuilder.length();
                    String substring = format2.substring(indexOf2);
                    if (substring.length() > 1) {
                        spannableStringBuilder.append((CharSequence) substring.substring(0, Math.min(substring.length(), 3)));
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(f), length + 1, spannableStringBuilder.length(), 33);
                    }
                }
            } else if (starsAmount.amount <= 1000) {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) str.concat(jh6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + am.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder K0(TL_stars.StarsAmount starsAmount) {
        double d;
        int i;
        String str;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            DecimalFormat decimalFormat = x0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                x0 = decimalFormat;
            }
            String format = decimalFormat.format(starsAmount.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.777f), indexOf, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = starsAmount.amount;
        int i2 = starsAmount.nanos;
        boolean z = false;
        if (i2 < 0 && j > 0) {
            i = -1;
            d = 1.0E9d;
        } else if (i2 > 0 && j < 0) {
            d = 1.0E9d;
            i = 1;
        } else {
            d = 1.0E9d;
            i = 0;
        }
        long j2 = i + j;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0 ? i3 < 0 : i2 < 0) {
            z = true;
        }
        if (i2 != 0) {
            if (z) {
                str = "-";
            } else {
                str = "";
            }
            spannableStringBuilder.append((CharSequence) str.concat(jh6.E(Math.abs(j2), ',')));
            DecimalFormat decimalFormat2 = x0;
            if (decimalFormat2 == null) {
                decimalFormat2 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                x0 = decimalFormat2;
            }
            int i4 = starsAmount.nanos;
            double d2 = i4;
            if (i4 < 0) {
                d2 += d;
            }
            String format2 = decimalFormat2.format(d2 / d);
            int indexOf2 = format2.indexOf(".");
            if (indexOf2 >= 0) {
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) format2.substring(indexOf2));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.777f), length + 1, spannableStringBuilder.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) jh6.M0(2131744660, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) jh6.H(',', "Stars", (int) j));
        return spannableStringBuilder;
    }

    public static String L0(long j) {
        String str;
        DecimalFormat decimalFormat = w0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.####", new DecimalFormatSymbols(Locale.US));
            w0 = decimalFormat;
        }
        if (j % 1000000000 != 0) {
            return decimalFormat.format(j / 1.0E9d);
        }
        if (j < 0) {
            str = "-";
        } else {
            str = "";
        }
        return str.concat(jh6.E(Math.abs(j / 1000000000), ','));
    }

    public static String M0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return jh6.M0(2131744508, null);
        }
        if (starsTransaction.posts_search) {
            return jh6.M0(2131744512, null);
        }
        if (starsTransaction.premium_gift) {
            return jh6.M0(2131744511, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744520;
            } else {
                i5 = 2131744521;
            }
            return jh6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return jh6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return jh6.M0(2131744535, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return jh6.M0(2131744780, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return jh6.a0(null, null, 2131744737, ec.K0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return jh6.M0(2131749871, null);
                }
                boolean z2 = starsTransaction.refund;
                boolean z3 = starsTransaction.stargift_auction_bid;
                if (z2) {
                    if (z3) {
                        i4 = 2131749870;
                    } else if (starsAmount.amount > 0) {
                        if (starsTransaction.stargift_upgrade) {
                            i4 = 2131749867;
                        } else {
                            i4 = 2131749868;
                        }
                    } else {
                        i4 = 2131749869;
                    }
                    return jh6.M0(i4, null);
                }
                if (z3) {
                    i3 = 2131749873;
                } else if (starsAmount.amount > 0) {
                    i3 = 2131749872;
                } else if (starsTransaction.stargift_upgrade) {
                    i3 = 2131749864;
                } else {
                    i3 = 2131749865;
                }
                return jh6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return jh6.M0(2131744739, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return jh6.M0(2131744669, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744678;
                if (starsTransaction.sent_by != null) {
                    if (rjc.D(li7.s1(i).X1(Long.valueOf(fi3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744677;
                    }
                    return jh6.M0(i8, null);
                }
                return jh6.M0(2131744678, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = fi3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = djc.t0;
                if (i9 >= 0) {
                    return rjc.r(li7.s1(i10).X1(Long.valueOf(n)));
                }
                TLRPC.Chat M0 = li7.s1(i10).M0(Long.valueOf(-n));
                if (M0 == null) {
                    return "";
                }
                return M0.title;
            }
            TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                if (!z) {
                    boolean z4 = starsTransaction.refund;
                    TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                    if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                        i2 = 2131744527;
                        return jh6.M0(i2, null);
                    }
                }
                i2 = 2131744497;
                return jh6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return jh6.M0(2131744537, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return jh6.M0(2131744538, null);
                }
                return jh6.M0(2131744499, null);
            }
        }
    }

    public static SpannableStringBuilder S0(CharSequence charSequence, float f) {
        return T0(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder T0(CharSequence charSequence, float f, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder;
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof SpannableStringBuilder)) {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        } else {
            spannableStringBuilder = (SpannableStringBuilder) charSequence;
        }
        SpannableString spannableString = new SpannableString("💎 ");
        wo2 wo2Var = new wo2(2131231059, 0);
        wo2Var.d = false;
        wo2Var.r = 0.0f;
        wo2Var.s = f2;
        wo2Var.H = f3;
        wo2Var.I = f;
        wo2Var.J = f;
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        am.L2(spannableStringBuilder, "💎", "💎️");
        am.L2(spannableStringBuilder, "💎", "💎 ");
        am.L2(spannableStringBuilder, spannableString, "💎");
        am.L2(spannableStringBuilder, "XTR", "XTR ");
        am.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder U0(CharSequence charSequence) {
        return V0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, float f, wo2[] wo2VarArr) {
        return Z0(false, charSequence, f, wo2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder W0(CharSequence charSequence, boolean z) {
        return Y0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder X0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return Y0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, wo2[] wo2VarArr) {
        return Z0(z, charSequence, f, wo2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Z0(boolean z, CharSequence charSequence, float f, wo2[] wo2VarArr, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        wo2 wo2Var;
        int i;
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof SpannableStringBuilder)) {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        } else {
            spannableStringBuilder = (SpannableStringBuilder) charSequence;
        }
        if (!z) {
            str = "⭐";
        } else {
            str = "TON";
        }
        SpannableString spannableString = new SpannableString(str.concat(" "));
        if (wo2VarArr == null || (wo2Var = wo2VarArr[0]) == null) {
            if (z) {
                i = 2131231966;
            } else {
                i = 2131232317;
            }
            wo2Var = new wo2(i, 0);
            if (wo2VarArr != null) {
                wo2VarArr[0] = wo2Var;
            }
        }
        wo2Var.r = 0.0f;
        wo2Var.s = f2;
        wo2Var.H = f3;
        if (z) {
            wo2Var.d = false;
            float f4 = f * 0.2f;
            wo2Var.I = f4;
            wo2Var.J = f4;
        } else {
            wo2Var.I = f;
            wo2Var.J = f;
        }
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        am.L2(spannableStringBuilder, "⭐", "⭐️");
        am.L2(spannableStringBuilder, "⭐", "⭐ ");
        am.L2(spannableStringBuilder, spannableString, "⭐");
        am.L2(spannableStringBuilder, "XTR", "XTR ");
        am.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(boolean z, String str, wo2[] wo2VarArr) {
        wo2 wo2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (wo2VarArr == null || (wo2Var = wo2VarArr[0]) == null) {
            if (z) {
                i = 2131231966;
            } else {
                i = 2131232317;
            }
            wo2Var = new wo2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            wo2Var.I = f;
            wo2Var.J = f;
        }
        if (z) {
            wo2Var.d = false;
        }
        if (wo2VarArr != null) {
            wo2VarArr[0] = wo2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        am.L2(spannableStringBuilder, "⭐", "⭐️");
        am.L2(spannableStringBuilder, "⭐", "⭐ ");
        am.L2(spannableStringBuilder, spannableString, "⭐");
        am.L2(spannableStringBuilder, "XTR", "XTR ");
        am.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(TL_stars.StarsAmount starsAmount, String str, wo2[] wo2VarArr) {
        return c1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, wo2VarArr);
    }

    public static android.text.SpannableStringBuilder c1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.wo2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t7b.c1(boolean, java.lang.CharSequence, float, wo2[]):android.text.SpannableStringBuilder");
    }

    public static k6b d1(lf0 lf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final mm3 mm3Var = new mm3(z, i2, str, imageReceiver, new boolean[1]);
        mm3Var.run();
        ru7 f = ru7.f(i2);
        if (z) {
            i = ru7.a3;
        } else {
            i = ru7.Z2;
        }
        return new k6b(f.h(lf0Var, i, new xkc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                mm3 mm3Var2 = mm3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        mm3Var2.run();
                        return;
                    default:
                        mm3Var2.run();
                        return;
                }
            }
        }), ru7.f(i2).h(lf0Var, ru7.A0, new xkc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                mm3 mm3Var2 = mm3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        mm3Var2.run();
                        return;
                    default:
                        mm3Var2.run();
                        return;
                }
            }
        }), (byte) 0);
    }

    public static void e1(lf0 lf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        d1(lf0Var, imageReceiver, str, false);
    }

    public static void f1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = gf4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(vs5.b(document), ah4.m(i, i, "_"), vs5.c(x, document), ah4.m(i, i, "_"), ur3.d(document.thumbs, jwb.a7, 0.35f, false), 0L, null, null, 0);
    }

    public static void g1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        TLRPC.Document document;
        if (starGift == null) {
            document = null;
        } else {
            document = starGift.getDocument();
        }
        f1(imageReceiver, document, i);
    }

    public static k6b h1(lf0 lf0Var, ImageReceiver imageReceiver, int i) {
        String str;
        if (i != 3) {
            if (i != 6) {
                if (i != 12) {
                    if (i != 24) {
                        str = "1⃣";
                    } else {
                        str = "5⃣";
                    }
                } else {
                    str = "4⃣";
                }
            } else {
                str = "3⃣";
            }
        } else {
            str = "2⃣";
        }
        return d1(lf0Var, imageReceiver, str, false);
    }

    public static void i1(lf0 lf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        d1(lf0Var, imageReceiver, str, true);
    }

    public static void j1(Context context, int i, long j, TL_stories.Boost boost, ewb ewbVar) {
        int i2;
        if (context == null) {
            return;
        }
        vy0 h = gp9.h(1, ewbVar, context, false);
        LinearLayout j2 = gp9.j(context, 1);
        j2.setPadding(0, am.M(20.0f), 0, am.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, b1f.t(-1, 150, 7, 0, 0, 0, 10));
        z6b z6bVar = new z6b(context, 70, 0);
        frameLayout.addView(z6bVar, b1f.c(-1.0f, -1));
        rw4 rw4Var = new rw4(context, 1, 2);
        hw4 hw4Var = rw4Var.b;
        hw4Var.z = jwb.Uk;
        hw4Var.A = jwb.Vk;
        hw4Var.b();
        rw4Var.setStarParticlesView(z6bVar);
        frameLayout.addView(rw4Var, b1f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        rw4Var.setPaused(false);
        TextView textView = new TextView(context);
        ah4.w(textView, jwb.j5, ewbVar, 1, 20.0f);
        textView.setGravity(17);
        vy0[] vy0VarArr = new vy0[1];
        textView.setText(jh6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = zr8.m(j2, textView, b1f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(jwb.b0(am.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(am.M(4.0f), 0, am.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(am.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(jh6.H(' ', "BoostingBoostsCount", i3)));
        wo2 wo2Var = new wo2(2131231936, 2);
        wo2Var.r = 0.0f;
        wo2Var.s = am.M(0.66f);
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        j2.addView(m, b1f.t(-2, 20, 17, 20, 4, 20, 4));
        qrb qrbVar = new qrb(context, ewbVar);
        qrbVar.o(jh6.M0(2131753614, null), i, j, new w5b(vy0VarArr, j, (byte) 6));
        qrbVar.g(jh6.M0(2131753613, null), jh6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = jh6.M0(2131753602, null);
            String M02 = jh6.M0(2131753601, null);
            i2 = 1;
            jv6 jv6Var = new jv6(vy0VarArr, j, boost, (byte) 28);
            vy0VarArr = vy0VarArr;
            qrbVar.j(M0, M02, jv6Var);
        } else {
            i2 = 1;
        }
        String M03 = jh6.M0(2131753649, null);
        String format = jh6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = jh6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        qrbVar.g(M03, jh6.a0(null, null, 2131742260, objArr), null, null);
        String M04 = jh6.M0(2131753594, null);
        String format3 = jh6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = jh6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        qrbVar.g(M04, jh6.a0(null, null, 2131742260, objArr2), null, null);
        j2.addView(qrbVar, b1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        hc6 hc6Var = new hc6(context, ewbVar);
        hxb.X(hc6Var, jwb.z6, ewbVar);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        hc6Var.setTextSize(i2, 14.0f);
        hc6Var.setText(am.Q2(jh6.M0(2131744502, null), -1, 0, new gh1(context, (byte) 17), null));
        hc6Var.setGravity(17);
        j2.addView(hc6Var, b1f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.i(jh6.M0(2131747489, null), false, true);
        l61Var.setOnClickListener(new g5(vy0VarArr, (byte) 5));
        j2.addView(l61Var, b1f.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.N = j2;
        vy0VarArr[0] = h;
        h.R0 = false;
        h.F();
        e S = LaunchActivity.S();
        if (!am.R1() && !am.v1(S)) {
            vy0VarArr[0].U(S);
        }
        rw4Var.setPaused(false);
        vy0VarArr[0].show();
        vy0VarArr[0].n(new jia(rw4Var, (byte) 25));
    }

    public static yba k1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, qkc qkcVar, ewb ewbVar) {
        hk resellAmount;
        ik ikVar = ik.a;
        if (tL_starGiftUnique == null) {
            resellAmount = hk.h(li7.s1(i).n4.o.f(), ikVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(ik.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(ikVar);
        }
        yba ybaVar = new yba(context, ewbVar, i, resellAmount, new yn9(qkcVar, r8, (byte) 14));
        yba[] ybaVarArr = {ybaVar};
        ybaVar.show();
        return ybaVarArr[0];
    }

    public static void l1(Context context, long j, boolean z, final qkc qkcVar, ewb ewbVar) {
        int i;
        int i2;
        CharSequence l;
        vy0[] vy0VarArr;
        long j2;
        boolean z2 = false;
        vy0 h = gp9.h(1, ewbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(am.o());
        l61 l61Var = null;
        textView.setText(jh6.M0(2131747390, null));
        textView.setTextSize(1, 20.0f);
        int i3 = jwb.G6;
        hxb.X(textView, i3, ewbVar);
        linearLayout.addView(textView, b1f.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        r18 r18Var = new r18(context, ewbVar);
        r18Var.setForceForceUseCenter(true);
        r18Var.setText(jh6.M0(2131747391, null));
        r18Var.setLeftPadding(am.M(36.0f));
        hxb.X(editTextBoldCursor, i3, ewbVar);
        editTextBoldCursor.setCursorSize(am.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = am.M(16.0f);
        editTextBoldCursor.setPadding(am.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        hxb.C(editTextBoldCursor, jwb.lg, ewbVar);
        hxb.l(editTextBoldCursor, 36, jwb.mg, ewbVar);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new av0(r18Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232786);
        linearLayout2.addView(imageView, b1f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, b1f.p(-1, -2, 1.0f, 119));
        r18Var.e(editTextBoldCursor);
        r18Var.addView(linearLayout2, b1f.e(-1, -2, 48));
        linearLayout.addView(r18Var, b1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        hxb.X(textView2, jwb.A6, null);
        r18Var.addView(textView2, b1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        hc6 hc6Var = new hc6(context, null);
        hc6Var.setText(am.G2(am.Q2(jh6.M0(2131747393, null), -1, 0, new gh1(context, (byte) 18), null), true));
        hc6Var.setTextSize(1, 12.0f);
        hxb.X(hc6Var, jwb.z6, ewbVar);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        linearLayout.addView(hc6Var, b1f.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final l61 i4 = gwb.i(24, ewbVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747389;
        } else {
            i2 = 2131747395;
        }
        i4.i(jh6.M0(i2, null), false, true);
        linearLayout.addView(i4, b1f.o(-1, 48));
        if (i5 > 0 && z) {
            l61 i6 = gwb.i(24, ewbVar, context, false);
            i6.i(jh6.M0(2131747394, null), false, false);
            linearLayout.addView(i6, b1f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            l61Var = i6;
        }
        h.N = linearLayout;
        final vy0[] vy0VarArr2 = {h};
        if (i5 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new x6b(editTextBoldCursor, r18Var, j, z, i4, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView3, int i7, KeyEvent keyEvent) {
                if (i7 != 5) {
                    return false;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return true;
                }
                zArr2[0] = true;
                i4.setLoading(true);
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                qkcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new f6b(editTextBoldCursor2, vy0VarArr2, (byte) 1));
                return true;
            }
        });
        d6b d6bVar = new d6b(zArr, qkcVar, editTextBoldCursor, i4, vy0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i4.setOnClickListener(d6bVar);
        if (l61Var != null) {
            l61 l61Var2 = l61Var;
            d6b d6bVar2 = new d6b(zArr, qkcVar, l61Var2, editTextBoldCursor2, vy0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            vy0VarArr = vy0VarArr2;
            l61Var2.setOnClickListener(d6bVar2);
        } else {
            vy0VarArr = vy0VarArr2;
        }
        vy0VarArr[0].F();
        vy0VarArr[0].setOnDismissListener(new qh4(editTextBoldCursor2, (byte) 3));
        vy0VarArr[0].show();
        e Q = LaunchActivity.Q();
        if (Q instanceof hw1) {
            z2 = ((hw1) Q).fa();
        }
        f6b f6bVar = new f6b(vy0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        am.g3(f6bVar, j2);
    }

    public static defpackage.vy0 m1(final android.content.Context r63, final boolean r64, final long r65, final int r67, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r68, final defpackage.ewb r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t7b.m1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, ewb):vy0");
    }

    public static void n1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, ewb ewbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = null;
        starsTransaction.description = null;
        starsTransaction.photo = null;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = tL_messageActionPaymentRefunded.peer;
        starsTransaction.date = i2;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(tL_messageActionPaymentRefunded.total_amount);
        starsTransaction.id = tL_messageActionPaymentRefunded.charge.id;
        starsTransaction.refund = true;
        m1(activity, false, 0L, i, starsTransaction, ewbVar);
    }

    public static void o1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, ewb ewbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = li7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        m1(context, false, 0L, i, starsTransaction, ewbVar);
    }

    public static CharSequence u1(CharSequence charSequence, boolean z) {
        wo2[] wo2VarArr;
        zlc c;
        if (z && (charSequence instanceof Spanned)) {
            for (wo2 wo2Var : (wo2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), wo2.class)) {
                Drawable drawable = wo2Var.c;
                if (drawable != null && !(drawable instanceof zlc) && (c = zlc.c(a.b.getResources(), 2131231967, null)) != null) {
                    c.setBounds(wo2Var.c.getBounds());
                    wo2Var.c = c;
                    wo2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void F0() {
        s1();
        ye9 ye9Var = this.c;
        if (ye9Var != null && this.V != null && ye9Var.getLayoutParams() != null) {
            int y = j10.y(48.0f, this.c0, -am.M(8.0f));
            int y2 = j10.y(48.0f, this.d0, -am.M(8.0f));
            am.y3(this.c, 0, y, 0, y2);
            ye9 ye9Var2 = this.c;
            int i = -y;
            ye9Var2.setPadding(ye9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void G0(ArrayList arrayList, rhc rhcVar) {
        boolean z;
        ye9 ye9Var;
        int i;
        p1("FILL_BEFORE");
        vsa vsaVar = this.V;
        if (vsaVar != null && vsaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        o5b v = o5b.v(this.currentAccount, false);
        ggc ggcVar = new ggc(-2);
        ggcVar.c = (vb) super.p0(getParentActivity());
        arrayList.add(ggcVar);
        arrayList.add(ggc.k(this.j0));
        l61 l61Var = this.s0;
        if (l61Var != null) {
            if (getMessagesController().n4.G2.f) {
                i = 0;
            } else {
                i = 8;
            }
            l61Var.setVisibility(i);
        }
        arrayList.add(ggc.D(null));
        if (getMessagesController().n4.M2.f) {
            arrayList.add(ac.i(-4, getThemedColor(jwb.jk), cb2.c0(jh6.M0(2131743340, null)), jh6.M0(2131743341, null)));
            arrayList.add(ggc.D(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(ggc.v(jh6.M0(2131744779, null)));
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = k7b.b;
                ggc L = ggc.L(k7b.class);
                L.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(L);
            }
            if (v.x) {
                arrayList.add(ggc.q(arrayList.size(), 33));
            } else if (!v.y) {
                ggc c = ggc.c(-3, 2131230874, jh6.M0(2131744778, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(ggc.D(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(ggc.n(this.W, -2));
            if (z && (ye9Var = this.c) != null) {
                ye9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(ggc.m(this.h0));
        }
        p1("FILL_AFTER");
    }

    public final void N0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t7b.N0(int):void");
    }

    public final void O0(Context context) {
        if (li7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new j7b(context, this.resourceProvider).show();
        }
    }

    public final void P0(Context context) {
        new j7b(context, this.resourceProvider).show();
    }

    public final void Q0() {
        o5b.v(this.currentAccount, false).r();
        d25.a1(true, zk0.a(this.currentAccount).b());
    }

    public final void R0(ggc ggcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                m41.b0(this).I(2131624224, jh6.M0(2131744735, null), am.V2(jh6.G((int) ggcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                o5b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                m41.b0(this).Q(2131624012, 36, jh6.a0(null, null, 2131743452, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i;
        this.H = false;
        this.F = am.M(238.0f);
        vsa vsaVar = new vsa(context);
        this.V = vsaVar;
        boolean z2 = true;
        vsaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            iq5 iq5Var = this.parentLayout;
            if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
                i = 0;
            } else {
                i = am.m;
            }
            this.c0 = i;
            this.d0 = am.n;
        }
        this.V.setGeometry(new q79(this, (byte) 16));
        this.V.A(-j10.y(48.0f, this.c0, -am.M(8.0f)), -j10.y(48.0f, this.d0, -am.M(8.0f)));
        vsa vsaVar2 = this.V;
        vsaVar2.getClass();
        this.W = new ly8((byte) 9, context, vsaVar2);
        this.U = new s7b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new ly8((byte) 10, context, this);
        super.createView(context);
        o65 o65Var = this.s;
        getBaseSimpleGlass().j(o65Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new nh0(this, new o6b(o65Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.U.d;
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        vsa vsaVar3 = this.V;
        vsaVar3.addView(this.X, vsaVar3.indexOfChild(frameLayout), b1f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        s5b s5bVar = new s5b(this, (byte) 0);
        r63 r63Var = r63.h;
        on0 on0Var = new on0(0, s5bVar, r63Var, 380L, false);
        this.Y = on0Var;
        this.Z = new on0(1, new s5b(this, (byte) 1), r63Var, 380L, false);
        this.a0 = new on0(2, new s5b(this, (byte) 2), r63Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        on0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new y6b(this, (byte) 0));
        s1();
        rm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(o2e.l(this.resourceProvider));
        c.r(am.M(9.66f));
        c.s(am.M(18.0f));
        frameLayout.setBackground(c);
        iq5 iq5Var2 = this.parentLayout;
        if (iq5Var2 != null && ((ActionBarLayout) iq5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        frameLayout2.setClickable(true);
        rw4 rw4Var = new rw4(context, 1, 2);
        this.T = rw4Var;
        hw4 hw4Var = rw4Var.b;
        hw4Var.z = jwb.Uk;
        hw4Var.A = jwb.Vk;
        hw4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, b1f.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        k0(jh6.M0(2131743787, null), am.G2(am.Q2(jh6.M0(2131743784, null), -1, 0, new gh1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63Var);
        he3Var.n(350L);
        this.c.setItemAnimator(he3Var);
        this.c.setOnItemClickListener(new cb9(this, (byte) 12));
        an4 an4Var = new an4(getParentActivity());
        this.i0 = an4Var;
        this.s.addView(an4Var, b1f.c(-1.0f, -1));
        o5b v = o5b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, am.M(24.0f), 0, am.M(10.0f));
        io ioVar = new io(getParentActivity(), false, true, false);
        this.l0 = ioVar;
        ioVar.setTypeface(am.o());
        this.l0.setTextSize(am.M(32.0f));
        this.l0.setGravity(17);
        hxb.U(this.l0, jwb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        dt5 dt5Var = new dt5(42.0f, this.currentAccount, this.l0);
        z99 z99Var = new z99(2131624215, am.M(42.0f), am.M(42.0f));
        ImageReceiver imageReceiver = dt5Var.b;
        imageReceiver.g0(z99Var);
        imageReceiver.M(2);
        dt5Var.f = false;
        dt5Var.h = -am.M(3.0f);
        this.k0.setSpan(dt5Var, 0, 1, 33);
        this.j0.addView(this.l0, b1f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(jh6.M0(2131742267, null));
        hxb.X(this.m0, jwb.z6, this.resourceProvider);
        this.j0.addView(this.m0, b1f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        u76 u76Var = new u76((byte) 27, getParentActivity(), this);
        this.o0 = u76Var;
        frameLayout3.addView(u76Var);
        l61 l61Var = new l61(this.resourceProvider, getParentActivity(), true);
        this.p0 = l61Var;
        l61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) {
            public final t7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                t7b t7bVar = this.b;
                switch (b) {
                    case 0:
                        t7bVar.O0(context2);
                        return;
                    default:
                        t7bVar.P0(context2);
                        return;
                }
            }
        });
        this.o0.addView(this.p0, b1f.e(-1, 48, 119));
        xwb xwbVar = new xwb((byte) 18, getParentActivity(), this);
        this.q0 = xwbVar;
        frameLayout3.addView(xwbVar);
        l61 l61Var2 = new l61(this.resourceProvider, getParentActivity(), true);
        this.r0 = l61Var2;
        l61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new wo2(2131231986, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) jh6.M0(2131744541, null));
        this.r0.i(spannableStringBuilder, false, true);
        this.r0.setOnClickListener(new View.OnClickListener(this) {
            public final t7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                t7b t7bVar = this.b;
                switch (b) {
                    case 0:
                        t7bVar.O0(context2);
                        return;
                    default:
                        t7bVar.P0(context2);
                        return;
                }
            }
        });
        this.q0.addView(this.r0, b1f.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        l61 l61Var3 = new l61(this.resourceProvider, getParentActivity(), true);
        this.n0 = l61Var3;
        l61Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new wo2(2131231982, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) jh6.M0(2131744598, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) {
            public final t7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                t7b t7bVar = this.b;
                switch (b) {
                    case 0:
                        t7bVar.presentFragment(new ju0(0, t7bVar.getUserConfig().e()));
                        return;
                    default:
                        t7bVar.Q0();
                        return;
                }
            }
        });
        this.q0.addView(this.n0, b1f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout3, b1f.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        l61 l61Var4 = new l61(this.resourceProvider, getParentActivity(), false);
        this.s0 = l61Var4;
        l61Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new wo2(2131231899, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) jh6.M0(2131743785, null));
        this.s0.i(spannableStringBuilder3, false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final t7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                t7b t7bVar = this.b;
                switch (b) {
                    case 0:
                        t7bVar.presentFragment(new ju0(0, t7bVar.getUserConfig().e()));
                        return;
                    default:
                        t7bVar.Q0();
                        return;
                }
            }
        });
        this.j0.addView(this.s0, b1f.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        q1();
        yb ybVar = this.v0;
        if (ybVar != null) {
            ybVar.O(false);
        }
        tu0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (tL_starsRevenueStatus = h.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
            z2 = false;
        }
        r1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.y3;
        int i4 = ru7.D3;
        int i5 = ru7.C3;
        if (i == i5 || i == i4 || i == i3) {
            p1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            v0();
            yb ybVar = this.v0;
            if (ybVar != null) {
                ybVar.O(true);
            }
            i0();
        } else if (i == i5) {
            o5b v = o5b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                v0();
                yb ybVar2 = this.v0;
                if (ybVar2 != null) {
                    ybVar2.O(false);
                }
                i0();
            }
        } else if (i == i4) {
            yb ybVar3 = this.v0;
            if (ybVar3 != null) {
                ybVar3.O(true);
            }
        } else if (i == ru7.B3) {
            q1();
        } else if (i == ru7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            q1();
        }
    }

    @Override
    public final void i0() {
        vsa vsaVar;
        p1("RESTORE_BEFORE");
        super.i0();
        if (this.f0 && (vsaVar = this.V) != null && this.b0 != -1) {
            vsaVar.a();
        }
        this.f0 = false;
        p1("RESTORE_AFTER");
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        vsa vsaVar = this.V;
        if (vsaVar == null || motionEvent == null || vsaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void j0() {
        this.s.addView(this.V, b1f.c(-1.0f, -1));
        this.V.v(this.c, new s5b(this, (byte) 3));
        vsa vsaVar = this.V;
        s7b s7bVar = this.U;
        vsaVar.y(s7bVar, s7bVar.b, new sma((byte) 15));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(b1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        F0();
    }

    @Override
    public final df9 l0() {
        yb ybVar = new yb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new cq8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.v0 = ybVar;
        ybVar.r = false;
        return ybVar;
    }

    @Override
    public final pa6 m0(Context context) {
        vsa vsaVar = this.V;
        vsaVar.getClass();
        return new mh2((Object) vsaVar, (byte) 5);
    }

    @Override
    public final k3b n0() {
        return new z6b(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.y3);
        ru7.f(this.currentAccount).b(this, ru7.B3);
        ru7.f(this.currentAccount).b(this, ru7.C3);
        ru7.f(this.currentAccount).b(this, ru7.D3);
        ru7.f(this.currentAccount).b(this, ru7.F3);
        o5b.v(this.currentAccount, false).Q(true);
        o5b.v(this.currentAccount, false).P();
        o5b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ye9 ye9Var = this.c;
        if (ye9Var != null) {
            ye9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, ru7.y3);
        ru7.f(this.currentAccount).n(this, ru7.B3);
        ru7.f(this.currentAccount).n(this, ru7.C3);
        ru7.f(this.currentAccount).n(this, ru7.D3);
        ru7.f(this.currentAccount).n(this, ru7.F3);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        F0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        rw4 rw4Var = this.T;
        if (rw4Var != null) {
            rw4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        rw4 rw4Var = this.T;
        if (rw4Var != null) {
            rw4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    @Override
    public final View p0(Context context) {
        throw null;
    }

    public final void p1(String str) {
        boolean z;
        int top;
        if (this.V != null) {
            StringBuilder p = zr8.p("Stars event=", str, " row=");
            p.append(this.b0);
            p.append(" hasTransactions=");
            p.append(this.t0);
            p.append(" savedPosition=");
            p.append(this.Q);
            p.append(" savedOffset=");
            p.append(this.R);
            p.append(" savedPinned=");
            p.append(this.f0);
            p.append(" boundaryAttached=");
            ly8 ly8Var = this.W;
            int i = 0;
            if (ly8Var != null && ly8Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            ly8 ly8Var2 = this.W;
            if (ly8Var2 == null) {
                top = 0;
            } else {
                top = ly8Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            ly8 ly8Var3 = this.W;
            if (ly8Var3 != null) {
                i = ly8Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            vsa vsaVar = this.V;
            if (!vsaVar.a) {
                return;
            }
            vsaVar.b = Math.max(vsaVar.b, 30);
            vsaVar.f(str, null, 0, 0, true);
        }
    }

    public final void q1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        o5b v = o5b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) I0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        l61 l61Var = this.p0;
        if (v.m().amount > 0) {
            i = 2131744726;
        } else {
            i = 2131744727;
        }
        l61Var.i(jh6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        r1(z, true);
    }

    @Override
    public final float r0() {
        ye9 ye9Var = this.c;
        if (ye9Var == null) {
            return 0.0f;
        }
        return ye9Var.getY();
    }

    public final void r1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.u0 = z;
        u76 u76Var = this.o0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            u76Var.setVisibility(0);
            this.q0.setVisibility(0);
            ViewPropertyAnimator animate = this.o0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final t7b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    t7b t7bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                t7bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                t7bVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = this.q0.animate();
            if (!z) {
                f3 = 0.0f;
            }
            animate2.alpha(f3).withEndAction(new Runnable(this) {
                public final t7b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    t7b t7bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                t7bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                t7bVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        u76Var.animate().cancel();
        this.q0.animate().cancel();
        xwb xwbVar = this.q0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        xwbVar.setAlpha(f);
        u76 u76Var2 = this.o0;
        if (z) {
            f3 = 0.0f;
        }
        u76Var2.setAlpha(f3);
        xwb xwbVar2 = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        xwbVar2.setVisibility(i);
        u76 u76Var3 = this.o0;
        if (z) {
            i2 = 8;
        }
        u76Var3.setVisibility(i2);
    }

    @Override
    public final View s0() {
        return this.V;
    }

    public final void s1() {
        if (this.X == null) {
            return;
        }
        int M = am.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        t1();
    }

    @Override
    public final void t0(boolean z) {
        on0 on0Var = this.a0;
        if (on0Var != null && on0Var.f != z) {
            on0Var.a(z, true);
        }
    }

    public final void t1() {
        float f;
        View view = this.X;
        if (view == null) {
            return;
        }
        on0 on0Var = this.Y;
        float f2 = 0.0f;
        if (on0Var == null) {
            f = 0.0f;
        } else {
            f = on0Var.e;
        }
        on0 on0Var2 = this.Z;
        if (on0Var2 != null) {
            f2 = on0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * am.M(44.0f)));
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v0() {
        boolean z;
        p1("SAVE_BEFORE");
        super.v0();
        vsa vsaVar = this.V;
        if (vsaVar != null && vsaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        ye9 ye9Var = this.c;
        if (ye9Var != null && this.Q >= 0) {
            this.R -= ye9Var.getPaddingTop();
        }
        p1("SAVE_AFTER");
    }
}
