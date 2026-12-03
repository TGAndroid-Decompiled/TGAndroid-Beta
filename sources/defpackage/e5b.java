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
public final class e5b extends v45 implements zr7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public zv4 T;
    public d5b U;
    public mqa V;
    public xv8 W;
    public View X;
    public cn0 Y;
    public cn0 Z;
    public cn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public xv8 h0;
    public lm4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public un l0;
    public TextView m0;
    public a61 n0;
    public z56 o0;
    public a61 p0;
    public kub q0;
    public a61 r0;
    public a61 s0;
    public boolean t0;
    public boolean u0;
    public wb v0;
    public int b0 = -1;
    public final eoa g0 = new eoa(this, (byte) 14);

    public e5b() {
        this.N = true;
    }

    public static void C0(dpb dpbVar, int i, TL_stars.StarGift starGift, rtb rtbVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((apb) dpbVar.g(of6.M0(2131750253, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        xe6 xe6Var = new xe6(textView, ol.M(90.0f), 0, rtbVar);
        xe6Var.a(wtb.p1(0.21f, textView.getPaint().getColor()), wtb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(xe6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final b3b v = b3b.v(i, false);
            final long j = starGift.id;
            final an9 an9Var = new an9(textView, (byte) 12);
            final boolean[] zArr = {false};
            final zr7[] zr7VarArr = {new zr7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    b3b b3bVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = ds7.G3) && (G = (b3bVar = b3b.this).G(j)) != null) {
                        zArr2[0] = true;
                        ds7.f(b3bVar.a).n(zr7VarArr[0], i4);
                        an9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            ds7 f = ds7.f(i2);
            zr7 zr7Var = zr7VarArr[0];
            int i3 = ds7.G3;
            f.a(zr7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                ds7.f(i2).n(zr7VarArr[0], i3);
                an9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = of6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = of6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(of6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = of6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = of6.K("Gift2Availability4Value", i4, ',', of6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void D0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new j4b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) str.concat(of6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(of6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(of6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(of6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(of6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + ol.p0((int) Math.abs(j2), 0)));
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
            spannableStringBuilder.append((CharSequence) str.concat(of6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) of6.M0(2131744727, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) of6.H(',', "Stars", (int) j));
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
        return str.concat(of6.E(Math.abs(j / 1000000000), ','));
    }

    public static String L0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return of6.M0(2131744575, null);
        }
        if (starsTransaction.posts_search) {
            return of6.M0(2131744579, null);
        }
        if (starsTransaction.premium_gift) {
            return of6.M0(2131744578, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744587;
            } else {
                i5 = 2131744588;
            }
            return of6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return of6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return of6.M0(2131744602, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return of6.M0(2131744847, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return of6.a0(null, null, 2131744804, cc.J0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return of6.M0(2131749868, null);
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
                    return of6.M0(i4, null);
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
                return of6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return of6.M0(2131744806, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return of6.M0(2131744736, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744745;
                if (starsTransaction.sent_by != null) {
                    if (lhc.D(yg7.s1(i).X1(Long.valueOf(uh3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744744;
                    }
                    return of6.M0(i8, null);
                }
                return of6.M0(2131744745, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = uh3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = xgc.t0;
                if (i9 >= 0) {
                    return lhc.r(yg7.s1(i10).X1(Long.valueOf(n)));
                }
                TLRPC.Chat M0 = yg7.s1(i10).M0(Long.valueOf(-n));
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
                        i2 = 2131744594;
                        return of6.M0(i2, null);
                    }
                }
                i2 = 2131744564;
                return of6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return of6.M0(2131744604, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return of6.M0(2131744605, null);
                }
                return of6.M0(2131744566, null);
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
        mo2 mo2Var = new mo2(2131231059, 0);
        mo2Var.d = false;
        mo2Var.r = 0.0f;
        mo2Var.s = f2;
        mo2Var.H = f3;
        mo2Var.I = f;
        mo2Var.J = f;
        spannableString.setSpan(mo2Var, 0, spannableString.length() - 1, 33);
        ol.J2(spannableStringBuilder, "💎", "💎️");
        ol.J2(spannableStringBuilder, "💎", "💎 ");
        ol.J2(spannableStringBuilder, spannableString, "💎");
        ol.J2(spannableStringBuilder, "XTR", "XTR ");
        ol.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder T0(CharSequence charSequence) {
        return U0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, float f, mo2[] mo2VarArr) {
        return Y0(false, charSequence, f, mo2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, boolean z) {
        return X0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder W0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return X0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, mo2[] mo2VarArr) {
        return Y0(z, charSequence, f, mo2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, mo2[] mo2VarArr, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        mo2 mo2Var;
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
        if (mo2VarArr == null || (mo2Var = mo2VarArr[0]) == null) {
            if (z) {
                i = 2131231964;
            } else {
                i = 2131232315;
            }
            mo2Var = new mo2(i, 0);
            if (mo2VarArr != null) {
                mo2VarArr[0] = mo2Var;
            }
        }
        mo2Var.r = 0.0f;
        mo2Var.s = f2;
        mo2Var.H = f3;
        if (z) {
            mo2Var.d = false;
            float f4 = f * 0.2f;
            mo2Var.I = f4;
            mo2Var.J = f4;
        } else {
            mo2Var.I = f;
            mo2Var.J = f;
        }
        spannableString.setSpan(mo2Var, 0, spannableString.length() - 1, 33);
        ol.J2(spannableStringBuilder, "⭐", "⭐️");
        ol.J2(spannableStringBuilder, "⭐", "⭐ ");
        ol.J2(spannableStringBuilder, spannableString, "⭐");
        ol.J2(spannableStringBuilder, "XTR", "XTR ");
        ol.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(boolean z, String str, mo2[] mo2VarArr) {
        mo2 mo2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (mo2VarArr == null || (mo2Var = mo2VarArr[0]) == null) {
            if (z) {
                i = 2131231964;
            } else {
                i = 2131232315;
            }
            mo2Var = new mo2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            mo2Var.I = f;
            mo2Var.J = f;
        }
        if (z) {
            mo2Var.d = false;
        }
        if (mo2VarArr != null) {
            mo2VarArr[0] = mo2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(mo2Var, 0, spannableString.length() - 1, 33);
        ol.J2(spannableStringBuilder, "⭐", "⭐️");
        ol.J2(spannableStringBuilder, "⭐", "⭐ ");
        ol.J2(spannableStringBuilder, spannableString, "⭐");
        ol.J2(spannableStringBuilder, "XTR", "XTR ");
        ol.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(TL_stars.StarsAmount starsAmount, String str, mo2[] mo2VarArr) {
        return b1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, mo2VarArr);
    }

    public static android.text.SpannableStringBuilder b1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.mo2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e5b.b1(boolean, java.lang.CharSequence, float, mo2[]):android.text.SpannableStringBuilder");
    }

    public static x3b c1(af0 af0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final dm3 dm3Var = new dm3(z, i2, str, imageReceiver, new boolean[1]);
        dm3Var.run();
        ds7 f = ds7.f(i2);
        if (z) {
            i = ds7.Y2;
        } else {
            i = ds7.X2;
        }
        return new x3b(f.h(af0Var, i, new pic() {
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
        }), ds7.f(i2).h(af0Var, ds7.y0, new pic() {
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

    public static void d1(af0 af0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        c1(af0Var, imageReceiver, str, false);
    }

    public static void e1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = pe4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(cr5.b(document), ig4.m(i, i, "_"), cr5.c(x, document), ig4.m(i, i, "_"), mr3.d(document.thumbs, wtb.a7, 0.35f, false), 0L, null, null, 0);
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

    public static x3b g1(af0 af0Var, ImageReceiver imageReceiver, int i) {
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
        return c1(af0Var, imageReceiver, str, false);
    }

    public static void h1(af0 af0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        c1(af0Var, imageReceiver, str, true);
    }

    public static void i1(Context context, int i, long j, TL_stories.Boost boost, rtb rtbVar) {
        int i2;
        if (context == null) {
            return;
        }
        ky0 h = cn9.h(1, rtbVar, context, false);
        LinearLayout j2 = cn9.j(context, 1);
        j2.setPadding(0, ol.M(20.0f), 0, ol.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, sye.t(-1, 150, 7, 0, 0, 0, 10));
        l4b l4bVar = new l4b(context, 70, 0);
        frameLayout.addView(l4bVar, sye.c(-1.0f, -1));
        zv4 zv4Var = new zv4(context, 1, 2);
        pv4 pv4Var = zv4Var.b;
        pv4Var.z = wtb.Wk;
        pv4Var.A = wtb.Xk;
        pv4Var.b();
        zv4Var.setStarParticlesView(l4bVar);
        frameLayout.addView(zv4Var, sye.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        zv4Var.setPaused(false);
        TextView textView = new TextView(context);
        ig4.w(textView, wtb.j5, rtbVar, 1, 20.0f);
        textView.setGravity(17);
        ky0[] ky0VarArr = new ky0[1];
        textView.setText(of6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = np8.m(j2, textView, sye.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(wtb.b0(ol.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(ol.M(4.0f), 0, ol.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(ol.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(of6.H(' ', "BoostingBoostsCount", i3)));
        mo2 mo2Var = new mo2(2131231935, 2);
        mo2Var.r = 0.0f;
        mo2Var.s = ol.M(0.66f);
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        j2.addView(m, sye.t(-2, 20, 17, 20, 4, 20, 4));
        dpb dpbVar = new dpb(context, rtbVar);
        dpbVar.o(of6.M0(2131753612, null), i, j, new j3b(ky0VarArr, j, (byte) 6));
        dpbVar.g(of6.M0(2131753611, null), of6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = of6.M0(2131753600, null);
            String M02 = of6.M0(2131753599, null);
            i2 = 1;
            yt6 yt6Var = new yt6(ky0VarArr, j, boost, (byte) 28);
            ky0VarArr = ky0VarArr;
            dpbVar.j(M0, M02, yt6Var);
        } else {
            i2 = 1;
        }
        String M03 = of6.M0(2131753647, null);
        String format = of6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = of6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        dpbVar.g(M03, of6.a0(null, null, 2131742327, objArr), null, null);
        String M04 = of6.M0(2131753592, null);
        String format3 = of6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = of6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        dpbVar.g(M04, of6.a0(null, null, 2131742327, objArr2), null, null);
        j2.addView(dpbVar, sye.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        ma6 ma6Var = new ma6(context, rtbVar);
        uub.X(ma6Var, wtb.z6, rtbVar);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        ma6Var.setTextSize(i2, 14.0f);
        ma6Var.setText(ol.O2(of6.M0(2131744569, null), -1, 0, new yg1(context, (byte) 17), null));
        ma6Var.setGravity(17);
        j2.addView(ma6Var, sye.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        a61 a61Var = new a61(rtbVar, context, true);
        a61Var.i(of6.M0(2131747545, null), false, true);
        a61Var.setOnClickListener(new g5(ky0VarArr, (byte) 5));
        j2.addView(a61Var, sye.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.N = j2;
        ky0VarArr[0] = h;
        h.R0 = false;
        h.F();
        e S = LaunchActivity.S();
        if (!ol.P1() && !ol.t1(S)) {
            ky0VarArr[0].U(S);
        }
        zv4Var.setPaused(false);
        ky0VarArr[0].show();
        ky0VarArr[0].n(new eoa(zv4Var, (byte) 15));
    }

    public static r9a j1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, iic iicVar, rtb rtbVar) {
        vj resellAmount;
        wj wjVar = wj.a;
        if (tL_starGiftUnique == null) {
            resellAmount = vj.h(yg7.s1(i).l4.o.f(), wjVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(wj.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(wjVar);
        }
        r9a r9aVar = new r9a(context, rtbVar, i, resellAmount, new ow9(iicVar, r8, (byte) 13));
        r9a[] r9aVarArr = {r9aVar};
        r9aVar.show();
        return r9aVarArr[0];
    }

    public static void k1(Context context, long j, boolean z, final iic iicVar, rtb rtbVar) {
        int i;
        int i2;
        CharSequence l;
        ky0[] ky0VarArr;
        long j2;
        boolean z2 = false;
        ky0 h = cn9.h(1, rtbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o());
        a61 a61Var = null;
        textView.setText(of6.M0(2131747446, null));
        textView.setTextSize(1, 20.0f);
        int i3 = wtb.G6;
        uub.X(textView, i3, rtbVar);
        linearLayout.addView(textView, sye.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        hz7 hz7Var = new hz7(context, rtbVar);
        hz7Var.setForceForceUseCenter(true);
        hz7Var.setText(of6.M0(2131747447, null));
        hz7Var.setLeftPadding(ol.M(36.0f));
        uub.X(editTextBoldCursor, i3, rtbVar);
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = ol.M(16.0f);
        editTextBoldCursor.setPadding(ol.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        uub.C(editTextBoldCursor, wtb.lg, rtbVar);
        uub.l(editTextBoldCursor, 36, wtb.mg, rtbVar);
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new pu0(hz7Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232779);
        linearLayout2.addView(imageView, sye.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, sye.p(-1, -2, 1.0f, 119));
        hz7Var.e(editTextBoldCursor);
        hz7Var.addView(linearLayout2, sye.e(-1, -2, 48));
        linearLayout.addView(hz7Var, sye.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        uub.X(textView2, wtb.A6, null);
        hz7Var.addView(textView2, sye.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        ma6 ma6Var = new ma6(context, null);
        ma6Var.setText(ol.E2(ol.O2(of6.M0(2131747449, null), -1, 0, new yg1(context, (byte) 18), null), true));
        ma6Var.setTextSize(1, 12.0f);
        uub.X(ma6Var, wtb.z6, rtbVar);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        linearLayout.addView(ma6Var, sye.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final a61 i4 = ttb.i(24, rtbVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747445;
        } else {
            i2 = 2131747451;
        }
        i4.i(of6.M0(i2, null), false, true);
        linearLayout.addView(i4, sye.o(-1, 48));
        if (i5 > 0 && z) {
            a61 i6 = ttb.i(24, rtbVar, context, false);
            i6.i(of6.M0(2131747450, null), false, false);
            linearLayout.addView(i6, sye.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            a61Var = i6;
        }
        h.N = linearLayout;
        final ky0[] ky0VarArr2 = {h};
        if (i5 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new k4b(editTextBoldCursor, hz7Var, j, z, i4, textView2));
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
                iicVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new s3b(editTextBoldCursor2, ky0VarArr2, (byte) 1));
                return true;
            }
        });
        q3b q3bVar = new q3b(zArr, iicVar, editTextBoldCursor, i4, ky0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i4.setOnClickListener(q3bVar);
        if (a61Var != null) {
            a61 a61Var2 = a61Var;
            q3b q3bVar2 = new q3b(zArr, iicVar, a61Var2, editTextBoldCursor2, ky0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            ky0VarArr = ky0VarArr2;
            a61Var2.setOnClickListener(q3bVar2);
        } else {
            ky0VarArr = ky0VarArr2;
        }
        ky0VarArr[0].F();
        ky0VarArr[0].setOnDismissListener(new yg4(editTextBoldCursor2, (byte) 3));
        ky0VarArr[0].show();
        e Q = LaunchActivity.Q();
        if (Q instanceof bw1) {
            z2 = ((bw1) Q).ea();
        }
        s3b s3bVar = new s3b(ky0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        ol.e3(s3bVar, j2);
    }

    public static defpackage.ky0 l1(final android.content.Context r61, final boolean r62, final long r63, final int r65, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r66, final defpackage.rtb r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e5b.l1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, rtb):ky0");
    }

    public static void m1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, rtb rtbVar) {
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
        l1(activity, false, 0L, i, starsTransaction, rtbVar);
    }

    public static void n1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, rtb rtbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = yg7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        l1(context, false, 0L, i, starsTransaction, rtbVar);
    }

    public static CharSequence t1(CharSequence charSequence, boolean z) {
        mo2[] mo2VarArr;
        rjc c;
        if (z && (charSequence instanceof Spanned)) {
            for (mo2 mo2Var : (mo2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), mo2.class)) {
                Drawable drawable = mo2Var.c;
                if (drawable != null && !(drawable instanceof rjc) && (c = rjc.c(a.b.getResources(), 2131231965, null)) != null) {
                    c.setBounds(mo2Var.c.getBounds());
                    mo2Var.c = c;
                    mo2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void E0() {
        r1();
        lc9 lc9Var = this.c;
        if (lc9Var != null && this.V != null && lc9Var.getLayoutParams() != null) {
            int y = z00.y(48.0f, this.c0, -ol.M(8.0f));
            int y2 = z00.y(48.0f, this.d0, -ol.M(8.0f));
            ol.w3(this.c, 0, y, 0, y2);
            lc9 lc9Var2 = this.c;
            int i = -y;
            lc9Var2.setPadding(lc9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void F0(ArrayList arrayList, kfc kfcVar) {
        boolean z;
        lc9 lc9Var;
        int i;
        o1("FILL_BEFORE");
        mqa mqaVar = this.V;
        if (mqaVar != null && mqaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        b3b v = b3b.v(this.currentAccount, false);
        bec becVar = new bec(-2);
        becVar.c = (tb) super.o0(getParentActivity());
        arrayList.add(becVar);
        arrayList.add(bec.k(this.j0));
        a61 a61Var = this.s0;
        if (a61Var != null) {
            if (getMessagesController().l4.G2.f) {
                i = 0;
            } else {
                i = 8;
            }
            a61Var.setVisibility(i);
        }
        arrayList.add(bec.D(null));
        if (getMessagesController().l4.M2.f) {
            arrayList.add(yb.i(-4, getThemedColor(wtb.lk), ua2.b0(of6.M0(2131743407, null)), of6.M0(2131743408, null)));
            arrayList.add(bec.D(null));
        }
        if (v.e && !v.v.isEmpty()) {
            cq1.o(2131744846, null, arrayList);
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = w4b.b;
                bec L = bec.L(w4b.class);
                L.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(L);
            }
            if (v.x) {
                arrayList.add(bec.q(arrayList.size(), 33));
            } else if (!v.y) {
                bec c = bec.c(-3, 2131230874, of6.M0(2131744845, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(bec.D(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(bec.n(this.W, -2));
            if (z && (lc9Var = this.c) != null) {
                lc9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(bec.m(this.h0));
        }
        o1("FILL_AFTER");
    }

    public final void M0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e5b.M0(int):void");
    }

    public final void N0(Context context) {
        if (yg7.s1(this.currentAccount).w2()) {
            i5.b(this.currentAccount);
        } else {
            new v4b(context, this.resourceProvider).show();
        }
    }

    public final void O0(Context context) {
        new v4b(context, this.resourceProvider).show();
    }

    public final void P0() {
        b3b.v(this.currentAccount, false).r();
        j05.a1(true, nk0.a(this.currentAccount).b());
    }

    public final void Q0(bec becVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                b41.b0(this).I(2131624223, of6.M0(2131744802, null), ol.T2(of6.G((int) becVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                b3b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                b41.b0(this).Q(2131624012, 36, of6.a0(null, null, 2131743519, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i;
        this.H = false;
        this.F = ol.M(238.0f);
        mqa mqaVar = new mqa(context);
        this.V = mqaVar;
        boolean z2 = true;
        mqaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            qo5 qo5Var = this.parentLayout;
            if (qo5Var != null && ((ActionBarLayout) qo5Var).T0) {
                i = 0;
            } else {
                i = ol.m;
            }
            this.c0 = i;
            this.d0 = ol.n;
        }
        this.V.setGeometry(new xt8(this, (byte) 19));
        this.V.A(-z00.y(48.0f, this.c0, -ol.M(8.0f)), -z00.y(48.0f, this.d0, -ol.M(8.0f)));
        mqa mqaVar2 = this.V;
        mqaVar2.getClass();
        this.W = new xv8((byte) 8, context, mqaVar2);
        this.U = new d5b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new xv8((byte) 9, context, this);
        super.createView(context);
        u45 u45Var = this.s;
        getBaseSimpleGlass().j(u45Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new bh0(this, new b4b(u45Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.U.d;
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        mqa mqaVar3 = this.V;
        mqaVar3.addView(this.X, mqaVar3.indexOfChild(frameLayout), sye.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        f3b f3bVar = new f3b(this, (byte) 0);
        j63 j63Var = j63.h;
        cn0 cn0Var = new cn0(0, f3bVar, j63Var, 380L, false);
        this.Y = cn0Var;
        this.Z = new cn0(1, new f3b(this, (byte) 1), j63Var, 380L, false);
        this.a0 = new cn0(2, new f3b(this, (byte) 2), j63Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.N()) {
            z = false;
        } else {
            z = true;
        }
        cn0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new lu7(this, (byte) 28));
        r1();
        gm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(h0e.l(this.resourceProvider));
        c.r(ol.M(9.66f));
        c.s(ol.M(18.0f));
        frameLayout.setBackground(c);
        qo5 qo5Var2 = this.parentLayout;
        if (qo5Var2 != null && ((ActionBarLayout) qo5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        frameLayout2.setClickable(true);
        zv4 zv4Var = new zv4(context, 1, 2);
        this.T = zv4Var;
        pv4 pv4Var = zv4Var.b;
        pv4Var.z = wtb.Wk;
        pv4Var.A = wtb.Xk;
        pv4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, sye.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        j0(of6.M0(2131743854, null), ol.E2(ol.O2(of6.M0(2131743851, null), -1, 0, new yg1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63Var);
        yd3Var.n(350L);
        this.c.setItemAnimator(yd3Var);
        this.c.setOnItemClickListener(new c99(this, (byte) 11));
        lm4 lm4Var = new lm4(getParentActivity());
        this.i0 = lm4Var;
        this.s.addView(lm4Var, sye.c(-1.0f, -1));
        b3b v = b3b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, ol.M(24.0f), 0, ol.M(10.0f));
        un unVar = new un(getParentActivity(), false, true, false);
        this.l0 = unVar;
        unVar.setTypeface(ol.o());
        this.l0.setTextSize(ol.M(32.0f));
        this.l0.setGravity(17);
        uub.U(this.l0, wtb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        kr5 kr5Var = new kr5(42.0f, this.currentAccount, this.l0);
        k79 k79Var = new k79(2131624214, ol.M(42.0f), ol.M(42.0f));
        ImageReceiver imageReceiver = kr5Var.b;
        imageReceiver.g0(k79Var);
        imageReceiver.M(2);
        kr5Var.f = false;
        kr5Var.h = -ol.M(3.0f);
        this.k0.setSpan(kr5Var, 0, 1, 33);
        this.j0.addView(this.l0, sye.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(of6.M0(2131742334, null));
        uub.X(this.m0, wtb.z6, this.resourceProvider);
        this.j0.addView(this.m0, sye.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        z56 z56Var = new z56((byte) 27, getParentActivity(), this);
        this.o0 = z56Var;
        frameLayout3.addView(z56Var);
        a61 a61Var = new a61(this.resourceProvider, getParentActivity(), true);
        this.p0 = a61Var;
        a61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) {
            public final e5b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                e5b e5bVar = this.b;
                switch (b) {
                    case 0:
                        e5bVar.N0(context2);
                        return;
                    default:
                        e5bVar.O0(context2);
                        return;
                }
            }
        });
        this.o0.addView(this.p0, sye.e(-1, 48, 119));
        kub kubVar = new kub((byte) 19, getParentActivity(), this);
        this.q0 = kubVar;
        frameLayout3.addView(kubVar);
        a61 a61Var2 = new a61(this.resourceProvider, getParentActivity(), true);
        this.r0 = a61Var2;
        a61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new mo2(2131231984, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) of6.M0(2131744608, null));
        this.r0.i(spannableStringBuilder, false, true);
        this.r0.setOnClickListener(new View.OnClickListener(this) {
            public final e5b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                e5b e5bVar = this.b;
                switch (b) {
                    case 0:
                        e5bVar.N0(context2);
                        return;
                    default:
                        e5bVar.O0(context2);
                        return;
                }
            }
        });
        this.q0.addView(this.r0, sye.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        a61 a61Var3 = new a61(this.resourceProvider, getParentActivity(), true);
        this.n0 = a61Var3;
        a61Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new mo2(2131231980, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) of6.M0(2131744665, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) {
            public final e5b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                e5b e5bVar = this.b;
                switch (b) {
                    case 0:
                        e5bVar.presentFragment(new yt0(0, e5bVar.getUserConfig().e()));
                        return;
                    default:
                        e5bVar.P0();
                        return;
                }
            }
        });
        this.q0.addView(this.n0, sye.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout3, sye.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        a61 a61Var4 = new a61(this.resourceProvider, getParentActivity(), false);
        this.s0 = a61Var4;
        a61Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new mo2(2131231898, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) of6.M0(2131743852, null));
        this.s0.i(spannableStringBuilder3, false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final e5b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                e5b e5bVar = this.b;
                switch (b) {
                    case 0:
                        e5bVar.presentFragment(new yt0(0, e5bVar.getUserConfig().e()));
                        return;
                    default:
                        e5bVar.P0();
                        return;
                }
            }
        });
        this.j0.addView(this.s0, sye.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        p1();
        wb wbVar = this.v0;
        if (wbVar != null) {
            wbVar.O(false);
        }
        iu0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = iu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (tL_starsRevenueStatus = h.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
            z2 = false;
        }
        q1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.w3;
        int i4 = ds7.B3;
        int i5 = ds7.A3;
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
            b3b v = b3b.v(this.currentAccount, false);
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
        } else if (i == ds7.z3) {
            p1();
        } else if (i == ds7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            p1();
        }
    }

    @Override
    public final void h0() {
        mqa mqaVar;
        o1("RESTORE_BEFORE");
        super.h0();
        if (this.f0 && (mqaVar = this.V) != null && this.b0 != -1) {
            mqaVar.a();
        }
        this.f0 = false;
        o1("RESTORE_AFTER");
    }

    @Override
    public final void i0() {
        this.s.addView(this.V, sye.c(-1.0f, -1));
        this.V.v(this.c, new f3b(this, (byte) 3));
        mqa mqaVar = this.V;
        d5b d5bVar = this.U;
        mqaVar.y(d5bVar, d5bVar.b, new bqa((byte) 10));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(sye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        E0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        mqa mqaVar = this.V;
        if (mqaVar == null || motionEvent == null || mqaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final rc9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new qn8(this, (byte) 25), getResourceProvider(), (byte) 4);
        this.v0 = wbVar;
        wbVar.r = false;
        return wbVar;
    }

    @Override
    public final u86 l0(Context context) {
        mqa mqaVar = this.V;
        mqaVar.getClass();
        return new eh2((Object) mqaVar, (byte) 5);
    }

    @Override
    public final w0b m0() {
        return new l4b(getParentActivity(), 75, 1);
    }

    @Override
    public final View o0(Context context) {
        throw null;
    }

    public final void o1(String str) {
        boolean z;
        int top;
        if (this.V != null) {
            StringBuilder p = np8.p("Stars event=", str, " row=");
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
            xv8 xv8Var = this.W;
            int i = 0;
            if (xv8Var != null && xv8Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            xv8 xv8Var2 = this.W;
            if (xv8Var2 == null) {
                top = 0;
            } else {
                top = xv8Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            xv8 xv8Var3 = this.W;
            if (xv8Var3 != null) {
                i = xv8Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            mqa mqaVar = this.V;
            if (!mqaVar.a) {
                return;
            }
            mqaVar.b = Math.max(mqaVar.b, 30);
            mqaVar.f(str, null, 0, 0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ds7.f(this.currentAccount).b(this, ds7.w3);
        ds7.f(this.currentAccount).b(this, ds7.z3);
        ds7.f(this.currentAccount).b(this, ds7.A3);
        ds7.f(this.currentAccount).b(this, ds7.B3);
        ds7.f(this.currentAccount).b(this, ds7.D3);
        b3b.v(this.currentAccount, false).Q(true);
        b3b.v(this.currentAccount, false).P();
        b3b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        lc9 lc9Var = this.c;
        if (lc9Var != null) {
            lc9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        ds7.f(this.currentAccount).n(this, ds7.w3);
        ds7.f(this.currentAccount).n(this, ds7.z3);
        ds7.f(this.currentAccount).n(this, ds7.A3);
        ds7.f(this.currentAccount).n(this, ds7.B3);
        ds7.f(this.currentAccount).n(this, ds7.D3);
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
        zv4 zv4Var = this.T;
        if (zv4Var != null) {
            zv4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        zv4 zv4Var = this.T;
        if (zv4Var != null) {
            zv4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    public final void p1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        b3b v = b3b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) H0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        a61 a61Var = this.p0;
        if (v.m().amount > 0) {
            i = 2131744793;
        } else {
            i = 2131744794;
        }
        a61Var.i(of6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = iu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        q1(z, true);
    }

    @Override
    public final float q0() {
        lc9 lc9Var = this.c;
        if (lc9Var == null) {
            return 0.0f;
        }
        return lc9Var.getY();
    }

    public final void q1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.u0 = z;
        z56 z56Var = this.o0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            z56Var.setVisibility(0);
            this.q0.setVisibility(0);
            ViewPropertyAnimator animate = this.o0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final e5b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    e5b e5bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                e5bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                e5bVar.q0.setVisibility(8);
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
                public final e5b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    e5b e5bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                e5bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                e5bVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        z56Var.animate().cancel();
        this.q0.animate().cancel();
        kub kubVar = this.q0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        kubVar.setAlpha(f);
        z56 z56Var2 = this.o0;
        if (z) {
            f3 = 0.0f;
        }
        z56Var2.setAlpha(f3);
        kub kubVar2 = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        kubVar2.setVisibility(i);
        z56 z56Var3 = this.o0;
        if (z) {
            i2 = 8;
        }
        z56Var3.setVisibility(i2);
    }

    @Override
    public final View r0() {
        return this.V;
    }

    public final void r1() {
        if (this.X == null) {
            return;
        }
        int M = ol.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        s1();
    }

    @Override
    public final void s0(boolean z) {
        cn0 cn0Var = this.a0;
        if (cn0Var != null && cn0Var.f != z) {
            cn0Var.a(z, true);
        }
    }

    public final void s1() {
        float f;
        View view = this.X;
        if (view == null) {
            return;
        }
        cn0 cn0Var = this.Y;
        float f2 = 0.0f;
        if (cn0Var == null) {
            f = 0.0f;
        } else {
            f = cn0Var.e;
        }
        cn0 cn0Var2 = this.Z;
        if (cn0Var2 != null) {
            f2 = cn0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * ol.M(44.0f)));
    }

    @Override
    public final void u0() {
        boolean z;
        o1("SAVE_BEFORE");
        super.u0();
        mqa mqaVar = this.V;
        if (mqaVar != null && mqaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        lc9 lc9Var = this.c;
        if (lc9Var != null && this.Q >= 0) {
            this.R -= lc9Var.getPaddingTop();
        }
        o1("SAVE_AFTER");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
