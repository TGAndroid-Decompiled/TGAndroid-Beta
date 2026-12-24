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
public final class fbb extends s75 implements tw7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public ox4 T;
    public ebb U;
    public bwa V;
    public g19 W;
    public View X;
    public mn0 Y;
    public mn0 Z;
    public mn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public g19 h0;
    public on4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public jo l0;
    public TextView m0;
    public l61 n0;
    public bm6 o0;
    public l61 p0;
    public d1c q0;
    public l61 r0;
    public l61 s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int b0 = -1;
    public final jha g0 = new jha(this, (byte) 25);

    public fbb() {
        this.N = true;
    }

    public static void D0(vvb vvbVar, int i, TL_stars.StarGift starGift, k0c k0cVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((svb) vvbVar.g(wi6.M0(2131750214, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        fi6 fi6Var = new fi6(textView, bm.M(90.0f), 0, k0cVar);
        fi6Var.a(p0c.p1(0.21f, textView.getPaint().getColor()), p0c.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(fi6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final a9b v = a9b.v(i, false);
            final long j = starGift.id;
            final gr9 gr9Var = new gr9(textView, (byte) 17);
            final boolean[] zArr = {false};
            final tw7[] tw7VarArr = {new tw7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    a9b a9bVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = xw7.L3) && (G = (a9bVar = a9b.this).G(j)) != null) {
                        zArr2[0] = true;
                        xw7.f(a9bVar.a).n(tw7VarArr[0], i4);
                        gr9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            xw7 f = xw7.f(i2);
            tw7 tw7Var = tw7VarArr[0];
            int i3 = xw7.L3;
            f.a(tw7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                xw7.f(i2).n(tw7VarArr[0], i3);
                gr9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = wi6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = wi6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(wi6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = wi6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = wi6.K("Gift2Availability4Value", i4, ',', wi6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void E0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new iab(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) str.concat(wi6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(wi6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(wi6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(wi6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(wi6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) str.concat(wi6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) wi6.M0(2131744565, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) wi6.H(',', "Stars", (int) j));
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
        return str.concat(wi6.E(Math.abs(j / 1000000000), ','));
    }

    public static String M0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return wi6.M0(2131744413, null);
        }
        if (starsTransaction.posts_search) {
            return wi6.M0(2131744417, null);
        }
        if (starsTransaction.premium_gift) {
            return wi6.M0(2131744416, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744425;
            } else {
                i5 = 2131744426;
            }
            return wi6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return wi6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return wi6.M0(2131744440, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return wi6.M0(2131744685, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return wi6.a0(null, null, 2131744642, fc.K0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return wi6.M0(2131749830, null);
                }
                boolean z2 = starsTransaction.refund;
                boolean z3 = starsTransaction.stargift_auction_bid;
                if (z2) {
                    if (z3) {
                        i4 = 2131749829;
                    } else if (starsAmount.amount > 0) {
                        if (starsTransaction.stargift_upgrade) {
                            i4 = 2131749826;
                        } else {
                            i4 = 2131749827;
                        }
                    } else {
                        i4 = 2131749828;
                    }
                    return wi6.M0(i4, null);
                }
                if (z3) {
                    i3 = 2131749832;
                } else if (starsAmount.amount > 0) {
                    i3 = 2131749831;
                } else if (starsTransaction.stargift_upgrade) {
                    i3 = 2131749823;
                } else {
                    i3 = 2131749824;
                }
                return wi6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return wi6.M0(2131744644, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return wi6.M0(2131744574, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744583;
                if (starsTransaction.sent_by != null) {
                    if (moc.D(pk7.u1(i).Z1(Long.valueOf(qi3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744582;
                    }
                    return wi6.M0(i8, null);
                }
                return wi6.M0(2131744583, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = qi3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = znc.t0;
                if (i9 >= 0) {
                    return moc.r(pk7.u1(i10).Z1(Long.valueOf(n)));
                }
                TLRPC.Chat M0 = pk7.u1(i10).M0(Long.valueOf(-n));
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
                        i2 = 2131744432;
                        return wi6.M0(i2, null);
                    }
                }
                i2 = 2131744402;
                return wi6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return wi6.M0(2131744442, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return wi6.M0(2131744443, null);
                }
                return wi6.M0(2131744404, null);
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
        gp2 gp2Var = new gp2(2131231059, 0);
        gp2Var.d = false;
        gp2Var.r = 0.0f;
        gp2Var.s = f2;
        gp2Var.H = f3;
        gp2Var.I = f;
        gp2Var.J = f;
        spannableString.setSpan(gp2Var, 0, spannableString.length() - 1, 33);
        bm.M2(spannableStringBuilder, "💎", "💎️");
        bm.M2(spannableStringBuilder, "💎", "💎 ");
        bm.M2(spannableStringBuilder, spannableString, "💎");
        bm.M2(spannableStringBuilder, "XTR", "XTR ");
        bm.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder U0(CharSequence charSequence) {
        return V0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, float f, gp2[] gp2VarArr) {
        return Z0(false, charSequence, f, gp2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder W0(CharSequence charSequence, boolean z) {
        return Y0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder X0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return Y0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, gp2[] gp2VarArr) {
        return Z0(z, charSequence, f, gp2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Z0(boolean z, CharSequence charSequence, float f, gp2[] gp2VarArr, float f2, float f3, float f4) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        gp2 gp2Var;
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
        if (gp2VarArr == null || (gp2Var = gp2VarArr[0]) == null) {
            if (z) {
                i = 2131231970;
            } else {
                i = 2131232321;
            }
            gp2Var = new gp2(i, 0);
            if (gp2VarArr != null) {
                gp2VarArr[0] = gp2Var;
            }
        }
        gp2Var.r = f2;
        gp2Var.s = f3;
        gp2Var.H = f4;
        if (z) {
            gp2Var.d = false;
            float f5 = f * 0.2f;
            gp2Var.I = f5;
            gp2Var.J = f5;
        } else {
            gp2Var.I = f;
            gp2Var.J = f;
        }
        spannableString.setSpan(gp2Var, 0, spannableString.length() - 1, 33);
        bm.M2(spannableStringBuilder, "⭐", "⭐️");
        bm.M2(spannableStringBuilder, "⭐", "⭐ ");
        bm.M2(spannableStringBuilder, spannableString, "⭐");
        bm.M2(spannableStringBuilder, "XTR", "XTR ");
        bm.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(boolean z, String str, gp2[] gp2VarArr) {
        gp2 gp2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (gp2VarArr == null || (gp2Var = gp2VarArr[0]) == null) {
            if (z) {
                i = 2131231970;
            } else {
                i = 2131232321;
            }
            gp2Var = new gp2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            gp2Var.I = f;
            gp2Var.J = f;
        }
        if (z) {
            gp2Var.d = false;
        }
        if (gp2VarArr != null) {
            gp2VarArr[0] = gp2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(gp2Var, 0, spannableString.length() - 1, 33);
        bm.M2(spannableStringBuilder, "⭐", "⭐️");
        bm.M2(spannableStringBuilder, "⭐", "⭐ ");
        bm.M2(spannableStringBuilder, spannableString, "⭐");
        bm.M2(spannableStringBuilder, "XTR", "XTR ");
        bm.M2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(TL_stars.StarsAmount starsAmount, String str, gp2[] gp2VarArr) {
        return c1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, gp2VarArr);
    }

    public static android.text.SpannableStringBuilder c1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.gp2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fbb.c1(boolean, java.lang.CharSequence, float, gp2[]):android.text.SpannableStringBuilder");
    }

    public static w9b d1(mf0 mf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final an3 an3Var = new an3(z, i2, str, imageReceiver, new boolean[1]);
        an3Var.run();
        xw7 f = xw7.f(i2);
        if (z) {
            i = xw7.a3;
        } else {
            i = xw7.Z2;
        }
        return new w9b(f.h(mf0Var, i, new cqc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                an3 an3Var2 = an3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        an3Var2.run();
                        return;
                    default:
                        an3Var2.run();
                        return;
                }
            }
        }), xw7.f(i2).h(mf0Var, xw7.A0, new cqc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                an3 an3Var2 = an3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        an3Var2.run();
                        return;
                    default:
                        an3Var2.run();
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
        TLRPC.PhotoSize y = uf4.y(document.thumbs, i, false, null, false);
        imageReceiver.X(gu5.b(document), ho4.m(i, i, "_"), gu5.c(y, document), ho4.m(i, i, "_"), os3.d(document.thumbs, p0c.U6, 0.35f, false), 0L, null, null, 0);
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

    public static w9b h1(mf0 mf0Var, ImageReceiver imageReceiver, int i) {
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

    public static void j1(Context context, int i, long j, TL_stories.Boost boost, k0c k0cVar) {
        int i2;
        if (context == null) {
            return;
        }
        ry0 g = nu9.g(1, k0cVar, context, false);
        LinearLayout i3 = nu9.i(context, 1);
        i3.setPadding(0, bm.M(20.0f), 0, bm.M(4.0f));
        i3.setClipChildren(false);
        i3.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i3.addView(frameLayout, n6f.t(-1, 150, 7, 0, 0, 0, 10));
        lab labVar = new lab(context, 70, 0);
        frameLayout.addView(labVar, n6f.c(-1.0f, -1));
        ox4 ox4Var = new ox4(context, 1, 2);
        ex4 ex4Var = ox4Var.b;
        ex4Var.z = p0c.Ok;
        ex4Var.A = p0c.Pk;
        ex4Var.b();
        ox4Var.setStarParticlesView(labVar);
        frameLayout.addView(ox4Var, n6f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ox4Var.setPaused(false);
        TextView textView = new TextView(context);
        xu2.s(textView, p0c.d5, k0cVar, 1, 20.0f);
        textView.setGravity(17);
        ry0[] ry0VarArr = new ry0[1];
        textView.setText(wi6.H(' ', "BoostStars", (int) boost.stars));
        TextView j2 = nu9.j(i3, textView, n6f.t(-1, -2, 17, 20, 0, 20, 4), context);
        j2.setBackground(p0c.Z(bm.M(20.0f), -6915073));
        j2.setTextColor(-1);
        j2.setTextSize(1, 11.33f);
        j2.setPadding(bm.M(4.0f), 0, bm.M(8.33f), 0);
        j2.setGravity(17);
        j2.setTypeface(bm.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(wi6.H(' ', "BoostingBoostsCount", i4)));
        gp2 gp2Var = new gp2(2131231940, 2);
        gp2Var.r = 0.0f;
        gp2Var.s = bm.M(0.66f);
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
        j2.setText(spannableStringBuilder);
        i3.addView(j2, n6f.t(-2, 20, 17, 20, 4, 20, 4));
        vvb vvbVar = new vvb(context, k0cVar);
        vvbVar.o(wi6.M0(2131753614, null), i, j, new i9b(ry0VarArr, j, (byte) 6));
        vvbVar.g(wi6.M0(2131753613, null), wi6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = wi6.M0(2131753602, null);
            String M02 = wi6.M0(2131753601, null);
            i2 = 1;
            kx6 kx6Var = new kx6(ry0VarArr, j, boost, (byte) 28);
            ry0VarArr = ry0VarArr;
            vvbVar.j(M0, M02, kx6Var);
        } else {
            i2 = 1;
        }
        String M03 = wi6.M0(2131753649, null);
        String format = wi6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = wi6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        vvbVar.g(M03, wi6.a0(null, null, 2131742157, objArr), null, null);
        String M04 = wi6.M0(2131753594, null);
        String format3 = wi6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = wi6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        vvbVar.g(M04, wi6.a0(null, null, 2131742157, objArr2), null, null);
        i3.addView(vvbVar, n6f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        ud6 ud6Var = new ud6(context, k0cVar);
        r1c.X(ud6Var, p0c.t6, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        ud6Var.setTextSize(i2, 14.0f);
        ud6Var.setText(bm.R2(wi6.M0(2131744407, null), -1, 0, new gh1(context, (byte) 17), null));
        ud6Var.setGravity(17);
        i3.addView(ud6Var, n6f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        l61 l61Var = new l61(k0cVar, context, true);
        l61Var.i(wi6.M0(2131747424, null), false, true);
        l61Var.setOnClickListener(new g5(ry0VarArr, (byte) 5));
        i3.addView(l61Var, n6f.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        g.N = i3;
        ry0VarArr[0] = g;
        g.R0 = false;
        g.F();
        e T = LaunchActivity.T();
        if (!bm.S1() && !bm.w1(T)) {
            ry0VarArr[0].U(T);
        }
        ox4Var.setPaused(false);
        ry0VarArr[0].show();
        ry0VarArr[0].n(new jha(ox4Var, (byte) 26));
    }

    public static efa k1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, vpc vpcVar, k0c k0cVar) {
        ik resellAmount;
        jk jkVar = jk.a;
        if (tL_starGiftUnique == null) {
            resellAmount = ik.h(pk7.u1(i).n4.o.f(), jkVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(jk.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(jkVar);
        }
        efa efaVar = new efa(context, k0cVar, i, resellAmount, new co9(vpcVar, r8, (byte) 21));
        efa[] efaVarArr = {efaVar};
        efaVar.show();
        return efaVarArr[0];
    }

    public static void l1(Context context, long j, boolean z, final vpc vpcVar, k0c k0cVar) {
        int i;
        int i2;
        CharSequence l;
        ry0[] ry0VarArr;
        long j2;
        boolean z2 = false;
        ry0 g = nu9.g(1, k0cVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        l61 l61Var = null;
        textView.setText(wi6.M0(2131747325, null));
        textView.setTextSize(1, 20.0f);
        int i3 = p0c.A6;
        r1c.X(textView, i3, k0cVar);
        linearLayout.addView(textView, n6f.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        n48 n48Var = new n48(context, k0cVar);
        n48Var.setForceForceUseCenter(true);
        n48Var.setText(wi6.M0(2131747326, null));
        n48Var.setLeftPadding(bm.M(36.0f));
        r1c.X(editTextBoldCursor, i3, k0cVar);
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
        r1c.C(editTextBoldCursor, p0c.fg, k0cVar);
        r1c.l(editTextBoldCursor, 36, p0c.gg, k0cVar);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new wu0(n48Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232790);
        linearLayout2.addView(imageView, n6f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, n6f.p(-1, -2, 1.0f, 119));
        n48Var.e(editTextBoldCursor);
        n48Var.addView(linearLayout2, n6f.e(-1, -2, 48));
        linearLayout.addView(n48Var, n6f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        r1c.X(textView2, p0c.u6, null);
        n48Var.addView(textView2, n6f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        ud6 ud6Var = new ud6(context, null);
        ud6Var.setText(bm.H2(bm.R2(wi6.M0(2131747328, null), -1, 0, new gh1(context, (byte) 18), null), true));
        ud6Var.setTextSize(1, 12.0f);
        r1c.X(ud6Var, p0c.t6, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        linearLayout.addView(ud6Var, n6f.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final l61 i4 = m0c.i(24, k0cVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747324;
        } else {
            i2 = 2131747330;
        }
        i4.i(wi6.M0(i2, null), false, true);
        linearLayout.addView(i4, n6f.o(-1, 48));
        if (i5 > 0 && z) {
            l61 i6 = m0c.i(24, k0cVar, context, false);
            i6.i(wi6.M0(2131747329, null), false, false);
            linearLayout.addView(i6, n6f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            l61Var = i6;
        }
        g.N = linearLayout;
        final ry0[] ry0VarArr2 = {g};
        if (i5 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new jab(editTextBoldCursor, n48Var, j, z, i4, textView2));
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
                vpcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new r9b(editTextBoldCursor2, ry0VarArr2, (byte) 1));
                return true;
            }
        });
        p9b p9bVar = new p9b(zArr, vpcVar, editTextBoldCursor, i4, ry0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i4.setOnClickListener(p9bVar);
        if (l61Var != null) {
            l61 l61Var2 = l61Var;
            p9b p9bVar2 = new p9b(zArr, vpcVar, l61Var2, editTextBoldCursor2, ry0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            ry0VarArr = ry0VarArr2;
            l61Var2.setOnClickListener(p9bVar2);
        } else {
            ry0VarArr = ry0VarArr2;
        }
        ry0VarArr[0].F();
        ry0VarArr[0].setOnDismissListener(new di4(editTextBoldCursor2, (byte) 3));
        ry0VarArr[0].show();
        e R = LaunchActivity.R();
        if (R instanceof zv1) {
            z2 = ((zv1) R).da();
        }
        r9b r9bVar = new r9b(ry0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        bm.h3(r9bVar, j2);
    }

    public static defpackage.ry0 m1(final android.content.Context r63, final boolean r64, final long r65, final int r67, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r68, final defpackage.k0c r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fbb.m1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, k0c):ry0");
    }

    public static void n1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, k0c k0cVar) {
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
        m1(activity, false, 0L, i, starsTransaction, k0cVar);
    }

    public static void o1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, k0c k0cVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = pk7.u1(i).A1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        m1(context, false, 0L, i, starsTransaction, k0cVar);
    }

    public static CharSequence u1(CharSequence charSequence, boolean z) {
        gp2[] gp2VarArr;
        erc c;
        if (z && (charSequence instanceof Spanned)) {
            for (gp2 gp2Var : (gp2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), gp2.class)) {
                Drawable drawable = gp2Var.c;
                if (drawable != null && !(drawable instanceof erc) && (c = erc.c(a.b.getResources(), 2131231971, null)) != null) {
                    c.setBounds(gp2Var.c.getBounds());
                    gp2Var.c = c;
                    gp2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void F0() {
        s1();
        bi9 bi9Var = this.c;
        if (bi9Var != null && this.V != null && bi9Var.getLayoutParams() != null) {
            int z = o40.z(48.0f, this.c0, -bm.M(8.0f));
            int z2 = o40.z(48.0f, this.d0, -bm.M(8.0f));
            bm.z3(this.c, 0, z, 0, z2);
            bi9 bi9Var2 = this.c;
            int i = -z;
            bi9Var2.setPadding(bi9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - z2);
            this.V.A(i, -z2);
        }
    }

    public final void G0(ArrayList arrayList, jmc jmcVar) {
        boolean z;
        bi9 bi9Var;
        int i;
        p1("FILL_BEFORE");
        bwa bwaVar = this.V;
        if (bwaVar != null && bwaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        a9b v = a9b.v(this.currentAccount, false);
        ykc ykcVar = new ykc(-2);
        ykcVar.c = (wb) super.p0(getParentActivity());
        arrayList.add(ykcVar);
        arrayList.add(ykc.k(this.j0));
        l61 l61Var = this.s0;
        if (l61Var != null) {
            if (getMessagesController().n4.L2.f) {
                i = 0;
            } else {
                i = 8;
            }
            l61Var.setVisibility(i);
        }
        arrayList.add(ykc.E(null));
        if (getMessagesController().n4.R2.f) {
            arrayList.add(bc.i(-4, getThemedColor(p0c.dk), eb2.b0(wi6.M0(2131743243, null)), wi6.M0(2131743244, null)));
            arrayList.add(ykc.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(ykc.v(wi6.M0(2131744684, null)));
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = wab.b;
                ykc M = ykc.M(wab.class);
                M.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(ykc.q(arrayList.size(), 33));
            } else if (!v.y) {
                ykc c = ykc.c(-3, 2131230874, wi6.M0(2131744683, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(ykc.E(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(ykc.n(this.W, -2));
            if (z && (bi9Var = this.c) != null) {
                bi9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(ykc.m(this.h0));
        }
        p1("FILL_AFTER");
    }

    public final void N0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fbb.N0(int):void");
    }

    public final void O0(Context context) {
        if (pk7.u1(this.currentAccount).y2()) {
            i5.b(this.currentAccount);
        } else {
            new vab(context, this.resourceProvider).show();
        }
    }

    public final void P0(Context context) {
        new vab(context, this.resourceProvider).show();
    }

    public final void Q0() {
        a9b.v(this.currentAccount, false).r();
        e35.c1(true, yk0.a(this.currentAccount).b());
    }

    public final void R0(ykc ykcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                j41.b0(this).I(2131624225, wi6.M0(2131744640, null), bm.W2(wi6.G((int) ykcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                a9b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                j41.b0(this).Q(2131624012, 36, wi6.a0(null, null, 2131743355, str)).j();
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
        bwa bwaVar = new bwa(context);
        this.V = bwaVar;
        boolean z2 = true;
        bwaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            tr5 tr5Var = this.parentLayout;
            if (tr5Var != null && ((ActionBarLayout) tr5Var).T0) {
                i = 0;
            } else {
                i = bm.m;
            }
            this.c0 = i;
            this.d0 = bm.n;
        }
        this.V.setGeometry(new wh8(this, (byte) 21));
        this.V.A(-o40.z(48.0f, this.c0, -bm.M(8.0f)), -o40.z(48.0f, this.d0, -bm.M(8.0f)));
        bwa bwaVar2 = this.V;
        bwaVar2.getClass();
        this.W = new g19((byte) 9, context, bwaVar2);
        this.U = new ebb(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new g19((byte) 10, context, this);
        super.createView(context);
        r75 r75Var = this.s;
        getBaseSimpleGlass().j(r75Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new nh0(this, new aab(r75Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.U.d;
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        bwa bwaVar3 = this.V;
        bwaVar3.addView(this.X, bwaVar3.indexOfChild(frameLayout), n6f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        e9b e9bVar = new e9b(this, (byte) 0);
        a73 a73Var = a73.h;
        mn0 mn0Var = new mn0(0, e9bVar, a73Var, 380L, false);
        this.Y = mn0Var;
        this.Z = new mn0(1, new e9b(this, (byte) 1), a73Var, 380L, false);
        this.a0 = new mn0(2, new e9b(this, (byte) 2), a73Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.L()) {
            z = false;
        } else {
            z = true;
        }
        mn0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.l(new kab(this, (byte) 0));
        s1();
        qm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(v7e.m(this.resourceProvider));
        c.r(bm.M(9.66f));
        c.s(bm.M(18.0f));
        frameLayout.setBackground(c);
        tr5 tr5Var2 = this.parentLayout;
        if (tr5Var2 != null && ((ActionBarLayout) tr5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        frameLayout2.setClickable(true);
        ox4 ox4Var = new ox4(context, 1, 2);
        this.T = ox4Var;
        ex4 ex4Var = ox4Var.b;
        ex4Var.z = p0c.Ok;
        ex4Var.A = p0c.Pk;
        ex4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, n6f.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        j0(wi6.M0(2131743692, null), bm.H2(bm.R2(wi6.M0(2131743689, null), -1, 0, new gh1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73Var);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        this.c.setOnItemClickListener(new fe9(this, (byte) 12));
        on4 on4Var = new on4(getParentActivity());
        this.i0 = on4Var;
        this.s.addView(on4Var, n6f.c(-1.0f, -1));
        a9b v = a9b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, bm.M(24.0f), 0, bm.M(10.0f));
        jo joVar = new jo(getParentActivity(), false, true, false);
        this.l0 = joVar;
        joVar.setTypeface(bm.o());
        this.l0.setTextSize(bm.M(32.0f));
        this.l0.setGravity(17);
        r1c.U(this.l0, p0c.A6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        nu5 nu5Var = new nu5(42.0f, this.currentAccount, this.l0);
        cd9 cd9Var = new cd9(2131624216, bm.M(42.0f), bm.M(42.0f));
        ImageReceiver imageReceiver = nu5Var.b;
        imageReceiver.e0(cd9Var);
        imageReceiver.L(2);
        nu5Var.f = false;
        nu5Var.h = -bm.M(3.0f);
        this.k0.setSpan(nu5Var, 0, 1, 33);
        this.j0.addView(this.l0, n6f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(wi6.M0(2131742164, null));
        r1c.X(this.m0, p0c.t6, this.resourceProvider);
        this.j0.addView(this.m0, n6f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        bm6 bm6Var = new bm6((byte) 26, getParentActivity(), this);
        this.o0 = bm6Var;
        frameLayout3.addView(bm6Var);
        l61 l61Var = new l61(this.resourceProvider, getParentActivity(), true);
        this.p0 = l61Var;
        l61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) {
            public final fbb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                fbb fbbVar = this.b;
                switch (b) {
                    case 0:
                        fbbVar.O0(context2);
                        return;
                    default:
                        fbbVar.P0(context2);
                        return;
                }
            }
        });
        this.o0.addView(this.p0, n6f.e(-1, 48, 119));
        d1c d1cVar = new d1c((byte) 18, getParentActivity(), this);
        this.q0 = d1cVar;
        frameLayout3.addView(d1cVar);
        l61 l61Var2 = new l61(this.resourceProvider, getParentActivity(), true);
        this.r0 = l61Var2;
        l61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new gp2(2131231990, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) wi6.M0(2131744446, null));
        this.r0.i(spannableStringBuilder, false, true);
        this.r0.setOnClickListener(new View.OnClickListener(this) {
            public final fbb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                fbb fbbVar = this.b;
                switch (b) {
                    case 0:
                        fbbVar.O0(context2);
                        return;
                    default:
                        fbbVar.P0(context2);
                        return;
                }
            }
        });
        this.q0.addView(this.r0, n6f.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        l61 l61Var3 = new l61(this.resourceProvider, getParentActivity(), true);
        this.n0 = l61Var3;
        l61Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new gp2(2131231986, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) wi6.M0(2131744503, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) {
            public final fbb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                fbb fbbVar = this.b;
                switch (b) {
                    case 0:
                        fbbVar.presentFragment(new fu0(0, fbbVar.getUserConfig().e()));
                        return;
                    default:
                        fbbVar.Q0();
                        return;
                }
            }
        });
        this.q0.addView(this.n0, n6f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout3, n6f.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        l61 l61Var4 = new l61(this.resourceProvider, getParentActivity(), false);
        this.s0 = l61Var4;
        l61Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new gp2(2131231903, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) wi6.M0(2131743690, null));
        this.s0.i(spannableStringBuilder3, false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final fbb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                fbb fbbVar = this.b;
                switch (b) {
                    case 0:
                        fbbVar.presentFragment(new fu0(0, fbbVar.getUserConfig().e()));
                        return;
                    default:
                        fbbVar.Q0();
                        return;
                }
            }
        });
        this.j0.addView(this.s0, n6f.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        q1();
        zb zbVar = this.v0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        pu0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = pu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (tL_starsRevenueStatus = h.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
            z2 = false;
        }
        r1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.B3;
        int i4 = xw7.G3;
        int i5 = xw7.F3;
        if (i == i5 || i == i4 || i == i3) {
            p1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            v0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            h0();
        } else if (i == i5) {
            a9b v = a9b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                v0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                h0();
            }
        } else if (i == i4) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
            }
        } else if (i == xw7.E3) {
            q1();
        } else if (i == xw7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            q1();
        }
    }

    @Override
    public final void h0() {
        bwa bwaVar;
        p1("RESTORE_BEFORE");
        super.h0();
        if (this.f0 && (bwaVar = this.V) != null && this.b0 != -1) {
            bwaVar.a();
        }
        this.f0 = false;
        p1("RESTORE_AFTER");
    }

    @Override
    public final void i0() {
        this.s.addView(this.V, n6f.c(-1.0f, -1));
        this.V.v(this.c, new e9b(this, (byte) 3));
        bwa bwaVar = this.V;
        ebb ebbVar = this.U;
        bwaVar.y(ebbVar, ebbVar.b, new ila((byte) 17));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(n6f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        F0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        bwa bwaVar = this.V;
        if (bwaVar == null || motionEvent == null || bwaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final gi9 k0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new ys8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final cc6 l0(Context context) {
        bwa bwaVar = this.V;
        bwaVar.getClass();
        return new wh2((Object) bwaVar, (byte) 5);
    }

    @Override
    public final v6b m0() {
        return new lab(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.B3);
        xw7.f(this.currentAccount).b(this, xw7.E3);
        xw7.f(this.currentAccount).b(this, xw7.F3);
        xw7.f(this.currentAccount).b(this, xw7.G3);
        xw7.f(this.currentAccount).b(this, xw7.I3);
        a9b.v(this.currentAccount, false).Q(true);
        a9b.v(this.currentAccount, false).P();
        a9b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        bi9 bi9Var = this.c;
        if (bi9Var != null) {
            bi9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, xw7.B3);
        xw7.f(this.currentAccount).n(this, xw7.E3);
        xw7.f(this.currentAccount).n(this, xw7.F3);
        xw7.f(this.currentAccount).n(this, xw7.G3);
        xw7.f(this.currentAccount).n(this, xw7.I3);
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
        ox4 ox4Var = this.T;
        if (ox4Var != null) {
            ox4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ox4 ox4Var = this.T;
        if (ox4Var != null) {
            ox4Var.setPaused(false);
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
            StringBuilder p = vu8.p("Stars event=", str, " row=");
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
            g19 g19Var = this.W;
            int i = 0;
            if (g19Var != null && g19Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            g19 g19Var2 = this.W;
            if (g19Var2 == null) {
                top = 0;
            } else {
                top = g19Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            g19 g19Var3 = this.W;
            if (g19Var3 != null) {
                i = g19Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            bwa bwaVar = this.V;
            if (!bwaVar.a) {
                return;
            }
            bwaVar.b = Math.max(bwaVar.b, 30);
            bwaVar.f(str, null, 0, 0, true);
        }
    }

    public final void q1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        a9b v = a9b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) I0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        l61 l61Var = this.p0;
        if (v.m().amount > 0) {
            i = 2131744631;
        } else {
            i = 2131744632;
        }
        l61Var.i(wi6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = pu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        r1(z, true);
    }

    @Override
    public final float r0() {
        bi9 bi9Var = this.c;
        if (bi9Var == null) {
            return 0.0f;
        }
        return bi9Var.getY();
    }

    public final void r1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.u0 = z;
        bm6 bm6Var = this.o0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            bm6Var.setVisibility(0);
            this.q0.setVisibility(0);
            ViewPropertyAnimator animate = this.o0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final fbb b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    fbb fbbVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                fbbVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                fbbVar.q0.setVisibility(8);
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
                public final fbb b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    fbb fbbVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                fbbVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                fbbVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        bm6Var.animate().cancel();
        this.q0.animate().cancel();
        d1c d1cVar = this.q0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        d1cVar.setAlpha(f);
        bm6 bm6Var2 = this.o0;
        if (z) {
            f3 = 0.0f;
        }
        bm6Var2.setAlpha(f3);
        d1c d1cVar2 = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        d1cVar2.setVisibility(i);
        bm6 bm6Var3 = this.o0;
        if (z) {
            i2 = 8;
        }
        bm6Var3.setVisibility(i2);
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
        mn0 mn0Var = this.a0;
        if (mn0Var != null && mn0Var.f != z) {
            mn0Var.a(z, true);
        }
    }

    public final void t1() {
        float f;
        View view = this.X;
        if (view == null) {
            return;
        }
        mn0 mn0Var = this.Y;
        float f2 = 0.0f;
        if (mn0Var == null) {
            f = 0.0f;
        } else {
            f = mn0Var.e;
        }
        mn0 mn0Var2 = this.Z;
        if (mn0Var2 != null) {
            f2 = mn0Var2.e;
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
        bwa bwaVar = this.V;
        if (bwaVar != null && bwaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        bi9 bi9Var = this.c;
        if (bi9Var != null && this.Q >= 0) {
            this.R -= bi9Var.getPaddingTop();
        }
        p1("SAVE_AFTER");
    }
}
