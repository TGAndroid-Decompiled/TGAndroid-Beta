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
public final class dna extends FrameLayout implements fwb, us3 {
    public final int E;
    public pa7 F;
    public boolean G;
    public boolean H;
    public final byte I;
    public final SpannableStringBuilder J;
    public CharSequence K;
    public final ia9 L;
    public final iwb M;
    public bo4 N;
    public long O;
    public boolean P;
    public float Q;
    public boolean R;
    public float S;
    public final ImageView a;
    public final uc0 b;
    public final TextView c;
    public final TextView d;
    public final an e;
    public final la9 f;
    public final ha6 h;
    public final mi2 n;
    public final TextView r;
    public final TextView s;
    public boolean w;
    public boolean x;
    public final int y;

    public dna(int i, iwb iwbVar, Context context) {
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
        int i22 = njc.t0;
        this.y = i22;
        this.S = 1.0f;
        this.M = iwbVar;
        this.I = i;
        this.E = ws3.q(i22).k();
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        boolean z = kh6.a0;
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
            addView(imageView, k1f.d(42, 42.0f, i23, f34, 12.0f, f35, 0.0f));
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
            addView(imageView, k1f.d(40, 40.0f, i24, f, 8.0f, f2, 0.0f));
        }
        TextView textView = new TextView(context);
        this.d = textView;
        bh4.w(textView, nwb.qj, iwbVar, 1, 14.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setImportantForAccessibility(2);
        boolean z2 = kh6.a0;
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
            addView(textView, k1f.d(32, -2.0f, i25, f32, 28.0f, f33, 0.0f));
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
            addView(textView, k1f.d(32, -2.0f, i26, f3, 22.0f, f4, 0.0f));
        }
        uc0 uc0Var = new uc0((byte) 9, context, this);
        this.b = uc0Var;
        uc0Var.setRoundRadius(bm.M(4.0f));
        boolean z3 = kh6.a0;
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
            addView(uc0Var, k1f.d(42, 42.0f, i27, f30, 12.0f, f31, 0.0f));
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
            addView(uc0Var, k1f.d(40, 40.0f, i28, f5, 8.0f, f6, 0.0f));
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i29 = nwb.G6;
        bh4.w(textView2, i29, iwbVar, 1, 16.0f);
        textView2.setEllipsize(truncateAt);
        if (kh6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView2.setGravity(i5 | 16);
        if (i == 1) {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            boolean z4 = kh6.a0;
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
            addView(textView2, k1f.d(-1, -2.0f, i30, f28, 9.0f, f29, 0.0f));
            f7 = 14.0f;
        } else if (i == 2) {
            LinearLayout j = op9.j(context, 0);
            boolean z5 = kh6.a0;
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
            addView(j, k1f.d(-1, -2.0f, i31, f10, 5.0f, f11, 0.0f));
            TextView textView3 = new TextView(context);
            this.r = textView3;
            lxb.X(textView3, nwb.A6, iwbVar);
            textView3.setTextSize(1, 14.0f);
            f7 = 14.0f;
            if (!kh6.a0) {
                j.addView(textView2, k1f.l(1.0f, -2, -2));
                j.addView(textView3, k1f.m(0.0f, -2, -2, 4, 0, 0));
            } else {
                j.addView(textView3, k1f.l(0.0f, -2, -2));
                j.addView(textView2, k1f.m(1.0f, -2, -2, 0, 4, 0));
            }
            textView2.setMaxLines(2);
            TextView textView4 = new TextView(context);
            this.s = textView4;
            lxb.X(textView4, i29, iwbVar);
            textView4.setLines(1);
            textView4.setMaxLines(1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            if (kh6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            textView4.setGravity(i8 | 16);
            textView4.setTextSize(1, 13.0f);
            boolean z6 = kh6.a0;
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
            addView(textView4, k1f.d(-1, -2.0f, i32, f12, 30.0f, f13, 0.0f));
            textView4.setVisibility(8);
        } else {
            f7 = 14.0f;
            textView2.setMaxLines(1);
            boolean z7 = kh6.a0;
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
            addView(textView2, k1f.d(-1, -2.0f, i33, f8, 5.0f, f9, 0.0f));
        }
        ia9 ia9Var = new ia9(2131624003, bm.M(f7), bm.M(f7), true, null);
        this.L = ia9Var;
        ?? imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setAnimation(ia9Var);
        imageView2.setVisibility(4);
        int i34 = nwb.xi;
        lxb.s(imageView2, i34, iwbVar, PorterDuff.Mode.SRC_IN);
        boolean z8 = kh6.a0;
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
            addView((View) imageView2, k1f.d(14, 14.0f, i35, f26, 37.0f, f27, 0.0f));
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
            addView((View) imageView2, k1f.d(14, 14.0f, i36, f14, 33.0f, f15, 0.0f));
        }
        an anVar = new an(context);
        this.e = anVar;
        lxb.X(anVar, nwb.A6, iwbVar);
        anVar.setLines(1);
        anVar.setMaxLines(1);
        anVar.setSingleLine(true);
        anVar.setEllipsize(truncateAt);
        if (kh6.a0) {
            i11 = 5;
        } else {
            i11 = 3;
        }
        anVar.setGravity(i11 | 16);
        dv7.i(anVar);
        if (i == 1) {
            anVar.setTextSize(1, 13.0f);
            boolean z9 = kh6.a0;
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
            addView(anVar, k1f.d(-1, -2.0f, i37, f24, 34.0f, f25, 0.0f));
        } else {
            anVar.setTextSize(1, 13.0f);
            boolean z10 = kh6.a0;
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
            addView(anVar, k1f.d(-1, -2.0f, i38, f16, 30.0f, f17, 0.0f));
        }
        ha6 ha6Var = new ha6(context);
        this.h = ha6Var;
        ha6Var.setProgressColor(nwb.w0(i34, iwbVar));
        boolean z11 = kh6.a0;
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
        addView(ha6Var, k1f.d(-1, 2.0f, i39, f18, 54.0f, f19, 0.0f));
        mi2 mi2Var = new mi2(21, iwbVar, context);
        this.n = mi2Var;
        mi2Var.setVisibility(4);
        mi2Var.b(-1, nwb.d6, nwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(2);
        boolean z12 = kh6.a0;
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
            addView(mi2Var, k1f.d(24, 24.0f, i40, f22, 36.0f, f23, 0.0f));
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
            addView(mi2Var, k1f.d(24, 24.0f, i41, f20, 28.0f, f21, 0.0f));
        }
        if (i == 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.J = spannableStringBuilder;
            spannableStringBuilder.setSpan(new yr3(), 0, 1, 0);
        }
    }

    @Override
    public final void C(boolean z) {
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
            canvas.drawLine(bm.M(72.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, nwb.V0("paintDivider", this.M));
        }
    }

    public final void b(boolean z, boolean z2) {
        mi2 mi2Var = this.n;
        if (mi2Var.getVisibility() != 0) {
            mi2Var.setVisibility(0);
        }
        mi2Var.a(z, z2);
    }

    public final void c(pa7 pa7Var, boolean z) {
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
        pa7 pa7Var2 = this.F;
        if (pa7Var2 != null && pa7Var != null && pa7Var2.f1() != pa7Var.f1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = z;
        this.F = pa7Var;
        this.H = false;
        this.G = false;
        if (!z2) {
            this.O = 0L;
        }
        TLRPC.Document F0 = pa7Var.F0();
        TextView textView = this.c;
        TextView textView2 = this.s;
        String str7 = "";
        ImageView imageView = this.a;
        TextView textView3 = this.d;
        uc0 uc0Var = this.b;
        if (F0 != null) {
            if (pa7Var.J3()) {
                str = null;
                for (int i2 = 0; i2 < F0.attributes.size(); i2++) {
                    TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i2);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && (((str5 = documentAttribute.performer) != null && str5.length() != 0) || ((str6 = documentAttribute.title) != null && str6.length() != 0))) {
                        str = pa7Var.x1(true) + " - " + pa7Var.z1(true);
                    }
                }
            } else {
                str = null;
            }
            if (!pa7.L4(pa7Var.k) && !(pa7Var.k.media instanceof TLRPC.TL_messageMediaPhoto) && !pa7.t3(F0, false)) {
                str2 = hf4.C(F0);
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2) && (str4 = F0.mime_type) != null) {
                if (str4.startsWith("video")) {
                    if (pa7.t3(F0, false)) {
                        str2 = kh6.M0(2131753956, null);
                    } else {
                        str2 = kh6.M0(2131753918, null);
                    }
                } else if (F0.mime_type.startsWith("image")) {
                    if (pa7.t3(F0, false)) {
                        str2 = kh6.M0(2131753956, null);
                    } else {
                        str2 = kh6.M0(2131753933, null);
                    }
                } else if (F0.mime_type.startsWith("audio")) {
                    str2 = kh6.M0(2131753967, null);
                } else {
                    str2 = kh6.M0(2131753960, null);
                }
            }
            if (str == null) {
                str3 = str2;
            } else {
                str3 = str;
            }
            ArrayList arrayList = pa7Var.a2;
            iwb iwbVar = this.M;
            CharSequence y1 = bm.y1(str3, arrayList, iwbVar);
            if (y1 != null) {
                textView.setText(y1);
            } else {
                textView.setText(str3);
            }
            imageView.setVisibility(0);
            textView3.setVisibility(0);
            imageView.setImageResource(bm.o1(str2, false));
            int lastIndexOf = str2.lastIndexOf(46);
            if (lastIndexOf != -1) {
                str7 = str2.substring(lastIndexOf + 1).toLowerCase();
            }
            textView3.setText(str7);
            TLRPC.PhotoSize x = hf4.x(F0.thumbs, 320, false, null, false);
            TLRPC.PhotoSize x2 = hf4.x(F0.thumbs, 40, false, null, false);
            if (x2 == x) {
                x = null;
            }
            if (!(x2 instanceof TLRPC.TL_photoSizeEmpty) && x2 != null) {
                ImageReceiver imageReceiver = uc0Var.getImageReceiver();
                if (x == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                imageReceiver.G0 = z3;
                ImageReceiver imageReceiver2 = uc0Var.getImageReceiver();
                if (x == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                imageReceiver2.H0 = z4;
                uc0Var.setVisibility(0);
                if (pa7Var.I1 != null) {
                    uc0Var.l(ws5.c(x, F0), "40_40", null, null, pa7Var.I1, null, 1, pa7Var);
                } else {
                    uc0Var.i(1, 0L, ws5.c(x, F0), ws5.c(x2, F0), pa7Var, "40_40", "40_40_b", null);
                }
            } else {
                uc0Var.setVisibility(4);
                uc0Var.setImageBitmap(null);
                textView3.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
            }
            e();
            if (pa7Var.s2() && !TextUtils.isEmpty(this.F.k.message)) {
                CharSequence y12 = bm.y1(this.F.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), this.F.a2, iwbVar);
                this.K = y12;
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
            uc0Var.setVisibility(4);
            uc0Var.setImageBitmap(null);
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
            imageView.setImageResource(bm.o1(str, false));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(4);
        }
        byte b = this.I;
        uc0 uc0Var = this.b;
        if (str4 == null) {
            if (i != 0) {
                zo2 M = nwb.M(bm.M(42.0f), i);
                if (i == 2131231079) {
                    i2 = nwb.na;
                    i3 = nwb.ia;
                } else if (i == 2131231076) {
                    i2 = nwb.la;
                    i3 = nwb.ia;
                } else if (i == 2131231078) {
                    i2 = nwb.ka;
                    i3 = nwb.ia;
                } else if (i == 2131231077) {
                    i2 = nwb.ja;
                    i3 = nwb.ia;
                } else {
                    i2 = nwb.pj;
                    i3 = nwb.oj;
                }
                iwb iwbVar = this.M;
                nwb.B1(M, nwb.w0(i2, iwbVar), false);
                nwb.B1(M, nwb.w0(i3, iwbVar), true);
                uc0Var.setImageDrawable(M);
            } else {
                textView.setAlpha(1.0f);
                imageView.setAlpha(1.0f);
                if (b != 3) {
                    uc0Var.setImageBitmap(null);
                    uc0Var.setVisibility(4);
                }
                setWillNotDraw(!this.x);
            }
        } else if (b != 3) {
            uc0Var.p(str4, "42_42", null);
        }
        uc0Var.setVisibility(0);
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
        int measuredWidth = (getMeasuredWidth() - bm.M(12.0f)) - nwb.Y0.getIntrinsicWidth();
        int measuredHeight = (getMeasuredHeight() - nwb.Y0.getIntrinsicHeight()) >> 1;
        canvas.save();
        float f2 = this.Q;
        canvas.scale(f2, f2, (nwb.Y0.getIntrinsicWidth() / 2.0f) + measuredWidth, (nwb.Y0.getIntrinsicHeight() / 2.0f) + measuredHeight);
        Drawable drawable = nwb.Y0;
        drawable.setBounds(measuredWidth, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth, nwb.Y0.getIntrinsicHeight() + measuredHeight);
        nwb.Y0.draw(canvas);
        canvas.restore();
    }

    public final void e() {
        String y;
        pa7 pa7Var = this.F;
        if (pa7Var != null && pa7Var.F0() != null) {
            pa7 pa7Var2 = this.F;
            long j = pa7Var2.k.date * 1000;
            long j2 = this.O;
            if (j2 == 0) {
                y = bm.j0(pa7Var2.F0().size, false, false);
            } else {
                Locale locale = Locale.ENGLISH;
                y = bh4.y(bm.j0(j2, false, false), " / ", bm.j0(this.F.F0().size, false, false));
            }
            byte b = this.I;
            an anVar = this.e;
            if (b == 2) {
                anVar.setText(new SpannableStringBuilder().append((CharSequence) y).append(' ').append((CharSequence) this.J).append(' ').append(kk4.c(this.F, true, 2, anVar.getPaint())));
                this.r.setText(kh6.e1(this.F.k.date));
                return;
            }
            String a0 = kh6.a0("formatDateAtTime", null, 2131742274, kh6.D0().B0().format(new Date(j)), kh6.D0().o0().format(new Date(j)));
            anVar.setText(y + ", " + a0);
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
            transitionSet.setInterpolator((TimeInterpolator) t63.f);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        pa7 pa7Var = this.F;
        float f4 = 72.0f;
        int i2 = this.y;
        ha6 ha6Var = this.h;
        la9 la9Var = this.f;
        float f5 = 8.0f;
        an anVar = this.e;
        if (pa7Var != null && pa7Var.k.media != null) {
            this.H = false;
            if (!pa7Var.y0 && !pa7Var.z0 && this.w) {
                String s = hf4.s(null, pa7Var.F0());
                ws3.q(i2).a(s, this.F, this);
                this.G = hf4.H(i2).U(s);
                la9Var.setVisibility(0);
                int i3 = 15;
                if (this.G) {
                    i = 15;
                } else {
                    i = 0;
                }
                ia9 ia9Var = this.L;
                ia9Var.L(i);
                ia9Var.h = true;
                if (z) {
                    la9Var.d();
                } else {
                    if (!this.G) {
                        i3 = 0;
                    }
                    ia9Var.I(i3);
                    la9Var.invalidate();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) anVar.getLayoutParams();
                if (layoutParams != null) {
                    if (kh6.a0) {
                        f3 = 8.0f;
                    } else {
                        f3 = 86.0f;
                    }
                    layoutParams.leftMargin = bm.M(f3);
                    if (kh6.a0) {
                        f5 = 86.0f;
                    }
                    layoutParams.rightMargin = bm.M(f5);
                    anVar.requestLayout();
                }
                if (this.G) {
                    ha6Var.setVisibility(0);
                    Float s2 = vs5.z().s(s);
                    if (s2 == null) {
                        s2 = Float.valueOf(0.0f);
                    }
                    ha6Var.a(false, s2.floatValue());
                    return;
                }
                ha6Var.setVisibility(4);
                return;
            }
            la9Var.setVisibility(4);
            ha6Var.setVisibility(4);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) anVar.getLayoutParams();
            if (layoutParams2 != null) {
                if (kh6.a0) {
                    f2 = 8.0f;
                } else {
                    f2 = 72.0f;
                }
                layoutParams2.leftMargin = bm.M(f2);
                if (!kh6.a0) {
                    f4 = 8.0f;
                }
                layoutParams2.rightMargin = bm.M(f4);
                anVar.requestLayout();
            }
            this.G = false;
            this.H = true;
            ws3.q(i2).v(this);
            return;
        }
        this.G = false;
        this.H = true;
        ha6Var.setVisibility(4);
        ha6Var.a(false, 0.0f);
        la9Var.setVisibility(4);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) anVar.getLayoutParams();
        if (layoutParams3 != null) {
            if (kh6.a0) {
                f = 8.0f;
            } else {
                f = 72.0f;
            }
            layoutParams3.leftMargin = bm.M(f);
            if (!kh6.a0) {
                f4 = 8.0f;
            }
            layoutParams3.rightMargin = bm.M(f4);
            anVar.requestLayout();
        }
        ws3.q(i2).v(this);
    }

    public lf0 getImageView() {
        return this.b;
    }

    public pa7 getMessage() {
        return this.F;
    }

    @Override
    public int getObserverTag() {
        return this.E;
    }

    @Override
    public final void h(long j, long j2) {
        ha6 ha6Var = this.h;
        if (ha6Var.getVisibility() != 0) {
            f(true);
        }
        this.O = j;
        e();
        ha6Var.a(true, Math.min(1.0f, ((float) j) / ((float) j2)));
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
        ws3.q(this.y).v(this);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        mi2 mi2Var = this.n;
        if (mi2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(mi2Var.a.q);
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
                int measuredHeight = textView.getMeasuredHeight() - bm.M(22.0f);
                if (textView2 != null && textView2.getVisibility() == 0) {
                    textView2.layout(textView2.getLeft(), textView2.getTop() + measuredHeight, textView2.getRight(), textView2.getBottom() + measuredHeight);
                    measuredHeight = op9.w(3.0f, textView2.getMeasuredHeight(), measuredHeight);
                }
                an anVar = this.e;
                anVar.layout(anVar.getLeft(), anVar.getTop() + measuredHeight, anVar.getRight(), anVar.getBottom() + measuredHeight);
                la9 la9Var = this.f;
                la9Var.layout(la9Var.getLeft(), la9Var.getTop() + measuredHeight, la9Var.getRight(), la9Var.getBottom() + measuredHeight);
                ha6 ha6Var = this.h;
                ha6Var.layout(ha6Var.getLeft(), (getMeasuredHeight() - ha6Var.getMeasuredHeight()) - (this.x ? 1 : 0), ha6Var.getRight(), getMeasuredHeight() - (this.x ? 1 : 0));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextView textView;
        byte b = this.I;
        if (b == 1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + (this.x ? 1 : 0), 1073741824));
        } else if (b == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
            int measuredHeight = this.c.getMeasuredHeight() + bm.M(34.0f) + (this.x ? 1 : 0);
            if (this.K != null && (textView = this.s) != null && this.F.s2()) {
                this.R = true;
                textView.setText(bm.R(this.K, (String) this.F.a2.get(0), textView.getMeasuredWidth(), textView.getPaint()));
                this.R = false;
                measuredHeight = op9.w(3.0f, textView.getMeasuredHeight(), measuredHeight);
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

    public void setGlobalGradientView(bo4 bo4Var) {
        this.N = bo4Var;
    }

    public void setPhoto(String str) {
        boolean endsWith = str.endsWith("mp4");
        uc0 uc0Var = this.b;
        if (endsWith) {
            uc0Var.p("vthumb://0:".concat(str), null, null);
            uc0Var.setVisibility(0);
        } else if (!str.endsWith(".jpg") && !str.endsWith(".jpeg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
            uc0Var.setVisibility(8);
        } else {
            uc0Var.p("thumb://0:".concat(str), null, null);
            uc0Var.setVisibility(0);
        }
    }

    public void setPhotoEntry(hu6 hu6Var) {
        String str;
        String str2 = hu6Var.c;
        int i = hu6Var.C;
        uc0 uc0Var = this.b;
        if (str2 != null) {
            uc0Var.p(str2, null, nwb.R4);
            str = hu6Var.c;
        } else if (hu6Var.I != null) {
            if (hu6Var.b) {
                uc0Var.r();
                uc0Var.p("vthumb://" + i + ":" + hu6Var.I, null, nwb.R4);
            } else {
                uc0Var.s(hu6Var.J, hu6Var.K, true);
                uc0Var.p("thumb://" + i + ":" + hu6Var.I, null, nwb.R4);
            }
            str = hu6Var.I;
        } else {
            uc0Var.setImageDrawable(nwb.R4);
            str = "";
        }
        File file = new File(str);
        this.c.setText(file.getName());
        hf4.E(file);
        this.d.setVisibility(8);
        StringBuilder sb = new StringBuilder();
        if (hu6Var.F != 0 && hu6Var.G != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Locale locale = Locale.US;
            int i2 = hu6Var.F;
            int i3 = hu6Var.G;
            sb.append(i2 + "x" + i3);
        }
        if (hu6Var.b) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(bm.h0(hu6Var.E, false, false));
        }
        if (hu6Var.H != 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(bm.j0(hu6Var.H, false, false));
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(kh6.D0().y0().format(hu6Var.D));
        this.e.setText(sb);
        this.a.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            this.h.setProgressColor(nwb.w0(nwb.xi, this.M));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
