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
public final class h2b extends e35 implements kp7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public ku4 T;
    public g2b U;
    public rna V;
    public fi9 W;
    public View X;
    public fn0 Y;
    public fn0 Z;
    public fn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public fi9 h0;
    public xk4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public jo l0;
    public TextView m0;
    public c61 n0;
    public a46 o0;
    public c61 p0;
    public qrb q0;
    public c61 r0;
    public c61 s0;
    public boolean t0;
    public boolean u0;
    public wb v0;
    public int b0 = -1;
    public final mma g0 = new mma(this, (byte) 13);

    public h2b() {
        this.N = true;
    }

    public static void C0(hmb hmbVar, int i, TL_stars.StarGift starGift, wqb wqbVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((emb) hmbVar.g(nd6.M0(2131750229, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        xc6 xc6Var = new xc6(textView, hm.L(90.0f), 0, wqbVar);
        xc6Var.a(brb.p1(0.21f, textView.getPaint().getColor()), brb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(xc6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final e0b v = e0b.v(i, false);
            final long j = starGift.id;
            final kk9 kk9Var = new kk9(textView, (byte) 12);
            final boolean[] zArr = {false};
            final kp7[] kp7VarArr = {new kp7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    e0b e0bVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = op7.G3) && (G = (e0bVar = e0b.this).G(j)) != null) {
                        zArr2[0] = true;
                        op7.f(e0bVar.a).n(kp7VarArr[0], i4);
                        kk9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            op7 f = op7.f(i2);
            kp7 kp7Var = kp7VarArr[0];
            int i3 = op7.G3;
            f.a(kp7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                op7.f(i2).n(kp7VarArr[0], i3);
                kk9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = nd6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = nd6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(nd6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = nd6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = nd6.K("Gift2Availability4Value", i4, ',', nd6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void D0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new m1b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) str.concat(nd6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(nd6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(nd6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(nd6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(nd6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + hm.o0((int) Math.abs(j2), 0)));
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
            spannableStringBuilder.append((CharSequence) str.concat(nd6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.M0(2131744709, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) nd6.H(',', "Stars", (int) j));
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
        return str.concat(nd6.E(Math.abs(j / 1000000000), ','));
    }

    public static String L0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return nd6.M0(2131744557, null);
        }
        if (starsTransaction.posts_search) {
            return nd6.M0(2131744561, null);
        }
        if (starsTransaction.premium_gift) {
            return nd6.M0(2131744560, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744569;
            } else {
                i5 = 2131744570;
            }
            return nd6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return nd6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return nd6.M0(2131744584, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return nd6.M0(2131744829, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return nd6.a0(null, null, 2131744786, cc.J0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return nd6.M0(2131749844, null);
                }
                boolean z2 = starsTransaction.refund;
                boolean z3 = starsTransaction.stargift_auction_bid;
                if (z2) {
                    if (z3) {
                        i4 = 2131749843;
                    } else if (starsAmount.amount > 0) {
                        if (starsTransaction.stargift_upgrade) {
                            i4 = 2131749840;
                        } else {
                            i4 = 2131749841;
                        }
                    } else {
                        i4 = 2131749842;
                    }
                    return nd6.M0(i4, null);
                }
                if (z3) {
                    i3 = 2131749846;
                } else if (starsAmount.amount > 0) {
                    i3 = 2131749845;
                } else if (starsTransaction.stargift_upgrade) {
                    i3 = 2131749837;
                } else {
                    i3 = 2131749838;
                }
                return nd6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return nd6.M0(2131744788, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return nd6.M0(2131744718, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744727;
                if (starsTransaction.sent_by != null) {
                    if (nec.D(ye7.t1(i).Y1(Long.valueOf(fh3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744726;
                    }
                    return nd6.M0(i8, null);
                }
                return nd6.M0(2131744727, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = fh3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = aec.t0;
                if (i9 >= 0) {
                    return nec.r(ye7.t1(i10).Y1(Long.valueOf(n)));
                }
                TLRPC.Chat N0 = ye7.t1(i10).N0(Long.valueOf(-n));
                if (N0 == null) {
                    return "";
                }
                return N0.title;
            }
            TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                if (!z) {
                    boolean z4 = starsTransaction.refund;
                    TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                    if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                        i2 = 2131744576;
                        return nd6.M0(i2, null);
                    }
                }
                i2 = 2131744546;
                return nd6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return nd6.M0(2131744586, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return nd6.M0(2131744587, null);
                }
                return nd6.M0(2131744548, null);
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
        do2 do2Var = new do2(2131231057, 0);
        do2Var.d = false;
        do2Var.r = 0.0f;
        do2Var.s = f2;
        do2Var.H = f3;
        do2Var.I = f;
        do2Var.J = f;
        spannableString.setSpan(do2Var, 0, spannableString.length() - 1, 33);
        hm.I2(spannableStringBuilder, "💎", "💎️");
        hm.I2(spannableStringBuilder, "💎", "💎 ");
        hm.I2(spannableStringBuilder, spannableString, "💎");
        hm.I2(spannableStringBuilder, "XTR", "XTR ");
        hm.I2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder T0(CharSequence charSequence) {
        return U0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, float f, do2[] do2VarArr) {
        return Y0(false, charSequence, f, do2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, boolean z) {
        return X0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder W0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return X0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, do2[] do2VarArr) {
        return Y0(z, charSequence, f, do2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, do2[] do2VarArr, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        do2 do2Var;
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
        if (do2VarArr == null || (do2Var = do2VarArr[0]) == null) {
            if (z) {
                i = 2131231962;
            } else {
                i = 2131232313;
            }
            do2Var = new do2(i, 0);
            if (do2VarArr != null) {
                do2VarArr[0] = do2Var;
            }
        }
        do2Var.r = 0.0f;
        do2Var.s = f2;
        do2Var.H = f3;
        if (z) {
            do2Var.d = false;
            float f4 = f * 0.2f;
            do2Var.I = f4;
            do2Var.J = f4;
        } else {
            do2Var.I = f;
            do2Var.J = f;
        }
        spannableString.setSpan(do2Var, 0, spannableString.length() - 1, 33);
        hm.I2(spannableStringBuilder, "⭐", "⭐️");
        hm.I2(spannableStringBuilder, "⭐", "⭐ ");
        hm.I2(spannableStringBuilder, spannableString, "⭐");
        hm.I2(spannableStringBuilder, "XTR", "XTR ");
        hm.I2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(boolean z, String str, do2[] do2VarArr) {
        do2 do2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (do2VarArr == null || (do2Var = do2VarArr[0]) == null) {
            if (z) {
                i = 2131231962;
            } else {
                i = 2131232313;
            }
            do2Var = new do2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            do2Var.I = f;
            do2Var.J = f;
        }
        if (z) {
            do2Var.d = false;
        }
        if (do2VarArr != null) {
            do2VarArr[0] = do2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(do2Var, 0, spannableString.length() - 1, 33);
        hm.I2(spannableStringBuilder, "⭐", "⭐️");
        hm.I2(spannableStringBuilder, "⭐", "⭐ ");
        hm.I2(spannableStringBuilder, spannableString, "⭐");
        hm.I2(spannableStringBuilder, "XTR", "XTR ");
        hm.I2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(TL_stars.StarsAmount starsAmount, String str, do2[] do2VarArr) {
        return b1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, do2VarArr);
    }

    public static android.text.SpannableStringBuilder b1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.do2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h2b.b1(boolean, java.lang.CharSequence, float, do2[]):android.text.SpannableStringBuilder");
    }

    public static a1b c1(df0 df0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final nl3 nl3Var = new nl3(z, i2, str, imageReceiver, new boolean[1]);
        nl3Var.run();
        op7 f = op7.f(i2);
        if (z) {
            i = op7.Y2;
        } else {
            i = op7.X2;
        }
        return new a1b(f.h(df0Var, i, new rfc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                nl3 nl3Var2 = nl3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        nl3Var2.run();
                        return;
                    default:
                        nl3Var2.run();
                        return;
                }
            }
        }), op7.f(i2).h(df0Var, op7.y0, new rfc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                nl3 nl3Var2 = nl3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        nl3Var2.run();
                        return;
                    default:
                        nl3Var2.run();
                        return;
                }
            }
        }), (byte) 0);
    }

    public static void d1(df0 df0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        c1(df0Var, imageReceiver, str, false);
    }

    public static void e1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize w = ad4.w(document.thumbs, i, false, null, false);
        imageReceiver.Z(ep5.b(document), te4.m(i, i, "_"), ep5.c(w, document), te4.m(i, i, "_"), sq3.d(document.thumbs, brb.a7, 0.35f, false), 0L, null, null, 0);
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

    public static a1b g1(df0 df0Var, ImageReceiver imageReceiver, int i) {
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
        return c1(df0Var, imageReceiver, str, false);
    }

    public static void h1(df0 df0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        c1(df0Var, imageReceiver, str, true);
    }

    public static void i1(Context context, int i, long j, TL_stories.Boost boost, wqb wqbVar) {
        int i2;
        if (context == null) {
            return;
        }
        my0 h = mk9.h(1, wqbVar, context, false);
        LinearLayout j2 = mk9.j(context, 1);
        j2.setPadding(0, hm.L(20.0f), 0, hm.L(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, dve.t(-1, 150, 7, 0, 0, 0, 10));
        o1b o1bVar = new o1b(context, 70, 0);
        frameLayout.addView(o1bVar, dve.c(-1.0f, -1));
        ku4 ku4Var = new ku4(context, 1, 2);
        au4 au4Var = ku4Var.b;
        au4Var.z = brb.Wk;
        au4Var.A = brb.Xk;
        au4Var.b();
        ku4Var.setStarParticlesView(o1bVar);
        frameLayout.addView(ku4Var, dve.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ku4Var.setPaused(false);
        TextView textView = new TextView(context);
        te4.w(textView, brb.j5, wqbVar, 1, 20.0f);
        textView.setGravity(17);
        my0[] my0VarArr = new my0[1];
        textView.setText(nd6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = um8.m(j2, textView, dve.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(brb.b0(hm.L(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(hm.L(4.0f), 0, hm.L(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(hm.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(nd6.H(' ', "BoostingBoostsCount", i3)));
        do2 do2Var = new do2(2131231933, 2);
        do2Var.r = 0.0f;
        do2Var.s = hm.L(0.66f);
        spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        j2.addView(m, dve.t(-2, 20, 17, 20, 4, 20, 4));
        hmb hmbVar = new hmb(context, wqbVar);
        hmbVar.o(nd6.M0(2131753588, null), i, j, new m0b(my0VarArr, j, (byte) 6));
        hmbVar.g(nd6.M0(2131753587, null), nd6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = nd6.M0(2131753576, null);
            String M02 = nd6.M0(2131753575, null);
            i2 = 1;
            as6 as6Var = new as6(my0VarArr, j, boost, (byte) 28);
            my0VarArr = my0VarArr;
            hmbVar.j(M0, M02, as6Var);
        } else {
            i2 = 1;
        }
        String M03 = nd6.M0(2131753623, null);
        String format = nd6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = nd6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        hmbVar.g(M03, nd6.a0(null, null, 2131742382, objArr), null, null);
        String M04 = nd6.M0(2131753568, null);
        String format3 = nd6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = nd6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        hmbVar.g(M04, nd6.a0(null, null, 2131742382, objArr2), null, null);
        j2.addView(hmbVar, dve.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        n86 n86Var = new n86(context, wqbVar);
        asb.X(n86Var, brb.z6, wqbVar);
        asb.G(n86Var, brb.Xc, wqbVar);
        n86Var.setTextSize(i2, 14.0f);
        n86Var.setText(hm.N2(nd6.M0(2131744551, null), -1, 0, new xg1(context, (byte) 17), null));
        n86Var.setGravity(17);
        j2.addView(n86Var, dve.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        c61 c61Var = new c61(wqbVar, context, true);
        c61Var.i(nd6.M0(2131747526, null), false, true);
        c61Var.setOnClickListener(new g5(my0VarArr, (byte) 5));
        j2.addView(c61Var, dve.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.O = j2;
        my0VarArr[0] = h;
        h.T0 = false;
        h.J();
        e S = LaunchActivity.S();
        if (!hm.O1() && !hm.s1(S)) {
            my0VarArr[0].Y(S);
        }
        ku4Var.setPaused(false);
        my0VarArr[0].show();
        my0VarArr[0].n(new mma(ku4Var, (byte) 14));
    }

    public static z6a j1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, kfc kfcVar, wqb wqbVar) {
        ok resellAmount;
        pk pkVar = pk.a;
        if (tL_starGiftUnique == null) {
            resellAmount = ok.h(ye7.t1(i).m4.o.f(), pkVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(pk.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(pkVar);
        }
        z6a z6aVar = new z6a(context, wqbVar, i, resellAmount, new xt9(kfcVar, r8, (byte) 13));
        z6a[] z6aVarArr = {z6aVar};
        z6aVar.show();
        return z6aVarArr[0];
    }

    public static void k1(Context context, long j, boolean z, final kfc kfcVar, wqb wqbVar) {
        int i;
        int i2;
        CharSequence l;
        my0[] my0VarArr;
        long j2;
        boolean z2 = false;
        my0 h = mk9.h(1, wqbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(hm.o());
        c61 c61Var = null;
        textView.setText(nd6.M0(2131747427, null));
        textView.setTextSize(1, 20.0f);
        int i3 = brb.G6;
        asb.X(textView, i3, wqbVar);
        linearLayout.addView(textView, dve.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        qw7 qw7Var = new qw7(context, wqbVar);
        qw7Var.setForceForceUseCenter(true);
        qw7Var.setText(nd6.M0(2131747428, null));
        qw7Var.setLeftPadding(hm.L(36.0f));
        asb.X(editTextBoldCursor, i3, wqbVar);
        editTextBoldCursor.setCursorSize(hm.L(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int L = hm.L(16.0f);
        editTextBoldCursor.setPadding(hm.L(6.0f), L, L, L);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        asb.C(editTextBoldCursor, brb.lg, wqbVar);
        asb.l(editTextBoldCursor, 36, brb.mg, wqbVar);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new ru0(qw7Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232776);
        linearLayout2.addView(imageView, dve.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, dve.p(-1, -2, 1.0f, 119));
        qw7Var.e(editTextBoldCursor);
        qw7Var.addView(linearLayout2, dve.e(-1, -2, 48));
        linearLayout.addView(qw7Var, dve.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        asb.X(textView2, brb.A6, null);
        qw7Var.addView(textView2, dve.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        n86 n86Var = new n86(context, null);
        n86Var.setText(hm.D2(hm.N2(nd6.M0(2131747430, null), -1, 0, new xg1(context, (byte) 18), null), true));
        n86Var.setTextSize(1, 12.0f);
        asb.X(n86Var, brb.z6, wqbVar);
        asb.G(n86Var, brb.Xc, wqbVar);
        linearLayout.addView(n86Var, dve.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final c61 i4 = yqb.i(24, wqbVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747426;
        } else {
            i2 = 2131747432;
        }
        i4.i(nd6.M0(i2, null), false, true);
        linearLayout.addView(i4, dve.o(-1, 48));
        if (i5 > 0 && z) {
            c61 i6 = yqb.i(24, wqbVar, context, false);
            i6.i(nd6.M0(2131747431, null), false, false);
            linearLayout.addView(i6, dve.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            c61Var = i6;
        }
        h.O = linearLayout;
        final my0[] my0VarArr2 = {h};
        if (i5 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new n1b(editTextBoldCursor, qw7Var, j, z, i4, textView2));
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
                kfcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new v0b(editTextBoldCursor2, my0VarArr2, (byte) 1));
                return true;
            }
        });
        t0b t0bVar = new t0b(zArr, kfcVar, editTextBoldCursor, i4, my0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i4.setOnClickListener(t0bVar);
        if (c61Var != null) {
            c61 c61Var2 = c61Var;
            t0b t0bVar2 = new t0b(zArr, kfcVar, c61Var2, editTextBoldCursor2, my0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            my0VarArr = my0VarArr2;
            c61Var2.setOnClickListener(t0bVar2);
        } else {
            my0VarArr = my0VarArr2;
        }
        my0VarArr[0].J();
        my0VarArr[0].setOnDismissListener(new jf4(editTextBoldCursor2, (byte) 3));
        my0VarArr[0].show();
        e Q = LaunchActivity.Q();
        if (Q instanceof zv1) {
            z2 = ((zv1) Q).fa();
        }
        v0b v0bVar = new v0b(my0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        hm.d3(v0bVar, j2);
    }

    public static defpackage.my0 l1(final android.content.Context r61, final boolean r62, final long r63, final int r65, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r66, final defpackage.wqb r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h2b.l1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, wqb):my0");
    }

    public static void m1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, wqb wqbVar) {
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
        l1(activity, false, 0L, i, starsTransaction, wqbVar);
    }

    public static void n1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, wqb wqbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = ye7.t1(i).z1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        l1(context, false, 0L, i, starsTransaction, wqbVar);
    }

    public static CharSequence t1(CharSequence charSequence, boolean z) {
        do2[] do2VarArr;
        tgc c;
        if (z && (charSequence instanceof Spanned)) {
            for (do2 do2Var : (do2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), do2.class)) {
                Drawable drawable = do2Var.c;
                if (drawable != null && !(drawable instanceof tgc) && (c = tgc.c(a.b.getResources(), 2131231963, null)) != null) {
                    c.setBounds(do2Var.c.getBounds());
                    do2Var.c = c;
                    do2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void E0() {
        r1();
        u99 u99Var = this.c;
        if (u99Var != null && this.V != null && u99Var.getLayoutParams() != null) {
            int y = b10.y(48.0f, this.c0, -hm.L(8.0f));
            int y2 = b10.y(48.0f, this.d0, -hm.L(8.0f));
            hm.v3(this.c, 0, y, 0, y2);
            u99 u99Var2 = this.c;
            int i = -y;
            u99Var2.setPadding(u99Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void F0(ArrayList arrayList, ncc nccVar) {
        boolean z;
        u99 u99Var;
        int i;
        o1("FILL_BEFORE");
        rna rnaVar = this.V;
        if (rnaVar != null && rnaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        e0b v = e0b.v(this.currentAccount, false);
        ebc ebcVar = new ebc(-2);
        ebcVar.c = (tb) super.o0(getParentActivity());
        arrayList.add(ebcVar);
        arrayList.add(ebc.k(this.j0));
        c61 c61Var = this.s0;
        if (c61Var != null) {
            if (getMessagesController().m4.E2.f) {
                i = 0;
            } else {
                i = 8;
            }
            c61Var.setVisibility(i);
        }
        arrayList.add(ebc.C(null));
        if (getMessagesController().m4.K2.f) {
            arrayList.add(yb.i(-4, getThemedColor(brb.lk), ja2.b0(nd6.M0(2131743389, null)), nd6.M0(2131743390, null)));
            arrayList.add(ebc.C(null));
        }
        if (v.e && !v.v.isEmpty()) {
            bq1.o(2131744828, null, arrayList);
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = z1b.b;
                ebc K = ebc.K(z1b.class);
                K.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(K);
            }
            if (v.x) {
                arrayList.add(ebc.q(arrayList.size(), 33));
            } else if (!v.y) {
                ebc c = ebc.c(-3, 2131230872, nd6.M0(2131744827, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(ebc.C(null));
        }
        boolean K2 = v.K(0);
        this.t0 = K2;
        if (K2) {
            this.b0 = arrayList.size();
            arrayList.add(ebc.n(this.W, -2));
            if (z && (u99Var = this.c) != null) {
                u99Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(ebc.m(this.h0));
        }
        o1("FILL_AFTER");
    }

    public final void M0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h2b.M0(int):void");
    }

    public final void N0(Context context) {
        if (ye7.t1(this.currentAccount).y2()) {
            i5.b(this.currentAccount);
        } else {
            new y1b(context, this.resourceProvider).show();
        }
    }

    public final void O0(Context context) {
        new y1b(context, this.resourceProvider).show();
    }

    public final void P0() {
        e0b.v(this.currentAccount, false).r();
        uy4.g1(true, pk0.a(this.currentAccount).b());
    }

    public final void Q0(ebc ebcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                d41.b0(this).I(2131624221, nd6.M0(2131744784, null), hm.S2(nd6.G((int) ebcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                e0b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                d41.b0(this).Q(2131624012, 36, nd6.a0(null, null, 2131743501, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i;
        this.H = false;
        this.F = hm.L(238.0f);
        rna rnaVar = new rna(context);
        this.V = rnaVar;
        boolean z2 = true;
        rnaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            qm5 qm5Var = this.parentLayout;
            if (qm5Var != null && ((ActionBarLayout) qm5Var).T0) {
                i = 0;
            } else {
                i = hm.m;
            }
            this.c0 = i;
            this.d0 = hm.n;
        }
        this.V.setGeometry(new dr8(this, (byte) 19));
        this.V.A(-b10.y(48.0f, this.c0, -hm.L(8.0f)), -b10.y(48.0f, this.d0, -hm.L(8.0f)));
        rna rnaVar2 = this.V;
        rnaVar2.getClass();
        this.W = new fi9((byte) 7, context, rnaVar2);
        this.U = new g2b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new fi9((byte) 9, context, this);
        super.createView(context);
        d35 d35Var = this.s;
        getBaseSimpleGlass().h(d35Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new eh0(this, new e1b(d35Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.U.d;
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        rna rnaVar3 = this.V;
        rnaVar3.addView(this.X, rnaVar3.indexOfChild(frameLayout), dve.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().a(this.X));
        i0b i0bVar = new i0b(this, (byte) 0);
        r53 r53Var = r53.h;
        fn0 fn0Var = new fn0(0, i0bVar, r53Var, 380L, false);
        this.Y = fn0Var;
        this.Z = new fn0(1, new i0b(this, (byte) 1), r53Var, 380L, false);
        this.a0 = new fn0(2, new i0b(this, (byte) 2), r53Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.z()) {
            z = false;
        } else {
            z = true;
        }
        fn0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new ur7(this, (byte) 27));
        r1();
        jm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(swd.l(this.resourceProvider));
        c.r(hm.L(9.66f));
        c.s(hm.L(18.0f));
        frameLayout.setBackground(c);
        qm5 qm5Var2 = this.parentLayout;
        if (qm5Var2 != null && ((ActionBarLayout) qm5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231245);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        frameLayout2.setClickable(true);
        ku4 ku4Var = new ku4(context, 1, 2);
        this.T = ku4Var;
        au4 au4Var = ku4Var.b;
        au4Var.z = brb.Wk;
        au4Var.A = brb.Xk;
        au4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, dve.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        j0(nd6.M0(2131743836, null), hm.D2(hm.N2(nd6.M0(2131743833, null), -1, 0, new xg1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53Var);
        hd3Var.n(350L);
        this.c.setItemAnimator(hd3Var);
        this.c.setOnItemClickListener(new u59(this, (byte) 12));
        xk4 xk4Var = new xk4(getParentActivity());
        this.i0 = xk4Var;
        this.s.addView(xk4Var, dve.c(-1.0f, -1));
        e0b v = e0b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, hm.L(24.0f), 0, hm.L(10.0f));
        jo joVar = new jo(getParentActivity(), false, true, false);
        this.l0 = joVar;
        joVar.setTypeface(hm.o());
        this.l0.setTextSize(hm.L(32.0f));
        this.l0.setGravity(17);
        asb.U(this.l0, brb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        mp5 mp5Var = new mp5(42.0f, this.currentAccount, this.l0);
        q49 q49Var = new q49(2131624212, hm.L(42.0f), hm.L(42.0f));
        ImageReceiver imageReceiver = mp5Var.b;
        imageReceiver.g0(q49Var);
        imageReceiver.M(2);
        mp5Var.f = false;
        mp5Var.h = -hm.L(3.0f);
        this.k0.setSpan(mp5Var, 0, 1, 33);
        this.j0.addView(this.l0, dve.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(nd6.M0(2131742389, null));
        asb.X(this.m0, brb.z6, this.resourceProvider);
        this.j0.addView(this.m0, dve.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        a46 a46Var = new a46((byte) 27, getParentActivity(), this);
        this.o0 = a46Var;
        frameLayout3.addView(a46Var);
        c61 c61Var = new c61(this.resourceProvider, getParentActivity(), true);
        this.p0 = c61Var;
        c61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) {
            public final h2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                h2b h2bVar = this.b;
                switch (b) {
                    case 0:
                        h2bVar.N0(context2);
                        return;
                    default:
                        h2bVar.O0(context2);
                        return;
                }
            }
        });
        this.o0.addView(this.p0, dve.e(-1, 48, 119));
        qrb qrbVar = new qrb((byte) 19, getParentActivity(), this);
        this.q0 = qrbVar;
        frameLayout3.addView(qrbVar);
        c61 c61Var2 = new c61(this.resourceProvider, getParentActivity(), true);
        this.r0 = c61Var2;
        c61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new do2(2131231982, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) nd6.M0(2131744590, null));
        this.r0.i(spannableStringBuilder, false, true);
        this.r0.setOnClickListener(new View.OnClickListener(this) {
            public final h2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                h2b h2bVar = this.b;
                switch (b) {
                    case 0:
                        h2bVar.N0(context2);
                        return;
                    default:
                        h2bVar.O0(context2);
                        return;
                }
            }
        });
        this.q0.addView(this.r0, dve.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        c61 c61Var3 = new c61(this.resourceProvider, getParentActivity(), true);
        this.n0 = c61Var3;
        c61Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new do2(2131231978, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) nd6.M0(2131744647, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) {
            public final h2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                h2b h2bVar = this.b;
                switch (b) {
                    case 0:
                        h2bVar.presentFragment(new au0(0, h2bVar.getUserConfig().e()));
                        return;
                    default:
                        h2bVar.P0();
                        return;
                }
            }
        });
        this.q0.addView(this.n0, dve.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout3, dve.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        c61 c61Var4 = new c61(this.resourceProvider, getParentActivity(), false);
        this.s0 = c61Var4;
        c61Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new do2(2131231896, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) nd6.M0(2131743834, null));
        this.s0.i(spannableStringBuilder3, false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final h2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                h2b h2bVar = this.b;
                switch (b) {
                    case 0:
                        h2bVar.presentFragment(new au0(0, h2bVar.getUserConfig().e()));
                        return;
                    default:
                        h2bVar.P0();
                        return;
                }
            }
        });
        this.j0.addView(this.s0, dve.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        p1();
        wb wbVar = this.v0;
        if (wbVar != null) {
            wbVar.O(false);
        }
        ku0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = ku0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (tL_starsRevenueStatus = h.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
            z2 = false;
        }
        q1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.w3;
        int i4 = op7.B3;
        int i5 = op7.A3;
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
            e0b v = e0b.v(this.currentAccount, false);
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
        } else if (i == op7.z3) {
            p1();
        } else if (i == op7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            p1();
        }
    }

    @Override
    public final void h0() {
        rna rnaVar;
        o1("RESTORE_BEFORE");
        super.h0();
        if (this.f0 && (rnaVar = this.V) != null && this.b0 != -1) {
            rnaVar.a();
        }
        this.f0 = false;
        o1("RESTORE_AFTER");
    }

    @Override
    public final void i0() {
        this.s.addView(this.V, dve.c(-1.0f, -1));
        this.V.v(this.c, new i0b(this, (byte) 3));
        rna rnaVar = this.V;
        g2b g2bVar = this.U;
        rnaVar.y(g2bVar, g2bVar.b, new vpa((byte) 6));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(dve.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        E0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        rna rnaVar = this.V;
        if (rnaVar == null || motionEvent == null || rnaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final aa9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new tl8(this, (byte) 24), getResourceProvider(), (byte) 4);
        this.v0 = wbVar;
        wbVar.r = false;
        return wbVar;
    }

    @Override
    public final v66 l0(Context context) {
        rna rnaVar = this.V;
        rnaVar.getClass();
        return new ug2((Object) rnaVar, (byte) 5);
    }

    @Override
    public final zxa m0() {
        return new o1b(getParentActivity(), 75, 1);
    }

    @Override
    public final View o0(Context context) {
        throw null;
    }

    public final void o1(String str) {
        boolean z;
        int top;
        if (this.V != null) {
            StringBuilder p = um8.p("Stars event=", str, " row=");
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
            fi9 fi9Var = this.W;
            int i = 0;
            if (fi9Var != null && fi9Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            fi9 fi9Var2 = this.W;
            if (fi9Var2 == null) {
                top = 0;
            } else {
                top = fi9Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            fi9 fi9Var3 = this.W;
            if (fi9Var3 != null) {
                i = fi9Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            rna rnaVar = this.V;
            if (!rnaVar.a) {
                return;
            }
            rnaVar.b = Math.max(rnaVar.b, 30);
            rnaVar.f(str, null, 0, 0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.w3);
        op7.f(this.currentAccount).b(this, op7.z3);
        op7.f(this.currentAccount).b(this, op7.A3);
        op7.f(this.currentAccount).b(this, op7.B3);
        op7.f(this.currentAccount).b(this, op7.D3);
        e0b.v(this.currentAccount, false).Q(true);
        e0b.v(this.currentAccount, false).P();
        e0b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        u99 u99Var = this.c;
        if (u99Var != null) {
            u99Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.w3);
        op7.f(this.currentAccount).n(this, op7.z3);
        op7.f(this.currentAccount).n(this, op7.A3);
        op7.f(this.currentAccount).n(this, op7.B3);
        op7.f(this.currentAccount).n(this, op7.D3);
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
        ku4 ku4Var = this.T;
        if (ku4Var != null) {
            ku4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ku4 ku4Var = this.T;
        if (ku4Var != null) {
            ku4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    public final void p1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        e0b v = e0b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) H0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        c61 c61Var = this.p0;
        if (v.m().amount > 0) {
            i = 2131744775;
        } else {
            i = 2131744776;
        }
        c61Var.i(nd6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = ku0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        q1(z, true);
    }

    @Override
    public final float q0() {
        u99 u99Var = this.c;
        if (u99Var == null) {
            return 0.0f;
        }
        return u99Var.getY();
    }

    public final void q1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.u0 = z;
        a46 a46Var = this.o0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            a46Var.setVisibility(0);
            this.q0.setVisibility(0);
            ViewPropertyAnimator animate = this.o0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final h2b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    h2b h2bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                h2bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                h2bVar.q0.setVisibility(8);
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
                public final h2b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    h2b h2bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                h2bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                h2bVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        a46Var.animate().cancel();
        this.q0.animate().cancel();
        qrb qrbVar = this.q0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        qrbVar.setAlpha(f);
        a46 a46Var2 = this.o0;
        if (z) {
            f3 = 0.0f;
        }
        a46Var2.setAlpha(f3);
        qrb qrbVar2 = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        qrbVar2.setVisibility(i);
        a46 a46Var3 = this.o0;
        if (z) {
            i2 = 8;
        }
        a46Var3.setVisibility(i2);
    }

    @Override
    public final View r0() {
        return this.V;
    }

    public final void r1() {
        if (this.X == null) {
            return;
        }
        int L = hm.L(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != L) {
            layoutParams.height = L;
            this.X.setLayoutParams(layoutParams);
        }
        s1();
    }

    @Override
    public final void s0(boolean z) {
        fn0 fn0Var = this.a0;
        if (fn0Var != null && fn0Var.f != z) {
            fn0Var.a(z, true);
        }
    }

    public final void s1() {
        float f;
        View view = this.X;
        if (view == null) {
            return;
        }
        fn0 fn0Var = this.Y;
        float f2 = 0.0f;
        if (fn0Var == null) {
            f = 0.0f;
        } else {
            f = fn0Var.e;
        }
        fn0 fn0Var2 = this.Z;
        if (fn0Var2 != null) {
            f2 = fn0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * hm.L(44.0f)));
    }

    @Override
    public final void u0() {
        boolean z;
        o1("SAVE_BEFORE");
        super.u0();
        rna rnaVar = this.V;
        if (rnaVar != null && rnaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        u99 u99Var = this.c;
        if (u99Var != null && this.Q >= 0) {
            this.R -= u99Var.getPaddingTop();
        }
        o1("SAVE_AFTER");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
