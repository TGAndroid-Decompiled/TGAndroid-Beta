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
public class kic extends FrameLayout implements nt7, evb {
    public final hvb E;
    public final pc0 F;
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
    public final o92 U;
    public long V;
    public boolean W;
    public final kc0 a;
    public boolean a0;
    public final gta b;
    public boolean b0;
    public final gta c;
    public final ImageView d;
    public final di2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final cm w;
    public final cm x;
    public ImageView y;

    public kic(int i, int i2, hvb hvbVar, Context context, boolean z, boolean z2) {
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
        this.Q = nic.t0;
        this.U = new o92(this);
        this.E = hvbVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            tg4.x(textView, lvb.Ji, hvbVar, 1, 14.0f);
            textView.setBackground(dvb.f(lvb.Fi, 14.0f));
            textView.setText(ag6.M0(2131754479, null));
            textView.setPadding(pl.M(17.0f), 0, pl.M(17.0f), 0);
            boolean z3 = ag6.a0;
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
            addView(textView, j0f.d(-2, 28.0f, i20, f13, 15.0f, f14, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + pl.M(48.0f)) / pl.p);
        } else {
            i3 = 0;
        }
        this.R = lvb.v0(lvb.y6, hvbVar);
        this.S = lvb.v0(lvb.Zl, hvbVar);
        this.F = new pc0((hvb) null);
        kc0 kc0Var = new kc0((byte) 10, context, this);
        this.a = kc0Var;
        kc0Var.setRoundRadius(pl.M(24.0f));
        boolean z4 = ag6.a0;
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
        addView(kc0Var, j0f.d(46, 46.0f, i21, f, 6.0f, f2, 0.0f));
        setClipChildren(false);
        gta gtaVar = new gta(context);
        this.b = gtaVar;
        jwb.W(gtaVar, lvb.G6, hvbVar);
        gtaVar.setTypeface(pl.o());
        gtaVar.setTextSize(16);
        if (ag6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        gtaVar.setGravity(i5 | 48);
        boolean z5 = ag6.a0;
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
        addView(gtaVar, j0f.d(-1, 20.0f, i22, f15, 10.0f, i8, 0.0f));
        this.w = new cm(pl.M(20.0f), gtaVar);
        this.x = new cm(pl.M(20.0f), gtaVar);
        gta gtaVar2 = new gta(context);
        this.c = gtaVar2;
        gtaVar2.setTextSize(15);
        if (ag6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        gtaVar2.setGravity(i9 | 48);
        boolean z6 = ag6.a0;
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
        addView(gtaVar2, j0f.d(-1, 20.0f, i23, f16, 32.0f, i12, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i24 = lvb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView, i24, hvbVar, mode);
        imageView.setVisibility(8);
        boolean z7 = ag6.a0;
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
        addView(imageView, j0f.d(-2, -2.0f, i25, f3, 0.0f, f4, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = ag6.a0;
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
            addView(checkBoxSquare, j0f.d(18, 18.0f, i26, f11, 0.0f, f12, 0.0f));
        } else if (i2 == 1) {
            di2 di2Var = new di2(21, hvbVar, context);
            this.e = di2Var;
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(3);
            di2Var.b(-1, lvb.d6, lvb.k7);
            boolean z9 = ag6.a0;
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
            addView(di2Var, j0f.d(24, 24.0f, i27, f7, 36.0f, f8, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131230862);
            jwb.s(imageView2, lvb.Fi, hvbVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = ag6.a0;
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
            addView(imageView2, j0f.d(24, 24.0f, i28, f5, 0.0f, f6, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            x6f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            jwb.X(textView2, lvb.li, hvbVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = ag6.a0;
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
            addView(textView2, j0f.d(-2, -2.0f, i29, f9, 10.0f, f10, 0.0f));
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
            i = lvb.ui;
        } else if (z) {
            i = lvb.ti;
        } else if (z3 && TextUtils.isEmpty(str)) {
            i = lvb.Fi;
        } else {
            i = lvb.ce;
        }
        hvb hvbVar = this.E;
        int v0 = lvb.v0(i, hvbVar);
        jwb.X(textView, i, hvbVar);
        if (!z && !z2) {
            if (z3 && TextUtils.isEmpty(str)) {
                textView.setText(ag6.M0(2131754375, null));
                textView.setPadding(pl.M(6.0f), pl.M(0.66f), pl.M(6.0f), pl.M(1.0f));
                textView.setTranslationX(pl.M(6.0f));
                fg0 Y = lvb.Y(lvb.p1(0.12f, v0), pl.M(32.0f), pl.M(32.0f));
                fwb K = jwb.K(0.12f, i);
                textView.setBackground(Y);
                jwb.j(textView, Y, null, K, hvbVar);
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
            textView.setPadding(pl.M(6.0f), pl.M(0.66f), pl.M(6.0f), pl.M(1.0f));
            textView.setTranslationX(pl.M(6.0f));
            ShapeDrawable b0 = lvb.b0(pl.M(32.0f), lvb.p1(0.12f, v0));
            fwb K2 = jwb.K(0.12f, i);
            textView.setBackground(b0);
            jwb.j(textView, b0, K2, null, hvbVar);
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
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.Zl));
        hashSet.add(Integer.valueOf(lvb.d6));
        hashSet.add(Integer.valueOf(lvb.k7));
        hashSet.add(Integer.valueOf(lvb.ui));
        hashSet.add(Integer.valueOf(lvb.ti));
        hashSet.add(Integer.valueOf(lvb.ce));
    }

    public final void b(int i, int i2) {
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        float f5;
        int i4;
        kc0 kc0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kc0Var.getLayoutParams();
        float f6 = 0.0f;
        if (ag6.a0) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        layoutParams.leftMargin = pl.M(f);
        if (ag6.a0) {
            f2 = i + 7;
        } else {
            f2 = 0.0f;
        }
        layoutParams.rightMargin = pl.M(f2);
        kc0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = ag6.a0;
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
        layoutParams2.leftMargin = pl.M(i3);
        if (ag6.a0) {
            f3 = i + 64 + i2;
        } else {
            if (checkBoxSquare != null) {
                i5 = 18;
            }
            f3 = i5 + 28;
        }
        layoutParams2.rightMargin = pl.M(f3);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        float f7 = 28.0f;
        if (ag6.a0) {
            f4 = 28.0f;
        } else {
            f4 = i + 64 + i2;
        }
        layoutParams3.leftMargin = pl.M(f4);
        if (ag6.a0) {
            f7 = i + 64 + i2;
        }
        layoutParams3.rightMargin = pl.M(f7);
        di2 di2Var = this.e;
        if (di2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) di2Var.getLayoutParams();
            if (ag6.a0) {
                f5 = 0.0f;
            } else {
                f5 = i + 32 + i2;
            }
            layoutParams4.leftMargin = pl.M(f5);
            if (ag6.a0) {
                f6 = i + 32 + i2;
            }
            layoutParams4.rightMargin = pl.M(f6);
        }
    }

    public final void c(boolean z, boolean z2) {
        int i = 0;
        di2 di2Var = this.e;
        if (di2Var != null) {
            if (di2Var.getVisibility() != 0) {
                di2Var.setVisibility(0);
            }
            di2Var.a(z, z2);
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
        gta gtaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            gtaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && gtaVar != null) {
            try {
                charSequence = ux3.m(charSequence, gtaVar.getPaint().getFontMetricsInt(), false, null, 0);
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
        if (i == rt7.n4) {
            this.b.invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            et3.a(canvas, lvb.R0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(dw7 dw7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = dw7Var.e;
        int i = this.Q;
        if (z2) {
            if (dw7Var.c <= 0) {
                if (dw7Var.f) {
                    M0 = ag6.M0(2131747714, null);
                } else {
                    M0 = ag6.M0(2131747715, null);
                }
            } else {
                M0 = ag6.M0(2131747719, null);
            }
        } else {
            boolean z3 = dw7Var.b;
            int i2 = dw7Var.c;
            int i3 = dw7Var.a;
            int i4 = 2131747530;
            if (i2 == 3 && i3 != Integer.MAX_VALUE) {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime <= 0) {
                    if (z3) {
                        M0 = ag6.M0(2131747592, null);
                    } else {
                        M0 = ag6.M0(2131747530, null);
                    }
                } else if (currentTime < 3600) {
                    M0 = ag6.a0("WillUnmuteIn", null, 2131742364, ag6.G(currentTime / 60, "Minutes", new Object[0]));
                } else if (currentTime < 86400) {
                    M0 = ag6.a0("WillUnmuteIn", null, 2131742364, ag6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else if (currentTime < 31536000) {
                    M0 = ag6.a0("WillUnmuteIn", null, 2131742364, ag6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                } else {
                    M0 = null;
                }
            } else {
                if (i2 == 0 || i2 == 1) {
                    if (z3) {
                        M0 = ag6.M0(2131747592, null);
                    }
                } else {
                    i4 = 2131747575;
                }
                M0 = ag6.M0(i4, null);
            }
            if (M0 == null) {
                M0 = ag6.M0(2131747568, null);
            }
            if (dw7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (uh3.B(dw7Var.d)) {
            TLRPC.EncryptedChat a1 = kh7.s1(i).a1(Integer.valueOf((int) (dw7Var.d & 4294967295L)));
            if (a1 != null && (X1 = kh7.s1(i).X1(Long.valueOf(a1.user_id))) != null) {
                d(X1, charSequence, M0, false);
            }
        } else if (uh3.D(dw7Var.d)) {
            Object X12 = kh7.s1(i).X1(Long.valueOf(dw7Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
            }
        } else {
            Object M02 = kh7.s1(i).M0(Long.valueOf(-dw7Var.d));
            if (M02 != null) {
                d(M02, charSequence, M0, z);
            }
        }
    }

    public final void g(int i, rfc rfcVar, boolean z) {
        CharSequence M0;
        CharSequence M02;
        long j = rfcVar.y;
        if (j > 0) {
            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
            String p = bjc.p(X1);
            if (X1 != null) {
                if (!TextUtils.isEmpty(p)) {
                    M02 = a10.i("@", p);
                } else if (X1.bot) {
                    M02 = ag6.M0(2131753141, null);
                } else if (X1.contact) {
                    M02 = ag6.M0(2131750749, null);
                } else {
                    M02 = ag6.M0(2131750676, null);
                }
                d(X1, null, M02, z);
                return;
            }
            return;
        }
        TLRPC.Chat M03 = kh7.s1(i).M0(Long.valueOf(-j));
        if (M03 != null) {
            if (M03.participants_count != 0) {
                boolean V = ne2.V(M03);
                int i2 = M03.participants_count;
                if (V) {
                    M0 = ag6.H(',', "Subscribers", i2);
                } else {
                    M0 = ag6.H(',', "Members", i2);
                }
            } else if (!ne2.t0(M03)) {
                if (ne2.T(M03) && !M03.megagroup) {
                    M0 = ag6.M0(2131752291, null);
                } else {
                    M0 = ag6.M0(2131748384, null);
                }
            } else if (ne2.T(M03) && !M03.megagroup) {
                M0 = ag6.M0(2131752280, null);
            } else {
                M0 = ag6.M0(2131748381, null);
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
            i += pl.M(6.0f);
        }
        if (ag6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (ag6.a0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kic.i(int):void");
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
        rt7.e().b(this, rt7.n4);
        this.x.a();
        this.w.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.n4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override
    public void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.T) {
            if (ag6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(68.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ag6.a0) {
                i = pl.M(68.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, lvb.j0);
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
            di2 di2Var = this.e;
            if (di2Var != null && di2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(di2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        }
        StringBuilder sb = new StringBuilder();
        gta gtaVar = this.b;
        if (gtaVar != null) {
            CharSequence text = gtaVar.getText();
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
        gta gtaVar2 = this.c;
        if (gtaVar2 != null) {
            CharSequence text3 = gtaVar2.getText();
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pl.M(f) + (this.T ? 1 : 0), 1073741824));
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
        gta gtaVar = this.b;
        gtaVar.setTextSize(15);
        boolean z = ag6.a0;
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
        gtaVar.setLayoutParams(j0f.d(-1, 20.0f, i6, f, 10.0f, f2, 0.0f));
        gta gtaVar2 = this.c;
        gtaVar2.setTextSize(13);
        boolean z2 = ag6.a0;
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
        gtaVar2.setLayoutParams(j0f.d(-1, 20.0f, i7, f3, 32.0f, f7, 0.0f));
        int M = pl.M(22.0f);
        kc0 kc0Var = this.a;
        kc0Var.setRoundRadius(M);
        boolean z3 = ag6.a0;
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
        kc0Var.setLayoutParams(j0f.d(44, 44.0f, i8, f4, 6.0f, f5, 0.0f));
        di2 di2Var = this.e;
        if (di2Var != null) {
            boolean z4 = ag6.a0;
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
            di2Var.setLayoutParams(j0f.d(24, 24.0f, i9, f6, 32.0f, f8, 0.0f));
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
            x6f.a(this.y);
            this.y.setImageResource(2131231275);
            ImageView imageView3 = this.y;
            int i = lvb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            hvb hvbVar = this.E;
            jwb.s(imageView3, i, hvbVar, mode);
            ImageView imageView4 = this.y;
            int i2 = lvb.i6;
            int i3 = 5;
            jwb.R(imageView4, lvb.f0(lvb.v0(i2, hvbVar), 5, -1), null, jwb.M(i2), hvbVar);
            ImageView imageView5 = this.y;
            boolean z = ag6.a0;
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
            addView(imageView5, j0f.d(30, 30.0f, i4, f, 0.0f, f2, 0.0f));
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
            hvb hvbVar = this.E;
            if (!this.b0) {
                this.R = lvb.v0(lvb.y6, hvbVar);
                this.S = lvb.v0(lvb.Zl, hvbVar);
            }
            gta gtaVar = this.c;
            if (gtaVar != null) {
                int textColor = gtaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    gtaVar.setTextColor(this.S);
                } else if (textColor == i) {
                    gtaVar.setTextColor(this.R);
                }
            }
            kc0 kc0Var = this.a;
            if (kc0Var != null) {
                kc0Var.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public kic(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
