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
public final class t6b extends f55 implements nt7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public jw4 T;
    public s6b U;
    public tra V;
    public fx8 W;
    public View X;
    public dn0 Y;
    public dn0 Z;
    public dn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public fx8 h0;
    public vm4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public vn l0;
    public TextView m0;
    public b61 n0;
    public k66 o0;
    public b61 p0;
    public zvb q0;
    public b61 r0;
    public b61 s0;
    public boolean t0;
    public boolean u0;
    public wb v0;
    public int b0 = -1;
    public final yma g0 = new yma(this, (byte) 20);

    public t6b() {
        this.N = true;
    }

    public static void C0(rqb rqbVar, int i, TL_stars.StarGift starGift, hvb hvbVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((oqb) rqbVar.g(ag6.M0(2131750253, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        jf6 jf6Var = new jf6(textView, pl.M(90.0f), 0, hvbVar);
        jf6Var.a(lvb.p1(0.21f, textView.getPaint().getColor()), lvb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(jf6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final o4b v = o4b.v(i, false);
            final long j = starGift.id;
            final pw9 pw9Var = new pw9(textView, (byte) 11);
            final boolean[] zArr = {false};
            final nt7[] nt7VarArr = {new nt7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    o4b o4bVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = rt7.I3) && (G = (o4bVar = o4b.this).G(j)) != null) {
                        zArr2[0] = true;
                        rt7.f(o4bVar.a).n(nt7VarArr[0], i4);
                        pw9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            rt7 f = rt7.f(i2);
            nt7 nt7Var = nt7VarArr[0];
            int i3 = rt7.I3;
            f.a(nt7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                rt7.f(i2).n(nt7VarArr[0], i3);
                pw9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = ag6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = ag6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ag6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = ag6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = ag6.K("Gift2Availability4Value", i4, ',', ag6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void D0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new w5b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder G0(TL_stars.StarsAmount starsAmount) {
        return H0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder H0(TL_stars.StarsAmount starsAmount, float f, char c) {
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
                spannableStringBuilder.append((CharSequence) str.concat(ag6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ag6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ag6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder I0(TL_stars.StarsAmount starsAmount, float f, char c) {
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
                spannableStringBuilder.append((CharSequence) str.concat(ag6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ag6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + pl.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder J0(TL_stars.StarsAmount starsAmount) {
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
            spannableStringBuilder.append((CharSequence) str.concat(ag6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ag6.M0(2131744682, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) ag6.H(',', "Stars", (int) j));
        return spannableStringBuilder;
    }

    public static String K0(long j) {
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
        return str.concat(ag6.E(Math.abs(j / 1000000000), ','));
    }

    public static String L0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return ag6.M0(2131744530, null);
        }
        if (starsTransaction.posts_search) {
            return ag6.M0(2131744534, null);
        }
        if (starsTransaction.premium_gift) {
            return ag6.M0(2131744533, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744542;
            } else {
                i5 = 2131744543;
            }
            return ag6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return ag6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return ag6.M0(2131744557, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return ag6.M0(2131744802, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return ag6.a0(null, null, 2131744759, cc.J0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return ag6.M0(2131749868, null);
                }
                boolean z2 = starsTransaction.refund;
                boolean z3 = starsTransaction.stargift_auction_bid;
                if (z2) {
                    if (z3) {
                        i4 = 2131749867;
                    } else if (starsAmount.amount > 0) {
                        if (starsTransaction.stargift_upgrade) {
                            i4 = 2131749864;
                        } else {
                            i4 = 2131749865;
                        }
                    } else {
                        i4 = 2131749866;
                    }
                    return ag6.M0(i4, null);
                }
                if (z3) {
                    i3 = 2131749870;
                } else if (starsAmount.amount > 0) {
                    i3 = 2131749869;
                } else if (starsTransaction.stargift_upgrade) {
                    i3 = 2131749861;
                } else {
                    i3 = 2131749862;
                }
                return ag6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return ag6.M0(2131744761, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return ag6.M0(2131744691, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744700;
                if (starsTransaction.sent_by != null) {
                    if (bjc.D(kh7.s1(i).X1(Long.valueOf(uh3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744699;
                    }
                    return ag6.M0(i8, null);
                }
                return ag6.M0(2131744700, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = uh3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = nic.t0;
                if (i9 >= 0) {
                    return bjc.r(kh7.s1(i10).X1(Long.valueOf(n)));
                }
                TLRPC.Chat M0 = kh7.s1(i10).M0(Long.valueOf(-n));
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
                        i2 = 2131744549;
                        return ag6.M0(i2, null);
                    }
                }
                i2 = 2131744519;
                return ag6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return ag6.M0(2131744559, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return ag6.M0(2131744560, null);
                }
                return ag6.M0(2131744521, null);
            }
        }
    }

    public static SpannableStringBuilder R0(CharSequence charSequence, float f) {
        return S0(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder S0(CharSequence charSequence, float f, float f2, float f3) {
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
        no2 no2Var = new no2(2131231059, 0);
        no2Var.d = false;
        no2Var.r = 0.0f;
        no2Var.s = f2;
        no2Var.H = f3;
        no2Var.I = f;
        no2Var.J = f;
        spannableString.setSpan(no2Var, 0, spannableString.length() - 1, 33);
        pl.K2(spannableStringBuilder, "💎", "💎️");
        pl.K2(spannableStringBuilder, "💎", "💎 ");
        pl.K2(spannableStringBuilder, spannableString, "💎");
        pl.K2(spannableStringBuilder, "XTR", "XTR ");
        pl.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder T0(CharSequence charSequence) {
        return U0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, float f, no2[] no2VarArr) {
        return Y0(false, charSequence, f, no2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, boolean z) {
        return X0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder W0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return X0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, no2[] no2VarArr) {
        return Y0(z, charSequence, f, no2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, no2[] no2VarArr, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        no2 no2Var;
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
        if (no2VarArr == null || (no2Var = no2VarArr[0]) == null) {
            if (z) {
                i = 2131231964;
            } else {
                i = 2131232315;
            }
            no2Var = new no2(i, 0);
            if (no2VarArr != null) {
                no2VarArr[0] = no2Var;
            }
        }
        no2Var.r = 0.0f;
        no2Var.s = f2;
        no2Var.H = f3;
        if (z) {
            no2Var.d = false;
            float f4 = f * 0.2f;
            no2Var.I = f4;
            no2Var.J = f4;
        } else {
            no2Var.I = f;
            no2Var.J = f;
        }
        spannableString.setSpan(no2Var, 0, spannableString.length() - 1, 33);
        pl.K2(spannableStringBuilder, "⭐", "⭐️");
        pl.K2(spannableStringBuilder, "⭐", "⭐ ");
        pl.K2(spannableStringBuilder, spannableString, "⭐");
        pl.K2(spannableStringBuilder, "XTR", "XTR ");
        pl.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(boolean z, String str, no2[] no2VarArr) {
        no2 no2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (no2VarArr == null || (no2Var = no2VarArr[0]) == null) {
            if (z) {
                i = 2131231964;
            } else {
                i = 2131232315;
            }
            no2Var = new no2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            no2Var.I = f;
            no2Var.J = f;
        }
        if (z) {
            no2Var.d = false;
        }
        if (no2VarArr != null) {
            no2VarArr[0] = no2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(no2Var, 0, spannableString.length() - 1, 33);
        pl.K2(spannableStringBuilder, "⭐", "⭐️");
        pl.K2(spannableStringBuilder, "⭐", "⭐ ");
        pl.K2(spannableStringBuilder, spannableString, "⭐");
        pl.K2(spannableStringBuilder, "XTR", "XTR ");
        pl.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(TL_stars.StarsAmount starsAmount, String str, no2[] no2VarArr) {
        return b1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, no2VarArr);
    }

    public static android.text.SpannableStringBuilder b1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.no2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t6b.b1(boolean, java.lang.CharSequence, float, no2[]):android.text.SpannableStringBuilder");
    }

    public static k5b c1(bf0 bf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final dm3 dm3Var = new dm3(z, i2, str, imageReceiver, new boolean[1]);
        dm3Var.run();
        rt7 f = rt7.f(i2);
        if (z) {
            i = rt7.a3;
        } else {
            i = rt7.Z2;
        }
        return new k5b(f.h(bf0Var, i, new fkc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                dm3 dm3Var2 = dm3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        dm3Var2.run();
                        return;
                    default:
                        dm3Var2.run();
                        return;
                }
            }
        }), rt7.f(i2).h(bf0Var, rt7.A0, new fkc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                dm3 dm3Var2 = dm3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        dm3Var2.run();
                        return;
                    default:
                        dm3Var2.run();
                        return;
                }
            }
        }), (byte) 0);
    }

    public static void d1(bf0 bf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        c1(bf0Var, imageReceiver, str, false);
    }

    public static void e1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = ze4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(lr5.b(document), tg4.n(i, i, "_"), lr5.c(x, document), tg4.n(i, i, "_"), nr3.d(document.thumbs, lvb.a7, 0.35f, false), 0L, null, null, 0);
    }

    public static void f1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        TLRPC.Document document;
        if (starGift == null) {
            document = null;
        } else {
            document = starGift.getDocument();
        }
        e1(imageReceiver, document, i);
    }

    public static k5b g1(bf0 bf0Var, ImageReceiver imageReceiver, int i) {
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
        return c1(bf0Var, imageReceiver, str, false);
    }

    public static void h1(bf0 bf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        c1(bf0Var, imageReceiver, str, true);
    }

    public static void i1(Context context, int i, long j, TL_stories.Boost boost, hvb hvbVar) {
        int i2;
        if (context == null) {
            return;
        }
        ly0 h = io9.h(1, hvbVar, context, false);
        LinearLayout i3 = io9.i(context, 1);
        i3.setPadding(0, pl.M(20.0f), 0, pl.M(4.0f));
        i3.setClipChildren(false);
        i3.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i3.addView(frameLayout, j0f.t(-1, 150, 7, 0, 0, 0, 10));
        y5b y5bVar = new y5b(context, 70, 0);
        frameLayout.addView(y5bVar, j0f.c(-1.0f, -1));
        jw4 jw4Var = new jw4(context, 1, 2);
        zv4 zv4Var = jw4Var.b;
        zv4Var.z = lvb.Wk;
        zv4Var.A = lvb.Xk;
        zv4Var.b();
        jw4Var.setStarParticlesView(y5bVar);
        frameLayout.addView(jw4Var, j0f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        jw4Var.setPaused(false);
        TextView textView = new TextView(context);
        tg4.x(textView, lvb.j5, hvbVar, 1, 20.0f);
        textView.setGravity(17);
        ly0[] ly0VarArr = new ly0[1];
        textView.setText(ag6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = xq8.m(i3, textView, j0f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(lvb.b0(pl.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(pl.M(4.0f), 0, pl.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(pl.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(ag6.H(' ', "BoostingBoostsCount", i4)));
        no2 no2Var = new no2(2131231935, 2);
        no2Var.r = 0.0f;
        no2Var.s = pl.M(0.66f);
        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        i3.addView(m, j0f.t(-2, 20, 17, 20, 4, 20, 4));
        rqb rqbVar = new rqb(context, hvbVar);
        rqbVar.o(ag6.M0(2131753612, null), i, j, new w4b(ly0VarArr, j, (byte) 6));
        rqbVar.g(ag6.M0(2131753611, null), ag6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = ag6.M0(2131753600, null);
            String M02 = ag6.M0(2131753599, null);
            i2 = 1;
            ku6 ku6Var = new ku6(ly0VarArr, j, boost, (byte) 28);
            ly0VarArr = ly0VarArr;
            rqbVar.j(M0, M02, ku6Var);
        } else {
            i2 = 1;
        }
        String M03 = ag6.M0(2131753647, null);
        String format = ag6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = ag6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        rqbVar.g(M03, ag6.a0(null, null, 2131742282, objArr), null, null);
        String M04 = ag6.M0(2131753592, null);
        String format3 = ag6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = ag6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        rqbVar.g(M04, ag6.a0(null, null, 2131742282, objArr2), null, null);
        i3.addView(rqbVar, j0f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        ya6 ya6Var = new ya6(context, hvbVar);
        jwb.X(ya6Var, lvb.z6, hvbVar);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        ya6Var.setTextSize(i2, 14.0f);
        ya6Var.setText(pl.P2(ag6.M0(2131744524, null), -1, 0, new yg1(context, (byte) 17), null));
        ya6Var.setGravity(17);
        i3.addView(ya6Var, j0f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        b61 b61Var = new b61(hvbVar, context, true);
        b61Var.i(ag6.M0(2131747505, null), false, true);
        b61Var.setOnClickListener(new g5(ly0VarArr, (byte) 5));
        i3.addView(b61Var, j0f.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.N = i3;
        ly0VarArr[0] = h;
        h.R0 = false;
        h.F();
        e S = LaunchActivity.S();
        if (!pl.Q1() && !pl.u1(S)) {
            ly0VarArr[0].U(S);
        }
        jw4Var.setPaused(false);
        ly0VarArr[0].show();
        ly0VarArr[0].n(new yma(jw4Var, (byte) 21));
    }

    public static aba j1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, yjc yjcVar, hvb hvbVar) {
        wj resellAmount;
        xj xjVar = xj.a;
        if (tL_starGiftUnique == null) {
            resellAmount = wj.h(kh7.s1(i).n4.o.f(), xjVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(xj.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(xjVar);
        }
        aba abaVar = new aba(context, hvbVar, i, resellAmount, new xx9(yjcVar, r8, (byte) 13));
        aba[] abaVarArr = {abaVar};
        abaVar.show();
        return abaVarArr[0];
    }

    public static void k1(Context context, long j, boolean z, final yjc yjcVar, hvb hvbVar) {
        int i;
        int i2;
        CharSequence l;
        ly0[] ly0VarArr;
        long j2;
        boolean z2 = false;
        ly0 h = io9.h(1, hvbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(pl.o());
        b61 b61Var = null;
        textView.setText(ag6.M0(2131747406, null));
        textView.setTextSize(1, 20.0f);
        int i3 = lvb.G6;
        jwb.X(textView, i3, hvbVar);
        linearLayout.addView(textView, j0f.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        q08 q08Var = new q08(context, hvbVar);
        q08Var.setForceForceUseCenter(true);
        q08Var.setText(ag6.M0(2131747407, null));
        q08Var.setLeftPadding(pl.M(36.0f));
        jwb.X(editTextBoldCursor, i3, hvbVar);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = pl.M(16.0f);
        editTextBoldCursor.setPadding(pl.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        jwb.C(editTextBoldCursor, lvb.lg, hvbVar);
        jwb.l(editTextBoldCursor, 36, lvb.mg, hvbVar);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new qu0(q08Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232783);
        linearLayout2.addView(imageView, j0f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, j0f.p(-1, -2, 1.0f, 119));
        q08Var.e(editTextBoldCursor);
        q08Var.addView(linearLayout2, j0f.e(-1, -2, 48));
        linearLayout.addView(q08Var, j0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        jwb.X(textView2, lvb.A6, null);
        q08Var.addView(textView2, j0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        ya6 ya6Var = new ya6(context, null);
        ya6Var.setText(pl.F2(pl.P2(ag6.M0(2131747409, null), -1, 0, new yg1(context, (byte) 18), null), true));
        ya6Var.setTextSize(1, 12.0f);
        jwb.X(ya6Var, lvb.z6, hvbVar);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        linearLayout.addView(ya6Var, j0f.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final b61 i4 = wub.i(24, hvbVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747405;
        } else {
            i2 = 2131747411;
        }
        i4.i(ag6.M0(i2, null), false, true);
        linearLayout.addView(i4, j0f.o(-1, 48));
        if (i5 > 0 && z) {
            b61 i6 = wub.i(24, hvbVar, context, false);
            i6.i(ag6.M0(2131747410, null), false, false);
            linearLayout.addView(i6, j0f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            b61Var = i6;
        }
        h.N = linearLayout;
        final ly0[] ly0VarArr2 = {h};
        if (i5 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new x5b(editTextBoldCursor, q08Var, j, z, i4, textView2));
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
                yjcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new f5b(editTextBoldCursor2, ly0VarArr2, (byte) 1));
                return true;
            }
        });
        d5b d5bVar = new d5b(zArr, yjcVar, editTextBoldCursor, i4, ly0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i4.setOnClickListener(d5bVar);
        if (b61Var != null) {
            b61 b61Var2 = b61Var;
            d5b d5bVar2 = new d5b(zArr, yjcVar, b61Var2, editTextBoldCursor2, ly0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            ly0VarArr = ly0VarArr2;
            b61Var2.setOnClickListener(d5bVar2);
        } else {
            ly0VarArr = ly0VarArr2;
        }
        ly0VarArr[0].F();
        ly0VarArr[0].setOnDismissListener(new jh4(editTextBoldCursor2, (byte) 3));
        ly0VarArr[0].show();
        e Q = LaunchActivity.Q();
        if (Q instanceof bw1) {
            z2 = ((bw1) Q).ea();
        }
        f5b f5bVar = new f5b(ly0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        pl.f3(f5bVar, j2);
    }

    public static defpackage.ly0 l1(final android.content.Context r62, final boolean r63, final long r64, final int r66, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r67, final defpackage.hvb r68) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t6b.l1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, hvb):ly0");
    }

    public static void m1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, hvb hvbVar) {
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
        l1(activity, false, 0L, i, starsTransaction, hvbVar);
    }

    public static void n1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, hvb hvbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = kh7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        l1(context, false, 0L, i, starsTransaction, hvbVar);
    }

    public static CharSequence t1(CharSequence charSequence, boolean z) {
        no2[] no2VarArr;
        hlc c;
        if (z && (charSequence instanceof Spanned)) {
            for (no2 no2Var : (no2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), no2.class)) {
                Drawable drawable = no2Var.c;
                if (drawable != null && !(drawable instanceof hlc) && (c = hlc.c(a.b.getResources(), 2131231965, null)) != null) {
                    c.setBounds(no2Var.c.getBounds());
                    no2Var.c = c;
                    no2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void E0() {
        r1();
        td9 td9Var = this.c;
        if (td9Var != null && this.V != null && td9Var.getLayoutParams() != null) {
            int y = a10.y(48.0f, this.c0, -pl.M(8.0f));
            int y2 = a10.y(48.0f, this.d0, -pl.M(8.0f));
            pl.x3(this.c, 0, y, 0, y2);
            td9 td9Var2 = this.c;
            int i = -y;
            td9Var2.setPadding(td9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void F0(ArrayList arrayList, ahc ahcVar) {
        boolean z;
        td9 td9Var;
        int i;
        o1("FILL_BEFORE");
        tra traVar = this.V;
        if (traVar != null && traVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        o4b v = o4b.v(this.currentAccount, false);
        rfc rfcVar = new rfc(-2);
        rfcVar.c = (tb) super.o0(getParentActivity());
        arrayList.add(rfcVar);
        arrayList.add(rfc.k(this.j0));
        b61 b61Var = this.s0;
        if (b61Var != null) {
            if (getMessagesController().n4.H2.f) {
                i = 0;
            } else {
                i = 8;
            }
            b61Var.setVisibility(i);
        }
        arrayList.add(rfc.D(null));
        if (getMessagesController().n4.N2.f) {
            arrayList.add(yb.i(-4, getThemedColor(lvb.lk), ua2.b0(ag6.M0(2131743362, null)), ag6.M0(2131743363, null)));
            arrayList.add(rfc.D(null));
        }
        if (v.e && !v.v.isEmpty()) {
            cq1.p(2131744801, null, arrayList);
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = j6b.b;
                rfc L = rfc.L(j6b.class);
                L.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(L);
            }
            if (v.x) {
                arrayList.add(rfc.q(arrayList.size(), 33));
            } else if (!v.y) {
                rfc c = rfc.c(-3, 2131230874, ag6.M0(2131744800, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(rfc.D(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(rfc.n(this.W, -2));
            if (z && (td9Var = this.c) != null) {
                td9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(rfc.m(this.h0));
        }
        o1("FILL_AFTER");
    }

    public final void M0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t6b.M0(int):void");
    }

    public final void N0(Context context) {
        if (kh7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new i6b(context, this.resourceProvider).show();
        }
    }

    public final void O0(Context context) {
        new i6b(context, this.resourceProvider).show();
    }

    public final void P0() {
        o4b.v(this.currentAccount, false).r();
        t05.a1(true, ok0.a(this.currentAccount).b());
    }

    public final void Q0(rfc rfcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                c41.b0(this).I(2131624223, ag6.M0(2131744757, null), pl.U2(ag6.G((int) rfcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                o4b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                c41.b0(this).Q(2131624012, 36, ag6.a0(null, null, 2131743474, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i;
        this.H = false;
        this.F = pl.M(238.0f);
        tra traVar = new tra(context);
        this.V = traVar;
        boolean z2 = true;
        traVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            zo5 zo5Var = this.parentLayout;
            if (zo5Var != null && ((ActionBarLayout) zo5Var).T0) {
                i = 0;
            } else {
                i = pl.m;
            }
            this.c0 = i;
            this.d0 = pl.n;
        }
        this.V.setGeometry(new vp8(this, (byte) 20));
        this.V.A(-a10.y(48.0f, this.c0, -pl.M(8.0f)), -a10.y(48.0f, this.d0, -pl.M(8.0f)));
        tra traVar2 = this.V;
        traVar2.getClass();
        this.W = new fx8((byte) 8, context, traVar2);
        this.U = new s6b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new fx8((byte) 9, context, this);
        super.createView(context);
        e55 e55Var = this.s;
        getBaseSimpleGlass().j(e55Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new ch0(this, new o5b(e55Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.U.d;
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        tra traVar3 = this.V;
        traVar3.addView(this.X, traVar3.indexOfChild(frameLayout), j0f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        s4b s4bVar = new s4b(this, (byte) 0);
        j63 j63Var = j63.h;
        dn0 dn0Var = new dn0(0, s4bVar, j63Var, 380L, false);
        this.Y = dn0Var;
        this.Z = new dn0(1, new s4b(this, (byte) 1), j63Var, 380L, false);
        this.a0 = new dn0(2, new s4b(this, (byte) 2), j63Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        dn0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new qr7(this, (byte) 29));
        r1();
        hm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(x1e.l(this.resourceProvider));
        c.r(pl.M(9.66f));
        c.s(pl.M(18.0f));
        frameLayout.setBackground(c);
        zo5 zo5Var2 = this.parentLayout;
        if (zo5Var2 != null && ((ActionBarLayout) zo5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        frameLayout2.setClickable(true);
        jw4 jw4Var = new jw4(context, 1, 2);
        this.T = jw4Var;
        zv4 zv4Var = jw4Var.b;
        zv4Var.z = lvb.Wk;
        zv4Var.A = lvb.Xk;
        zv4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, j0f.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        j0(ag6.M0(2131743809, null), pl.F2(pl.P2(ag6.M0(2131743806, null), -1, 0, new yg1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63Var);
        yd3Var.n(350L);
        this.c.setItemAnimator(yd3Var);
        this.c.setOnItemClickListener(new la9(this, (byte) 11));
        vm4 vm4Var = new vm4(getParentActivity());
        this.i0 = vm4Var;
        this.s.addView(vm4Var, j0f.c(-1.0f, -1));
        o4b v = o4b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, pl.M(24.0f), 0, pl.M(10.0f));
        vn vnVar = new vn(getParentActivity(), false, true, false);
        this.l0 = vnVar;
        vnVar.setTypeface(pl.o());
        this.l0.setTextSize(pl.M(32.0f));
        this.l0.setGravity(17);
        jwb.U(this.l0, lvb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        tr5 tr5Var = new tr5(42.0f, this.currentAccount, this.l0);
        u89 u89Var = new u89(2131624214, pl.M(42.0f), pl.M(42.0f));
        ImageReceiver imageReceiver = tr5Var.b;
        imageReceiver.g0(u89Var);
        imageReceiver.M(2);
        tr5Var.f = false;
        tr5Var.h = -pl.M(3.0f);
        this.k0.setSpan(tr5Var, 0, 1, 33);
        this.j0.addView(this.l0, j0f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(ag6.M0(2131742289, null));
        jwb.X(this.m0, lvb.z6, this.resourceProvider);
        this.j0.addView(this.m0, j0f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        k66 k66Var = new k66((byte) 27, getParentActivity(), this);
        this.o0 = k66Var;
        frameLayout3.addView(k66Var);
        b61 b61Var = new b61(this.resourceProvider, getParentActivity(), true);
        this.p0 = b61Var;
        b61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) {
            public final t6b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                t6b t6bVar = this.b;
                switch (b) {
                    case 0:
                        t6bVar.N0(context2);
                        return;
                    default:
                        t6bVar.O0(context2);
                        return;
                }
            }
        });
        this.o0.addView(this.p0, j0f.e(-1, 48, 119));
        zvb zvbVar = new zvb((byte) 19, getParentActivity(), this);
        this.q0 = zvbVar;
        frameLayout3.addView(zvbVar);
        b61 b61Var2 = new b61(this.resourceProvider, getParentActivity(), true);
        this.r0 = b61Var2;
        b61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new no2(2131231984, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ag6.M0(2131744563, null));
        this.r0.i(spannableStringBuilder, false, true);
        this.r0.setOnClickListener(new View.OnClickListener(this) {
            public final t6b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                t6b t6bVar = this.b;
                switch (b) {
                    case 0:
                        t6bVar.N0(context2);
                        return;
                    default:
                        t6bVar.O0(context2);
                        return;
                }
            }
        });
        this.q0.addView(this.r0, j0f.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        b61 b61Var3 = new b61(this.resourceProvider, getParentActivity(), true);
        this.n0 = b61Var3;
        b61Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new no2(2131231980, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) ag6.M0(2131744620, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) {
            public final t6b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                t6b t6bVar = this.b;
                switch (b) {
                    case 0:
                        t6bVar.presentFragment(new zt0(0, t6bVar.getUserConfig().e()));
                        return;
                    default:
                        t6bVar.P0();
                        return;
                }
            }
        });
        this.q0.addView(this.n0, j0f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout3, j0f.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        b61 b61Var4 = new b61(this.resourceProvider, getParentActivity(), false);
        this.s0 = b61Var4;
        b61Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new no2(2131231898, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) ag6.M0(2131743807, null));
        this.s0.i(spannableStringBuilder3, false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final t6b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                t6b t6bVar = this.b;
                switch (b) {
                    case 0:
                        t6bVar.presentFragment(new zt0(0, t6bVar.getUserConfig().e()));
                        return;
                    default:
                        t6bVar.P0();
                        return;
                }
            }
        });
        this.j0.addView(this.s0, j0f.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        p1();
        wb wbVar = this.v0;
        if (wbVar != null) {
            wbVar.O(false);
        }
        ju0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = ju0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (tL_starsRevenueStatus = h.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
            z2 = false;
        }
        q1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.y3;
        int i4 = rt7.D3;
        int i5 = rt7.C3;
        if (i == i5 || i == i4 || i == i3) {
            o1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            u0();
            wb wbVar = this.v0;
            if (wbVar != null) {
                wbVar.O(true);
            }
            h0();
        } else if (i == i5) {
            o4b v = o4b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                u0();
                wb wbVar2 = this.v0;
                if (wbVar2 != null) {
                    wbVar2.O(false);
                }
                h0();
            }
        } else if (i == i4) {
            wb wbVar3 = this.v0;
            if (wbVar3 != null) {
                wbVar3.O(true);
            }
        } else if (i == rt7.B3) {
            p1();
        } else if (i == rt7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            p1();
        }
    }

    @Override
    public final void h0() {
        tra traVar;
        o1("RESTORE_BEFORE");
        super.h0();
        if (this.f0 && (traVar = this.V) != null && this.b0 != -1) {
            traVar.a();
        }
        this.f0 = false;
        o1("RESTORE_AFTER");
    }

    @Override
    public final void i0() {
        this.s.addView(this.V, j0f.c(-1.0f, -1));
        this.V.v(this.c, new s4b(this, (byte) 3));
        tra traVar = this.V;
        s6b s6bVar = this.U;
        traVar.y(s6bVar, s6bVar.b, new rla((byte) 15));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(j0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        E0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        tra traVar = this.V;
        if (traVar == null || motionEvent == null || traVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final yd9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new zo8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.v0 = wbVar;
        wbVar.r = false;
        return wbVar;
    }

    @Override
    public final g96 l0(Context context) {
        tra traVar = this.V;
        traVar.getClass();
        return new eh2((Object) traVar, (byte) 5);
    }

    @Override
    public final k2b m0() {
        return new y5b(getParentActivity(), 75, 1);
    }

    @Override
    public final View o0(Context context) {
        throw null;
    }

    public final void o1(String str) {
        boolean z;
        int top;
        if (this.V != null) {
            StringBuilder p = xq8.p("Stars event=", str, " row=");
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
            fx8 fx8Var = this.W;
            int i = 0;
            if (fx8Var != null && fx8Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            fx8 fx8Var2 = this.W;
            if (fx8Var2 == null) {
                top = 0;
            } else {
                top = fx8Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            fx8 fx8Var3 = this.W;
            if (fx8Var3 != null) {
                i = fx8Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            tra traVar = this.V;
            if (!traVar.a) {
                return;
            }
            traVar.b = Math.max(traVar.b, 30);
            traVar.f(str, null, 0, 0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        rt7.f(this.currentAccount).b(this, rt7.y3);
        rt7.f(this.currentAccount).b(this, rt7.B3);
        rt7.f(this.currentAccount).b(this, rt7.C3);
        rt7.f(this.currentAccount).b(this, rt7.D3);
        rt7.f(this.currentAccount).b(this, rt7.F3);
        o4b.v(this.currentAccount, false).Q(true);
        o4b.v(this.currentAccount, false).P();
        o4b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        td9 td9Var = this.c;
        if (td9Var != null) {
            td9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, rt7.y3);
        rt7.f(this.currentAccount).n(this, rt7.B3);
        rt7.f(this.currentAccount).n(this, rt7.C3);
        rt7.f(this.currentAccount).n(this, rt7.D3);
        rt7.f(this.currentAccount).n(this, rt7.F3);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        E0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        jw4 jw4Var = this.T;
        if (jw4Var != null) {
            jw4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        jw4 jw4Var = this.T;
        if (jw4Var != null) {
            jw4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    public final void p1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        o4b v = o4b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) H0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        b61 b61Var = this.p0;
        if (v.m().amount > 0) {
            i = 2131744748;
        } else {
            i = 2131744749;
        }
        b61Var.i(ag6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = ju0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        q1(z, true);
    }

    @Override
    public final float q0() {
        td9 td9Var = this.c;
        if (td9Var == null) {
            return 0.0f;
        }
        return td9Var.getY();
    }

    public final void q1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.u0 = z;
        k66 k66Var = this.o0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            k66Var.setVisibility(0);
            this.q0.setVisibility(0);
            ViewPropertyAnimator animate = this.o0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final t6b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    t6b t6bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                t6bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                t6bVar.q0.setVisibility(8);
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
                public final t6b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    t6b t6bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                t6bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                t6bVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        k66Var.animate().cancel();
        this.q0.animate().cancel();
        zvb zvbVar = this.q0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        zvbVar.setAlpha(f);
        k66 k66Var2 = this.o0;
        if (z) {
            f3 = 0.0f;
        }
        k66Var2.setAlpha(f3);
        zvb zvbVar2 = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        zvbVar2.setVisibility(i);
        k66 k66Var3 = this.o0;
        if (z) {
            i2 = 8;
        }
        k66Var3.setVisibility(i2);
    }

    @Override
    public final View r0() {
        return this.V;
    }

    public final void r1() {
        if (this.X == null) {
            return;
        }
        int M = pl.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        s1();
    }

    @Override
    public final void s0(boolean z) {
        dn0 dn0Var = this.a0;
        if (dn0Var != null && dn0Var.f != z) {
            dn0Var.a(z, true);
        }
    }

    public final void s1() {
        float f;
        View view = this.X;
        if (view == null) {
            return;
        }
        dn0 dn0Var = this.Y;
        float f2 = 0.0f;
        if (dn0Var == null) {
            f = 0.0f;
        } else {
            f = dn0Var.e;
        }
        dn0 dn0Var2 = this.Z;
        if (dn0Var2 != null) {
            f2 = dn0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * pl.M(44.0f)));
    }

    @Override
    public final void u0() {
        boolean z;
        o1("SAVE_BEFORE");
        super.u0();
        tra traVar = this.V;
        if (traVar != null && traVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        td9 td9Var = this.c;
        if (td9Var != null && this.Q >= 0) {
            this.R -= td9Var.getPaddingTop();
        }
        o1("SAVE_AFTER");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
