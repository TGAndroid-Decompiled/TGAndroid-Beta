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
public final class jwa extends FrameLayout implements c6c, zv3 {
    public final int H;
    public ug7 I;
    public boolean J;
    public boolean K;
    public final byte L;
    public final SpannableStringBuilder M;
    public CharSequence N;
    public final bi9 O;
    public final f6c P;
    public js4 Q;
    public long R;
    public boolean S;
    public float T;
    public boolean U;
    public float V;
    public final ImageView a;
    public final gd0 b;
    public final TextView c;
    public final TextView d;
    public final bn e;
    public final ei9 f;
    public final kg6 h;
    public final ck2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    public jwa(int i, f6c f6cVar, Context context) {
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
        int i22 = ztc.w0;
        this.y = i22;
        this.V = 1.0f;
        this.P = f6cVar;
        this.L = i;
        this.H = bw3.q(i22).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = on6.a0;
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
            addView(imageView, zdf.d(42, 42.0f, i23, f34, 12.0f, f35, 0.0f));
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
            addView(imageView, zdf.d(40, 40.0f, i24, f, 8.0f, f2, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        nk4.w(textView, j6c.kj, f6cVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = on6.a0;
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
            addView(textView, zdf.d(32, -2.0f, i25, f32, 28.0f, f33, 0.0f));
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
            addView(textView, zdf.d(32, -2.0f, i26, f3, 22.0f, f4, 0.0f));
        }
        gd0 gd0Var = new gd0((byte) 9, context, this);
        this.b = gd0Var;
        gd0Var.setRoundRadius(cm.M(4.0f));
        boolean z3 = on6.a0;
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
            addView(gd0Var, zdf.d(42, 42.0f, i27, f30, 12.0f, f31, 0.0f));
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
            addView(gd0Var, zdf.d(40, 40.0f, i28, f5, 8.0f, f6, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i29 = j6c.A6;
        nk4.w(textView2, i29, f6cVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        if (on6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView2.setGravity(i5 | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = on6.a0;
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
            addView(textView2, zdf.d(-1, -2.0f, i30, f28, 9.0f, f29, 0.0f));
            f7 = 14.0f;
        } else if (i == 2) {
            LinearLayout k = le9.k(context, 0);
            boolean z5 = on6.a0;
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            int i31 = i7 | 48;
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
            addView(k, zdf.d(-1, -2.0f, i31, f10, 5.0f, f11, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            m7c.X(textView3, j6c.u6, f6cVar);
            textView3.setTextSize(1, 14.0f);
            f7 = 14.0f;
            if (!on6.a0) {
                k.addView(textView2, zdf.l(1.0f, -2, -2));
                k.addView(textView3, zdf.m(0.0f, -2, -2, 4, 0, 0));
            } else {
                k.addView(textView3, zdf.l(0.0f, -2, -2));
                k.addView(textView2, zdf.m(1.0f, -2, -2, 0, 4, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            m7c.X(textView4, i29, f6cVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            if (on6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            textView4.setGravity(i8 | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = on6.a0;
            if (z6) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i32 = i9 | 48;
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
            addView(textView4, zdf.d(-1, -2.0f, i32, f12, 30.0f, f13, 0.0f));
            textView4.setVisibility(8);
        } else {
            f7 = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = on6.a0;
            if (z7) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            int i33 = i6 | 48;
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
            addView(textView2, zdf.d(-1, -2.0f, i33, f8, 5.0f, f9, 0.0f));
        }
        bi9 bi9Var = new bi9(2131624003, cm.M(f7), cm.M(f7), true, null);
        this.O = bi9Var;
        ?? imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setAnimation(bi9Var);
        imageView2.setVisibility(4);
        int i34 = j6c.ri;
        m7c.s(imageView2, i34, f6cVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = on6.a0;
        if (i == 1) {
            if (z8) {
                i17 = 5;
            } else {
                i17 = 3;
            }
            int i35 = i17 | 48;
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
            addView((View) imageView2, zdf.d(14, 14.0f, i35, f26, 37.0f, f27, 0.0f));
        } else {
            if (z8) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            int i36 = i10 | 48;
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
            addView((View) imageView2, zdf.d(14, 14.0f, i36, f14, 33.0f, f15, 0.0f));
        }
        bn bnVar = new bn(context);
        this.e = bnVar;
        m7c.X(bnVar, j6c.u6, f6cVar);
        bnVar.setLines(1);
        bnVar.setMaxLines(1);
        bnVar.setSingleLine(true);
        bnVar.setEllipsize(truncateAt);
        if (on6.a0) {
            i11 = 5;
        } else {
            i11 = 3;
        }
        bnVar.setGravity(i11 | 16);
        v18.i(bnVar);
        if (i == 1) {
            bnVar.setTextSize(1, 13.0f);
            boolean z9 = on6.a0;
            if (z9) {
                i16 = 5;
            } else {
                i16 = 3;
            }
            int i37 = i16 | 48;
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
            addView(bnVar, zdf.d(-1, -2.0f, i37, f24, 34.0f, f25, 0.0f));
        } else {
            bnVar.setTextSize(1, 13.0f);
            boolean z10 = on6.a0;
            if (z10) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            int i38 = i12 | 48;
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
            addView(bnVar, zdf.d(-1, -2.0f, i38, f16, 30.0f, f17, 0.0f));
        }
        kg6 kg6Var = new kg6(context);
        this.h = kg6Var;
        kg6Var.setProgressColor(j6c.u0(i34, f6cVar));
        boolean z11 = on6.a0;
        if (z11) {
            i13 = 5;
        } else {
            i13 = 3;
        }
        int i39 = i13 | 48;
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
        addView(kg6Var, zdf.d(-1, 2.0f, i39, f18, 54.0f, f19, 0.0f));
        ck2 ck2Var = new ck2(21, f6cVar, context);
        this.n = ck2Var;
        ck2Var.setVisibility(4);
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(2);
        boolean z12 = on6.a0;
        if (i == 1) {
            if (z12) {
                i15 = 5;
            } else {
                i15 = 3;
            }
            int i40 = i15 | 48;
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
            addView(ck2Var, zdf.d(24, 24.0f, i40, f22, 36.0f, f23, 0.0f));
        } else {
            if (z12) {
                i14 = 5;
            } else {
                i14 = 3;
            }
            int i41 = i14 | 48;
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
            addView(ck2Var, zdf.d(24, 24.0f, i41, f20, 28.0f, f21, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.M = spannableStringBuilder;
            spannableStringBuilder.setSpan(new dv3(), 0, 1, 0);
        }
    }

    @Override
    public final void F(boolean z) {
        f(true);
        this.R = 0L;
        e();
    }

    @Override
    public final void S(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.R = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(cm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, j6c.T0(this.P));
        }
    }

    public final void b(boolean z, boolean z2) {
        ck2 ck2Var = this.n;
        if (ck2Var.getVisibility() != 0) {
            ck2Var.setVisibility(0);
        }
        ck2Var.a(z, z2);
    }

    public final void c(ug7 ug7Var, boolean z) {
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
        ug7 ug7Var2 = this.I;
        if (ug7Var2 != null && ug7Var != null && ug7Var2.f1() != ug7Var.f1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = z;
        this.I = ug7Var;
        this.K = false;
        this.J = false;
        if (!z2) {
            this.R = 0L;
        }
        TLRPC.Document F0 = ug7Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        String str7 = "";
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        gd0 gd0Var = this.b;
        if (F0 != null) {
            if (ug7Var.N3()) {
                str = null;
                for (int i2 = 0; i2 < F0.attributes.size(); i2++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str5 = documentAttribute.performer) != null && str5.length() != 0) || ((str6 = documentAttribute.title) != null && str6.length() != 0))) {
                        str = ug7Var.x1(true) + " - " + ug7Var.z1(true);
                    }
                }
            } else {
                str = null;
            }
            if (!ug7.Q4(ug7Var.k) && !(ug7Var.k.media instanceof TLRPC.TL_messageMediaPhoto) && !ug7.x3(F0, false)) {
                str2 = kj4.C(F0);
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2) && (str4 = F0.mime_type) != null) {
                if (str4.startsWith("video")) {
                    if (ug7.x3(F0, false)) {
                        str2 = on6.M0(2131753956, null);
                    } else {
                        str2 = on6.M0(2131753918, null);
                    }
                } else if (F0.mime_type.startsWith("image")) {
                    if (ug7.x3(F0, false)) {
                        str2 = on6.M0(2131753956, null);
                    } else {
                        str2 = on6.M0(2131753933, null);
                    }
                } else if (F0.mime_type.startsWith("audio")) {
                    str2 = on6.M0(2131753967, null);
                } else {
                    str2 = on6.M0(2131753960, null);
                }
            }
            if (str == null) {
                str3 = str2;
            } else {
                str3 = str;
            }
            ArrayList arrayList = ug7Var.a2;
            f6c f6cVar = this.P;
            CharSequence y1 = cm.y1(str3, arrayList, f6cVar);
            if (y1 != null) {
                textView.setText(y1);
            } else {
                textView.setText(str3);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(cm.o1(str2, false));
            int lastIndexOf = str2.lastIndexOf(46);
            if (lastIndexOf != -1) {
                str7 = str2.substring(lastIndexOf + 1).toLowerCase();
            }
            textView3.setText(str7);
            TLRPC.PhotoSize x = kj4.x(F0.thumbs, 320, false, null, false);
            TLRPC.PhotoSize x2 = kj4.x(F0.thumbs, 40, false, null, false);
            if (x2 == x) {
                x = null;
            }
            if (!(x2 instanceof TLRPC.TL_photoSizeEmpty) && x2 != null) {
                ImageReceiver imageReceiver = gd0Var.getImageReceiver();
                if (x == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                imageReceiver.J0 = z3;
                ImageReceiver imageReceiver2 = gd0Var.getImageReceiver();
                if (x == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                imageReceiver2.K0 = z4;
                gd0Var.setVisibility(0);
                if (ug7Var.I1 != null) {
                    gd0Var.l(qy5.c(x, F0), "40_40", null, null, ug7Var.I1, null, 1, ug7Var);
                } else {
                    gd0Var.h(1, 0L, qy5.c(x, F0), qy5.c(x2, F0), ug7Var, "40_40", "40_40_b", null);
                }
            } else {
                gd0Var.setVisibility(4);
                gd0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            }
            e();
            if (ug7Var.v2() && !TextUtils.isEmpty(this.I.k.message)) {
                CharSequence y12 = cm.y1(this.I.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.I.a2, f6cVar);
                this.N = y12;
                if (textView2 != null) {
                    if (y12 == null) {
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
            gd0Var.setVisibility(4);
            gd0Var.setImageBitmap(null);
            this.N = null;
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
            imageView.setImageResource(cm.o1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.L;
        gd0 gd0Var = this.b;
        if (str4 == null) {
            if (i != 0) {
                pq2 J = j6c.J(cm.M(42.0f), i);
                if (i == 2131231079) {
                    i2 = j6c.ha;
                    i3 = j6c.ca;
                } else if (i == 2131231076) {
                    i2 = j6c.fa;
                    i3 = j6c.ca;
                } else if (i == 2131231078) {
                    i2 = j6c.ea;
                    i3 = j6c.ca;
                } else if (i == 2131231077) {
                    i2 = j6c.da;
                    i3 = j6c.ca;
                } else {
                    i2 = j6c.jj;
                    i3 = j6c.ij;
                }
                f6c f6cVar = this.P;
                j6c.z1(J, j6c.u0(i2, f6cVar), false);
                j6c.z1(J, j6c.u0(i3, f6cVar), true);
                gd0Var.setImageDrawable(J);
            } else {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    gd0Var.setImageBitmap(null);
                    gd0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
        } else if (b != 3) {
            gd0Var.p(str4, "42_42", null);
        }
        gd0Var.setVisibility(0);
        setWillNotDraw(!this.x);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.V != 1.0f && this.Q != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) ((1.0f - this.V) * 255.0f), 31);
            this.Q.setViewType(3);
            this.Q.updateColors();
            this.Q.f();
            this.Q.draw(canvas);
            canvas.restore();
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (this.V * 255.0f), 31);
            super.dispatchDraw(canvas);
            a(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
            a(canvas);
        }
        boolean z = this.S;
        float f = this.T;
        if (!z) {
            if (f != 0.0f) {
                if (f != 0.0f) {
                    this.T = f - 0.10666667f;
                    invalidate();
                }
            } else {
                return;
            }
        } else if (f != 1.0f) {
            this.T = f + 0.10666667f;
            invalidate();
        }
        this.T = Utilities.i(this.T, 1.0f, 0.0f);
        int measuredWidth = (getMeasuredWidth() - cm.M(12.0f)) - j6c.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - j6c.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.T;
        canvas.scale(f2, f2, (j6c.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (j6c.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = j6c.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, j6c.W0.getIntrinsicHeight() + measuredHeight);
        j6c.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String m;
        ug7 ug7Var = this.I;
        if (ug7Var != null && ug7Var.F0() != null) {
            ug7 ug7Var2 = this.I;
            long j = ug7Var2.k.date * 1000;
            long j2 = this.R;
            if (j2 == 0) {
                m = cm.j0(ug7Var2.F0().size, false, false);
            } else {
                Locale locale = Locale.ENGLISH;
                m = ny6.m(cm.j0(j2, false, false), " / ", cm.j0(this.I.F0().size, false, false));
            }
            byte b = this.L;
            bn bnVar = this.e;
            if (b == 2) {
                bnVar.setText(new SpannableStringBuilder().append((CharSequence) m).append(' ').append((CharSequence) this.M).append(' ').append(po4.c(this.I, true, 2, bnVar.getPaint())));
                this.r.setText(on6.e1(this.I.k.date));
                return;
            }
            String a0 = on6.a0("formatDateAtTime", null, 2131742202, on6.D0().B0().format(new Date(j)), on6.D0().o0().format(new Date(j)));
            bnVar.setText(m + ", " + a0);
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
            transitionSet.setInterpolator((TimeInterpolator) i83.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        ug7 ug7Var = this.I;
        float f4 = 72.0f;
        int i2 = this.y;
        kg6 kg6Var = this.h;
        ei9 ei9Var = this.f;
        float f5 = 8.0f;
        bn bnVar = this.e;
        if (ug7Var != null && ug7Var.k.media != null) {
            this.K = false;
            if (!ug7Var.y0 && !ug7Var.z0 && this.w) {
                String s = kj4.s(null, ug7Var.F0());
                bw3.q(i2).a(s, this.I, this);
                this.J = kj4.H(i2).U(s);
                ei9Var.setVisibility(0);
                int i3 = 15;
                if (this.J) {
                    i = 15;
                } else {
                    i = 0;
                }
                bi9 bi9Var = this.O;
                bi9Var.L(i);
                bi9Var.h = true;
                if (z) {
                    ei9Var.d();
                } else {
                    if (!this.J) {
                        i3 = 0;
                    }
                    bi9Var.I(i3);
                    ei9Var.invalidate();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bnVar.getLayoutParams();
                if (layoutParams != null) {
                    if (on6.a0) {
                        f3 = 8.0f;
                    } else {
                        f3 = 86.0f;
                    }
                    layoutParams.leftMargin = cm.M(f3);
                    if (on6.a0) {
                        f5 = 86.0f;
                    }
                    layoutParams.rightMargin = cm.M(f5);
                    bnVar.requestLayout();
                }
                if (this.J) {
                    kg6Var.setVisibility(0);
                    Float s2 = py5.z().s(s);
                    if (s2 == null) {
                        s2 = Float.valueOf(0.0f);
                    }
                    kg6Var.a(false, s2.floatValue());
                    return;
                }
                kg6Var.setVisibility(4);
                return;
            }
            ei9Var.setVisibility(4);
            kg6Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) bnVar.getLayoutParams();
            if (layoutParams2 != null) {
                if (on6.a0) {
                    f2 = 8.0f;
                } else {
                    f2 = 72.0f;
                }
                layoutParams2.leftMargin = cm.M(f2);
                if (!on6.a0) {
                    f4 = 8.0f;
                }
                layoutParams2.rightMargin = cm.M(f4);
                bnVar.requestLayout();
            }
            this.J = false;
            this.K = true;
            bw3.q(i2).v(this);
            return;
        }
        this.J = false;
        this.K = true;
        kg6Var.setVisibility(4);
        kg6Var.a(false, 0.0f);
        ei9Var.setVisibility(4);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) bnVar.getLayoutParams();
        if (layoutParams3 != null) {
            if (on6.a0) {
                f = 8.0f;
            } else {
                f = 72.0f;
            }
            layoutParams3.leftMargin = cm.M(f);
            if (!on6.a0) {
                f4 = 8.0f;
            }
            layoutParams3.rightMargin = cm.M(f4);
            bnVar.requestLayout();
        }
        bw3.q(i2).v(this);
    }

    public xf0 getImageView() {
        return this.b;
    }

    public ug7 getMessage() {
        return this.I;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public final void i(long j, long j2) {
        kg6 kg6Var = this.h;
        if (kg6Var.getVisibility() != 0) {
            f(true);
        }
        this.R = j;
        e();
        kg6Var.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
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
        bw3.q(this.y).v(this);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ck2 ck2Var = this.n;
        if (ck2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(ck2Var.a.q);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.L != 1) {
            TextView textView = this.c;
            int lineCount = textView.getLineCount();
            TextView textView2 = this.s;
            if (lineCount > 1 || (textView2 != null && textView2.getVisibility() == 0)) {
                int measuredHeight = textView.getMeasuredHeight() - cm.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = le9.w(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                bn bnVar = this.e;
                bnVar.layout(bnVar.getLeft(), bnVar.getTop() + measuredHeight, bnVar.getRight(), bnVar.getBottom() + measuredHeight);
                ei9 ei9Var = this.f;
                ei9Var.layout(ei9Var.getLeft(), ei9Var.getTop() + measuredHeight, ei9Var.getRight(), ei9Var.getBottom() + measuredHeight);
                kg6 kg6Var = this.h;
                kg6Var.layout(kg6Var.getLeft(), (getMeasuredHeight() - kg6Var.getMeasuredHeight()) - (this.x ? 1 : 0), kg6Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.L;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(64.0f) + (this.x ? 1 : 0), 1073741824));
        } else if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), 1073741824));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), 1073741824));
            int measuredHeight = this.c.getMeasuredHeight() + cm.M(34.0f) + (this.x ? 1 : 0);
            if (this.N != null && (textView = this.s) != null && this.I.v2()) {
                this.U = true;
                textView.setText(cm.R(this.N, (String) this.I.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
                this.U = false;
                measuredHeight = le9.w(3.0f, textView.getMeasuredHeight(), measuredHeight);
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawDownloadIcon(boolean z) {
        this.w = z;
    }

    public void setEnterAnimationAlpha(float f) {
        if (this.V != f) {
            this.V = f;
            invalidate();
        }
    }

    public void setGlobalGradientView(js4 js4Var) {
        this.Q = js4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        gd0 gd0Var = this.b;
        if (endsWith) {
            gd0Var.p("vthumb://0:".concat(str), null, null);
            gd0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            gd0Var.setVisibility(8);
        } else {
            gd0Var.p("thumb://0:".concat(str), null, null);
            gd0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(p07 p07Var) {
        String str;
        String str2 = p07Var.c;
        int i = p07Var.C;
        gd0 gd0Var = this.b;
        if (str2 != null) {
            gd0Var.p(str2, null, j6c.L4);
            str = p07Var.c;
        } else if (p07Var.I != null) {
            if (p07Var.b) {
                gd0Var.r();
                gd0Var.p("vthumb://" + i + ":" + p07Var.I, null, j6c.L4);
            } else {
                gd0Var.s(p07Var.J, p07Var.K, true);
                gd0Var.p("thumb://" + i + ":" + p07Var.I, null, j6c.L4);
            }
            str = p07Var.I;
        } else {
            gd0Var.setImageDrawable(j6c.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        kj4.E(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (p07Var.F != 0 && p07Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            int i2 = p07Var.F;
            int i3 = p07Var.G;
            sb.append(i2 + "x" + i3);
        }
        if (p07Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(cm.h0(p07Var.E, false, false));
        }
        if (p07Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(cm.j0(p07Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(on6.D0().y0().format(p07Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setProgressColor(j6c.u0(j6c.ri, this.P));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
