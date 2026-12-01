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
public final class i4b extends b45 implements gr7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public gv4 T;
    public h4b U;
    public tpa V;
    public ev8 W;
    public View X;
    public qm0 Y;
    public qm0 Z;
    public qm0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public ev8 h0;
    public rl4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public hn l0;
    public TextView m0;
    public o51 n0;
    public f56 o0;
    public o51 p0;
    public ntb q0;
    public o51 r0;
    public o51 s0;
    public boolean t0;
    public boolean u0;
    public vb v0;
    public int b0 = -1;
    public final lna g0 = new lna(this, (byte) 16);

    public i4b() {
        this.N = true;
    }

    public static void B0(hob hobVar, int i, TL_stars.StarGift starGift, vsb vsbVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((eob) hobVar.g(ue6.M0(2131750253, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        de6 de6Var = new de6(textView, gl.M(90.0f), 0, vsbVar);
        de6Var.a(zsb.p1(0.21f, textView.getPaint().getColor()), zsb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(de6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final f2b v = f2b.v(i, false);
            final long j = starGift.id;
            final hm9 hm9Var = new hm9(textView, (byte) 12);
            final boolean[] zArr = {false};
            final gr7[] gr7VarArr = {new gr7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    f2b f2bVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = kr7.G3) && (G = (f2bVar = f2b.this).G(j)) != null) {
                        zArr2[0] = true;
                        kr7.f(f2bVar.a).n(gr7VarArr[0], i4);
                        hm9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            kr7 f = kr7.f(i2);
            gr7 gr7Var = gr7VarArr[0];
            int i3 = kr7.G3;
            f.a(gr7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                kr7.f(i2).n(gr7VarArr[0], i3);
                hm9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = ue6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = ue6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ue6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = ue6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = ue6.K("Gift2Availability4Value", i4, ',', ue6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void C0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new n3b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) str.concat(ue6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ue6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ue6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ue6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(ue6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) str.concat(ue6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ue6.M0(2131744733, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) ue6.H(',', "Stars", (int) j));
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
        return str.concat(ue6.E(Math.abs(j / 1000000000), ','));
    }

    public static String K0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return ue6.M0(2131744581, null);
        }
        if (starsTransaction.posts_search) {
            return ue6.M0(2131744585, null);
        }
        if (starsTransaction.premium_gift) {
            return ue6.M0(2131744584, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744593;
            } else {
                i5 = 2131744594;
            }
            return ue6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return ue6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return ue6.M0(2131744608, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return ue6.M0(2131744853, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return ue6.a0(null, null, 2131744810, bc.I0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return ue6.M0(2131749868, null);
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
                    return ue6.M0(i4, null);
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
                return ue6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return ue6.M0(2131744812, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return ue6.M0(2131744742, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744751;
                if (starsTransaction.sent_by != null) {
                    if (lgc.D(fg7.s1(i).X1(Long.valueOf(bh3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744750;
                    }
                    return ue6.M0(i8, null);
                }
                return ue6.M0(2131744751, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = bh3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = yfc.t0;
                if (i9 >= 0) {
                    return lgc.r(fg7.s1(i10).X1(Long.valueOf(n)));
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
                        return ue6.M0(i2, null);
                    }
                }
                i2 = 2131744570;
                return ue6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return ue6.M0(2131744610, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return ue6.M0(2131744611, null);
                }
                return ue6.M0(2131744572, null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i4b.a1(boolean, java.lang.CharSequence, float, zn2[]):android.text.SpannableStringBuilder");
    }

    public static b3b b1(ne0 ne0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final kl3 kl3Var = new kl3(z, i2, str, imageReceiver, new boolean[1]);
        kl3Var.run();
        kr7 f = kr7.f(i2);
        if (z) {
            i = kr7.Y2;
        } else {
            i = kr7.X2;
        }
        return new b3b(f.h(ne0Var, i, new phc() {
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
        }), kr7.f(i2).h(ne0Var, kr7.y0, new phc() {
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
        TLRPC.PhotoSize x = ud4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(iq5.b(document), nf4.n(i, i, "_"), iq5.c(x, document), nf4.n(i, i, "_"), rq3.d(document.thumbs, zsb.a7, 0.35f, false), 0L, null, null, 0);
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

    public static b3b f1(ne0 ne0Var, ImageReceiver imageReceiver, int i) {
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

    public static void h1(Context context, int i, long j, TL_stories.Boost boost, vsb vsbVar) {
        int i2;
        if (context == null) {
            return;
        }
        yx0 h = jm9.h(1, vsbVar, context, false);
        LinearLayout i3 = jm9.i(context, 1);
        i3.setPadding(0, gl.M(20.0f), 0, gl.M(4.0f));
        i3.setClipChildren(false);
        i3.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i3.addView(frameLayout, rxe.t(-1, 150, 7, 0, 0, 0, 10));
        p3b p3bVar = new p3b(context, 70, 0);
        frameLayout.addView(p3bVar, rxe.c(-1.0f, -1));
        gv4 gv4Var = new gv4(context, 1, 2);
        wu4 wu4Var = gv4Var.b;
        wu4Var.z = zsb.Wk;
        wu4Var.A = zsb.Xk;
        wu4Var.b();
        gv4Var.setStarParticlesView(p3bVar);
        frameLayout.addView(gv4Var, rxe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        gv4Var.setPaused(false);
        TextView textView = new TextView(context);
        nf4.x(textView, zsb.j5, vsbVar, 1, 20.0f);
        textView.setGravity(17);
        yx0[] yx0VarArr = new yx0[1];
        textView.setText(ue6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = vo8.m(i3, textView, rxe.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(zsb.b0(gl.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(gl.M(4.0f), 0, gl.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(gl.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(ue6.H(' ', "BoostingBoostsCount", i4)));
        zn2 zn2Var = new zn2(2131231935, 2);
        zn2Var.r = 0.0f;
        zn2Var.s = gl.M(0.66f);
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        i3.addView(m, rxe.t(-2, 20, 17, 20, 4, 20, 4));
        hob hobVar = new hob(context, vsbVar);
        hobVar.o(ue6.M0(2131753612, null), i, j, new n2b(yx0VarArr, j, (byte) 6));
        hobVar.g(ue6.M0(2131753611, null), ue6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = ue6.M0(2131753600, null);
            String M02 = ue6.M0(2131753599, null);
            i2 = 1;
            ft6 ft6Var = new ft6(yx0VarArr, j, boost, (byte) 28);
            yx0VarArr = yx0VarArr;
            hobVar.j(M0, M02, ft6Var);
        } else {
            i2 = 1;
        }
        String M03 = ue6.M0(2131753647, null);
        String format = ue6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = ue6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        hobVar.g(M03, ue6.a0(null, null, 2131742333, objArr), null, null);
        String M04 = ue6.M0(2131753592, null);
        String format3 = ue6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = ue6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        hobVar.g(M04, ue6.a0(null, null, 2131742333, objArr2), null, null);
        i3.addView(hobVar, rxe.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        t96 t96Var = new t96(context, vsbVar);
        xtb.X(t96Var, zsb.z6, vsbVar);
        xtb.G(t96Var, zsb.Xc, vsbVar);
        t96Var.setTextSize(i2, 14.0f);
        t96Var.setText(gl.O2(ue6.M0(2131744575, null), -1, 0, new lg1(context, (byte) 17), null));
        t96Var.setGravity(17);
        i3.addView(t96Var, rxe.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        o51 o51Var = new o51(vsbVar, context, true);
        o51Var.i(ue6.M0(2131747550, null), false, true);
        o51Var.setOnClickListener(new g5(yx0VarArr, (byte) 5));
        i3.addView(o51Var, rxe.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.N = i3;
        yx0VarArr[0] = h;
        h.R0 = false;
        h.G();
        e S = LaunchActivity.S();
        if (!gl.P1() && !gl.t1(S)) {
            yx0VarArr[0].U(S);
        }
        gv4Var.setPaused(false);
        yx0VarArr[0].show();
        yx0VarArr[0].n(new lna(gv4Var, (byte) 17));
    }

    public static z8a i1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, ihc ihcVar, vsb vsbVar) {
        nj resellAmount;
        oj ojVar = oj.a;
        if (tL_starGiftUnique == null) {
            resellAmount = nj.h(fg7.s1(i).l4.o.f(), ojVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(oj.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(ojVar);
        }
        z8a z8aVar = new z8a(context, vsbVar, i, resellAmount, new vv9(ihcVar, r8, (byte) 13));
        z8a[] z8aVarArr = {z8aVar};
        z8aVar.show();
        return z8aVarArr[0];
    }

    public static void j1(Context context, long j, boolean z, final ihc ihcVar, vsb vsbVar) {
        int i;
        int i2;
        CharSequence l;
        yx0[] yx0VarArr;
        long j2;
        boolean z2 = false;
        yx0 h = jm9.h(1, vsbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        o51 o51Var = null;
        textView.setText(ue6.M0(2131747451, null));
        textView.setTextSize(1, 20.0f);
        int i3 = zsb.G6;
        xtb.X(textView, i3, vsbVar);
        linearLayout.addView(textView, rxe.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        oy7 oy7Var = new oy7(context, vsbVar);
        oy7Var.setForceForceUseCenter(true);
        oy7Var.setText(ue6.M0(2131747452, null));
        oy7Var.setLeftPadding(gl.M(36.0f));
        xtb.X(editTextBoldCursor, i3, vsbVar);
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
        xtb.C(editTextBoldCursor, zsb.lg, vsbVar);
        xtb.l(editTextBoldCursor, 36, zsb.mg, vsbVar);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new du0(oy7Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232778);
        linearLayout2.addView(imageView, rxe.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, rxe.p(-1, -2, 1.0f, 119));
        oy7Var.e(editTextBoldCursor);
        oy7Var.addView(linearLayout2, rxe.e(-1, -2, 48));
        linearLayout.addView(oy7Var, rxe.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        xtb.X(textView2, zsb.A6, null);
        oy7Var.addView(textView2, rxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        t96 t96Var = new t96(context, null);
        t96Var.setText(gl.E2(gl.O2(ue6.M0(2131747454, null), -1, 0, new lg1(context, (byte) 18), null), true));
        t96Var.setTextSize(1, 12.0f);
        xtb.X(t96Var, zsb.z6, vsbVar);
        xtb.G(t96Var, zsb.Xc, vsbVar);
        linearLayout.addView(t96Var, rxe.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final o51 i4 = ksb.i(24, vsbVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747450;
        } else {
            i2 = 2131747456;
        }
        i4.i(ue6.M0(i2, null), false, true);
        linearLayout.addView(i4, rxe.o(-1, 48));
        if (i5 > 0 && z) {
            o51 i6 = ksb.i(24, vsbVar, context, false);
            i6.i(ue6.M0(2131747455, null), false, false);
            linearLayout.addView(i6, rxe.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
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
        editTextBoldCursor.addTextChangedListener(new o3b(editTextBoldCursor, oy7Var, j, z, i4, textView2));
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
                ihcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new w2b(editTextBoldCursor2, yx0VarArr2, (byte) 1));
                return true;
            }
        });
        u2b u2bVar = new u2b(zArr, ihcVar, editTextBoldCursor, i4, yx0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i4.setOnClickListener(u2bVar);
        if (o51Var != null) {
            o51 o51Var2 = o51Var;
            u2b u2bVar2 = new u2b(zArr, ihcVar, o51Var2, editTextBoldCursor2, yx0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            yx0VarArr = yx0VarArr2;
            o51Var2.setOnClickListener(u2bVar2);
        } else {
            yx0VarArr = yx0VarArr2;
        }
        yx0VarArr[0].G();
        yx0VarArr[0].setOnDismissListener(new dg4(editTextBoldCursor2, (byte) 3));
        yx0VarArr[0].show();
        e Q = LaunchActivity.Q();
        if (Q instanceof ov1) {
            z2 = ((ov1) Q).da();
        }
        w2b w2bVar = new w2b(yx0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        gl.e3(w2bVar, j2);
    }

    public static defpackage.yx0 k1(final android.content.Context r61, final boolean r62, final long r63, final int r65, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r66, final defpackage.vsb r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i4b.k1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, vsb):yx0");
    }

    public static void l1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, vsb vsbVar) {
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
        k1(activity, false, 0L, i, starsTransaction, vsbVar);
    }

    public static void m1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, vsb vsbVar) {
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
        k1(context, false, 0L, i, starsTransaction, vsbVar);
    }

    public static CharSequence s1(CharSequence charSequence, boolean z) {
        zn2[] zn2VarArr;
        sic c;
        if (z && (charSequence instanceof Spanned)) {
            for (zn2 zn2Var : (zn2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), zn2.class)) {
                Drawable drawable = zn2Var.c;
                if (drawable != null && !(drawable instanceof sic) && (c = sic.c(a.b.getResources(), 2131231965, null)) != null) {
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
        qb9 qb9Var = this.c;
        if (qb9Var != null && this.V != null && qb9Var.getLayoutParams() != null) {
            int y = m00.y(48.0f, this.c0, -gl.M(8.0f));
            int y2 = m00.y(48.0f, this.d0, -gl.M(8.0f));
            gl.w3(this.c, 0, y, 0, y2);
            qb9 qb9Var2 = this.c;
            int i = -y;
            qb9Var2.setPadding(qb9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void E0(ArrayList arrayList, lec lecVar) {
        boolean z;
        qb9 qb9Var;
        int i;
        n1("FILL_BEFORE");
        tpa tpaVar = this.V;
        if (tpaVar != null && tpaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        f2b v = f2b.v(this.currentAccount, false);
        cdc cdcVar = new cdc(-2);
        cdcVar.c = (sb) super.n0(getParentActivity());
        arrayList.add(cdcVar);
        arrayList.add(cdc.k(this.j0));
        o51 o51Var = this.s0;
        if (o51Var != null) {
            if (getMessagesController().l4.F2.f) {
                i = 0;
            } else {
                i = 8;
            }
            o51Var.setVisibility(i);
        }
        arrayList.add(cdc.C(null));
        if (getMessagesController().l4.L2.f) {
            arrayList.add(xb.i(-4, getThemedColor(zsb.lk), ha2.a0(ue6.M0(2131743413, null)), ue6.M0(2131743414, null)));
            arrayList.add(cdc.C(null));
        }
        if (v.e && !v.v.isEmpty()) {
            pp1.o(2131744852, null, arrayList);
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = a4b.b;
                cdc K = cdc.K(a4b.class);
                K.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(K);
            }
            if (v.x) {
                arrayList.add(cdc.q(arrayList.size(), 33));
            } else if (!v.y) {
                cdc c = cdc.c(-3, 2131230874, ue6.M0(2131744851, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(cdc.C(null));
        }
        boolean K2 = v.K(0);
        this.t0 = K2;
        if (K2) {
            this.b0 = arrayList.size();
            arrayList.add(cdc.n(this.W, -2));
            if (z && (qb9Var = this.c) != null) {
                qb9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(cdc.m(this.h0));
        }
        n1("FILL_AFTER");
    }

    public final void L0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i4b.L0(int):void");
    }

    public final void M0(Context context) {
        if (fg7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new z3b(context, this.resourceProvider).show();
        }
    }

    public final void N0(Context context) {
        new z3b(context, this.resourceProvider).show();
    }

    public final void O0() {
        f2b.v(this.currentAccount, false).r();
        pz4.a1(true, ak0.a(this.currentAccount).b());
    }

    public final void P0(cdc cdcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                p31.b0(this).I(2131624223, ue6.M0(2131744808, null), gl.T2(ue6.G((int) cdcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                f2b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                p31.b0(this).Q(2131624012, 36, ue6.a0(null, null, 2131743525, str)).j();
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
        tpa tpaVar = new tpa(context);
        this.V = tpaVar;
        boolean z2 = true;
        tpaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            wn5 wn5Var = this.parentLayout;
            if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
                i = 0;
            } else {
                i = gl.m;
            }
            this.c0 = i;
            this.d0 = gl.n;
        }
        this.V.setGeometry(new fc9(this, (byte) 14));
        this.V.A(-m00.y(48.0f, this.c0, -gl.M(8.0f)), -m00.y(48.0f, this.d0, -gl.M(8.0f)));
        tpa tpaVar2 = this.V;
        tpaVar2.getClass();
        this.W = new ev8((byte) 8, context, tpaVar2);
        this.U = new h4b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new ev8((byte) 10, context, this);
        super.createView(context);
        a45 a45Var = this.s;
        getBaseSimpleGlass().j(a45Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new og0(this, new f3b(a45Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.U.d;
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        tpa tpaVar3 = this.V;
        tpaVar3.addView(this.X, tpaVar3.indexOfChild(frameLayout), rxe.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        j2b j2bVar = new j2b(this, (byte) 0);
        q53 q53Var = q53.h;
        qm0 qm0Var = new qm0(0, j2bVar, q53Var, 380L, false);
        this.Y = qm0Var;
        this.Z = new qm0(1, new j2b(this, (byte) 1), q53Var, 380L, false);
        this.a0 = new qm0(2, new j2b(this, (byte) 2), q53Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.N()) {
            z = false;
        } else {
            z = true;
        }
        qm0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new st7(this, (byte) 28));
        q1();
        ul0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(ezd.l(this.resourceProvider));
        c.r(gl.M(9.66f));
        c.s(gl.M(18.0f));
        frameLayout.setBackground(c);
        wn5 wn5Var2 = this.parentLayout;
        if (wn5Var2 != null && ((ActionBarLayout) wn5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        frameLayout2.setClickable(true);
        gv4 gv4Var = new gv4(context, 1, 2);
        this.T = gv4Var;
        wu4 wu4Var = gv4Var.b;
        wu4Var.z = zsb.Wk;
        wu4Var.A = zsb.Xk;
        wu4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, rxe.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        i0(ue6.M0(2131743860, null), gl.E2(gl.O2(ue6.M0(2131743857, null), -1, 0, new lg1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53Var);
        fd3Var.n(350L);
        this.c.setItemAnimator(fd3Var);
        this.c.setOnItemClickListener(new h89(this, (byte) 11));
        rl4 rl4Var = new rl4(getParentActivity());
        this.i0 = rl4Var;
        this.s.addView(rl4Var, rxe.c(-1.0f, -1));
        f2b v = f2b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, gl.M(24.0f), 0, gl.M(10.0f));
        hn hnVar = new hn(getParentActivity(), false, true, false);
        this.l0 = hnVar;
        hnVar.setTypeface(gl.o());
        this.l0.setTextSize(gl.M(32.0f));
        this.l0.setGravity(17);
        xtb.U(this.l0, zsb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        qq5 qq5Var = new qq5(42.0f, this.currentAccount, this.l0);
        o69 o69Var = new o69(2131624214, gl.M(42.0f), gl.M(42.0f));
        ImageReceiver imageReceiver = qq5Var.b;
        imageReceiver.g0(o69Var);
        imageReceiver.M(2);
        qq5Var.f = false;
        qq5Var.h = -gl.M(3.0f);
        this.k0.setSpan(qq5Var, 0, 1, 33);
        this.j0.addView(this.l0, rxe.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(ue6.M0(2131742340, null));
        xtb.X(this.m0, zsb.z6, this.resourceProvider);
        this.j0.addView(this.m0, rxe.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        f56 f56Var = new f56((byte) 27, getParentActivity(), this);
        this.o0 = f56Var;
        frameLayout3.addView(f56Var);
        o51 o51Var = new o51(this.resourceProvider, getParentActivity(), true);
        this.p0 = o51Var;
        o51Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) {
            public final i4b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                i4b i4bVar = this.b;
                switch (b) {
                    case 0:
                        i4bVar.M0(context2);
                        return;
                    default:
                        i4bVar.N0(context2);
                        return;
                }
            }
        });
        this.o0.addView(this.p0, rxe.e(-1, 48, 119));
        ntb ntbVar = new ntb((byte) 19, getParentActivity(), this);
        this.q0 = ntbVar;
        frameLayout3.addView(ntbVar);
        o51 o51Var2 = new o51(this.resourceProvider, getParentActivity(), true);
        this.r0 = o51Var2;
        o51Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new zn2(2131231984, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ue6.M0(2131744614, null));
        this.r0.i(spannableStringBuilder, false, true);
        this.r0.setOnClickListener(new View.OnClickListener(this) {
            public final i4b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                i4b i4bVar = this.b;
                switch (b) {
                    case 0:
                        i4bVar.M0(context2);
                        return;
                    default:
                        i4bVar.N0(context2);
                        return;
                }
            }
        });
        this.q0.addView(this.r0, rxe.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        o51 o51Var3 = new o51(this.resourceProvider, getParentActivity(), true);
        this.n0 = o51Var3;
        o51Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new zn2(2131231980, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) ue6.M0(2131744671, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) {
            public final i4b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                i4b i4bVar = this.b;
                switch (b) {
                    case 0:
                        i4bVar.presentFragment(new mt0(0, i4bVar.getUserConfig().e()));
                        return;
                    default:
                        i4bVar.O0();
                        return;
                }
            }
        });
        this.q0.addView(this.n0, rxe.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout3, rxe.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        o51 o51Var4 = new o51(this.resourceProvider, getParentActivity(), false);
        this.s0 = o51Var4;
        o51Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new zn2(2131231898, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) ue6.M0(2131743858, null));
        this.s0.i(spannableStringBuilder3, false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final i4b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                i4b i4bVar = this.b;
                switch (b) {
                    case 0:
                        i4bVar.presentFragment(new mt0(0, i4bVar.getUserConfig().e()));
                        return;
                    default:
                        i4bVar.O0();
                        return;
                }
            }
        });
        this.j0.addView(this.s0, rxe.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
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
        int i3 = kr7.w3;
        int i4 = kr7.B3;
        int i5 = kr7.A3;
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
            f2b v = f2b.v(this.currentAccount, false);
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
        } else if (i == kr7.z3) {
            o1();
        } else if (i == kr7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            o1();
        }
    }

    @Override
    public final void g0() {
        tpa tpaVar;
        n1("RESTORE_BEFORE");
        super.g0();
        if (this.f0 && (tpaVar = this.V) != null && this.b0 != -1) {
            tpaVar.a();
        }
        this.f0 = false;
        n1("RESTORE_AFTER");
    }

    @Override
    public final void h0() {
        this.s.addView(this.V, rxe.c(-1.0f, -1));
        this.V.v(this.c, new j2b(this, (byte) 3));
        tpa tpaVar = this.V;
        h4b h4bVar = this.U;
        tpaVar.y(h4bVar, h4bVar.b, new ska((byte) 11));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(rxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        D0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        tpa tpaVar = this.V;
        if (tpaVar == null || motionEvent == null || tpaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final yb9 j0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new ym8(this, (byte) 25), getResourceProvider(), (byte) 4);
        this.v0 = vbVar;
        vbVar.r = false;
        return vbVar;
    }

    @Override
    public final a86 k0(Context context) {
        tpa tpaVar = this.V;
        tpaVar.getClass();
        return new rg2((Object) tpaVar, (byte) 5);
    }

    @Override
    public final a0b l0() {
        return new p3b(getParentActivity(), 75, 1);
    }

    @Override
    public final View n0(Context context) {
        throw null;
    }

    public final void n1(String str) {
        boolean z;
        int top;
        if (this.V != null) {
            StringBuilder p = vo8.p("Stars event=", str, " row=");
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
            ev8 ev8Var = this.W;
            int i = 0;
            if (ev8Var != null && ev8Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            ev8 ev8Var2 = this.W;
            if (ev8Var2 == null) {
                top = 0;
            } else {
                top = ev8Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            ev8 ev8Var3 = this.W;
            if (ev8Var3 != null) {
                i = ev8Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            tpa tpaVar = this.V;
            if (!tpaVar.a) {
                return;
            }
            tpaVar.b = Math.max(tpaVar.b, 30);
            tpaVar.f(str, null, 0, 0, true);
        }
    }

    public final void o1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        f2b v = f2b.v(this.currentAccount, false);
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
        o51Var.i(ue6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = wt0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        p1(z, true);
    }

    @Override
    public final boolean onFragmentCreate() {
        kr7.f(this.currentAccount).b(this, kr7.w3);
        kr7.f(this.currentAccount).b(this, kr7.z3);
        kr7.f(this.currentAccount).b(this, kr7.A3);
        kr7.f(this.currentAccount).b(this, kr7.B3);
        kr7.f(this.currentAccount).b(this, kr7.D3);
        f2b.v(this.currentAccount, false).Q(true);
        f2b.v(this.currentAccount, false).P();
        f2b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        qb9 qb9Var = this.c;
        if (qb9Var != null) {
            qb9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        kr7.f(this.currentAccount).n(this, kr7.w3);
        kr7.f(this.currentAccount).n(this, kr7.z3);
        kr7.f(this.currentAccount).n(this, kr7.A3);
        kr7.f(this.currentAccount).n(this, kr7.B3);
        kr7.f(this.currentAccount).n(this, kr7.D3);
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
        gv4 gv4Var = this.T;
        if (gv4Var != null) {
            gv4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        gv4 gv4Var = this.T;
        if (gv4Var != null) {
            gv4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    @Override
    public final float p0() {
        qb9 qb9Var = this.c;
        if (qb9Var == null) {
            return 0.0f;
        }
        return qb9Var.getY();
    }

    public final void p1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.u0 = z;
        f56 f56Var = this.o0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            f56Var.setVisibility(0);
            this.q0.setVisibility(0);
            ViewPropertyAnimator animate = this.o0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final i4b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    i4b i4bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                i4bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                i4bVar.q0.setVisibility(8);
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
                public final i4b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    i4b i4bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                i4bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                i4bVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        f56Var.animate().cancel();
        this.q0.animate().cancel();
        ntb ntbVar = this.q0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ntbVar.setAlpha(f);
        f56 f56Var2 = this.o0;
        if (z) {
            f3 = 0.0f;
        }
        f56Var2.setAlpha(f3);
        ntb ntbVar2 = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        ntbVar2.setVisibility(i);
        f56 f56Var3 = this.o0;
        if (z) {
            i2 = 8;
        }
        f56Var3.setVisibility(i2);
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
        tpa tpaVar = this.V;
        if (tpaVar != null && tpaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        qb9 qb9Var = this.c;
        if (qb9Var != null && this.Q >= 0) {
            this.R -= qb9Var.getPaddingTop();
        }
        n1("SAVE_AFTER");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
