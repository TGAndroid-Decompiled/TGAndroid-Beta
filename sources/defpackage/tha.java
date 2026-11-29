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
public final class tha extends FrameLayout implements tqb, qr3 {
    public final int E;
    public s67 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final q49 L;
    public final wqb M;
    public xl4 N;
    public long O;
    public boolean P;
    public float Q;
    public boolean R;
    public float S;
    public final ImageView a;
    public final mc0 b;
    public final TextView c;
    public final TextView d;
    public final gn e;
    public final t49 f;
    public final l66 h;
    public final vh2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    public tha(int i, wqb wqbVar, Context context) {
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
        int i22 = aec.t0;
        this.y = i22;
        this.S = 1.0f;
        this.M = wqbVar;
        this.I = i;
        this.E = sr3.q(i22).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = nd6.a0;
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
            addView(imageView, dve.d(42, 42.0f, i23, f34, 12.0f, f35, 0.0f));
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
            addView(imageView, dve.d(40, 40.0f, i24, f, 8.0f, f2, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        te4.w(textView, brb.sj, wqbVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = nd6.a0;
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
            addView(textView, dve.d(32, -2.0f, i25, f32, 28.0f, f33, 0.0f));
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
            addView(textView, dve.d(32, -2.0f, i26, f3, 22.0f, f4, 0.0f));
        }
        mc0 mc0Var = new mc0((byte) 9, context, this);
        this.b = mc0Var;
        mc0Var.setRoundRadius(hm.L(4.0f));
        boolean z3 = nd6.a0;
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
            addView(mc0Var, dve.d(42, 42.0f, i27, f30, 12.0f, f31, 0.0f));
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
            addView(mc0Var, dve.d(40, 40.0f, i28, f5, 8.0f, f6, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i29 = brb.G6;
        te4.w(textView2, i29, wqbVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        if (nd6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView2.setGravity(i5 | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = nd6.a0;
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
            addView(textView2, dve.d(-1, -2.0f, i30, f28, 9.0f, f29, 0.0f));
            f7 = 14.0f;
        } else if (i == 2) {
            LinearLayout j = mk9.j(context, 0);
            boolean z5 = nd6.a0;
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
            addView(j, dve.d(-1, -2.0f, i31, f10, 5.0f, f11, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            asb.X(textView3, brb.A6, wqbVar);
            textView3.setTextSize(1, 14.0f);
            f7 = 14.0f;
            if (!nd6.a0) {
                j.addView(textView2, dve.l(1.0f, -2, -2));
                j.addView(textView3, dve.m(0.0f, -2, -2, 4, 0, 0));
            } else {
                j.addView(textView3, dve.l(0.0f, -2, -2));
                j.addView(textView2, dve.m(1.0f, -2, -2, 0, 4, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            asb.X(textView4, i29, wqbVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            if (nd6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            textView4.setGravity(i8 | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = nd6.a0;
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
            addView(textView4, dve.d(-1, -2.0f, i32, f12, 30.0f, f13, 0.0f));
            textView4.setVisibility(8);
        } else {
            f7 = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = nd6.a0;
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
            addView(textView2, dve.d(-1, -2.0f, i33, f8, 5.0f, f9, 0.0f));
        }
        q49 q49Var = new q49(2131624003, hm.L(f7), hm.L(f7), true, null);
        this.L = q49Var;
        ?? imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setAnimation(q49Var);
        imageView2.setVisibility(4);
        int i34 = brb.zi;
        asb.s(imageView2, i34, wqbVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = nd6.a0;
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
            addView((View) imageView2, dve.d(14, 14.0f, i35, f26, 37.0f, f27, 0.0f));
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
            addView((View) imageView2, dve.d(14, 14.0f, i36, f14, 33.0f, f15, 0.0f));
        }
        gn gnVar = new gn(context);
        this.e = gnVar;
        asb.X(gnVar, brb.A6, wqbVar);
        gnVar.setLines(1);
        gnVar.setMaxLines(1);
        gnVar.setSingleLine(true);
        gnVar.setEllipsize(truncateAt);
        if (nd6.a0) {
            i11 = 5;
        } else {
            i11 = 3;
        }
        gnVar.setGravity(i11 | 16);
        op7.i(gnVar);
        if (i == 1) {
            gnVar.setTextSize(1, 13.0f);
            boolean z9 = nd6.a0;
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
            addView(gnVar, dve.d(-1, -2.0f, i37, f24, 34.0f, f25, 0.0f));
        } else {
            gnVar.setTextSize(1, 13.0f);
            boolean z10 = nd6.a0;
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
            addView(gnVar, dve.d(-1, -2.0f, i38, f16, 30.0f, f17, 0.0f));
        }
        l66 l66Var = new l66(context);
        this.h = l66Var;
        l66Var.setProgressColor(brb.v0(i34, wqbVar));
        boolean z11 = nd6.a0;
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
        addView(l66Var, dve.d(-1, 2.0f, i39, f18, 54.0f, f19, 0.0f));
        vh2 vh2Var = new vh2(21, wqbVar, context);
        this.n = vh2Var;
        vh2Var.setVisibility(4);
        vh2Var.b(-1, brb.d6, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(2);
        boolean z12 = nd6.a0;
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
            addView(vh2Var, dve.d(24, 24.0f, i40, f22, 36.0f, f23, 0.0f));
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
            addView(vh2Var, dve.d(24, 24.0f, i41, f20, 28.0f, f21, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.J = spannableStringBuilder;
            spannableStringBuilder.setSpan(new uq3(), 0, 1, 0);
        }
    }

    @Override
    public final void A(boolean z) {
        f(true);
        this.O = 0L;
        e();
    }

    @Override
    public final void N(String str) {
        this.h.a(true, 1.0f);
        f(true);
        this.O = 0L;
        e();
    }

    public final void a(Canvas canvas) {
        if (this.x) {
            canvas.drawLine(hm.L(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, brb.U0("paintDivider", this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        vh2 vh2Var = this.n;
        if (vh2Var.getVisibility() != 0) {
            vh2Var.setVisibility(0);
        }
        vh2Var.a(z, z2);
    }

    public final void c(s67 s67Var, boolean z) {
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
        s67 s67Var2 = this.F;
        if (s67Var2 != null && s67Var != null && s67Var2.e1() != s67Var.e1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = z;
        this.F = s67Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document F0 = s67Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        String str7 = "";
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        mc0 mc0Var = this.b;
        if (F0 != null) {
            if (s67Var.I3()) {
                str = null;
                for (int i2 = 0; i2 < F0.attributes.size(); i2++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str5 = documentAttribute.performer) != null && str5.length() != 0) || ((str6 = documentAttribute.title) != null && str6.length() != 0))) {
                        str = s67Var.w1(true) + " - " + s67Var.y1(true);
                    }
                }
            } else {
                str = null;
            }
            if (!s67.K4(s67Var.k) && !(s67Var.k.media instanceof TLRPC.TL_messageMediaPhoto) && !s67.s3(F0, false)) {
                str2 = ad4.B(F0);
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2) && (str4 = F0.mime_type) != null) {
                if (str4.startsWith("video")) {
                    if (s67.s3(F0, false)) {
                        str2 = nd6.M0(2131753932, null);
                    } else {
                        str2 = nd6.M0(2131753894, null);
                    }
                } else if (F0.mime_type.startsWith("image")) {
                    if (s67.s3(F0, false)) {
                        str2 = nd6.M0(2131753932, null);
                    } else {
                        str2 = nd6.M0(2131753909, null);
                    }
                } else if (F0.mime_type.startsWith("audio")) {
                    str2 = nd6.M0(2131753943, null);
                } else {
                    str2 = nd6.M0(2131753936, null);
                }
            }
            if (str == null) {
                str3 = str2;
            } else {
                str3 = str;
            }
            ArrayList arrayList = s67Var.a2;
            wqb wqbVar = this.M;
            CharSequence v1 = hm.v1(str3, arrayList, wqbVar);
            if (v1 != null) {
                textView.setText(v1);
            } else {
                textView.setText(str3);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(hm.l1(str2, false));
            int lastIndexOf = str2.lastIndexOf(46);
            if (lastIndexOf != -1) {
                str7 = str2.substring(lastIndexOf + 1).toLowerCase();
            }
            textView3.setText(str7);
            TLRPC.PhotoSize w = ad4.w(F0.thumbs, 320, false, null, false);
            TLRPC.PhotoSize w2 = ad4.w(F0.thumbs, 40, false, null, false);
            if (w2 == w) {
                w = null;
            }
            if (!(w2 instanceof TLRPC.TL_photoSizeEmpty) && w2 != null) {
                ImageReceiver imageReceiver = mc0Var.getImageReceiver();
                if (w == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                imageReceiver.G0 = z3;
                ImageReceiver imageReceiver2 = mc0Var.getImageReceiver();
                if (w == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                imageReceiver2.H0 = z4;
                mc0Var.setVisibility(0);
                if (s67Var.I1 != null) {
                    mc0Var.m(ep5.c(w, F0), "40_40", null, null, s67Var.I1, null, 1, s67Var);
                } else {
                    mc0Var.i(1, 0L, ep5.c(w, F0), ep5.c(w2, F0), s67Var, "40_40", "40_40_b", null);
                }
            } else {
                mc0Var.setVisibility(4);
                mc0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            }
            e();
            if (s67Var.r2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence v12 = hm.v1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.a2, wqbVar);
                this.K = v12;
                if (textView2 != null) {
                    if (v12 == null) {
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
            mc0Var.setVisibility(4);
            mc0Var.setImageBitmap(null);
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
            imageView.setImageResource(hm.l1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.I;
        mc0 mc0Var = this.b;
        if (str4 == null) {
            if (i != 0) {
                go2 M = brb.M(hm.L(42.0f), i);
                if (i == 2131231077) {
                    i2 = brb.na;
                    i3 = brb.ia;
                } else if (i == 2131231074) {
                    i2 = brb.la;
                    i3 = brb.ia;
                } else if (i == 2131231076) {
                    i2 = brb.ka;
                    i3 = brb.ia;
                } else if (i == 2131231075) {
                    i2 = brb.ja;
                    i3 = brb.ia;
                } else {
                    i2 = brb.rj;
                    i3 = brb.qj;
                }
                wqb wqbVar = this.M;
                brb.z1(M, brb.v0(i2, wqbVar), false);
                brb.z1(M, brb.v0(i3, wqbVar), true);
                mc0Var.setImageDrawable(M);
            } else {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    mc0Var.setImageBitmap(null);
                    mc0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
        } else if (b != 3) {
            mc0Var.p(str4, "42_42", null);
        }
        mc0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - hm.L(12.0f)) - brb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - brb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (brb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (brb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = brb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, brb.Y0.getIntrinsicHeight() + measuredHeight);
        brb.Y0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String y;
        s67 s67Var = this.F;
        if (s67Var != null && s67Var.F0() != null) {
            s67 s67Var2 = this.F;
            long j = s67Var2.k.date * 1000;
            long j2 = this.O;
            if (j2 == 0) {
                y = hm.i0(s67Var2.F0().size, false, false);
            } else {
                Locale locale = Locale.ENGLISH;
                y = te4.y(hm.i0(j2, false, false), " / ", hm.i0(this.F.F0().size, false, false));
            }
            byte b = this.I;
            gn gnVar = this.e;
            if (b == 2) {
                gnVar.setText(new SpannableStringBuilder().append((CharSequence) y).append(' ').append((CharSequence) this.J).append(' ').append(fi4.c(this.F, true, 2, gnVar.getPaint())));
                this.r.setText(nd6.e1(this.F.k.date));
                return;
            }
            String a0 = nd6.a0("formatDateAtTime", null, 2131742382, nd6.D0().B0().format(new Date(j)), nd6.D0().o0().format(new Date(j)));
            gnVar.setText(y + ", " + a0);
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
            transitionSet.setInterpolator((TimeInterpolator) r53.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        s67 s67Var = this.F;
        float f4 = 72.0f;
        int i2 = this.y;
        l66 l66Var = this.h;
        t49 t49Var = this.f;
        float f5 = 8.0f;
        gn gnVar = this.e;
        if (s67Var != null && s67Var.k.media != null) {
            this.H = false;
            if (!s67Var.y0 && !s67Var.z0 && this.w) {
                String r = ad4.r(null, s67Var.F0());
                sr3.q(i2).a(r, this.F, this);
                this.G = ad4.G(i2).S(r);
                t49Var.setVisibility(0);
                int i3 = 15;
                if (this.G) {
                    i = 15;
                } else {
                    i = 0;
                }
                q49 q49Var = this.L;
                q49Var.K(i);
                q49Var.h = true;
                if (z) {
                    t49Var.d();
                } else {
                    if (!this.G) {
                        i3 = 0;
                    }
                    q49Var.H(i3);
                    t49Var.invalidate();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gnVar.getLayoutParams();
                if (layoutParams != null) {
                    if (nd6.a0) {
                        f3 = 8.0f;
                    } else {
                        f3 = 86.0f;
                    }
                    layoutParams.leftMargin = hm.L(f3);
                    if (nd6.a0) {
                        f5 = 86.0f;
                    }
                    layoutParams.rightMargin = hm.L(f5);
                    gnVar.requestLayout();
                }
                if (this.G) {
                    l66Var.setVisibility(0);
                    Float s = dp5.z().s(r);
                    if (s == null) {
                        s = Float.valueOf(0.0f);
                    }
                    l66Var.a(false, s.floatValue());
                    return;
                }
                l66Var.setVisibility(4);
                return;
            }
            t49Var.setVisibility(4);
            l66Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) gnVar.getLayoutParams();
            if (layoutParams2 != null) {
                if (nd6.a0) {
                    f2 = 8.0f;
                } else {
                    f2 = 72.0f;
                }
                layoutParams2.leftMargin = hm.L(f2);
                if (!nd6.a0) {
                    f4 = 8.0f;
                }
                layoutParams2.rightMargin = hm.L(f4);
                gnVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            sr3.q(i2).v(this);
            return;
        }
        this.G = false;
        this.H = true;
        l66Var.setVisibility(4);
        l66Var.a(false, 0.0f);
        t49Var.setVisibility(4);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) gnVar.getLayoutParams();
        if (layoutParams3 != null) {
            if (nd6.a0) {
                f = 8.0f;
            } else {
                f = 72.0f;
            }
            layoutParams3.leftMargin = hm.L(f);
            if (!nd6.a0) {
                f4 = 8.0f;
            }
            layoutParams3.rightMargin = hm.L(f4);
            gnVar.requestLayout();
        }
        sr3.q(i2).v(this);
    }

    public df0 getImageView() {
        return this.b;
    }

    public s67 getMessage() {
        return this.F;
    }

    @Override
    public int getObserverTag() {
        return this.E;
    }

    @Override
    public final void h(long j, long j2) {
        l66 l66Var = this.h;
        if (l66Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        l66Var.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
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
        sr3.q(this.y).v(this);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        vh2 vh2Var = this.n;
        if (vh2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(vh2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - hm.L(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = mk9.w(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                gn gnVar = this.e;
                gnVar.layout(gnVar.getLeft(), gnVar.getTop() + measuredHeight, gnVar.getRight(), gnVar.getBottom() + measuredHeight);
                t49 t49Var = this.f;
                t49Var.layout(t49Var.getLeft(), t49Var.getTop() + measuredHeight, t49Var.getRight(), t49Var.getBottom() + measuredHeight);
                l66 l66Var = this.h;
                l66Var.layout(l66Var.getLeft(), (getMeasuredHeight() - l66Var.getMeasuredHeight()) - (this.x ? 1 : 0), l66Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.I;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(64.0f) + (this.x ? 1 : 0), 1073741824));
        } else if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), 1073741824));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), 1073741824));
            int measuredHeight = this.c.getMeasuredHeight() + hm.L(34.0f) + (this.x ? 1 : 0);
            if (this.K != null && (textView = this.s) != null && this.F.r2()) {
                this.R = true;
                textView.setText(hm.Q(this.K, (String) this.F.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
                this.R = false;
                measuredHeight = mk9.w(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(xl4 xl4Var) {
        this.N = xl4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        mc0 mc0Var = this.b;
        if (endsWith) {
            mc0Var.p("vthumb://0:".concat(str), null, null);
            mc0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            mc0Var.setVisibility(8);
        } else {
            mc0Var.p("thumb://0:".concat(str), null, null);
            mc0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(lq6 lq6Var) {
        String str;
        String str2 = lq6Var.c;
        int i = lq6Var.C;
        mc0 mc0Var = this.b;
        if (str2 != null) {
            mc0Var.p(str2, null, brb.R4);
            str = lq6Var.c;
        } else if (lq6Var.I != null) {
            if (lq6Var.b) {
                mc0Var.r();
                mc0Var.p("vthumb://" + i + ":" + lq6Var.I, null, brb.R4);
            } else {
                mc0Var.s(lq6Var.J, lq6Var.K, true);
                mc0Var.p("thumb://" + i + ":" + lq6Var.I, null, brb.R4);
            }
            str = lq6Var.I;
        } else {
            mc0Var.setImageDrawable(brb.R4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        ad4.D(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (lq6Var.F != 0 && lq6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            int i2 = lq6Var.F;
            int i3 = lq6Var.G;
            sb.append(i2 + "x" + i3);
        }
        if (lq6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(hm.g0(lq6Var.E, false, false));
        }
        if (lq6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(hm.i0(lq6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(nd6.D0().y0().format(lq6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setProgressColor(brb.v0(brb.zi, this.M));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}
