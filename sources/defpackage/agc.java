package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxSquare;
public class agc extends FrameLayout implements kr7, xsb {
    public final atb E;
    public final bc0 F;
    public boolean G;
    public Object H;
    public CharSequence I;
    public CharSequence J;
    public int K;
    public boolean L;
    public String M;
    public String N;
    public int O;
    public TLRPC.FileLocation P;
    public final int Q;
    public int R;
    public int S;
    public boolean T;
    public final b92 U;
    public long V;
    public boolean W;
    public final wb0 a;
    public boolean a0;
    public final era b;
    public boolean b0;
    public final era c;
    public final ImageView d;
    public final qh2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final tl w;
    public final tl x;
    public ImageView y;

    public agc(int i, int i2, atb atbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f3;
        float f4;
        int i14;
        float f5;
        float f6;
        int i15;
        float f7;
        float f8;
        int i16;
        float f9;
        float f10;
        int i17;
        float f11;
        float f12;
        int i18;
        int i19;
        float f13;
        float f14;
        this.Q = dgc.t0;
        this.U = new b92(this);
        this.E = atbVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            nf4.x(textView, etb.Ji, atbVar, 1, 14.0f);
            textView.setBackground(wsb.f(etb.Fi, 14.0f));
            textView.setText(ue6.M0(2131754479, null));
            textView.setPadding(gl.M(17.0f), 0, gl.M(17.0f), 0);
            boolean z3 = ue6.a0;
            if (z3) {
                i19 = 3;
            } else {
                i19 = 5;
            }
            int i20 = i19 | 48;
            if (z3) {
                f13 = 14.0f;
            } else {
                f13 = 0.0f;
            }
            if (z3) {
                f14 = 0.0f;
            } else {
                f14 = 14.0f;
            }
            addView(textView, vxe.d(-2, 28.0f, i20, f13, 15.0f, f14, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + gl.M(48.0f)) / gl.p);
        } else {
            i3 = 0;
        }
        this.R = etb.v0(etb.y6, atbVar);
        this.S = etb.v0(etb.Zl, atbVar);
        this.F = new bc0((atb) null);
        wb0 wb0Var = new wb0((byte) 10, context, this);
        this.a = wb0Var;
        wb0Var.setRoundRadius(gl.M(24.0f));
        boolean z4 = ue6.a0;
        if (z4) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i21 = i4 | 48;
        if (z4) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        if (z4) {
            f2 = i + 7;
        } else {
            f2 = 0.0f;
        }
        addView(wb0Var, vxe.d(46, 46.0f, i21, f, 6.0f, f2, 0.0f));
        setClipChildren(false);
        era eraVar = new era(context);
        this.b = eraVar;
        cub.W(eraVar, etb.G6, atbVar);
        eraVar.setTypeface(gl.o());
        eraVar.setTextSize(16);
        if (ue6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        eraVar.setGravity(i5 | 48);
        boolean z5 = ue6.a0;
        if (z5) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i22 = i6 | 48;
        if (z5) {
            if (i2 == 2) {
                i18 = 18;
            } else {
                i18 = 0;
            }
            i7 = i18 + 28 + i3;
        } else {
            i7 = i + 64;
        }
        float f15 = i7;
        if (z5) {
            i8 = i + 64;
        } else {
            i8 = (i2 != 2 ? 0 : 18) + 28 + i3;
        }
        addView(eraVar, vxe.d(-1, 20.0f, i22, f15, 10.0f, i8, 0.0f));
        this.w = new tl(gl.M(20.0f), eraVar);
        this.x = new tl(gl.M(20.0f), eraVar);
        era eraVar2 = new era(context);
        this.c = eraVar2;
        eraVar2.setTextSize(15);
        if (ue6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        eraVar2.setGravity(i9 | 48);
        boolean z6 = ue6.a0;
        if (z6) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        int i23 = i10 | 48;
        if (z6) {
            i11 = i3 + 28;
        } else {
            i11 = i + 64;
        }
        float f16 = i11;
        if (z6) {
            i12 = i + 64;
        } else {
            i12 = i3 + 28;
        }
        addView(eraVar2, vxe.d(-1, 20.0f, i23, f16, 32.0f, i12, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i24 = etb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.s(imageView, i24, atbVar, mode);
        imageView.setVisibility(8);
        boolean z7 = ue6.a0;
        if (z7) {
            i13 = 5;
        } else {
            i13 = 3;
        }
        int i25 = i13 | 16;
        if (z7) {
            f3 = 0.0f;
        } else {
            f3 = 16.0f;
        }
        if (z7) {
            f4 = 16.0f;
        } else {
            f4 = 0.0f;
        }
        addView(imageView, vxe.d(-2, -2.0f, i25, f3, 0.0f, f4, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = ue6.a0;
            if (z8) {
                i17 = 3;
            } else {
                i17 = 5;
            }
            int i26 = i17 | 16;
            if (z8) {
                f11 = 19.0f;
            } else {
                f11 = 0.0f;
            }
            if (z8) {
                f12 = 0.0f;
            } else {
                f12 = 19.0f;
            }
            addView(checkBoxSquare, vxe.d(18, 18.0f, i26, f11, 0.0f, f12, 0.0f));
        } else if (i2 == 1) {
            qh2 qh2Var = new qh2(21, atbVar, context);
            this.e = qh2Var;
            qh2Var.setDrawUnchecked(false);
            qh2Var.setDrawBackgroundAsArc(3);
            qh2Var.b(-1, etb.d6, etb.k7);
            boolean z9 = ue6.a0;
            if (z9) {
                i15 = 5;
            } else {
                i15 = 3;
            }
            int i27 = i15 | 48;
            if (z9) {
                f7 = 0.0f;
            } else {
                f7 = i + 24;
            }
            if (z9) {
                f8 = i + 24;
            } else {
                f8 = 0.0f;
            }
            addView(qh2Var, vxe.d(24, 24.0f, i27, f7, 36.0f, f8, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131230862);
            cub.s(imageView2, etb.Fi, atbVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = ue6.a0;
            if (z10) {
                i14 = 3;
            } else {
                i14 = 5;
            }
            int i28 = i14 | 16;
            if (z10) {
                f5 = i + 10;
            } else {
                f5 = 0.0f;
            }
            if (z10) {
                f6 = 0.0f;
            } else {
                f6 = i + 10;
            }
            addView(imageView2, vxe.d(24, 24.0f, i28, f5, 0.0f, f6, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            g4f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            cub.X(textView2, etb.li, atbVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = ue6.a0;
            if (z11) {
                i16 = 3;
            } else {
                i16 = 5;
            }
            int i29 = i16 | 48;
            if (z11) {
                f9 = 23.0f;
            } else {
                f9 = 0.0f;
            }
            if (z11) {
                f10 = 0.0f;
            } else {
                f10 = 23.0f;
            }
            addView(textView2, vxe.d(-2, -2.0f, i29, f9, 10.0f, f10, 0.0f));
        }
        setFocusable(true);
    }

    public final void a(String str, boolean z, boolean z2, boolean z3, View.OnClickListener onClickListener) {
        int i;
        int i2;
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        if (z2) {
            i = etb.ui;
        } else if (z) {
            i = etb.ti;
        } else if (z3 && TextUtils.isEmpty(str)) {
            i = etb.Fi;
        } else {
            i = etb.ce;
        }
        atb atbVar = this.E;
        int v0 = etb.v0(i, atbVar);
        cub.X(textView, i, atbVar);
        if (!z && !z2) {
            if (z3 && TextUtils.isEmpty(str)) {
                textView.setText(ue6.M0(2131754375, null));
                textView.setPadding(gl.M(6.0f), gl.M(0.66f), gl.M(6.0f), gl.M(1.0f));
                textView.setTranslationX(gl.M(6.0f));
                rf0 Y = etb.Y(etb.p1(0.12f, v0), gl.M(32.0f), gl.M(32.0f));
                ytb K = cub.K(0.12f, i);
                textView.setBackground(Y);
                cub.j(textView, Y, null, K, atbVar);
                textView.setOnClickListener(onClickListener);
            } else {
                textView.setText(str);
                textView.setPadding(0, 0, 0, 0);
                textView.setTranslationX(0.0f);
                textView.setBackground(null);
                textView.setOnClickListener(onClickListener);
            }
        } else {
            textView.setText(str);
            textView.setPadding(gl.M(6.0f), gl.M(0.66f), gl.M(6.0f), gl.M(1.0f));
            textView.setTranslationX(gl.M(6.0f));
            ShapeDrawable b0 = etb.b0(gl.M(32.0f), etb.p1(0.12f, v0));
            ytb K2 = cub.K(0.12f, i);
            textView.setBackground(b0);
            cub.j(textView, b0, K2, null, atbVar);
            textView.setOnClickListener(onClickListener);
        }
        if (str == null && !z3) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        if (str == null && !z3) {
            h(0, false);
            return;
        }
        CharSequence text = textView.getText();
        h((int) Math.ceil(textView.getPaint().measureText(text, 0, text.length())), false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.Zl));
        hashSet.add(Integer.valueOf(etb.d6));
        hashSet.add(Integer.valueOf(etb.k7));
        hashSet.add(Integer.valueOf(etb.ui));
        hashSet.add(Integer.valueOf(etb.ti));
        hashSet.add(Integer.valueOf(etb.ce));
    }

    public final void b(int i, int i2) {
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        float f5;
        int i4;
        wb0 wb0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wb0Var.getLayoutParams();
        float f6 = 0.0f;
        if (ue6.a0) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        layoutParams.leftMargin = gl.M(f);
        if (ue6.a0) {
            f2 = i + 7;
        } else {
            f2 = 0.0f;
        }
        layoutParams.rightMargin = gl.M(f2);
        wb0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = ue6.a0;
        int i5 = 0;
        CheckBoxSquare checkBoxSquare = this.f;
        if (z) {
            if (checkBoxSquare != null) {
                i4 = 18;
            } else {
                i4 = 0;
            }
            i3 = i4 + 28;
        } else {
            i3 = i + 64 + i2;
        }
        layoutParams2.leftMargin = gl.M(i3);
        if (ue6.a0) {
            f3 = i + 64 + i2;
        } else {
            if (checkBoxSquare != null) {
                i5 = 18;
            }
            f3 = i5 + 28;
        }
        layoutParams2.rightMargin = gl.M(f3);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        float f7 = 28.0f;
        if (ue6.a0) {
            f4 = 28.0f;
        } else {
            f4 = i + 64 + i2;
        }
        layoutParams3.leftMargin = gl.M(f4);
        if (ue6.a0) {
            f7 = i + 64 + i2;
        }
        layoutParams3.rightMargin = gl.M(f7);
        qh2 qh2Var = this.e;
        if (qh2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) qh2Var.getLayoutParams();
            if (ue6.a0) {
                f5 = 0.0f;
            } else {
                f5 = i + 32 + i2;
            }
            layoutParams4.leftMargin = gl.M(f5);
            if (ue6.a0) {
                f6 = i + 32 + i2;
            }
            layoutParams4.rightMargin = gl.M(f6);
        }
    }

    public final void c(boolean z, boolean z2) {
        int i = 0;
        qh2 qh2Var = this.e;
        if (qh2Var != null) {
            if (qh2Var.getVisibility() != 0) {
                qh2Var.setVisibility(0);
            }
            qh2Var.a(z, z2);
            return;
        }
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            if (checkBoxSquare.getVisibility() != 0) {
                checkBoxSquare.setVisibility(0);
            }
            checkBoxSquare.a(z, z2);
            return;
        }
        ImageView imageView = this.h;
        if (imageView != null) {
            if (!z) {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    public final void d(Object obj, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        era eraVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            eraVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && eraVar != null) {
            try {
                charSequence = yw3.m(charSequence, eraVar.getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
        }
        this.I = charSequence;
        this.G = !(obj instanceof String);
        this.H = obj;
        this.T = z;
        setWillNotDraw(!z);
        i(0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.l4) {
            this.b.invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            is3.a(canvas, etb.R0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(du7 du7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = du7Var.e;
        int i = this.Q;
        if (z2) {
            if (du7Var.c <= 0) {
                if (du7Var.f) {
                    M0 = ue6.M0(2131747754, null);
                } else {
                    M0 = ue6.M0(2131747755, null);
                }
            } else {
                M0 = ue6.M0(2131747759, null);
            }
        } else {
            boolean z3 = du7Var.b;
            int i2 = du7Var.c;
            int i3 = du7Var.a;
            int i4 = 2131747570;
            if (i2 == 3 && i3 != Integer.MAX_VALUE) {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime <= 0) {
                    if (z3) {
                        M0 = ue6.M0(2131747632, null);
                    } else {
                        M0 = ue6.M0(2131747570, null);
                    }
                } else if (currentTime < 3600) {
                    M0 = ue6.a0("WillUnmuteIn", null, 2131742410, ue6.G(currentTime / 60, "Minutes", new Object[0]));
                } else if (currentTime < 86400) {
                    M0 = ue6.a0("WillUnmuteIn", null, 2131742410, ue6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else if (currentTime < 31536000) {
                    M0 = ue6.a0("WillUnmuteIn", null, 2131742410, ue6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                } else {
                    M0 = null;
                }
            } else {
                if (i2 == 0 || i2 == 1) {
                    if (z3) {
                        M0 = ue6.M0(2131747632, null);
                    }
                } else {
                    i4 = 2131747615;
                }
                M0 = ue6.M0(i4, null);
            }
            if (M0 == null) {
                M0 = ue6.M0(2131747608, null);
            }
            if (du7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (bh3.B(du7Var.d)) {
            TLRPC.EncryptedChat a1 = fg7.s1(i).a1(Integer.valueOf((int) (du7Var.d & 4294967295L)));
            if (a1 != null && (X1 = fg7.s1(i).X1(Long.valueOf(a1.user_id))) != null) {
                d(X1, charSequence, M0, false);
            }
        } else if (bh3.D(du7Var.d)) {
            Object X12 = fg7.s1(i).X1(Long.valueOf(du7Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
            }
        } else {
            Object M02 = fg7.s1(i).M0(Long.valueOf(-du7Var.d));
            if (M02 != null) {
                d(M02, charSequence, M0, z);
            }
        }
    }

    public final void g(int i, hdc hdcVar, boolean z) {
        CharSequence M0;
        CharSequence M02;
        long j = hdcVar.y;
        if (j > 0) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
            String p = rgc.p(X1);
            if (X1 != null) {
                if (!TextUtils.isEmpty(p)) {
                    M02 = m00.i("@", p);
                } else if (X1.bot) {
                    M02 = ue6.M0(2131753141, null);
                } else if (X1.contact) {
                    M02 = ue6.M0(2131750749, null);
                } else {
                    M02 = ue6.M0(2131750676, null);
                }
                d(X1, null, M02, z);
                return;
            }
            return;
        }
        TLRPC.Chat M03 = fg7.s1(i).M0(Long.valueOf(-j));
        if (M03 != null) {
            if (M03.participants_count != 0) {
                boolean V = ae2.V(M03);
                int i2 = M03.participants_count;
                if (V) {
                    M0 = ue6.H(',', "Subscribers", i2);
                } else {
                    M0 = ue6.H(',', "Members", i2);
                }
            } else if (!ae2.t0(M03)) {
                if (ae2.T(M03) && !M03.megagroup) {
                    M0 = ue6.M0(2131752291, null);
                } else {
                    M0 = ue6.M0(2131748384, null);
                }
            } else if (ae2.T(M03) && !M03.megagroup) {
                M0 = ue6.M0(2131752280, null);
            } else {
                M0 = ue6.M0(2131748381, null);
            }
            d(M03, null, M0, z);
        }
    }

    public Object getCurrentObject() {
        return this.H;
    }

    public long getDialogId() {
        return this.V;
    }

    public CharSequence getName() {
        return this.b.getText();
    }

    public final void h(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (i > 0) {
            i += gl.M(6.0f);
        }
        if (ue6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (ue6.a0) {
                i4 = i;
                i = 0;
            } else {
                i4 = 0;
            }
            this.c.setPadding(i4, 0, i, 0);
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.agc.i(int):void");
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            checkBoxSquare.invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.e().b(this, or7.l4);
        this.x.a();
        this.w.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.e().n(this, or7.l4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override
    public void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.T) {
            if (ue6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(68.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ue6.a0) {
                i = gl.M(68.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, etb.j0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null && checkBoxSquare.getVisibility() == 0) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(checkBoxSquare.h);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        } else {
            qh2 qh2Var = this.e;
            if (qh2Var != null && qh2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(qh2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        }
        StringBuilder sb = new StringBuilder();
        era eraVar = this.b;
        if (eraVar != null) {
            CharSequence text = eraVar.getText();
            if (!TextUtils.isEmpty(text)) {
                sb.append(text);
            }
        }
        TextView textView = this.n;
        if (textView != null && textView.getVisibility() == 0) {
            CharSequence text2 = textView.getText();
            if (!TextUtils.isEmpty(text2)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(text2);
            }
        }
        era eraVar2 = this.c;
        if (eraVar2 != null) {
            CharSequence text3 = eraVar2.getText();
            if (!TextUtils.isEmpty(text3)) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(text3);
            }
        }
        if (sb.length() > 0) {
            accessibilityNodeInfo.setContentDescription(sb);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.a0) {
            f = 56.0f;
        } else {
            f = 58.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(f) + (this.T ? 1 : 0), 1073741824));
    }

    public void setAddButtonVisible(boolean z) {
        int i;
        TextView textView = this.r;
        if (textView == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public void setAvatarPadding(int i) {
        b(i, 0);
    }

    public void setCallCellStyle(int i) {
        int i2;
        float f;
        float f2;
        int i3;
        float f3;
        int i4;
        float f4;
        float f5;
        float f6;
        this.a0 = true;
        era eraVar = this.b;
        eraVar.setTextSize(15);
        boolean z = ue6.a0;
        int i5 = 3;
        if (z) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i6 = i2 | 48;
        float f7 = 30.0f;
        if (z) {
            f = 30.0f;
        } else {
            f = i + 66;
        }
        if (z) {
            f2 = i + 66;
        } else {
            f2 = 30.0f;
        }
        eraVar.setLayoutParams(vxe.d(-1, 20.0f, i6, f, 10.0f, f2, 0.0f));
        era eraVar2 = this.c;
        eraVar2.setTextSize(13);
        boolean z2 = ue6.a0;
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i7 = i3 | 48;
        if (z2) {
            f3 = 30.0f;
        } else {
            f3 = i + 66;
        }
        if (z2) {
            f7 = i + 66;
        }
        eraVar2.setLayoutParams(vxe.d(-1, 20.0f, i7, f3, 32.0f, f7, 0.0f));
        int M = gl.M(22.0f);
        wb0 wb0Var = this.a;
        wb0Var.setRoundRadius(M);
        boolean z3 = ue6.a0;
        if (z3) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i8 = i4 | 48;
        float f8 = 0.0f;
        if (z3) {
            f4 = 0.0f;
        } else {
            f4 = i + 8;
        }
        if (z3) {
            f5 = i + 8;
        } else {
            f5 = 0.0f;
        }
        wb0Var.setLayoutParams(vxe.d(44, 44.0f, i8, f4, 6.0f, f5, 0.0f));
        qh2 qh2Var = this.e;
        if (qh2Var != null) {
            boolean z4 = ue6.a0;
            if (z4) {
                i5 = 5;
            }
            int i9 = i5 | 48;
            if (z4) {
                f6 = 0.0f;
            } else {
                f6 = i + 37;
            }
            if (z4) {
                f8 = i + 37;
            }
            qh2Var.setLayoutParams(vxe.d(24, 24.0f, i9, f6, 32.0f, f8, 0.0f));
        }
    }

    public void setCheckDisabled(boolean z) {
        CheckBoxSquare checkBoxSquare = this.f;
        if (checkBoxSquare != null) {
            checkBoxSquare.setDisabled(z);
        }
    }

    public void setCloseIcon(View.OnClickListener onClickListener) {
        float f;
        float f2;
        ImageView imageView = this.y;
        if (onClickListener == null) {
            if (imageView != null) {
                removeView(imageView);
                this.y = null;
                return;
            }
            return;
        }
        if (imageView == null) {
            ImageView imageView2 = new ImageView(getContext());
            this.y = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.CENTER);
            g4f.a(this.y);
            this.y.setImageResource(2131231275);
            ImageView imageView3 = this.y;
            int i = etb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            atb atbVar = this.E;
            cub.s(imageView3, i, atbVar, mode);
            ImageView imageView4 = this.y;
            int i2 = etb.i6;
            int i3 = 5;
            cub.R(imageView4, etb.f0(etb.v0(i2, atbVar), 5, -1), null, cub.M(i2), atbVar);
            ImageView imageView5 = this.y;
            boolean z = ue6.a0;
            if (z) {
                i3 = 3;
            }
            int i4 = i3 | 16;
            if (z) {
                f = 14.0f;
            } else {
                f = 0.0f;
            }
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 14.0f;
            }
            addView(imageView5, vxe.d(30, 30.0f, i4, f, 0.0f, f2, 0.0f));
        }
        this.y.setOnClickListener(onClickListener);
    }

    public void setCurrentId(int i) {
        this.K = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.b.setTypeface(typeface);
    }

    public void setQuery(String str) {
        this.M = str;
        i(0);
    }

    public void setSelfAsSavedMessages(boolean z) {
        this.L = z;
    }

    @Override
    public final void updateColors() {
        try {
            int i = this.R;
            int i2 = this.S;
            atb atbVar = this.E;
            if (!this.b0) {
                this.R = etb.v0(etb.y6, atbVar);
                this.S = etb.v0(etb.Zl, atbVar);
            }
            era eraVar = this.c;
            if (eraVar != null) {
                int textColor = eraVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    eraVar.setTextColor(this.S);
                } else if (textColor == i) {
                    eraVar.setTextColor(this.R);
                }
            }
            wb0 wb0Var = this.a;
            if (wb0Var != null) {
                wb0Var.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public agc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
