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
public final class s7b extends y85 implements uv7 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public ky4 W;
    public r7b X;
    public msa Y;
    public cu8 Z;
    public View a0;
    public fo0 b0;
    public fo0 c0;
    public fo0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public cu8 k0;
    public lo4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public vo o0;
    public TextView p0;
    public v61 q0;
    public j1b r0;
    public v61 s0;
    public oje t0;
    public v61 u0;
    public v61 v0;
    public boolean w0;
    public boolean x0;
    public xb y0;
    public int e0 = -1;
    public final zya j0 = new zya(this, (byte) 9);

    public s7b() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        so2[] so2VarArr;
        f9f c;
        if (z && (charSequence instanceof Spanned)) {
            for (so2 so2Var : (so2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), so2.class)) {
                Drawable drawable = so2Var.c;
                if (drawable != null && !(drawable instanceof f9f) && (c = f9f.c(a.b.getResources(), 2131231972, null)) != null) {
                    c.setBounds(so2Var.c.getBounds());
                    so2Var.c = c;
                    so2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(nee neeVar, int i, TL_stars.StarGift starGift, wie wieVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((kee) neeVar.g(ki6.M0(2131750180, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        th6 th6Var = new th6(textView, nm.M(90.0f), 0, wieVar);
        th6Var.a(aje.q1(0.21f, textView.getPaint().getColor()), aje.q1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(th6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final o5b v = o5b.v(i, false);
            final long j = starGift.id;
            final mo9 mo9Var = new mo9(textView, (byte) 16);
            final boolean[] zArr = {false};
            final uv7[] uv7VarArr = {new uv7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    o5b o5bVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = yv7.L3) && (G = (o5bVar = o5b.this).G(j)) != null) {
                        zArr2[0] = true;
                        yv7.f(o5bVar.a).n(uv7VarArr[0], i4);
                        mo9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            yv7 f = yv7.f(i2);
            uv7 uv7Var = uv7VarArr[0];
            int i3 = yv7.L3;
            f.a(uv7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                yv7.f(i2).n(uv7VarArr[0], i3);
                mo9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = ki6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = ki6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ki6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = ki6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = ki6.K("Gift2Availability4Value", i4, ',', ki6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new v6b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) str.concat(ki6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ki6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ki6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ki6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ki6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) str.concat(ki6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131744537, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) ki6.H(',', "Stars", (int) j));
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
        return str.concat(ki6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return ki6.M0(2131744385, null);
        }
        if (starsTransaction.posts_search) {
            return ki6.M0(2131744389, null);
        }
        if (starsTransaction.premium_gift) {
            return ki6.M0(2131744388, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744397;
            } else {
                i5 = 2131744398;
            }
            return ki6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return ki6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return ki6.M0(2131744412, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return ki6.M0(2131744657, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return ki6.a0(null, null, 2131744614, dc.R0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return ki6.M0(2131749796, null);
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
                    return ki6.M0(i4, null);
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
                return ki6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return ki6.M0(2131744616, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return ki6.M0(2131744546, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744555;
                if (starsTransaction.sent_by != null) {
                    if (n6f.D(gj7.w1(i).b2(Long.valueOf(fj3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744554;
                    }
                    return ki6.M0(i8, null);
                }
                return ki6.M0(2131744555, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = fj3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = b6f.w0;
                if (i9 >= 0) {
                    return n6f.r(gj7.w1(i10).b2(Long.valueOf(n)));
                }
                tub O0 = gj7.w1(i10).O0(Long.valueOf(-n));
                if (O0 == null) {
                    return "";
                }
                return O0.title;
            }
            vqc vqcVar = starsTransaction.peer;
            if (vqcVar instanceof arc) {
                if (!z) {
                    boolean z4 = starsTransaction.refund;
                    TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                    if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                        i2 = 2131744404;
                        return ki6.M0(i2, null);
                    }
                }
                i2 = 2131744374;
                return ki6.M0(i2, null);
            } else if (vqcVar instanceof crc) {
                return ki6.M0(2131744414, null);
            } else {
                if (vqcVar instanceof yqc) {
                    return ki6.M0(2131744415, null);
                }
                return ki6.M0(2131744376, null);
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
        so2 so2Var = new so2(2131231060, 0);
        so2Var.d = false;
        so2Var.r = 0.0f;
        so2Var.s = f2;
        so2Var.K = f3;
        so2Var.L = f;
        so2Var.M = f;
        spannableString.setSpan(so2Var, 0, spannableString.length() - 1, 33);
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

    public static SpannableStringBuilder c1(CharSequence charSequence, float f, so2[] so2VarArr) {
        return g1(false, charSequence, f, so2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder e1(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return f1(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, so2[] so2VarArr) {
        return g1(z, charSequence, f, so2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, so2[] so2VarArr, float f2, float f3, float f4) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        so2 so2Var;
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
        if (so2VarArr == null || (so2Var = so2VarArr[0]) == null) {
            if (z) {
                i = 2131231971;
            } else {
                i = 2131232322;
            }
            so2Var = new so2(i, 0);
            if (so2VarArr != null) {
                so2VarArr[0] = so2Var;
            }
        }
        so2Var.r = f2;
        so2Var.s = f3;
        so2Var.K = f4;
        if (z) {
            so2Var.d = false;
            float f5 = f * 0.2f;
            so2Var.L = f5;
            so2Var.M = f5;
        } else {
            so2Var.L = f;
            so2Var.M = f;
        }
        spannableString.setSpan(so2Var, 0, spannableString.length() - 1, 33);
        nm.N2(spannableStringBuilder, "⭐", "⭐️");
        nm.N2(spannableStringBuilder, "⭐", "⭐ ");
        nm.N2(spannableStringBuilder, spannableString, "⭐");
        nm.N2(spannableStringBuilder, "XTR", "XTR ");
        nm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, so2[] so2VarArr) {
        so2 so2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (so2VarArr == null || (so2Var = so2VarArr[0]) == null) {
            if (z) {
                i = 2131231971;
            } else {
                i = 2131232322;
            }
            so2Var = new so2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            so2Var.L = f;
            so2Var.M = f;
        }
        if (z) {
            so2Var.d = false;
        }
        if (so2VarArr != null) {
            so2VarArr[0] = so2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(so2Var, 0, spannableString.length() - 1, 33);
        nm.N2(spannableStringBuilder, "⭐", "⭐️");
        nm.N2(spannableStringBuilder, "⭐", "⭐ ");
        nm.N2(spannableStringBuilder, spannableString, "⭐");
        nm.N2(spannableStringBuilder, "XTR", "XTR ");
        nm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(TL_stars.StarsAmount starsAmount, String str, so2[] so2VarArr) {
        return j1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, so2VarArr);
    }

    public static android.text.SpannableStringBuilder j1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.so2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s7b.j1(boolean, java.lang.CharSequence, float, so2[]):android.text.SpannableStringBuilder");
    }

    public static k6b k1(cg0 cg0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final mn3 mn3Var = new mn3(z, i2, str, imageReceiver, new boolean[1]);
        mn3Var.run();
        yv7 f = yv7.f(i2);
        if (z) {
            i = yv7.a3;
        } else {
            i = yv7.Z2;
        }
        return new k6b(f.h(cg0Var, i, new d8f() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                mn3 mn3Var2 = mn3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        mn3Var2.run();
                        return;
                    default:
                        mn3Var2.run();
                        return;
                }
            }
        }), yv7.f(i2).h(cg0Var, yv7.A0, new d8f() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                mn3 mn3Var2 = mn3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        mn3Var2.run();
                        return;
                    default:
                        mn3Var2.run();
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
        TLRPC.PhotoSize y = og4.y(document.thumbs, i, false, null, false);
        imageReceiver.X(yt5.b(document), rh4.o(i, i, "_"), yt5.c(y, document), rh4.o(i, i, "_"), at3.d(document.thumbs, aje.U6, 0.35f, false), 0L, null, null, 0);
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

    public static k6b o1(cg0 cg0Var, ImageReceiver imageReceiver, int i) {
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

    public static void q1(Context context, int i, long j, TL_stories.Boost boost, wie wieVar) {
        int i2;
        if (context == null) {
            return;
        }
        dz0 h = g59.h(1, wieVar, context, false);
        LinearLayout j2 = g59.j(context, 1);
        j2.setPadding(0, nm.M(20.0f), 0, nm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, nqh.t(-1, 150, 7, 0, 0, 0, 10));
        y6b y6bVar = new y6b(context, 70, 0);
        frameLayout.addView(y6bVar, nqh.c(-1.0f, -1));
        ky4 ky4Var = new ky4(context, 1, 2);
        ay4 ay4Var = ky4Var.b;
        ay4Var.z = aje.Ok;
        ay4Var.A = aje.Pk;
        ay4Var.b();
        ky4Var.setStarParticlesView(y6bVar);
        frameLayout.addView(ky4Var, nqh.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ky4Var.setPaused(false);
        TextView textView = new TextView(context);
        rh4.w(textView, aje.d5, wieVar, 1, 20.0f);
        textView.setGravity(17);
        dz0[] dz0VarArr = new dz0[1];
        textView.setText(ki6.H(' ', "BoostStars", (int) boost.stars));
        TextView l = g59.l(j2, textView, nqh.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setBackground(aje.Z(nm.M(20.0f), -6915073));
        l.setTextColor(-1);
        l.setTextSize(1, 11.33f);
        l.setPadding(nm.M(4.0f), 0, nm.M(8.33f), 0);
        l.setGravity(17);
        l.setTypeface(nm.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(ki6.H(' ', "BoostingBoostsCount", i3)));
        so2 so2Var = new so2(2131231941, 2);
        so2Var.r = 0.0f;
        so2Var.s = nm.M(0.66f);
        spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
        l.setText(spannableStringBuilder);
        j2.addView(l, nqh.t(-2, 20, 17, 20, 4, 20, 4));
        nee neeVar = new nee(context, wieVar);
        neeVar.o(ki6.M0(2131753582, null), i, j, new w5b(dz0VarArr, j, (byte) 6));
        neeVar.g(ki6.M0(2131753581, null), ki6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = ki6.M0(2131753570, null);
            String M02 = ki6.M0(2131753569, null);
            i2 = 1;
            eoa eoaVar = new eoa(dz0VarArr, j, boost, (byte) 3);
            dz0VarArr = dz0VarArr;
            neeVar.j(M0, M02, eoaVar);
        } else {
            i2 = 1;
        }
        String M03 = ki6.M0(2131753617, null);
        String format = ki6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = ki6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        neeVar.g(M03, ki6.a0(null, null, 2131742129, objArr), null, null);
        String M04 = ki6.M0(2131753562, null);
        String format3 = ki6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = ki6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        neeVar.g(M04, ki6.a0(null, null, 2131742129, objArr2), null, null);
        j2.addView(neeVar, nqh.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        kd6 kd6Var = new kd6(context, wieVar);
        cke.X(kd6Var, aje.t6, wieVar);
        cke.G(kd6Var, aje.Rc, wieVar);
        kd6Var.setTextSize(i2, 14.0f);
        kd6Var.setText(nm.S2(ki6.M0(2131744379, null), -1, 0, new qh1(context, (byte) 17), null));
        kd6Var.setGravity(17);
        j2.addView(kd6Var, nqh.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        v61 v61Var = new v61(wieVar, context, true);
        v61Var.i(ki6.M0(2131747396, null), false, true);
        v61Var.setOnClickListener(new g5(dz0VarArr, (byte) 5));
        j2.addView(v61Var, nqh.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.Q = j2;
        dz0VarArr[0] = h;
        h.U0 = false;
        h.D();
        e T = LaunchActivity.T();
        if (!nm.S1() && !nm.w1(T)) {
            dz0VarArr[0].U(T);
        }
        ky4Var.setPaused(false);
        dz0VarArr[0].show();
        dz0VarArr[0].m(new zya(ky4Var, (byte) 10));
    }

    public static kca r1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, w7f w7fVar, wie wieVar) {
        uk resellAmount;
        vk vkVar = vk.a;
        if (tL_starGiftUnique == null) {
            resellAmount = uk.h(gj7.w1(i).r4.o.f(), vkVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(vk.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(vkVar);
        }
        kca kcaVar = new kca(context, wieVar, i, resellAmount, new jl9(w7fVar, r8, (byte) 21));
        kca[] kcaVarArr = {kcaVar};
        kcaVar.show();
        return kcaVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final w7f w7fVar, wie wieVar) {
        int i;
        int i2;
        CharSequence l;
        dz0[] dz0VarArr;
        long j2;
        boolean z2 = false;
        dz0 h = g59.h(1, wieVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        v61 v61Var = null;
        textView.setText(ki6.M0(2131747297, null));
        textView.setTextSize(1, 20.0f);
        int i3 = aje.A6;
        cke.X(textView, i3, wieVar);
        linearLayout.addView(textView, nqh.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        f38 f38Var = new f38(context, wieVar);
        f38Var.setForceForceUseCenter(true);
        f38Var.setText(ki6.M0(2131747298, null));
        f38Var.setLeftPadding(nm.M(36.0f));
        cke.X(editTextBoldCursor, i3, wieVar);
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
        cke.C(editTextBoldCursor, aje.fg, wieVar);
        cke.l(editTextBoldCursor, 36, aje.gg, wieVar);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new iv0(f38Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout2.addView(imageView, nqh.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, nqh.p(-1, -2, 1.0f, 119));
        f38Var.e(editTextBoldCursor);
        f38Var.addView(linearLayout2, nqh.e(-1, -2, 48));
        linearLayout.addView(f38Var, nqh.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        cke.X(textView2, aje.u6, null);
        f38Var.addView(textView2, nqh.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        kd6 kd6Var = new kd6(context, null);
        kd6Var.setText(nm.I2(nm.S2(ki6.M0(2131747300, null), -1, 0, new qh1(context, (byte) 18), null), true));
        kd6Var.setTextSize(1, 12.0f);
        cke.X(kd6Var, aje.t6, wieVar);
        cke.G(kd6Var, aje.Rc, wieVar);
        linearLayout.addView(kd6Var, nqh.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final v61 h2 = emb.h(24, wieVar, context, true);
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i4 > 0) {
            i2 = 2131747296;
        } else {
            i2 = 2131747302;
        }
        h2.i(ki6.M0(i2, null), false, true);
        linearLayout.addView(h2, nqh.o(-1, 48));
        if (i4 > 0 && z) {
            v61 h3 = emb.h(24, wieVar, context, false);
            h3.i(ki6.M0(2131747301, null), false, false);
            linearLayout.addView(h3, nqh.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            v61Var = h3;
        }
        h.Q = linearLayout;
        final dz0[] dz0VarArr2 = {h};
        if (i4 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new w6b(editTextBoldCursor, f38Var, j, z, h2, textView2));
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
                w7fVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new f6b(editTextBoldCursor2, dz0VarArr2, (byte) 1));
                return true;
            }
        });
        d6b d6bVar = new d6b(zArr, w7fVar, editTextBoldCursor, h2, dz0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        h2.setOnClickListener(d6bVar);
        if (v61Var != null) {
            v61 v61Var2 = v61Var;
            d6b d6bVar2 = new d6b(zArr, w7fVar, v61Var2, editTextBoldCursor2, dz0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            dz0VarArr = dz0VarArr2;
            v61Var2.setOnClickListener(d6bVar2);
        } else {
            dz0VarArr = dz0VarArr2;
        }
        dz0VarArr[0].D();
        dz0VarArr[0].setOnDismissListener(new aj4(editTextBoldCursor2, (byte) 3));
        dz0VarArr[0].show();
        e R = LaunchActivity.R();
        if (R instanceof yv1) {
            z2 = ((yv1) R).pa();
        }
        f6b f6bVar = new f6b(dz0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        nm.i3(f6bVar, j2);
    }

    public static defpackage.dz0 t1(final android.content.Context r61, final boolean r62, final long r63, final int r65, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r66, final defpackage.wie r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s7b.t1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, wie):dz0");
    }

    public static void u1(Activity activity, int i, int i2, jdc jdcVar, wie wieVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = null;
        starsTransaction.description = null;
        starsTransaction.photo = null;
        ?? tLObject = new TLObject();
        starsTransaction.peer = tLObject;
        tLObject.peer = jdcVar.peer;
        starsTransaction.date = i2;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(jdcVar.total_amount);
        starsTransaction.id = jdcVar.charge.id;
        starsTransaction.refund = true;
        t1(activity, false, 0L, i, starsTransaction, wieVar);
    }

    public static void v1(Context context, int i, efd efdVar, wie wieVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = efdVar.title;
        starsTransaction.description = efdVar.description;
        starsTransaction.photo = efdVar.photo;
        ?? tLObject = new TLObject();
        starsTransaction.peer = tLObject;
        tLObject.peer = gj7.w1(i).C1(efdVar.bot_id);
        starsTransaction.date = efdVar.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-efdVar.total_amount);
        starsTransaction.id = efdVar.transaction_id;
        t1(context, false, 0L, i, starsTransaction, wieVar);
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
        msa msaVar = this.Y;
        if (msaVar != null && msaVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        kf9 kf9Var = this.c;
        if (kf9Var != null && this.T >= 0) {
            this.U -= kf9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        kf9 kf9Var = this.c;
        if (kf9Var != null && this.Y != null && kf9Var.getLayoutParams() != null) {
            int z = h50.z(48.0f, this.f0, -nm.M(8.0f));
            int z2 = h50.z(48.0f, this.g0, -nm.M(8.0f));
            nm.A3(this.c, 0, z, 0, z2);
            kf9 kf9Var2 = this.c;
            int i = -z;
            kf9Var2.setPadding(kf9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
            this.Y.A(i, -z2);
        }
    }

    public final void N0(ArrayList arrayList, o4f o4fVar) {
        boolean z;
        kf9 kf9Var;
        int i;
        w1("FILL_BEFORE");
        msa msaVar = this.Y;
        if (msaVar != null && msaVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        o5b v = o5b.v(this.currentAccount, false);
        d3f d3fVar = new d3f(-2);
        d3fVar.c = (ub) super.w0(getParentActivity());
        arrayList.add(d3fVar);
        arrayList.add(d3f.k(this.m0));
        v61 v61Var = this.v0;
        if (v61Var != null) {
            if (getMessagesController().r4.M2.f) {
                i = 0;
            } else {
                i = 8;
            }
            v61Var.setVisibility(i);
        }
        arrayList.add(d3f.E(null));
        if (getMessagesController().r4.S2.f) {
            arrayList.add(zb.i(-4, getThemedColor(aje.dk), ab2.j0(ki6.M0(2131743215, null)), ki6.M0(2131743216, null)));
            arrayList.add(d3f.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(d3f.v(ki6.M0(2131744656, null)));
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = j7b.b;
                d3f M = d3f.M(j7b.class);
                M.H = (qqc) v.v.get(i2);
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(d3f.q(arrayList.size(), 33));
            } else if (!v.y) {
                d3f c = d3f.c(-3, 2131230875, ki6.M0(2131744655, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(d3f.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(d3f.n(this.Z, -2));
            if (z && (kf9Var = this.c) != null) {
                kf9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(d3f.m(this.k0));
        }
        w1("FILL_AFTER");
    }

    public final void U0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s7b.U0(int):void");
    }

    public final void V0(Context context) {
        if (gj7.w1(this.currentAccount).B2()) {
            jog.b(this.currentAccount);
        } else {
            new i7b(context, this.resourceProvider).show();
        }
    }

    public final void W0(Context context) {
        new i7b(context, this.resourceProvider).show();
    }

    public final void X0() {
        o5b.v(this.currentAccount, false).r();
        z35.c1(true, ml0.a(this.currentAccount).b());
    }

    public final void Y0(d3f d3fVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                u41.b0(this).I(2131624238, ki6.M0(2131744612, null), nm.X2(ki6.G((int) d3fVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                o5b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                u41.b0(this).Q(2131624012, 36, ki6.a0(null, null, 2131743327, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        pqc pqcVar;
        int i;
        this.K = false;
        this.I = nm.M(238.0f);
        msa msaVar = new msa(context);
        this.Y = msaVar;
        boolean z2 = true;
        msaVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            jr5 jr5Var = this.parentLayout;
            if (jr5Var != null && ((ActionBarLayout) jr5Var).W0) {
                i = 0;
            } else {
                i = nm.m;
            }
            this.f0 = i;
            this.g0 = nm.n;
        }
        this.Y.setGeometry(new x6b(this, (byte) 0));
        this.Y.A(-h50.z(48.0f, this.f0, -nm.M(8.0f)), -h50.z(48.0f, this.g0, -nm.M(8.0f)));
        msa msaVar2 = this.Y;
        msaVar2.getClass();
        this.Z = new cu8((byte) 10, context, msaVar2);
        this.X = new r7b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new cu8((byte) 11, context, this);
        super.createView(context);
        x85 x85Var = this.s;
        getBaseSimpleGlass().j(x85Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new ci0(this, new o6b(x85Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.X.d;
        View view = new View(getParentActivity());
        this.a0 = view;
        view.setAlpha(0.0f);
        msa msaVar3 = this.Y;
        msaVar3.addView(this.a0, msaVar3.indexOfChild(frameLayout), nqh.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        s5b s5bVar = new s5b(this, (byte) 0);
        h63 h63Var = h63.h;
        fo0 fo0Var = new fo0(0, s5bVar, h63Var, 380L, false);
        this.b0 = fo0Var;
        this.c0 = new fo0(1, new s5b(this, (byte) 1), h63Var, 380L, false);
        this.d0 = new fo0(2, new s5b(this, (byte) 2), h63Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.N()) {
            z = false;
        } else {
            z = true;
        }
        fo0Var.a(z, false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new hsa(this, (byte) 4));
        z1();
        in0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(ksg.m(this.resourceProvider));
        c.r(nm.M(9.66f));
        c.s(nm.M(18.0f));
        frameLayout.setBackground(c);
        jr5 jr5Var2 = this.parentLayout;
        if (jr5Var2 != null && ((ActionBarLayout) jr5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V = frameLayout2;
        frameLayout2.setClickable(true);
        ky4 ky4Var = new ky4(context, 1, 2);
        this.W = ky4Var;
        ay4 ay4Var = ky4Var.b;
        ay4Var.z = aje.Ok;
        ay4Var.A = aje.Pk;
        ay4Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, nqh.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        r0(ki6.M0(2131743664, null), nm.I2(nm.S2(ki6.M0(2131743661, null), -1, 0, new qh1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63Var);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        this.c.setOnItemClickListener(new i79(this, (byte) 13));
        lo4 lo4Var = new lo4(getParentActivity());
        this.l0 = lo4Var;
        this.s.addView(lo4Var, nqh.c(-1.0f, -1));
        o5b v = o5b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, nm.M(24.0f), 0, nm.M(10.0f));
        vo voVar = new vo(getParentActivity(), false, true, false);
        this.o0 = voVar;
        voVar.setTypeface(nm.o());
        this.o0.setTextSize(nm.M(32.0f));
        this.o0.setGravity(17);
        cke.U(this.o0, aje.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        gu5 gu5Var = new gu5(42.0f, this.currentAccount, this.o0);
        pa9 pa9Var = new pa9(2131624229, nm.M(42.0f), nm.M(42.0f));
        ImageReceiver imageReceiver = gu5Var.b;
        imageReceiver.e0(pa9Var);
        imageReceiver.L(2);
        gu5Var.f = false;
        gu5Var.h = -nm.M(3.0f);
        this.n0.setSpan(gu5Var, 0, 1, 33);
        this.m0.addView(this.o0, nqh.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(ki6.M0(2131742136, null));
        cke.X(this.p0, aje.t6, this.resourceProvider);
        this.m0.addView(this.p0, nqh.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        j1b j1bVar = new j1b((byte) 1, getParentActivity(), this);
        this.r0 = j1bVar;
        frameLayout3.addView(j1bVar);
        v61 v61Var = new v61(this.resourceProvider, getParentActivity(), true);
        this.s0 = v61Var;
        v61Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final s7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                s7b s7bVar = this.b;
                switch (b) {
                    case 0:
                        s7bVar.V0(context2);
                        return;
                    default:
                        s7bVar.W0(context2);
                        return;
                }
            }
        });
        this.r0.addView(this.s0, nqh.e(-1, 48, 119));
        oje ojeVar = new oje((byte) 20, getParentActivity(), this);
        this.t0 = ojeVar;
        frameLayout3.addView(ojeVar);
        v61 v61Var2 = new v61(this.resourceProvider, getParentActivity(), true);
        this.u0 = v61Var2;
        v61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new so2(2131231991, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ki6.M0(2131744418, null));
        this.u0.i(spannableStringBuilder, false, true);
        this.u0.setOnClickListener(new View.OnClickListener(this) {
            public final s7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                s7b s7bVar = this.b;
                switch (b) {
                    case 0:
                        s7bVar.V0(context2);
                        return;
                    default:
                        s7bVar.W0(context2);
                        return;
                }
            }
        });
        this.t0.addView(this.u0, nqh.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        v61 v61Var3 = new v61(this.resourceProvider, getParentActivity(), true);
        this.q0 = v61Var3;
        v61Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new so2(2131231987, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) ki6.M0(2131744475, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) {
            public final s7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                s7b s7bVar = this.b;
                switch (b) {
                    case 0:
                        s7bVar.presentFragment(new ru0(0, s7bVar.getUserConfig().e()));
                        return;
                    default:
                        s7bVar.X0();
                        return;
                }
            }
        });
        this.t0.addView(this.q0, nqh.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout3, nqh.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        v61 v61Var4 = new v61(this.resourceProvider, getParentActivity(), false);
        this.v0 = v61Var4;
        v61Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new so2(2131231904, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) ki6.M0(2131743662, null));
        this.v0.i(spannableStringBuilder3, false, true);
        this.v0.setOnClickListener(new View.OnClickListener(this) {
            public final s7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                s7b s7bVar = this.b;
                switch (b) {
                    case 0:
                        s7bVar.presentFragment(new ru0(0, s7bVar.getUserConfig().e()));
                        return;
                    default:
                        s7bVar.X0();
                        return;
                }
            }
        });
        this.m0.addView(this.v0, nqh.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        xb xbVar = this.y0;
        if (xbVar != null) {
            xbVar.O(false);
        }
        bv0.g(this.currentAccount).r(getUserConfig().e());
        egd h = bv0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (pqcVar = h.status) == null || !pqcVar.overall_revenue.positive()) {
            z2 = false;
        }
        y1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.B3;
        int i4 = yv7.G3;
        int i5 = yv7.F3;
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
            o5b v = o5b.v(this.currentAccount, false);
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
        } else if (i == yv7.E3) {
            x1();
        } else if (i == yv7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        msa msaVar = this.Y;
        if (msaVar == null || motionEvent == null || msaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.B3);
        yv7.f(this.currentAccount).b(this, yv7.E3);
        yv7.f(this.currentAccount).b(this, yv7.F3);
        yv7.f(this.currentAccount).b(this, yv7.G3);
        yv7.f(this.currentAccount).b(this, yv7.I3);
        o5b.v(this.currentAccount, false).Q(true);
        o5b.v(this.currentAccount, false).P();
        o5b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        kf9 kf9Var = this.c;
        if (kf9Var != null) {
            kf9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.B3);
        yv7.f(this.currentAccount).n(this, yv7.E3);
        yv7.f(this.currentAccount).n(this, yv7.F3);
        yv7.f(this.currentAccount).n(this, yv7.G3);
        yv7.f(this.currentAccount).n(this, yv7.I3);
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
        ky4 ky4Var = this.W;
        if (ky4Var != null) {
            ky4Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ky4 ky4Var = this.W;
        if (ky4Var != null) {
            ky4Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override
    public final void p0() {
        msa msaVar;
        w1("RESTORE_BEFORE");
        super.p0();
        if (this.i0 && (msaVar = this.Y) != null && this.e0 != -1) {
            msaVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override
    public final void q0() {
        this.s.addView(this.Y, nqh.c(-1.0f, -1));
        this.Y.v(this.c, new s5b(this, (byte) 3));
        msa msaVar = this.Y;
        r7b r7bVar = this.X;
        msaVar.y(r7bVar, r7bVar.b, new t6a((byte) 22));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(nqh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override
    public final of9 s0() {
        xb xbVar = new xb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new xq8(this, (byte) 26), getResourceProvider(), (byte) 5);
        this.y0 = xbVar;
        xbVar.r = false;
        return xbVar;
    }

    @Override
    public final tb6 t0(Context context) {
        msa msaVar = this.Y;
        msaVar.getClass();
        return new ih2((Object) msaVar, (byte) 5);
    }

    @Override
    public final j3b u0() {
        return new y6b(getParentActivity(), 75, 1);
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
            StringBuilder p = vs8.p("Stars event=", str, " row=");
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
            cu8 cu8Var = this.Z;
            int i = 0;
            if (cu8Var != null && cu8Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            cu8 cu8Var2 = this.Z;
            if (cu8Var2 == null) {
                top = 0;
            } else {
                top = cu8Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            cu8 cu8Var3 = this.Z;
            if (cu8Var3 != null) {
                i = cu8Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            msa msaVar = this.Y;
            if (!msaVar.a) {
                return;
            }
            msaVar.b = Math.max(msaVar.b, 30);
            msaVar.f(str, null, 0, 0, true);
        }
    }

    public final void x1() {
        int i;
        pqc pqcVar;
        boolean z = false;
        o5b v = o5b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        v61 v61Var = this.s0;
        if (v.m().amount > 0) {
            i = 2131744603;
        } else {
            i = 2131744604;
        }
        v61Var.i(ki6.M0(i, null), true, true);
        egd h = bv0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (pqcVar = h.status) != null && pqcVar.overall_revenue.positive()) {
            z = true;
        }
        y1(z, true);
    }

    @Override
    public final float y0() {
        kf9 kf9Var = this.c;
        if (kf9Var == null) {
            return 0.0f;
        }
        return kf9Var.getY();
    }

    public final void y1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.x0 = z;
        j1b j1bVar = this.r0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            j1bVar.setVisibility(0);
            this.t0.setVisibility(0);
            ViewPropertyAnimator animate = this.r0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final s7b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    s7b s7bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                s7bVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                s7bVar.t0.setVisibility(8);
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
                public final s7b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    s7b s7bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                s7bVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                s7bVar.t0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        j1bVar.animate().cancel();
        this.t0.animate().cancel();
        oje ojeVar = this.t0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ojeVar.setAlpha(f);
        j1b j1bVar2 = this.r0;
        if (z) {
            f3 = 0.0f;
        }
        j1bVar2.setAlpha(f3);
        oje ojeVar2 = this.t0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        ojeVar2.setVisibility(i);
        j1b j1bVar3 = this.r0;
        if (z) {
            i2 = 8;
        }
        j1bVar3.setVisibility(i2);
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
