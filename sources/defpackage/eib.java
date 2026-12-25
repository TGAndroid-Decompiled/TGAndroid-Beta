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
public final class eib extends ed5 implements r28 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public o25 W;
    public dib X;
    public s2b Y;
    public a79 Z;
    public View a0;
    public ep0 b0;
    public ep0 c0;
    public ep0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public a79 k0;
    public ns4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public kp o0;
    public TextView p0;
    public d81 q0;
    public ff6 r0;
    public d81 s0;
    public r7c t0;
    public d81 u0;
    public d81 v0;
    public boolean w0;
    public boolean x0;
    public zb y0;
    public int e0 = -1;
    public final gab j0 = new gab(this, (byte) 8);

    public eib() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        nr2[] nr2VarArr;
        eyc c;
        if (z && (charSequence instanceof Spanned)) {
            for (nr2 nr2Var : (nr2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), nr2.class)) {
                Drawable drawable = nr2Var.c;
                if (drawable != null && !(drawable instanceof eyc) && (c = eyc.c(a.b.getResources(), 2131231972, null)) != null) {
                    c.setBounds(nr2Var.c.getBounds());
                    nr2Var.c = c;
                    nr2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(l2c l2cVar, int i, TL_stars.StarGift starGift, z6c z6cVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((i2c) l2cVar.g(uo6.M0(2131750180, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        do6 do6Var = new do6(textView, cn.M(90.0f), 0, z6cVar);
        do6Var.a(d7c.q1(0.21f, textView.getPaint().getColor()), d7c.q1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(do6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final zfb v = zfb.v(i, false);
            final long j = starGift.id;
            final yw9 yw9Var = new yw9(textView, (byte) 16);
            final boolean[] zArr = {false};
            final r28[] r28VarArr = {new r28() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    zfb zfbVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = v28.L3) && (G = (zfbVar = zfb.this).G(j)) != null) {
                        zArr2[0] = true;
                        v28.f(zfbVar.a).n(r28VarArr[0], i4);
                        yw9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            v28 f = v28.f(i2);
            r28 r28Var = r28VarArr[0];
            int i3 = v28.L3;
            f.a(r28Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                v28.f(i2).n(r28VarArr[0], i3);
                yw9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = uo6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = uo6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(uo6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = uo6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = uo6.K("Gift2Availability4Value", i4, ',', uo6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new hhb(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) str.concat(uo6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(uo6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(uo6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(uo6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(uo6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) str.concat(uo6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.M0(2131744537, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) uo6.H(',', "Stars", (int) j));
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
        return str.concat(uo6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return uo6.M0(2131744385, null);
        }
        if (starsTransaction.posts_search) {
            return uo6.M0(2131744389, null);
        }
        if (starsTransaction.premium_gift) {
            return uo6.M0(2131744388, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744397;
            } else {
                i5 = 2131744398;
            }
            return uo6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return uo6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return uo6.M0(2131744412, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return uo6.M0(2131744657, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return uo6.a0(null, null, 2131744614, fc.R0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return uo6.M0(2131749796, null);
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
                    return uo6.M0(i4, null);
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
                return uo6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return uo6.M0(2131744616, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return uo6.M0(2131744546, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744555;
                if (starsTransaction.sent_by != null) {
                    if (lvc.D(cq7.w1(i).b2(Long.valueOf(im3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744554;
                    }
                    return uo6.M0(i8, null);
                }
                return uo6.M0(2131744555, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = im3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = yuc.w0;
                if (i9 >= 0) {
                    return lvc.r(cq7.w1(i10).b2(Long.valueOf(n)));
                }
                TLRPC.Chat O0 = cq7.w1(i10).O0(Long.valueOf(-n));
                if (O0 == null) {
                    return "";
                }
                return O0.title;
            }
            TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                if (!z) {
                    boolean z4 = starsTransaction.refund;
                    TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                    if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                        i2 = 2131744404;
                        return uo6.M0(i2, null);
                    }
                }
                i2 = 2131744374;
                return uo6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return uo6.M0(2131744414, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return uo6.M0(2131744415, null);
                }
                return uo6.M0(2131744376, null);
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
        nr2 nr2Var = new nr2(2131231060, 0);
        nr2Var.d = false;
        nr2Var.r = 0.0f;
        nr2Var.s = f2;
        nr2Var.K = f3;
        nr2Var.L = f;
        nr2Var.M = f;
        spannableString.setSpan(nr2Var, 0, spannableString.length() - 1, 33);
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

    public static SpannableStringBuilder c1(CharSequence charSequence, float f, nr2[] nr2VarArr) {
        return g1(false, charSequence, f, nr2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder e1(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return f1(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, nr2[] nr2VarArr) {
        return g1(z, charSequence, f, nr2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, nr2[] nr2VarArr, float f2, float f3, float f4) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        nr2 nr2Var;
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
        if (nr2VarArr == null || (nr2Var = nr2VarArr[0]) == null) {
            if (z) {
                i = 2131231971;
            } else {
                i = 2131232322;
            }
            nr2Var = new nr2(i, 0);
            if (nr2VarArr != null) {
                nr2VarArr[0] = nr2Var;
            }
        }
        nr2Var.r = f2;
        nr2Var.s = f3;
        nr2Var.K = f4;
        if (z) {
            nr2Var.d = false;
            float f5 = f * 0.2f;
            nr2Var.L = f5;
            nr2Var.M = f5;
        } else {
            nr2Var.L = f;
            nr2Var.M = f;
        }
        spannableString.setSpan(nr2Var, 0, spannableString.length() - 1, 33);
        cn.M2(spannableStringBuilder, "⭐", "⭐️");
        cn.M2(spannableStringBuilder, "⭐", "⭐ ");
        cn.M2(spannableStringBuilder, spannableString, "⭐");
        cn.M2(spannableStringBuilder, "XTR", "XTR ");
        cn.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, nr2[] nr2VarArr) {
        nr2 nr2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (nr2VarArr == null || (nr2Var = nr2VarArr[0]) == null) {
            if (z) {
                i = 2131231971;
            } else {
                i = 2131232322;
            }
            nr2Var = new nr2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            nr2Var.L = f;
            nr2Var.M = f;
        }
        if (z) {
            nr2Var.d = false;
        }
        if (nr2VarArr != null) {
            nr2VarArr[0] = nr2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(nr2Var, 0, spannableString.length() - 1, 33);
        cn.M2(spannableStringBuilder, "⭐", "⭐️");
        cn.M2(spannableStringBuilder, "⭐", "⭐ ");
        cn.M2(spannableStringBuilder, spannableString, "⭐");
        cn.M2(spannableStringBuilder, "XTR", "XTR ");
        cn.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(TL_stars.StarsAmount starsAmount, String str, nr2[] nr2VarArr) {
        return j1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, nr2VarArr);
    }

    public static android.text.SpannableStringBuilder j1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.nr2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eib.j1(boolean, java.lang.CharSequence, float, nr2[]):android.text.SpannableStringBuilder");
    }

    public static vgb k1(yg0 yg0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final rq3 rq3Var = new rq3(z, i2, str, imageReceiver, new boolean[1]);
        rq3Var.run();
        v28 f = v28.f(i2);
        if (z) {
            i = v28.a3;
        } else {
            i = v28.Z2;
        }
        return new vgb(f.h(yg0Var, i, new cxc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                rq3 rq3Var2 = rq3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        rq3Var2.run();
                        return;
                    default:
                        rq3Var2.run();
                        return;
                }
            }
        }), v28.f(i2).h(yg0Var, v28.A0, new cxc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                rq3 rq3Var2 = rq3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        rq3Var2.run();
                        return;
                    default:
                        rq3Var2.run();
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
        TLRPC.PhotoSize y = mk4.y(document.thumbs, i, false, null, false);
        imageReceiver.Y(tz5.b(document), pl4.o(i, i, "_"), tz5.c(y, document), pl4.o(i, i, "_"), fw3.d(document.thumbs, d7c.U6, 0.35f, false), 0L, null, null, 0);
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

    public static vgb o1(yg0 yg0Var, ImageReceiver imageReceiver, int i) {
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

    public static void q1(Context context, int i, long j, TL_stories.Boost boost, z6c z6cVar) {
        int i2;
        if (context == null) {
            return;
        }
        h01 h = hd9.h(1, z6cVar, context, false);
        LinearLayout j2 = hd9.j(context, 1);
        j2.setPadding(0, cn.M(20.0f), 0, cn.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, eff.t(-1, 150, 7, 0, 0, 0, 10));
        jhb jhbVar = new jhb(context, 70, 0);
        frameLayout.addView(jhbVar, eff.c(-1.0f, -1));
        o25 o25Var = new o25(context, 1, 2);
        e25 e25Var = o25Var.b;
        e25Var.z = d7c.Ok;
        e25Var.A = d7c.Pk;
        e25Var.b();
        o25Var.setStarParticlesView(jhbVar);
        frameLayout.addView(o25Var, eff.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        o25Var.setPaused(false);
        TextView textView = new TextView(context);
        pl4.w(textView, d7c.d5, z6cVar, 1, 20.0f);
        textView.setGravity(17);
        h01[] h01VarArr = new h01[1];
        textView.setText(uo6.H(' ', "BoostStars", (int) boost.stars));
        TextView l = hd9.l(j2, textView, eff.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setBackground(d7c.Z(cn.M(20.0f), -6915073));
        l.setTextColor(-1);
        l.setTextSize(1, 11.33f);
        l.setPadding(cn.M(4.0f), 0, cn.M(8.33f), 0);
        l.setGravity(17);
        l.setTypeface(cn.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(uo6.H(' ', "BoostingBoostsCount", i3)));
        nr2 nr2Var = new nr2(2131231941, 2);
        nr2Var.r = 0.0f;
        nr2Var.s = cn.M(0.66f);
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
        l.setText(spannableStringBuilder);
        j2.addView(l, eff.t(-2, 20, 17, 20, 4, 20, 4));
        l2c l2cVar = new l2c(context, z6cVar);
        l2cVar.o(uo6.M0(2131753582, null), i, j, new hgb(h01VarArr, j, (byte) 6));
        l2cVar.g(uo6.M0(2131753581, null), uo6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = uo6.M0(2131753570, null);
            String M02 = uo6.M0(2131753569, null);
            i2 = 1;
            wxa wxaVar = new wxa(h01VarArr, j, boost, (byte) 3);
            h01VarArr = h01VarArr;
            l2cVar.j(M0, M02, wxaVar);
        } else {
            i2 = 1;
        }
        String M03 = uo6.M0(2131753617, null);
        String format = uo6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = uo6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        l2cVar.g(M03, uo6.a0(null, null, 2131742129, objArr), null, null);
        String M04 = uo6.M0(2131753562, null);
        String format3 = uo6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = uo6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        l2cVar.g(M04, uo6.a0(null, null, 2131742129, objArr2), null, null);
        j2.addView(l2cVar, eff.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        tj6 tj6Var = new tj6(context, z6cVar);
        f8c.X(tj6Var, d7c.t6, z6cVar);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        tj6Var.setTextSize(i2, 14.0f);
        tj6Var.setText(cn.R2(uo6.M0(2131744379, null), -1, 0, new zi1(context, (byte) 17), null));
        tj6Var.setGravity(17);
        j2.addView(tj6Var, eff.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        d81 d81Var = new d81(z6cVar, context, true);
        d81Var.i(uo6.M0(2131747396, null), false, true);
        d81Var.setOnClickListener(new g5(h01VarArr, (byte) 5));
        j2.addView(d81Var, eff.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.Q = j2;
        h01VarArr[0] = h;
        h.U0 = false;
        h.E();
        e T = LaunchActivity.T();
        if (!cn.S1() && !cn.w1(T)) {
            h01VarArr[0].U(T);
        }
        o25Var.setPaused(false);
        h01VarArr[0].show();
        h01VarArr[0].m(new gab(o25Var, (byte) 9));
    }

    public static ula r1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, vwc vwcVar, z6c z6cVar) {
        jl resellAmount;
        kl klVar = kl.a;
        if (tL_starGiftUnique == null) {
            resellAmount = jl.h(cq7.w1(i).r4.o.f(), klVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(kl.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(klVar);
        }
        ula ulaVar = new ula(context, z6cVar, i, resellAmount, new ut9(vwcVar, r8, (byte) 21));
        ula[] ulaVarArr = {ulaVar};
        ulaVar.show();
        return ulaVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final vwc vwcVar, z6c z6cVar) {
        int i;
        int i2;
        CharSequence l;
        h01[] h01VarArr;
        long j2;
        boolean z2 = false;
        h01 h = hd9.h(1, z6cVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        d81 d81Var = null;
        textView.setText(uo6.M0(2131747297, null));
        textView.setTextSize(1, 20.0f);
        int i3 = d7c.A6;
        f8c.X(textView, i3, z6cVar);
        linearLayout.addView(textView, eff.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        da8 da8Var = new da8(context, z6cVar);
        da8Var.setForceForceUseCenter(true);
        da8Var.setText(uo6.M0(2131747298, null));
        da8Var.setLeftPadding(cn.M(36.0f));
        f8c.X(editTextBoldCursor, i3, z6cVar);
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
        f8c.C(editTextBoldCursor, d7c.fg, z6cVar);
        f8c.l(editTextBoldCursor, 36, d7c.gg, z6cVar);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new mw0(da8Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout2.addView(imageView, eff.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, eff.p(-1, -2, 1.0f, 119));
        da8Var.e(editTextBoldCursor);
        da8Var.addView(linearLayout2, eff.e(-1, -2, 48));
        linearLayout.addView(da8Var, eff.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        f8c.X(textView2, d7c.u6, null);
        da8Var.addView(textView2, eff.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        tj6 tj6Var = new tj6(context, null);
        tj6Var.setText(cn.H2(cn.R2(uo6.M0(2131747300, null), -1, 0, new zi1(context, (byte) 18), null), true));
        tj6Var.setTextSize(1, 12.0f);
        f8c.X(tj6Var, d7c.t6, z6cVar);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        linearLayout.addView(tj6Var, eff.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final d81 g = bxb.g(24, z6cVar, context, true);
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 > 0) {
            i2 = 2131747296;
        } else {
            i2 = 2131747302;
        }
        g.i(uo6.M0(i2, null), false, true);
        linearLayout.addView(g, eff.o(-1, 48));
        if (i4 > 0 && z) {
            d81 g2 = bxb.g(24, z6cVar, context, false);
            g2.i(uo6.M0(2131747301, null), false, false);
            linearLayout.addView(g2, eff.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            d81Var = g2;
        }
        h.Q = linearLayout;
        final h01[] h01VarArr2 = {h};
        if (i4 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new ihb(editTextBoldCursor, da8Var, j, z, g, textView2));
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
                vwcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new qgb(editTextBoldCursor2, h01VarArr2, (byte) 1));
                return true;
            }
        });
        ogb ogbVar = new ogb(zArr, vwcVar, editTextBoldCursor, g, h01VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        g.setOnClickListener(ogbVar);
        if (d81Var != null) {
            d81 d81Var2 = d81Var;
            ogb ogbVar2 = new ogb(zArr, vwcVar, d81Var2, editTextBoldCursor2, h01VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            h01VarArr = h01VarArr2;
            d81Var2.setOnClickListener(ogbVar2);
        } else {
            h01VarArr = h01VarArr2;
        }
        h01VarArr[0].E();
        h01VarArr[0].setOnDismissListener(new xm4(editTextBoldCursor2, (byte) 3));
        h01VarArr[0].show();
        e R = LaunchActivity.R();
        if (R instanceof wx1) {
            z2 = ((wx1) R).ma();
        }
        qgb qgbVar = new qgb(h01VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        cn.h3(qgbVar, j2);
    }

    public static defpackage.h01 t1(final android.content.Context r63, final boolean r64, final long r65, final int r67, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r68, final defpackage.z6c r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eib.t1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, z6c):h01");
    }

    public static void u1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, z6c z6cVar) {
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
        t1(activity, false, 0L, i, starsTransaction, z6cVar);
    }

    public static void v1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, z6c z6cVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = cq7.w1(i).C1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        t1(context, false, 0L, i, starsTransaction, z6cVar);
    }

    @Override
    public final void A0(boolean z) {
        ep0 ep0Var = this.d0;
        if (ep0Var != null && ep0Var.f != z) {
            ep0Var.a(z, true);
        }
    }

    public final void A1() {
        float f;
        View view = this.a0;
        if (view == null) {
            return;
        }
        ep0 ep0Var = this.b0;
        float f2 = 0.0f;
        if (ep0Var == null) {
            f = 0.0f;
        } else {
            f = ep0Var.e;
        }
        ep0 ep0Var2 = this.c0;
        if (ep0Var2 != null) {
            f2 = ep0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * cn.M(44.0f)));
    }

    @Override
    public final void C0() {
        boolean z;
        w1("SAVE_BEFORE");
        super.C0();
        s2b s2bVar = this.Y;
        if (s2bVar != null && s2bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        un9 un9Var = this.c;
        if (un9Var != null && this.T >= 0) {
            this.U -= un9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        un9 un9Var = this.c;
        if (un9Var != null && this.Y != null && un9Var.getLayoutParams() != null) {
            int z = y50.z(48.0f, this.f0, -cn.M(8.0f));
            int z2 = y50.z(48.0f, this.g0, -cn.M(8.0f));
            cn.z3(this.c, 0, z, 0, z2);
            un9 un9Var2 = this.c;
            int i = -z;
            un9Var2.setPadding(un9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
            this.Y.A(i, -z2);
        }
    }

    public final void N0(ArrayList arrayList, jtc jtcVar) {
        boolean z;
        un9 un9Var;
        int i;
        w1("FILL_BEFORE");
        s2b s2bVar = this.Y;
        if (s2bVar != null && s2bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        zfb v = zfb.v(this.currentAccount, false);
        yrc yrcVar = new yrc(-2);
        yrcVar.c = (wb) super.w0(getParentActivity());
        arrayList.add(yrcVar);
        arrayList.add(yrc.k(this.m0));
        d81 d81Var = this.v0;
        if (d81Var != null) {
            if (getMessagesController().r4.L2.f) {
                i = 0;
            } else {
                i = 8;
            }
            d81Var.setVisibility(i);
        }
        arrayList.add(yrc.E(null));
        if (getMessagesController().r4.R2.f) {
            arrayList.add(bc.i(-4, getThemedColor(d7c.dk), id2.i0(uo6.M0(2131743215, null)), uo6.M0(2131743216, null)));
            arrayList.add(yrc.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(yrc.v(uo6.M0(2131744656, null)));
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = vhb.b;
                yrc M = yrc.M(vhb.class);
                M.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(yrc.q(arrayList.size(), 33));
            } else if (!v.y) {
                yrc c = yrc.c(-3, 2131230875, uo6.M0(2131744655, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(yrc.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(yrc.n(this.Z, -2));
            if (z && (un9Var = this.c) != null) {
                un9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(yrc.m(this.k0));
        }
        w1("FILL_AFTER");
    }

    public final void U0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eib.U0(int):void");
    }

    public final void V0(Context context) {
        if (cq7.w1(this.currentAccount).B2()) {
            i5.b(this.currentAccount);
        } else {
            new uhb(context, this.resourceProvider).show();
        }
    }

    public final void W0(Context context) {
        new uhb(context, this.resourceProvider).show();
    }

    public final void X0() {
        zfb.v(this.currentAccount, false).r();
        e85.c1(true, km0.a(this.currentAccount).b());
    }

    public final void Y0(yrc yrcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                b61.b0(this).I(2131624238, uo6.M0(2131744612, null), cn.W2(uo6.G((int) yrcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                zfb.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                b61.b0(this).Q(2131624012, 36, uo6.a0(null, null, 2131743327, str)).j();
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
        s2b s2bVar = new s2b(context);
        this.Y = s2bVar;
        boolean z2 = true;
        s2bVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            dx5 dx5Var = this.parentLayout;
            if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
                i = 0;
            } else {
                i = cn.m;
            }
            this.f0 = i;
            this.g0 = cn.n;
        }
        this.Y.setGeometry(new ef9(this, (byte) 17));
        this.Y.A(-y50.z(48.0f, this.f0, -cn.M(8.0f)), -y50.z(48.0f, this.g0, -cn.M(8.0f)));
        s2b s2bVar2 = this.Y;
        s2bVar2.getClass();
        this.Z = new a79((byte) 9, context, s2bVar2);
        this.X = new dib(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new a79((byte) 10, context, this);
        super.createView(context);
        dd5 dd5Var = this.s;
        getBaseSimpleGlass().j(dd5Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new yi0(this, new zgb(dd5Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.X.d;
        View view = new View(getParentActivity());
        this.a0 = view;
        view.setAlpha(0.0f);
        s2b s2bVar3 = this.Y;
        s2bVar3.addView(this.a0, s2bVar3.indexOfChild(frameLayout), eff.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        dgb dgbVar = new dgb(this, (byte) 0);
        k93 k93Var = k93.h;
        ep0 ep0Var = new ep0(0, dgbVar, k93Var, 380L, false);
        this.b0 = ep0Var;
        this.c0 = new ep0(1, new dgb(this, (byte) 1), k93Var, 380L, false);
        this.d0 = new ep0(2, new dgb(this, (byte) 2), k93Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.N()) {
            z = false;
        } else {
            z = true;
        }
        ep0Var.a(z, false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new wbb(this, (byte) 1));
        z1();
        ho0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(che.m(this.resourceProvider));
        c.r(cn.M(9.66f));
        c.s(cn.M(18.0f));
        frameLayout.setBackground(c);
        dx5 dx5Var2 = this.parentLayout;
        if (dx5Var2 != null && ((ActionBarLayout) dx5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V = frameLayout2;
        frameLayout2.setClickable(true);
        o25 o25Var = new o25(context, 1, 2);
        this.W = o25Var;
        e25 e25Var = o25Var.b;
        e25Var.z = d7c.Ok;
        e25Var.A = d7c.Pk;
        e25Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, eff.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        q0(uo6.M0(2131743664, null), cn.H2(cn.R2(uo6.M0(2131743661, null), -1, 0, new zi1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93Var);
        rh3Var.n(350L);
        this.c.setItemAnimator(rh3Var);
        this.c.setOnItemClickListener(new nf9(this, (byte) 13));
        ns4 ns4Var = new ns4(getParentActivity());
        this.l0 = ns4Var;
        this.s.addView(ns4Var, eff.c(-1.0f, -1));
        zfb v = zfb.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, cn.M(24.0f), 0, cn.M(10.0f));
        kp kpVar = new kp(getParentActivity(), false, true, false);
        this.o0 = kpVar;
        kpVar.setTypeface(cn.o());
        this.o0.setTextSize(cn.M(32.0f));
        this.o0.setGravity(17);
        f8c.U(this.o0, d7c.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        a06 a06Var = new a06(42.0f, this.currentAccount, this.o0);
        vi9 vi9Var = new vi9(2131624229, cn.M(42.0f), cn.M(42.0f));
        ImageReceiver imageReceiver = a06Var.b;
        imageReceiver.f0(vi9Var);
        imageReceiver.L(2);
        a06Var.f = false;
        a06Var.h = -cn.M(3.0f);
        this.n0.setSpan(a06Var, 0, 1, 33);
        this.m0.addView(this.o0, eff.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(uo6.M0(2131742136, null));
        f8c.X(this.p0, d7c.t6, this.resourceProvider);
        this.m0.addView(this.p0, eff.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        ff6 ff6Var = new ff6((byte) 27, getParentActivity(), this);
        this.r0 = ff6Var;
        frameLayout3.addView(ff6Var);
        d81 d81Var = new d81(this.resourceProvider, getParentActivity(), true);
        this.s0 = d81Var;
        d81Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final eib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                eib eibVar = this.b;
                switch (b) {
                    case 0:
                        eibVar.V0(context2);
                        return;
                    default:
                        eibVar.W0(context2);
                        return;
                }
            }
        });
        this.r0.addView(this.s0, eff.e(-1, 48, 119));
        r7c r7cVar = new r7c((byte) 19, getParentActivity(), this);
        this.t0 = r7cVar;
        frameLayout3.addView(r7cVar);
        d81 d81Var2 = new d81(this.resourceProvider, getParentActivity(), true);
        this.u0 = d81Var2;
        d81Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new nr2(2131231991, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) uo6.M0(2131744418, null));
        this.u0.i(spannableStringBuilder, false, true);
        this.u0.setOnClickListener(new View.OnClickListener(this) {
            public final eib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                eib eibVar = this.b;
                switch (b) {
                    case 0:
                        eibVar.V0(context2);
                        return;
                    default:
                        eibVar.W0(context2);
                        return;
                }
            }
        });
        this.t0.addView(this.u0, eff.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        d81 d81Var3 = new d81(this.resourceProvider, getParentActivity(), true);
        this.q0 = d81Var3;
        d81Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new nr2(2131231987, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) uo6.M0(2131744475, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) {
            public final eib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                eib eibVar = this.b;
                switch (b) {
                    case 0:
                        eibVar.presentFragment(new vv0(0, eibVar.getUserConfig().e()));
                        return;
                    default:
                        eibVar.X0();
                        return;
                }
            }
        });
        this.t0.addView(this.q0, eff.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout3, eff.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        d81 d81Var4 = new d81(this.resourceProvider, getParentActivity(), false);
        this.v0 = d81Var4;
        d81Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new nr2(2131231904, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) uo6.M0(2131743662, null));
        this.v0.i(spannableStringBuilder3, false, true);
        this.v0.setOnClickListener(new View.OnClickListener(this) {
            public final eib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                eib eibVar = this.b;
                switch (b) {
                    case 0:
                        eibVar.presentFragment(new vv0(0, eibVar.getUserConfig().e()));
                        return;
                    default:
                        eibVar.X0();
                        return;
                }
            }
        });
        this.m0.addView(this.v0, eff.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        zb zbVar = this.y0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        fw0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = fw0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (tL_starsRevenueStatus = h.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
            z2 = false;
        }
        y1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.B3;
        int i4 = v28.G3;
        int i5 = v28.F3;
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
            zfb v = zfb.v(this.currentAccount, false);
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
        } else if (i == v28.E3) {
            x1();
        } else if (i == v28.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        s2b s2bVar = this.Y;
        if (s2bVar == null || motionEvent == null || s2bVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void o0() {
        s2b s2bVar;
        w1("RESTORE_BEFORE");
        super.o0();
        if (this.i0 && (s2bVar = this.Y) != null && this.e0 != -1) {
            s2bVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.B3);
        v28.f(this.currentAccount).b(this, v28.E3);
        v28.f(this.currentAccount).b(this, v28.F3);
        v28.f(this.currentAccount).b(this, v28.G3);
        v28.f(this.currentAccount).b(this, v28.I3);
        zfb.v(this.currentAccount, false).Q(true);
        zfb.v(this.currentAccount, false).P();
        zfb.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        un9 un9Var = this.c;
        if (un9Var != null) {
            un9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.B3);
        v28.f(this.currentAccount).n(this, v28.E3);
        v28.f(this.currentAccount).n(this, v28.F3);
        v28.f(this.currentAccount).n(this, v28.G3);
        v28.f(this.currentAccount).n(this, v28.I3);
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
        o25 o25Var = this.W;
        if (o25Var != null) {
            o25Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        o25 o25Var = this.W;
        if (o25Var != null) {
            o25Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override
    public final void p0() {
        this.s.addView(this.Y, eff.c(-1.0f, -1));
        this.Y.v(this.c, new dgb(this, (byte) 3));
        s2b s2bVar = this.Y;
        dib dibVar = this.X;
        s2bVar.y(dibVar, dibVar.b, new wfa((byte) 22));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(eff.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override
    public final zn9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new my8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.y0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final bi6 s0(Context context) {
        s2b s2bVar = this.Y;
        s2bVar.getClass();
        return new bk2((Object) s2bVar, (byte) 5);
    }

    @Override
    public final udb t0() {
        return new jhb(getParentActivity(), 75, 1);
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
            StringBuilder p = k09.p("Stars event=", str, " row=");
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
            a79 a79Var = this.Z;
            int i = 0;
            if (a79Var != null && a79Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            a79 a79Var2 = this.Z;
            if (a79Var2 == null) {
                top = 0;
            } else {
                top = a79Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            a79 a79Var3 = this.Z;
            if (a79Var3 != null) {
                i = a79Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            s2b s2bVar = this.Y;
            if (!s2bVar.a) {
                return;
            }
            s2bVar.b = Math.max(s2bVar.b, 30);
            s2bVar.f(str, null, 0, 0, true);
        }
    }

    public final void x1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        zfb v = zfb.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        d81 d81Var = this.s0;
        if (v.m().amount > 0) {
            i = 2131744603;
        } else {
            i = 2131744604;
        }
        d81Var.i(uo6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = fw0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        y1(z, true);
    }

    @Override
    public final float y0() {
        un9 un9Var = this.c;
        if (un9Var == null) {
            return 0.0f;
        }
        return un9Var.getY();
    }

    public final void y1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.x0 = z;
        ff6 ff6Var = this.r0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            ff6Var.setVisibility(0);
            this.t0.setVisibility(0);
            ViewPropertyAnimator animate = this.r0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final eib b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    eib eibVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                eibVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                eibVar.t0.setVisibility(8);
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
                public final eib b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    eib eibVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                eibVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                eibVar.t0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        ff6Var.animate().cancel();
        this.t0.animate().cancel();
        r7c r7cVar = this.t0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        r7cVar.setAlpha(f);
        ff6 ff6Var2 = this.r0;
        if (z) {
            f3 = 0.0f;
        }
        ff6Var2.setAlpha(f3);
        r7c r7cVar2 = this.t0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        r7cVar2.setVisibility(i);
        ff6 ff6Var3 = this.r0;
        if (z) {
            i2 = 8;
        }
        ff6Var3.setVisibility(i2);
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
