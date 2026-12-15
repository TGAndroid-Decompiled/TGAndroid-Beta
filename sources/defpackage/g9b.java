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
public final class g9b extends f75 implements kv7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public ex4 T;
    public f9b U;
    public eua V;
    public lz8 W;
    public View X;
    public on0 Y;
    public on0 Z;
    public on0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public lz8 h0;
    public on4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public jo l0;
    public TextView m0;
    public o61 n0;
    public q86 o0;
    public o61 p0;
    public jyb q0;
    public o61 r0;
    public o61 s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int b0 = -1;
    public final wea g0 = new wea(this, (byte) 27);

    public g9b() {
        this.N = true;
    }

    public static void D0(ctb ctbVar, int i, TL_stars.StarGift starGift, rxb rxbVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((zsb) ctbVar.g(fi6.M0(2131750251, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        oh6 oh6Var = new oh6(textView, bm.M(90.0f), 0, rxbVar);
        oh6Var.a(vxb.p1(0.21f, textView.getPaint().getColor()), vxb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(oh6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final a7b v = a7b.v(i, false);
            final long j = starGift.id;
            final kq9 kq9Var = new kq9(textView, (byte) 13);
            final boolean[] zArr = {false};
            final kv7[] kv7VarArr = {new kv7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    a7b a7bVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = ov7.I3) && (G = (a7bVar = a7b.this).G(j)) != null) {
                        zArr2[0] = true;
                        ov7.f(a7bVar.a).n(kv7VarArr[0], i4);
                        kq9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            ov7 f = ov7.f(i2);
            kv7 kv7Var = kv7VarArr[0];
            int i3 = ov7.I3;
            f.a(kv7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                ov7.f(i2).n(kv7VarArr[0], i3);
                kq9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = fi6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = fi6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(fi6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = fi6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = fi6.K("Gift2Availability4Value", i4, ',', fi6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void E0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new i8b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) str.concat(fi6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(fi6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(fi6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(fi6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(fi6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + bm.p0((int) Math.abs(j2), 0)));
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
            spannableStringBuilder.append((CharSequence) str.concat(fi6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fi6.M0(2131744644, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) fi6.H(',', "Stars", (int) j));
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
        return str.concat(fi6.E(Math.abs(j / 1000000000), ','));
    }

    public static String M0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return fi6.M0(2131744492, null);
        }
        if (starsTransaction.posts_search) {
            return fi6.M0(2131744496, null);
        }
        if (starsTransaction.premium_gift) {
            return fi6.M0(2131744495, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744504;
            } else {
                i5 = 2131744505;
            }
            return fi6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return fi6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return fi6.M0(2131744519, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return fi6.M0(2131744764, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return fi6.a0(null, null, 2131744721, fc.K0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return fi6.M0(2131749867, null);
                }
                boolean z2 = starsTransaction.refund;
                boolean z3 = starsTransaction.stargift_auction_bid;
                if (z2) {
                    if (z3) {
                        i4 = 2131749866;
                    } else if (starsAmount.amount > 0) {
                        if (starsTransaction.stargift_upgrade) {
                            i4 = 2131749863;
                        } else {
                            i4 = 2131749864;
                        }
                    } else {
                        i4 = 2131749865;
                    }
                    return fi6.M0(i4, null);
                }
                if (z3) {
                    i3 = 2131749869;
                } else if (starsAmount.amount > 0) {
                    i3 = 2131749868;
                } else if (starsTransaction.stargift_upgrade) {
                    i3 = 2131749860;
                } else {
                    i3 = 2131749861;
                }
                return fi6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return fi6.M0(2131744723, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return fi6.M0(2131744653, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744662;
                if (starsTransaction.sent_by != null) {
                    if (klc.D(ij7.s1(i).X1(Long.valueOf(ri3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744661;
                    }
                    return fi6.M0(i8, null);
                }
                return fi6.M0(2131744662, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = ri3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = wkc.t0;
                if (i9 >= 0) {
                    return klc.r(ij7.s1(i10).X1(Long.valueOf(n)));
                }
                TLRPC.Chat M0 = ij7.s1(i10).M0(Long.valueOf(-n));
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
                        i2 = 2131744511;
                        return fi6.M0(i2, null);
                    }
                }
                i2 = 2131744481;
                return fi6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return fi6.M0(2131744521, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return fi6.M0(2131744522, null);
                }
                return fi6.M0(2131744483, null);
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
        ip2 ip2Var = new ip2(2131231059, 0);
        ip2Var.d = false;
        ip2Var.r = 0.0f;
        ip2Var.s = f2;
        ip2Var.H = f3;
        ip2Var.I = f;
        ip2Var.J = f;
        spannableString.setSpan(ip2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "💎", "💎️");
        bm.L2(spannableStringBuilder, "💎", "💎 ");
        bm.L2(spannableStringBuilder, spannableString, "💎");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder U0(CharSequence charSequence) {
        return V0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, float f, ip2[] ip2VarArr) {
        return Z0(false, charSequence, f, ip2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder W0(CharSequence charSequence, boolean z) {
        return Y0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder X0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return Y0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, ip2[] ip2VarArr) {
        return Z0(z, charSequence, f, ip2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Z0(boolean z, CharSequence charSequence, float f, ip2[] ip2VarArr, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        ip2 ip2Var;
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
        if (ip2VarArr == null || (ip2Var = ip2VarArr[0]) == null) {
            if (z) {
                i = 2131231966;
            } else {
                i = 2131232317;
            }
            ip2Var = new ip2(i, 0);
            if (ip2VarArr != null) {
                ip2VarArr[0] = ip2Var;
            }
        }
        ip2Var.r = 0.0f;
        ip2Var.s = f2;
        ip2Var.H = f3;
        if (z) {
            ip2Var.d = false;
            float f4 = f * 0.2f;
            ip2Var.I = f4;
            ip2Var.J = f4;
        } else {
            ip2Var.I = f;
            ip2Var.J = f;
        }
        spannableString.setSpan(ip2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "⭐", "⭐️");
        bm.L2(spannableStringBuilder, "⭐", "⭐ ");
        bm.L2(spannableStringBuilder, spannableString, "⭐");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(boolean z, String str, ip2[] ip2VarArr) {
        ip2 ip2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (ip2VarArr == null || (ip2Var = ip2VarArr[0]) == null) {
            if (z) {
                i = 2131231966;
            } else {
                i = 2131232317;
            }
            ip2Var = new ip2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            ip2Var.I = f;
            ip2Var.J = f;
        }
        if (z) {
            ip2Var.d = false;
        }
        if (ip2VarArr != null) {
            ip2VarArr[0] = ip2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(ip2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "⭐", "⭐️");
        bm.L2(spannableStringBuilder, "⭐", "⭐ ");
        bm.L2(spannableStringBuilder, spannableString, "⭐");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(TL_stars.StarsAmount starsAmount, String str, ip2[] ip2VarArr) {
        return c1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, ip2VarArr);
    }

    public static android.text.SpannableStringBuilder c1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.ip2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g9b.c1(boolean, java.lang.CharSequence, float, ip2[]):android.text.SpannableStringBuilder");
    }

    public static w7b d1(mf0 mf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final zm3 zm3Var = new zm3(z, i2, str, imageReceiver, new boolean[1]);
        zm3Var.run();
        ov7 f = ov7.f(i2);
        if (z) {
            i = ov7.a3;
        } else {
            i = ov7.Z2;
        }
        return new w7b(f.h(mf0Var, i, new qmc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                zm3 zm3Var2 = zm3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        zm3Var2.run();
                        return;
                    default:
                        zm3Var2.run();
                        return;
                }
            }
        }), ov7.f(i2).h(mf0Var, ov7.A0, new qmc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                zm3 zm3Var2 = zm3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        zm3Var2.run();
                        return;
                    default:
                        zm3Var2.run();
                        return;
                }
            }
        }), (byte) 0);
    }

    public static void e1(mf0 mf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        d1(mf0Var, imageReceiver, str, false);
    }

    public static void f1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = uf4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(qt5.b(document), go4.m(i, i, "_"), qt5.c(x, document), go4.m(i, i, "_"), is3.d(document.thumbs, vxb.U6, 0.35f, false), 0L, null, null, 0);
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

    public static w7b h1(mf0 mf0Var, ImageReceiver imageReceiver, int i) {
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
        return d1(mf0Var, imageReceiver, str, false);
    }

    public static void i1(mf0 mf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        d1(mf0Var, imageReceiver, str, true);
    }

    public static void j1(Context context, int i, long j, TL_stories.Boost boost, rxb rxbVar) {
        int i2;
        if (context == null) {
            return;
        }
        vy0 g = ms9.g(1, rxbVar, context, false);
        LinearLayout i3 = ms9.i(context, 1);
        i3.setPadding(0, bm.M(20.0f), 0, bm.M(4.0f));
        i3.setClipChildren(false);
        i3.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i3.addView(frameLayout, x2f.t(-1, 150, 7, 0, 0, 0, 10));
        l8b l8bVar = new l8b(context, 70, 0);
        frameLayout.addView(l8bVar, x2f.c(-1.0f, -1));
        ex4 ex4Var = new ex4(context, 1, 2);
        uw4 uw4Var = ex4Var.b;
        uw4Var.z = vxb.Ok;
        uw4Var.A = vxb.Pk;
        uw4Var.b();
        ex4Var.setStarParticlesView(l8bVar);
        frameLayout.addView(ex4Var, x2f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ex4Var.setPaused(false);
        TextView textView = new TextView(context);
        zu2.s(textView, vxb.d5, rxbVar, 1, 20.0f);
        textView.setGravity(17);
        vy0[] vy0VarArr = new vy0[1];
        textView.setText(fi6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = zs8.m(i3, textView, x2f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(vxb.Y(bm.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(bm.M(4.0f), 0, bm.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(bm.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(fi6.H(' ', "BoostingBoostsCount", i4)));
        ip2 ip2Var = new ip2(2131231936, 2);
        ip2Var.r = 0.0f;
        ip2Var.s = bm.M(0.66f);
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        i3.addView(m, x2f.t(-2, 20, 17, 20, 4, 20, 4));
        ctb ctbVar = new ctb(context, rxbVar);
        ctbVar.o(fi6.M0(2131753614, null), i, j, new i7b(vy0VarArr, j, (byte) 6));
        ctbVar.g(fi6.M0(2131753613, null), fi6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = fi6.M0(2131753602, null);
            String M02 = fi6.M0(2131753601, null);
            i2 = 1;
            ew6 ew6Var = new ew6(vy0VarArr, j, boost, (byte) 28);
            vy0VarArr = vy0VarArr;
            ctbVar.j(M0, M02, ew6Var);
        } else {
            i2 = 1;
        }
        String M03 = fi6.M0(2131753649, null);
        String format = fi6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = fi6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        ctbVar.g(M03, fi6.a0(null, null, 2131742240, objArr), null, null);
        String M04 = fi6.M0(2131753594, null);
        String format3 = fi6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = fi6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        ctbVar.g(M04, fi6.a0(null, null, 2131742240, objArr2), null, null);
        i3.addView(ctbVar, x2f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        dd6 dd6Var = new dd6(context, rxbVar);
        xyb.X(dd6Var, vxb.t6, rxbVar);
        xyb.G(dd6Var, vxb.Rc, rxbVar);
        dd6Var.setTextSize(i2, 14.0f);
        dd6Var.setText(bm.Q2(fi6.M0(2131744486, null), -1, 0, new jh1(context, (byte) 17), null));
        dd6Var.setGravity(17);
        i3.addView(dd6Var, x2f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        o61 o61Var = new o61(rxbVar, context, true);
        o61Var.i(fi6.M0(2131747473, null), false, true);
        o61Var.setOnClickListener(new g5(vy0VarArr, (byte) 5));
        i3.addView(o61Var, x2f.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        g.N = i3;
        vy0VarArr[0] = g;
        g.R0 = false;
        g.G();
        e S = LaunchActivity.S();
        if (!bm.R1() && !bm.v1(S)) {
            vy0VarArr[0].U(S);
        }
        ex4Var.setPaused(false);
        vy0VarArr[0].show();
        vy0VarArr[0].n(new wea(ex4Var, (byte) 28));
    }

    public static cda k1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, jmc jmcVar, rxb rxbVar) {
        ik resellAmount;
        jk jkVar = jk.a;
        if (tL_starGiftUnique == null) {
            resellAmount = ik.h(ij7.s1(i).n4.o.f(), jkVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(jk.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(jkVar);
        }
        cda cdaVar = new cda(context, rxbVar, i, resellAmount, new qo9(jmcVar, r8, (byte) 16));
        cda[] cdaVarArr = {cdaVar};
        cdaVar.show();
        return cdaVarArr[0];
    }

    public static void l1(Context context, long j, boolean z, final jmc jmcVar, rxb rxbVar) {
        int i;
        int i2;
        CharSequence l;
        vy0[] vy0VarArr;
        long j2;
        boolean z2 = false;
        vy0 g = ms9.g(1, rxbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        o61 o61Var = null;
        textView.setText(fi6.M0(2131747374, null));
        textView.setTextSize(1, 20.0f);
        int i3 = vxb.A6;
        xyb.X(textView, i3, rxbVar);
        linearLayout.addView(textView, x2f.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        t28 t28Var = new t28(context, rxbVar);
        t28Var.setForceForceUseCenter(true);
        t28Var.setText(fi6.M0(2131747375, null));
        t28Var.setLeftPadding(bm.M(36.0f));
        xyb.X(editTextBoldCursor, i3, rxbVar);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = bm.M(16.0f);
        editTextBoldCursor.setPadding(bm.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        xyb.C(editTextBoldCursor, vxb.fg, rxbVar);
        xyb.l(editTextBoldCursor, 36, vxb.gg, rxbVar);
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new av0(t28Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232786);
        linearLayout2.addView(imageView, x2f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, x2f.p(-1, -2, 1.0f, 119));
        t28Var.e(editTextBoldCursor);
        t28Var.addView(linearLayout2, x2f.e(-1, -2, 48));
        linearLayout.addView(t28Var, x2f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        xyb.X(textView2, vxb.u6, null);
        t28Var.addView(textView2, x2f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        dd6 dd6Var = new dd6(context, null);
        dd6Var.setText(bm.G2(bm.Q2(fi6.M0(2131747377, null), -1, 0, new jh1(context, (byte) 18), null), true));
        dd6Var.setTextSize(1, 12.0f);
        xyb.X(dd6Var, vxb.t6, rxbVar);
        xyb.G(dd6Var, vxb.Rc, rxbVar);
        linearLayout.addView(dd6Var, x2f.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final o61 i4 = c4c.i(24, rxbVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747373;
        } else {
            i2 = 2131747379;
        }
        i4.i(fi6.M0(i2, null), false, true);
        linearLayout.addView(i4, x2f.o(-1, 48));
        if (i5 > 0 && z) {
            o61 i6 = c4c.i(24, rxbVar, context, false);
            i6.i(fi6.M0(2131747378, null), false, false);
            linearLayout.addView(i6, x2f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            o61Var = i6;
        }
        g.N = linearLayout;
        final vy0[] vy0VarArr2 = {g};
        if (i5 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new j8b(editTextBoldCursor, t28Var, j, z, i4, textView2));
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
                jmcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new r7b(editTextBoldCursor2, vy0VarArr2, (byte) 1));
                return true;
            }
        });
        p7b p7bVar = new p7b(zArr, jmcVar, editTextBoldCursor, i4, vy0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i4.setOnClickListener(p7bVar);
        if (o61Var != null) {
            o61 o61Var2 = o61Var;
            p7b p7bVar2 = new p7b(zArr, jmcVar, o61Var2, editTextBoldCursor2, vy0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            vy0VarArr = vy0VarArr2;
            o61Var2.setOnClickListener(p7bVar2);
        } else {
            vy0VarArr = vy0VarArr2;
        }
        vy0VarArr[0].G();
        vy0VarArr[0].setOnDismissListener(new di4(editTextBoldCursor2, (byte) 3));
        vy0VarArr[0].show();
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            z2 = ((gw1) Q).ba();
        }
        r7b r7bVar = new r7b(vy0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        bm.g3(r7bVar, j2);
    }

    public static defpackage.vy0 m1(final android.content.Context r63, final boolean r64, final long r65, final int r67, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r68, final defpackage.rxb r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g9b.m1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, rxb):vy0");
    }

    public static void n1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, rxb rxbVar) {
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
        m1(activity, false, 0L, i, starsTransaction, rxbVar);
    }

    public static void o1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, rxb rxbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = ij7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        m1(context, false, 0L, i, starsTransaction, rxbVar);
    }

    public static CharSequence u1(CharSequence charSequence, boolean z) {
        ip2[] ip2VarArr;
        snc c;
        if (z && (charSequence instanceof Spanned)) {
            for (ip2 ip2Var : (ip2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ip2.class)) {
                Drawable drawable = ip2Var.c;
                if (drawable != null && !(drawable instanceof snc) && (c = snc.c(a.b.getResources(), 2131231967, null)) != null) {
                    c.setBounds(ip2Var.c.getBounds());
                    ip2Var.c = c;
                    ip2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void F0() {
        s1();
        ag9 ag9Var = this.c;
        if (ag9Var != null && this.V != null && ag9Var.getLayoutParams() != null) {
            int z = o40.z(48.0f, this.c0, -bm.M(8.0f));
            int z2 = o40.z(48.0f, this.d0, -bm.M(8.0f));
            bm.y3(this.c, 0, z, 0, z2);
            ag9 ag9Var2 = this.c;
            int i = -z;
            ag9Var2.setPadding(ag9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - z2);
            this.V.A(i, -z2);
        }
    }

    public final void G0(ArrayList arrayList, kjc kjcVar) {
        boolean z;
        ag9 ag9Var;
        int i;
        p1("FILL_BEFORE");
        eua euaVar = this.V;
        if (euaVar != null && euaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        a7b v = a7b.v(this.currentAccount, false);
        zhc zhcVar = new zhc(-2);
        zhcVar.c = (wb) super.p0(getParentActivity());
        arrayList.add(zhcVar);
        arrayList.add(zhc.k(this.j0));
        o61 o61Var = this.s0;
        if (o61Var != null) {
            if (getMessagesController().n4.F2.f) {
                i = 0;
            } else {
                i = 8;
            }
            o61Var.setVisibility(i);
        }
        arrayList.add(zhc.E(null));
        if (getMessagesController().n4.L2.f) {
            arrayList.add(bc.i(-4, getThemedColor(vxb.dk), fb2.c0(fi6.M0(2131743324, null)), fi6.M0(2131743325, null)));
            arrayList.add(zhc.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(zhc.v(fi6.M0(2131744763, null)));
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = x8b.b;
                zhc M = zhc.M(x8b.class);
                M.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(zhc.q(arrayList.size(), 33));
            } else if (!v.y) {
                zhc c = zhc.c(-3, 2131230874, fi6.M0(2131744762, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(zhc.E(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(zhc.n(this.W, -2));
            if (z && (ag9Var = this.c) != null) {
                ag9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(zhc.m(this.h0));
        }
        p1("FILL_AFTER");
    }

    public final void N0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g9b.N0(int):void");
    }

    public final void O0(Context context) {
        if (ij7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new w8b(context, this.resourceProvider).show();
        }
    }

    public final void P0(Context context) {
        new w8b(context, this.resourceProvider).show();
    }

    public final void Q0() {
        a7b.v(this.currentAccount, false).r();
        r25.a1(true, zk0.a(this.currentAccount).b());
    }

    public final void R0(zhc zhcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                m41.b0(this).I(2131624224, fi6.M0(2131744719, null), bm.V2(fi6.G((int) zhcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                a7b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                m41.b0(this).Q(2131624012, 36, fi6.a0(null, null, 2131743436, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i;
        this.H = false;
        this.F = bm.M(238.0f);
        eua euaVar = new eua(context);
        this.V = euaVar;
        boolean z2 = true;
        euaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            dr5 dr5Var = this.parentLayout;
            if (dr5Var != null && ((ActionBarLayout) dr5Var).T0) {
                i = 0;
            } else {
                i = bm.m;
            }
            this.c0 = i;
            this.d0 = bm.n;
        }
        this.V.setGeometry(new hx8(this, (byte) 19));
        this.V.A(-o40.z(48.0f, this.c0, -bm.M(8.0f)), -o40.z(48.0f, this.d0, -bm.M(8.0f)));
        eua euaVar2 = this.V;
        euaVar2.getClass();
        this.W = new lz8((byte) 9, context, euaVar2);
        this.U = new f9b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new lz8((byte) 10, context, this);
        super.createView(context);
        e75 e75Var = this.s;
        getBaseSimpleGlass().j(e75Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new nh0(this, new a8b(e75Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.U.d;
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        eua euaVar3 = this.V;
        euaVar3.addView(this.X, euaVar3.indexOfChild(frameLayout), x2f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        e7b e7bVar = new e7b(this, (byte) 0);
        f73 f73Var = f73.h;
        on0 on0Var = new on0(0, e7bVar, f73Var, 380L, false);
        this.Y = on0Var;
        this.Z = new on0(1, new e7b(this, (byte) 1), f73Var, 380L, false);
        this.a0 = new on0(2, new e7b(this, (byte) 2), f73Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        on0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.k(new k8b(this, (byte) 0));
        s1();
        rm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(g4e.l(this.resourceProvider));
        c.r(bm.M(9.66f));
        c.s(bm.M(18.0f));
        frameLayout.setBackground(c);
        dr5 dr5Var2 = this.parentLayout;
        if (dr5Var2 != null && ((ActionBarLayout) dr5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        frameLayout2.setClickable(true);
        ex4 ex4Var = new ex4(context, 1, 2);
        this.T = ex4Var;
        uw4 uw4Var = ex4Var.b;
        uw4Var.z = vxb.Ok;
        uw4Var.A = vxb.Pk;
        uw4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, x2f.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        k0(fi6.M0(2131743771, null), bm.G2(bm.Q2(fi6.M0(2131743768, null), -1, 0, new jh1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73Var);
        ve3Var.n(350L);
        this.c.setItemAnimator(ve3Var);
        this.c.setOnItemClickListener(new dc9(this, (byte) 12));
        on4 on4Var = new on4(getParentActivity());
        this.i0 = on4Var;
        this.s.addView(on4Var, x2f.c(-1.0f, -1));
        a7b v = a7b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, bm.M(24.0f), 0, bm.M(10.0f));
        jo joVar = new jo(getParentActivity(), false, true, false);
        this.l0 = joVar;
        joVar.setTypeface(bm.o());
        this.l0.setTextSize(bm.M(32.0f));
        this.l0.setGravity(17);
        xyb.U(this.l0, vxb.A6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        yt5 yt5Var = new yt5(42.0f, this.currentAccount, this.l0);
        ab9 ab9Var = new ab9(2131624215, bm.M(42.0f), bm.M(42.0f));
        ImageReceiver imageReceiver = yt5Var.b;
        imageReceiver.g0(ab9Var);
        imageReceiver.M(2);
        yt5Var.f = false;
        yt5Var.h = -bm.M(3.0f);
        this.k0.setSpan(yt5Var, 0, 1, 33);
        this.j0.addView(this.l0, x2f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(fi6.M0(2131742247, null));
        xyb.X(this.m0, vxb.t6, this.resourceProvider);
        this.j0.addView(this.m0, x2f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        q86 q86Var = new q86((byte) 27, getParentActivity(), this);
        this.o0 = q86Var;
        frameLayout3.addView(q86Var);
        o61 o61Var = new o61(this.resourceProvider, getParentActivity(), true);
        this.p0 = o61Var;
        o61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) {
            public final g9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                g9b g9bVar = this.b;
                switch (b) {
                    case 0:
                        g9bVar.O0(context2);
                        return;
                    default:
                        g9bVar.P0(context2);
                        return;
                }
            }
        });
        this.o0.addView(this.p0, x2f.e(-1, 48, 119));
        jyb jybVar = new jyb((byte) 18, getParentActivity(), this);
        this.q0 = jybVar;
        frameLayout3.addView(jybVar);
        o61 o61Var2 = new o61(this.resourceProvider, getParentActivity(), true);
        this.r0 = o61Var2;
        o61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new ip2(2131231986, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fi6.M0(2131744525, null));
        this.r0.i(spannableStringBuilder, false, true);
        this.r0.setOnClickListener(new View.OnClickListener(this) {
            public final g9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                g9b g9bVar = this.b;
                switch (b) {
                    case 0:
                        g9bVar.O0(context2);
                        return;
                    default:
                        g9bVar.P0(context2);
                        return;
                }
            }
        });
        this.q0.addView(this.r0, x2f.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        o61 o61Var3 = new o61(this.resourceProvider, getParentActivity(), true);
        this.n0 = o61Var3;
        o61Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new ip2(2131231982, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) fi6.M0(2131744582, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) {
            public final g9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                g9b g9bVar = this.b;
                switch (b) {
                    case 0:
                        g9bVar.presentFragment(new ju0(0, g9bVar.getUserConfig().e()));
                        return;
                    default:
                        g9bVar.Q0();
                        return;
                }
            }
        });
        this.q0.addView(this.n0, x2f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout3, x2f.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        o61 o61Var4 = new o61(this.resourceProvider, getParentActivity(), false);
        this.s0 = o61Var4;
        o61Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new ip2(2131231899, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) fi6.M0(2131743769, null));
        this.s0.i(spannableStringBuilder3, false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final g9b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                g9b g9bVar = this.b;
                switch (b) {
                    case 0:
                        g9bVar.presentFragment(new ju0(0, g9bVar.getUserConfig().e()));
                        return;
                    default:
                        g9bVar.Q0();
                        return;
                }
            }
        });
        this.j0.addView(this.s0, x2f.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        q1();
        zb zbVar = this.v0;
        if (zbVar != null) {
            zbVar.O(false);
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
        int i3 = ov7.y3;
        int i4 = ov7.D3;
        int i5 = ov7.C3;
        if (i == i5 || i == i4 || i == i3) {
            p1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            v0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            i0();
        } else if (i == i5) {
            a7b v = a7b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                v0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                i0();
            }
        } else if (i == i4) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
            }
        } else if (i == ov7.B3) {
            q1();
        } else if (i == ov7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            q1();
        }
    }

    @Override
    public final void i0() {
        eua euaVar;
        p1("RESTORE_BEFORE");
        super.i0();
        if (this.f0 && (euaVar = this.V) != null && this.b0 != -1) {
            euaVar.a();
        }
        this.f0 = false;
        p1("RESTORE_AFTER");
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        eua euaVar = this.V;
        if (euaVar == null || motionEvent == null || euaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void j0() {
        this.s.addView(this.V, x2f.c(-1.0f, -1));
        this.V.v(this.c, new e7b(this, (byte) 3));
        eua euaVar = this.V;
        f9b f9bVar = this.U;
        euaVar.y(f9bVar, f9bVar.b, new gja((byte) 17));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(x2f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        F0();
    }

    @Override
    public final fg9 l0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new cr8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final lb6 m0(Context context) {
        eua euaVar = this.V;
        euaVar.getClass();
        return new wh2((Object) euaVar, (byte) 5);
    }

    @Override
    public final w4b n0() {
        return new l8b(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean onFragmentCreate() {
        ov7.f(this.currentAccount).b(this, ov7.y3);
        ov7.f(this.currentAccount).b(this, ov7.B3);
        ov7.f(this.currentAccount).b(this, ov7.C3);
        ov7.f(this.currentAccount).b(this, ov7.D3);
        ov7.f(this.currentAccount).b(this, ov7.F3);
        a7b.v(this.currentAccount, false).Q(true);
        a7b.v(this.currentAccount, false).P();
        a7b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ag9 ag9Var = this.c;
        if (ag9Var != null) {
            ag9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        ov7.f(this.currentAccount).n(this, ov7.y3);
        ov7.f(this.currentAccount).n(this, ov7.B3);
        ov7.f(this.currentAccount).n(this, ov7.C3);
        ov7.f(this.currentAccount).n(this, ov7.D3);
        ov7.f(this.currentAccount).n(this, ov7.F3);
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
        ex4 ex4Var = this.T;
        if (ex4Var != null) {
            ex4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ex4 ex4Var = this.T;
        if (ex4Var != null) {
            ex4Var.setPaused(false);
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
            StringBuilder p = zs8.p("Stars event=", str, " row=");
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
            lz8 lz8Var = this.W;
            int i = 0;
            if (lz8Var != null && lz8Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            lz8 lz8Var2 = this.W;
            if (lz8Var2 == null) {
                top = 0;
            } else {
                top = lz8Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            lz8 lz8Var3 = this.W;
            if (lz8Var3 != null) {
                i = lz8Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            eua euaVar = this.V;
            if (!euaVar.a) {
                return;
            }
            euaVar.b = Math.max(euaVar.b, 30);
            euaVar.f(str, null, 0, 0, true);
        }
    }

    public final void q1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        a7b v = a7b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) I0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        o61 o61Var = this.p0;
        if (v.m().amount > 0) {
            i = 2131744710;
        } else {
            i = 2131744711;
        }
        o61Var.i(fi6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        r1(z, true);
    }

    @Override
    public final float r0() {
        ag9 ag9Var = this.c;
        if (ag9Var == null) {
            return 0.0f;
        }
        return ag9Var.getY();
    }

    public final void r1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.u0 = z;
        q86 q86Var = this.o0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            q86Var.setVisibility(0);
            this.q0.setVisibility(0);
            ViewPropertyAnimator animate = this.o0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final g9b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    g9b g9bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                g9bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                g9bVar.q0.setVisibility(8);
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
                public final g9b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    g9b g9bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                g9bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                g9bVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        q86Var.animate().cancel();
        this.q0.animate().cancel();
        jyb jybVar = this.q0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        jybVar.setAlpha(f);
        q86 q86Var2 = this.o0;
        if (z) {
            f3 = 0.0f;
        }
        q86Var2.setAlpha(f3);
        jyb jybVar2 = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        jybVar2.setVisibility(i);
        q86 q86Var3 = this.o0;
        if (z) {
            i2 = 8;
        }
        q86Var3.setVisibility(i2);
    }

    @Override
    public final View s0() {
        return this.V;
    }

    public final void s1() {
        if (this.X == null) {
            return;
        }
        int M = bm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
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
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * bm.M(44.0f)));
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
        eua euaVar = this.V;
        if (euaVar != null && euaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        ag9 ag9Var = this.c;
        if (ag9Var != null && this.Q >= 0) {
            this.R -= ag9Var.getPaddingTop();
        }
        p1("SAVE_AFTER");
    }
}
