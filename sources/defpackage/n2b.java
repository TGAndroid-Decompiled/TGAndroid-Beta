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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class n2b extends e65 implements ss7 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public vv4 W;
    public m2b X;
    public ona Y;
    public ti8 Z;
    public View a0;
    public zn0 b0;
    public zn0 c0;
    public zn0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public ti8 k0;
    public zl4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public xo o0;
    public TextView p0;
    public k61 q0;
    public kna r0;
    public k61 s0;
    public nve t0;
    public k61 u0;
    public k61 v0;
    public boolean w0;
    public boolean x0;
    public zb y0;
    public int e0 = -1;
    public final jva j0 = new jva(this, (byte) 8);

    public n2b() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        fn2[] fn2VarArr;
        zkf c;
        if (z && (charSequence instanceof Spanned)) {
            for (fn2 fn2Var : (fn2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), fn2.class)) {
                Drawable drawable = fn2Var.c;
                if (drawable != null && !(drawable instanceof zkf) && (c = zkf.c(a.b.getResources(), 2131231972, null)) != null) {
                    c.setBounds(fn2Var.c.getBounds());
                    fn2Var.c = c;
                    fn2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(mqe mqeVar, int i, fwc fwcVar, wue wueVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((jqe) mqeVar.g(rf6.M0(2131750180, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        je6 je6Var = new je6(textView, pm.M(90.0f), 0, wueVar);
        je6Var.a(ave.q1(0.21f, textView.getPaint().getColor()), ave.q1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(je6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!fwcVar.sold_out) {
            final l0b v = l0b.v(i, false);
            final long j = fwcVar.id;
            final pk9 pk9Var = new pk9(textView, (byte) 15);
            final boolean[] zArr = {false};
            final ss7[] ss7VarArr = {new ss7() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    l0b l0bVar;
                    fwc G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = ws7.L3) && (G = (l0bVar = l0b.this).G(j)) != null) {
                        zArr2[0] = true;
                        ws7.f(l0bVar.a).n(ss7VarArr[0], i4);
                        pk9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            ws7 f = ws7.f(i2);
            ss7 ss7Var = ss7VarArr[0];
            int i3 = ws7.L3;
            f.a(ss7Var, i3);
            fwc G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                ws7.f(i2).n(ss7VarArr[0], i3);
                pk9Var.a(G);
                return;
            }
            return;
        }
        boolean z = fwcVar instanceof nxc;
        int i4 = fwcVar.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = rf6.H(',', "Gift2QuantityIssuedNone", fwcVar.availability_total);
            } else {
                concat = rf6.H(',', "Gift2QuantityIssued1", fwcVar.availability_issued).concat(rf6.H(',', "Gift2QuantityIssued2", fwcVar.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = fwcVar.availability_total;
        if (i4 <= 0) {
            K = rf6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = rf6.K("Gift2Availability4Value", i4, ',', rf6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new r1b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder O0(xxc xxcVar) {
        return P0(xxcVar, 0.777f, ',');
    }

    public static SpannableStringBuilder P0(xxc xxcVar, float f, char c) {
        double d;
        int i;
        if (A0 == null) {
            A0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str = "";
        if (xxcVar instanceof zxc) {
            long j = xxcVar.amount;
            if (j % 1000000000 != 0) {
                String format = A0.format(j / 1.0E9d);
                spannableStringBuilder.append((CharSequence) format);
                int indexOf = format.indexOf(".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(f), indexOf, spannableStringBuilder.length(), 33);
                    return spannableStringBuilder;
                }
            } else {
                if (zbi.a(xxcVar)) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) str.concat(rf6.E(Math.abs(xxcVar.amount / 1000000000), c)));
                return spannableStringBuilder;
            }
        } else {
            long j2 = xxcVar.amount;
            int i2 = xxcVar.nanos;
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
                spannableStringBuilder.append((CharSequence) str.concat(rf6.E(Math.abs(j3), c)));
                DecimalFormat decimalFormat = A0;
                int i4 = xxcVar.nanos;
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
                spannableStringBuilder.append((CharSequence) str.concat(rf6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Q0(xxc xxcVar, float f, char c) {
        double d;
        int i;
        boolean z;
        if (A0 == null) {
            A0 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (xxcVar instanceof zxc) {
            String format = A0.format(xxcVar.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(f), indexOf, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        } else {
            long j = xxcVar.amount;
            int i2 = xxcVar.nanos;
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
            if (Math.abs(j2) <= 1000 && xxcVar.nanos != 0) {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) str.concat(rf6.E(Math.abs(j2), c)));
                DecimalFormat decimalFormat = A0;
                int i4 = xxcVar.nanos;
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
            } else if (xxcVar.amount <= 1000) {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) str.concat(rf6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + pm.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder R0(xxc xxcVar) {
        double d;
        int i;
        String str;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (xxcVar instanceof zxc) {
            DecimalFormat decimalFormat = A0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                A0 = decimalFormat;
            }
            String format = decimalFormat.format(xxcVar.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.777f), indexOf, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = xxcVar.amount;
        int i2 = xxcVar.nanos;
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
            spannableStringBuilder.append((CharSequence) str.concat(rf6.E(Math.abs(j2), ',')));
            DecimalFormat decimalFormat2 = A0;
            if (decimalFormat2 == null) {
                decimalFormat2 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                A0 = decimalFormat2;
            }
            int i4 = xxcVar.nanos;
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.M0(2131744502, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) rf6.H(',', "Stars", (int) j));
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
        return str.concat(rf6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, kyc kycVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (kycVar.stargift_drop_original_details) {
            return rf6.M0(2131744350, null);
        }
        if (kycVar.posts_search) {
            return rf6.M0(2131744354, null);
        }
        if (kycVar.premium_gift) {
            return rf6.M0(2131744353, null);
        }
        if (kycVar.phonegroup_message) {
            if (kycVar.reaction) {
                i5 = 2131744362;
            } else {
                i5 = 2131744363;
            }
            return rf6.M0(i5, null);
        } else if (kycVar.paid_message) {
            return rf6.H(',', "StarsTransactionMessageFee", kycVar.paid_messages);
        } else {
            if (kycVar.floodskip) {
                return rf6.M0(2131744377, null);
            }
            if (!kycVar.extended_media.isEmpty()) {
                return rf6.M0(2131744622, null);
            }
            xxc xxcVar = kycVar.amount;
            int i6 = kycVar.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return rf6.a0(null, null, 2131744579, fc.R0(kycVar.starref_commission_permille));
            }
            if (kycVar.stargift != null) {
                if (kycVar.stargift_prepaid_upgrade) {
                    return rf6.M0(2131749796, null);
                }
                boolean z2 = kycVar.refund;
                boolean z3 = kycVar.stargift_auction_bid;
                if (z2) {
                    if (z3) {
                        i4 = 2131749795;
                    } else if (xxcVar.amount > 0) {
                        if (kycVar.stargift_upgrade) {
                            i4 = 2131749792;
                        } else {
                            i4 = 2131749793;
                        }
                    } else {
                        i4 = 2131749794;
                    }
                    return rf6.M0(i4, null);
                }
                if (z3) {
                    i3 = 2131749798;
                } else if (xxcVar.amount > 0) {
                    i3 = 2131749797;
                } else if (kycVar.stargift_upgrade) {
                    i3 = 2131749789;
                } else {
                    i3 = 2131749790;
                }
                return rf6.M0(i3, null);
            }
            if (kycVar.subscription) {
                int i7 = kycVar.subscription_period;
                if (i7 == 2592000) {
                    return rf6.M0(2131744581, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return rf6.M0(2131744511, null);
            }
            if (kycVar.gift) {
                int i8 = 2131744520;
                if (kycVar.sent_by != null) {
                    if (iif.D(gg7.w1(i).b2(Long.valueOf(nth.n(kycVar.sent_by))))) {
                        i8 = 2131744519;
                    }
                    return rf6.M0(i8, null);
                }
                return rf6.M0(2131744520, null);
            }
            String str = kycVar.title;
            if (str != null) {
                return str;
            }
            long n = nth.n(kycVar.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = zhf.w0;
                if (i9 >= 0) {
                    return iif.r(gg7.w1(i10).b2(Long.valueOf(n)));
                }
                iqb O0 = gg7.w1(i10).O0(Long.valueOf(-n));
                if (O0 == null) {
                    return "";
                }
                return O0.title;
            }
            lyc lycVar = kycVar.peer;
            if (lycVar instanceof qyc) {
                if (!z) {
                    boolean z4 = kycVar.refund;
                    xxc xxcVar2 = kycVar.amount;
                    if (!z4 ? !zbi.a(xxcVar2) : !zbi.c(xxcVar2)) {
                        i2 = 2131744369;
                        return rf6.M0(i2, null);
                    }
                }
                i2 = 2131744339;
                return rf6.M0(i2, null);
            } else if (lycVar instanceof syc) {
                return rf6.M0(2131744379, null);
            } else {
                if (lycVar instanceof oyc) {
                    return rf6.M0(2131744380, null);
                }
                return rf6.M0(2131744341, null);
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
        fn2 fn2Var = new fn2(2131231060, 0);
        fn2Var.d = false;
        fn2Var.r = 0.0f;
        fn2Var.s = f2;
        fn2Var.K = f3;
        fn2Var.L = f;
        fn2Var.M = f;
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
        pm.N2(spannableStringBuilder, "💎", "💎️");
        pm.N2(spannableStringBuilder, "💎", "💎 ");
        pm.N2(spannableStringBuilder, spannableString, "💎");
        pm.N2(spannableStringBuilder, "XTR", "XTR ");
        pm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(xxc xxcVar, CharSequence charSequence) {
        return f1(xxcVar instanceof zxc, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder c1(CharSequence charSequence) {
        return d1(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, float f, fn2[] fn2VarArr) {
        return g1(false, charSequence, f, fn2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder e1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, fn2[] fn2VarArr) {
        return g1(z, charSequence, f, fn2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, fn2[] fn2VarArr, float f2, float f3, float f4) {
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
                i = 2131231971;
            } else {
                i = 2131232322;
            }
            fn2Var = new fn2(i, 0);
            if (fn2VarArr != null) {
                fn2VarArr[0] = fn2Var;
            }
        }
        fn2Var.r = f2;
        fn2Var.s = f3;
        fn2Var.K = f4;
        if (z) {
            fn2Var.d = false;
            float f5 = f * 0.2f;
            fn2Var.L = f5;
            fn2Var.M = f5;
        } else {
            fn2Var.L = f;
            fn2Var.M = f;
        }
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
        pm.N2(spannableStringBuilder, "⭐", "⭐️");
        pm.N2(spannableStringBuilder, "⭐", "⭐ ");
        pm.N2(spannableStringBuilder, spannableString, "⭐");
        pm.N2(spannableStringBuilder, "XTR", "XTR ");
        pm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, fn2[] fn2VarArr) {
        fn2 fn2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (fn2VarArr == null || (fn2Var = fn2VarArr[0]) == null) {
            if (z) {
                i = 2131231971;
            } else {
                i = 2131232322;
            }
            fn2Var = new fn2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            fn2Var.L = f;
            fn2Var.M = f;
        }
        if (z) {
            fn2Var.d = false;
        }
        if (fn2VarArr != null) {
            fn2VarArr[0] = fn2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(fn2Var, 0, spannableString.length() - 1, 33);
        pm.N2(spannableStringBuilder, "⭐", "⭐️");
        pm.N2(spannableStringBuilder, "⭐", "⭐ ");
        pm.N2(spannableStringBuilder, spannableString, "⭐");
        pm.N2(spannableStringBuilder, "XTR", "XTR ");
        pm.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(xxc xxcVar, String str, fn2[] fn2VarArr) {
        return j1(xxcVar instanceof zxc, str, 0.8f, fn2VarArr);
    }

    public static android.text.SpannableStringBuilder j1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.fn2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n2b.j1(boolean, java.lang.CharSequence, float, fn2[]):android.text.SpannableStringBuilder");
    }

    public static h1b k1(wf0 wf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final wl3 wl3Var = new wl3(z, i2, str, imageReceiver, new boolean[1]);
        wl3Var.run();
        ws7 f = ws7.f(i2);
        if (z) {
            i = ws7.a3;
        } else {
            i = ws7.Z2;
        }
        return new h1b(f.h(wf0Var, i, new yjf() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                wl3 wl3Var2 = wl3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        wl3Var2.run();
                        return;
                    default:
                        wl3Var2.run();
                        return;
                }
            }
        }), ws7.f(i2).h(wf0Var, ws7.A0, new yjf() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                wl3 wl3Var2 = wl3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        wl3Var2.run();
                        return;
                    default:
                        wl3Var2.run();
                        return;
                }
            }
        }), (byte) 0);
    }

    public static void l1(wf0 wf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        k1(wf0Var, imageReceiver, str, false);
    }

    public static void m1(ImageReceiver imageReceiver, fwc fwcVar, int i) {
        TLRPC.Document b;
        if (fwcVar == null) {
            b = null;
        } else {
            b = roe.b(fwcVar);
        }
        n1(imageReceiver, b, i);
    }

    public static void n1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = le4.y(document.thumbs, i, false, null, false);
        imageReceiver.X(tq5.c(document), of4.p(i, i, "_"), tq5.d(y, document), of4.p(i, i, "_"), lr3.d(document.thumbs, ave.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static h1b o1(wf0 wf0Var, ImageReceiver imageReceiver, int i) {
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
        return k1(wf0Var, imageReceiver, str, false);
    }

    public static void p1(wf0 wf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        k1(wf0Var, imageReceiver, str, true);
    }

    public static void q1(Context context, int i, long j, glb glbVar, wue wueVar) {
        int i2;
        sy0[] sy0VarArr;
        mqe mqeVar;
        if (context == null) {
            return;
        }
        sy0 g = dd8.g(1, wueVar, context, false);
        sy0[] sy0VarArr2 = new sy0[1];
        LinearLayout j2 = dd8.j(context, 1);
        j2.setPadding(0, pm.M(20.0f), 0, pm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, g2i.t(-1, 150, 7, 0, 0, 0, 10));
        t1b t1bVar = new t1b(context, 70, 0);
        frameLayout.addView(t1bVar, g2i.c(-1.0f, -1));
        vv4 vv4Var = new vv4(context, 1, 2);
        lv4 lv4Var = vv4Var.b;
        lv4Var.z = ave.Ok;
        lv4Var.A = ave.Pk;
        lv4Var.b();
        vv4Var.setStarParticlesView(t1bVar);
        frameLayout.addView(vv4Var, g2i.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        vv4Var.setPaused(false);
        TextView textView = new TextView(context);
        of4.x(textView, ave.d5, wueVar, 1, 20.0f);
        textView.setGravity(17);
        textView.setText(rf6.H(' ', "BoostStars", (int) glbVar.stars));
        TextView l = dd8.l(j2, textView, g2i.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setBackground(ave.Z(pm.M(20.0f), -6915073));
        l.setTextColor(-1);
        l.setTextSize(1, 11.33f);
        l.setPadding(pm.M(4.0f), 0, pm.M(8.33f), 0);
        l.setGravity(17);
        l.setTypeface(pm.o());
        int i3 = glbVar.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(rf6.H(' ', "BoostingBoostsCount", i3)));
        fn2 fn2Var = new fn2(2131231941, 2);
        fn2Var.r = 0.0f;
        fn2Var.s = pm.M(0.66f);
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        l.setText(spannableStringBuilder);
        j2.addView(l, g2i.t(-2, 20, 17, 20, 4, 20, 4));
        mqe mqeVar2 = new mqe(context, wueVar);
        mqeVar2.o(rf6.M0(2131753582, null), i, j, new t0b(sy0VarArr2, j, (byte) 6));
        mqeVar2.g(rf6.M0(2131753581, null), rf6.G((int) glbVar.stars, "BoostStars", new Object[0]), null, null);
        if (glbVar.giveaway_msg_id != 0) {
            i2 = 0;
            sy0VarArr = sy0VarArr2;
            mqeVar = mqeVar2;
            mqeVar.j(rf6.M0(2131753570, null), rf6.M0(2131753569, null), new nx9(sy0VarArr, j, glbVar, (byte) 4));
        } else {
            i2 = 0;
            sy0VarArr = sy0VarArr2;
            mqeVar = mqeVar2;
        }
        String M0 = rf6.M0(2131753617, null);
        String format = rf6.D0().r0().format(new Date(glbVar.date * 1000));
        String format2 = rf6.D0().o0().format(new Date(glbVar.date * 1000));
        Object[] objArr = new Object[2];
        objArr[i2] = format;
        objArr[1] = format2;
        mqeVar.g(M0, rf6.a0(null, null, 2131742092, objArr), null, null);
        String M02 = rf6.M0(2131753562, null);
        String format3 = rf6.D0().r0().format(new Date(glbVar.expires * 1000));
        String format4 = rf6.D0().o0().format(new Date(glbVar.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[i2] = format3;
        objArr2[1] = format4;
        mqeVar.g(M02, rf6.a0(null, null, 2131742092, objArr2), null, null);
        j2.addView(mqeVar, g2i.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        aa6 aa6Var = new aa6(context, wueVar);
        bwe.X(aa6Var, ave.t6, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setText(pm.S2(rf6.M0(2131744344, null), -1, i2, new ch1(context, (byte) 18), null));
        aa6Var.setGravity(17);
        j2.addView(aa6Var, g2i.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.i(rf6.M0(2131747363, null), false, true);
        k61Var.setOnClickListener(new i5(sy0VarArr, (byte) 6));
        j2.addView(k61Var, g2i.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        g.Q = j2;
        sy0VarArr[0] = g;
        g.U0 = false;
        g.D();
        e T = LaunchActivity.T();
        if (!pm.S1() && !pm.w1(T)) {
            sy0VarArr[0].U(T);
        }
        vv4Var.setPaused(false);
        sy0VarArr[0].show();
        sy0VarArr[0].n(new jva(vv4Var, (byte) 9));
    }

    public static c8a r1(Context context, int i, nxc nxcVar, rjf rjfVar, wue wueVar) {
        wk c;
        xk xkVar = xk.a;
        if (nxcVar == null) {
            c = wk.h(gg7.w1(i).r4.o.f(), xkVar);
        } else if (nxcVar.resale_ton_only) {
            c = roe.c(nxcVar, xk.b);
        } else {
            c = roe.c(nxcVar, xkVar);
        }
        c8a c8aVar = new c8a(context, wueVar, i, c, new li9(rjfVar, r8, (byte) 20));
        c8a[] c8aVarArr = {c8aVar};
        c8aVar.show();
        return c8aVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final rjf rjfVar, wue wueVar) {
        int i;
        int i2;
        CharSequence l;
        sy0[] sy0VarArr;
        long j2;
        boolean z2 = false;
        sy0 g = dd8.g(1, wueVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        k61 k61Var = null;
        textView.setText(rf6.M0(2131747264, null));
        textView.setTextSize(1, 20.0f);
        int i3 = ave.A6;
        bwe.X(textView, i3, wueVar);
        linearLayout.addView(textView, g2i.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        m08 m08Var = new m08(context, wueVar);
        m08Var.setForceForceUseCenter(true);
        m08Var.setText(rf6.M0(2131747265, null));
        m08Var.setLeftPadding(pm.M(36.0f));
        bwe.X(editTextBoldCursor, i3, wueVar);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = pm.M(16.0f);
        editTextBoldCursor.setPadding(pm.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        bwe.C(editTextBoldCursor, ave.fg, wueVar);
        bwe.l(editTextBoldCursor, 36, ave.gg, wueVar);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new xu0(m08Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout2.addView(imageView, g2i.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, g2i.p(-1, -2, 1.0f, 119));
        m08Var.e(editTextBoldCursor);
        m08Var.addView(linearLayout2, g2i.e(-1, -2, 48));
        linearLayout.addView(m08Var, g2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        bwe.X(textView2, ave.u6, null);
        m08Var.addView(textView2, g2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        aa6 aa6Var = new aa6(context, null);
        aa6Var.setText(pm.I2(pm.S2(rf6.M0(2131747267, null), -1, 0, new ch1(context, (byte) 17), null), true));
        aa6Var.setTextSize(1, 12.0f);
        bwe.X(aa6Var, ave.t6, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        linearLayout.addView(aa6Var, g2i.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final k61 i4 = loa.i(24, wueVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747263;
        } else {
            i2 = 2131747269;
        }
        i4.i(rf6.M0(i2, null), false, true);
        linearLayout.addView(i4, g2i.o(-1, 48));
        if (i5 > 0 && z) {
            k61 i6 = loa.i(24, wueVar, context, false);
            i6.i(rf6.M0(2131747268, null), false, false);
            linearLayout.addView(i6, g2i.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            k61Var = i6;
        }
        g.Q = linearLayout;
        final sy0[] sy0VarArr2 = {g};
        if (i5 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new s1b(editTextBoldCursor, m08Var, j, z, i4, textView2));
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
                rjfVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new b1b(editTextBoldCursor2, sy0VarArr2, (byte) 1));
                return true;
            }
        });
        a1b a1bVar = new a1b(zArr, rjfVar, editTextBoldCursor, i4, sy0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i4.setOnClickListener(a1bVar);
        if (k61Var != null) {
            k61 k61Var2 = k61Var;
            a1b a1bVar2 = new a1b(zArr, rjfVar, k61Var2, editTextBoldCursor2, sy0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            sy0VarArr = sy0VarArr2;
            k61Var2.setOnClickListener(a1bVar2);
        } else {
            sy0VarArr = sy0VarArr2;
        }
        sy0VarArr[0].D();
        sy0VarArr[0].setOnDismissListener(new wg4(editTextBoldCursor2, (byte) 3));
        sy0VarArr[0].show();
        e R = LaunchActivity.R();
        if (R instanceof wu1) {
            z2 = ((wu1) R).pa();
        }
        b1b b1bVar = new b1b(sy0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        pm.i3(b1bVar, j2);
    }

    public static defpackage.sy0 t1(final android.content.Context r63, final boolean r64, final long r65, final int r67, final defpackage.kyc r68, final defpackage.wue r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n2b.t1(android.content.Context, boolean, long, int, kyc, wue):sy0");
    }

    public static void u1(Activity activity, int i, int i2, mcc mccVar, wue wueVar) {
        kyc kycVar = new kyc();
        kycVar.title = null;
        kycVar.description = null;
        kycVar.photo = null;
        ?? tLObject = new TLObject();
        kycVar.peer = tLObject;
        tLObject.peer = mccVar.peer;
        kycVar.date = i2;
        kycVar.amount = zbi.b(mccVar.total_amount);
        kycVar.id = mccVar.charge.id;
        kycVar.refund = true;
        t1(activity, false, 0L, i, kycVar, wueVar);
    }

    public static void v1(Context context, int i, nqd nqdVar, wue wueVar) {
        kyc kycVar = new kyc();
        kycVar.title = nqdVar.title;
        kycVar.description = nqdVar.description;
        kycVar.photo = nqdVar.photo;
        ?? tLObject = new TLObject();
        kycVar.peer = tLObject;
        tLObject.peer = gg7.w1(i).C1(nqdVar.bot_id);
        kycVar.date = nqdVar.date;
        kycVar.amount = zbi.b(-nqdVar.total_amount);
        kycVar.id = nqdVar.transaction_id;
        t1(context, false, 0L, i, kycVar, wueVar);
    }

    public final void A1() {
        float f;
        View view = this.a0;
        if (view == null) {
            return;
        }
        zn0 zn0Var = this.b0;
        float f2 = 0.0f;
        if (zn0Var == null) {
            f = 0.0f;
        } else {
            f = zn0Var.e;
        }
        zn0 zn0Var2 = this.c0;
        if (zn0Var2 != null) {
            f2 = zn0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * pm.M(44.0f)));
    }

    @Override
    public final void B0() {
        boolean z;
        w1("SAVE_BEFORE");
        super.B0();
        ona onaVar = this.Y;
        if (onaVar != null && onaVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        rb9 rb9Var = this.c;
        if (rb9Var != null && this.T >= 0) {
            this.U -= rb9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        rb9 rb9Var = this.c;
        if (rb9Var != null && this.Y != null && rb9Var.getLayoutParams() != null) {
            int z = c50.z(48.0f, this.f0, -pm.M(8.0f));
            int z2 = c50.z(48.0f, this.g0, -pm.M(8.0f));
            pm.A3(this.c, 0, z, 0, z2);
            rb9 rb9Var2 = this.c;
            int i = -z;
            rb9Var2.setPadding(rb9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
            this.Y.A(i, -z2);
        }
    }

    public final void N0(ArrayList arrayList, kgf kgfVar) {
        boolean z;
        rb9 rb9Var;
        int i;
        w1("FILL_BEFORE");
        ona onaVar = this.Y;
        if (onaVar != null && onaVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        l0b v = l0b.v(this.currentAccount, false);
        aff affVar = new aff(-2);
        affVar.c = (wb) super.v0(getParentActivity());
        arrayList.add(affVar);
        arrayList.add(aff.k(this.m0));
        k61 k61Var = this.v0;
        if (k61Var != null) {
            if (getMessagesController().r4.O2.f) {
                i = 0;
            } else {
                i = 8;
            }
            k61Var.setVisibility(i);
        }
        arrayList.add(aff.E(null));
        if (getMessagesController().r4.U2.f) {
            arrayList.add(bc.i(-4, getThemedColor(ave.dk), u92.i0(rf6.M0(2131743179, null)), rf6.M0(2131743180, null)));
            arrayList.add(aff.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(aff.v(rf6.M0(2131744621, null)));
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = e2b.b;
                aff M = aff.M(e2b.class);
                M.H = (fyc) v.v.get(i2);
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(aff.q(arrayList.size(), 33));
            } else if (!v.y) {
                aff c = aff.c(-3, 2131230875, rf6.M0(2131744620, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(aff.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(aff.n(this.Z, -2));
            if (z && (rb9Var = this.c) != null) {
                rb9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(aff.m(this.k0));
        }
        w1("FILL_AFTER");
    }

    public final void U0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n2b.U0(int):void");
    }

    public final void V0(Context context) {
        if (gg7.w1(this.currentAccount).B2()) {
            rzg.b(this.currentAccount);
        } else {
            new d2b(context, this.resourceProvider).show();
        }
    }

    public final void W0(Context context) {
        new d2b(context, this.resourceProvider).show();
    }

    public final void X0() {
        l0b.v(this.currentAccount, false).r();
        i15.c1(true, gl0.a(this.currentAccount).b());
    }

    public final void Y0(aff affVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                j41.b0(this).I(2131624238, rf6.M0(2131744577, null), pm.X2(rf6.G((int) affVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                l0b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                j41.b0(this).Q(2131624012, 36, rf6.a0(null, null, 2131743291, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        eyc eycVar;
        int i;
        this.K = false;
        this.I = pm.M(238.0f);
        ona onaVar = new ona(context);
        this.Y = onaVar;
        boolean z2 = true;
        onaVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            fo5 fo5Var = this.parentLayout;
            if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
                i = 0;
            } else {
                i = pm.m;
            }
            this.f0 = i;
            this.g0 = pm.n;
        }
        this.Y.setGeometry(new g88(this, (byte) 29));
        this.Y.A(-c50.z(48.0f, this.f0, -pm.M(8.0f)), -c50.z(48.0f, this.g0, -pm.M(8.0f)));
        ona onaVar2 = this.Y;
        onaVar2.getClass();
        this.Z = new ti8((byte) 12, context, onaVar2);
        this.X = new m2b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new ti8((byte) 13, context, this);
        super.createView(context);
        d65 d65Var = this.s;
        getBaseSimpleGlass().j(d65Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new wh0(this, new l1b(d65Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.X.d;
        View view = new View(getParentActivity());
        this.a0 = view;
        view.setAlpha(0.0f);
        ona onaVar3 = this.Y;
        onaVar3.addView(this.a0, onaVar3.indexOfChild(frameLayout), g2i.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        p0b p0bVar = new p0b(this, (byte) 0);
        t43 t43Var = t43.h;
        zn0 zn0Var = new zn0(0, p0bVar, t43Var, 380L, false);
        this.b0 = zn0Var;
        this.c0 = new zn0(1, new p0b(this, (byte) 1), t43Var, 380L, false);
        this.d0 = new zn0(2, new p0b(this, (byte) 2), t43Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        zn0Var.a(z, false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new pma(this, (byte) 5));
        z1();
        cn0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(u3h.m(this.resourceProvider));
        c.r(pm.M(9.66f));
        c.s(pm.M(18.0f));
        frameLayout.setBackground(c);
        fo5 fo5Var2 = this.parentLayout;
        if (fo5Var2 != null && ((ActionBarLayout) fo5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V = frameLayout2;
        frameLayout2.setClickable(true);
        vv4 vv4Var = new vv4(context, 1, 2);
        this.W = vv4Var;
        lv4 lv4Var = vv4Var.b;
        lv4Var.z = ave.Ok;
        lv4Var.A = ave.Pk;
        lv4Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, g2i.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        q0(rf6.M0(2131743628, null), pm.I2(pm.S2(rf6.M0(2131743625, null), -1, 0, new ch1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43Var);
        ad3Var.n(350L);
        this.c.setItemAnimator(ad3Var);
        this.c.setOnItemClickListener(new t39(this, (byte) 13));
        zl4 zl4Var = new zl4(getParentActivity());
        this.l0 = zl4Var;
        this.s.addView(zl4Var, g2i.c(-1.0f, -1));
        l0b v = l0b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, pm.M(24.0f), 0, pm.M(10.0f));
        xo xoVar = new xo(getParentActivity(), false, true, false);
        this.o0 = xoVar;
        xoVar.setTypeface(pm.o());
        this.o0.setTextSize(pm.M(32.0f));
        this.o0.setGravity(17);
        bwe.U(this.o0, ave.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        ar5 ar5Var = new ar5(42.0f, this.currentAccount, this.o0);
        a79 a79Var = new a79(2131624229, pm.M(42.0f), pm.M(42.0f));
        ImageReceiver imageReceiver = ar5Var.b;
        imageReceiver.e0(a79Var);
        imageReceiver.L(2);
        ar5Var.f = false;
        ar5Var.h = -pm.M(3.0f);
        this.n0.setSpan(ar5Var, 0, 1, 33);
        this.m0.addView(this.o0, g2i.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(rf6.M0(2131742099, null));
        bwe.X(this.p0, ave.t6, this.resourceProvider);
        this.m0.addView(this.p0, g2i.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        kna knaVar = new kna((byte) 3, getParentActivity(), this);
        this.r0 = knaVar;
        frameLayout3.addView(knaVar);
        k61 k61Var = new k61(this.resourceProvider, getParentActivity(), true);
        this.s0 = k61Var;
        k61Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final n2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                n2b n2bVar = this.b;
                switch (b) {
                    case 0:
                        n2bVar.V0(context2);
                        return;
                    default:
                        n2bVar.W0(context2);
                        return;
                }
            }
        });
        this.r0.addView(this.s0, g2i.e(-1, 48, 119));
        nve nveVar = new nve((byte) 20, getParentActivity(), this);
        this.t0 = nveVar;
        frameLayout3.addView(nveVar);
        k61 k61Var2 = new k61(this.resourceProvider, getParentActivity(), true);
        this.u0 = k61Var2;
        k61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new fn2(2131231991, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) rf6.M0(2131744383, null));
        this.u0.i(spannableStringBuilder, false, true);
        this.u0.setOnClickListener(new View.OnClickListener(this) {
            public final n2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                n2b n2bVar = this.b;
                switch (b) {
                    case 0:
                        n2bVar.V0(context2);
                        return;
                    default:
                        n2bVar.W0(context2);
                        return;
                }
            }
        });
        this.t0.addView(this.u0, g2i.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        k61 k61Var3 = new k61(this.resourceProvider, getParentActivity(), true);
        this.q0 = k61Var3;
        k61Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new fn2(2131231987, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) rf6.M0(2131744440, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) {
            public final n2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                n2b n2bVar = this.b;
                switch (b) {
                    case 0:
                        n2bVar.presentFragment(new gu0(0, n2bVar.getUserConfig().e()));
                        return;
                    default:
                        n2bVar.X0();
                        return;
                }
            }
        });
        this.t0.addView(this.q0, g2i.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout3, g2i.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        k61 k61Var4 = new k61(this.resourceProvider, getParentActivity(), false);
        this.v0 = k61Var4;
        k61Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new fn2(2131231904, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) rf6.M0(2131743626, null));
        this.v0.i(spannableStringBuilder3, false, true);
        this.v0.setOnClickListener(new View.OnClickListener(this) {
            public final n2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                n2b n2bVar = this.b;
                switch (b) {
                    case 0:
                        n2bVar.presentFragment(new gu0(0, n2bVar.getUserConfig().e()));
                        return;
                    default:
                        n2bVar.X0();
                        return;
                }
            }
        });
        this.m0.addView(this.v0, g2i.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        zb zbVar = this.y0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        qu0.g(this.currentAccount).r(getUserConfig().e());
        rrd h = qu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (eycVar = h.status) == null || !zbi.c(eycVar.overall_revenue)) {
            z2 = false;
        }
        y1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.B3;
        int i4 = ws7.G3;
        int i5 = ws7.F3;
        if (i == i5 || i == i4 || i == i3) {
            w1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            B0();
            zb zbVar = this.y0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            o0();
        } else if (i == i5) {
            l0b v = l0b.v(this.currentAccount, false);
            if (this.w0 != v.K(0)) {
                this.w0 = v.K(0);
                B0();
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
        } else if (i == ws7.E3) {
            x1();
        } else if (i == ws7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ona onaVar = this.Y;
        if (onaVar == null || motionEvent == null || onaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void o0() {
        ona onaVar;
        w1("RESTORE_BEFORE");
        super.o0();
        if (this.i0 && (onaVar = this.Y) != null && this.e0 != -1) {
            onaVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.B3);
        ws7.f(this.currentAccount).b(this, ws7.E3);
        ws7.f(this.currentAccount).b(this, ws7.F3);
        ws7.f(this.currentAccount).b(this, ws7.G3);
        ws7.f(this.currentAccount).b(this, ws7.I3);
        l0b.v(this.currentAccount, false).Q(true);
        l0b.v(this.currentAccount, false).P();
        l0b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        rb9 rb9Var = this.c;
        if (rb9Var != null) {
            rb9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.B3);
        ws7.f(this.currentAccount).n(this, ws7.E3);
        ws7.f(this.currentAccount).n(this, ws7.F3);
        ws7.f(this.currentAccount).n(this, ws7.G3);
        ws7.f(this.currentAccount).n(this, ws7.I3);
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
        vv4 vv4Var = this.W;
        if (vv4Var != null) {
            vv4Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        vv4 vv4Var = this.W;
        if (vv4Var != null) {
            vv4Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override
    public final void p0() {
        this.s.addView(this.Y, g2i.c(-1.0f, -1));
        this.Y.v(this.c, new p0b(this, (byte) 3));
        ona onaVar = this.Y;
        m2b m2bVar = this.X;
        onaVar.y(m2bVar, m2bVar.b, new qba((byte) 21));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(g2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override
    public final vb9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new un8(this, (byte) 26), getResourceProvider(), (byte) 5);
        this.y0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final l86 s0(Context context) {
        ona onaVar = this.Y;
        onaVar.getClass();
        return new wf2((Object) onaVar, (byte) 5);
    }

    @Override
    public final gya t0() {
        return new t1b(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final View v0(Context context) {
        throw null;
    }

    public final void w1(String str) {
        boolean z;
        int top;
        if (this.Y != null) {
            StringBuilder p = qp8.p("Stars event=", str, " row=");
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
            ti8 ti8Var = this.Z;
            int i = 0;
            if (ti8Var != null && ti8Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            ti8 ti8Var2 = this.Z;
            if (ti8Var2 == null) {
                top = 0;
            } else {
                top = ti8Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            ti8 ti8Var3 = this.Z;
            if (ti8Var3 != null) {
                i = ti8Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            ona onaVar = this.Y;
            if (!onaVar.a) {
                return;
            }
            onaVar.b = Math.max(onaVar.b, 30);
            onaVar.f(str, null, 0, 0, true);
        }
    }

    @Override
    public final float x0() {
        rb9 rb9Var = this.c;
        if (rb9Var == null) {
            return 0.0f;
        }
        return rb9Var.getY();
    }

    public final void x1() {
        int i;
        eyc eycVar;
        boolean z = false;
        l0b v = l0b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        k61 k61Var = this.s0;
        if (v.m().amount > 0) {
            i = 2131744568;
        } else {
            i = 2131744569;
        }
        k61Var.i(rf6.M0(i, null), true, true);
        rrd h = qu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (eycVar = h.status) != null && zbi.c(eycVar.overall_revenue)) {
            z = true;
        }
        y1(z, true);
    }

    @Override
    public final View y0() {
        return this.Y;
    }

    public final void y1(final boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        this.x0 = z;
        kna knaVar = this.r0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            knaVar.setVisibility(0);
            this.t0.setVisibility(0);
            ViewPropertyAnimator animate = this.r0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final n2b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    n2b n2bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                n2bVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                n2bVar.t0.setVisibility(8);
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
                public final n2b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    n2b n2bVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                n2bVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                n2bVar.t0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        knaVar.animate().cancel();
        this.t0.animate().cancel();
        nve nveVar = this.t0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        nveVar.setAlpha(f);
        kna knaVar2 = this.r0;
        if (z) {
            f3 = 0.0f;
        }
        knaVar2.setAlpha(f3);
        nve nveVar2 = this.t0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        nveVar2.setVisibility(i);
        kna knaVar3 = this.r0;
        if (z) {
            i2 = 8;
        }
        knaVar3.setVisibility(i2);
    }

    @Override
    public final void z0(boolean z) {
        zn0 zn0Var = this.d0;
        if (zn0Var != null && zn0Var.f != z) {
            zn0Var.a(z, true);
        }
    }

    public final void z1() {
        if (this.a0 == null) {
            return;
        }
        int M = pm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        A1();
    }
}
