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
public final class h3b extends e35 implements hq7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public ku4 T;
    public g3b U;
    public poa V;
    public eu8 W;
    public View X;
    public fm0 Y;
    public fm0 Z;
    public fm0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public eu8 h0;
    public uk4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public in l0;
    public TextView m0;
    public d51 n0;
    public i46 o0;
    public d51 p0;
    public lsb q0;
    public d51 r0;
    public d51 s0;
    public boolean t0;
    public boolean u0;
    public wb v0;
    public int b0 = -1;
    public final lqa g0 = new lqa(this, (byte) 12);

    public h3b() {
        this.N = true;
    }

    public static void B0(fnb fnbVar, int i, TL_stars.StarGift starGift, trb trbVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((cnb) fnbVar.g(xd6.M0(2131750253, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        gd6 gd6Var = new gd6(textView, hl.M(90.0f), 0, trbVar);
        gd6Var.a(xrb.p1(0.21f, textView.getPaint().getColor()), xrb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(gd6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final e1b v = e1b.v(i, false);
            final long j = starGift.id;
            final hl9 hl9Var = new hl9(textView, (byte) 12);
            final boolean[] zArr = {false};
            final hq7[] hq7VarArr = {new hq7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    e1b e1bVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = lq7.G3) && (G = (e1bVar = e1b.this).G(j)) != null) {
                        zArr2[0] = true;
                        lq7.f(e1bVar.a).n(hq7VarArr[0], i4);
                        hl9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            lq7 f = lq7.f(i2);
            hq7 hq7Var = hq7VarArr[0];
            int i3 = lq7.G3;
            f.a(hq7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                lq7.f(i2).n(hq7VarArr[0], i3);
                hl9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = xd6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = xd6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(xd6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = xd6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = xd6.K("Gift2Availability4Value", i4, ',', xd6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void C0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new m2b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder F0(TL_stars.StarsAmount starsAmount) {
        return G0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder G0(TL_stars.StarsAmount starsAmount, float f, char c) {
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
                spannableStringBuilder.append((CharSequence) str.concat(xd6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(xd6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(xd6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder H0(TL_stars.StarsAmount starsAmount, float f, char c) {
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
                spannableStringBuilder.append((CharSequence) str.concat(xd6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(xd6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + hl.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder I0(TL_stars.StarsAmount starsAmount) {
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
            spannableStringBuilder.append((CharSequence) str.concat(xd6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.M0(2131744733, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) xd6.H(',', "Stars", (int) j));
        return spannableStringBuilder;
    }

    public static String J0(long j) {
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
        return str.concat(xd6.E(Math.abs(j / 1000000000), ','));
    }

    public static String K0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return xd6.M0(2131744581, null);
        }
        if (starsTransaction.posts_search) {
            return xd6.M0(2131744585, null);
        }
        if (starsTransaction.premium_gift) {
            return xd6.M0(2131744584, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744593;
            } else {
                i5 = 2131744594;
            }
            return xd6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return xd6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return xd6.M0(2131744608, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return xd6.M0(2131744853, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return xd6.a0(null, null, 2131744810, cc.I0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return xd6.M0(2131749868, null);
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
                    return xd6.M0(i4, null);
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
                return xd6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return xd6.M0(2131744812, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return xd6.M0(2131744742, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744751;
                if (starsTransaction.sent_by != null) {
                    if (jfc.D(ef7.s1(i).X1(Long.valueOf(ig3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744750;
                    }
                    return xd6.M0(i8, null);
                }
                return xd6.M0(2131744751, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = ig3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = wec.t0;
                if (i9 >= 0) {
                    return jfc.r(ef7.s1(i10).X1(Long.valueOf(n)));
                }
                TLRPC.Chat M0 = ef7.s1(i10).M0(Long.valueOf(-n));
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
                        i2 = 2131744600;
                        return xd6.M0(i2, null);
                    }
                }
                i2 = 2131744570;
                return xd6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return xd6.M0(2131744610, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return xd6.M0(2131744611, null);
                }
                return xd6.M0(2131744572, null);
            }
        }
    }

    public static SpannableStringBuilder Q0(CharSequence charSequence, float f) {
        return R0(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder R0(CharSequence charSequence, float f, float f2, float f3) {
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
        gn2 gn2Var = new gn2(2131231059, 0);
        gn2Var.d = false;
        gn2Var.r = 0.0f;
        gn2Var.s = f2;
        gn2Var.H = f3;
        gn2Var.I = f;
        gn2Var.J = f;
        spannableString.setSpan(gn2Var, 0, spannableString.length() - 1, 33);
        hl.J2(spannableStringBuilder, "💎", "💎️");
        hl.J2(spannableStringBuilder, "💎", "💎 ");
        hl.J2(spannableStringBuilder, spannableString, "💎");
        hl.J2(spannableStringBuilder, "XTR", "XTR ");
        hl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder S0(CharSequence charSequence) {
        return T0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder T0(CharSequence charSequence, float f, gn2[] gn2VarArr) {
        return X0(false, charSequence, f, gn2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, boolean z) {
        return W0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder V0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return W0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder W0(boolean z, CharSequence charSequence, float f, gn2[] gn2VarArr) {
        return X0(z, charSequence, f, gn2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, gn2[] gn2VarArr, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        gn2 gn2Var;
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
        if (gn2VarArr == null || (gn2Var = gn2VarArr[0]) == null) {
            if (z) {
                i = 2131231964;
            } else {
                i = 2131232315;
            }
            gn2Var = new gn2(i, 0);
            if (gn2VarArr != null) {
                gn2VarArr[0] = gn2Var;
            }
        }
        gn2Var.r = 0.0f;
        gn2Var.s = f2;
        gn2Var.H = f3;
        if (z) {
            gn2Var.d = false;
            float f4 = f * 0.2f;
            gn2Var.I = f4;
            gn2Var.J = f4;
        } else {
            gn2Var.I = f;
            gn2Var.J = f;
        }
        spannableString.setSpan(gn2Var, 0, spannableString.length() - 1, 33);
        hl.J2(spannableStringBuilder, "⭐", "⭐️");
        hl.J2(spannableStringBuilder, "⭐", "⭐ ");
        hl.J2(spannableStringBuilder, spannableString, "⭐");
        hl.J2(spannableStringBuilder, "XTR", "XTR ");
        hl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Y0(boolean z, String str, gn2[] gn2VarArr) {
        gn2 gn2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (gn2VarArr == null || (gn2Var = gn2VarArr[0]) == null) {
            if (z) {
                i = 2131231964;
            } else {
                i = 2131232315;
            }
            gn2Var = new gn2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            gn2Var.I = f;
            gn2Var.J = f;
        }
        if (z) {
            gn2Var.d = false;
        }
        if (gn2VarArr != null) {
            gn2VarArr[0] = gn2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(gn2Var, 0, spannableString.length() - 1, 33);
        hl.J2(spannableStringBuilder, "⭐", "⭐️");
        hl.J2(spannableStringBuilder, "⭐", "⭐ ");
        hl.J2(spannableStringBuilder, spannableString, "⭐");
        hl.J2(spannableStringBuilder, "XTR", "XTR ");
        hl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(TL_stars.StarsAmount starsAmount, String str, gn2[] gn2VarArr) {
        return a1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, gn2VarArr);
    }

    public static android.text.SpannableStringBuilder a1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.gn2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3b.a1(boolean, java.lang.CharSequence, float, gn2[]):android.text.SpannableStringBuilder");
    }

    public static a2b b1(de0 de0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final sk3 sk3Var = new sk3(z, i2, str, imageReceiver, new boolean[1]);
        sk3Var.run();
        lq7 f = lq7.f(i2);
        if (z) {
            i = lq7.Y2;
        } else {
            i = lq7.X2;
        }
        return new a2b(f.h(de0Var, i, new ngc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                sk3 sk3Var2 = sk3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        sk3Var2.run();
                        return;
                    default:
                        sk3Var2.run();
                        return;
                }
            }
        }), lq7.f(i2).h(de0Var, lq7.y0, new ngc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                sk3 sk3Var2 = sk3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        sk3Var2.run();
                        return;
                    default:
                        sk3Var2.run();
                        return;
                }
            }
        }), (byte) 0);
    }

    public static void c1(de0 de0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        b1(de0Var, imageReceiver, str, false);
    }

    public static void d1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = zc4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(mp5.b(document), se4.n(i, i, "_"), mp5.c(x, document), se4.n(i, i, "_"), yp3.d(document.thumbs, xrb.a7, 0.35f, false), 0L, null, null, 0);
    }

    public static void e1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        TLRPC.Document document;
        if (starGift == null) {
            document = null;
        } else {
            document = starGift.getDocument();
        }
        d1(imageReceiver, document, i);
    }

    public static a2b f1(de0 de0Var, ImageReceiver imageReceiver, int i) {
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
        return b1(de0Var, imageReceiver, str, false);
    }

    public static void g1(de0 de0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        b1(de0Var, imageReceiver, str, true);
    }

    public static void h1(Context context, int i, long j, TL_stories.Boost boost, trb trbVar) {
        int i2;
        if (context == null) {
            return;
        }
        nx0 h = jl9.h(1, trbVar, context, false);
        LinearLayout i3 = jl9.i(context, 1);
        i3.setPadding(0, hl.M(20.0f), 0, hl.M(4.0f));
        i3.setClipChildren(false);
        i3.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i3.addView(frameLayout, rwe.t(-1, 150, 7, 0, 0, 0, 10));
        o2b o2bVar = new o2b(context, 70, 0);
        frameLayout.addView(o2bVar, rwe.c(-1.0f, -1));
        ku4 ku4Var = new ku4(context, 1, 2);
        au4 au4Var = ku4Var.b;
        au4Var.z = xrb.Wk;
        au4Var.A = xrb.Xk;
        au4Var.b();
        ku4Var.setStarParticlesView(o2bVar);
        frameLayout.addView(ku4Var, rwe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ku4Var.setPaused(false);
        TextView textView = new TextView(context);
        se4.x(textView, xrb.j5, trbVar, 1, 20.0f);
        textView.setGravity(17);
        nx0[] nx0VarArr = new nx0[1];
        textView.setText(xd6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = tn8.m(i3, textView, rwe.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(xrb.b0(hl.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(hl.M(4.0f), 0, hl.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(hl.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(xd6.H(' ', "BoostingBoostsCount", i4)));
        gn2 gn2Var = new gn2(2131231935, 2);
        gn2Var.r = 0.0f;
        gn2Var.s = hl.M(0.66f);
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        i3.addView(m, rwe.t(-2, 20, 17, 20, 4, 20, 4));
        fnb fnbVar = new fnb(context, trbVar);
        fnbVar.o(xd6.M0(2131753612, null), i, j, new m1b(nx0VarArr, j, (byte) 6));
        fnbVar.g(xd6.M0(2131753611, null), xd6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = xd6.M0(2131753600, null);
            String M02 = xd6.M0(2131753599, null);
            i2 = 1;
            is6 is6Var = new is6(nx0VarArr, j, boost, (byte) 28);
            nx0VarArr = nx0VarArr;
            fnbVar.j(M0, M02, is6Var);
        } else {
            i2 = 1;
        }
        String M03 = xd6.M0(2131753647, null);
        String format = xd6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = xd6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        fnbVar.g(M03, xd6.a0(null, null, 2131742333, objArr), null, null);
        String M04 = xd6.M0(2131753592, null);
        String format3 = xd6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = xd6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        fnbVar.g(M04, xd6.a0(null, null, 2131742333, objArr2), null, null);
        i3.addView(fnbVar, rwe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        v86 v86Var = new v86(context, trbVar);
        vsb.X(v86Var, xrb.z6, trbVar);
        vsb.G(v86Var, xrb.Xc, trbVar);
        v86Var.setTextSize(i2, 14.0f);
        v86Var.setText(hl.O2(xd6.M0(2131744575, null), -1, 0, new zf1(context, (byte) 17), null));
        v86Var.setGravity(17);
        i3.addView(v86Var, rwe.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        d51 d51Var = new d51(trbVar, context, true);
        d51Var.i(xd6.M0(2131747550, null), false, true);
        d51Var.setOnClickListener(new g5(nx0VarArr, (byte) 5));
        i3.addView(d51Var, rwe.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.O = i3;
        nx0VarArr[0] = h;
        h.T0 = false;
        h.J();
        e S = LaunchActivity.S();
        if (!hl.P1() && !hl.t1(S)) {
            nx0VarArr[0].Y(S);
        }
        ku4Var.setPaused(false);
        nx0VarArr[0].show();
        nx0VarArr[0].n(new lqa(ku4Var, (byte) 13));
    }

    public static z7a i1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, ggc ggcVar, trb trbVar) {
        oj resellAmount;
        pj pjVar = pj.a;
        if (tL_starGiftUnique == null) {
            resellAmount = oj.h(ef7.s1(i).l4.o.f(), pjVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(pj.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(pjVar);
        }
        z7a z7aVar = new z7a(context, trbVar, i, resellAmount, new wu9(ggcVar, r8, (byte) 13));
        z7a[] z7aVarArr = {z7aVar};
        z7aVar.show();
        return z7aVarArr[0];
    }

    public static void j1(Context context, long j, boolean z, final ggc ggcVar, trb trbVar) {
        int i;
        int i2;
        CharSequence l;
        nx0[] nx0VarArr;
        long j2;
        boolean z2 = false;
        nx0 h = jl9.h(1, trbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(hl.o());
        d51 d51Var = null;
        textView.setText(xd6.M0(2131747451, null));
        textView.setTextSize(1, 20.0f);
        int i3 = xrb.G6;
        vsb.X(textView, i3, trbVar);
        linearLayout.addView(textView, rwe.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        nx7 nx7Var = new nx7(context, trbVar);
        nx7Var.setForceForceUseCenter(true);
        nx7Var.setText(xd6.M0(2131747452, null));
        nx7Var.setLeftPadding(hl.M(36.0f));
        vsb.X(editTextBoldCursor, i3, trbVar);
        editTextBoldCursor.setCursorSize(hl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = hl.M(16.0f);
        editTextBoldCursor.setPadding(hl.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        vsb.C(editTextBoldCursor, xrb.lg, trbVar);
        vsb.l(editTextBoldCursor, 36, xrb.mg, trbVar);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new rt0(nx7Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232778);
        linearLayout2.addView(imageView, rwe.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, rwe.p(-1, -2, 1.0f, 119));
        nx7Var.e(editTextBoldCursor);
        nx7Var.addView(linearLayout2, rwe.e(-1, -2, 48));
        linearLayout.addView(nx7Var, rwe.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        vsb.X(textView2, xrb.A6, null);
        nx7Var.addView(textView2, rwe.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        v86 v86Var = new v86(context, null);
        v86Var.setText(hl.E2(hl.O2(xd6.M0(2131747454, null), -1, 0, new zf1(context, (byte) 18), null), true));
        v86Var.setTextSize(1, 12.0f);
        vsb.X(v86Var, xrb.z6, trbVar);
        vsb.G(v86Var, xrb.Xc, trbVar);
        linearLayout.addView(v86Var, rwe.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final d51 i4 = irb.i(24, trbVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747450;
        } else {
            i2 = 2131747456;
        }
        i4.i(xd6.M0(i2, null), false, true);
        linearLayout.addView(i4, rwe.o(-1, 48));
        if (i5 > 0 && z) {
            d51 i6 = irb.i(24, trbVar, context, false);
            i6.i(xd6.M0(2131747455, null), false, false);
            linearLayout.addView(i6, rwe.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            d51Var = i6;
        }
        h.O = linearLayout;
        final nx0[] nx0VarArr2 = {h};
        if (i5 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new n2b(editTextBoldCursor, nx7Var, j, z, i4, textView2));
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
                ggcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new v1b(editTextBoldCursor2, nx0VarArr2, (byte) 1));
                return true;
            }
        });
        t1b t1bVar = new t1b(zArr, ggcVar, editTextBoldCursor, i4, nx0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i4.setOnClickListener(t1bVar);
        if (d51Var != null) {
            d51 d51Var2 = d51Var;
            t1b t1bVar2 = new t1b(zArr, ggcVar, d51Var2, editTextBoldCursor2, nx0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            nx0VarArr = nx0VarArr2;
            d51Var2.setOnClickListener(t1bVar2);
        } else {
            nx0VarArr = nx0VarArr2;
        }
        nx0VarArr[0].J();
        nx0VarArr[0].setOnDismissListener(new if4(editTextBoldCursor2, (byte) 3));
        nx0VarArr[0].show();
        e Q = LaunchActivity.Q();
        if (Q instanceof cv1) {
            z2 = ((cv1) Q).da();
        }
        v1b v1bVar = new v1b(nx0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        hl.e3(v1bVar, j2);
    }

    public static defpackage.nx0 k1(final android.content.Context r61, final boolean r62, final long r63, final int r65, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r66, final defpackage.trb r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3b.k1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, trb):nx0");
    }

    public static void l1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, trb trbVar) {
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
        k1(activity, false, 0L, i, starsTransaction, trbVar);
    }

    public static void m1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, trb trbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = ef7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        k1(context, false, 0L, i, starsTransaction, trbVar);
    }

    public static CharSequence s1(CharSequence charSequence, boolean z) {
        gn2[] gn2VarArr;
        qhc c;
        if (z && (charSequence instanceof Spanned)) {
            for (gn2 gn2Var : (gn2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), gn2.class)) {
                Drawable drawable = gn2Var.c;
                if (drawable != null && !(drawable instanceof qhc) && (c = qhc.c(a.b.getResources(), 2131231965, null)) != null) {
                    c.setBounds(gn2Var.c.getBounds());
                    gn2Var.c = c;
                    gn2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void D0() {
        q1();
        ra9 ra9Var = this.c;
        if (ra9Var != null && this.V != null && ra9Var.getLayoutParams() != null) {
            int y = b00.y(48.0f, this.c0, -hl.M(8.0f));
            int y2 = b00.y(48.0f, this.d0, -hl.M(8.0f));
            hl.w3(this.c, 0, y, 0, y2);
            ra9 ra9Var2 = this.c;
            int i = -y;
            ra9Var2.setPadding(ra9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void E0(ArrayList arrayList, jdc jdcVar) {
        boolean z;
        ra9 ra9Var;
        int i;
        n1("FILL_BEFORE");
        poa poaVar = this.V;
        if (poaVar != null && poaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        e1b v = e1b.v(this.currentAccount, false);
        acc accVar = new acc(-2);
        accVar.c = (tb) super.n0(getParentActivity());
        arrayList.add(accVar);
        arrayList.add(acc.k(this.j0));
        d51 d51Var = this.s0;
        if (d51Var != null) {
            if (getMessagesController().l4.F2.f) {
                i = 0;
            } else {
                i = 8;
            }
            d51Var.setVisibility(i);
        }
        arrayList.add(acc.C(null));
        if (getMessagesController().l4.L2.f) {
            arrayList.add(yb.i(-4, getThemedColor(xrb.lk), n92.a0(xd6.M0(2131743413, null)), xd6.M0(2131743414, null)));
            arrayList.add(acc.C(null));
        }
        if (v.e && !v.v.isEmpty()) {
            dp1.o(2131744852, null, arrayList);
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = z2b.b;
                acc K = acc.K(z2b.class);
                K.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(K);
            }
            if (v.x) {
                arrayList.add(acc.q(arrayList.size(), 33));
            } else if (!v.y) {
                acc c = acc.c(-3, 2131230874, xd6.M0(2131744851, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(acc.C(null));
        }
        boolean K2 = v.K(0);
        this.t0 = K2;
        if (K2) {
            this.b0 = arrayList.size();
            arrayList.add(acc.n(this.W, -2));
            if (z && (ra9Var = this.c) != null) {
                ra9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(acc.m(this.h0));
        }
        n1("FILL_AFTER");
    }

    public final void L0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3b.L0(int):void");
    }

    public final void M0(Context context) {
        if (ef7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new y2b(context, this.resourceProvider).show();
        }
    }

    public final void N0(Context context) {
        new y2b(context, this.resourceProvider).show();
    }

    public final void O0() {
        e1b.v(this.currentAccount, false).r();
        ty4.g1(true, pj0.a(this.currentAccount).b());
    }

    public final void P0(acc accVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                e31.b0(this).I(2131624223, xd6.M0(2131744808, null), hl.T2(xd6.G((int) accVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                e1b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                e31.b0(this).Q(2131624012, 36, xd6.a0(null, null, 2131743525, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i;
        this.H = false;
        this.F = hl.M(238.0f);
        poa poaVar = new poa(context);
        this.V = poaVar;
        boolean z2 = true;
        poaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            zm5 zm5Var = this.parentLayout;
            if (zm5Var != null && ((ActionBarLayout) zm5Var).T0) {
                i = 0;
            } else {
                i = hl.m;
            }
            this.c0 = i;
            this.d0 = hl.n;
        }
        this.V.setGeometry(new es8(this, (byte) 19));
        this.V.A(-b00.y(48.0f, this.c0, -hl.M(8.0f)), -b00.y(48.0f, this.d0, -hl.M(8.0f)));
        poa poaVar2 = this.V;
        poaVar2.getClass();
        this.W = new eu8((byte) 8, context, poaVar2);
        this.U = new g3b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new eu8((byte) 10, context, this);
        super.createView(context);
        d35 d35Var = this.s;
        getBaseSimpleGlass().h(d35Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new dg0(this, new e2b(d35Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.U.d;
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        poa poaVar3 = this.V;
        poaVar3.addView(this.X, poaVar3.indexOfChild(frameLayout), rwe.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().a(this.X));
        i1b i1bVar = new i1b(this, (byte) 0);
        v43 v43Var = v43.h;
        fm0 fm0Var = new fm0(0, i1bVar, v43Var, 380L, false);
        this.Y = fm0Var;
        this.Z = new fm0(1, new i1b(this, (byte) 1), v43Var, 380L, false);
        this.a0 = new fm0(2, new i1b(this, (byte) 2), v43Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.y()) {
            z = false;
        } else {
            z = true;
        }
        fm0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new jc8(this, (byte) 27));
        q1();
        jl0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(cyd.l(this.resourceProvider));
        c.r(hl.M(9.66f));
        c.s(hl.M(18.0f));
        frameLayout.setBackground(c);
        zm5 zm5Var2 = this.parentLayout;
        if (zm5Var2 != null && ((ActionBarLayout) zm5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        frameLayout2.setClickable(true);
        ku4 ku4Var = new ku4(context, 1, 2);
        this.T = ku4Var;
        au4 au4Var = ku4Var.b;
        au4Var.z = xrb.Wk;
        au4Var.A = xrb.Xk;
        au4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, rwe.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        i0(xd6.M0(2131743860, null), hl.E2(hl.O2(xd6.M0(2131743857, null), -1, 0, new zf1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43Var);
        lc3Var.n(350L);
        this.c.setItemAnimator(lc3Var);
        this.c.setOnItemClickListener(new h79(this, (byte) 11));
        uk4 uk4Var = new uk4(getParentActivity());
        this.i0 = uk4Var;
        this.s.addView(uk4Var, rwe.c(-1.0f, -1));
        e1b v = e1b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, hl.M(24.0f), 0, hl.M(10.0f));
        in inVar = new in(getParentActivity(), false, true, false);
        this.l0 = inVar;
        inVar.setTypeface(hl.o());
        this.l0.setTextSize(hl.M(32.0f));
        this.l0.setGravity(17);
        vsb.U(this.l0, xrb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        up5 up5Var = new up5(42.0f, this.currentAccount, this.l0);
        p59 p59Var = new p59(2131624214, hl.M(42.0f), hl.M(42.0f));
        ImageReceiver imageReceiver = up5Var.b;
        imageReceiver.g0(p59Var);
        imageReceiver.M(2);
        up5Var.f = false;
        up5Var.h = -hl.M(3.0f);
        this.k0.setSpan(up5Var, 0, 1, 33);
        this.j0.addView(this.l0, rwe.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(xd6.M0(2131742340, null));
        vsb.X(this.m0, xrb.z6, this.resourceProvider);
        this.j0.addView(this.m0, rwe.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        i46 i46Var = new i46((byte) 27, getParentActivity(), this);
        this.o0 = i46Var;
        frameLayout3.addView(i46Var);
        d51 d51Var = new d51(this.resourceProvider, getParentActivity(), true);
        this.p0 = d51Var;
        d51Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) {
            public final h3b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                h3b h3bVar = this.b;
                switch (b) {
                    case 0:
                        h3bVar.M0(context2);
                        return;
                    default:
                        h3bVar.N0(context2);
                        return;
                }
            }
        });
        this.o0.addView(this.p0, rwe.e(-1, 48, 119));
        lsb lsbVar = new lsb((byte) 19, getParentActivity(), this);
        this.q0 = lsbVar;
        frameLayout3.addView(lsbVar);
        d51 d51Var2 = new d51(this.resourceProvider, getParentActivity(), true);
        this.r0 = d51Var2;
        d51Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new gn2(2131231984, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xd6.M0(2131744614, null));
        this.r0.i(spannableStringBuilder, false, true);
        this.r0.setOnClickListener(new View.OnClickListener(this) {
            public final h3b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                h3b h3bVar = this.b;
                switch (b) {
                    case 0:
                        h3bVar.M0(context2);
                        return;
                    default:
                        h3bVar.N0(context2);
                        return;
                }
            }
        });
        this.q0.addView(this.r0, rwe.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        d51 d51Var3 = new d51(this.resourceProvider, getParentActivity(), true);
        this.n0 = d51Var3;
        d51Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new gn2(2131231980, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) xd6.M0(2131744671, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) {
            public final h3b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                h3b h3bVar = this.b;
                switch (b) {
                    case 0:
                        h3bVar.presentFragment(new at0(0, h3bVar.getUserConfig().e()));
                        return;
                    default:
                        h3bVar.O0();
                        return;
                }
            }
        });
        this.q0.addView(this.n0, rwe.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout3, rwe.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        d51 d51Var4 = new d51(this.resourceProvider, getParentActivity(), false);
        this.s0 = d51Var4;
        d51Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new gn2(2131231898, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) xd6.M0(2131743858, null));
        this.s0.i(spannableStringBuilder3, false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final h3b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                h3b h3bVar = this.b;
                switch (b) {
                    case 0:
                        h3bVar.presentFragment(new at0(0, h3bVar.getUserConfig().e()));
                        return;
                    default:
                        h3bVar.O0();
                        return;
                }
            }
        });
        this.j0.addView(this.s0, rwe.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        o1();
        wb wbVar = this.v0;
        if (wbVar != null) {
            wbVar.O(false);
        }
        kt0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = kt0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (tL_starsRevenueStatus = h.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
            z2 = false;
        }
        p1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.w3;
        int i4 = lq7.B3;
        int i5 = lq7.A3;
        if (i == i5 || i == i4 || i == i3) {
            n1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            t0();
            wb wbVar = this.v0;
            if (wbVar != null) {
                wbVar.O(true);
            }
            g0();
        } else if (i == i5) {
            e1b v = e1b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                t0();
                wb wbVar2 = this.v0;
                if (wbVar2 != null) {
                    wbVar2.O(false);
                }
                g0();
            }
        } else if (i == i4) {
            wb wbVar3 = this.v0;
            if (wbVar3 != null) {
                wbVar3.O(true);
            }
        } else if (i == lq7.z3) {
            o1();
        } else if (i == lq7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            o1();
        }
    }

    @Override
    public final void g0() {
        poa poaVar;
        n1("RESTORE_BEFORE");
        super.g0();
        if (this.f0 && (poaVar = this.V) != null && this.b0 != -1) {
            poaVar.a();
        }
        this.f0 = false;
        n1("RESTORE_AFTER");
    }

    @Override
    public final void h0() {
        this.s.addView(this.V, rwe.c(-1.0f, -1));
        this.V.v(this.c, new i1b(this, (byte) 3));
        poa poaVar = this.V;
        g3b g3bVar = this.U;
        poaVar.y(g3bVar, g3bVar.b, new qja((byte) 11));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(rwe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        D0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        poa poaVar = this.V;
        if (poaVar == null || motionEvent == null || poaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final xa9 j0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new wl8(this, (byte) 25), getResourceProvider(), (byte) 4);
        this.v0 = wbVar;
        wbVar.r = false;
        return wbVar;
    }

    @Override
    public final e76 k0(Context context) {
        poa poaVar = this.V;
        poaVar.getClass();
        return new yf2((Object) poaVar, (byte) 5);
    }

    @Override
    public final zya l0() {
        return new o2b(getParentActivity(), 75, 1);
    }

    @Override
    public final View n0(Context context) {
        throw null;
    }

    public final void n1(String str) {
        boolean z;
        int top;
        if (this.V != null) {
            StringBuilder p = tn8.p("Stars event=", str, " row=");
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
            eu8 eu8Var = this.W;
            int i = 0;
            if (eu8Var != null && eu8Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            eu8 eu8Var2 = this.W;
            if (eu8Var2 == null) {
                top = 0;
            } else {
                top = eu8Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            eu8 eu8Var3 = this.W;
            if (eu8Var3 != null) {
                i = eu8Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            poa poaVar = this.V;
            if (!poaVar.a) {
                return;
            }
            poaVar.b = Math.max(poaVar.b, 30);
            poaVar.f(str, null, 0, 0, true);
        }
    }

    public final void o1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        e1b v = e1b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) G0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        d51 d51Var = this.p0;
        if (v.m().amount > 0) {
            i = 2131744799;
        } else {
            i = 2131744800;
        }
        d51Var.i(xd6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = kt0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        p1(z, true);
    }

    @Override
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.w3);
        lq7.f(this.currentAccount).b(this, lq7.z3);
        lq7.f(this.currentAccount).b(this, lq7.A3);
        lq7.f(this.currentAccount).b(this, lq7.B3);
        lq7.f(this.currentAccount).b(this, lq7.D3);
        e1b.v(this.currentAccount, false).Q(true);
        e1b.v(this.currentAccount, false).P();
        e1b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ra9 ra9Var = this.c;
        if (ra9Var != null) {
            ra9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, lq7.w3);
        lq7.f(this.currentAccount).n(this, lq7.z3);
        lq7.f(this.currentAccount).n(this, lq7.A3);
        lq7.f(this.currentAccount).n(this, lq7.B3);
        lq7.f(this.currentAccount).n(this, lq7.D3);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        D0();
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

    @Override
    public final float p0() {
        ra9 ra9Var = this.c;
        if (ra9Var == null) {
            return 0.0f;
        }
        return ra9Var.getY();
    }

    public final void p1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.u0 = z;
        i46 i46Var = this.o0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            i46Var.setVisibility(0);
            this.q0.setVisibility(0);
            ViewPropertyAnimator animate = this.o0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final h3b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    h3b h3bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                h3bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                h3bVar.q0.setVisibility(8);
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
                public final h3b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    h3b h3bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                h3bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                h3bVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        i46Var.animate().cancel();
        this.q0.animate().cancel();
        lsb lsbVar = this.q0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        lsbVar.setAlpha(f);
        i46 i46Var2 = this.o0;
        if (z) {
            f3 = 0.0f;
        }
        i46Var2.setAlpha(f3);
        lsb lsbVar2 = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        lsbVar2.setVisibility(i);
        i46 i46Var3 = this.o0;
        if (z) {
            i2 = 8;
        }
        i46Var3.setVisibility(i2);
    }

    @Override
    public final View q0() {
        return this.V;
    }

    public final void q1() {
        if (this.X == null) {
            return;
        }
        int M = hl.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        r1();
    }

    @Override
    public final void r0(boolean z) {
        fm0 fm0Var = this.a0;
        if (fm0Var != null && fm0Var.f != z) {
            fm0Var.a(z, true);
        }
    }

    public final void r1() {
        float f;
        View view = this.X;
        if (view == null) {
            return;
        }
        fm0 fm0Var = this.Y;
        float f2 = 0.0f;
        if (fm0Var == null) {
            f = 0.0f;
        } else {
            f = fm0Var.e;
        }
        fm0 fm0Var2 = this.Z;
        if (fm0Var2 != null) {
            f2 = fm0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * hl.M(44.0f)));
    }

    @Override
    public final void t0() {
        boolean z;
        n1("SAVE_BEFORE");
        super.t0();
        poa poaVar = this.V;
        if (poaVar != null && poaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        ra9 ra9Var = this.c;
        if (ra9Var != null && this.Q >= 0) {
            this.R -= ra9Var.getPaddingTop();
        }
        n1("SAVE_AFTER");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
