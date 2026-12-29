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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class l9b extends z85 implements ax7 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public ly4 W;
    public k9b X;
    public fua Y;
    public vv8 Z;
    public View a0;
    public fo0 b0;
    public fo0 c0;
    public fo0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public vv8 k0;
    public mo4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public vo o0;
    public TextView p0;
    public w61 q0;
    public c3b r0;
    public w61 s0;
    public mme t0;
    public w61 u0;
    public w61 v0;
    public boolean w0;
    public boolean x0;
    public xb y0;
    public int e0 = -1;
    public final qwa j0 = new qwa(this, (byte) 11);

    public l9b() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        to2[] to2VarArr;
        wcf c;
        if (z && (charSequence instanceof Spanned)) {
            for (to2 to2Var : (to2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), to2.class)) {
                Drawable drawable = to2Var.c;
                if (drawable != null && !(drawable instanceof wcf) && (c = wcf.c(a.b.getResources(), 2131231972, null)) != null) {
                    c.setBounds(to2Var.c.getBounds());
                    to2Var.c = c;
                    to2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(jhe jheVar, int i, TL_stars.StarGift starGift, ule uleVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((ghe) jheVar.g(fj6.M0(2131750180, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        xh6 xh6Var = new xh6(textView, nm.M(90.0f), 0, uleVar);
        xh6Var.a(yle.q1(0.21f, textView.getPaint().getColor()), yle.q1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(xh6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final h7b v = h7b.v(i, false);
            final long j = starGift.id;
            final fq9 fq9Var = new fq9(textView, (byte) 16);
            final boolean[] zArr = {false};
            final ax7[] ax7VarArr = {new ax7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    h7b h7bVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = ex7.L3) && (G = (h7bVar = h7b.this).G(j)) != null) {
                        zArr2[0] = true;
                        ex7.f(h7bVar.a).n(ax7VarArr[0], i4);
                        fq9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            ex7 f = ex7.f(i2);
            ax7 ax7Var = ax7VarArr[0];
            int i3 = ex7.L3;
            f.a(ax7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                ex7.f(i2).n(ax7VarArr[0], i3);
                fq9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = fj6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = fj6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(fj6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = fj6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = fj6.K("Gift2Availability4Value", i4, ',', fj6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new o8b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder O0(TL_stars.StarsAmount starsAmount) {
        return P0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder P0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (A0 == null) {
            A0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str = "";
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            long j = starsAmount.amount;
            if (j % 1000000000 != 0) {
                String format = A0.format(j / 1.0E9d);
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
                spannableStringBuilder.append((CharSequence) str.concat(fj6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(fj6.E(Math.abs(j3), c)));
                DecimalFormat decimalFormat = A0;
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
                spannableStringBuilder.append((CharSequence) str.concat(fj6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Q0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        boolean z;
        if (A0 == null) {
            A0 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            String format = A0.format(starsAmount.amount / 1.0E9d);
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
                spannableStringBuilder.append((CharSequence) str.concat(fj6.E(Math.abs(j2), c)));
                DecimalFormat decimalFormat = A0;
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
                spannableStringBuilder.append((CharSequence) str.concat(fj6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + nm.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder R0(TL_stars.StarsAmount starsAmount) {
        double d;
        int i;
        String str;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            DecimalFormat decimalFormat = A0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                A0 = decimalFormat;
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
            spannableStringBuilder.append((CharSequence) str.concat(fj6.E(Math.abs(j2), ',')));
            DecimalFormat decimalFormat2 = A0;
            if (decimalFormat2 == null) {
                decimalFormat2 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                A0 = decimalFormat2;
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.M0(2131744504, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) fj6.H(',', "Stars", (int) j));
        return spannableStringBuilder;
    }

    public static String S0(long j) {
        String str;
        DecimalFormat decimalFormat = z0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.####", new DecimalFormatSymbols(Locale.US));
            z0 = decimalFormat;
        }
        if (j % 1000000000 != 0) {
            return decimalFormat.format(j / 1.0E9d);
        }
        if (j < 0) {
            str = "-";
        } else {
            str = "";
        }
        return str.concat(fj6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return fj6.M0(2131744352, null);
        }
        if (starsTransaction.posts_search) {
            return fj6.M0(2131744356, null);
        }
        if (starsTransaction.premium_gift) {
            return fj6.M0(2131744355, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744364;
            } else {
                i5 = 2131744365;
            }
            return fj6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return fj6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return fj6.M0(2131744379, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return fj6.M0(2131744624, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return fj6.a0(null, null, 2131744581, dc.R0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return fj6.M0(2131749796, null);
                }
                boolean z2 = starsTransaction.refund;
                boolean z3 = starsTransaction.stargift_auction_bid;
                if (z2) {
                    if (z3) {
                        i4 = 2131749795;
                    } else if (starsAmount.amount > 0) {
                        if (starsTransaction.stargift_upgrade) {
                            i4 = 2131749792;
                        } else {
                            i4 = 2131749793;
                        }
                    } else {
                        i4 = 2131749794;
                    }
                    return fj6.M0(i4, null);
                }
                if (z3) {
                    i3 = 2131749798;
                } else if (starsAmount.amount > 0) {
                    i3 = 2131749797;
                } else if (starsTransaction.stargift_upgrade) {
                    i3 = 2131749789;
                } else {
                    i3 = 2131749790;
                }
                return fj6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return fj6.M0(2131744583, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return fj6.M0(2131744513, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744522;
                if (starsTransaction.sent_by != null) {
                    if (faf.D(mk7.w1(i).b2(Long.valueOf(gj3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744521;
                    }
                    return fj6.M0(i8, null);
                }
                return fj6.M0(2131744522, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = gj3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = t9f.w0;
                if (i9 >= 0) {
                    return faf.r(mk7.w1(i10).b2(Long.valueOf(n)));
                }
                bxb O0 = mk7.w1(i10).O0(Long.valueOf(-n));
                if (O0 == null) {
                    return "";
                }
                return O0.title;
            }
            ntc ntcVar = starsTransaction.peer;
            if (ntcVar instanceof stc) {
                if (!z) {
                    boolean z4 = starsTransaction.refund;
                    TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                    if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                        i2 = 2131744371;
                        return fj6.M0(i2, null);
                    }
                }
                i2 = 2131744341;
                return fj6.M0(i2, null);
            } else if (ntcVar instanceof utc) {
                return fj6.M0(2131744381, null);
            } else {
                if (ntcVar instanceof qtc) {
                    return fj6.M0(2131744382, null);
                }
                return fj6.M0(2131744343, null);
            }
        }
    }

    public static SpannableStringBuilder Z0(CharSequence charSequence, float f) {
        return a1(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder a1(CharSequence charSequence, float f, float f2, float f3) {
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
        to2 to2Var = new to2(2131231060, 0);
        to2Var.d = false;
        to2Var.r = 0.0f;
        to2Var.s = f2;
        to2Var.K = f3;
        to2Var.L = f;
        to2Var.M = f;
        spannableString.setSpan(to2Var, 0, spannableString.length() - 1, 33);
        nm.N2(spannableStringBuilder, "💎", "💎️");
        nm.N2(spannableStringBuilder, "💎", "💎 ");
        nm.N2(spannableStringBuilder, spannableString, "💎");
        nm.N2(spannableStringBuilder, "XTR", "XTR ");
        nm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(CharSequence charSequence) {
        return c1(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder c1(CharSequence charSequence, float f, to2[] to2VarArr) {
        return g1(false, charSequence, f, to2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder e1(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return f1(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, to2[] to2VarArr) {
        return g1(z, charSequence, f, to2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, to2[] to2VarArr, float f2, float f3, float f4) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        to2 to2Var;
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
        if (to2VarArr == null || (to2Var = to2VarArr[0]) == null) {
            if (z) {
                i = 2131231971;
            } else {
                i = 2131232322;
            }
            to2Var = new to2(i, 0);
            if (to2VarArr != null) {
                to2VarArr[0] = to2Var;
            }
        }
        to2Var.r = f2;
        to2Var.s = f3;
        to2Var.K = f4;
        if (z) {
            to2Var.d = false;
            float f5 = f * 0.2f;
            to2Var.L = f5;
            to2Var.M = f5;
        } else {
            to2Var.L = f;
            to2Var.M = f;
        }
        spannableString.setSpan(to2Var, 0, spannableString.length() - 1, 33);
        nm.N2(spannableStringBuilder, "⭐", "⭐️");
        nm.N2(spannableStringBuilder, "⭐", "⭐ ");
        nm.N2(spannableStringBuilder, spannableString, "⭐");
        nm.N2(spannableStringBuilder, "XTR", "XTR ");
        nm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, to2[] to2VarArr) {
        to2 to2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (to2VarArr == null || (to2Var = to2VarArr[0]) == null) {
            if (z) {
                i = 2131231971;
            } else {
                i = 2131232322;
            }
            to2Var = new to2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            to2Var.L = f;
            to2Var.M = f;
        }
        if (z) {
            to2Var.d = false;
        }
        if (to2VarArr != null) {
            to2VarArr[0] = to2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(to2Var, 0, spannableString.length() - 1, 33);
        nm.N2(spannableStringBuilder, "⭐", "⭐️");
        nm.N2(spannableStringBuilder, "⭐", "⭐ ");
        nm.N2(spannableStringBuilder, spannableString, "⭐");
        nm.N2(spannableStringBuilder, "XTR", "XTR ");
        nm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(TL_stars.StarsAmount starsAmount, String str, to2[] to2VarArr) {
        return j1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, to2VarArr);
    }

    public static android.text.SpannableStringBuilder j1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.to2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l9b.j1(boolean, java.lang.CharSequence, float, to2[]):android.text.SpannableStringBuilder");
    }

    public static d8b k1(cg0 cg0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final nn3 nn3Var = new nn3(z, i2, str, imageReceiver, new boolean[1]);
        nn3Var.run();
        ex7 f = ex7.f(i2);
        if (z) {
            i = ex7.a3;
        } else {
            i = ex7.Z2;
        }
        return new d8b(f.h(cg0Var, i, new ubf() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                nn3 nn3Var2 = nn3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        nn3Var2.run();
                        return;
                    default:
                        nn3Var2.run();
                        return;
                }
            }
        }), ex7.f(i2).h(cg0Var, ex7.A0, new ubf() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                nn3 nn3Var2 = nn3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        nn3Var2.run();
                        return;
                    default:
                        nn3Var2.run();
                        return;
                }
            }
        }), (byte) 0);
    }

    public static void l1(cg0 cg0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        k1(cg0Var, imageReceiver, str, false);
    }

    public static void m1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = pg4.y(document.thumbs, i, false, null, false);
        imageReceiver.X(au5.b(document), sh4.o(i, i, "_"), au5.c(y, document), sh4.o(i, i, "_"), bt3.d(document.thumbs, yle.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static void n1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        TLRPC.Document document;
        if (starGift == null) {
            document = null;
        } else {
            document = starGift.getDocument();
        }
        m1(imageReceiver, document, i);
    }

    public static d8b o1(cg0 cg0Var, ImageReceiver imageReceiver, int i) {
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
        return k1(cg0Var, imageReceiver, str, false);
    }

    public static void p1(cg0 cg0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        k1(cg0Var, imageReceiver, str, true);
    }

    public static void q1(Context context, int i, long j, TL_stories.Boost boost, ule uleVar) {
        int i2;
        if (context == null) {
            return;
        }
        dz0 h = y69.h(1, uleVar, context, false);
        LinearLayout j2 = y69.j(context, 1);
        j2.setPadding(0, nm.M(20.0f), 0, nm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, euh.t(-1, 150, 7, 0, 0, 0, 10));
        r8b r8bVar = new r8b(context, 70, 0);
        frameLayout.addView(r8bVar, euh.c(-1.0f, -1));
        ly4 ly4Var = new ly4(context, 1, 2);
        by4 by4Var = ly4Var.b;
        by4Var.z = yle.Ok;
        by4Var.A = yle.Pk;
        by4Var.b();
        ly4Var.setStarParticlesView(r8bVar);
        frameLayout.addView(ly4Var, euh.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ly4Var.setPaused(false);
        TextView textView = new TextView(context);
        sh4.w(textView, yle.d5, uleVar, 1, 20.0f);
        textView.setGravity(17);
        dz0[] dz0VarArr = new dz0[1];
        textView.setText(fj6.H(' ', "BoostStars", (int) boost.stars));
        TextView l = y69.l(j2, textView, euh.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setBackground(yle.Z(nm.M(20.0f), -6915073));
        l.setTextColor(-1);
        l.setTextSize(1, 11.33f);
        l.setPadding(nm.M(4.0f), 0, nm.M(8.33f), 0);
        l.setGravity(17);
        l.setTypeface(nm.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(fj6.H(' ', "BoostingBoostsCount", i3)));
        to2 to2Var = new to2(2131231941, 2);
        to2Var.r = 0.0f;
        to2Var.s = nm.M(0.66f);
        spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
        l.setText(spannableStringBuilder);
        j2.addView(l, euh.t(-2, 20, 17, 20, 4, 20, 4));
        jhe jheVar = new jhe(context, uleVar);
        jheVar.o(fj6.M0(2131753582, null), i, j, new p7b(dz0VarArr, j, (byte) 6));
        jheVar.g(fj6.M0(2131753581, null), fj6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = fj6.M0(2131753570, null);
            String M02 = fj6.M0(2131753569, null);
            i2 = 1;
            l3a l3aVar = new l3a(dz0VarArr, j, boost, (byte) 4);
            dz0VarArr = dz0VarArr;
            jheVar.j(M0, M02, l3aVar);
        } else {
            i2 = 1;
        }
        String M03 = fj6.M0(2131753617, null);
        String format = fj6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = fj6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        jheVar.g(M03, fj6.a0(null, null, 2131742094, objArr), null, null);
        String M04 = fj6.M0(2131753562, null);
        String format3 = fj6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = fj6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        jheVar.g(M04, fj6.a0(null, null, 2131742094, objArr2), null, null);
        j2.addView(jheVar, euh.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        od6 od6Var = new od6(context, uleVar);
        ane.X(od6Var, yle.t6, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        od6Var.setTextSize(i2, 14.0f);
        od6Var.setText(nm.S2(fj6.M0(2131744346, null), -1, 0, new rh1(context, (byte) 17), null));
        od6Var.setGravity(17);
        j2.addView(od6Var, euh.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.i(fj6.M0(2131747363, null), false, true);
        w61Var.setOnClickListener(new g5(dz0VarArr, (byte) 5));
        j2.addView(w61Var, euh.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.Q = j2;
        dz0VarArr[0] = h;
        h.U0 = false;
        h.D();
        e T = LaunchActivity.T();
        if (!nm.S1() && !nm.w1(T)) {
            dz0VarArr[0].U(T);
        }
        ly4Var.setPaused(false);
        dz0VarArr[0].show();
        dz0VarArr[0].m(new qwa(ly4Var, (byte) 12));
    }

    public static eea r1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, nbf nbfVar, ule uleVar) {
        uk resellAmount;
        vk vkVar = vk.a;
        if (tL_starGiftUnique == null) {
            resellAmount = uk.h(mk7.w1(i).r4.o.f(), vkVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(vk.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(vkVar);
        }
        eea eeaVar = new eea(context, uleVar, i, resellAmount, new yn9(nbfVar, r8, (byte) 20));
        eea[] eeaVarArr = {eeaVar};
        eeaVar.show();
        return eeaVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final nbf nbfVar, ule uleVar) {
        int i;
        int i2;
        CharSequence l;
        dz0[] dz0VarArr;
        long j2;
        boolean z2 = false;
        dz0 h = y69.h(1, uleVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        w61 w61Var = null;
        textView.setText(fj6.M0(2131747264, null));
        textView.setTextSize(1, 20.0f);
        int i3 = yle.A6;
        ane.X(textView, i3, uleVar);
        linearLayout.addView(textView, euh.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        w48 w48Var = new w48(context, uleVar);
        w48Var.setForceForceUseCenter(true);
        w48Var.setText(fj6.M0(2131747265, null));
        w48Var.setLeftPadding(nm.M(36.0f));
        ane.X(editTextBoldCursor, i3, uleVar);
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = nm.M(16.0f);
        editTextBoldCursor.setPadding(nm.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        ane.C(editTextBoldCursor, yle.fg, uleVar);
        ane.l(editTextBoldCursor, 36, yle.gg, uleVar);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new iv0(w48Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout2.addView(imageView, euh.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, euh.p(-1, -2, 1.0f, 119));
        w48Var.e(editTextBoldCursor);
        w48Var.addView(linearLayout2, euh.e(-1, -2, 48));
        linearLayout.addView(w48Var, euh.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        ane.X(textView2, yle.u6, null);
        w48Var.addView(textView2, euh.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        od6 od6Var = new od6(context, null);
        od6Var.setText(nm.I2(nm.S2(fj6.M0(2131747267, null), -1, 0, new rh1(context, (byte) 18), null), true));
        od6Var.setTextSize(1, 12.0f);
        ane.X(od6Var, yle.t6, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        linearLayout.addView(od6Var, euh.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final w61 h2 = mob.h(24, uleVar, context, true);
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 > 0) {
            i2 = 2131747263;
        } else {
            i2 = 2131747269;
        }
        h2.i(fj6.M0(i2, null), false, true);
        linearLayout.addView(h2, euh.o(-1, 48));
        if (i4 > 0 && z) {
            w61 h3 = mob.h(24, uleVar, context, false);
            h3.i(fj6.M0(2131747268, null), false, false);
            linearLayout.addView(h3, euh.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            w61Var = h3;
        }
        h.Q = linearLayout;
        final dz0[] dz0VarArr2 = {h};
        if (i4 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new p8b(editTextBoldCursor, w48Var, j, z, h2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                if (i5 != 5) {
                    return false;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return true;
                }
                zArr2[0] = true;
                h2.setLoading(true);
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                nbfVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new y7b(editTextBoldCursor2, dz0VarArr2, (byte) 1));
                return true;
            }
        });
        w7b w7bVar = new w7b(zArr, nbfVar, editTextBoldCursor, h2, dz0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        h2.setOnClickListener(w7bVar);
        if (w61Var != null) {
            w61 w61Var2 = w61Var;
            w7b w7bVar2 = new w7b(zArr, nbfVar, w61Var2, editTextBoldCursor2, dz0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            dz0VarArr = dz0VarArr2;
            w61Var2.setOnClickListener(w7bVar2);
        } else {
            dz0VarArr = dz0VarArr2;
        }
        dz0VarArr[0].D();
        dz0VarArr[0].setOnDismissListener(new bj4(editTextBoldCursor2, (byte) 3));
        dz0VarArr[0].show();
        e R = LaunchActivity.R();
        if (R instanceof yv1) {
            z2 = ((yv1) R).pa();
        }
        y7b y7bVar = new y7b(dz0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        nm.i3(y7bVar, j2);
    }

    public static defpackage.dz0 t1(final android.content.Context r63, final boolean r64, final long r65, final int r67, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r68, final defpackage.ule r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l9b.t1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, ule):dz0");
    }

    public static void u1(Activity activity, int i, int i2, bgc bgcVar, ule uleVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = null;
        starsTransaction.description = null;
        starsTransaction.photo = null;
        ?? tLObject = new TLObject();
        starsTransaction.peer = tLObject;
        tLObject.peer = bgcVar.peer;
        starsTransaction.date = i2;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(bgcVar.total_amount);
        starsTransaction.id = bgcVar.charge.id;
        starsTransaction.refund = true;
        t1(activity, false, 0L, i, starsTransaction, uleVar);
    }

    public static void v1(Context context, int i, yhd yhdVar, ule uleVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = yhdVar.title;
        starsTransaction.description = yhdVar.description;
        starsTransaction.photo = yhdVar.photo;
        ?? tLObject = new TLObject();
        starsTransaction.peer = tLObject;
        tLObject.peer = mk7.w1(i).C1(yhdVar.bot_id);
        starsTransaction.date = yhdVar.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-yhdVar.total_amount);
        starsTransaction.id = yhdVar.transaction_id;
        t1(context, false, 0L, i, starsTransaction, uleVar);
    }

    @Override
    public final void A0(boolean z) {
        fo0 fo0Var = this.d0;
        if (fo0Var != null && fo0Var.f != z) {
            fo0Var.a(z, true);
        }
    }

    public final void A1() {
        float f;
        View view = this.a0;
        if (view == null) {
            return;
        }
        fo0 fo0Var = this.b0;
        float f2 = 0.0f;
        if (fo0Var == null) {
            f = 0.0f;
        } else {
            f = fo0Var.e;
        }
        fo0 fo0Var2 = this.c0;
        if (fo0Var2 != null) {
            f2 = fo0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * nm.M(44.0f)));
    }

    @Override
    public final void C0() {
        boolean z;
        w1("SAVE_BEFORE");
        super.C0();
        fua fuaVar = this.Y;
        if (fuaVar != null && fuaVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        ch9 ch9Var = this.c;
        if (ch9Var != null && this.T >= 0) {
            this.U -= ch9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        ch9 ch9Var = this.c;
        if (ch9Var != null && this.Y != null && ch9Var.getLayoutParams() != null) {
            int z = h50.z(48.0f, this.f0, -nm.M(8.0f));
            int z2 = h50.z(48.0f, this.g0, -nm.M(8.0f));
            nm.A3(this.c, 0, z, 0, z2);
            ch9 ch9Var2 = this.c;
            int i = -z;
            ch9Var2.setPadding(ch9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
            this.Y.A(i, -z2);
        }
    }

    public final void N0(ArrayList arrayList, f8f f8fVar) {
        boolean z;
        ch9 ch9Var;
        int i;
        w1("FILL_BEFORE");
        fua fuaVar = this.Y;
        if (fuaVar != null && fuaVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        h7b v = h7b.v(this.currentAccount, false);
        v6f v6fVar = new v6f(-2);
        v6fVar.c = (ub) super.w0(getParentActivity());
        arrayList.add(v6fVar);
        arrayList.add(v6f.k(this.m0));
        w61 w61Var = this.v0;
        if (w61Var != null) {
            if (getMessagesController().r4.O2.f) {
                i = 0;
            } else {
                i = 8;
            }
            w61Var.setVisibility(i);
        }
        arrayList.add(v6f.E(null));
        if (getMessagesController().r4.U2.f) {
            arrayList.add(zb.i(-4, getThemedColor(yle.dk), bb2.j0(fj6.M0(2131743181, null)), fj6.M0(2131743182, null)));
            arrayList.add(v6f.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(v6f.v(fj6.M0(2131744623, null)));
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = c9b.b;
                v6f M = v6f.M(c9b.class);
                M.H = (itc) v.v.get(i2);
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(v6f.q(arrayList.size(), 33));
            } else if (!v.y) {
                v6f c = v6f.c(-3, 2131230875, fj6.M0(2131744622, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(v6f.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(v6f.n(this.Z, -2));
            if (z && (ch9Var = this.c) != null) {
                ch9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(v6f.m(this.k0));
        }
        w1("FILL_AFTER");
    }

    public final void U0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l9b.U0(int):void");
    }

    public final void V0(Context context) {
        if (mk7.w1(this.currentAccount).B2()) {
            csg.b(this.currentAccount);
        } else {
            new b9b(context, this.resourceProvider).show();
        }
    }

    public final void W0(Context context) {
        new b9b(context, this.resourceProvider).show();
    }

    public final void X0() {
        h7b.v(this.currentAccount, false).r();
        a45.c1(true, ml0.a(this.currentAccount).b());
    }

    public final void Y0(v6f v6fVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                v41.b0(this).I(2131624238, fj6.M0(2131744579, null), nm.X2(fj6.G((int) v6fVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                h7b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                v41.b0(this).Q(2131624012, 36, fj6.a0(null, null, 2131743293, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        htc htcVar;
        int i;
        this.K = false;
        this.I = nm.M(238.0f);
        fua fuaVar = new fua(context);
        this.Y = fuaVar;
        boolean z2 = true;
        fuaVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            lr5 lr5Var = this.parentLayout;
            if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
                i = 0;
            } else {
                i = nm.m;
            }
            this.f0 = i;
            this.g0 = nm.n;
        }
        this.Y.setGeometry(new q8b(this, (byte) 0));
        this.Y.A(-h50.z(48.0f, this.f0, -nm.M(8.0f)), -h50.z(48.0f, this.g0, -nm.M(8.0f)));
        fua fuaVar2 = this.Y;
        fuaVar2.getClass();
        this.Z = new vv8((byte) 10, context, fuaVar2);
        this.X = new k9b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new vv8((byte) 11, context, this);
        super.createView(context);
        y85 y85Var = this.s;
        getBaseSimpleGlass().j(y85Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new ci0(this, new h8b(y85Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.X.d;
        View view = new View(getParentActivity());
        this.a0 = view;
        view.setAlpha(0.0f);
        fua fuaVar3 = this.Y;
        fuaVar3.addView(this.a0, fuaVar3.indexOfChild(frameLayout), euh.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        l7b l7bVar = new l7b(this, (byte) 0);
        i63 i63Var = i63.h;
        fo0 fo0Var = new fo0(0, l7bVar, i63Var, 380L, false);
        this.b0 = fo0Var;
        this.c0 = new fo0(1, new l7b(this, (byte) 1), i63Var, 380L, false);
        this.d0 = new fo0(2, new l7b(this, (byte) 2), i63Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.N()) {
            z = false;
        } else {
            z = true;
        }
        fo0Var.a(z, false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new aua(this, (byte) 4));
        z1();
        in0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(awg.m(this.resourceProvider));
        c.r(nm.M(9.66f));
        c.s(nm.M(18.0f));
        frameLayout.setBackground(c);
        lr5 lr5Var2 = this.parentLayout;
        if (lr5Var2 != null && ((ActionBarLayout) lr5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V = frameLayout2;
        frameLayout2.setClickable(true);
        ly4 ly4Var = new ly4(context, 1, 2);
        this.W = ly4Var;
        by4 by4Var = ly4Var.b;
        by4Var.z = yle.Ok;
        by4Var.A = yle.Pk;
        by4Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, euh.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        r0(fj6.M0(2131743630, null), nm.I2(nm.S2(fj6.M0(2131743627, null), -1, 0, new rh1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63Var);
        re3Var.n(350L);
        this.c.setItemAnimator(re3Var);
        this.c.setOnItemClickListener(new c99(this, (byte) 13));
        mo4 mo4Var = new mo4(getParentActivity());
        this.l0 = mo4Var;
        this.s.addView(mo4Var, euh.c(-1.0f, -1));
        h7b v = h7b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, nm.M(24.0f), 0, nm.M(10.0f));
        vo voVar = new vo(getParentActivity(), false, true, false);
        this.o0 = voVar;
        voVar.setTypeface(nm.o());
        this.o0.setTextSize(nm.M(32.0f));
        this.o0.setGravity(17);
        ane.U(this.o0, yle.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        iu5 iu5Var = new iu5(42.0f, this.currentAccount, this.o0);
        ic9 ic9Var = new ic9(2131624229, nm.M(42.0f), nm.M(42.0f));
        ImageReceiver imageReceiver = iu5Var.b;
        imageReceiver.e0(ic9Var);
        imageReceiver.L(2);
        iu5Var.f = false;
        iu5Var.h = -nm.M(3.0f);
        this.n0.setSpan(iu5Var, 0, 1, 33);
        this.m0.addView(this.o0, euh.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(fj6.M0(2131742101, null));
        ane.X(this.p0, yle.t6, this.resourceProvider);
        this.m0.addView(this.p0, euh.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        c3b c3bVar = new c3b((byte) 1, getParentActivity(), this);
        this.r0 = c3bVar;
        frameLayout3.addView(c3bVar);
        w61 w61Var = new w61(this.resourceProvider, getParentActivity(), true);
        this.s0 = w61Var;
        w61Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final l9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                l9b l9bVar = this.b;
                switch (b) {
                    case 0:
                        l9bVar.V0(context2);
                        return;
                    default:
                        l9bVar.W0(context2);
                        return;
                }
            }
        });
        this.r0.addView(this.s0, euh.e(-1, 48, 119));
        mme mmeVar = new mme((byte) 20, getParentActivity(), this);
        this.t0 = mmeVar;
        frameLayout3.addView(mmeVar);
        w61 w61Var2 = new w61(this.resourceProvider, getParentActivity(), true);
        this.u0 = w61Var2;
        w61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new to2(2131231991, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fj6.M0(2131744385, null));
        this.u0.i(spannableStringBuilder, false, true);
        this.u0.setOnClickListener(new View.OnClickListener(this) {
            public final l9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                l9b l9bVar = this.b;
                switch (b) {
                    case 0:
                        l9bVar.V0(context2);
                        return;
                    default:
                        l9bVar.W0(context2);
                        return;
                }
            }
        });
        this.t0.addView(this.u0, euh.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        w61 w61Var3 = new w61(this.resourceProvider, getParentActivity(), true);
        this.q0 = w61Var3;
        w61Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new to2(2131231987, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) fj6.M0(2131744442, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) {
            public final l9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                l9b l9bVar = this.b;
                switch (b) {
                    case 0:
                        l9bVar.presentFragment(new ru0(0, l9bVar.getUserConfig().e()));
                        return;
                    default:
                        l9bVar.X0();
                        return;
                }
            }
        });
        this.t0.addView(this.q0, euh.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout3, euh.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        w61 w61Var4 = new w61(this.resourceProvider, getParentActivity(), false);
        this.v0 = w61Var4;
        w61Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new to2(2131231904, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) fj6.M0(2131743628, null));
        this.v0.i(spannableStringBuilder3, false, true);
        this.v0.setOnClickListener(new View.OnClickListener(this) {
            public final l9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                l9b l9bVar = this.b;
                switch (b) {
                    case 0:
                        l9bVar.presentFragment(new ru0(0, l9bVar.getUserConfig().e()));
                        return;
                    default:
                        l9bVar.X0();
                        return;
                }
            }
        });
        this.m0.addView(this.v0, euh.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        xb xbVar = this.y0;
        if (xbVar != null) {
            xbVar.O(false);
        }
        bv0.g(this.currentAccount).r(getUserConfig().e());
        yid h = bv0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (htcVar = h.status) == null || !htcVar.overall_revenue.positive()) {
            z2 = false;
        }
        y1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.B3;
        int i4 = ex7.G3;
        int i5 = ex7.F3;
        if (i == i5 || i == i4 || i == i3) {
            w1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            C0();
            xb xbVar = this.y0;
            if (xbVar != null) {
                xbVar.O(true);
            }
            p0();
        } else if (i == i5) {
            h7b v = h7b.v(this.currentAccount, false);
            if (this.w0 != v.K(0)) {
                this.w0 = v.K(0);
                C0();
                xb xbVar2 = this.y0;
                if (xbVar2 != null) {
                    xbVar2.O(false);
                }
                p0();
            }
        } else if (i == i4) {
            xb xbVar3 = this.y0;
            if (xbVar3 != null) {
                xbVar3.O(true);
            }
        } else if (i == ex7.E3) {
            x1();
        } else if (i == ex7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        fua fuaVar = this.Y;
        if (fuaVar == null || motionEvent == null || fuaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.B3);
        ex7.f(this.currentAccount).b(this, ex7.E3);
        ex7.f(this.currentAccount).b(this, ex7.F3);
        ex7.f(this.currentAccount).b(this, ex7.G3);
        ex7.f(this.currentAccount).b(this, ex7.I3);
        h7b.v(this.currentAccount, false).Q(true);
        h7b.v(this.currentAccount, false).P();
        h7b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ch9 ch9Var = this.c;
        if (ch9Var != null) {
            ch9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.B3);
        ex7.f(this.currentAccount).n(this, ex7.E3);
        ex7.f(this.currentAccount).n(this, ex7.F3);
        ex7.f(this.currentAccount).n(this, ex7.G3);
        ex7.f(this.currentAccount).n(this, ex7.I3);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        M0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ly4 ly4Var = this.W;
        if (ly4Var != null) {
            ly4Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ly4 ly4Var = this.W;
        if (ly4Var != null) {
            ly4Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override
    public final void p0() {
        fua fuaVar;
        w1("RESTORE_BEFORE");
        super.p0();
        if (this.i0 && (fuaVar = this.Y) != null && this.e0 != -1) {
            fuaVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override
    public final void q0() {
        this.s.addView(this.Y, euh.c(-1.0f, -1));
        this.Y.v(this.c, new l7b(this, (byte) 3));
        fua fuaVar = this.Y;
        k9b k9bVar = this.X;
        fuaVar.y(k9bVar, k9bVar.b, new xha((byte) 21));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(euh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override
    public final gh9 s0() {
        xb xbVar = new xb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new ps8(this, (byte) 26), getResourceProvider(), (byte) 5);
        this.y0 = xbVar;
        xbVar.r = false;
        return xbVar;
    }

    @Override
    public final xb6 t0(Context context) {
        fua fuaVar = this.Y;
        fuaVar.getClass();
        return new jh2((Object) fuaVar, (byte) 5);
    }

    @Override
    public final c5b u0() {
        return new r8b(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final View w0(Context context) {
        throw null;
    }

    public final void w1(String str) {
        boolean z;
        int top;
        if (this.Y != null) {
            StringBuilder p = nu8.p("Stars event=", str, " row=");
            p.append(this.e0);
            p.append(" hasTransactions=");
            p.append(this.w0);
            p.append(" savedPosition=");
            p.append(this.T);
            p.append(" savedOffset=");
            p.append(this.U);
            p.append(" savedPinned=");
            p.append(this.i0);
            p.append(" boundaryAttached=");
            vv8 vv8Var = this.Z;
            int i = 0;
            if (vv8Var != null && vv8Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            vv8 vv8Var2 = this.Z;
            if (vv8Var2 == null) {
                top = 0;
            } else {
                top = vv8Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            vv8 vv8Var3 = this.Z;
            if (vv8Var3 != null) {
                i = vv8Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            fua fuaVar = this.Y;
            if (!fuaVar.a) {
                return;
            }
            fuaVar.b = Math.max(fuaVar.b, 30);
            fuaVar.f(str, null, 0, 0, true);
        }
    }

    public final void x1() {
        int i;
        htc htcVar;
        boolean z = false;
        h7b v = h7b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        w61 w61Var = this.s0;
        if (v.m().amount > 0) {
            i = 2131744570;
        } else {
            i = 2131744571;
        }
        w61Var.i(fj6.M0(i, null), true, true);
        yid h = bv0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (htcVar = h.status) != null && htcVar.overall_revenue.positive()) {
            z = true;
        }
        y1(z, true);
    }

    @Override
    public final float y0() {
        ch9 ch9Var = this.c;
        if (ch9Var == null) {
            return 0.0f;
        }
        return ch9Var.getY();
    }

    public final void y1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.x0 = z;
        c3b c3bVar = this.r0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            c3bVar.setVisibility(0);
            this.t0.setVisibility(0);
            ViewPropertyAnimator animate = this.r0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final l9b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    l9b l9bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                l9bVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                l9bVar.t0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            ViewPropertyAnimator animate2 = this.t0.animate();
            if (!z) {
                f3 = 0.0f;
            }
            animate2.alpha(f3).withEndAction(new Runnable(this) {
                public final l9b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    l9b l9bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                l9bVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                l9bVar.t0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        c3bVar.animate().cancel();
        this.t0.animate().cancel();
        mme mmeVar = this.t0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        mmeVar.setAlpha(f);
        c3b c3bVar2 = this.r0;
        if (z) {
            f3 = 0.0f;
        }
        c3bVar2.setAlpha(f3);
        mme mmeVar2 = this.t0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        mmeVar2.setVisibility(i);
        c3b c3bVar3 = this.r0;
        if (z) {
            i2 = 8;
        }
        c3bVar3.setVisibility(i2);
    }

    @Override
    public final View z0() {
        return this.Y;
    }

    public final void z1() {
        if (this.a0 == null) {
            return;
        }
        int M = nm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        A1();
    }
}
