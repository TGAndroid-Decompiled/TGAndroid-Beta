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
public final class b2b extends j25 implements ap7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public fu4 T;
    public a2b U;
    public ina V;
    public vs8 W;
    public View X;
    public fm0 Y;
    public fm0 Z;
    public fm0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public vs8 h0;
    public pk4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public hn l0;
    public TextView m0;
    public d51 n0;
    public f36 o0;
    public d51 p0;
    public drb q0;
    public d51 r0;
    public d51 s0;
    public boolean t0;
    public boolean u0;
    public vb v0;
    public int b0 = -1;
    public final epa g0 = new epa(this, (byte) 11);

    public b2b() {
        this.N = true;
    }

    public static void B0(xlb xlbVar, int i, TL_stars.StarGift starGift, kqb kqbVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((ulb) xlbVar.g(sc6.M0(2131750253, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        cc6 cc6Var = new cc6(textView, gl.M(90.0f), 0, kqbVar);
        cc6Var.a(pqb.p1(0.21f, textView.getPaint().getColor()), pqb.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(cc6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final wza v = wza.v(i, false);
            final long j = starGift.id;
            final ak9 ak9Var = new ak9(textView, (byte) 12);
            final boolean[] zArr = {false};
            final ap7[] ap7VarArr = {new ap7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    wza wzaVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = ep7.H3) && (G = (wzaVar = wza.this).G(j)) != null) {
                        zArr2[0] = true;
                        ep7.f(wzaVar.a).n(ap7VarArr[0], i4);
                        ak9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            ep7 f = ep7.f(i2);
            ap7 ap7Var = ap7VarArr[0];
            int i3 = ep7.H3;
            f.a(ap7Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                ep7.f(i2).n(ap7VarArr[0], i3);
                ak9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = sc6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = sc6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(sc6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = sc6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = sc6.K("Gift2Availability4Value", i4, ',', sc6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void C0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new g1b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) str.concat(sc6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(sc6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(sc6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(sc6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(sc6.E(Math.abs(j2), c)));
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
            spannableStringBuilder.append((CharSequence) str.concat(sc6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) sc6.M0(2131744733, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) sc6.H(',', "Stars", (int) j));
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
        return str.concat(sc6.E(Math.abs(j / 1000000000), ','));
    }

    public static String K0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return sc6.M0(2131744581, null);
        }
        if (starsTransaction.posts_search) {
            return sc6.M0(2131744585, null);
        }
        if (starsTransaction.premium_gift) {
            return sc6.M0(2131744584, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744593;
            } else {
                i5 = 2131744594;
            }
            return sc6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return sc6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return sc6.M0(2131744608, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return sc6.M0(2131744853, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return sc6.a0(null, null, 2131744810, bc.I0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return sc6.M0(2131749868, null);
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
                    return sc6.M0(i4, null);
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
                return sc6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return sc6.M0(2131744812, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return sc6.M0(2131744742, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744751;
                if (starsTransaction.sent_by != null) {
                    if (cec.D(ce7.s1(i).X1(Long.valueOf(fg3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744750;
                    }
                    return sc6.M0(i8, null);
                }
                return sc6.M0(2131744751, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = fg3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = pdc.t0;
                if (i9 >= 0) {
                    return cec.r(ce7.s1(i10).X1(Long.valueOf(n)));
                }
                TLRPC.Chat M0 = ce7.s1(i10).M0(Long.valueOf(-n));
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
                        return sc6.M0(i2, null);
                    }
                }
                i2 = 2131744570;
                return sc6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return sc6.M0(2131744610, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return sc6.M0(2131744611, null);
                }
                return sc6.M0(2131744572, null);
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
        fn2 fn2Var = new fn2(2131231059, 0);
        fn2Var.d = false;
        fn2Var.r = 0.0f;
        fn2Var.s = f2;
        fn2Var.H = f3;
        fn2Var.I = f;
        fn2Var.J = f;
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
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

    public static SpannableStringBuilder T0(CharSequence charSequence, float f, fn2[] fn2VarArr) {
        return X0(false, charSequence, f, fn2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, boolean z) {
        return W0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder V0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return W0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder W0(boolean z, CharSequence charSequence, float f, fn2[] fn2VarArr) {
        return X0(z, charSequence, f, fn2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, fn2[] fn2VarArr, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        fn2 fn2Var;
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
        if (fn2VarArr == null || (fn2Var = fn2VarArr[0]) == null) {
            if (z) {
                i = 2131231964;
            } else {
                i = 2131232315;
            }
            fn2Var = new fn2(i, 0);
            if (fn2VarArr != null) {
                fn2VarArr[0] = fn2Var;
            }
        }
        fn2Var.r = 0.0f;
        fn2Var.s = f2;
        fn2Var.H = f3;
        if (z) {
            fn2Var.d = false;
            float f4 = f * 0.2f;
            fn2Var.I = f4;
            fn2Var.J = f4;
        } else {
            fn2Var.I = f;
            fn2Var.J = f;
        }
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
        gl.J2(spannableStringBuilder, "⭐", "⭐️");
        gl.J2(spannableStringBuilder, "⭐", "⭐ ");
        gl.J2(spannableStringBuilder, spannableString, "⭐");
        gl.J2(spannableStringBuilder, "XTR", "XTR ");
        gl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Y0(boolean z, String str, fn2[] fn2VarArr) {
        fn2 fn2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (fn2VarArr == null || (fn2Var = fn2VarArr[0]) == null) {
            if (z) {
                i = 2131231964;
            } else {
                i = 2131232315;
            }
            fn2Var = new fn2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            fn2Var.I = f;
            fn2Var.J = f;
        }
        if (z) {
            fn2Var.d = false;
        }
        if (fn2VarArr != null) {
            fn2VarArr[0] = fn2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
        gl.J2(spannableStringBuilder, "⭐", "⭐️");
        gl.J2(spannableStringBuilder, "⭐", "⭐ ");
        gl.J2(spannableStringBuilder, spannableString, "⭐");
        gl.J2(spannableStringBuilder, "XTR", "XTR ");
        gl.J2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(TL_stars.StarsAmount starsAmount, String str, fn2[] fn2VarArr) {
        return a1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, fn2VarArr);
    }

    public static android.text.SpannableStringBuilder a1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.fn2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b2b.a1(boolean, java.lang.CharSequence, float, fn2[]):android.text.SpannableStringBuilder");
    }

    public static u0b b1(de0 de0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final qk3 qk3Var = new qk3(z, i2, str, imageReceiver, new boolean[1]);
        qk3Var.run();
        ep7 f = ep7.f(i2);
        if (z) {
            i = ep7.Z2;
        } else {
            i = ep7.Y2;
        }
        return new u0b(f.h(de0Var, i, new gfc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                qk3 qk3Var2 = qk3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        qk3Var2.run();
                        return;
                    default:
                        qk3Var2.run();
                        return;
                }
            }
        }), ep7.f(i2).h(de0Var, ep7.y0, new gfc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                qk3 qk3Var2 = qk3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        qk3Var2.run();
                        return;
                    default:
                        qk3Var2.run();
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
        TLRPC.PhotoSize x = tc4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(io5.b(document), me4.m(i, i, "_"), io5.c(x, document), me4.m(i, i, "_"), vp3.d(document.thumbs, pqb.a7, 0.35f, false), 0L, null, null, 0);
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

    public static u0b f1(de0 de0Var, ImageReceiver imageReceiver, int i) {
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

    public static void h1(Context context, int i, long j, TL_stories.Boost boost, kqb kqbVar) {
        int i2;
        if (context == null) {
            return;
        }
        nx0 h = ck9.h(1, kqbVar, context, false);
        LinearLayout j2 = ck9.j(context, 1);
        j2.setPadding(0, gl.M(20.0f), 0, gl.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, que.t(-1, 150, 7, 0, 0, 0, 10));
        i1b i1bVar = new i1b(context, 70, 0);
        frameLayout.addView(i1bVar, que.c(-1.0f, -1));
        fu4 fu4Var = new fu4(context, 1, 2);
        vt4 vt4Var = fu4Var.b;
        vt4Var.z = pqb.Wk;
        vt4Var.A = pqb.Xk;
        vt4Var.b();
        fu4Var.setStarParticlesView(i1bVar);
        frameLayout.addView(fu4Var, que.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        fu4Var.setPaused(false);
        TextView textView = new TextView(context);
        me4.w(textView, pqb.j5, kqbVar, 1, 20.0f);
        textView.setGravity(17);
        nx0[] nx0VarArr = new nx0[1];
        textView.setText(sc6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = km8.m(j2, textView, que.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(pqb.b0(gl.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(gl.M(4.0f), 0, gl.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(gl.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(sc6.H(' ', "BoostingBoostsCount", i3)));
        fn2 fn2Var = new fn2(2131231935, 2);
        fn2Var.r = 0.0f;
        fn2Var.s = gl.M(0.66f);
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        j2.addView(m, que.t(-2, 20, 17, 20, 4, 20, 4));
        xlb xlbVar = new xlb(context, kqbVar);
        xlbVar.o(sc6.M0(2131753612, null), i, j, new e0b(nx0VarArr, j, (byte) 6));
        xlbVar.g(sc6.M0(2131753611, null), sc6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = sc6.M0(2131753600, null);
            String M02 = sc6.M0(2131753599, null);
            i2 = 1;
            fr6 fr6Var = new fr6(nx0VarArr, j, boost, (byte) 28);
            nx0VarArr = nx0VarArr;
            xlbVar.j(M0, M02, fr6Var);
        } else {
            i2 = 1;
        }
        String M03 = sc6.M0(2131753647, null);
        String format = sc6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = sc6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        xlbVar.g(M03, sc6.a0(null, null, 2131742406, objArr), null, null);
        String M04 = sc6.M0(2131753592, null);
        String format3 = sc6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = sc6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        xlbVar.g(M04, sc6.a0(null, null, 2131742406, objArr2), null, null);
        j2.addView(xlbVar, que.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        s76 s76Var = new s76(context, kqbVar);
        nrb.X(s76Var, pqb.z6, kqbVar);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        s76Var.setTextSize(i2, 14.0f);
        s76Var.setText(gl.O2(sc6.M0(2131744575, null), -1, 0, new zf1(context, (byte) 17), null));
        s76Var.setGravity(17);
        j2.addView(s76Var, que.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        d51 d51Var = new d51(kqbVar, context, true);
        d51Var.i(sc6.M0(2131747550, null), false, true);
        d51Var.setOnClickListener(new g5(nx0VarArr, (byte) 5));
        j2.addView(d51Var, que.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.O = j2;
        nx0VarArr[0] = h;
        h.T0 = false;
        h.J();
        e S = LaunchActivity.S();
        if (!gl.P1() && !gl.t1(S)) {
            nx0VarArr[0].X(S);
        }
        fu4Var.setPaused(false);
        nx0VarArr[0].show();
        nx0VarArr[0].n(new epa(fu4Var, (byte) 12));
    }

    public static s6a i1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, zec zecVar, kqb kqbVar) {
        nj resellAmount;
        oj ojVar = oj.a;
        if (tL_starGiftUnique == null) {
            resellAmount = nj.h(ce7.s1(i).l4.o.f(), ojVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(oj.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(ojVar);
        }
        s6a s6aVar = new s6a(context, kqbVar, i, resellAmount, new tw9(zecVar, r8, (byte) 12));
        s6a[] s6aVarArr = {s6aVar};
        s6aVar.show();
        return s6aVarArr[0];
    }

    public static void j1(Context context, long j, boolean z, final zec zecVar, kqb kqbVar) {
        int i;
        int i2;
        CharSequence l;
        nx0[] nx0VarArr;
        long j2;
        boolean z2 = false;
        nx0 h = ck9.h(1, kqbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        d51 d51Var = null;
        textView.setText(sc6.M0(2131747451, null));
        textView.setTextSize(1, 20.0f);
        int i3 = pqb.G6;
        nrb.X(textView, i3, kqbVar);
        linearLayout.addView(textView, que.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        hw7 hw7Var = new hw7(context, kqbVar);
        hw7Var.setForceForceUseCenter(true);
        hw7Var.setText(sc6.M0(2131747452, null));
        hw7Var.setLeftPadding(gl.M(36.0f));
        nrb.X(editTextBoldCursor, i3, kqbVar);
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
        nrb.C(editTextBoldCursor, pqb.lg, kqbVar);
        nrb.l(editTextBoldCursor, 36, pqb.mg, kqbVar);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new rt0(hw7Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232778);
        linearLayout2.addView(imageView, que.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, que.p(-1, -2, 1.0f, 119));
        hw7Var.e(editTextBoldCursor);
        hw7Var.addView(linearLayout2, que.e(-1, -2, 48));
        linearLayout.addView(hw7Var, que.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        nrb.X(textView2, pqb.A6, null);
        hw7Var.addView(textView2, que.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        s76 s76Var = new s76(context, null);
        s76Var.setText(gl.E2(gl.O2(sc6.M0(2131747454, null), -1, 0, new zf1(context, (byte) 18), null), true));
        s76Var.setTextSize(1, 12.0f);
        nrb.X(s76Var, pqb.z6, kqbVar);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        linearLayout.addView(s76Var, que.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final d51 i4 = mqb.i(24, kqbVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747450;
        } else {
            i2 = 2131747456;
        }
        i4.i(sc6.M0(i2, null), false, true);
        linearLayout.addView(i4, que.o(-1, 48));
        if (i5 > 0 && z) {
            d51 i6 = mqb.i(24, kqbVar, context, false);
            i6.i(sc6.M0(2131747455, null), false, false);
            linearLayout.addView(i6, que.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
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
        editTextBoldCursor.addTextChangedListener(new h1b(editTextBoldCursor, hw7Var, j, z, i4, textView2));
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
                zecVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new o0b(editTextBoldCursor2, nx0VarArr2, (byte) 1));
                return true;
            }
        });
        m0b m0bVar = new m0b(zArr, zecVar, editTextBoldCursor, i4, nx0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i4.setOnClickListener(m0bVar);
        if (d51Var != null) {
            d51 d51Var2 = d51Var;
            m0b m0bVar2 = new m0b(zArr, zecVar, d51Var2, editTextBoldCursor2, nx0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            nx0VarArr = nx0VarArr2;
            d51Var2.setOnClickListener(m0bVar2);
        } else {
            nx0VarArr = nx0VarArr2;
        }
        nx0VarArr[0].J();
        nx0VarArr[0].setOnDismissListener(new cf4(editTextBoldCursor2, (byte) 3));
        nx0VarArr[0].show();
        e Q = LaunchActivity.Q();
        if (Q instanceof cv1) {
            z2 = ((cv1) Q).ea();
        }
        o0b o0bVar = new o0b(nx0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        gl.e3(o0bVar, j2);
    }

    public static defpackage.nx0 k1(final android.content.Context r61, final boolean r62, final long r63, final int r65, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r66, final defpackage.kqb r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b2b.k1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, kqb):nx0");
    }

    public static void l1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, kqb kqbVar) {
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
        k1(activity, false, 0L, i, starsTransaction, kqbVar);
    }

    public static void m1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, kqb kqbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = ce7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        k1(context, false, 0L, i, starsTransaction, kqbVar);
    }

    public static CharSequence s1(CharSequence charSequence, boolean z) {
        fn2[] fn2VarArr;
        igc c;
        if (z && (charSequence instanceof Spanned)) {
            for (fn2 fn2Var : (fn2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), fn2.class)) {
                Drawable drawable = fn2Var.c;
                if (drawable != null && !(drawable instanceof igc) && (c = igc.c(a.b.getResources(), 2131231965, null)) != null) {
                    c.setBounds(fn2Var.c.getBounds());
                    fn2Var.c = c;
                    fn2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void D0() {
        q1();
        l99 l99Var = this.c;
        if (l99Var != null && this.V != null && l99Var.getLayoutParams() != null) {
            int y = b00.y(48.0f, this.c0, -gl.M(8.0f));
            int y2 = b00.y(48.0f, this.d0, -gl.M(8.0f));
            gl.w3(this.c, 0, y, 0, y2);
            l99 l99Var2 = this.c;
            int i = -y;
            l99Var2.setPadding(l99Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void E0(ArrayList arrayList, ccc cccVar) {
        boolean z;
        l99 l99Var;
        int i;
        n1("FILL_BEFORE");
        ina inaVar = this.V;
        if (inaVar != null && inaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        wza v = wza.v(this.currentAccount, false);
        tac tacVar = new tac(-2);
        tacVar.c = (sb) super.m0(getParentActivity());
        arrayList.add(tacVar);
        arrayList.add(tac.k(this.j0));
        d51 d51Var = this.s0;
        if (d51Var != null) {
            if (getMessagesController().l4.E2.f) {
                i = 0;
            } else {
                i = 8;
            }
            d51Var.setVisibility(i);
        }
        arrayList.add(tac.C(null));
        if (getMessagesController().l4.K2.f) {
            arrayList.add(xb.i(-4, getThemedColor(pqb.lk), m92.Z(sc6.M0(2131743413, null)), sc6.M0(2131743414, null)));
            arrayList.add(tac.C(null));
        }
        if (v.e && !v.v.isEmpty()) {
            dp1.o(2131744852, null, arrayList);
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = t1b.b;
                tac K = tac.K(t1b.class);
                K.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(K);
            }
            if (v.x) {
                arrayList.add(tac.q(arrayList.size(), 33));
            } else if (!v.y) {
                tac c = tac.c(-3, 2131230874, sc6.M0(2131744851, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(tac.C(null));
        }
        boolean K2 = v.K(0);
        this.t0 = K2;
        if (K2) {
            this.b0 = arrayList.size();
            arrayList.add(tac.n(this.W, -2));
            if (z && (l99Var = this.c) != null) {
                l99Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(tac.m(this.h0));
        }
        n1("FILL_AFTER");
    }

    public final void L0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b2b.L0(int):void");
    }

    public final void M0(Context context) {
        if (ce7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new s1b(context, this.resourceProvider).show();
        }
    }

    public final void N0(Context context) {
        new s1b(context, this.resourceProvider).show();
    }

    public final void O0() {
        wza.v(this.currentAccount, false).r();
        yx4.g1(true, pj0.a(this.currentAccount).b());
    }

    public final void P0(tac tacVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                e31.b0(this).I(2131624223, sc6.M0(2131744808, null), gl.T2(sc6.G((int) tacVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                wza.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                e31.b0(this).Q(2131624012, 36, sc6.a0(null, null, 2131743525, str)).j();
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
        ina inaVar = new ina(context);
        this.V = inaVar;
        boolean z2 = true;
        inaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            vl5 vl5Var = this.parentLayout;
            if (vl5Var != null && ((ActionBarLayout) vl5Var).T0) {
                i = 0;
            } else {
                i = gl.m;
            }
            this.c0 = i;
            this.d0 = gl.n;
        }
        this.V.setGeometry(new gh9(this, (byte) 12));
        this.V.A(-b00.y(48.0f, this.c0, -gl.M(8.0f)), -b00.y(48.0f, this.d0, -gl.M(8.0f)));
        ina inaVar2 = this.V;
        inaVar2.getClass();
        this.W = new vs8((byte) 8, context, inaVar2);
        this.U = new a2b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new vs8((byte) 10, context, this);
        super.createView(context);
        i25 i25Var = this.s;
        getBaseSimpleGlass().h(i25Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new dg0(this, new y0b(i25Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.U.d;
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        ina inaVar3 = this.V;
        inaVar3.addView(this.X, inaVar3.indexOfChild(frameLayout), que.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().a(this.X));
        a0b a0bVar = new a0b(this, (byte) 0);
        t43 t43Var = t43.h;
        fm0 fm0Var = new fm0(0, a0bVar, t43Var, 380L, false);
        this.Y = fm0Var;
        this.Z = new fm0(1, new a0b(this, (byte) 1), t43Var, 380L, false);
        this.a0 = new fm0(2, new a0b(this, (byte) 2), t43Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.z()) {
            z = false;
        } else {
            z = true;
        }
        fm0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new cb8(this, (byte) 27));
        q1();
        jl0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(awd.l(this.resourceProvider));
        c.r(gl.M(9.66f));
        c.s(gl.M(18.0f));
        frameLayout.setBackground(c);
        vl5 vl5Var2 = this.parentLayout;
        if (vl5Var2 != null && ((ActionBarLayout) vl5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        frameLayout2.setClickable(true);
        fu4 fu4Var = new fu4(context, 1, 2);
        this.T = fu4Var;
        vt4 vt4Var = fu4Var.b;
        vt4Var.z = pqb.Wk;
        vt4Var.A = pqb.Xk;
        vt4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, que.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        h0(sc6.M0(2131743860, null), gl.E2(gl.O2(sc6.M0(2131743857, null), -1, 0, new zf1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43Var);
        ic3Var.n(350L);
        this.c.setItemAnimator(ic3Var);
        this.c.setOnItemClickListener(new b69(this, (byte) 11));
        pk4 pk4Var = new pk4(getParentActivity());
        this.i0 = pk4Var;
        this.s.addView(pk4Var, que.c(-1.0f, -1));
        wza v = wza.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, gl.M(24.0f), 0, gl.M(10.0f));
        hn hnVar = new hn(getParentActivity(), false, true, false);
        this.l0 = hnVar;
        hnVar.setTypeface(gl.o());
        this.l0.setTextSize(gl.M(32.0f));
        this.l0.setGravity(17);
        nrb.U(this.l0, pqb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        qo5 qo5Var = new qo5(42.0f, this.currentAccount, this.l0);
        j49 j49Var = new j49(2131624214, gl.M(42.0f), gl.M(42.0f));
        ImageReceiver imageReceiver = qo5Var.b;
        imageReceiver.g0(j49Var);
        imageReceiver.M(2);
        qo5Var.f = false;
        qo5Var.h = -gl.M(3.0f);
        this.k0.setSpan(qo5Var, 0, 1, 33);
        this.j0.addView(this.l0, que.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(sc6.M0(2131742413, null));
        nrb.X(this.m0, pqb.z6, this.resourceProvider);
        this.j0.addView(this.m0, que.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        f36 f36Var = new f36((byte) 27, getParentActivity(), this);
        this.o0 = f36Var;
        frameLayout3.addView(f36Var);
        d51 d51Var = new d51(this.resourceProvider, getParentActivity(), true);
        this.p0 = d51Var;
        d51Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) {
            public final b2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                b2b b2bVar = this.b;
                switch (b) {
                    case 0:
                        b2bVar.M0(context2);
                        return;
                    default:
                        b2bVar.N0(context2);
                        return;
                }
            }
        });
        this.o0.addView(this.p0, que.e(-1, 48, 119));
        drb drbVar = new drb((byte) 19, getParentActivity(), this);
        this.q0 = drbVar;
        frameLayout3.addView(drbVar);
        d51 d51Var2 = new d51(this.resourceProvider, getParentActivity(), true);
        this.r0 = d51Var2;
        d51Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new fn2(2131231984, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) sc6.M0(2131744614, null));
        this.r0.i(spannableStringBuilder, false, true);
        this.r0.setOnClickListener(new View.OnClickListener(this) {
            public final b2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                b2b b2bVar = this.b;
                switch (b) {
                    case 0:
                        b2bVar.M0(context2);
                        return;
                    default:
                        b2bVar.N0(context2);
                        return;
                }
            }
        });
        this.q0.addView(this.r0, que.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        d51 d51Var3 = new d51(this.resourceProvider, getParentActivity(), true);
        this.n0 = d51Var3;
        d51Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new fn2(2131231980, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) sc6.M0(2131744671, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) {
            public final b2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                b2b b2bVar = this.b;
                switch (b) {
                    case 0:
                        b2bVar.presentFragment(new at0(0, b2bVar.getUserConfig().e()));
                        return;
                    default:
                        b2bVar.O0();
                        return;
                }
            }
        });
        this.q0.addView(this.n0, que.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout3, que.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        d51 d51Var4 = new d51(this.resourceProvider, getParentActivity(), false);
        this.s0 = d51Var4;
        d51Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new fn2(2131231898, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) sc6.M0(2131743858, null));
        this.s0.i(spannableStringBuilder3, false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final b2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                b2b b2bVar = this.b;
                switch (b) {
                    case 0:
                        b2bVar.presentFragment(new at0(0, b2bVar.getUserConfig().e()));
                        return;
                    default:
                        b2bVar.O0();
                        return;
                }
            }
        });
        this.j0.addView(this.s0, que.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        o1();
        vb vbVar = this.v0;
        if (vbVar != null) {
            vbVar.O(false);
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
        int i3 = ep7.x3;
        int i4 = ep7.C3;
        int i5 = ep7.B3;
        if (i == i5 || i == i4 || i == i3) {
            n1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            s0();
            vb vbVar = this.v0;
            if (vbVar != null) {
                vbVar.O(true);
            }
            f0();
        } else if (i == i5) {
            wza v = wza.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                s0();
                vb vbVar2 = this.v0;
                if (vbVar2 != null) {
                    vbVar2.O(false);
                }
                f0();
            }
        } else if (i == i4) {
            vb vbVar3 = this.v0;
            if (vbVar3 != null) {
                vbVar3.O(true);
            }
        } else if (i == ep7.A3) {
            o1();
        } else if (i == ep7.E3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            o1();
        }
    }

    @Override
    public final void f0() {
        ina inaVar;
        n1("RESTORE_BEFORE");
        super.f0();
        if (this.f0 && (inaVar = this.V) != null && this.b0 != -1) {
            inaVar.a();
        }
        this.f0 = false;
        n1("RESTORE_AFTER");
    }

    @Override
    public final void g0() {
        this.s.addView(this.V, que.c(-1.0f, -1));
        this.V.v(this.c, new a0b(this, (byte) 3));
        ina inaVar = this.V;
        a2b a2bVar = this.U;
        inaVar.y(a2bVar, a2bVar.b, new p0b((byte) 0));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(que.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        D0();
    }

    @Override
    public final r99 i0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new jl8(this, (byte) 24), getResourceProvider(), (byte) 4);
        this.v0 = vbVar;
        vbVar.r = false;
        return vbVar;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ina inaVar = this.V;
        if (inaVar == null || motionEvent == null || inaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final a66 j0(Context context) {
        ina inaVar = this.V;
        inaVar.getClass();
        return new xf2((Object) inaVar, (byte) 5);
    }

    @Override
    public final sxa k0() {
        return new i1b(getParentActivity(), 75, 1);
    }

    @Override
    public final View m0(Context context) {
        throw null;
    }

    public final void n1(String str) {
        boolean z;
        int top;
        if (this.V != null) {
            StringBuilder p = km8.p("Stars event=", str, " row=");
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
            vs8 vs8Var = this.W;
            int i = 0;
            if (vs8Var != null && vs8Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            vs8 vs8Var2 = this.W;
            if (vs8Var2 == null) {
                top = 0;
            } else {
                top = vs8Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            vs8 vs8Var3 = this.W;
            if (vs8Var3 != null) {
                i = vs8Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            ina inaVar = this.V;
            if (!inaVar.a) {
                return;
            }
            inaVar.b = Math.max(inaVar.b, 30);
            inaVar.f(str, null, 0, 0, true);
        }
    }

    @Override
    public final float o0() {
        l99 l99Var = this.c;
        if (l99Var == null) {
            return 0.0f;
        }
        return l99Var.getY();
    }

    public final void o1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        wza v = wza.v(this.currentAccount, false);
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
        d51Var.i(sc6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = kt0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        p1(z, true);
    }

    @Override
    public final boolean onFragmentCreate() {
        ep7.f(this.currentAccount).b(this, ep7.x3);
        ep7.f(this.currentAccount).b(this, ep7.A3);
        ep7.f(this.currentAccount).b(this, ep7.B3);
        ep7.f(this.currentAccount).b(this, ep7.C3);
        ep7.f(this.currentAccount).b(this, ep7.E3);
        wza.v(this.currentAccount, false).Q(true);
        wza.v(this.currentAccount, false).P();
        wza.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        l99 l99Var = this.c;
        if (l99Var != null) {
            l99Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, ep7.x3);
        ep7.f(this.currentAccount).n(this, ep7.A3);
        ep7.f(this.currentAccount).n(this, ep7.B3);
        ep7.f(this.currentAccount).n(this, ep7.C3);
        ep7.f(this.currentAccount).n(this, ep7.E3);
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
        fu4 fu4Var = this.T;
        if (fu4Var != null) {
            fu4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        fu4 fu4Var = this.T;
        if (fu4Var != null) {
            fu4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    @Override
    public final View p0() {
        return this.V;
    }

    public final void p1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.u0 = z;
        f36 f36Var = this.o0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            f36Var.setVisibility(0);
            this.q0.setVisibility(0);
            ViewPropertyAnimator animate = this.o0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final b2b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    b2b b2bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                b2bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                b2bVar.q0.setVisibility(8);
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
                public final b2b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    b2b b2bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                b2bVar.o0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                b2bVar.q0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        f36Var.animate().cancel();
        this.q0.animate().cancel();
        drb drbVar = this.q0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        drbVar.setAlpha(f);
        f36 f36Var2 = this.o0;
        if (z) {
            f3 = 0.0f;
        }
        f36Var2.setAlpha(f3);
        drb drbVar2 = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        drbVar2.setVisibility(i);
        f36 f36Var3 = this.o0;
        if (z) {
            i2 = 8;
        }
        f36Var3.setVisibility(i2);
    }

    @Override
    public final void q0(boolean z) {
        fm0 fm0Var = this.a0;
        if (fm0Var != null && fm0Var.f != z) {
            fm0Var.a(z, true);
        }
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
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * gl.M(44.0f)));
    }

    @Override
    public final void s0() {
        boolean z;
        n1("SAVE_BEFORE");
        super.s0();
        ina inaVar = this.V;
        if (inaVar != null && inaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        l99 l99Var = this.c;
        if (l99Var != null && this.Q >= 0) {
            this.R -= l99Var.getPaddingTop();
        }
        n1("SAVE_AFTER");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
