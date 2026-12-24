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
public final class aya extends FrameLayout implements e8c, gx3 {
    public final int H;
    public fi7 I;
    public boolean J;
    public boolean K;
    public final byte L;
    public final SpannableStringBuilder M;
    public CharSequence N;
    public final vj9 O;
    public final h8c P;
    public pt4 Q;
    public long R;
    public boolean S;
    public float T;
    public boolean U;
    public float V;
    public final ImageView a;
    public final ge0 b;
    public final TextView c;
    public final TextView d;
    public final bo e;
    public final yj9 f;
    public final th6 h;
    public final fl2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    public aya(int i, h8c h8cVar, Context context) {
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
        int i22 = hwc.w0;
        this.y = i22;
        this.V = 1.0f;
        this.P = h8cVar;
        this.L = i;
        this.H = ix3.q(i22).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = xo6.a0;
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
            addView(imageView, mgf.d(42, 42.0f, i23, f34, 12.0f, f35, 0.0f));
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
            addView(imageView, mgf.d(40, 40.0f, i24, f, 8.0f, f2, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        rl4.w(textView, l8c.kj, h8cVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = xo6.a0;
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
            addView(textView, mgf.d(32, -2.0f, i25, f32, 28.0f, f33, 0.0f));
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
            addView(textView, mgf.d(32, -2.0f, i26, f3, 22.0f, f4, 0.0f));
        }
        ge0 ge0Var = new ge0((byte) 9, context, this);
        this.b = ge0Var;
        ge0Var.setRoundRadius(cn.M(4.0f));
        boolean z3 = xo6.a0;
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
            addView(ge0Var, mgf.d(42, 42.0f, i27, f30, 12.0f, f31, 0.0f));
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
            addView(ge0Var, mgf.d(40, 40.0f, i28, f5, 8.0f, f6, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i29 = l8c.A6;
        rl4.w(textView2, i29, h8cVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        if (xo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView2.setGravity(i5 | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = xo6.a0;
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
            addView(textView2, mgf.d(-1, -2.0f, i30, f28, 9.0f, f29, 0.0f));
            f7 = 14.0f;
        } else if (i == 2) {
            LinearLayout j = dg9.j(context, 0);
            boolean z5 = xo6.a0;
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
            addView(j, mgf.d(-1, -2.0f, i31, f10, 5.0f, f11, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            n9c.X(textView3, l8c.u6, h8cVar);
            textView3.setTextSize(1, 14.0f);
            f7 = 14.0f;
            if (!xo6.a0) {
                j.addView(textView2, mgf.l(1.0f, -2, -2));
                j.addView(textView3, mgf.m(0.0f, -2, -2, 4, 0, 0));
            } else {
                j.addView(textView3, mgf.l(0.0f, -2, -2));
                j.addView(textView2, mgf.m(1.0f, -2, -2, 0, 4, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            n9c.X(textView4, i29, h8cVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            if (xo6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            textView4.setGravity(i8 | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = xo6.a0;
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
            addView(textView4, mgf.d(-1, -2.0f, i32, f12, 30.0f, f13, 0.0f));
            textView4.setVisibility(8);
        } else {
            f7 = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = xo6.a0;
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
            addView(textView2, mgf.d(-1, -2.0f, i33, f8, 5.0f, f9, 0.0f));
        }
        vj9 vj9Var = new vj9(2131624003, cn.M(f7), cn.M(f7), true, null);
        this.O = vj9Var;
        ?? imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setAnimation(vj9Var);
        imageView2.setVisibility(4);
        int i34 = l8c.ri;
        n9c.s(imageView2, i34, h8cVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = xo6.a0;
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
            addView((View) imageView2, mgf.d(14, 14.0f, i35, f26, 37.0f, f27, 0.0f));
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
            addView((View) imageView2, mgf.d(14, 14.0f, i36, f14, 33.0f, f15, 0.0f));
        }
        bo boVar = new bo(context);
        this.e = boVar;
        n9c.X(boVar, l8c.u6, h8cVar);
        boVar.setLines(1);
        boVar.setMaxLines(1);
        boVar.setSingleLine(true);
        boVar.setEllipsize(truncateAt);
        if (xo6.a0) {
            i11 = 5;
        } else {
            i11 = 3;
        }
        boVar.setGravity(i11 | 16);
        j38.i(boVar);
        if (i == 1) {
            boVar.setTextSize(1, 13.0f);
            boolean z9 = xo6.a0;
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
            addView(boVar, mgf.d(-1, -2.0f, i37, f24, 34.0f, f25, 0.0f));
        } else {
            boVar.setTextSize(1, 13.0f);
            boolean z10 = xo6.a0;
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
            addView(boVar, mgf.d(-1, -2.0f, i38, f16, 30.0f, f17, 0.0f));
        }
        th6 th6Var = new th6(context);
        this.h = th6Var;
        th6Var.setProgressColor(l8c.u0(i34, h8cVar));
        boolean z11 = xo6.a0;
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
        addView(th6Var, mgf.d(-1, 2.0f, i39, f18, 54.0f, f19, 0.0f));
        fl2 fl2Var = new fl2(21, h8cVar, context);
        this.n = fl2Var;
        fl2Var.setVisibility(4);
        fl2Var.b(-1, l8c.X5, l8c.e7);
        fl2Var.setDrawUnchecked(false);
        fl2Var.setDrawBackgroundAsArc(2);
        boolean z12 = xo6.a0;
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
            addView(fl2Var, mgf.d(24, 24.0f, i40, f22, 36.0f, f23, 0.0f));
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
            addView(fl2Var, mgf.d(24, 24.0f, i41, f20, 28.0f, f21, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.M = spannableStringBuilder;
            spannableStringBuilder.setSpan(new kw3(), 0, 1, 0);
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
            canvas.drawLine(cn.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, l8c.V0(this.P));
        }
    }

    public final void b(boolean z, boolean z2) {
        fl2 fl2Var = this.n;
        if (fl2Var.getVisibility() != 0) {
            fl2Var.setVisibility(0);
        }
        fl2Var.a(z, z2);
    }

    public final void c(fi7 fi7Var, boolean z) {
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
        fi7 fi7Var2 = this.I;
        if (fi7Var2 != null && fi7Var != null && fi7Var2.i1() != fi7Var.i1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = z;
        this.I = fi7Var;
        this.K = false;
        this.J = false;
        if (!z2) {
            this.R = 0L;
        }
        TLRPC.Document I0 = fi7Var.I0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        String str7 = "";
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        ge0 ge0Var = this.b;
        if (I0 != null) {
            if (fi7Var.U3()) {
                str = null;
                for (int i2 = 0; i2 < I0.attributes.size(); i2++) {
                    TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str5 = documentAttribute.performer) != null && str5.length() != 0) || ((str6 = documentAttribute.title) != null && str6.length() != 0))) {
                        str = fi7Var.A1(true) + " - " + fi7Var.C1(true);
                    }
                }
            } else {
                str = null;
            }
            if (!fi7.X4(fi7Var.k) && !(fi7Var.k.media instanceof TLRPC.TL_messageMediaPhoto) && !fi7.E3(I0, false)) {
                str2 = ok4.D(I0);
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2) && (str4 = I0.mime_type) != null) {
                if (str4.startsWith("video")) {
                    if (fi7.E3(I0, false)) {
                        str2 = xo6.M0(2131753924, null);
                    } else {
                        str2 = xo6.M0(2131753886, null);
                    }
                } else if (I0.mime_type.startsWith("image")) {
                    if (fi7.E3(I0, false)) {
                        str2 = xo6.M0(2131753924, null);
                    } else {
                        str2 = xo6.M0(2131753901, null);
                    }
                } else if (I0.mime_type.startsWith("audio")) {
                    str2 = xo6.M0(2131753935, null);
                } else {
                    str2 = xo6.M0(2131753928, null);
                }
            }
            if (str == null) {
                str3 = str2;
            } else {
                str3 = str;
            }
            ArrayList arrayList = fi7Var.b2;
            h8c h8cVar = this.P;
            CharSequence z1 = cn.z1(str3, arrayList, h8cVar);
            if (z1 != null) {
                textView.setText(z1);
            } else {
                textView.setText(str3);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(cn.p1(str2, false));
            int lastIndexOf = str2.lastIndexOf(46);
            if (lastIndexOf != -1) {
                str7 = str2.substring(lastIndexOf + 1).toLowerCase();
            }
            textView3.setText(str7);
            TLRPC.PhotoSize y = ok4.y(I0.thumbs, 320, false, null, false);
            TLRPC.PhotoSize y2 = ok4.y(I0.thumbs, 40, false, null, false);
            if (y2 == y) {
                y = null;
            }
            if (!(y2 instanceof TLRPC.TL_photoSizeEmpty) && y2 != null) {
                ImageReceiver imageReceiver = ge0Var.getImageReceiver();
                if (y == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                imageReceiver.J0 = z3;
                ImageReceiver imageReceiver2 = ge0Var.getImageReceiver();
                if (y == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                imageReceiver2.K0 = z4;
                ge0Var.setVisibility(0);
                if (fi7Var.I1 != null) {
                    ge0Var.l(xz5.c(y, I0), "40_40", null, null, fi7Var.I1, null, 1, fi7Var);
                } else {
                    ge0Var.h(1, 0L, xz5.c(y, I0), xz5.c(y2, I0), fi7Var, "40_40", "40_40_b", null);
                }
            } else {
                ge0Var.setVisibility(4);
                ge0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            }
            e();
            if (fi7Var.A2() && !TextUtils.isEmpty(this.I.k.message)) {
                CharSequence z12 = cn.z1(this.I.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.I.b2, h8cVar);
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
            ge0Var.setVisibility(4);
            ge0Var.setImageBitmap(null);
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
            imageView.setImageResource(cn.p1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.L;
        ge0 ge0Var = this.b;
        if (str4 == null) {
            if (i != 0) {
                sr2 K = l8c.K(cn.M(42.0f), i);
                if (i == 2131231080) {
                    i2 = l8c.ha;
                    i3 = l8c.ca;
                } else if (i == 2131231077) {
                    i2 = l8c.fa;
                    i3 = l8c.ca;
                } else if (i == 2131231079) {
                    i2 = l8c.ea;
                    i3 = l8c.ca;
                } else if (i == 2131231078) {
                    i2 = l8c.da;
                    i3 = l8c.ca;
                } else {
                    i2 = l8c.jj;
                    i3 = l8c.ij;
                }
                h8c h8cVar = this.P;
                l8c.A1(K, l8c.u0(i2, h8cVar), false);
                l8c.A1(K, l8c.u0(i3, h8cVar), true);
                ge0Var.setImageDrawable(K);
            } else {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    ge0Var.setImageBitmap(null);
                    ge0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
        } else if (b != 3) {
            ge0Var.p(str4, "42_42", null);
        }
        ge0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - cn.M(12.0f)) - l8c.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - l8c.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.T;
        canvas.scale(f2, f2, (l8c.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (l8c.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = l8c.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, l8c.W0.getIntrinsicHeight() + measuredHeight);
        l8c.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String m;
        fi7 fi7Var = this.I;
        if (fi7Var != null && fi7Var.I0() != null) {
            fi7 fi7Var2 = this.I;
            long j = fi7Var2.k.date * 1000;
            long j2 = this.R;
            if (j2 == 0) {
                m = cn.j0(fi7Var2.I0().size, false, false);
            } else {
                Locale locale = Locale.ENGLISH;
                m = yz6.m(cn.j0(j2, false, false), " / ", cn.j0(this.I.I0().size, false, false));
            }
            byte b = this.L;
            bo boVar = this.e;
            if (b == 2) {
                boVar.setText(new SpannableStringBuilder().append((CharSequence) m).append(' ').append((CharSequence) this.M).append(' ').append(xp4.c(this.I, true, 2, boVar.getPaint())));
                this.r.setText(xo6.e1(this.I.k.date));
                return;
            }
            String a0 = xo6.a0("formatDateAtTime", null, 2131742126, xo6.D0().B0().format(new Date(j)), xo6.D0().o0().format(new Date(j)));
            boVar.setText(m + ", " + a0);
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
            transitionSet.setInterpolator((TimeInterpolator) m93.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        fi7 fi7Var = this.I;
        float f4 = 72.0f;
        int i2 = this.y;
        th6 th6Var = this.h;
        yj9 yj9Var = this.f;
        float f5 = 8.0f;
        bo boVar = this.e;
        if (fi7Var != null && fi7Var.k.media != null) {
            this.K = false;
            if (!fi7Var.y0 && !fi7Var.z0 && this.w) {
                String t = ok4.t(null, fi7Var.I0());
                ix3.q(i2).a(t, this.I, this);
                this.J = ok4.I(i2).V(t);
                yj9Var.setVisibility(0);
                int i3 = 15;
                if (this.J) {
                    i = 15;
                } else {
                    i = 0;
                }
                vj9 vj9Var = this.O;
                vj9Var.L(i);
                vj9Var.h = true;
                if (z) {
                    yj9Var.d();
                } else {
                    if (!this.J) {
                        i3 = 0;
                    }
                    vj9Var.I(i3);
                    yj9Var.invalidate();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) boVar.getLayoutParams();
                if (layoutParams != null) {
                    if (xo6.a0) {
                        f3 = 8.0f;
                    } else {
                        f3 = 86.0f;
                    }
                    layoutParams.leftMargin = cn.M(f3);
                    if (xo6.a0) {
                        f5 = 86.0f;
                    }
                    layoutParams.rightMargin = cn.M(f5);
                    boVar.requestLayout();
                }
                if (this.J) {
                    th6Var.setVisibility(0);
                    Float s = wz5.z().s(t);
                    if (s == null) {
                        s = Float.valueOf(0.0f);
                    }
                    th6Var.a(false, s.floatValue());
                    return;
                }
                th6Var.setVisibility(4);
                return;
            }
            yj9Var.setVisibility(4);
            th6Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) boVar.getLayoutParams();
            if (layoutParams2 != null) {
                if (xo6.a0) {
                    f2 = 8.0f;
                } else {
                    f2 = 72.0f;
                }
                layoutParams2.leftMargin = cn.M(f2);
                if (!xo6.a0) {
                    f4 = 8.0f;
                }
                layoutParams2.rightMargin = cn.M(f4);
                boVar.requestLayout();
            }
            this.J = false;
            this.K = true;
            ix3.q(i2).v(this);
            return;
        }
        this.J = false;
        this.K = true;
        th6Var.setVisibility(4);
        th6Var.a(false, 0.0f);
        yj9Var.setVisibility(4);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) boVar.getLayoutParams();
        if (layoutParams3 != null) {
            if (xo6.a0) {
                f = 8.0f;
            } else {
                f = 72.0f;
            }
            layoutParams3.leftMargin = cn.M(f);
            if (!xo6.a0) {
                f4 = 8.0f;
            }
            layoutParams3.rightMargin = cn.M(f4);
            boVar.requestLayout();
        }
        ix3.q(i2).v(this);
    }

    public yg0 getImageView() {
        return this.b;
    }

    public fi7 getMessage() {
        return this.I;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public final void i(long j, long j2) {
        th6 th6Var = this.h;
        if (th6Var.getVisibility() != 0) {
            f(true);
        }
        this.R = j;
        e();
        th6Var.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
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
        ix3.q(this.y).v(this);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        fl2 fl2Var = this.n;
        if (fl2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(fl2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - cn.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = dg9.w(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                bo boVar = this.e;
                boVar.layout(boVar.getLeft(), boVar.getTop() + measuredHeight, boVar.getRight(), boVar.getBottom() + measuredHeight);
                yj9 yj9Var = this.f;
                yj9Var.layout(yj9Var.getLeft(), yj9Var.getTop() + measuredHeight, yj9Var.getRight(), yj9Var.getBottom() + measuredHeight);
                th6 th6Var = this.h;
                th6Var.layout(th6Var.getLeft(), (getMeasuredHeight() - th6Var.getMeasuredHeight()) - (this.x ? 1 : 0), th6Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.L;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + (this.x ? 1 : 0), 1073741824));
        } else if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
            int measuredHeight = this.c.getMeasuredHeight() + cn.M(34.0f) + (this.x ? 1 : 0);
            if (this.N != null && (textView = this.s) != null && this.I.A2()) {
                this.U = true;
                textView.setText(cn.R(this.N, (String) this.I.b2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
                this.U = false;
                measuredHeight = dg9.w(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(pt4 pt4Var) {
        this.Q = pt4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        ge0 ge0Var = this.b;
        if (endsWith) {
            ge0Var.p("vthumb://0:".concat(str), null, null);
            ge0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            ge0Var.setVisibility(8);
        } else {
            ge0Var.p("thumb://0:".concat(str), null, null);
            ge0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(a27 a27Var) {
        String str;
        String str2 = a27Var.c;
        int i = a27Var.C;
        ge0 ge0Var = this.b;
        if (str2 != null) {
            ge0Var.p(str2, null, l8c.L4);
            str = a27Var.c;
        } else if (a27Var.I != null) {
            if (a27Var.b) {
                ge0Var.r();
                ge0Var.p("vthumb://" + i + ":" + a27Var.I, null, l8c.L4);
            } else {
                ge0Var.s(a27Var.J, a27Var.K, true);
                ge0Var.p("thumb://" + i + ":" + a27Var.I, null, l8c.L4);
            }
            str = a27Var.I;
        } else {
            ge0Var.setImageDrawable(l8c.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        ok4.F(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (a27Var.F != 0 && a27Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            int i2 = a27Var.F;
            int i3 = a27Var.G;
            sb.append(i2 + "x" + i3);
        }
        if (a27Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(cn.h0(a27Var.E, false, false));
        }
        if (a27Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(cn.j0(a27Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(xo6.D0().y0().format(a27Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setProgressColor(l8c.u0(l8c.ri, this.P));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
