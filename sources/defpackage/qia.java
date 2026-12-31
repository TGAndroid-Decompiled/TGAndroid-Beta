package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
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
public final class qia extends FrameLayout implements tue, js3 {
    public final int H;
    public z77 I;
    public boolean J;
    public boolean K;
    public final byte L;
    public final SpannableStringBuilder M;
    public CharSequence N;
    public final a79 O;
    public final wue P;
    public zm4 Q;
    public long R;
    public boolean S;
    public float T;
    public boolean U;
    public float V;
    public final ImageView a;
    public final jd0 b;
    public final TextView c;
    public final TextView d;
    public final on e;
    public final d79 f;
    public final b86 h;
    public final xg2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    public qia(int i, wue wueVar, Context context) {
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
        int i22 = zhf.w0;
        this.y = i22;
        this.V = 1.0f;
        this.P = wueVar;
        this.L = i;
        this.H = ls3.q(i22).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = rf6.a0;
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
            addView(imageView, g2i.d(42, 42.0f, i23, f34, 12.0f, f35, 0.0f));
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
            addView(imageView, g2i.d(40, 40.0f, i24, f, 8.0f, f2, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        of4.x(textView, ave.kj, wueVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = rf6.a0;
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
            addView(textView, g2i.d(32, -2.0f, i25, f32, 28.0f, f33, 0.0f));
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
            addView(textView, g2i.d(32, -2.0f, i26, f3, 22.0f, f4, 0.0f));
        }
        jd0 jd0Var = new jd0((byte) 10, context, this);
        this.b = jd0Var;
        jd0Var.setRoundRadius(pm.M(4.0f));
        boolean z3 = rf6.a0;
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
            addView(jd0Var, g2i.d(42, 42.0f, i27, f30, 12.0f, f31, 0.0f));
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
            addView(jd0Var, g2i.d(40, 40.0f, i28, f5, 8.0f, f6, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i29 = ave.A6;
        of4.x(textView2, i29, wueVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        if (rf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView2.setGravity(i5 | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = rf6.a0;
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
            addView(textView2, g2i.d(-1, -2.0f, i30, f28, 9.0f, f29, 0.0f));
            f7 = 14.0f;
        } else if (i == 2) {
            LinearLayout j = dd8.j(context, 0);
            boolean z5 = rf6.a0;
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
            addView(j, g2i.d(-1, -2.0f, i31, f10, 5.0f, f11, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            bwe.X(textView3, ave.u6, wueVar);
            textView3.setTextSize(1, 14.0f);
            f7 = 14.0f;
            if (!rf6.a0) {
                j.addView(textView2, g2i.l(1.0f, -2, -2));
                j.addView(textView3, g2i.m(0.0f, -2, -2, 4, 0, 0));
            } else {
                j.addView(textView3, g2i.l(0.0f, -2, -2));
                j.addView(textView2, g2i.m(1.0f, -2, -2, 0, 4, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            bwe.X(textView4, i29, wueVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            if (rf6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            textView4.setGravity(i8 | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = rf6.a0;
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
            addView(textView4, g2i.d(-1, -2.0f, i32, f12, 30.0f, f13, 0.0f));
            textView4.setVisibility(8);
        } else {
            f7 = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = rf6.a0;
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
            addView(textView2, g2i.d(-1, -2.0f, i33, f8, 5.0f, f9, 0.0f));
        }
        a79 a79Var = new a79(2131624003, pm.M(f7), pm.M(f7), true, null);
        this.O = a79Var;
        ?? imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setAnimation(a79Var);
        imageView2.setVisibility(4);
        int i34 = ave.ri;
        bwe.s(imageView2, i34, wueVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = rf6.a0;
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
            addView((View) imageView2, g2i.d(14, 14.0f, i35, f26, 37.0f, f27, 0.0f));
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
            addView((View) imageView2, g2i.d(14, 14.0f, i36, f14, 33.0f, f15, 0.0f));
        }
        on onVar = new on(context);
        this.e = onVar;
        bwe.X(onVar, ave.u6, wueVar);
        onVar.setLines(1);
        onVar.setMaxLines(1);
        onVar.setSingleLine(true);
        onVar.setEllipsize(truncateAt);
        if (rf6.a0) {
            i11 = 5;
        } else {
            i11 = 3;
        }
        onVar.setGravity(i11 | 16);
        ws7.i(onVar);
        if (i == 1) {
            onVar.setTextSize(1, 13.0f);
            boolean z9 = rf6.a0;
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
            addView(onVar, g2i.d(-1, -2.0f, i37, f24, 34.0f, f25, 0.0f));
        } else {
            onVar.setTextSize(1, 13.0f);
            boolean z10 = rf6.a0;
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
            addView(onVar, g2i.d(-1, -2.0f, i38, f16, 30.0f, f17, 0.0f));
        }
        b86 b86Var = new b86(context);
        this.h = b86Var;
        b86Var.setProgressColor(ave.u0(i34, wueVar));
        boolean z11 = rf6.a0;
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
        addView(b86Var, g2i.d(-1, 2.0f, i39, f18, 54.0f, f19, 0.0f));
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.n = xg2Var;
        xg2Var.setVisibility(4);
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(2);
        boolean z12 = rf6.a0;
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
            addView(xg2Var, g2i.d(24, 24.0f, i40, f22, 36.0f, f23, 0.0f));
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
            addView(xg2Var, g2i.d(24, 24.0f, i41, f20, 28.0f, f21, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.M = spannableStringBuilder;
            spannableStringBuilder.setSpan(new nr3(), 0, 1, 0);
        }
    }

    @Override
    public final void G(boolean z) {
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
            canvas.drawLine(pm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, ave.V0(this.P));
        }
    }

    public final void b(boolean z, boolean z2) {
        xg2 xg2Var = this.n;
        if (xg2Var.getVisibility() != 0) {
            xg2Var.setVisibility(0);
        }
        xg2Var.a(z, z2);
    }

    public final void c(z77 z77Var, boolean z) {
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
        z77 z77Var2 = this.I;
        if (z77Var2 != null && z77Var != null && z77Var2.j1() != z77Var.j1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = z;
        this.I = z77Var;
        this.K = false;
        this.J = false;
        if (!z2) {
            this.R = 0L;
        }
        TLRPC.Document I0 = z77Var.I0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        String str7 = "";
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        jd0 jd0Var = this.b;
        if (I0 != null) {
            if (z77Var.W3()) {
                str = null;
                for (int i2 = 0; i2 < I0.attributes.size(); i2++) {
                    jvb jvbVar = I0.attributes.get(i2);
                    if ((jvbVar instanceof TLRPC.TL_documentAttributeAudio) && (((str5 = jvbVar.performer) != null && str5.length() != 0) || ((str6 = jvbVar.title) != null && str6.length() != 0))) {
                        str = z77Var.B1(true) + " - " + z77Var.D1(true);
                    }
                }
            } else {
                str = null;
            }
            if (!z77.Z4(z77Var.k) && !(z77Var.k.media instanceof fgc) && !z77.G3(I0, false)) {
                str2 = le4.D(I0);
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2) && (str4 = I0.mime_type) != null) {
                if (str4.startsWith("video")) {
                    if (z77.G3(I0, false)) {
                        str2 = rf6.M0(2131753924, null);
                    } else {
                        str2 = rf6.M0(2131753886, null);
                    }
                } else if (I0.mime_type.startsWith("image")) {
                    if (z77.G3(I0, false)) {
                        str2 = rf6.M0(2131753924, null);
                    } else {
                        str2 = rf6.M0(2131753901, null);
                    }
                } else if (I0.mime_type.startsWith("audio")) {
                    str2 = rf6.M0(2131753935, null);
                } else {
                    str2 = rf6.M0(2131753928, null);
                }
            }
            if (str == null) {
                str3 = str2;
            } else {
                str3 = str;
            }
            ArrayList arrayList = z77Var.b2;
            wue wueVar = this.P;
            CharSequence z1 = pm.z1(str3, arrayList, wueVar);
            if (z1 != null) {
                textView.setText(z1);
            } else {
                textView.setText(str3);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(pm.p1(str2, false));
            int lastIndexOf = str2.lastIndexOf(46);
            if (lastIndexOf != -1) {
                str7 = str2.substring(lastIndexOf + 1).toLowerCase();
            }
            textView3.setText(str7);
            TLRPC.PhotoSize y = le4.y(I0.thumbs, 320, false, null, false);
            TLRPC.PhotoSize y2 = le4.y(I0.thumbs, 40, false, null, false);
            if (y2 == y) {
                y = null;
            }
            if (!(y2 instanceof TLRPC.TL_photoSizeEmpty) && y2 != null) {
                ImageReceiver imageReceiver = jd0Var.getImageReceiver();
                if (y == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                imageReceiver.J0 = z3;
                ImageReceiver imageReceiver2 = jd0Var.getImageReceiver();
                if (y == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                imageReceiver2.K0 = z4;
                jd0Var.setVisibility(0);
                BitmapDrawable bitmapDrawable = z77Var.I1;
                jd0 jd0Var2 = this.b;
                if (bitmapDrawable != null) {
                    jd0Var2.l(tq5.d(y, I0), "40_40", null, null, z77Var.I1, null, 1, z77Var);
                } else {
                    jd0Var2.h(1, 0L, tq5.d(y, I0), tq5.d(y2, I0), z77Var, "40_40", "40_40_b", null);
                }
            } else {
                jd0Var.setVisibility(4);
                jd0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            }
            e();
            if (z77Var.C2() && !TextUtils.isEmpty(this.I.k.message)) {
                CharSequence z12 = pm.z1(this.I.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.I.b2, wueVar);
                this.N = z12;
                if (textView2 != null) {
                    if (z12 == null) {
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
            jd0Var.setVisibility(4);
            jd0Var.setImageBitmap(null);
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
            imageView.setImageResource(pm.p1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.L;
        jd0 jd0Var = this.b;
        if (str4 == null) {
            if (i != 0) {
                in2 K = ave.K(pm.M(42.0f), i);
                if (i == 2131231080) {
                    i2 = ave.ha;
                    i3 = ave.ca;
                } else if (i == 2131231077) {
                    i2 = ave.fa;
                    i3 = ave.ca;
                } else if (i == 2131231079) {
                    i2 = ave.ea;
                    i3 = ave.ca;
                } else if (i == 2131231078) {
                    i2 = ave.da;
                    i3 = ave.ca;
                } else {
                    i2 = ave.jj;
                    i3 = ave.ij;
                }
                wue wueVar = this.P;
                ave.A1(K, ave.u0(i2, wueVar), false);
                ave.A1(K, ave.u0(i3, wueVar), true);
                jd0Var.setImageDrawable(K);
            } else {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    jd0Var.setImageBitmap(null);
                    jd0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
        } else if (b != 3) {
            jd0Var.p(str4, "42_42", null);
        }
        jd0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - pm.M(12.0f)) - ave.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - ave.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.T;
        canvas.scale(f2, f2, (ave.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (ave.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = ave.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, ave.W0.getIntrinsicHeight() + measuredHeight);
        ave.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String o;
        z77 z77Var = this.I;
        if (z77Var != null && z77Var.I0() != null) {
            z77 z77Var2 = this.I;
            long j = z77Var2.k.date * 1000;
            long j2 = this.R;
            if (j2 == 0) {
                o = pm.j0(z77Var2.I0().size, false, false);
            } else {
                Locale locale = Locale.ENGLISH;
                o = zo6.o(pm.j0(j2, false, false), " / ", pm.j0(this.I.I0().size, false, false));
            }
            byte b = this.L;
            on onVar = this.e;
            if (b == 2) {
                onVar.setText(new SpannableStringBuilder().append((CharSequence) o).append(' ').append((CharSequence) this.M).append(' ').append(hj4.c(this.I, true, 2, onVar.getPaint())));
                this.r.setText(rf6.e1(this.I.k.date));
                return;
            }
            String a0 = rf6.a0("formatDateAtTime", null, 2131742092, rf6.D0().B0().format(new Date(j)), rf6.D0().o0().format(new Date(j)));
            onVar.setText(o + ", " + a0);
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
            transitionSet.setInterpolator((TimeInterpolator) t43.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        z77 z77Var = this.I;
        float f4 = 72.0f;
        int i2 = this.y;
        b86 b86Var = this.h;
        d79 d79Var = this.f;
        float f5 = 8.0f;
        on onVar = this.e;
        if (z77Var != null && z77Var.k.media != null) {
            this.K = false;
            if (!z77Var.y0 && !z77Var.z0 && this.w) {
                String t = le4.t(null, z77Var.I0());
                ls3.q(i2).a(t, this.I, this);
                this.J = le4.I(i2).V(t);
                d79Var.setVisibility(0);
                int i3 = 15;
                if (this.J) {
                    i = 15;
                } else {
                    i = 0;
                }
                a79 a79Var = this.O;
                a79Var.L(i);
                a79Var.h = true;
                if (z) {
                    d79Var.d();
                } else {
                    if (!this.J) {
                        i3 = 0;
                    }
                    a79Var.I(i3);
                    d79Var.invalidate();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) onVar.getLayoutParams();
                if (layoutParams != null) {
                    if (rf6.a0) {
                        f3 = 8.0f;
                    } else {
                        f3 = 86.0f;
                    }
                    layoutParams.leftMargin = pm.M(f3);
                    if (rf6.a0) {
                        f5 = 86.0f;
                    }
                    layoutParams.rightMargin = pm.M(f5);
                    onVar.requestLayout();
                }
                if (this.J) {
                    b86Var.setVisibility(0);
                    Float s = sq5.z().s(t);
                    if (s == null) {
                        s = Float.valueOf(0.0f);
                    }
                    b86Var.a(false, s.floatValue());
                    return;
                }
                b86Var.setVisibility(4);
                return;
            }
            d79Var.setVisibility(4);
            b86Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) onVar.getLayoutParams();
            if (layoutParams2 != null) {
                if (rf6.a0) {
                    f2 = 8.0f;
                } else {
                    f2 = 72.0f;
                }
                layoutParams2.leftMargin = pm.M(f2);
                if (!rf6.a0) {
                    f4 = 8.0f;
                }
                layoutParams2.rightMargin = pm.M(f4);
                onVar.requestLayout();
            }
            this.J = false;
            this.K = true;
            ls3.q(i2).v(this);
            return;
        }
        this.J = false;
        this.K = true;
        b86Var.setVisibility(4);
        b86Var.a(false, 0.0f);
        d79Var.setVisibility(4);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) onVar.getLayoutParams();
        if (layoutParams3 != null) {
            if (rf6.a0) {
                f = 8.0f;
            } else {
                f = 72.0f;
            }
            layoutParams3.leftMargin = pm.M(f);
            if (!rf6.a0) {
                f4 = 8.0f;
            }
            layoutParams3.rightMargin = pm.M(f4);
            onVar.requestLayout();
        }
        ls3.q(i2).v(this);
    }

    public wf0 getImageView() {
        return this.b;
    }

    public z77 getMessage() {
        return this.I;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public final void i(long j, long j2) {
        b86 b86Var = this.h;
        if (b86Var.getVisibility() != 0) {
            f(true);
        }
        this.R = j;
        e();
        b86Var.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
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
        ls3.q(this.y).v(this);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        xg2 xg2Var = this.n;
        if (xg2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(xg2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - pm.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = dd8.v(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                on onVar = this.e;
                onVar.layout(onVar.getLeft(), onVar.getTop() + measuredHeight, onVar.getRight(), onVar.getBottom() + measuredHeight);
                d79 d79Var = this.f;
                d79Var.layout(d79Var.getLeft(), d79Var.getTop() + measuredHeight, d79Var.getRight(), d79Var.getBottom() + measuredHeight);
                b86 b86Var = this.h;
                b86Var.layout(b86Var.getLeft(), (getMeasuredHeight() - b86Var.getMeasuredHeight()) - (this.x ? 1 : 0), b86Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.L;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + (this.x ? 1 : 0), 1073741824));
        } else if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), 1073741824));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), 1073741824));
            int measuredHeight = this.c.getMeasuredHeight() + pm.M(34.0f) + (this.x ? 1 : 0);
            if (this.N != null && (textView = this.s) != null && this.I.C2()) {
                this.U = true;
                textView.setText(pm.R(this.N, (String) this.I.b2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
                this.U = false;
                measuredHeight = dd8.v(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(zm4 zm4Var) {
        this.Q = zm4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        jd0 jd0Var = this.b;
        if (endsWith) {
            jd0Var.p("vthumb://0:".concat(str), null, null);
            jd0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            jd0Var.setVisibility(8);
        } else {
            jd0Var.p("thumb://0:".concat(str), null, null);
            jd0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(ds6 ds6Var) {
        String str;
        String str2 = ds6Var.c;
        int i = ds6Var.C;
        jd0 jd0Var = this.b;
        if (str2 != null) {
            jd0Var.p(str2, null, ave.L4);
            str = ds6Var.c;
        } else if (ds6Var.I != null) {
            if (ds6Var.b) {
                jd0Var.r();
                jd0Var.p("vthumb://" + i + ":" + ds6Var.I, null, ave.L4);
            } else {
                jd0Var.s(ds6Var.J, ds6Var.K, true);
                jd0Var.p("thumb://" + i + ":" + ds6Var.I, null, ave.L4);
            }
            str = ds6Var.I;
        } else {
            jd0Var.setImageDrawable(ave.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        le4.F(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (ds6Var.F != 0 && ds6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            int i2 = ds6Var.F;
            int i3 = ds6Var.G;
            sb.append(i2 + "x" + i3);
        }
        if (ds6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(pm.h0(ds6Var.E, false, false));
        }
        if (ds6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(pm.j0(ds6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(rf6.D0().y0().format(ds6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setProgressColor(ave.u0(ave.ri, this.P));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
