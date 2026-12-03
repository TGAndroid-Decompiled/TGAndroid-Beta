package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class oka extends FrameLayout implements ptb, ls3 {
    public final int E;
    public u87 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final l79 L;
    public final stb M;
    public mn4 N;
    public long O;
    public boolean P;
    public float Q;
    public boolean R;
    public float S;
    public final ImageView a;
    public final kc0 b;
    public final TextView c;
    public final TextView d;
    public final om e;
    public final o79 f;
    public final m86 h;
    public final ei2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    public oka(int i, stb stbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        int i4;
        float f5;
        float f6;
        int i5;
        float f7;
        int i6;
        float f8;
        float f9;
        int i7;
        float f10;
        float f11;
        int i8;
        int i9;
        float f12;
        float f13;
        int i10;
        float f14;
        float f15;
        int i11;
        int i12;
        float f16;
        float f17;
        int i13;
        float f18;
        float f19;
        int i14;
        float f20;
        float f21;
        int i15;
        float f22;
        float f23;
        int i16;
        float f24;
        float f25;
        int i17;
        float f26;
        float f27;
        int i18;
        float f28;
        float f29;
        int i19;
        float f30;
        float f31;
        int i20;
        float f32;
        float f33;
        int i21;
        float f34;
        float f35;
        this.w = true;
        int i22 = ygc.t0;
        this.y = i22;
        this.S = 1.0f;
        this.M = stbVar;
        this.I = i;
        this.E = ns3.q(i22).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = qf6.a0;
        if (i == 1) {
            if (z) {
                i21 = 5;
            } else {
                i21 = 3;
            }
            int i23 = i21 | 48;
            if (z) {
                f34 = 0.0f;
            } else {
                f34 = 15.0f;
            }
            if (z) {
                f35 = 15.0f;
            } else {
                f35 = 0.0f;
            }
            addView(imageView, sye.d(42, 42.0f, i23, f34, 12.0f, f35, 0.0f));
        } else {
            if (z) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            int i24 = i2 | 48;
            if (z) {
                f = 0.0f;
            } else {
                f = 12.0f;
            }
            if (z) {
                f2 = 12.0f;
            } else {
                f2 = 0.0f;
            }
            addView(imageView, sye.d(40, 40.0f, i24, f, 8.0f, f2, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        zt2.t(textView, wtb.sj, stbVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = qf6.a0;
        if (i == 1) {
            if (z2) {
                i20 = 5;
            } else {
                i20 = 3;
            }
            int i25 = i20 | 48;
            if (z2) {
                f32 = 0.0f;
            } else {
                f32 = 20.0f;
            }
            if (z2) {
                f33 = 20.0f;
            } else {
                f33 = 0.0f;
            }
            addView(textView, sye.d(32, -2.0f, i25, f32, 28.0f, f33, 0.0f));
        } else {
            if (z2) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            int i26 = i3 | 48;
            if (z2) {
                f3 = 0.0f;
            } else {
                f3 = 16.0f;
            }
            if (z2) {
                f4 = 16.0f;
            } else {
                f4 = 0.0f;
            }
            addView(textView, sye.d(32, -2.0f, i26, f3, 22.0f, f4, 0.0f));
        }
        kc0 kc0Var = new kc0((byte) 9, context, this);
        this.b = kc0Var;
        kc0Var.setRoundRadius(pl.M(4.0f));
        boolean z3 = qf6.a0;
        if (i == 1) {
            if (z3) {
                i19 = 5;
            } else {
                i19 = 3;
            }
            int i27 = i19 | 48;
            if (z3) {
                f30 = 0.0f;
            } else {
                f30 = 16.0f;
            }
            if (z3) {
                f31 = 16.0f;
            } else {
                f31 = 0.0f;
            }
            addView(kc0Var, sye.d(42, 42.0f, i27, f30, 12.0f, f31, 0.0f));
        } else {
            if (z3) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            int i28 = i4 | 48;
            if (z3) {
                f5 = 0.0f;
            } else {
                f5 = 12.0f;
            }
            if (z3) {
                f6 = 12.0f;
            } else {
                f6 = 0.0f;
            }
            addView(kc0Var, sye.d(40, 40.0f, i28, f5, 8.0f, f6, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i29 = wtb.G6;
        zt2.t(textView2, i29, stbVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        if (qf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView2.setGravity(i5 | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = qf6.a0;
            if (z4) {
                i18 = 5;
            } else {
                i18 = 3;
            }
            int i30 = i18 | 48;
            if (z4) {
                f28 = 8.0f;
            } else {
                f28 = 72.0f;
            }
            if (z4) {
                f29 = 72.0f;
            } else {
                f29 = 8.0f;
            }
            addView(textView2, sye.d(-1, -2.0f, i30, f28, 9.0f, f29, 0.0f));
            f7 = 14.0f;
        } else if (i == 2) {
            LinearLayout i31 = ep9.i(context, 0);
            boolean z5 = qf6.a0;
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            int i32 = i7 | 48;
            if (z5) {
                f10 = 16.0f;
            } else {
                f10 = 72.0f;
            }
            if (z5) {
                f11 = 72.0f;
            } else {
                f11 = 16.0f;
            }
            addView(i31, sye.d(-1, -2.0f, i32, f10, 5.0f, f11, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            uub.X(textView3, wtb.A6, stbVar);
            textView3.setTextSize(1, 14.0f);
            f7 = 14.0f;
            if (!qf6.a0) {
                i31.addView(textView2, sye.l(1.0f, -2, -2));
                i31.addView(textView3, sye.m(0.0f, -2, -2, 4, 0, 0));
            } else {
                i31.addView(textView3, sye.l(0.0f, -2, -2));
                i31.addView(textView2, sye.m(1.0f, -2, -2, 0, 4, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            uub.X(textView4, i29, stbVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            if (qf6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            textView4.setGravity(i8 | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = qf6.a0;
            if (z6) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i33 = i9 | 48;
            if (z6) {
                f12 = 8.0f;
            } else {
                f12 = 72.0f;
            }
            if (z6) {
                f13 = 72.0f;
            } else {
                f13 = 8.0f;
            }
            addView(textView4, sye.d(-1, -2.0f, i33, f12, 30.0f, f13, 0.0f));
            textView4.setVisibility(8);
        } else {
            f7 = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = qf6.a0;
            if (z7) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            int i34 = i6 | 48;
            if (z7) {
                f8 = 8.0f;
            } else {
                f8 = 72.0f;
            }
            if (z7) {
                f9 = 72.0f;
            } else {
                f9 = 8.0f;
            }
            addView(textView2, sye.d(-1, -2.0f, i34, f8, 5.0f, f9, 0.0f));
        }
        l79 l79Var = new l79(2131624003, pl.M(f7), pl.M(f7), true, null);
        this.L = l79Var;
        ?? imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setAnimation(l79Var);
        imageView2.setVisibility(4);
        int i35 = wtb.zi;
        uub.s(imageView2, i35, stbVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = qf6.a0;
        if (i == 1) {
            if (z8) {
                i17 = 5;
            } else {
                i17 = 3;
            }
            int i36 = i17 | 48;
            if (z8) {
                f26 = 8.0f;
            } else {
                f26 = 70.0f;
            }
            if (z8) {
                f27 = 72.0f;
            } else {
                f27 = 8.0f;
            }
            addView((View) imageView2, sye.d(14, 14.0f, i36, f26, 37.0f, f27, 0.0f));
        } else {
            if (z8) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            int i37 = i10 | 48;
            if (z8) {
                f14 = 8.0f;
            } else {
                f14 = 70.0f;
            }
            if (z8) {
                f15 = 72.0f;
            } else {
                f15 = 8.0f;
            }
            addView((View) imageView2, sye.d(14, 14.0f, i37, f14, 33.0f, f15, 0.0f));
        }
        om omVar = new om(context);
        this.e = omVar;
        uub.X(omVar, wtb.A6, stbVar);
        omVar.setLines(1);
        omVar.setMaxLines(1);
        omVar.setSingleLine(true);
        omVar.setEllipsize(truncateAt);
        if (qf6.a0) {
            i11 = 5;
        } else {
            i11 = 3;
        }
        omVar.setGravity(i11 | 16);
        es7.i(omVar);
        if (i == 1) {
            omVar.setTextSize(1, 13.0f);
            boolean z9 = qf6.a0;
            if (z9) {
                i16 = 5;
            } else {
                i16 = 3;
            }
            int i38 = i16 | 48;
            if (z9) {
                f24 = 8.0f;
            } else {
                f24 = 72.0f;
            }
            if (z9) {
                f25 = 72.0f;
            } else {
                f25 = 8.0f;
            }
            addView(omVar, sye.d(-1, -2.0f, i38, f24, 34.0f, f25, 0.0f));
        } else {
            omVar.setTextSize(1, 13.0f);
            boolean z10 = qf6.a0;
            if (z10) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            int i39 = i12 | 48;
            if (z10) {
                f16 = 8.0f;
            } else {
                f16 = 72.0f;
            }
            if (z10) {
                f17 = 72.0f;
            } else {
                f17 = 8.0f;
            }
            addView(omVar, sye.d(-1, -2.0f, i39, f16, 30.0f, f17, 0.0f));
        }
        m86 m86Var = new m86(context);
        this.h = m86Var;
        m86Var.setProgressColor(wtb.v0(i35, stbVar));
        boolean z11 = qf6.a0;
        if (z11) {
            i13 = 5;
        } else {
            i13 = 3;
        }
        int i40 = i13 | 48;
        if (z11) {
            f18 = 0.0f;
        } else {
            f18 = 72.0f;
        }
        if (z11) {
            f19 = 72.0f;
        } else {
            f19 = 0.0f;
        }
        addView(m86Var, sye.d(-1, 2.0f, i40, f18, 54.0f, f19, 0.0f));
        ei2 ei2Var = new ei2(21, stbVar, context);
        this.n = ei2Var;
        ei2Var.setVisibility(4);
        ei2Var.b(-1, wtb.d6, wtb.k7);
        ei2Var.setDrawUnchecked(false);
        ei2Var.setDrawBackgroundAsArc(2);
        boolean z12 = qf6.a0;
        if (i == 1) {
            if (z12) {
                i15 = 5;
            } else {
                i15 = 3;
            }
            int i41 = i15 | 48;
            if (z12) {
                f22 = 0.0f;
            } else {
                f22 = 38.0f;
            }
            if (z12) {
                f23 = 38.0f;
            } else {
                f23 = 0.0f;
            }
            addView(ei2Var, sye.d(24, 24.0f, i41, f22, 36.0f, f23, 0.0f));
        } else {
            if (z12) {
                i14 = 5;
            } else {
                i14 = 3;
            }
            int i42 = i14 | 48;
            if (z12) {
                f20 = 0.0f;
            } else {
                f20 = 33.0f;
            }
            if (z12) {
                f21 = 33.0f;
            } else {
                f21 = 0.0f;
            }
            addView(ei2Var, sye.d(24, 24.0f, i42, f20, 28.0f, f21, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.J = spannableStringBuilder;
            spannableStringBuilder.setSpan(new pr3(), 0, 1, 0);
        }
    }

    @Override
    public final void B(boolean z) {
        f(true);
        this.O = 0L;
        e();
    }

    @Override
    public final void O(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.O = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(pl.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, wtb.U0("paintDivider", this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        ei2 ei2Var = this.n;
        if (ei2Var.getVisibility() != 0) {
            ei2Var.setVisibility(0);
        }
        ei2Var.a(z, z2);
    }

    public final void c(u87 u87Var, boolean z) {
        boolean z2;
        String str;
        String str2;
        String str3;
        int i;
        boolean z3;
        boolean z4;
        String str4;
        String str5;
        String str6;
        u87 u87Var2 = this.F;
        if (u87Var2 != null && u87Var != null && u87Var2.f1() != u87Var.f1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = z;
        this.F = u87Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document F0 = u87Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        String str7 = "";
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        kc0 kc0Var = this.b;
        if (F0 != null) {
            if (u87Var.J3()) {
                str = null;
                for (int i2 = 0; i2 < F0.attributes.size(); i2++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str5 = documentAttribute.performer) != null && str5.length() != 0) || ((str6 = documentAttribute.title) != null && str6.length() != 0))) {
                        str = u87Var.x1(true) + " - " + u87Var.z1(true);
                    }
                }
            } else {
                str = null;
            }
            if (!u87.L4(u87Var.k) && !(u87Var.k.media instanceof TLRPC.TL_messageMediaPhoto) && !u87.t3(F0, false)) {
                str2 = qe4.C(F0);
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2) && (str4 = F0.mime_type) != null) {
                if (str4.startsWith("video")) {
                    if (u87.t3(F0, false)) {
                        str2 = qf6.M0(2131753956, null);
                    } else {
                        str2 = qf6.M0(2131753918, null);
                    }
                } else if (F0.mime_type.startsWith("image")) {
                    if (u87.t3(F0, false)) {
                        str2 = qf6.M0(2131753956, null);
                    } else {
                        str2 = qf6.M0(2131753933, null);
                    }
                } else if (F0.mime_type.startsWith("audio")) {
                    str2 = qf6.M0(2131753967, null);
                } else {
                    str2 = qf6.M0(2131753960, null);
                }
            }
            if (str == null) {
                str3 = str2;
            } else {
                str3 = str;
            }
            ArrayList arrayList = u87Var.a2;
            stb stbVar = this.M;
            CharSequence x1 = pl.x1(str3, arrayList, stbVar);
            if (x1 != null) {
                textView.setText(x1);
            } else {
                textView.setText(str3);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(pl.n1(str2, false));
            int lastIndexOf = str2.lastIndexOf(46);
            if (lastIndexOf != -1) {
                str7 = str2.substring(lastIndexOf + 1).toLowerCase();
            }
            textView3.setText(str7);
            TLRPC.PhotoSize x = qe4.x(F0.thumbs, 320, false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(F0.thumbs, 40, false, null, false);
            if (x2 == x) {
                x = null;
            }
            if (!(x2 instanceof TLRPC.TL_photoSizeEmpty) && x2 != null) {
                ImageReceiver imageReceiver = kc0Var.getImageReceiver();
                if (x == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                imageReceiver.G0 = z3;
                ImageReceiver imageReceiver2 = kc0Var.getImageReceiver();
                if (x == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                imageReceiver2.H0 = z4;
                kc0Var.setVisibility(0);
                if (u87Var.I1 != null) {
                    kc0Var.l(er5.c(x, F0), "40_40", null, null, u87Var.I1, null, 1, u87Var);
                } else {
                    kc0Var.i(1, 0L, er5.c(x, F0), er5.c(x2, F0), u87Var, "40_40", "40_40_b", null);
                }
            } else {
                kc0Var.setVisibility(4);
                kc0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            }
            e();
            if (u87Var.s2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence x12 = pl.x1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.a2, stbVar);
                this.K = x12;
                if (textView2 != null) {
                    if (x12 == null) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    textView2.setVisibility(i);
                }
            } else if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            textView.setText("");
            textView3.setText("");
            this.e.setText("");
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            textView3.setAlpha(1.0f);
            imageView.setAlpha(1.0f);
            kc0Var.setVisibility(4);
            kc0Var.setImageBitmap(null);
            this.K = null;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        setWillNotDraw(!this.x);
        this.h.a(false, 0.0f);
        f(z2);
    }

    public final void d(String str, String str2, String str3, String str4, int i, boolean z) {
        int i2;
        int i3;
        this.c.setText(str);
        this.e.setText(str2);
        TextView textView = this.d;
        if (str3 != null) {
            textView.setVisibility(0);
            textView.setText(str3.toLowerCase());
        } else {
            textView.setVisibility(4);
        }
        this.x = z;
        ImageView imageView = this.a;
        if (i == 0) {
            imageView.setImageResource(pl.n1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.I;
        kc0 kc0Var = this.b;
        if (str4 == null) {
            if (i != 0) {
                qo2 M = wtb.M(pl.M(42.0f), i);
                if (i == 2131231079) {
                    i2 = wtb.na;
                    i3 = wtb.ia;
                } else if (i == 2131231076) {
                    i2 = wtb.la;
                    i3 = wtb.ia;
                } else if (i == 2131231078) {
                    i2 = wtb.ka;
                    i3 = wtb.ia;
                } else if (i == 2131231077) {
                    i2 = wtb.ja;
                    i3 = wtb.ia;
                } else {
                    i2 = wtb.rj;
                    i3 = wtb.qj;
                }
                stb stbVar = this.M;
                wtb.z1(M, wtb.v0(i2, stbVar), false);
                wtb.z1(M, wtb.v0(i3, stbVar), true);
                kc0Var.setImageDrawable(M);
            } else {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    kc0Var.setImageBitmap(null);
                    kc0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
        } else if (b != 3) {
            kc0Var.p(str4, "42_42", null);
        }
        kc0Var.setVisibility(0);
        setWillNotDraw(!this.x);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.S != 1.0f && this.N != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.S) * 255.0f), 31);
            this.N.setViewType(3);
            this.N.updateColors();
            this.N.f();
            this.N.draw(canvas);
            canvas.restore();
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (this.S * 255.0f), 31);
            super.dispatchDraw(canvas);
            a(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
            a(canvas);
        }
        boolean z = this.P;
        float f = this.Q;
        if (!z) {
            if (f != 0.0f) {
                if (f != 0.0f) {
                    this.Q = f - 0.10666667f;
                    invalidate();
                }
            } else {
                return;
            }
        } else if (f != 1.0f) {
            this.Q = f + 0.10666667f;
            invalidate();
        }
        this.Q = Utilities.i(this.Q, 1.0f, 0.0f);
        int measuredWidth = (getMeasuredWidth() - pl.M(12.0f)) - wtb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - wtb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (wtb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (wtb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = wtb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, wtb.Y0.getIntrinsicHeight() + measuredHeight);
        wtb.Y0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String x;
        u87 u87Var = this.F;
        if (u87Var != null && u87Var.F0() != null) {
            u87 u87Var2 = this.F;
            long j = u87Var2.k.date * 1000;
            long j2 = this.O;
            if (j2 == 0) {
                x = pl.j0(u87Var2.F0().size, false, false);
            } else {
                Locale locale = Locale.ENGLISH;
                x = en4.x(pl.j0(j2, false, false), " / ", pl.j0(this.F.F0().size, false, false));
            }
            byte b = this.I;
            om omVar = this.e;
            if (b == 2) {
                omVar.setText(new SpannableStringBuilder().append((CharSequence) x).append(' ').append((CharSequence) this.J).append(' ').append(uj4.c(this.F, true, 2, omVar.getPaint())));
                this.r.setText(qf6.e1(this.F.k.date));
                return;
            }
            String a0 = qf6.a0("formatDateAtTime", null, 2131742324, qf6.D0().B0().format(new Date(j)), qf6.D0().o0().format(new Date(j)));
            omVar.setText(x + ", " + a0);
        }
    }

    public final void f(boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.setDuration(150L);
            transitionSet.addTransition(new Fade().setDuration(150L)).addTransition(changeBounds);
            transitionSet.setOrdering(0);
            transitionSet.setInterpolator((TimeInterpolator) k63.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        u87 u87Var = this.F;
        float f4 = 72.0f;
        int i2 = this.y;
        m86 m86Var = this.h;
        o79 o79Var = this.f;
        float f5 = 8.0f;
        om omVar = this.e;
        if (u87Var != null && u87Var.k.media != null) {
            this.H = false;
            if (!u87Var.y0 && !u87Var.z0 && this.w) {
                String s = qe4.s(null, u87Var.F0());
                ns3.q(i2).a(s, this.F, this);
                this.G = qe4.H(i2).U(s);
                o79Var.setVisibility(0);
                int i3 = 15;
                if (this.G) {
                    i = 15;
                } else {
                    i = 0;
                }
                l79 l79Var = this.L;
                l79Var.L(i);
                l79Var.h = true;
                if (z) {
                    o79Var.d();
                } else {
                    if (!this.G) {
                        i3 = 0;
                    }
                    l79Var.I(i3);
                    o79Var.invalidate();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) omVar.getLayoutParams();
                if (layoutParams != null) {
                    if (qf6.a0) {
                        f3 = 8.0f;
                    } else {
                        f3 = 86.0f;
                    }
                    layoutParams.leftMargin = pl.M(f3);
                    if (qf6.a0) {
                        f5 = 86.0f;
                    }
                    layoutParams.rightMargin = pl.M(f5);
                    omVar.requestLayout();
                }
                if (this.G) {
                    m86Var.setVisibility(0);
                    Float s2 = dr5.z().s(s);
                    if (s2 == null) {
                        s2 = Float.valueOf(0.0f);
                    }
                    m86Var.a(false, s2.floatValue());
                    return;
                }
                m86Var.setVisibility(4);
                return;
            }
            o79Var.setVisibility(4);
            m86Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) omVar.getLayoutParams();
            if (layoutParams2 != null) {
                if (qf6.a0) {
                    f2 = 8.0f;
                } else {
                    f2 = 72.0f;
                }
                layoutParams2.leftMargin = pl.M(f2);
                if (!qf6.a0) {
                    f4 = 8.0f;
                }
                layoutParams2.rightMargin = pl.M(f4);
                omVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            ns3.q(i2).v(this);
            return;
        }
        this.G = false;
        this.H = true;
        m86Var.setVisibility(4);
        m86Var.a(false, 0.0f);
        o79Var.setVisibility(4);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) omVar.getLayoutParams();
        if (layoutParams3 != null) {
            if (qf6.a0) {
                f = 8.0f;
            } else {
                f = 72.0f;
            }
            layoutParams3.leftMargin = pl.M(f);
            if (!qf6.a0) {
                f4 = 8.0f;
            }
            layoutParams3.rightMargin = pl.M(f4);
            omVar.requestLayout();
        }
        ns3.q(i2).v(this);
    }

    public bf0 getImageView() {
        return this.b;
    }

    public u87 getMessage() {
        return this.F;
    }

    @Override
    public int getObserverTag() {
        return this.E;
    }

    @Override
    public final void h(long j, long j2) {
        m86 m86Var = this.h;
        if (m86Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        m86Var.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.h.getVisibility() == 0) {
            f(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ns3.q(this.y).v(this);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ei2 ei2Var = this.n;
        if (ei2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(ei2Var.a.q);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.I != 1) {
            TextView textView = this.c;
            int lineCount = textView.getLineCount();
            TextView textView2 = this.s;
            if (lineCount > 1 || (textView2 != null && textView2.getVisibility() == 0)) {
                int measuredHeight = textView.getMeasuredHeight() - pl.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = ep9.v(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                om omVar = this.e;
                omVar.layout(omVar.getLeft(), omVar.getTop() + measuredHeight, omVar.getRight(), omVar.getBottom() + measuredHeight);
                o79 o79Var = this.f;
                o79Var.layout(o79Var.getLeft(), o79Var.getTop() + measuredHeight, o79Var.getRight(), o79Var.getBottom() + measuredHeight);
                m86 m86Var = this.h;
                m86Var.layout(m86Var.getLeft(), (getMeasuredHeight() - m86Var.getMeasuredHeight()) - (this.x ? 1 : 0), m86Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.I;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(64.0f) + (this.x ? 1 : 0), 1073741824));
        } else if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), 1073741824));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), 1073741824));
            int measuredHeight = this.c.getMeasuredHeight() + pl.M(34.0f) + (this.x ? 1 : 0);
            if (this.K != null && (textView = this.s) != null && this.F.s2()) {
                this.R = true;
                textView.setText(pl.R(this.K, (String) this.F.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
                this.R = false;
                measuredHeight = ep9.v(3.0f, textView.getMeasuredHeight(), measuredHeight);
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.R) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawDownloadIcon(boolean z) {
        this.w = z;
    }

    public void setEnterAnimationAlpha(float f) {
        if (this.S != f) {
            this.S = f;
            invalidate();
        }
    }

    public void setGlobalGradientView(mn4 mn4Var) {
        this.N = mn4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        kc0 kc0Var = this.b;
        if (endsWith) {
            kc0Var.p("vthumb://0:".concat(str), null, null);
            kc0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            kc0Var.setVisibility(8);
        } else {
            kc0Var.p("thumb://0:".concat(str), null, null);
            kc0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(ms6 ms6Var) {
        String str;
        String str2 = ms6Var.c;
        int i = ms6Var.C;
        kc0 kc0Var = this.b;
        if (str2 != null) {
            kc0Var.p(str2, null, wtb.R4);
            str = ms6Var.c;
        } else if (ms6Var.I != null) {
            if (ms6Var.b) {
                kc0Var.r();
                kc0Var.p("vthumb://" + i + ":" + ms6Var.I, null, wtb.R4);
            } else {
                kc0Var.s(ms6Var.J, ms6Var.K, true);
                kc0Var.p("thumb://" + i + ":" + ms6Var.I, null, wtb.R4);
            }
            str = ms6Var.I;
        } else {
            kc0Var.setImageDrawable(wtb.R4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        qe4.E(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (ms6Var.F != 0 && ms6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            int i2 = ms6Var.F;
            int i3 = ms6Var.G;
            sb.append(i2 + "x" + i3);
        }
        if (ms6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(pl.h0(ms6Var.E, false, false));
        }
        if (ms6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(pl.j0(ms6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(qf6.D0().y0().format(ms6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setProgressColor(wtb.v0(wtb.zi, this.M));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
