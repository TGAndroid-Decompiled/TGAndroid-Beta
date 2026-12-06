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
public final class c7b extends l55 implements ut7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public ow4 T;
    public b7b U;
    public gsa V;
    public ox8 W;
    public View X;
    public in0 Y;
    public in0 Z;
    public in0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public ox8 h0;
    public xm4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public ao l0;
    public TextView m0;
    public g61 n0;
    public p66 o0;
    public g61 p0;
    public gwb q0;
    public g61 r0;
    public g61 s0;
    public boolean t0;
    public boolean u0;
    public yb v0;
    public int b0 = -1;
    public final kna g0 = new kna(this, (byte) 20);

    public c7b() {
        this.N = true;
    }

    public static void C0(zqb zqbVar, int i, TL_stars.StarGift starGift, nvb nvbVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((wqb) zqbVar.g(fg6.M0(2131750254, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        of6 of6Var = new of6(textView, ul.M(90.0f), 0, nvbVar);
        of6Var.a(svb.r1(0.21f, textView.getPaint().getColor()), svb.r1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(of6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final x4b v = x4b.v(i, false);
            final long j = starGift.id;
            final ax9 ax9Var = new ax9(textView, (byte) 11);
            final boolean[] zArr = {false};
            final ut7[] ut7VarArr = {new ut7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    x4b x4bVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = yt7.I3) && (G = (x4bVar = x4b.this).G(j)) != null) {
                        zArr2[0] = true;
                        yt7.f(x4bVar.a).n(ut7VarArr[0], i4);
                        ax9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            yt7 f = yt7.f(i2);
            ut7 ut7Var = ut7VarArr[0];
            int i3 = yt7.I3;
            f.a(ut7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                yt7.f(i2).n(ut7VarArr[0], i3);
                ax9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = fg6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = fg6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(fg6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = fg6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = fg6.K("Gift2Availability4Value", i4, ',', fg6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void D0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new f6b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) str.concat(fg6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(fg6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(fg6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(fg6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(fg6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + ul.p0((int) Math.abs(j2), 0)));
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
            spannableStringBuilder.append((CharSequence) str.concat(fg6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fg6.M0(2131744683, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) fg6.H(',', "Stars", (int) j));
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
        return str.concat(fg6.E(Math.abs(j / 1000000000), ','));
    }

    public static String L0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return fg6.M0(2131744531, null);
        }
        if (starsTransaction.posts_search) {
            return fg6.M0(2131744535, null);
        }
        if (starsTransaction.premium_gift) {
            return fg6.M0(2131744534, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744543;
            } else {
                i5 = 2131744544;
            }
            return fg6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return fg6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return fg6.M0(2131744558, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return fg6.M0(2131744803, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return fg6.a0(null, null, 2131744760, ec.J0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return fg6.M0(2131749869, null);
                }
                boolean z2 = starsTransaction.refund;
                boolean z3 = starsTransaction.stargift_auction_bid;
                if (z2) {
                    if (z3) {
                        i4 = 2131749868;
                    } else if (starsAmount.amount > 0) {
                        if (starsTransaction.stargift_upgrade) {
                            i4 = 2131749865;
                        } else {
                            i4 = 2131749866;
                        }
                    } else {
                        i4 = 2131749867;
                    }
                    return fg6.M0(i4, null);
                }
                if (z3) {
                    i3 = 2131749871;
                } else if (starsAmount.amount > 0) {
                    i3 = 2131749870;
                } else if (starsTransaction.stargift_upgrade) {
                    i3 = 2131749862;
                } else {
                    i3 = 2131749863;
                }
                return fg6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return fg6.M0(2131744762, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return fg6.M0(2131744692, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744701;
                if (starsTransaction.sent_by != null) {
                    if (ijc.D(qh7.s1(i).X1(Long.valueOf(ai3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744700;
                    }
                    return fg6.M0(i8, null);
                }
                return fg6.M0(2131744701, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = ai3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = uic.t0;
                if (i9 >= 0) {
                    return ijc.r(qh7.s1(i10).X1(Long.valueOf(n)));
                }
                TLRPC.Chat M0 = qh7.s1(i10).M0(Long.valueOf(-n));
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
                        i2 = 2131744550;
                        return fg6.M0(i2, null);
                    }
                }
                i2 = 2131744520;
                return fg6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return fg6.M0(2131744560, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return fg6.M0(2131744561, null);
                }
                return fg6.M0(2131744522, null);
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
        ro2 ro2Var = new ro2(2131231059, 0);
        ro2Var.d = false;
        ro2Var.r = 0.0f;
        ro2Var.s = f2;
        ro2Var.H = f3;
        ro2Var.I = f;
        ro2Var.J = f;
        spannableString.setSpan(ro2Var, 0, spannableString.length() - 1, 33);
        ul.K2(spannableStringBuilder, "💎", "💎️");
        ul.K2(spannableStringBuilder, "💎", "💎 ");
        ul.K2(spannableStringBuilder, spannableString, "💎");
        ul.K2(spannableStringBuilder, "XTR", "XTR ");
        ul.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder T0(CharSequence charSequence) {
        return U0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, float f, ro2[] ro2VarArr) {
        return Y0(false, charSequence, f, ro2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, boolean z) {
        return X0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder W0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return X0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, ro2[] ro2VarArr) {
        return Y0(z, charSequence, f, ro2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, ro2[] ro2VarArr, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        ro2 ro2Var;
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
        if (ro2VarArr == null || (ro2Var = ro2VarArr[0]) == null) {
            if (z) {
                i = 2131231964;
            } else {
                i = 2131232315;
            }
            ro2Var = new ro2(i, 0);
            if (ro2VarArr != null) {
                ro2VarArr[0] = ro2Var;
            }
        }
        ro2Var.r = 0.0f;
        ro2Var.s = f2;
        ro2Var.H = f3;
        if (z) {
            ro2Var.d = false;
            float f4 = f * 0.2f;
            ro2Var.I = f4;
            ro2Var.J = f4;
        } else {
            ro2Var.I = f;
            ro2Var.J = f;
        }
        spannableString.setSpan(ro2Var, 0, spannableString.length() - 1, 33);
        ul.K2(spannableStringBuilder, "⭐", "⭐️");
        ul.K2(spannableStringBuilder, "⭐", "⭐ ");
        ul.K2(spannableStringBuilder, spannableString, "⭐");
        ul.K2(spannableStringBuilder, "XTR", "XTR ");
        ul.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(boolean z, String str, ro2[] ro2VarArr) {
        ro2 ro2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (ro2VarArr == null || (ro2Var = ro2VarArr[0]) == null) {
            if (z) {
                i = 2131231964;
            } else {
                i = 2131232315;
            }
            ro2Var = new ro2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            ro2Var.I = f;
            ro2Var.J = f;
        }
        if (z) {
            ro2Var.d = false;
        }
        if (ro2VarArr != null) {
            ro2VarArr[0] = ro2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(ro2Var, 0, spannableString.length() - 1, 33);
        ul.K2(spannableStringBuilder, "⭐", "⭐️");
        ul.K2(spannableStringBuilder, "⭐", "⭐ ");
        ul.K2(spannableStringBuilder, spannableString, "⭐");
        ul.K2(spannableStringBuilder, "XTR", "XTR ");
        ul.K2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(TL_stars.StarsAmount starsAmount, String str, ro2[] ro2VarArr) {
        return b1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, ro2VarArr);
    }

    public static android.text.SpannableStringBuilder b1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.ro2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c7b.b1(boolean, java.lang.CharSequence, float, ro2[]):android.text.SpannableStringBuilder");
    }

    public static t5b c1(gf0 gf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final jm3 jm3Var = new jm3(z, i2, str, imageReceiver, new boolean[1]);
        jm3Var.run();
        yt7 f = yt7.f(i2);
        if (z) {
            i = yt7.a3;
        } else {
            i = yt7.Z2;
        }
        return new t5b(f.h(gf0Var, i, new mkc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                jm3 jm3Var2 = jm3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        jm3Var2.run();
                        return;
                    default:
                        jm3Var2.run();
                        return;
                }
            }
        }), yt7.f(i2).h(gf0Var, yt7.A0, new mkc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                jm3 jm3Var2 = jm3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        jm3Var2.run();
                        return;
                    default:
                        jm3Var2.run();
                        return;
                }
            }
        }), (byte) 0);
    }

    public static void d1(gf0 gf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        c1(gf0Var, imageReceiver, str, false);
    }

    public static void e1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = df4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(sr5.b(document), xg4.m(i, i, "_"), sr5.c(x, document), xg4.m(i, i, "_"), sr3.d(document.thumbs, svb.a7, 0.35f, false), 0L, null, null, 0);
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

    public static t5b g1(gf0 gf0Var, ImageReceiver imageReceiver, int i) {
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
        return c1(gf0Var, imageReceiver, str, false);
    }

    public static void h1(gf0 gf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        c1(gf0Var, imageReceiver, str, true);
    }

    public static void i1(Context context, int i, long j, TL_stories.Boost boost, nvb nvbVar) {
        int i2;
        if (context == null) {
            return;
        }
        qy0 h = to9.h(1, nvbVar, context, false);
        LinearLayout j2 = to9.j(context, 1);
        j2.setPadding(0, ul.M(20.0f), 0, ul.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, n0f.t(-1, 150, 7, 0, 0, 0, 10));
        h6b h6bVar = new h6b(context, 70, 0);
        frameLayout.addView(h6bVar, n0f.c(-1.0f, -1));
        ow4 ow4Var = new ow4(context, 1, 2);
        ew4 ew4Var = ow4Var.b;
        ew4Var.z = svb.Uk;
        ew4Var.A = svb.Vk;
        ew4Var.b();
        ow4Var.setStarParticlesView(h6bVar);
        frameLayout.addView(ow4Var, n0f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ow4Var.setPaused(false);
        TextView textView = new TextView(context);
        xg4.w(textView, svb.j5, nvbVar, 1, 20.0f);
        textView.setGravity(17);
        qy0[] qy0VarArr = new qy0[1];
        textView.setText(fg6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = er8.m(j2, textView, n0f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(svb.b0(ul.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(ul.M(4.0f), 0, ul.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(ul.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(fg6.H(' ', "BoostingBoostsCount", i3)));
        ro2 ro2Var = new ro2(2131231935, 2);
        ro2Var.r = 0.0f;
        ro2Var.s = ul.M(0.66f);
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        j2.addView(m, n0f.t(-2, 20, 17, 20, 4, 20, 4));
        zqb zqbVar = new zqb(context, nvbVar);
        zqbVar.o(fg6.M0(2131753613, null), i, j, new f5b(qy0VarArr, j, (byte) 6));
        zqbVar.g(fg6.M0(2131753612, null), fg6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = fg6.M0(2131753601, null);
            String M02 = fg6.M0(2131753600, null);
            i2 = 1;
            qu6 qu6Var = new qu6(qy0VarArr, j, boost, (byte) 28);
            qy0VarArr = qy0VarArr;
            zqbVar.j(M0, M02, qu6Var);
        } else {
            i2 = 1;
        }
        String M03 = fg6.M0(2131753648, null);
        String format = fg6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = fg6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        zqbVar.g(M03, fg6.a0(null, null, 2131742283, objArr), null, null);
        String M04 = fg6.M0(2131753593, null);
        String format3 = fg6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = fg6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        zqbVar.g(M04, fg6.a0(null, null, 2131742283, objArr2), null, null);
        j2.addView(zqbVar, n0f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        db6 db6Var = new db6(context, nvbVar);
        qwb.X(db6Var, svb.z6, nvbVar);
        qwb.G(db6Var, svb.Xc, nvbVar);
        db6Var.setTextSize(i2, 14.0f);
        db6Var.setText(ul.P2(fg6.M0(2131744525, null), -1, 0, new eh1(context, (byte) 17), null));
        db6Var.setGravity(17);
        j2.addView(db6Var, n0f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        g61 g61Var = new g61(nvbVar, context, true);
        g61Var.i(fg6.M0(2131747506, null), false, true);
        g61Var.setOnClickListener(new g5(qy0VarArr, (byte) 5));
        j2.addView(g61Var, n0f.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.N = j2;
        qy0VarArr[0] = h;
        h.R0 = false;
        h.F();
        e S = LaunchActivity.S();
        if (!ul.Q1() && !ul.u1(S)) {
            qy0VarArr[0].U(S);
        }
        ow4Var.setPaused(false);
        qy0VarArr[0].show();
        qy0VarArr[0].n(new kna(ow4Var, (byte) 21));
    }

    public static lba j1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, fkc fkcVar, nvb nvbVar) {
        ck resellAmount;
        dk dkVar = dk.a;
        if (tL_starGiftUnique == null) {
            resellAmount = ck.h(qh7.s1(i).n4.o.f(), dkVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(dk.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(dkVar);
        }
        lba lbaVar = new lba(context, nvbVar, i, resellAmount, new iy9(fkcVar, r8, (byte) 13));
        lba[] lbaVarArr = {lbaVar};
        lbaVar.show();
        return lbaVarArr[0];
    }

    public static void k1(Context context, long j, boolean z, final fkc fkcVar, nvb nvbVar) {
        int i;
        int i2;
        CharSequence l;
        qy0[] qy0VarArr;
        long j2;
        boolean z2 = false;
        qy0 h = to9.h(1, nvbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(ul.o());
        g61 g61Var = null;
        textView.setText(fg6.M0(2131747407, null));
        textView.setTextSize(1, 20.0f);
        int i3 = svb.G6;
        qwb.X(textView, i3, nvbVar);
        linearLayout.addView(textView, n0f.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        x08 x08Var = new x08(context, nvbVar);
        x08Var.setForceForceUseCenter(true);
        x08Var.setText(fg6.M0(2131747408, null));
        x08Var.setLeftPadding(ul.M(36.0f));
        qwb.X(editTextBoldCursor, i3, nvbVar);
        editTextBoldCursor.setCursorSize(ul.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = ul.M(16.0f);
        editTextBoldCursor.setPadding(ul.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        qwb.C(editTextBoldCursor, svb.lg, nvbVar);
        qwb.l(editTextBoldCursor, 36, svb.mg, nvbVar);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new vu0(x08Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232783);
        linearLayout2.addView(imageView, n0f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, n0f.p(-1, -2, 1.0f, 119));
        x08Var.e(editTextBoldCursor);
        x08Var.addView(linearLayout2, n0f.e(-1, -2, 48));
        linearLayout.addView(x08Var, n0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        qwb.X(textView2, svb.A6, null);
        x08Var.addView(textView2, n0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        db6 db6Var = new db6(context, null);
        db6Var.setText(ul.F2(ul.P2(fg6.M0(2131747410, null), -1, 0, new eh1(context, (byte) 18), null), true));
        db6Var.setTextSize(1, 12.0f);
        qwb.X(db6Var, svb.z6, nvbVar);
        qwb.G(db6Var, svb.Xc, nvbVar);
        linearLayout.addView(db6Var, n0f.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final g61 i4 = pvb.i(24, nvbVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747406;
        } else {
            i2 = 2131747412;
        }
        i4.i(fg6.M0(i2, null), false, true);
        linearLayout.addView(i4, n0f.o(-1, 48));
        if (i5 > 0 && z) {
            g61 i6 = pvb.i(24, nvbVar, context, false);
            i6.i(fg6.M0(2131747411, null), false, false);
            linearLayout.addView(i6, n0f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            g61Var = i6;
        }
        h.N = linearLayout;
        final qy0[] qy0VarArr2 = {h};
        if (i5 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new g6b(editTextBoldCursor, x08Var, j, z, i4, textView2));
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
                fkcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new o5b(editTextBoldCursor2, qy0VarArr2, (byte) 1));
                return true;
            }
        });
        m5b m5bVar = new m5b(zArr, fkcVar, editTextBoldCursor, i4, qy0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i4.setOnClickListener(m5bVar);
        if (g61Var != null) {
            g61 g61Var2 = g61Var;
            m5b m5bVar2 = new m5b(zArr, fkcVar, g61Var2, editTextBoldCursor2, qy0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            qy0VarArr = qy0VarArr2;
            g61Var2.setOnClickListener(m5bVar2);
        } else {
            qy0VarArr = qy0VarArr2;
        }
        qy0VarArr[0].F();
        qy0VarArr[0].setOnDismissListener(new nh4(editTextBoldCursor2, (byte) 3));
        qy0VarArr[0].show();
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            z2 = ((gw1) Q).ea();
        }
        o5b o5bVar = new o5b(qy0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        ul.f3(o5bVar, j2);
    }

    public static defpackage.qy0 l1(final android.content.Context r62, final boolean r63, final long r64, final int r66, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r67, final defpackage.nvb r68) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c7b.l1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, nvb):qy0");
    }

    public static void m1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, nvb nvbVar) {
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
        l1(activity, false, 0L, i, starsTransaction, nvbVar);
    }

    public static void n1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, nvb nvbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = qh7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        l1(context, false, 0L, i, starsTransaction, nvbVar);
    }

    public static CharSequence t1(CharSequence charSequence, boolean z) {
        ro2[] ro2VarArr;
        olc c;
        if (z && (charSequence instanceof Spanned)) {
            for (ro2 ro2Var : (ro2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ro2.class)) {
                Drawable drawable = ro2Var.c;
                if (drawable != null && !(drawable instanceof olc) && (c = olc.c(a.b.getResources(), 2131231965, null)) != null) {
                    c.setBounds(ro2Var.c.getBounds());
                    ro2Var.c = c;
                    ro2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void E0() {
        r1();
        ce9 ce9Var = this.c;
        if (ce9Var != null && this.V != null && ce9Var.getLayoutParams() != null) {
            int y = f10.y(48.0f, this.c0, -ul.M(8.0f));
            int y2 = f10.y(48.0f, this.d0, -ul.M(8.0f));
            ul.x3(this.c, 0, y, 0, y2);
            ce9 ce9Var2 = this.c;
            int i = -y;
            ce9Var2.setPadding(ce9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void F0(ArrayList arrayList, hhc hhcVar) {
        boolean z;
        ce9 ce9Var;
        int i;
        o1("FILL_BEFORE");
        gsa gsaVar = this.V;
        if (gsaVar != null && gsaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        x4b v = x4b.v(this.currentAccount, false);
        yfc yfcVar = new yfc(-2);
        yfcVar.c = (vb) super.o0(getParentActivity());
        arrayList.add(yfcVar);
        arrayList.add(yfc.k(this.j0));
        g61 g61Var = this.s0;
        if (g61Var != null) {
            if (getMessagesController().n4.H2.f) {
                i = 0;
            } else {
                i = 8;
            }
            g61Var.setVisibility(i);
        }
        arrayList.add(yfc.D(null));
        if (getMessagesController().n4.N2.f) {
            arrayList.add(ac.i(-4, getThemedColor(svb.jk), za2.b0(fg6.M0(2131743363, null)), fg6.M0(2131743364, null)));
            arrayList.add(yfc.D(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(yfc.v(fg6.M0(2131744802, null)));
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = s6b.b;
                yfc L = yfc.L(s6b.class);
                L.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(L);
            }
            if (v.x) {
                arrayList.add(yfc.q(arrayList.size(), 33));
            } else if (!v.y) {
                yfc c = yfc.c(-3, 2131230874, fg6.M0(2131744801, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(yfc.D(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(yfc.n(this.W, -2));
            if (z && (ce9Var = this.c) != null) {
                ce9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(yfc.m(this.h0));
        }
        o1("FILL_AFTER");
    }

    public final void M0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c7b.M0(int):void");
    }

    public final void N0(Context context) {
        if (qh7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new r6b(context, this.resourceProvider).show();
        }
    }

    public final void O0(Context context) {
        new r6b(context, this.resourceProvider).show();
    }

    public final void P0() {
        x4b.v(this.currentAccount, false).r();
        z05.a1(true, tk0.a(this.currentAccount).b());
    }

    public final void Q0(yfc yfcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                h41.b0(this).I(2131624224, fg6.M0(2131744758, null), ul.U2(fg6.G((int) yfcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                x4b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                h41.b0(this).Q(2131624012, 36, fg6.a0(null, null, 2131743475, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i;
        this.H = false;
        this.F = ul.M(238.0f);
        gsa gsaVar = new gsa(context);
        this.V = gsaVar;
        boolean z2 = true;
        gsaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            fp5 fp5Var = this.parentLayout;
            if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
                i = 0;
            } else {
                i = ul.m;
            }
            this.c0 = i;
            this.d0 = ul.n;
        }
        this.V.setGeometry(new cp8(this, (byte) 19));
        this.V.A(-f10.y(48.0f, this.c0, -ul.M(8.0f)), -f10.y(48.0f, this.d0, -ul.M(8.0f)));
        gsa gsaVar2 = this.V;
        gsaVar2.getClass();
        this.W = new ox8((byte) 9, context, gsaVar2);
        this.U = new b7b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new ox8((byte) 10, context, this);
        super.createView(context);
        k55 k55Var = this.s;
        getBaseSimpleGlass().j(k55Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new gh0(this, new x5b(k55Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.U.d;
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        gsa gsaVar3 = this.V;
        gsaVar3.addView(this.X, gsaVar3.indexOfChild(frameLayout), n0f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        b5b b5bVar = new b5b(this, (byte) 0);
        n63 n63Var = n63.h;
        in0 in0Var = new in0(0, b5bVar, n63Var, 380L, false);
        this.Y = in0Var;
        this.Z = new in0(1, new b5b(this, (byte) 1), n63Var, 380L, false);
        this.a0 = new in0(2, new b5b(this, (byte) 2), n63Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        in0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new wr7(this, (byte) 29));
        r1();
        lm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(c2e.l(this.resourceProvider));
        c.r(ul.M(9.66f));
        c.s(ul.M(18.0f));
        frameLayout.setBackground(c);
        fp5 fp5Var2 = this.parentLayout;
        if (fp5Var2 != null && ((ActionBarLayout) fp5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        frameLayout2.setClickable(true);
        ow4 ow4Var = new ow4(context, 1, 2);
        this.T = ow4Var;
        ew4 ew4Var = ow4Var.b;
        ew4Var.z = svb.Uk;
        ew4Var.A = svb.Vk;
        ew4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, n0f.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        j0(fg6.M0(2131743810, null), ul.F2(ul.P2(fg6.M0(2131743807, null), -1, 0, new eh1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63Var);
        ee3Var.n(350L);
        this.c.setItemAnimator(ee3Var);
        this.c.setOnItemClickListener(new ua9(this, (byte) 11));
        xm4 xm4Var = new xm4(getParentActivity());
        this.i0 = xm4Var;
        this.s.addView(xm4Var, n0f.c(-1.0f, -1));
        x4b v = x4b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, ul.M(24.0f), 0, ul.M(10.0f));
        ao aoVar = new ao(getParentActivity(), false, true, false);
        this.l0 = aoVar;
        aoVar.setTypeface(ul.o());
        this.l0.setTextSize(ul.M(32.0f));
        this.l0.setGravity(17);
        qwb.U(this.l0, svb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        as5 as5Var = new as5(42.0f, this.currentAccount, this.l0);
        d99 d99Var = new d99(2131624215, ul.M(42.0f), ul.M(42.0f));
        ImageReceiver imageReceiver = as5Var.b;
        imageReceiver.g0(d99Var);
        imageReceiver.M(2);
        as5Var.f = false;
        as5Var.h = -ul.M(3.0f);
        this.k0.setSpan(as5Var, 0, 1, 33);
        this.j0.addView(this.l0, n0f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(fg6.M0(2131742290, null));
        qwb.X(this.m0, svb.z6, this.resourceProvider);
        this.j0.addView(this.m0, n0f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        p66 p66Var = new p66((byte) 27, getParentActivity(), this);
        this.o0 = p66Var;
        frameLayout3.addView(p66Var);
        g61 g61Var = new g61(this.resourceProvider, getParentActivity(), true);
        this.p0 = g61Var;
        g61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) {
            public final c7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                c7b c7bVar = this.b;
                switch (b) {
                    case 0:
                        c7bVar.N0(context2);
                        return;
                    default:
                        c7bVar.O0(context2);
                        return;
                }
            }
        });
        this.o0.addView(this.p0, n0f.e(-1, 48, 119));
        gwb gwbVar = new gwb((byte) 19, getParentActivity(), this);
        this.q0 = gwbVar;
        frameLayout3.addView(gwbVar);
        g61 g61Var2 = new g61(this.resourceProvider, getParentActivity(), true);
        this.r0 = g61Var2;
        g61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new ro2(2131231984, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fg6.M0(2131744564, null));
        this.r0.i(spannableStringBuilder, false, true);
        this.r0.setOnClickListener(new View.OnClickListener(this) {
            public final c7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                c7b c7bVar = this.b;
                switch (b) {
                    case 0:
                        c7bVar.N0(context2);
                        return;
                    default:
                        c7bVar.O0(context2);
                        return;
                }
            }
        });
        this.q0.addView(this.r0, n0f.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        g61 g61Var3 = new g61(this.resourceProvider, getParentActivity(), true);
        this.n0 = g61Var3;
        g61Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new ro2(2131231980, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) fg6.M0(2131744621, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) {
            public final c7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                c7b c7bVar = this.b;
                switch (b) {
                    case 0:
                        c7bVar.presentFragment(new eu0(0, c7bVar.getUserConfig().e()));
                        return;
                    default:
                        c7bVar.P0();
                        return;
                }
            }
        });
        this.q0.addView(this.n0, n0f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout3, n0f.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        g61 g61Var4 = new g61(this.resourceProvider, getParentActivity(), false);
        this.s0 = g61Var4;
        g61Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new ro2(2131231898, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) fg6.M0(2131743808, null));
        this.s0.i(spannableStringBuilder3, false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final c7b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                c7b c7bVar = this.b;
                switch (b) {
                    case 0:
                        c7bVar.presentFragment(new eu0(0, c7bVar.getUserConfig().e()));
                        return;
                    default:
                        c7bVar.P0();
                        return;
                }
            }
        });
        this.j0.addView(this.s0, n0f.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        p1();
        yb ybVar = this.v0;
        if (ybVar != null) {
            ybVar.O(false);
        }
        ou0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = ou0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (tL_starsRevenueStatus = h.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
            z2 = false;
        }
        q1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.y3;
        int i4 = yt7.D3;
        int i5 = yt7.C3;
        if (i == i5 || i == i4 || i == i3) {
            o1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            u0();
            yb ybVar = this.v0;
            if (ybVar != null) {
                ybVar.O(true);
            }
            h0();
        } else if (i == i5) {
            x4b v = x4b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                u0();
                yb ybVar2 = this.v0;
                if (ybVar2 != null) {
                    ybVar2.O(false);
                }
                h0();
            }
        } else if (i == i4) {
            yb ybVar3 = this.v0;
            if (ybVar3 != null) {
                ybVar3.O(true);
            }
        } else if (i == yt7.B3) {
            p1();
        } else if (i == yt7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            p1();
        }
    }

    @Override
    public final void h0() {
        gsa gsaVar;
        o1("RESTORE_BEFORE");
        super.h0();
        if (this.f0 && (gsaVar = this.V) != null && this.b0 != -1) {
            gsaVar.a();
        }
        this.f0 = false;
        o1("RESTORE_AFTER");
    }

    @Override
    public final void i0() {
        this.s.addView(this.V, n0f.c(-1.0f, -1));
        this.V.v(this.c, new b5b(this, (byte) 3));
        gsa gsaVar = this.V;
        b7b b7bVar = this.U;
        gsaVar.y(b7bVar, b7bVar.b, new dma((byte) 14));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(n0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        E0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        gsa gsaVar = this.V;
        if (gsaVar == null || motionEvent == null || gsaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final ie9 k0() {
        yb ybVar = new yb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new hp8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.v0 = ybVar;
        ybVar.r = false;
        return ybVar;
    }

    @Override
    public final l96 l0(Context context) {
        gsa gsaVar = this.V;
        gsaVar.getClass();
        return new jh2((Object) gsaVar, (byte) 5);
    }

    @Override
    public final t2b m0() {
        return new h6b(getParentActivity(), 75, 1);
    }

    @Override
    public final View o0(Context context) {
        throw null;
    }

    public final void o1(String str) {
        boolean z;
        int top;
        if (this.V != null) {
            StringBuilder p = er8.p("Stars event=", str, " row=");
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
            ox8 ox8Var = this.W;
            int i = 0;
            if (ox8Var != null && ox8Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            ox8 ox8Var2 = this.W;
            if (ox8Var2 == null) {
                top = 0;
            } else {
                top = ox8Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            ox8 ox8Var3 = this.W;
            if (ox8Var3 != null) {
                i = ox8Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            gsa gsaVar = this.V;
            if (!gsaVar.a) {
                return;
            }
            gsaVar.b = Math.max(gsaVar.b, 30);
            gsaVar.f(str, null, 0, 0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.y3);
        yt7.f(this.currentAccount).b(this, yt7.B3);
        yt7.f(this.currentAccount).b(this, yt7.C3);
        yt7.f(this.currentAccount).b(this, yt7.D3);
        yt7.f(this.currentAccount).b(this, yt7.F3);
        x4b.v(this.currentAccount, false).Q(true);
        x4b.v(this.currentAccount, false).P();
        x4b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ce9 ce9Var = this.c;
        if (ce9Var != null) {
            ce9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.y3);
        yt7.f(this.currentAccount).n(this, yt7.B3);
        yt7.f(this.currentAccount).n(this, yt7.C3);
        yt7.f(this.currentAccount).n(this, yt7.D3);
        yt7.f(this.currentAccount).n(this, yt7.F3);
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
        ow4 ow4Var = this.T;
        if (ow4Var != null) {
            ow4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ow4 ow4Var = this.T;
        if (ow4Var != null) {
            ow4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    public final void p1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        x4b v = x4b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) H0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        g61 g61Var = this.p0;
        if (v.m().amount > 0) {
            i = 2131744749;
        } else {
            i = 2131744750;
        }
        g61Var.i(fg6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = ou0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        q1(z, true);
    }

    @Override
    public final float q0() {
        ce9 ce9Var = this.c;
        if (ce9Var == null) {
            return 0.0f;
        }
        return ce9Var.getY();
    }

    public final void q1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.u0 = z;
        p66 p66Var = this.o0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            p66Var.setVisibility(0);
            this.q0.setVisibility(0);
            ViewPropertyAnimator animate = this.o0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final c7b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    c7b c7bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                c7bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                c7bVar.q0.setVisibility(8);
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
                public final c7b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    c7b c7bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                c7bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                c7bVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        p66Var.animate().cancel();
        this.q0.animate().cancel();
        gwb gwbVar = this.q0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        gwbVar.setAlpha(f);
        p66 p66Var2 = this.o0;
        if (z) {
            f3 = 0.0f;
        }
        p66Var2.setAlpha(f3);
        gwb gwbVar2 = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        gwbVar2.setVisibility(i);
        p66 p66Var3 = this.o0;
        if (z) {
            i2 = 8;
        }
        p66Var3.setVisibility(i2);
    }

    @Override
    public final View r0() {
        return this.V;
    }

    public final void r1() {
        if (this.X == null) {
            return;
        }
        int M = ul.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        s1();
    }

    @Override
    public final void s0(boolean z) {
        in0 in0Var = this.a0;
        if (in0Var != null && in0Var.f != z) {
            in0Var.a(z, true);
        }
    }

    public final void s1() {
        float f;
        View view = this.X;
        if (view == null) {
            return;
        }
        in0 in0Var = this.Y;
        float f2 = 0.0f;
        if (in0Var == null) {
            f = 0.0f;
        } else {
            f = in0Var.e;
        }
        in0 in0Var2 = this.Z;
        if (in0Var2 != null) {
            f2 = in0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * ul.M(44.0f)));
    }

    @Override
    public final void u0() {
        boolean z;
        o1("SAVE_BEFORE");
        super.u0();
        gsa gsaVar = this.V;
        if (gsaVar != null && gsaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        ce9 ce9Var = this.c;
        if (ce9Var != null && this.Q >= 0) {
            this.R -= ce9Var.getPaddingTop();
        }
        o1("SAVE_AFTER");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
