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
public final class fhb extends yb5 implements r18 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public m15 W;
    public ehb X;
    public e2b Y;
    public l69 Z;
    public View a0;
    public fo0 b0;
    public fo0 c0;
    public fo0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public l69 k0;
    public jr4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public ko o0;
    public TextView p0;
    public f71 q0;
    public la6 r0;
    public f71 s0;
    public y6c t0;
    public f71 u0;
    public f71 v0;
    public boolean w0;
    public boolean x0;
    public zb y0;
    public int e0 = -1;
    public final ibb j0 = new ibb(this, (byte) 3);

    public fhb() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        mq2[] mq2VarArr;
        axc c;
        if (z && (charSequence instanceof Spanned)) {
            for (mq2 mq2Var : (mq2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), mq2.class)) {
                Drawable drawable = mq2Var.c;
                if (drawable != null && !(drawable instanceof axc) && (c = axc.c(a.b.getResources(), 2131231971, null)) != null) {
                    c.setBounds(mq2Var.c.getBounds());
                    mq2Var.c = c;
                    mq2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(q1c q1cVar, int i, TL_stars.StarGift starGift, f6c f6cVar) {
        CharSequence K;
        CharSequence concat;
        TextView textView = (TextView) ((n1c) q1cVar.g(on6.M0(2131750227, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        xm6 xm6Var = new xm6(textView, cm.M(90.0f), 0, f6cVar);
        xm6Var.a(j6c.p1(0.21f, textView.getPaint().getColor()), j6c.p1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(xm6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (!starGift.sold_out) {
            final afb v = afb.v(i, false);
            final long j = starGift.id;
            final nx9 nx9Var = new nx9(textView, (byte) 13);
            final boolean[] zArr = {false};
            final r18[] r18VarArr = {new r18() {
                @Override
                public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                    int i4;
                    afb afbVar;
                    TL_stars.StarGift G;
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0] && i2 == (i4 = v18.I3) && (G = (afbVar = afb.this).G(j)) != null) {
                        zArr2[0] = true;
                        v18.f(afbVar.a).n(r18VarArr[0], i4);
                        nx9Var.a(G);
                    }
                }
            }};
            int i2 = v.a;
            v18 f = v18.f(i2);
            r18 r18Var = r18VarArr[0];
            int i3 = v18.I3;
            f.a(r18Var, i3);
            TL_stars.StarGift G = v.G(j);
            if (G != null) {
                zArr[0] = true;
                v18.f(i2).n(r18VarArr[0], i3);
                nx9Var.a(G);
                return;
            }
            return;
        }
        boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
        int i4 = starGift.availability_remains;
        if (z) {
            if (i4 <= 0) {
                concat = on6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
            } else {
                concat = on6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(on6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
            }
            textView.setText(concat);
            return;
        }
        int i5 = starGift.availability_total;
        if (i4 <= 0) {
            K = on6.H(',', "Gift2Availability2ValueNone", i5);
        } else {
            K = on6.K("Gift2Availability4Value", i4, ',', on6.E(i5, ','));
        }
        textView.setText(K);
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new igb(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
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
                spannableStringBuilder.append((CharSequence) str.concat(on6.E(Math.abs(starsAmount.amount / 1000000000), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(on6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(on6.E(Math.abs(j3), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(on6.E(Math.abs(j2), c)));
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
                spannableStringBuilder.append((CharSequence) str.concat(on6.E(Math.abs(j2), c)));
                return spannableStringBuilder;
            } else {
                if (z) {
                    str = "-";
                }
                spannableStringBuilder.append((CharSequence) (str + cm.p0((int) Math.abs(j2), 0)));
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
            spannableStringBuilder.append((CharSequence) str.concat(on6.E(Math.abs(j2), ',')));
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) on6.M0(2131744608, null));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) on6.H(',', "Stars", (int) j));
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
        return str.concat(on6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (starsTransaction.stargift_drop_original_details) {
            return on6.M0(2131744456, null);
        }
        if (starsTransaction.posts_search) {
            return on6.M0(2131744460, null);
        }
        if (starsTransaction.premium_gift) {
            return on6.M0(2131744459, null);
        }
        if (starsTransaction.phonegroup_message) {
            if (starsTransaction.reaction) {
                i5 = 2131744468;
            } else {
                i5 = 2131744469;
            }
            return on6.M0(i5, null);
        } else if (starsTransaction.paid_message) {
            return on6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        } else {
            if (starsTransaction.floodskip) {
                return on6.M0(2131744483, null);
            }
            if (!starsTransaction.extended_media.isEmpty()) {
                return on6.M0(2131744728, null);
            }
            TL_stars.StarsAmount starsAmount = starsTransaction.amount;
            int i6 = starsTransaction.flags;
            if ((131072 & i6) == 0 && (65536 & i6) != 0) {
                return on6.a0(null, null, 2131744685, fc.R0(starsTransaction.starref_commission_permille));
            }
            if (starsTransaction.stargift != null) {
                if (starsTransaction.stargift_prepaid_upgrade) {
                    return on6.M0(2131749843, null);
                }
                boolean z2 = starsTransaction.refund;
                boolean z3 = starsTransaction.stargift_auction_bid;
                if (z2) {
                    if (z3) {
                        i4 = 2131749842;
                    } else if (starsAmount.amount > 0) {
                        if (starsTransaction.stargift_upgrade) {
                            i4 = 2131749839;
                        } else {
                            i4 = 2131749840;
                        }
                    } else {
                        i4 = 2131749841;
                    }
                    return on6.M0(i4, null);
                }
                if (z3) {
                    i3 = 2131749845;
                } else if (starsAmount.amount > 0) {
                    i3 = 2131749844;
                } else if (starsTransaction.stargift_upgrade) {
                    i3 = 2131749836;
                } else {
                    i3 = 2131749837;
                }
                return on6.M0(i3, null);
            }
            if (starsTransaction.subscription) {
                int i7 = starsTransaction.subscription_period;
                if (i7 == 2592000) {
                    return on6.M0(2131744687, null);
                }
                if (i7 == 300) {
                    return "5-minute subscription fee";
                }
                if (i7 == 60) {
                    return "Minute subscription fee";
                }
            }
            if ((i6 & 8192) != 0) {
                return on6.M0(2131744617, null);
            }
            if (starsTransaction.gift) {
                int i8 = 2131744626;
                if (starsTransaction.sent_by != null) {
                    if (muc.D(ep7.s1(i).X1(Long.valueOf(gl3.n(starsTransaction.sent_by))))) {
                        i8 = 2131744625;
                    }
                    return on6.M0(i8, null);
                }
                return on6.M0(2131744626, null);
            }
            String str = starsTransaction.title;
            if (str != null) {
                return str;
            }
            long n = gl3.n(starsTransaction.peer.peer);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            if (i9 != 0) {
                int i10 = ztc.w0;
                if (i9 >= 0) {
                    return muc.r(ep7.s1(i10).X1(Long.valueOf(n)));
                }
                TLRPC.Chat M0 = ep7.s1(i10).M0(Long.valueOf(-n));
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
                        i2 = 2131744475;
                        return on6.M0(i2, null);
                    }
                }
                i2 = 2131744445;
                return on6.M0(i2, null);
            } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                return on6.M0(2131744485, null);
            } else {
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                    return on6.M0(2131744486, null);
                }
                return on6.M0(2131744447, null);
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
        mq2 mq2Var = new mq2(2131231059, 0);
        mq2Var.d = false;
        mq2Var.r = 0.0f;
        mq2Var.s = f2;
        mq2Var.K = f3;
        mq2Var.L = f;
        mq2Var.M = f;
        spannableString.setSpan(mq2Var, 0, spannableString.length() - 1, 33);
        cm.L2(spannableStringBuilder, "💎", "💎️");
        cm.L2(spannableStringBuilder, "💎", "💎 ");
        cm.L2(spannableStringBuilder, spannableString, "💎");
        cm.L2(spannableStringBuilder, "XTR", "XTR ");
        cm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(CharSequence charSequence) {
        return c1(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder c1(CharSequence charSequence, float f, mq2[] mq2VarArr) {
        return g1(false, charSequence, f, mq2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder e1(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return f1(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, mq2[] mq2VarArr) {
        return g1(z, charSequence, f, mq2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, mq2[] mq2VarArr, float f2, float f3) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        mq2 mq2Var;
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
        if (mq2VarArr == null || (mq2Var = mq2VarArr[0]) == null) {
            if (z) {
                i = 2131231970;
            } else {
                i = 2131232321;
            }
            mq2Var = new mq2(i, 0);
            if (mq2VarArr != null) {
                mq2VarArr[0] = mq2Var;
            }
        }
        mq2Var.r = 0.0f;
        mq2Var.s = f2;
        mq2Var.K = f3;
        if (z) {
            mq2Var.d = false;
            float f4 = f * 0.2f;
            mq2Var.L = f4;
            mq2Var.M = f4;
        } else {
            mq2Var.L = f;
            mq2Var.M = f;
        }
        spannableString.setSpan(mq2Var, 0, spannableString.length() - 1, 33);
        cm.L2(spannableStringBuilder, "⭐", "⭐️");
        cm.L2(spannableStringBuilder, "⭐", "⭐ ");
        cm.L2(spannableStringBuilder, spannableString, "⭐");
        cm.L2(spannableStringBuilder, "XTR", "XTR ");
        cm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, mq2[] mq2VarArr) {
        mq2 mq2Var;
        int i;
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (mq2VarArr == null || (mq2Var = mq2VarArr[0]) == null) {
            if (z) {
                i = 2131231970;
            } else {
                i = 2131232321;
            }
            mq2Var = new mq2(i, 0);
            if (z) {
                f = 0.222f;
            } else {
                f = 1.13f;
            }
            mq2Var.L = f;
            mq2Var.M = f;
        }
        if (z) {
            mq2Var.d = false;
        }
        if (mq2VarArr != null) {
            mq2VarArr[0] = mq2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(mq2Var, 0, spannableString.length() - 1, 33);
        cm.L2(spannableStringBuilder, "⭐", "⭐️");
        cm.L2(spannableStringBuilder, "⭐", "⭐ ");
        cm.L2(spannableStringBuilder, spannableString, "⭐");
        cm.L2(spannableStringBuilder, "XTR", "XTR ");
        cm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(TL_stars.StarsAmount starsAmount, String str, mq2[] mq2VarArr) {
        return j1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, mq2VarArr);
    }

    public static android.text.SpannableStringBuilder j1(boolean r5, java.lang.CharSequence r6, float r7, defpackage.mq2[] r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fhb.j1(boolean, java.lang.CharSequence, float, mq2[]):android.text.SpannableStringBuilder");
    }

    public static wfb k1(xf0 xf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        int i;
        int i2 = imageReceiver.d;
        final np3 np3Var = new np3(z, i2, str, imageReceiver, new boolean[1]);
        np3Var.run();
        v18 f = v18.f(i2);
        if (z) {
            i = v18.a3;
        } else {
            i = v18.Z2;
        }
        return new wfb(f.h(xf0Var, i, new yvc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                np3 np3Var2 = np3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        np3Var2.run();
                        return;
                    default:
                        np3Var2.run();
                        return;
                }
            }
        }), v18.f(i2).h(xf0Var, v18.A0, new yvc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                np3 np3Var2 = np3Var;
                Object[] objArr = (Object[]) obj;
                switch (b) {
                    case 0:
                        np3Var2.run();
                        return;
                    default:
                        np3Var2.run();
                        return;
                }
            }
        }), (byte) 0);
    }

    public static void l1(xf0 xf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 1000) {
            str = "2⃣";
        } else if (j < 2500) {
            str = "3⃣";
        } else {
            str = "4⃣";
        }
        k1(xf0Var, imageReceiver, str, false);
    }

    public static void m1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = kj4.x(document.thumbs, i, false, null, false);
        imageReceiver.Y(qy5.b(document), nk4.o(i, i, "_"), qy5.c(x, document), nk4.o(i, i, "_"), av3.d(document.thumbs, j6c.U6, 0.35f, false), 0L, null, null, 0);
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

    public static wfb o1(xf0 xf0Var, ImageReceiver imageReceiver, int i) {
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
        return k1(xf0Var, imageReceiver, str, false);
    }

    public static void p1(xf0 xf0Var, ImageReceiver imageReceiver, long j) {
        String str;
        if (j <= 10000000000L) {
            str = "2⃣";
        } else if (j <= 50000000000L) {
            str = "1⃣";
        } else {
            str = "3⃣";
        }
        k1(xf0Var, imageReceiver, str, true);
    }

    public static void q1(Context context, int i, long j, TL_stories.Boost boost, f6c f6cVar) {
        int i2;
        if (context == null) {
            return;
        }
        jz0 i3 = le9.i(1, f6cVar, context, false);
        LinearLayout k = le9.k(context, 1);
        k.setPadding(0, cm.M(20.0f), 0, cm.M(4.0f));
        k.setClipChildren(false);
        k.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        k.addView(frameLayout, zdf.t(-1, 150, 7, 0, 0, 0, 10));
        lgb lgbVar = new lgb(context, 70, 0);
        frameLayout.addView(lgbVar, zdf.c(-1.0f, -1));
        m15 m15Var = new m15(context, 1, 2);
        b15 b15Var = m15Var.b;
        b15Var.z = j6c.Ok;
        b15Var.A = j6c.Pk;
        b15Var.b();
        m15Var.setStarParticlesView(lgbVar);
        frameLayout.addView(m15Var, zdf.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        m15Var.setPaused(false);
        TextView textView = new TextView(context);
        nk4.w(textView, j6c.d5, f6cVar, 1, 20.0f);
        textView.setGravity(17);
        jz0[] jz0VarArr = new jz0[1];
        textView.setText(on6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = wz8.m(k, textView, zdf.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(j6c.Y(cm.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(cm.M(4.0f), 0, cm.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(cm.o());
        int i4 = boost.multiplier;
        if (i4 == 0) {
            i4 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(on6.H(' ', "BoostingBoostsCount", i4)));
        mq2 mq2Var = new mq2(2131231940, 2);
        mq2Var.r = 0.0f;
        mq2Var.s = cm.M(0.66f);
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        k.addView(m, zdf.t(-2, 20, 17, 20, 4, 20, 4));
        q1c q1cVar = new q1c(context, f6cVar);
        q1cVar.o(on6.M0(2131753614, null), i, j, new ifb(jz0VarArr, j, (byte) 6));
        q1cVar.g(on6.M0(2131753613, null), on6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = on6.M0(2131753602, null);
            String M02 = on6.M0(2131753601, null);
            i2 = 1;
            exa exaVar = new exa(jz0VarArr, j, boost, (byte) 3);
            jz0VarArr = jz0VarArr;
            q1cVar.j(M0, M02, exaVar);
        } else {
            i2 = 1;
        }
        String M03 = on6.M0(2131753649, null);
        String format = on6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = on6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        q1cVar.g(M03, on6.a0(null, null, 2131742202, objArr), null, null);
        String M04 = on6.M0(2131753594, null);
        String format3 = on6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = on6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        q1cVar.g(M04, on6.a0(null, null, 2131742202, objArr2), null, null);
        k.addView(q1cVar, zdf.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        mi6 mi6Var = new mi6(context, f6cVar);
        m7c.X(mi6Var, j6c.t6, f6cVar);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        mi6Var.setTextSize(i2, 14.0f);
        mi6Var.setText(cm.Q2(on6.M0(2131744450, null), -1, 0, new di1(context, (byte) 17), null));
        mi6Var.setGravity(17);
        k.addView(mi6Var, zdf.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        f71 f71Var = new f71(f6cVar, context, true);
        f71Var.i(on6.M0(2131747437, null), false, true);
        f71Var.setOnClickListener(new g5(jz0VarArr, (byte) 5));
        k.addView(f71Var, zdf.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        i3.Q = k;
        jz0VarArr[0] = i3;
        i3.U0 = false;
        i3.D();
        e S = LaunchActivity.S();
        if (!cm.R1() && !cm.v1(S)) {
            jz0VarArr[0].T(S);
        }
        m15Var.setPaused(false);
        jz0VarArr[0].show();
        jz0VarArr[0].m(new ibb(m15Var, (byte) 4));
    }

    public static dla r1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, rvc rvcVar, f6c f6cVar) {
        jk resellAmount;
        kk kkVar = kk.a;
        if (tL_starGiftUnique == null) {
            resellAmount = jk.h(ep7.s1(i).q4.o.f(), kkVar);
        } else if (tL_starGiftUnique.resale_ton_only) {
            resellAmount = tL_starGiftUnique.getResellAmount(kk.b);
        } else {
            resellAmount = tL_starGiftUnique.getResellAmount(kkVar);
        }
        dla dlaVar = new dla(context, f6cVar, i, resellAmount, new tv9(rvcVar, r8, (byte) 16));
        dla[] dlaVarArr = {dlaVar};
        dlaVar.show();
        return dlaVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final rvc rvcVar, f6c f6cVar) {
        int i;
        int i2;
        CharSequence l;
        jz0[] jz0VarArr;
        long j2;
        boolean z2 = false;
        jz0 i3 = le9.i(1, f6cVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(cm.o());
        f71 f71Var = null;
        textView.setText(on6.M0(2131747338, null));
        textView.setTextSize(1, 20.0f);
        int i4 = j6c.A6;
        m7c.X(textView, i4, f6cVar);
        linearLayout.addView(textView, zdf.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        l98 l98Var = new l98(context, f6cVar);
        l98Var.setForceForceUseCenter(true);
        l98Var.setText(on6.M0(2131747339, null));
        l98Var.setLeftPadding(cm.M(36.0f));
        m7c.X(editTextBoldCursor, i4, f6cVar);
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = cm.M(16.0f);
        editTextBoldCursor.setPadding(cm.M(6.0f), M, M, M);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        m7c.C(editTextBoldCursor, j6c.fg, f6cVar);
        m7c.l(editTextBoldCursor, 36, j6c.gg, f6cVar);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i);
        editTextBoldCursor.setOnFocusChangeListener(new ov0(l98Var, editTextBoldCursor, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232790);
        linearLayout2.addView(imageView, zdf.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, zdf.p(-1, -2, 1.0f, 119));
        l98Var.e(editTextBoldCursor);
        l98Var.addView(linearLayout2, zdf.e(-1, -2, 48));
        linearLayout.addView(l98Var, zdf.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        m7c.X(textView2, j6c.u6, null);
        l98Var.addView(textView2, zdf.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        mi6 mi6Var = new mi6(context, null);
        mi6Var.setText(cm.G2(cm.Q2(on6.M0(2131747341, null), -1, 0, new di1(context, (byte) 18), null), true));
        mi6Var.setTextSize(1, 12.0f);
        m7c.X(mi6Var, j6c.t6, f6cVar);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        linearLayout.addView(mi6Var, zdf.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final f71 f = cyb.f(24, f6cVar, context, true);
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0) {
            i2 = 2131747337;
        } else {
            i2 = 2131747343;
        }
        f.i(on6.M0(i2, null), false, true);
        linearLayout.addView(f, zdf.o(-1, 48));
        if (i5 > 0 && z) {
            f71 f2 = cyb.f(24, f6cVar, context, false);
            f2.i(on6.M0(2131747342, null), false, false);
            linearLayout.addView(f2, zdf.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            f71Var = f2;
        }
        i3.Q = linearLayout;
        final jz0[] jz0VarArr2 = {i3};
        if (i5 <= 0) {
            l = "";
        } else {
            l = Long.toString(j);
        }
        editTextBoldCursor.setText(l);
        editTextBoldCursor.addTextChangedListener(new jgb(editTextBoldCursor, l98Var, j, z, f, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView3, int i6, KeyEvent keyEvent) {
                if (i6 != 5) {
                    return false;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return true;
                }
                zArr2[0] = true;
                f.setLoading(true);
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                rvcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new rfb(editTextBoldCursor2, jz0VarArr2, (byte) 1));
                return true;
            }
        });
        pfb pfbVar = new pfb(zArr, rvcVar, editTextBoldCursor, f, jz0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        f.setOnClickListener(pfbVar);
        if (f71Var != null) {
            f71 f71Var2 = f71Var;
            pfb pfbVar2 = new pfb(zArr, rvcVar, f71Var2, editTextBoldCursor2, jz0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            jz0VarArr = jz0VarArr2;
            f71Var2.setOnClickListener(pfbVar2);
        } else {
            jz0VarArr = jz0VarArr2;
        }
        jz0VarArr[0].D();
        jz0VarArr[0].setOnDismissListener(new vl4(editTextBoldCursor2, (byte) 3));
        jz0VarArr[0].show();
        e Q = LaunchActivity.Q();
        if (Q instanceof zw1) {
            z2 = ((zw1) Q).ia();
        }
        rfb rfbVar = new rfb(jz0VarArr, editTextBoldCursor2);
        if (z2) {
            j2 = 200;
        } else {
            j2 = 80;
        }
        cm.g3(rfbVar, j2);
    }

    public static defpackage.jz0 t1(final android.content.Context r61, final boolean r62, final long r63, final int r65, final org.telegram.tgnet.tl.TL_stars.StarsTransaction r66, final defpackage.f6c r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fhb.t1(android.content.Context, boolean, long, int, org.telegram.tgnet.tl.TL_stars$StarsTransaction, f6c):jz0");
    }

    public static void u1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, f6c f6cVar) {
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
        t1(activity, false, 0L, i, starsTransaction, f6cVar);
    }

    public static void v1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, f6c f6cVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = ep7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        t1(context, false, 0L, i, starsTransaction, f6cVar);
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
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * cm.M(44.0f)));
    }

    @Override
    public final void C0() {
        boolean z;
        w1("SAVE_BEFORE");
        super.C0();
        e2b e2bVar = this.Y;
        if (e2bVar != null && e2bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        bn9 bn9Var = this.c;
        if (bn9Var != null && this.T >= 0) {
            this.U -= bn9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        bn9 bn9Var = this.c;
        if (bn9Var != null && this.Y != null && bn9Var.getLayoutParams() != null) {
            int z = y40.z(48.0f, this.f0, -cm.M(8.0f));
            int z2 = y40.z(48.0f, this.g0, -cm.M(8.0f));
            cm.y3(this.c, 0, z, 0, z2);
            bn9 bn9Var2 = this.c;
            int i = -z;
            bn9Var2.setPadding(bn9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
            this.Y.A(i, -z2);
        }
    }

    public final void N0(ArrayList arrayList, ksc kscVar) {
        boolean z;
        bn9 bn9Var;
        int i;
        w1("FILL_BEFORE");
        e2b e2bVar = this.Y;
        if (e2bVar != null && e2bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        afb v = afb.v(this.currentAccount, false);
        zqc zqcVar = new zqc(-2);
        zqcVar.c = (wb) super.v0(getParentActivity());
        arrayList.add(zqcVar);
        arrayList.add(zqc.k(this.m0));
        f71 f71Var = this.v0;
        if (f71Var != null) {
            if (getMessagesController().q4.G2.f) {
                i = 0;
            } else {
                i = 8;
            }
            f71Var.setVisibility(i);
        }
        arrayList.add(zqc.E(null));
        if (getMessagesController().q4.M2.f) {
            arrayList.add(bc.i(-4, getThemedColor(j6c.dk), ic2.i0(on6.M0(2131743288, null)), on6.M0(2131743289, null)));
            arrayList.add(zqc.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(zqc.v(on6.M0(2131744727, null)));
            for (int i2 = 0; i2 < v.v.size(); i2++) {
                int i3 = wgb.b;
                zqc M = zqc.M(wgb.class);
                M.H = (TL_stars.StarsSubscription) v.v.get(i2);
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(zqc.q(arrayList.size(), 33));
            } else if (!v.y) {
                zqc c = zqc.c(-3, 2131230874, on6.M0(2131744726, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(zqc.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(zqc.n(this.Z, -2));
            if (z && (bn9Var = this.c) != null) {
                bn9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(zqc.m(this.k0));
        }
        w1("FILL_AFTER");
    }

    public final void U0(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fhb.U0(int):void");
    }

    public final void V0(Context context) {
        if (ep7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new vgb(context, this.resourceProvider).show();
        }
    }

    public final void W0(Context context) {
        new vgb(context, this.resourceProvider).show();
    }

    public final void X0() {
        afb.v(this.currentAccount, false).r();
        y65.b1(true, kl0.a(this.currentAccount).b());
    }

    public final void Y0(zqc zqcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                d51.b0(this).I(2131624237, on6.M0(2131744683, null), cm.V2(on6.G((int) zqcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                afb.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                d51.b0(this).Q(2131624012, 36, on6.a0(null, null, 2131743400, str)).j();
            }
        }
    }

    @Override
    public final View createView(final Context context) {
        boolean z;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i;
        this.K = false;
        this.I = cm.M(238.0f);
        e2b e2bVar = new e2b(context);
        this.Y = e2bVar;
        boolean z2 = true;
        e2bVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            aw5 aw5Var = this.parentLayout;
            if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
                i = 0;
            } else {
                i = cm.m;
            }
            this.f0 = i;
            this.g0 = cm.n;
        }
        this.Y.setGeometry(new kf8(this, (byte) 27));
        this.Y.A(-y40.z(48.0f, this.f0, -cm.M(8.0f)), -y40.z(48.0f, this.g0, -cm.M(8.0f)));
        e2b e2bVar2 = this.Y;
        e2bVar2.getClass();
        this.Z = new l69((byte) 9, context, e2bVar2);
        this.X = new ehb(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new l69((byte) 10, context, this);
        super.createView(context);
        xb5 xb5Var = this.s;
        getBaseSimpleGlass().j(xb5Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new yh0(this, new agb(xb5Var, (byte) 0), (byte) 9);
        FrameLayout frameLayout = this.X.d;
        View view = new View(getParentActivity());
        this.a0 = view;
        view.setAlpha(0.0f);
        e2b e2bVar3 = this.Y;
        e2bVar3.addView(this.a0, e2bVar3.indexOfChild(frameLayout), zdf.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        efb efbVar = new efb(this, (byte) 0);
        i83 i83Var = i83.h;
        fo0 fo0Var = new fo0(0, efbVar, i83Var, 380L, false);
        this.b0 = fo0Var;
        this.c0 = new fo0(1, new efb(this, (byte) 1), i83Var, 380L, false);
        this.d0 = new fo0(2, new efb(this, (byte) 2), i83Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.K()) {
            z = false;
        } else {
            z = true;
        }
        fo0Var.a(z, false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new kgb(this, (byte) 0));
        z1();
        hn0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(pfe.l(this.resourceProvider));
        c.r(cm.M(9.66f));
        c.s(cm.M(18.0f));
        frameLayout.setBackground(c);
        aw5 aw5Var2 = this.parentLayout;
        if (aw5Var2 != null && ((ActionBarLayout) aw5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.V = frameLayout2;
        frameLayout2.setClickable(true);
        m15 m15Var = new m15(context, 1, 2);
        this.W = m15Var;
        b15 b15Var = m15Var.b;
        b15Var.z = j6c.Ok;
        b15Var.A = j6c.Pk;
        b15Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, zdf.d(190, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        q0(on6.M0(2131743735, null), cm.G2(cm.Q2(on6.M0(2131743732, null), -1, 0, new di1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83Var);
        pg3Var.n(350L);
        this.c.setItemAnimator(pg3Var);
        this.c.setOnItemClickListener(new fj9(this, (byte) 12));
        jr4 jr4Var = new jr4(getParentActivity());
        this.l0 = jr4Var;
        this.s.addView(jr4Var, zdf.c(-1.0f, -1));
        afb v = afb.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, cm.M(24.0f), 0, cm.M(10.0f));
        ko koVar = new ko(getParentActivity(), false, true, false);
        this.o0 = koVar;
        koVar.setTypeface(cm.o());
        this.o0.setTextSize(cm.M(32.0f));
        this.o0.setGravity(17);
        m7c.U(this.o0, j6c.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        xy5 xy5Var = new xy5(42.0f, this.currentAccount, this.o0);
        bi9 bi9Var = new bi9(2131624228, cm.M(42.0f), cm.M(42.0f));
        ImageReceiver imageReceiver = xy5Var.b;
        imageReceiver.f0(bi9Var);
        imageReceiver.L(2);
        xy5Var.f = false;
        xy5Var.h = -cm.M(3.0f);
        this.n0.setSpan(xy5Var, 0, 1, 33);
        this.m0.addView(this.o0, zdf.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(on6.M0(2131742209, null));
        m7c.X(this.p0, j6c.t6, this.resourceProvider);
        this.m0.addView(this.p0, zdf.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout3 = new FrameLayout(getParentActivity());
        la6 la6Var = new la6((byte) 28, getParentActivity(), this);
        this.r0 = la6Var;
        frameLayout3.addView(la6Var);
        f71 f71Var = new f71(this.resourceProvider, getParentActivity(), true);
        this.s0 = f71Var;
        f71Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) {
            public final fhb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                fhb fhbVar = this.b;
                switch (b) {
                    case 0:
                        fhbVar.V0(context2);
                        return;
                    default:
                        fhbVar.W0(context2);
                        return;
                }
            }
        });
        this.r0.addView(this.s0, zdf.e(-1, 48, 119));
        y6c y6cVar = new y6c((byte) 19, getParentActivity(), this);
        this.t0 = y6cVar;
        frameLayout3.addView(y6cVar);
        f71 f71Var2 = new f71(this.resourceProvider, getParentActivity(), true);
        this.u0 = f71Var2;
        f71Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new mq2(2131231990, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) on6.M0(2131744489, null));
        this.u0.i(spannableStringBuilder, false, true);
        this.u0.setOnClickListener(new View.OnClickListener(this) {
            public final fhb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r3;
                Context context2 = context;
                fhb fhbVar = this.b;
                switch (b) {
                    case 0:
                        fhbVar.V0(context2);
                        return;
                    default:
                        fhbVar.W0(context2);
                        return;
                }
            }
        });
        this.t0.addView(this.u0, zdf.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        f71 f71Var3 = new f71(this.resourceProvider, getParentActivity(), true);
        this.q0 = f71Var3;
        f71Var3.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new mq2(2131231986, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) on6.M0(2131744546, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) {
            public final fhb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                fhb fhbVar = this.b;
                switch (b) {
                    case 0:
                        fhbVar.presentFragment(new xu0(0, fhbVar.getUserConfig().e()));
                        return;
                    default:
                        fhbVar.X0();
                        return;
                }
            }
        });
        this.t0.addView(this.q0, zdf.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout3, zdf.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        f71 f71Var4 = new f71(this.resourceProvider, getParentActivity(), false);
        this.v0 = f71Var4;
        f71Var4.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new mq2(2131231903, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) on6.M0(2131743733, null));
        this.v0.i(spannableStringBuilder3, false, true);
        this.v0.setOnClickListener(new View.OnClickListener(this) {
            public final fhb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                fhb fhbVar = this.b;
                switch (b) {
                    case 0:
                        fhbVar.presentFragment(new xu0(0, fhbVar.getUserConfig().e()));
                        return;
                    default:
                        fhbVar.X0();
                        return;
                }
            }
        });
        this.m0.addView(this.v0, zdf.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        zb zbVar = this.y0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        hv0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = hv0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (v.m().amount <= 0 || h == null || (tL_starsRevenueStatus = h.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
            z2 = false;
        }
        y1(z2, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.y3;
        int i4 = v18.D3;
        int i5 = v18.C3;
        if (i == i5 || i == i4 || i == i3) {
            w1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            C0();
            zb zbVar = this.y0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            o0();
        } else if (i == i5) {
            afb v = afb.v(this.currentAccount, false);
            if (this.w0 != v.K(0)) {
                this.w0 = v.K(0);
                C0();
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
        } else if (i == v18.B3) {
            x1();
        } else if (i == v18.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        e2b e2bVar = this.Y;
        if (e2bVar == null || motionEvent == null || e2bVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void o0() {
        e2b e2bVar;
        w1("RESTORE_BEFORE");
        super.o0();
        if (this.i0 && (e2bVar = this.Y) != null && this.e0 != -1) {
            e2bVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.y3);
        v18.f(this.currentAccount).b(this, v18.B3);
        v18.f(this.currentAccount).b(this, v18.C3);
        v18.f(this.currentAccount).b(this, v18.D3);
        v18.f(this.currentAccount).b(this, v18.F3);
        afb.v(this.currentAccount, false).Q(true);
        afb.v(this.currentAccount, false).P();
        afb.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        bn9 bn9Var = this.c;
        if (bn9Var != null) {
            bn9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.y3);
        v18.f(this.currentAccount).n(this, v18.B3);
        v18.f(this.currentAccount).n(this, v18.C3);
        v18.f(this.currentAccount).n(this, v18.D3);
        v18.f(this.currentAccount).n(this, v18.F3);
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
        m15 m15Var = this.W;
        if (m15Var != null) {
            m15Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        m15 m15Var = this.W;
        if (m15Var != null) {
            m15Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override
    public final void p0() {
        this.s.addView(this.Y, zdf.c(-1.0f, -1));
        this.Y.v(this.c, new efb(this, (byte) 3));
        e2b e2bVar = this.Y;
        ehb ehbVar = this.X;
        e2bVar.y(ehbVar, ehbVar.b, new ffa((byte) 22));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(zdf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override
    public final gn9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new zx8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.y0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final ug6 s0(Context context) {
        e2b e2bVar = this.Y;
        e2bVar.getClass();
        return new zi2((Object) e2bVar, (byte) 5);
    }

    @Override
    public final wcb t0() {
        return new lgb(getParentActivity(), 75, 1);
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
            StringBuilder p = wz8.p("Stars event=", str, " row=");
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
            l69 l69Var = this.Z;
            int i = 0;
            if (l69Var != null && l69Var.getParent() != null) {
                z = true;
            } else {
                z = false;
            }
            p.append(z);
            p.append(" boundaryTop=");
            l69 l69Var2 = this.Z;
            if (l69Var2 == null) {
                top = 0;
            } else {
                top = l69Var2.getTop();
            }
            p.append(top);
            p.append(" boundaryHeight=");
            l69 l69Var3 = this.Z;
            if (l69Var3 != null) {
                i = l69Var3.getHeight();
            }
            p.append(i);
            Log.d("SiblingScroll", p.toString());
            e2b e2bVar = this.Y;
            if (!e2bVar.a) {
                return;
            }
            e2bVar.b = Math.max(e2bVar.b, 30);
            e2bVar.f(str, null, 0, 0, true);
        }
    }

    @Override
    public final float x0() {
        bn9 bn9Var = this.c;
        if (bn9Var == null) {
            return 0.0f;
        }
        return bn9Var.getY();
    }

    public final void x1() {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        afb v = afb.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        f71 f71Var = this.s0;
        if (v.m().amount > 0) {
            i = 2131744674;
        } else {
            i = 2131744675;
        }
        f71Var.i(on6.M0(i, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = hv0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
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
        la6 la6Var = this.r0;
        float f3 = 1.0f;
        int i2 = 0;
        if (z2) {
            la6Var.setVisibility(0);
            this.t0.setVisibility(0);
            ViewPropertyAnimator animate = this.r0.animate();
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            animate.alpha(f2).withEndAction(new Runnable(this) {
                public final fhb b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    fhb fhbVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                fhbVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                fhbVar.t0.setVisibility(8);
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
                public final fhb b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z3 = z;
                    fhb fhbVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3) {
                                fhbVar.r0.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z3) {
                                fhbVar.t0.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        la6Var.animate().cancel();
        this.t0.animate().cancel();
        y6c y6cVar = this.t0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        y6cVar.setAlpha(f);
        la6 la6Var2 = this.r0;
        if (z) {
            f3 = 0.0f;
        }
        la6Var2.setAlpha(f3);
        y6c y6cVar2 = this.t0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        y6cVar2.setVisibility(i);
        la6 la6Var3 = this.r0;
        if (z) {
            i2 = 8;
        }
        la6Var3.setVisibility(i2);
    }

    public final void z1() {
        if (this.a0 == null) {
            return;
        }
        int M = cm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        A1();
    }
}
