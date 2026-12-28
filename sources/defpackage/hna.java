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
public final class hna extends FrameLayout implements tie, yt3 {
    public final int H;
    public xa7 I;
    public boolean J;
    public boolean K;
    public final byte L;
    public final SpannableStringBuilder M;
    public CharSequence N;
    public final pa9 O;
    public final wie P;
    public kp4 Q;
    public long R;
    public boolean S;
    public float T;
    public boolean U;
    public float V;
    public final ImageView a;
    public final od0 b;
    public final TextView c;
    public final TextView d;
    public final mn e;
    public final sa9 f;
    public final ib6 h;
    public final ji2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    public hna(int i, wie wieVar, Context context) {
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
        int i22 = b6f.w0;
        this.y = i22;
        this.V = 1.0f;
        this.P = wieVar;
        this.L = i;
        this.H = au3.q(i22).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = ki6.a0;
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
            addView(imageView, nqh.d(42, 42.0f, i23, f34, 12.0f, f35, 0.0f));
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
            addView(imageView, nqh.d(40, 40.0f, i24, f, 8.0f, f2, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        rh4.w(textView, aje.kj, wieVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = ki6.a0;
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
            addView(textView, nqh.d(32, -2.0f, i25, f32, 28.0f, f33, 0.0f));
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
            addView(textView, nqh.d(32, -2.0f, i26, f3, 22.0f, f4, 0.0f));
        }
        od0 od0Var = new od0((byte) 9, context, this);
        this.b = od0Var;
        od0Var.setRoundRadius(nm.M(4.0f));
        boolean z3 = ki6.a0;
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
            addView(od0Var, nqh.d(42, 42.0f, i27, f30, 12.0f, f31, 0.0f));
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
            addView(od0Var, nqh.d(40, 40.0f, i28, f5, 8.0f, f6, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i29 = aje.A6;
        rh4.w(textView2, i29, wieVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        if (ki6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView2.setGravity(i5 | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = ki6.a0;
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
            addView(textView2, nqh.d(-1, -2.0f, i30, f28, 9.0f, f29, 0.0f));
            f7 = 14.0f;
        } else if (i == 2) {
            LinearLayout j = g59.j(context, 0);
            boolean z5 = ki6.a0;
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
            addView(j, nqh.d(-1, -2.0f, i31, f10, 5.0f, f11, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            cke.X(textView3, aje.u6, wieVar);
            textView3.setTextSize(1, 14.0f);
            f7 = 14.0f;
            if (!ki6.a0) {
                j.addView(textView2, nqh.l(1.0f, -2, -2));
                j.addView(textView3, nqh.m(0.0f, -2, -2, 4, 0, 0));
            } else {
                j.addView(textView3, nqh.l(0.0f, -2, -2));
                j.addView(textView2, nqh.m(1.0f, -2, -2, 0, 4, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            cke.X(textView4, i29, wieVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            if (ki6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            textView4.setGravity(i8 | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = ki6.a0;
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
            addView(textView4, nqh.d(-1, -2.0f, i32, f12, 30.0f, f13, 0.0f));
            textView4.setVisibility(8);
        } else {
            f7 = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = ki6.a0;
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
            addView(textView2, nqh.d(-1, -2.0f, i33, f8, 5.0f, f9, 0.0f));
        }
        pa9 pa9Var = new pa9(2131624003, nm.M(f7), nm.M(f7), true, null);
        this.O = pa9Var;
        ?? imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setAnimation(pa9Var);
        imageView2.setVisibility(4);
        int i34 = aje.ri;
        cke.s(imageView2, i34, wieVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = ki6.a0;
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
            addView((View) imageView2, nqh.d(14, 14.0f, i35, f26, 37.0f, f27, 0.0f));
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
            addView((View) imageView2, nqh.d(14, 14.0f, i36, f14, 33.0f, f15, 0.0f));
        }
        mn mnVar = new mn(context);
        this.e = mnVar;
        cke.X(mnVar, aje.u6, wieVar);
        mnVar.setLines(1);
        mnVar.setMaxLines(1);
        mnVar.setSingleLine(true);
        mnVar.setEllipsize(truncateAt);
        if (ki6.a0) {
            i11 = 5;
        } else {
            i11 = 3;
        }
        mnVar.setGravity(i11 | 16);
        yv7.i(mnVar);
        if (i == 1) {
            mnVar.setTextSize(1, 13.0f);
            boolean z9 = ki6.a0;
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
            addView(mnVar, nqh.d(-1, -2.0f, i37, f24, 34.0f, f25, 0.0f));
        } else {
            mnVar.setTextSize(1, 13.0f);
            boolean z10 = ki6.a0;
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
            addView(mnVar, nqh.d(-1, -2.0f, i38, f16, 30.0f, f17, 0.0f));
        }
        ib6 ib6Var = new ib6(context);
        this.h = ib6Var;
        ib6Var.setProgressColor(aje.u0(i34, wieVar));
        boolean z11 = ki6.a0;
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
        addView(ib6Var, nqh.d(-1, 2.0f, i39, f18, 54.0f, f19, 0.0f));
        ji2 ji2Var = new ji2(21, wieVar, context);
        this.n = ji2Var;
        ji2Var.setVisibility(4);
        ji2Var.b(-1, aje.X5, aje.e7);
        ji2Var.setDrawUnchecked(false);
        ji2Var.setDrawBackgroundAsArc(2);
        boolean z12 = ki6.a0;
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
            addView(ji2Var, nqh.d(24, 24.0f, i40, f22, 36.0f, f23, 0.0f));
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
            addView(ji2Var, nqh.d(24, 24.0f, i41, f20, 28.0f, f21, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.M = spannableStringBuilder;
            spannableStringBuilder.setSpan(new ct3(), 0, 1, 0);
        }
    }

    @Override
    public final void H(boolean z) {
        f(true);
        this.R = 0L;
        e();
    }

    @Override
    public final void T(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.R = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(nm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, aje.V0(this.P));
        }
    }

    public final void b(boolean z, boolean z2) {
        ji2 ji2Var = this.n;
        if (ji2Var.getVisibility() != 0) {
            ji2Var.setVisibility(0);
        }
        ji2Var.a(z, z2);
    }

    public final void c(xa7 xa7Var, boolean z) {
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
        xa7 xa7Var2 = this.I;
        if (xa7Var2 != null && xa7Var != null && xa7Var2.j1() != xa7Var.j1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = z;
        this.I = xa7Var;
        this.K = false;
        this.J = false;
        if (!z2) {
            this.R = 0L;
        }
        TLRPC.Document I0 = xa7Var.I0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        String str7 = "";
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        od0 od0Var = this.b;
        if (I0 != null) {
            if (xa7Var.V3()) {
                str = null;
                for (int i2 = 0; i2 < I0.attributes.size(); i2++) {
                    TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str5 = documentAttribute.performer) != null && str5.length() != 0) || ((str6 = documentAttribute.title) != null && str6.length() != 0))) {
                        str = xa7Var.B1(true) + " - " + xa7Var.D1(true);
                    }
                }
            } else {
                str = null;
            }
            if (!xa7.Y4(xa7Var.k) && !(xa7Var.k.media instanceof TLRPC.TL_messageMediaPhoto) && !xa7.F3(I0, false)) {
                str2 = og4.D(I0);
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2) && (str4 = I0.mime_type) != null) {
                if (str4.startsWith("video")) {
                    if (xa7.F3(I0, false)) {
                        str2 = ki6.M0(2131753924, null);
                    } else {
                        str2 = ki6.M0(2131753886, null);
                    }
                } else if (I0.mime_type.startsWith("image")) {
                    if (xa7.F3(I0, false)) {
                        str2 = ki6.M0(2131753924, null);
                    } else {
                        str2 = ki6.M0(2131753901, null);
                    }
                } else if (I0.mime_type.startsWith("audio")) {
                    str2 = ki6.M0(2131753935, null);
                } else {
                    str2 = ki6.M0(2131753928, null);
                }
            }
            if (str == null) {
                str3 = str2;
            } else {
                str3 = str;
            }
            ArrayList arrayList = xa7Var.b2;
            wie wieVar = this.P;
            CharSequence z1 = nm.z1(str3, arrayList, wieVar);
            if (z1 != null) {
                textView.setText(z1);
            } else {
                textView.setText(str3);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(nm.p1(str2, false));
            int lastIndexOf = str2.lastIndexOf(46);
            if (lastIndexOf != -1) {
                str7 = str2.substring(lastIndexOf + 1).toLowerCase();
            }
            textView3.setText(str7);
            TLRPC.PhotoSize y = og4.y(I0.thumbs, 320, false, null, false);
            TLRPC.PhotoSize y2 = og4.y(I0.thumbs, 40, false, null, false);
            if (y2 == y) {
                y = null;
            }
            if (!(y2 instanceof TLRPC.TL_photoSizeEmpty) && y2 != null) {
                ImageReceiver imageReceiver = od0Var.getImageReceiver();
                if (y == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                imageReceiver.J0 = z3;
                ImageReceiver imageReceiver2 = od0Var.getImageReceiver();
                if (y == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                imageReceiver2.K0 = z4;
                od0Var.setVisibility(0);
                BitmapDrawable bitmapDrawable = xa7Var.I1;
                od0 od0Var2 = this.b;
                if (bitmapDrawable != null) {
                    od0Var2.l(yt5.c(y, I0), "40_40", null, null, xa7Var.I1, null, 1, xa7Var);
                } else {
                    od0Var2.h(1, 0L, yt5.c(y, I0), yt5.c(y2, I0), xa7Var, "40_40", "40_40_b", null);
                }
            } else {
                od0Var.setVisibility(4);
                od0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            }
            e();
            if (xa7Var.B2() && !TextUtils.isEmpty(this.I.k.message)) {
                CharSequence z12 = nm.z1(this.I.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.I.b2, wieVar);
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
            od0Var.setVisibility(4);
            od0Var.setImageBitmap(null);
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
            imageView.setImageResource(nm.p1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.L;
        od0 od0Var = this.b;
        if (str4 == null) {
            if (i != 0) {
                vo2 K = aje.K(nm.M(42.0f), i);
                if (i == 2131231080) {
                    i2 = aje.ha;
                    i3 = aje.ca;
                } else if (i == 2131231077) {
                    i2 = aje.fa;
                    i3 = aje.ca;
                } else if (i == 2131231079) {
                    i2 = aje.ea;
                    i3 = aje.ca;
                } else if (i == 2131231078) {
                    i2 = aje.da;
                    i3 = aje.ca;
                } else {
                    i2 = aje.jj;
                    i3 = aje.ij;
                }
                wie wieVar = this.P;
                aje.A1(K, aje.u0(i2, wieVar), false);
                aje.A1(K, aje.u0(i3, wieVar), true);
                od0Var.setImageDrawable(K);
            } else {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    od0Var.setImageBitmap(null);
                    od0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
        } else if (b != 3) {
            od0Var.p(str4, "42_42", null);
        }
        od0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - nm.M(12.0f)) - aje.W0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - aje.W0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.T;
        canvas.scale(f2, f2, (aje.W0.getIntrinsicWidth() / 2.0f) + measuredWidth, (aje.W0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = aje.W0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, aje.W0.getIntrinsicHeight() + measuredHeight);
        aje.W0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String o;
        xa7 xa7Var = this.I;
        if (xa7Var != null && xa7Var.I0() != null) {
            xa7 xa7Var2 = this.I;
            long j = xa7Var2.k.date * 1000;
            long j2 = this.R;
            if (j2 == 0) {
                o = nm.j0(xa7Var2.I0().size, false, false);
            } else {
                Locale locale = Locale.ENGLISH;
                o = ss6.o(nm.j0(j2, false, false), " / ", nm.j0(this.I.I0().size, false, false));
            }
            byte b = this.L;
            mn mnVar = this.e;
            if (b == 2) {
                mnVar.setText(new SpannableStringBuilder().append((CharSequence) o).append(' ').append((CharSequence) this.M).append(' ').append(ul4.c(this.I, true, 2, mnVar.getPaint())));
                this.r.setText(ki6.e1(this.I.k.date));
                return;
            }
            String a0 = ki6.a0("formatDateAtTime", null, 2131742129, ki6.D0().B0().format(new Date(j)), ki6.D0().o0().format(new Date(j)));
            mnVar.setText(o + ", " + a0);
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
            transitionSet.setInterpolator((TimeInterpolator) h63.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        xa7 xa7Var = this.I;
        float f4 = 72.0f;
        int i2 = this.y;
        ib6 ib6Var = this.h;
        sa9 sa9Var = this.f;
        float f5 = 8.0f;
        mn mnVar = this.e;
        if (xa7Var != null && xa7Var.k.media != null) {
            this.K = false;
            if (!xa7Var.y0 && !xa7Var.z0 && this.w) {
                String t = og4.t(null, xa7Var.I0());
                au3.q(i2).a(t, this.I, this);
                this.J = og4.I(i2).V(t);
                sa9Var.setVisibility(0);
                int i3 = 15;
                if (this.J) {
                    i = 15;
                } else {
                    i = 0;
                }
                pa9 pa9Var = this.O;
                pa9Var.L(i);
                pa9Var.h = true;
                if (z) {
                    sa9Var.d();
                } else {
                    if (!this.J) {
                        i3 = 0;
                    }
                    pa9Var.I(i3);
                    sa9Var.invalidate();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mnVar.getLayoutParams();
                if (layoutParams != null) {
                    if (ki6.a0) {
                        f3 = 8.0f;
                    } else {
                        f3 = 86.0f;
                    }
                    layoutParams.leftMargin = nm.M(f3);
                    if (ki6.a0) {
                        f5 = 86.0f;
                    }
                    layoutParams.rightMargin = nm.M(f5);
                    mnVar.requestLayout();
                }
                if (this.J) {
                    ib6Var.setVisibility(0);
                    Float s = xt5.z().s(t);
                    if (s == null) {
                        s = Float.valueOf(0.0f);
                    }
                    ib6Var.a(false, s.floatValue());
                    return;
                }
                ib6Var.setVisibility(4);
                return;
            }
            sa9Var.setVisibility(4);
            ib6Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) mnVar.getLayoutParams();
            if (layoutParams2 != null) {
                if (ki6.a0) {
                    f2 = 8.0f;
                } else {
                    f2 = 72.0f;
                }
                layoutParams2.leftMargin = nm.M(f2);
                if (!ki6.a0) {
                    f4 = 8.0f;
                }
                layoutParams2.rightMargin = nm.M(f4);
                mnVar.requestLayout();
            }
            this.J = false;
            this.K = true;
            au3.q(i2).v(this);
            return;
        }
        this.J = false;
        this.K = true;
        ib6Var.setVisibility(4);
        ib6Var.a(false, 0.0f);
        sa9Var.setVisibility(4);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) mnVar.getLayoutParams();
        if (layoutParams3 != null) {
            if (ki6.a0) {
                f = 8.0f;
            } else {
                f = 72.0f;
            }
            layoutParams3.leftMargin = nm.M(f);
            if (!ki6.a0) {
                f4 = 8.0f;
            }
            layoutParams3.rightMargin = nm.M(f4);
            mnVar.requestLayout();
        }
        au3.q(i2).v(this);
    }

    public cg0 getImageView() {
        return this.b;
    }

    public xa7 getMessage() {
        return this.I;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public final void j(long j, long j2) {
        ib6 ib6Var = this.h;
        if (ib6Var.getVisibility() != 0) {
            f(true);
        }
        this.R = j;
        e();
        ib6Var.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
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
        au3.q(this.y).v(this);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ji2 ji2Var = this.n;
        if (ji2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(ji2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - nm.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = g59.v(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                mn mnVar = this.e;
                mnVar.layout(mnVar.getLeft(), mnVar.getTop() + measuredHeight, mnVar.getRight(), mnVar.getBottom() + measuredHeight);
                sa9 sa9Var = this.f;
                sa9Var.layout(sa9Var.getLeft(), sa9Var.getTop() + measuredHeight, sa9Var.getRight(), sa9Var.getBottom() + measuredHeight);
                ib6 ib6Var = this.h;
                ib6Var.layout(ib6Var.getLeft(), (getMeasuredHeight() - ib6Var.getMeasuredHeight()) - (this.x ? 1 : 0), ib6Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.L;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + (this.x ? 1 : 0), 1073741824));
        } else if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), 1073741824));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), 1073741824));
            int measuredHeight = this.c.getMeasuredHeight() + nm.M(34.0f) + (this.x ? 1 : 0);
            if (this.N != null && (textView = this.s) != null && this.I.B2()) {
                this.U = true;
                textView.setText(nm.R(this.N, (String) this.I.b2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
                this.U = false;
                measuredHeight = g59.v(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(kp4 kp4Var) {
        this.Q = kp4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        od0 od0Var = this.b;
        if (endsWith) {
            od0Var.p("vthumb://0:".concat(str), null, null);
            od0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            od0Var.setVisibility(8);
        } else {
            od0Var.p("thumb://0:".concat(str), null, null);
            od0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(uu6 uu6Var) {
        String str;
        String str2 = uu6Var.c;
        int i = uu6Var.C;
        od0 od0Var = this.b;
        if (str2 != null) {
            od0Var.p(str2, null, aje.L4);
            str = uu6Var.c;
        } else if (uu6Var.I != null) {
            if (uu6Var.b) {
                od0Var.r();
                od0Var.p("vthumb://" + i + ":" + uu6Var.I, null, aje.L4);
            } else {
                od0Var.s(uu6Var.J, uu6Var.K, true);
                od0Var.p("thumb://" + i + ":" + uu6Var.I, null, aje.L4);
            }
            str = uu6Var.I;
        } else {
            od0Var.setImageDrawable(aje.L4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        og4.F(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (uu6Var.F != 0 && uu6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            int i2 = uu6Var.F;
            int i3 = uu6Var.G;
            sb.append(i2 + "x" + i3);
        }
        if (uu6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(nm.h0(uu6Var.E, false, false));
        }
        if (uu6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(nm.j0(uu6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(ki6.D0().y0().format(uu6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setProgressColor(aje.u0(aje.ri, this.P));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
