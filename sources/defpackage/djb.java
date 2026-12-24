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
public final class djb extends hd5 implements f38 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public q25 W;
    public cjb X;
    public s3b Y;
    public x79 Z;
    public View a0;
    public fp0 b0;
    public fp0 c0;
    public fp0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public x79 k0;
    public ps4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public kp o0;
    public TextView p0;
    public f81 q0;
    public if6 r0;
    public f81 s0;
    public z8c t0;
    public f81 u0;
    public f81 v0;
    public boolean w0;
    public boolean x0;
    public zb y0;
    public int e0 = -1;
    public final adb j0 = new adb(this, (byte) 6);

    public djb() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        pr2[] pr2VarArr;
        mzc c;
        if (z && (charSequence instanceof Spanned)) {
            for (pr2 pr2Var : (pr2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), pr2.class)) {
                Drawable drawable = pr2Var.c;
                if (drawable != null && !(drawable instanceof mzc) && (c = mzc.c(a.b.getResources(), 2131231972, null)) != null) {
                    c.setBounds(pr2Var.c.getBounds());
                    pr2Var.c = c;
                    pr2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(r3c r3cVar, int i, TL_stars.StarGift starGift, h8c h8cVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((o3c) r3cVar.g(xo6.M0(2131750181, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        go6 go6Var = new go6(textView, cn.M(90.0f), 0, h8cVar);
        go6Var.a(l8c.q1(0.21f, textView.getPaint().getColor()), l8c.q1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(go6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final ygb v = ygb.v(i, false);
            final long j = starGift.id;
            final fz9 fz9Var = new fz9(textView, (byte) 16);
            final boolean[] zArr = {false};
            final f38[] f38VarArr = {new f38() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    ygb ygbVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = j38.L3) && (G = (ygbVar = ygb.this).G(j)) != null) {
                        zArr2[0] = true;
                        j38.f(ygbVar.a).n(f38VarArr[0], i4);
                        fz9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            j38 f = j38.f(i2);
            f38 f38Var = f38VarArr[0];
            int i3 = j38.L3;
            f.a(f38Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                j38.f(i2).n(f38VarArr[0], i3);
                fz9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = xo6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = xo6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(xo6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = xo6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = xo6.K("Gift2Availability4Value", i4, ',', xo6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new gib(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) str.concat(xo6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(xo6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(xo6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(xo6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(xo6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + cn.p0((int) Math.abs(j2), 0)));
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
            spannableStringBuilder.append((CharSequence) str.concat(xo6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xo6.M0(2131744534, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) xo6.H(',', "Stars", (int) j));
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
        return str.concat(xo6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return xo6.M0(2131744382, null);
        }
        if (starsTransaction.posts_search) {
            return xo6.M0(2131744386, null);
        }
        if (starsTransaction.premium_gift) {
            return xo6.M0(2131744385, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744394;
            } else {
                i5 = 2131744395;
            }
            return xo6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return xo6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return xo6.M0(2131744409, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return xo6.M0(2131744654, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return xo6.a0(null, null, 2131744611, fc.R0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return xo6.M0(2131749797, null);
                }
                boolean z2 = starsTransaction.refund;
                boolean z3 = starsTransaction.stargift_auction_bid;
                if (z2) {
                    if (z3) {
                        i4 = 2131749796;
                    } else if (starsAmount.amount > 0) {
                        if (starsTransaction.stargift_upgrade) {
                            i4 = 2131749793;
                        } else {
                            i4 = 2131749794;
                        }
                    } else {
                        i4 = 2131749795;
                    }
                    return xo6.M0(i4, null);
                }
                if (z3) {
                    i3 = 2131749799;
                } else if (starsAmount.amount > 0) {
                    i3 = 2131749798;
                } else if (starsTransaction.stargift_upgrade) {
                    i3 = 2131749790;
                } else {
                    i3 = 2131749791;
                }
                return xo6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return xo6.M0(2131744613, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return xo6.M0(2131744543, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744552;
                if (starsTransaction.sent_by != null) {
                    if (uwc.D(pq7.v1(i).a2(Long.valueOf(km3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744551;
                    }
                    return xo6.M0(i8, null);
                }
                return xo6.M0(2131744552, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = km3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = hwc.w0;
                if (i9 >= 0) {
                    return uwc.r(pq7.v1(i10).a2(Long.valueOf(n)));
                }
                TLRPC.Chat N0 = pq7.v1(i10).N0(Long.valueOf(-n));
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
                        i2 = 2131744401;
                        return xo6.M0(i2, null);
                    }
                }
                i2 = 2131744371;
                return xo6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return xo6.M0(2131744411, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return xo6.M0(2131744412, null);
                }
                return xo6.M0(2131744373, null);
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
        pr2 pr2Var = new pr2(2131231060, 0);
        pr2Var.d = false;
        pr2Var.r = 0.0f;
        pr2Var.s = f2;
        pr2Var.K = f3;
        pr2Var.L = f;
        pr2Var.M = f;
        spannableString.setSpan(pr2Var, 0, spannableString.length() - 1, 33);
        cn.M2(spannableStringBuilder, "💎", "💎️");
        cn.M2(spannableStringBuilder, "💎", "💎 ");
        cn.M2(spannableStringBuilder, spannableString, "💎");
        cn.M2(spannableStringBuilder, "XTR", "XTR ");
        cn.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(CharSequence charSequence) {
        return c1(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder c1(CharSequence charSequence, float f, pr2[] pr2VarArr) {
        return g1(false, charSequence, f, pr2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder e1(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return f1(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, pr2[] pr2VarArr) {
        return g1(z, charSequence, f, pr2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, pr2[] pr2VarArr, float f2, float f3, float f4) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        pr2 pr2Var;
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
        if (pr2VarArr == null || (pr2Var = pr2VarArr[0]) == null) {
            if (z) {
                i = 2131231971;
            } else {
                i = 2131232322;
            }
            pr2Var = new pr2(i, 0);
            if (pr2VarArr != null) {
                pr2VarArr[0] = pr2Var;
            }
        }
        pr2Var.r = f2;
        pr2Var.s = f3;
        pr2Var.K = f4;
        if (z) {
            pr2Var.d = false;
            float f5 = f * 0.2f;
            pr2Var.L = f5;
            pr2Var.M = f5;
        } else {
            pr2Var.L = f;
            pr2Var.M = f;
        }
        spannableString.setSpan(pr2Var, 0, spannableString.length() - 1, 33);
        cn.M2(spannableStringBuilder, "⭐", "⭐️");
        cn.M2(spannableStringBuilder, "⭐", "⭐ ");
        cn.M2(spannableStringBuilder, spannableString, "⭐");
        cn.M2(spannableStringBuilder, "XTR", "XTR ");
        cn.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, pr2[] pr2VarArr) {
        pr2 pr2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (pr2VarArr == null || (pr2Var = pr2VarArr[0]) == null) {
            if (z) {
                i = 2131231971;
            } else {
                i = 2131232322;
            }
            pr2Var = new pr2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            pr2Var.L = f;
            pr2Var.M = f;
        }
        if (z) {
            pr2Var.d = false;
        }
        if (pr2VarArr != null) {
            pr2VarArr[0] = pr2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(pr2Var, 0, spannableString.length() - 1, 33);
        cn.M2(spannableStringBuilder, "⭐", "⭐️");
        cn.M2(spannableStringBuilder, "⭐", "⭐ ");
        cn.M2(spannableStringBuilder, spannableString, "⭐");
        cn.M2(spannableStringBuilder, "XTR", "XTR ");
        cn.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(TL_stars.StarsAmount starsAmount, String str, pr2[] pr2VarArr) {
        return j1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, pr2VarArr);
    }

    public static android.text.SpannableStringBuilder j1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.pr2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.djb.j1(boolean, java.lang.CharSequence, float, pr2[]):android.text.SpannableStringBuilder");
    }

    public static uhb k1(yg0 yg0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final tq3 tq3Var = new tq3(z, i2, str, imageReceiver, new boolean[1]);
        tq3Var.run();
        j38 f = j38.f(i2);
        if (z) {
            i = j38.a3;
        } else {
            i = j38.Z2;
        }
        return new uhb(f.h(yg0Var, i, new kyc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                tq3 tq3Var2 = tq3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        tq3Var2.run();
                        return;
                    default:
                        tq3Var2.run();
                        return;
                }
            }
        }), j38.f(i2).h(yg0Var, j38.A0, new kyc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                tq3 tq3Var2 = tq3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        tq3Var2.run();
                        return;
                    default:
                        tq3Var2.run();
                        return;
                }
            }
        }), (byte) 0);
    }

    public static void l1(yg0 yg0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        k1(yg0Var, imageReceiver, str, false);
    }

    public static void m1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = ok4.y(document.thumbs, i, false, null, false);
        imageReceiver.Y(xz5.b(document), rl4.o(i, i, "_"), xz5.c(y, document), rl4.o(i, i, "_"), hw3.d(document.thumbs, l8c.U6, 0.35f, false), 0L, null, null, 0);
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

    public static uhb o1(yg0 yg0Var, ImageReceiver imageReceiver, int i) {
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
        return k1(yg0Var, imageReceiver, str, false);
    }

    public static void p1(yg0 yg0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        k1(yg0Var, imageReceiver, str, true);
    }

    public static void q1(Context context, int i, long j, TL_stories.Boost boost, h8c h8cVar) {
        int i2;
        if (context == null) {
            return;
        }
        i01 h = dg9.h(1, h8cVar, context, false);
        LinearLayout j2 = dg9.j(context, 1);
        j2.setPadding(0, cn.M(20.0f), 0, cn.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, mgf.t(-1, 150, 7, 0, 0, 0, 10));
        iib iibVar = new iib(context, 70, 0);
        frameLayout.addView(iibVar, mgf.c(-1.0f, -1));
        q25 q25Var = new q25(context, 1, 2);
        g25 g25Var = q25Var.b;
        g25Var.z = l8c.Ok;
        g25Var.A = l8c.Pk;
        g25Var.b();
        q25Var.setStarParticlesView(iibVar);
        frameLayout.addView(q25Var, mgf.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        q25Var.setPaused(false);
        TextView textView = new TextView(context);
        rl4.w(textView, l8c.d5, h8cVar, 1, 20.0f);
        textView.setGravity(17);
        i01[] i01VarArr = new i01[1];
        textView.setText(xo6.H(' ', "BoostStars", (int) boost.stars));
        TextView l = dg9.l(j2, textView, mgf.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setBackground(l8c.Z(cn.M(20.0f), -6915073));
        l.setTextColor(-1);
        l.setTextSize(1, 11.33f);
        l.setPadding(cn.M(4.0f), 0, cn.M(8.33f), 0);
        l.setGravity(17);
        l.setTypeface(cn.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(xo6.H(' ', "BoostingBoostsCount", i3)));
        pr2 pr2Var = new pr2(2131231941, 2);
        pr2Var.r = 0.0f;
        pr2Var.s = cn.M(0.66f);
        spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
        l.setText(spannableStringBuilder);
        j2.addView(l, mgf.t(-2, 20, 17, 20, 4, 20, 4));
        r3c r3cVar = new r3c(context, h8cVar);
        r3cVar.o(xo6.M0(2131753582, null), i, j, new ghb(i01VarArr, j, (byte) 6));
        r3cVar.g(xo6.M0(2131753581, null), xo6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = xo6.M0(2131753570, null);
            String M02 = xo6.M0(2131753569, null);
            i2 = 1;
            wya wyaVar = new wya(i01VarArr, j, boost, (byte) 3);
            i01VarArr = i01VarArr;
            r3cVar.j(M0, M02, wyaVar);
        } else {
            i2 = 1;
        }
        String M03 = xo6.M0(2131753617, null);
        String format = xo6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = xo6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        r3cVar.g(M03, xo6.a0(null, null, 2131742126, objArr), null, null);
        String M04 = xo6.M0(2131753562, null);
        String format3 = xo6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = xo6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        r3cVar.g(M04, xo6.a0(null, null, 2131742126, objArr2), null, null);
        j2.addView(r3cVar, mgf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        vj6 vj6Var = new vj6(context, h8cVar);
        n9c.X(vj6Var, l8c.t6, h8cVar);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        vj6Var.setTextSize(i2, 14.0f);
        vj6Var.setText(cn.R2(xo6.M0(2131744376, null), -1, 0, new bj1(context, (byte) 17), null));
        vj6Var.setGravity(17);
        j2.addView(vj6Var, mgf.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        f81 f81Var = new f81(h8cVar, context, true);
        f81Var.i(xo6.M0(2131747393, null), false, true);
        f81Var.setOnClickListener(new g5(i01VarArr, (byte) 5));
        j2.addView(f81Var, mgf.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.Q = j2;
        i01VarArr[0] = h;
        h.U0 = false;
        h.E();
        e T = LaunchActivity.T();
        if (!cn.S1() && !cn.w1(T)) {
            i01VarArr[0].U(T);
        }
        q25Var.setPaused(false);
        i01VarArr[0].show();
        i01VarArr[0].m(new adb(q25Var, (byte) 7));
    }

    public static uma r1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, dyc dycVar, h8c h8cVar) {
        jl resellAmount;
        kl klVar = kl.a;
        if (tL_starGiftUnique == null) {
            resellAmount = jl.h(pq7.v1(i).r4.o.f(), klVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(kl.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(klVar);
        }
        uma umaVar = new uma(context, h8cVar, i, resellAmount, new vh9(dycVar, r8, (byte) 22));
        uma[] umaVarArr = {umaVar};
        umaVar.show();
        return umaVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final dyc dycVar, h8c h8cVar) {
        int i;
        int i2;
        CharSequence l;
        i01[] i01VarArr;
        long j2;
        boolean z2 = false;
        i01 h = dg9.h(1, h8cVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        f81 f81Var = null;
        textView.setText(xo6.M0(2131747294, null));
        textView.setTextSize(1, 20.0f);
        int i3 = l8c.A6;
        n9c.X(textView, i3, h8cVar);
        linearLayout.addView(textView, mgf.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        ab8 ab8Var = new ab8(context, h8cVar);
        ab8Var.setForceForceUseCenter(true);
        ab8Var.setText(xo6.M0(2131747295, null));
        ab8Var.setLeftPadding(cn.M(36.0f));
        n9c.X(editTextBoldCursor, i3, h8cVar);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = cn.M(16.0f);
        editTextBoldCursor.setPadding(cn.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        n9c.C(editTextBoldCursor, l8c.fg, h8cVar);
        n9c.l(editTextBoldCursor, 36, l8c.gg, h8cVar);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new nw0(ab8Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout2.addView(imageView, mgf.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, mgf.p(-1, -2, 1.0f, 119));
        ab8Var.e(editTextBoldCursor);
        ab8Var.addView(linearLayout2, mgf.e(-1, -2, 48));
        linearLayout.addView(ab8Var, mgf.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        n9c.X(textView2, l8c.u6, null);
        ab8Var.addView(textView2, mgf.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        vj6 vj6Var = new vj6(context, null);
        vj6Var.setText(cn.H2(cn.R2(xo6.M0(2131747297, null), -1, 0, new bj1(context, (byte) 18), null), true));
        vj6Var.setTextSize(1, 12.0f);
        n9c.X(vj6Var, l8c.t6, h8cVar);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        linearLayout.addView(vj6Var, mgf.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final f81 g = xyb.g(24, h8cVar, context, true);
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 > 0) {
            i2 = 2131747293;
        } else {
            i2 = 2131747299;
        }
        g.i(xo6.M0(i2, null), false, true);
        linearLayout.addView(g, mgf.o(-1, 48));
        if (i4 > 0 && z) {
            f81 g2 = xyb.g(24, h8cVar, context, false);
            g2.i(xo6.M0(2131747298, null), false, false);
            linearLayout.addView(g2, mgf.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            f81Var = g2;
        }
        h.Q = linearLayout;
        final i01[] i01VarArr2 = {h};
        if (i4 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new hib(editTextBoldCursor, ab8Var, j, z, g, textView2));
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
                g.setLoading(true);
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                dycVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new phb(editTextBoldCursor2, i01VarArr2, (byte) 1));
                return true;
            }
        });
        nhb nhbVar = new nhb(zArr, dycVar, editTextBoldCursor, g, i01VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        g.setOnClickListener(nhbVar);
        if (f81Var != null) {
            f81 f81Var2 = f81Var;
            nhb nhbVar2 = new nhb(zArr, dycVar, f81Var2, editTextBoldCursor2, i01VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            i01VarArr = i01VarArr2;
            f81Var2.setOnClickListener(nhbVar2);
        } else {
            i01VarArr = i01VarArr2;
        }
        i01VarArr[0].E();
        i01VarArr[0].setOnDismissListener(new zm4(editTextBoldCursor2, (byte) 3));
        i01VarArr[0].show();
        e R = LaunchActivity.R();
        if (R instanceof yx1) {
            z2 = ((yx1) R).la();
        }
        phb phbVar = new phb(i01VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        cn.h3(phbVar, j2);
    }

    public static defpackage.i01 t1(final android.content.Context r63, final boolean r64, final long r65, final int r67, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r68, final defpackage.h8c r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.djb.t1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, h8c):i01");
    }

    public static void u1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, h8c h8cVar) {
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
        t1(activity, false, 0L, i, starsTransaction, h8cVar);
    }

    public static void v1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, h8c h8cVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = pq7.v1(i).B1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        t1(context, false, 0L, i, starsTransaction, h8cVar);
    }

    @Override
    public final void A0(boolean z) {
        fp0 fp0Var = this.d0;
        if (fp0Var != null && fp0Var.f != z) {
            fp0Var.a(z, true);
        }
    }

    public final void A1() {
        float f;
        View view = this.a0;
        if (view == null) {
            return;
        }
        fp0 fp0Var = this.b0;
        float f2 = 0.0f;
        if (fp0Var == null) {
            f = 0.0f;
        } else {
            f = fp0Var.e;
        }
        fp0 fp0Var2 = this.c0;
        if (fp0Var2 != null) {
            f2 = fp0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * cn.M(44.0f)));
    }

    @Override
    public final void C0() {
        boolean z;
        w1("SAVE_BEFORE");
        super.C0();
        s3b s3bVar = this.Y;
        if (s3bVar != null && s3bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        uo9 uo9Var = this.c;
        if (uo9Var != null && this.T >= 0) {
            this.U -= uo9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        uo9 uo9Var = this.c;
        if (uo9Var != null && this.Y != null && uo9Var.getLayoutParams() != null) {
            int z = y50.z(48.0f, this.f0, -cn.M(8.0f));
            int z2 = y50.z(48.0f, this.g0, -cn.M(8.0f));
            cn.z3(this.c, 0, z, 0, z2);
            uo9 uo9Var2 = this.c;
            int i = -z;
            uo9Var2.setPadding(uo9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
            this.Y.A(i, -z2);
        }
    }

    public final void N0(ArrayList arrayList, suc sucVar) {
        boolean z;
        uo9 uo9Var;
        int i;
        w1("FILL_BEFORE");
        s3b s3bVar = this.Y;
        if (s3bVar != null && s3bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        ygb v = ygb.v(this.currentAccount, false);
        htc htcVar = new htc(-2);
        htcVar.c = (wb) super.w0(getParentActivity());
        arrayList.add(htcVar);
        arrayList.add(htc.k(this.m0));
        f81 f81Var = this.v0;
        if (f81Var != null) {
            if (getMessagesController().r4.L2.f) {
                i = 0;
            } else {
                i = 8;
            }
            f81Var.setVisibility(i);
        }
        arrayList.add(htc.E(null));
        if (getMessagesController().r4.R2.f) {
            arrayList.add(bc.i(-4, getThemedColor(l8c.dk), jd2.i0(xo6.M0(2131743212, null)), xo6.M0(2131743213, null)));
            arrayList.add(htc.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(htc.v(xo6.M0(2131744653, null)));
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = uib.b;
                htc M = htc.M(uib.class);
                M.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(htc.q(arrayList.size(), 33));
            } else if (!v.y) {
                htc c = htc.c(-3, 2131230875, xo6.M0(2131744652, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(htc.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(htc.n(this.Z, -2));
            if (z && (uo9Var = this.c) != null) {
                uo9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(htc.m(this.k0));
        }
        w1("FILL_AFTER");
    }

    public final void U0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.djb.U0(int):void");
    }

    public final void V0(Context context) {
        if (pq7.v1(this.currentAccount).A2()) {
            i5.b(this.currentAccount);
        } else {
            new tib(context, this.resourceProvider).show();
        }
    }

    public final void W0(Context context) {
        new tib(context, this.resourceProvider).show();
    }

    public final void X0() {
        ygb.v(this.currentAccount, false).r();
        g85.c1(true, km0.a(this.currentAccount).b());
    }

    public final void Y0(htc htcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                d61.b0(this).I(2131624238, xo6.M0(2131744609, null), cn.W2(xo6.G((int) htcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                ygb.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                d61.b0(this).Q(2131624012, 36, xo6.a0(null, null, 2131743324, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i;
        this.K = false;
        this.I = cn.M(238.0f);
        s3b s3bVar = new s3b(context);
        this.Y = s3bVar;
        boolean z2 = true;
        s3bVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            hx5 hx5Var = this.parentLayout;
            if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
                i = 0;
            } else {
                i = cn.m;
            }
            this.f0 = i;
            this.g0 = cn.n;
        }
        this.Y.setGeometry(new eg9(this, (byte) 17));
        this.Y.A(-y50.z(48.0f, this.f0, -cn.M(8.0f)), -y50.z(48.0f, this.g0, -cn.M(8.0f)));
        s3b s3bVar2 = this.Y;
        s3bVar2.getClass();
        this.Z = new x79((byte) 9, context, s3bVar2);
        this.X = new cjb(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new x79((byte) 10, context, this);
        super.createView(context);
        gd5 gd5Var = this.s;
        getBaseSimpleGlass().j(gd5Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new yi0(this, new yhb(gd5Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.X.d;
        View view = new View(getParentActivity());
        this.a0 = view;
        view.setAlpha(0.0f);
        s3b s3bVar3 = this.Y;
        s3bVar3.addView(this.a0, s3bVar3.indexOfChild(frameLayout), mgf.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        chb chbVar = new chb(this, (byte) 0);
        m93 m93Var = m93.h;
        fp0 fp0Var = new fp0(0, chbVar, m93Var, 380L, false);
        this.b0 = fp0Var;
        this.c0 = new fp0(1, new chb(this, (byte) 1), m93Var, 380L, false);
        this.d0 = new fp0(2, new chb(this, (byte) 2), m93Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        fp0Var.a(z, false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new ucb(this, (byte) 1));
        z1();
        io0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(fie.m(this.resourceProvider));
        c.r(cn.M(9.66f));
        c.s(cn.M(18.0f));
        frameLayout.setBackground(c);
        hx5 hx5Var2 = this.parentLayout;
        if (hx5Var2 != null && ((ActionBarLayout) hx5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V = frameLayout2;
        frameLayout2.setClickable(true);
        q25 q25Var = new q25(context, 1, 2);
        this.W = q25Var;
        g25 g25Var = q25Var.b;
        g25Var.z = l8c.Ok;
        g25Var.A = l8c.Pk;
        g25Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, mgf.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        q0(xo6.M0(2131743661, null), cn.H2(cn.R2(xo6.M0(2131743658, null), -1, 0, new bj1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93Var);
        th3Var.n(350L);
        this.c.setItemAnimator(th3Var);
        this.c.setOnItemClickListener(new ng9(this, (byte) 13));
        ps4 ps4Var = new ps4(getParentActivity());
        this.l0 = ps4Var;
        this.s.addView(ps4Var, mgf.c(-1.0f, -1));
        ygb v = ygb.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, cn.M(24.0f), 0, cn.M(10.0f));
        kp kpVar = new kp(getParentActivity(), false, true, false);
        this.o0 = kpVar;
        kpVar.setTypeface(cn.o());
        this.o0.setTextSize(cn.M(32.0f));
        this.o0.setGravity(17);
        n9c.U(this.o0, l8c.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        e06 e06Var = new e06(42.0f, this.currentAccount, this.o0);
        vj9 vj9Var = new vj9(2131624229, cn.M(42.0f), cn.M(42.0f));
        ImageReceiver imageReceiver = e06Var.b;
        imageReceiver.f0(vj9Var);
        imageReceiver.L(2);
        e06Var.f = false;
        e06Var.h = -cn.M(3.0f);
        this.n0.setSpan(e06Var, 0, 1, 33);
        this.m0.addView(this.o0, mgf.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(xo6.M0(2131742133, null));
        n9c.X(this.p0, l8c.t6, this.resourceProvider);
        this.m0.addView(this.p0, mgf.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        if6 if6Var = new if6((byte) 27, getParentActivity(), this);
        this.r0 = if6Var;
        frameLayout3.addView(if6Var);
        f81 f81Var = new f81(this.resourceProvider, getParentActivity(), true);
        this.s0 = f81Var;
        f81Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final djb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                djb djbVar = this.b;
                switch (b) {
                    case 0:
                        djbVar.V0(context2);
                        return;
                    default:
                        djbVar.W0(context2);
                        return;
                }
            }
        });
        this.r0.addView(this.s0, mgf.e(-1, 48, 119));
        z8c z8cVar = new z8c((byte) 19, getParentActivity(), this);
        this.t0 = z8cVar;
        frameLayout3.addView(z8cVar);
        f81 f81Var2 = new f81(this.resourceProvider, getParentActivity(), true);
        this.u0 = f81Var2;
        f81Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new pr2(2131231991, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xo6.M0(2131744415, null));
        this.u0.i(spannableStringBuilder, false, true);
        this.u0.setOnClickListener(new View.OnClickListener(this) {
            public final djb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                djb djbVar = this.b;
                switch (b) {
                    case 0:
                        djbVar.V0(context2);
                        return;
                    default:
                        djbVar.W0(context2);
                        return;
                }
            }
        });
        this.t0.addView(this.u0, mgf.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        f81 f81Var3 = new f81(this.resourceProvider, getParentActivity(), true);
        this.q0 = f81Var3;
        f81Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new pr2(2131231987, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) xo6.M0(2131744472, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) {
            public final djb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                djb djbVar = this.b;
                switch (b) {
                    case 0:
                        djbVar.presentFragment(new wv0(0, djbVar.getUserConfig().e()));
                        return;
                    default:
                        djbVar.X0();
                        return;
                }
            }
        });
        this.t0.addView(this.q0, mgf.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout3, mgf.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        f81 f81Var4 = new f81(this.resourceProvider, getParentActivity(), false);
        this.v0 = f81Var4;
        f81Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new pr2(2131231904, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) xo6.M0(2131743659, null));
        this.v0.i(spannableStringBuilder3, false, true);
        this.v0.setOnClickListener(new View.OnClickListener(this) {
            public final djb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                djb djbVar = this.b;
                switch (b) {
                    case 0:
                        djbVar.presentFragment(new wv0(0, djbVar.getUserConfig().e()));
                        return;
                    default:
                        djbVar.X0();
                        return;
                }
            }
        });
        this.m0.addView(this.v0, mgf.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        zb zbVar = this.y0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        gw0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = gw0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (tL_starsRevenueStatus = h.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
            z2 = false;
        }
        y1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.B3;
        int i4 = j38.G3;
        int i5 = j38.F3;
        if (i == i5 || i == i4 || i == i3) {
            w1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            C0();
            zb zbVar = this.y0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            o0();
        } else if (i == i5) {
            ygb v = ygb.v(this.currentAccount, false);
            if (this.w0 != v.K(0)) {
                this.w0 = v.K(0);
                C0();
                zb zbVar2 = this.y0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                o0();
            }
        } else if (i == i4) {
            zb zbVar3 = this.y0;
            if (zbVar3 != null) {
                zbVar3.O(true);
            }
        } else if (i == j38.E3) {
            x1();
        } else if (i == j38.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        s3b s3bVar = this.Y;
        if (s3bVar == null || motionEvent == null || s3bVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void o0() {
        s3b s3bVar;
        w1("RESTORE_BEFORE");
        super.o0();
        if (this.i0 && (s3bVar = this.Y) != null && this.e0 != -1) {
            s3bVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.B3);
        j38.f(this.currentAccount).b(this, j38.E3);
        j38.f(this.currentAccount).b(this, j38.F3);
        j38.f(this.currentAccount).b(this, j38.G3);
        j38.f(this.currentAccount).b(this, j38.I3);
        ygb.v(this.currentAccount, false).Q(true);
        ygb.v(this.currentAccount, false).P();
        ygb.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        uo9 uo9Var = this.c;
        if (uo9Var != null) {
            uo9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, j38.B3);
        j38.f(this.currentAccount).n(this, j38.E3);
        j38.f(this.currentAccount).n(this, j38.F3);
        j38.f(this.currentAccount).n(this, j38.G3);
        j38.f(this.currentAccount).n(this, j38.I3);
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
        q25 q25Var = this.W;
        if (q25Var != null) {
            q25Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        q25 q25Var = this.W;
        if (q25Var != null) {
            q25Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override
    public final void p0() {
        this.s.addView(this.Y, mgf.c(-1.0f, -1));
        this.Y.v(this.c, new chb(this, (byte) 3));
        s3b s3bVar = this.Y;
        cjb cjbVar = this.X;
        s3bVar.y(cjbVar, cjbVar.b, new vga((byte) 22));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(mgf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override
    public final zo9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new mz8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.y0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final di6 s0(Context context) {
        s3b s3bVar = this.Y;
        s3bVar.getClass();
        return new dk2((Object) s3bVar, (byte) 5);
    }

    @Override
    public final teb t0() {
        return new iib(getParentActivity(), 75, 1);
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
            StringBuilder p = j19.p("Stars event=", str, " row=");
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
            x79 x79Var = this.Z;
            int i = 0;
            if (x79Var != null && x79Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            x79 x79Var2 = this.Z;
            if (x79Var2 == null) {
                top = 0;
            } else {
                top = x79Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            x79 x79Var3 = this.Z;
            if (x79Var3 != null) {
                i = x79Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            s3b s3bVar = this.Y;
            if (!s3bVar.a) {
                return;
            }
            s3bVar.b = Math.max(s3bVar.b, 30);
            s3bVar.f(str, null, 0, 0, true);
        }
    }

    public final void x1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        ygb v = ygb.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        f81 f81Var = this.s0;
        if (v.m().amount > 0) {
            i = 2131744600;
        } else {
            i = 2131744601;
        }
        f81Var.i(xo6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = gw0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        y1(z, true);
    }

    @Override
    public final float y0() {
        uo9 uo9Var = this.c;
        if (uo9Var == null) {
            return 0.0f;
        }
        return uo9Var.getY();
    }

    public final void y1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.x0 = z;
        if6 if6Var = this.r0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            if6Var.setVisibility(0);
            this.t0.setVisibility(0);
            ViewPropertyAnimator animate = this.r0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final djb b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    djb djbVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                djbVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                djbVar.t0.setVisibility(8);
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
                public final djb b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    djb djbVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                djbVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                djbVar.t0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        if6Var.animate().cancel();
        this.t0.animate().cancel();
        z8c z8cVar = this.t0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        z8cVar.setAlpha(f);
        if6 if6Var2 = this.r0;
        if (z) {
            f3 = 0.0f;
        }
        if6Var2.setAlpha(f3);
        z8c z8cVar2 = this.t0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        z8cVar2.setVisibility(i);
        if6 if6Var3 = this.r0;
        if (z) {
            i2 = 8;
        }
        if6Var3.setVisibility(i2);
    }

    @Override
    public final View z0() {
        return this.Y;
    }

    public final void z1() {
        if (this.a0 == null) {
            return;
        }
        int M = cn.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        A1();
    }
}
