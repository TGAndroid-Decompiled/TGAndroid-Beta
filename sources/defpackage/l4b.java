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
public final class l4b extends c45 implements jr7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public hv4 T;
    public k4b U;
    public wpa V;
    public hv8 W;
    public View X;
    public qm0 Y;
    public qm0 Z;
    public qm0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public hv8 h0;
    public sl4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public hn l0;
    public TextView m0;
    public o51 n0;
    public g56 o0;
    public o51 p0;
    public qtb q0;
    public o51 r0;
    public o51 s0;
    public boolean t0;
    public boolean u0;
    public vb v0;
    public int b0 = -1;
    public final hoa g0 = new hoa(this, (byte) 14);

    public l4b() {
        this.N = true;
    }

    public static void B0(kob kobVar, int i, TL_stars.StarGift starGift, ysb ysbVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((hob) kobVar.g(ve6.M0(2131750253, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        ee6 ee6Var = new ee6(textView, gl.M(90.0f), 0, ysbVar);
        ee6Var.a(ctb.p1(0.21f, textView.getPaint().getColor()), ctb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(ee6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final i2b v = i2b.v(i, false);
            final long j = starGift.id;
            final km9 km9Var = new km9(textView, (byte) 12);
            final boolean[] zArr = {false};
            final jr7[] jr7VarArr = {new jr7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    i2b i2bVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = nr7.G3) && (G = (i2bVar = i2b.this).G(j)) != null) {
                        zArr2[0] = true;
                        nr7.f(i2bVar.a).n(jr7VarArr[0], i4);
                        km9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            nr7 f = nr7.f(i2);
            jr7 jr7Var = jr7VarArr[0];
            int i3 = nr7.G3;
            f.a(jr7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                nr7.f(i2).n(jr7VarArr[0], i3);
                km9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = ve6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = ve6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ve6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = ve6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = ve6.K("Gift2Availability4Value", i4, ',', ve6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void C0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new q3b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) str.concat(ve6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ve6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ve6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ve6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ve6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + gl.p0((int) Math.abs(j2), 0)));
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
            spannableStringBuilder.append((CharSequence) str.concat(ve6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ve6.M0(2131744733, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) ve6.H(',', "Stars", (int) j));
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
        return str.concat(ve6.E(Math.abs(j / 1000000000), ','));
    }

    public static String K0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return ve6.M0(2131744581, null);
        }
        if (starsTransaction.posts_search) {
            return ve6.M0(2131744585, null);
        }
        if (starsTransaction.premium_gift) {
            return ve6.M0(2131744584, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744593;
            } else {
                i5 = 2131744594;
            }
            return ve6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return ve6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return ve6.M0(2131744608, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return ve6.M0(2131744853, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return ve6.a0(null, null, 2131744810, bc.I0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return ve6.M0(2131749868, null);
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
                    return ve6.M0(i4, null);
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
                return ve6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return ve6.M0(2131744812, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return ve6.M0(2131744742, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744751;
                if (starsTransaction.sent_by != null) {
                    if (ogc.D(fg7.s1(i).X1(Long.valueOf(bh3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744750;
                    }
                    return ve6.M0(i8, null);
                }
                return ve6.M0(2131744751, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = bh3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = bgc.t0;
                if (i9 >= 0) {
                    return ogc.r(fg7.s1(i10).X1(Long.valueOf(n)));
                }
                TLRPC.Chat M0 = fg7.s1(i10).M0(Long.valueOf(-n));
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
                        return ve6.M0(i2, null);
                    }
                }
                i2 = 2131744570;
                return ve6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return ve6.M0(2131744610, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return ve6.M0(2131744611, null);
                }
                return ve6.M0(2131744572, null);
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
        zn2 zn2Var = new zn2(2131231059, 0);
        zn2Var.d = false;
        zn2Var.r = 0.0f;
        zn2Var.s = f2;
        zn2Var.H = f3;
        zn2Var.I = f;
        zn2Var.J = f;
        spannableString.setSpan(zn2Var, 0, spannableString.length() - 1, 33);
        gl.J2(spannableStringBuilder, "💎", "💎️");
        gl.J2(spannableStringBuilder, "💎", "💎 ");
        gl.J2(spannableStringBuilder, spannableString, "💎");
        gl.J2(spannableStringBuilder, "XTR", "XTR ");
        gl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder S0(CharSequence charSequence) {
        return T0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder T0(CharSequence charSequence, float f, zn2[] zn2VarArr) {
        return X0(false, charSequence, f, zn2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, boolean z) {
        return W0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder V0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return W0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder W0(boolean z, CharSequence charSequence, float f, zn2[] zn2VarArr) {
        return X0(z, charSequence, f, zn2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, zn2[] zn2VarArr, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        zn2 zn2Var;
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
        if (zn2VarArr == null || (zn2Var = zn2VarArr[0]) == null) {
            if (z) {
                i = 2131231964;
            } else {
                i = 2131232315;
            }
            zn2Var = new zn2(i, 0);
            if (zn2VarArr != null) {
                zn2VarArr[0] = zn2Var;
            }
        }
        zn2Var.r = 0.0f;
        zn2Var.s = f2;
        zn2Var.H = f3;
        if (z) {
            zn2Var.d = false;
            float f4 = f * 0.2f;
            zn2Var.I = f4;
            zn2Var.J = f4;
        } else {
            zn2Var.I = f;
            zn2Var.J = f;
        }
        spannableString.setSpan(zn2Var, 0, spannableString.length() - 1, 33);
        gl.J2(spannableStringBuilder, "⭐", "⭐️");
        gl.J2(spannableStringBuilder, "⭐", "⭐ ");
        gl.J2(spannableStringBuilder, spannableString, "⭐");
        gl.J2(spannableStringBuilder, "XTR", "XTR ");
        gl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Y0(boolean z, String str, zn2[] zn2VarArr) {
        zn2 zn2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (zn2VarArr == null || (zn2Var = zn2VarArr[0]) == null) {
            if (z) {
                i = 2131231964;
            } else {
                i = 2131232315;
            }
            zn2Var = new zn2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            zn2Var.I = f;
            zn2Var.J = f;
        }
        if (z) {
            zn2Var.d = false;
        }
        if (zn2VarArr != null) {
            zn2VarArr[0] = zn2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(zn2Var, 0, spannableString.length() - 1, 33);
        gl.J2(spannableStringBuilder, "⭐", "⭐️");
        gl.J2(spannableStringBuilder, "⭐", "⭐ ");
        gl.J2(spannableStringBuilder, spannableString, "⭐");
        gl.J2(spannableStringBuilder, "XTR", "XTR ");
        gl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(TL_stars.StarsAmount starsAmount, String str, zn2[] zn2VarArr) {
        return a1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, zn2VarArr);
    }

    public static android.text.SpannableStringBuilder a1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.zn2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4b.a1(boolean, java.lang.CharSequence, float, zn2[]):android.text.SpannableStringBuilder");
    }

    public static e3b b1(ne0 ne0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final kl3 kl3Var = new kl3(z, i2, str, imageReceiver, new boolean[1]);
        kl3Var.run();
        nr7 f = nr7.f(i2);
        if (z) {
            i = nr7.Y2;
        } else {
            i = nr7.X2;
        }
        return new e3b(f.h(ne0Var, i, new shc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                kl3 kl3Var2 = kl3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        kl3Var2.run();
                        return;
                    default:
                        kl3Var2.run();
                        return;
                }
            }
        }), nr7.f(i2).h(ne0Var, nr7.y0, new shc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                kl3 kl3Var2 = kl3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        kl3Var2.run();
                        return;
                    default:
                        kl3Var2.run();
                        return;
                }
            }
        }), (byte) 0);
    }

    public static void c1(ne0 ne0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        b1(ne0Var, imageReceiver, str, false);
    }

    public static void d1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = vd4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(jq5.b(document), of4.n(i, i, "_"), jq5.c(x, document), of4.n(i, i, "_"), sq3.d(document.thumbs, ctb.a7, 0.35f, false), 0L, null, null, 0);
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

    public static e3b f1(ne0 ne0Var, ImageReceiver imageReceiver, int i) {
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
        return b1(ne0Var, imageReceiver, str, false);
    }

    public static void g1(ne0 ne0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        b1(ne0Var, imageReceiver, str, true);
    }

    public static void h1(Context context, int i, long j, TL_stories.Boost boost, ysb ysbVar) {
        int i2;
        if (context == null) {
            return;
        }
        yx0 h = mm9.h(1, ysbVar, context, false);
        LinearLayout i3 = mm9.i(context, 1);
        i3.setPadding(0, gl.M(20.0f), 0, gl.M(4.0f));
        i3.setClipChildren(false);
        i3.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i3.addView(frameLayout, uxe.t(-1, 150, 7, 0, 0, 0, 10));
        s3b s3bVar = new s3b(context, 70, 0);
        frameLayout.addView(s3bVar, uxe.c(-1.0f, -1));
        hv4 hv4Var = new hv4(context, 1, 2);
        xu4 xu4Var = hv4Var.b;
        xu4Var.z = ctb.Wk;
        xu4Var.A = ctb.Xk;
        xu4Var.b();
        hv4Var.setStarParticlesView(s3bVar);
        frameLayout.addView(hv4Var, uxe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        hv4Var.setPaused(false);
        TextView textView = new TextView(context);
        of4.x(textView, ctb.j5, ysbVar, 1, 20.0f);
        textView.setGravity(17);
        yx0[] yx0VarArr = new yx0[1];
        textView.setText(ve6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = yo8.m(i3, textView, uxe.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(ctb.b0(gl.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(gl.M(4.0f), 0, gl.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(gl.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(ve6.H(' ', "BoostingBoostsCount", i4)));
        zn2 zn2Var = new zn2(2131231935, 2);
        zn2Var.r = 0.0f;
        zn2Var.s = gl.M(0.66f);
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        i3.addView(m, uxe.t(-2, 20, 17, 20, 4, 20, 4));
        kob kobVar = new kob(context, ysbVar);
        kobVar.o(ve6.M0(2131753612, null), i, j, new q2b(yx0VarArr, j, (byte) 6));
        kobVar.g(ve6.M0(2131753611, null), ve6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = ve6.M0(2131753600, null);
            String M02 = ve6.M0(2131753599, null);
            i2 = 1;
            gt6 gt6Var = new gt6(yx0VarArr, j, boost, (byte) 28);
            yx0VarArr = yx0VarArr;
            kobVar.j(M0, M02, gt6Var);
        } else {
            i2 = 1;
        }
        String M03 = ve6.M0(2131753647, null);
        String format = ve6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = ve6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        kobVar.g(M03, ve6.a0(null, null, 2131742333, objArr), null, null);
        String M04 = ve6.M0(2131753592, null);
        String format3 = ve6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = ve6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        kobVar.g(M04, ve6.a0(null, null, 2131742333, objArr2), null, null);
        i3.addView(kobVar, uxe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        t96 t96Var = new t96(context, ysbVar);
        aub.X(t96Var, ctb.z6, ysbVar);
        aub.G(t96Var, ctb.Xc, ysbVar);
        t96Var.setTextSize(i2, 14.0f);
        t96Var.setText(gl.O2(ve6.M0(2131744575, null), -1, 0, new lg1(context, (byte) 17), null));
        t96Var.setGravity(17);
        i3.addView(t96Var, uxe.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        o51 o51Var = new o51(ysbVar, context, true);
        o51Var.i(ve6.M0(2131747550, null), false, true);
        o51Var.setOnClickListener(new g5(yx0VarArr, (byte) 5));
        i3.addView(o51Var, uxe.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.N = i3;
        yx0VarArr[0] = h;
        h.R0 = false;
        h.G();
        e S = LaunchActivity.S();
        if (!gl.P1() && !gl.t1(S)) {
            yx0VarArr[0].U(S);
        }
        hv4Var.setPaused(false);
        yx0VarArr[0].show();
        yx0VarArr[0].n(new hoa(hv4Var, (byte) 15));
    }

    public static c9a i1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, lhc lhcVar, ysb ysbVar) {
        nj resellAmount;
        oj ojVar = oj.a;
        if (tL_starGiftUnique == null) {
            resellAmount = nj.h(fg7.s1(i).l4.o.f(), ojVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(oj.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(ojVar);
        }
        c9a c9aVar = new c9a(context, ysbVar, i, resellAmount, new yv9(lhcVar, r8, (byte) 13));
        c9a[] c9aVarArr = {c9aVar};
        c9aVar.show();
        return c9aVarArr[0];
    }

    public static void j1(Context context, long j, boolean z, final lhc lhcVar, ysb ysbVar) {
        int i;
        int i2;
        CharSequence l;
        yx0[] yx0VarArr;
        long j2;
        boolean z2 = false;
        yx0 h = mm9.h(1, ysbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        o51 o51Var = null;
        textView.setText(ve6.M0(2131747451, null));
        textView.setTextSize(1, 20.0f);
        int i3 = ctb.G6;
        aub.X(textView, i3, ysbVar);
        linearLayout.addView(textView, uxe.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        ry7 ry7Var = new ry7(context, ysbVar);
        ry7Var.setForceForceUseCenter(true);
        ry7Var.setText(ve6.M0(2131747452, null));
        ry7Var.setLeftPadding(gl.M(36.0f));
        aub.X(editTextBoldCursor, i3, ysbVar);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = gl.M(16.0f);
        editTextBoldCursor.setPadding(gl.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        aub.C(editTextBoldCursor, ctb.lg, ysbVar);
        aub.l(editTextBoldCursor, 36, ctb.mg, ysbVar);
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new du0(ry7Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232778);
        linearLayout2.addView(imageView, uxe.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, uxe.p(-1, -2, 1.0f, 119));
        ry7Var.e(editTextBoldCursor);
        ry7Var.addView(linearLayout2, uxe.e(-1, -2, 48));
        linearLayout.addView(ry7Var, uxe.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        aub.X(textView2, ctb.A6, null);
        ry7Var.addView(textView2, uxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        t96 t96Var = new t96(context, null);
        t96Var.setText(gl.E2(gl.O2(ve6.M0(2131747454, null), -1, 0, new lg1(context, (byte) 18), null), true));
        t96Var.setTextSize(1, 12.0f);
        aub.X(t96Var, ctb.z6, ysbVar);
        aub.G(t96Var, ctb.Xc, ysbVar);
        linearLayout.addView(t96Var, uxe.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final o51 i4 = nsb.i(24, ysbVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747450;
        } else {
            i2 = 2131747456;
        }
        i4.i(ve6.M0(i2, null), false, true);
        linearLayout.addView(i4, uxe.o(-1, 48));
        if (i5 > 0 && z) {
            o51 i6 = nsb.i(24, ysbVar, context, false);
            i6.i(ve6.M0(2131747455, null), false, false);
            linearLayout.addView(i6, uxe.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            o51Var = i6;
        }
        h.N = linearLayout;
        final yx0[] yx0VarArr2 = {h};
        if (i5 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new r3b(editTextBoldCursor, ry7Var, j, z, i4, textView2));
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
                lhcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new z2b(editTextBoldCursor2, yx0VarArr2, (byte) 1));
                return true;
            }
        });
        x2b x2bVar = new x2b(zArr, lhcVar, editTextBoldCursor, i4, yx0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i4.setOnClickListener(x2bVar);
        if (o51Var != null) {
            o51 o51Var2 = o51Var;
            x2b x2bVar2 = new x2b(zArr, lhcVar, o51Var2, editTextBoldCursor2, yx0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            yx0VarArr = yx0VarArr2;
            o51Var2.setOnClickListener(x2bVar2);
        } else {
            yx0VarArr = yx0VarArr2;
        }
        yx0VarArr[0].G();
        yx0VarArr[0].setOnDismissListener(new eg4(editTextBoldCursor2, (byte) 3));
        yx0VarArr[0].show();
        e Q = LaunchActivity.Q();
        if (Q instanceof ov1) {
            z2 = ((ov1) Q).da();
        }
        z2b z2bVar = new z2b(yx0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        gl.e3(z2bVar, j2);
    }

    public static defpackage.yx0 k1(final android.content.Context r61, final boolean r62, final long r63, final int r65, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r66, final defpackage.ysb r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4b.k1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, ysb):yx0");
    }

    public static void l1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, ysb ysbVar) {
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
        k1(activity, false, 0L, i, starsTransaction, ysbVar);
    }

    public static void m1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, ysb ysbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = fg7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        k1(context, false, 0L, i, starsTransaction, ysbVar);
    }

    public static CharSequence s1(CharSequence charSequence, boolean z) {
        zn2[] zn2VarArr;
        vic c;
        if (z && (charSequence instanceof Spanned)) {
            for (zn2 zn2Var : (zn2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), zn2.class)) {
                Drawable drawable = zn2Var.c;
                if (drawable != null && !(drawable instanceof vic) && (c = vic.c(a.b.getResources(), 2131231965, null)) != null) {
                    c.setBounds(zn2Var.c.getBounds());
                    zn2Var.c = c;
                    zn2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void D0() {
        q1();
        tb9 tb9Var = this.c;
        if (tb9Var != null && this.V != null && tb9Var.getLayoutParams() != null) {
            int y = m00.y(48.0f, this.c0, -gl.M(8.0f));
            int y2 = m00.y(48.0f, this.d0, -gl.M(8.0f));
            gl.w3(this.c, 0, y, 0, y2);
            tb9 tb9Var2 = this.c;
            int i = -y;
            tb9Var2.setPadding(tb9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void E0(ArrayList arrayList, oec oecVar) {
        boolean z;
        tb9 tb9Var;
        int i;
        n1("FILL_BEFORE");
        wpa wpaVar = this.V;
        if (wpaVar != null && wpaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        i2b v = i2b.v(this.currentAccount, false);
        fdc fdcVar = new fdc(-2);
        fdcVar.c = (sb) super.n0(getParentActivity());
        arrayList.add(fdcVar);
        arrayList.add(fdc.k(this.j0));
        o51 o51Var = this.s0;
        if (o51Var != null) {
            if (getMessagesController().l4.F2.f) {
                i = 0;
            } else {
                i = 8;
            }
            o51Var.setVisibility(i);
        }
        arrayList.add(fdc.D(null));
        if (getMessagesController().l4.L2.f) {
            arrayList.add(xb.i(-4, getThemedColor(ctb.lk), ha2.a0(ve6.M0(2131743413, null)), ve6.M0(2131743414, null)));
            arrayList.add(fdc.D(null));
        }
        if (v.e && !v.v.isEmpty()) {
            pp1.o(2131744852, null, arrayList);
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = d4b.b;
                fdc L = fdc.L(d4b.class);
                L.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(L);
            }
            if (v.x) {
                arrayList.add(fdc.q(arrayList.size(), 33));
            } else if (!v.y) {
                fdc c = fdc.c(-3, 2131230874, ve6.M0(2131744851, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(fdc.D(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(fdc.n(this.W, -2));
            if (z && (tb9Var = this.c) != null) {
                tb9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(fdc.m(this.h0));
        }
        n1("FILL_AFTER");
    }

    public final void L0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4b.L0(int):void");
    }

    public final void M0(Context context) {
        if (fg7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new c4b(context, this.resourceProvider).show();
        }
    }

    public final void N0(Context context) {
        new c4b(context, this.resourceProvider).show();
    }

    public final void O0() {
        i2b.v(this.currentAccount, false).r();
        qz4.a1(true, ak0.a(this.currentAccount).b());
    }

    public final void P0(fdc fdcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                p31.b0(this).I(2131624223, ve6.M0(2131744808, null), gl.T2(ve6.G((int) fdcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                i2b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                p31.b0(this).Q(2131624012, 36, ve6.a0(null, null, 2131743525, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i;
        this.H = false;
        this.F = gl.M(238.0f);
        wpa wpaVar = new wpa(context);
        this.V = wpaVar;
        boolean z2 = true;
        wpaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            xn5 xn5Var = this.parentLayout;
            if (xn5Var != null && ((ActionBarLayout) xn5Var).T0) {
                i = 0;
            } else {
                i = gl.m;
            }
            this.c0 = i;
            this.d0 = gl.n;
        }
        this.V.setGeometry(new ic9(this, (byte) 14));
        this.V.A(-m00.y(48.0f, this.c0, -gl.M(8.0f)), -m00.y(48.0f, this.d0, -gl.M(8.0f)));
        wpa wpaVar2 = this.V;
        wpaVar2.getClass();
        this.W = new hv8((byte) 8, context, wpaVar2);
        this.U = new k4b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new hv8((byte) 10, context, this);
        super.createView(context);
        b45 b45Var = this.s;
        getBaseSimpleGlass().j(b45Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new og0(this, new i3b(b45Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.U.d;
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        wpa wpaVar3 = this.V;
        wpaVar3.addView(this.X, wpaVar3.indexOfChild(frameLayout), uxe.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        m2b m2bVar = new m2b(this, (byte) 0);
        q53 q53Var = q53.h;
        qm0 qm0Var = new qm0(0, m2bVar, q53Var, 380L, false);
        this.Y = qm0Var;
        this.Z = new qm0(1, new m2b(this, (byte) 1), q53Var, 380L, false);
        this.a0 = new qm0(2, new m2b(this, (byte) 2), q53Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.N()) {
            z = false;
        } else {
            z = true;
        }
        qm0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new vt7(this, (byte) 28));
        q1();
        ul0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(hzd.l(this.resourceProvider));
        c.r(gl.M(9.66f));
        c.s(gl.M(18.0f));
        frameLayout.setBackground(c);
        xn5 xn5Var2 = this.parentLayout;
        if (xn5Var2 != null && ((ActionBarLayout) xn5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        frameLayout2.setClickable(true);
        hv4 hv4Var = new hv4(context, 1, 2);
        this.T = hv4Var;
        xu4 xu4Var = hv4Var.b;
        xu4Var.z = ctb.Wk;
        xu4Var.A = ctb.Xk;
        xu4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, uxe.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        i0(ve6.M0(2131743860, null), gl.E2(gl.O2(ve6.M0(2131743857, null), -1, 0, new lg1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53Var);
        fd3Var.n(350L);
        this.c.setItemAnimator(fd3Var);
        this.c.setOnItemClickListener(new k89(this, (byte) 11));
        sl4 sl4Var = new sl4(getParentActivity());
        this.i0 = sl4Var;
        this.s.addView(sl4Var, uxe.c(-1.0f, -1));
        i2b v = i2b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, gl.M(24.0f), 0, gl.M(10.0f));
        hn hnVar = new hn(getParentActivity(), false, true, false);
        this.l0 = hnVar;
        hnVar.setTypeface(gl.o());
        this.l0.setTextSize(gl.M(32.0f));
        this.l0.setGravity(17);
        aub.U(this.l0, ctb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        rq5 rq5Var = new rq5(42.0f, this.currentAccount, this.l0);
        r69 r69Var = new r69(2131624214, gl.M(42.0f), gl.M(42.0f));
        ImageReceiver imageReceiver = rq5Var.b;
        imageReceiver.g0(r69Var);
        imageReceiver.M(2);
        rq5Var.f = false;
        rq5Var.h = -gl.M(3.0f);
        this.k0.setSpan(rq5Var, 0, 1, 33);
        this.j0.addView(this.l0, uxe.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(ve6.M0(2131742340, null));
        aub.X(this.m0, ctb.z6, this.resourceProvider);
        this.j0.addView(this.m0, uxe.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        g56 g56Var = new g56((byte) 27, getParentActivity(), this);
        this.o0 = g56Var;
        frameLayout3.addView(g56Var);
        o51 o51Var = new o51(this.resourceProvider, getParentActivity(), true);
        this.p0 = o51Var;
        o51Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) {
            public final l4b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                l4b l4bVar = this.b;
                switch (b) {
                    case 0:
                        l4bVar.M0(context2);
                        return;
                    default:
                        l4bVar.N0(context2);
                        return;
                }
            }
        });
        this.o0.addView(this.p0, uxe.e(-1, 48, 119));
        qtb qtbVar = new qtb((byte) 19, getParentActivity(), this);
        this.q0 = qtbVar;
        frameLayout3.addView(qtbVar);
        o51 o51Var2 = new o51(this.resourceProvider, getParentActivity(), true);
        this.r0 = o51Var2;
        o51Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new zn2(2131231984, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ve6.M0(2131744614, null));
        this.r0.i(spannableStringBuilder, false, true);
        this.r0.setOnClickListener(new View.OnClickListener(this) {
            public final l4b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                l4b l4bVar = this.b;
                switch (b) {
                    case 0:
                        l4bVar.M0(context2);
                        return;
                    default:
                        l4bVar.N0(context2);
                        return;
                }
            }
        });
        this.q0.addView(this.r0, uxe.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        o51 o51Var3 = new o51(this.resourceProvider, getParentActivity(), true);
        this.n0 = o51Var3;
        o51Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new zn2(2131231980, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) ve6.M0(2131744671, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) {
            public final l4b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                l4b l4bVar = this.b;
                switch (b) {
                    case 0:
                        l4bVar.presentFragment(new mt0(0, l4bVar.getUserConfig().e()));
                        return;
                    default:
                        l4bVar.O0();
                        return;
                }
            }
        });
        this.q0.addView(this.n0, uxe.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout3, uxe.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        o51 o51Var4 = new o51(this.resourceProvider, getParentActivity(), false);
        this.s0 = o51Var4;
        o51Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new zn2(2131231898, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) ve6.M0(2131743858, null));
        this.s0.i(spannableStringBuilder3, false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final l4b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                l4b l4bVar = this.b;
                switch (b) {
                    case 0:
                        l4bVar.presentFragment(new mt0(0, l4bVar.getUserConfig().e()));
                        return;
                    default:
                        l4bVar.O0();
                        return;
                }
            }
        });
        this.j0.addView(this.s0, uxe.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        o1();
        vb vbVar = this.v0;
        if (vbVar != null) {
            vbVar.O(false);
        }
        wt0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = wt0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (tL_starsRevenueStatus = h.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
            z2 = false;
        }
        p1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.w3;
        int i4 = nr7.B3;
        int i5 = nr7.A3;
        if (i == i5 || i == i4 || i == i3) {
            n1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            t0();
            vb vbVar = this.v0;
            if (vbVar != null) {
                vbVar.O(true);
            }
            g0();
        } else if (i == i5) {
            i2b v = i2b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                t0();
                vb vbVar2 = this.v0;
                if (vbVar2 != null) {
                    vbVar2.O(false);
                }
                g0();
            }
        } else if (i == i4) {
            vb vbVar3 = this.v0;
            if (vbVar3 != null) {
                vbVar3.O(true);
            }
        } else if (i == nr7.z3) {
            o1();
        } else if (i == nr7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            o1();
        }
    }

    @Override
    public final void g0() {
        wpa wpaVar;
        n1("RESTORE_BEFORE");
        super.g0();
        if (this.f0 && (wpaVar = this.V) != null && this.b0 != -1) {
            wpaVar.a();
        }
        this.f0 = false;
        n1("RESTORE_AFTER");
    }

    @Override
    public final void h0() {
        this.s.addView(this.V, uxe.c(-1.0f, -1));
        this.V.v(this.c, new m2b(this, (byte) 3));
        wpa wpaVar = this.V;
        k4b k4bVar = this.U;
        wpaVar.y(k4bVar, k4bVar.b, new vka((byte) 11));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(uxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        D0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        wpa wpaVar = this.V;
        if (wpaVar == null || motionEvent == null || wpaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final bc9 j0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new bn8(this, (byte) 25), getResourceProvider(), (byte) 4);
        this.v0 = vbVar;
        vbVar.r = false;
        return vbVar;
    }

    @Override
    public final b86 k0(Context context) {
        wpa wpaVar = this.V;
        wpaVar.getClass();
        return new rg2((Object) wpaVar, (byte) 5);
    }

    @Override
    public final d0b l0() {
        return new s3b(getParentActivity(), 75, 1);
    }

    @Override
    public final View n0(Context context) {
        throw null;
    }

    public final void n1(String str) {
        boolean z;
        int top;
        if (this.V != null) {
            StringBuilder p = yo8.p("Stars event=", str, " row=");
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
            hv8 hv8Var = this.W;
            int i = 0;
            if (hv8Var != null && hv8Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            hv8 hv8Var2 = this.W;
            if (hv8Var2 == null) {
                top = 0;
            } else {
                top = hv8Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            hv8 hv8Var3 = this.W;
            if (hv8Var3 != null) {
                i = hv8Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            wpa wpaVar = this.V;
            if (!wpaVar.a) {
                return;
            }
            wpaVar.b = Math.max(wpaVar.b, 30);
            wpaVar.f(str, null, 0, 0, true);
        }
    }

    public final void o1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        i2b v = i2b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) G0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        o51 o51Var = this.p0;
        if (v.m().amount > 0) {
            i = 2131744799;
        } else {
            i = 2131744800;
        }
        o51Var.i(ve6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = wt0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        p1(z, true);
    }

    @Override
    public final boolean onFragmentCreate() {
        nr7.f(this.currentAccount).b(this, nr7.w3);
        nr7.f(this.currentAccount).b(this, nr7.z3);
        nr7.f(this.currentAccount).b(this, nr7.A3);
        nr7.f(this.currentAccount).b(this, nr7.B3);
        nr7.f(this.currentAccount).b(this, nr7.D3);
        i2b.v(this.currentAccount, false).Q(true);
        i2b.v(this.currentAccount, false).P();
        i2b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        tb9 tb9Var = this.c;
        if (tb9Var != null) {
            tb9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        nr7.f(this.currentAccount).n(this, nr7.w3);
        nr7.f(this.currentAccount).n(this, nr7.z3);
        nr7.f(this.currentAccount).n(this, nr7.A3);
        nr7.f(this.currentAccount).n(this, nr7.B3);
        nr7.f(this.currentAccount).n(this, nr7.D3);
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
        hv4 hv4Var = this.T;
        if (hv4Var != null) {
            hv4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        hv4 hv4Var = this.T;
        if (hv4Var != null) {
            hv4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    @Override
    public final float p0() {
        tb9 tb9Var = this.c;
        if (tb9Var == null) {
            return 0.0f;
        }
        return tb9Var.getY();
    }

    public final void p1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.u0 = z;
        g56 g56Var = this.o0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            g56Var.setVisibility(0);
            this.q0.setVisibility(0);
            ViewPropertyAnimator animate = this.o0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final l4b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    l4b l4bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                l4bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                l4bVar.q0.setVisibility(8);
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
                public final l4b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    l4b l4bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                l4bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                l4bVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        g56Var.animate().cancel();
        this.q0.animate().cancel();
        qtb qtbVar = this.q0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        qtbVar.setAlpha(f);
        g56 g56Var2 = this.o0;
        if (z) {
            f3 = 0.0f;
        }
        g56Var2.setAlpha(f3);
        qtb qtbVar2 = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        qtbVar2.setVisibility(i);
        g56 g56Var3 = this.o0;
        if (z) {
            i2 = 8;
        }
        g56Var3.setVisibility(i2);
    }

    @Override
    public final View q0() {
        return this.V;
    }

    public final void q1() {
        if (this.X == null) {
            return;
        }
        int M = gl.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        r1();
    }

    @Override
    public final void r0(boolean z) {
        qm0 qm0Var = this.a0;
        if (qm0Var != null && qm0Var.f != z) {
            qm0Var.a(z, true);
        }
    }

    public final void r1() {
        float f;
        View view = this.X;
        if (view == null) {
            return;
        }
        qm0 qm0Var = this.Y;
        float f2 = 0.0f;
        if (qm0Var == null) {
            f = 0.0f;
        } else {
            f = qm0Var.e;
        }
        qm0 qm0Var2 = this.Z;
        if (qm0Var2 != null) {
            f2 = qm0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * gl.M(44.0f)));
    }

    @Override
    public final void t0() {
        boolean z;
        n1("SAVE_BEFORE");
        super.t0();
        wpa wpaVar = this.V;
        if (wpaVar != null && wpaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        tb9 tb9Var = this.c;
        if (tb9Var != null && this.Q >= 0) {
            this.R -= tb9Var.getPaddingTop();
        }
        n1("SAVE_AFTER");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
