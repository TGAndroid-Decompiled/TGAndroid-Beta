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
public class jfe extends FrameLayout implements a38, hrd {
    public final krd H;
    public final je0 I;
    public boolean J;
    public Object K;
    public CharSequence L;
    public CharSequence M;
    public int N;
    public boolean O;
    public String P;
    public String Q;
    public int R;
    public TLRPC.FileLocation S;
    public final int T;
    public int U;
    public int V;
    public boolean W;
    public final ee0 a;
    public final rb2 a0;
    public final i5b b;
    public long b0;
    public final i5b c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final wk2 e;
    public boolean e0;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final nn w;
    public final nn x;
    public ImageView y;

    public jfe(int i, int i2, krd krdVar, Context context, boolean z, boolean z2) {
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
        this.T = mfe.w0;
        this.a0 = new rb2(this);
        this.H = krdVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            kl4.w(textView, ord.Bi, krdVar, 1, 14.0f);
            textView.setBackground(grd.f(ord.xi, 14.0f));
            textView.setText(qo6.M0(2131754479, null));
            textView.setPadding(an.M(17.0f), 0, an.M(17.0f), 0);
            boolean z3 = qo6.a0;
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
            addView(textView, tzg.d(-2, 28.0f, i20, f13, 15.0f, f14, 0.0f));
            i3 = (int) Math.ceil((g19.e(textView, textView.getPaint()) + an.M(48.0f)) / an.p);
        } else {
            i3 = 0;
        }
        this.U = ord.u0(ord.s6, krdVar);
        this.V = ord.u0(ord.Rl, krdVar);
        this.I = new je0((krd) null);
        ee0 ee0Var = new ee0((byte) 10, context, this);
        this.a = ee0Var;
        ee0Var.setRoundRadius(an.M(24.0f));
        boolean z4 = qo6.a0;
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
        addView(ee0Var, tzg.d(46, 46.0f, i21, f, 6.0f, f2, 0.0f));
        setClipChildren(false);
        i5b i5bVar = new i5b(context);
        this.b = i5bVar;
        qsd.W(i5bVar, ord.A6, krdVar);
        i5bVar.setTypeface(an.o());
        i5bVar.setTextSize(16);
        if (qo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        i5bVar.setGravity(i5 | 48);
        boolean z5 = qo6.a0;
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
        addView(i5bVar, tzg.d(-1, 20.0f, i22, f15, 10.0f, i8, 0.0f));
        this.w = new nn(an.M(20.0f), i5bVar);
        this.x = new nn(an.M(20.0f), i5bVar);
        i5b i5bVar2 = new i5b(context);
        this.c = i5bVar2;
        i5bVar2.setTextSize(15);
        if (qo6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        i5bVar2.setGravity(i9 | 48);
        boolean z6 = qo6.a0;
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
        addView(i5bVar2, tzg.d(-1, 20.0f, i23, f16, 32.0f, i12, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i24 = ord.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView, i24, krdVar, mode);
        imageView.setVisibility(8);
        boolean z7 = qo6.a0;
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
        addView(imageView, tzg.d(-2, -2.0f, i25, f3, 0.0f, f4, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = qo6.a0;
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
            addView(checkBoxSquare, tzg.d(18, 18.0f, i26, f11, 0.0f, f12, 0.0f));
        } else if (i2 == 1) {
            wk2 wk2Var = new wk2(21, krdVar, context);
            this.e = wk2Var;
            wk2Var.setDrawUnchecked(false);
            wk2Var.setDrawBackgroundAsArc(3);
            wk2Var.b(-1, ord.X5, ord.e7);
            boolean z9 = qo6.a0;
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
            addView(wk2Var, tzg.d(24, 24.0f, i27, f7, 36.0f, f8, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131230862);
            qsd.s(imageView2, ord.xi, krdVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = qo6.a0;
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
            addView(imageView2, tzg.d(24, 24.0f, i28, f5, 0.0f, f6, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            m6h.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            qsd.X(textView2, ord.di, krdVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = qo6.a0;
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
            addView(textView2, tzg.d(-2, -2.0f, i29, f9, 10.0f, f10, 0.0f));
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
            i = ord.mi;
        } else if (z) {
            i = ord.li;
        } else if (z3 && TextUtils.isEmpty(str)) {
            i = ord.xi;
        } else {
            i = ord.Wd;
        }
        krd krdVar = this.H;
        int u0 = ord.u0(i, krdVar);
        qsd.X(textView, i, krdVar);
        if (!z && !z2) {
            if (z3 && TextUtils.isEmpty(str)) {
                textView.setText(qo6.M0(2131754375, null));
                textView.setPadding(an.M(6.0f), an.M(0.66f), an.M(6.0f), an.M(1.0f));
                textView.setTranslationX(an.M(6.0f));
                e4a W = ord.W(ord.q1(0.12f, u0), an.M(32.0f), an.M(32.0f));
                msd K = qsd.K(0.12f, i);
                textView.setBackground(W);
                qsd.j(textView, W, null, K, krdVar);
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
            textView.setPadding(an.M(6.0f), an.M(0.66f), an.M(6.0f), an.M(1.0f));
            textView.setTranslationX(an.M(6.0f));
            ShapeDrawable Z = ord.Z(an.M(32.0f), ord.q1(0.12f, u0));
            msd K2 = qsd.K(0.12f, i);
            textView.setBackground(Z);
            qsd.j(textView, Z, K2, null, krdVar);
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
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.Rl));
        hashSet.add(Integer.valueOf(ord.X5));
        hashSet.add(Integer.valueOf(ord.e7));
        hashSet.add(Integer.valueOf(ord.mi));
        hashSet.add(Integer.valueOf(ord.li));
        hashSet.add(Integer.valueOf(ord.Wd));
    }

    public final void b(int i, int i2) {
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        float f5;
        int i4;
        ee0 ee0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ee0Var.getLayoutParams();
        float f6 = 0.0f;
        if (qo6.a0) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        layoutParams.leftMargin = an.M(f);
        if (qo6.a0) {
            f2 = i + 7;
        } else {
            f2 = 0.0f;
        }
        layoutParams.rightMargin = an.M(f2);
        ee0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = qo6.a0;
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
        layoutParams2.leftMargin = an.M(i3);
        if (qo6.a0) {
            f3 = i + 64 + i2;
        } else {
            if (checkBoxSquare != null) {
                i5 = 18;
            }
            f3 = i5 + 28;
        }
        layoutParams2.rightMargin = an.M(f3);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        float f7 = 28.0f;
        if (qo6.a0) {
            f4 = 28.0f;
        } else {
            f4 = i + 64 + i2;
        }
        layoutParams3.leftMargin = an.M(f4);
        if (qo6.a0) {
            f7 = i + 64 + i2;
        }
        layoutParams3.rightMargin = an.M(f7);
        wk2 wk2Var = this.e;
        if (wk2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) wk2Var.getLayoutParams();
            if (qo6.a0) {
                f5 = 0.0f;
            } else {
                f5 = i + 32 + i2;
            }
            layoutParams4.leftMargin = an.M(f5);
            if (qo6.a0) {
                f6 = i + 32 + i2;
            }
            layoutParams4.rightMargin = an.M(f6);
        }
    }

    public final void c(boolean z, boolean z2) {
        int i = 0;
        wk2 wk2Var = this.e;
        if (wk2Var != null) {
            if (wk2Var.getVisibility() != 0) {
                wk2Var.setVisibility(0);
            }
            wk2Var.a(z, z2);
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
        i5b i5bVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.M = null;
            this.L = null;
            this.J = false;
            this.K = null;
            i5bVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.M = charSequence2;
        if (charSequence != null && i5bVar != null) {
            try {
                charSequence = p24.m(charSequence, i5bVar.getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
        }
        this.L = charSequence;
        this.J = !(obj instanceof String);
        this.K = obj;
        this.W = z;
        setWillNotDraw(!z);
        i(0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            this.b.invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.c0 && view == this.a) {
            sx3.a(canvas, ord.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(q58 q58Var, CharSequence charSequence, boolean z) {
        String M0;
        Object b2;
        boolean z2 = q58Var.e;
        int i = this.T;
        if (z2) {
            if (q58Var.c <= 0) {
                if (q58Var.f) {
                    M0 = qo6.M0(2131747605, null);
                } else {
                    M0 = qo6.M0(2131747606, null);
                }
            } else {
                M0 = qo6.M0(2131747610, null);
            }
        } else {
            boolean z3 = q58Var.b;
            int i2 = q58Var.c;
            int i3 = q58Var.a;
            int i4 = 2131747421;
            if (i2 == 3 && i3 != Integer.MAX_VALUE) {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime <= 0) {
                    if (z3) {
                        M0 = qo6.M0(2131747483, null);
                    } else {
                        M0 = qo6.M0(2131747421, null);
                    }
                } else if (currentTime < 3600) {
                    M0 = qo6.a0("WillUnmuteIn", null, 2131742211, qo6.G(currentTime / 60, "Minutes", new Object[0]));
                } else if (currentTime < 86400) {
                    M0 = qo6.a0("WillUnmuteIn", null, 2131742211, qo6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else if (currentTime < 31536000) {
                    M0 = qo6.a0("WillUnmuteIn", null, 2131742211, qo6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                } else {
                    M0 = null;
                }
            } else {
                if (i2 == 0 || i2 == 1) {
                    if (z3) {
                        M0 = qo6.M0(2131747483, null);
                    }
                } else {
                    i4 = 2131747466;
                }
                M0 = qo6.M0(i4, null);
            }
            if (M0 == null) {
                M0 = qo6.M0(2131747459, null);
            }
            if (q58Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (dm3.B(q58Var.d)) {
            TLRPC.EncryptedChat c1 = kq7.w1(i).c1(Integer.valueOf((int) (q58Var.d & 4294967295L)));
            if (c1 != null && (b2 = kq7.w1(i).b2(Long.valueOf(c1.user_id))) != null) {
                d(b2, charSequence, M0, false);
            }
        } else if (dm3.D(q58Var.d)) {
            Object b22 = kq7.w1(i).b2(Long.valueOf(q58Var.d));
            if (b22 != null) {
                d(b22, charSequence, M0, z);
            }
        } else {
            Object O0 = kq7.w1(i).O0(Long.valueOf(-q58Var.d));
            if (O0 != null) {
                d(O0, charSequence, M0, z);
            }
        }
    }

    public final void g(int i, lce lceVar, boolean z) {
        CharSequence M0;
        CharSequence M02;
        long j = lceVar.y;
        if (j > 0) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
            String p = zfe.p(b2);
            if (b2 != null) {
                if (!TextUtils.isEmpty(p)) {
                    M02 = w50.i("@", p);
                } else if (b2.bot) {
                    M02 = qo6.M0(2131753111, null);
                } else if (b2.contact) {
                    M02 = qo6.M0(2131750715, null);
                } else {
                    M02 = qo6.M0(2131750642, null);
                }
                d(b2, null, M02, z);
                return;
            }
            return;
        }
        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            if (O0.participants_count != 0) {
                boolean V = yg2.V(O0);
                int i2 = O0.participants_count;
                if (V) {
                    M0 = qo6.H(',', "Subscribers", i2);
                } else {
                    M0 = qo6.H(',', "Members", i2);
                }
            } else if (!yg2.t0(O0)) {
                if (yg2.T(O0) && !O0.megagroup) {
                    M0 = qo6.M0(2131752258, null);
                } else {
                    M0 = qo6.M0(2131748280, null);
                }
            } else if (yg2.T(O0) && !O0.megagroup) {
                M0 = qo6.M0(2131752247, null);
            } else {
                M0 = qo6.M0(2131748277, null);
            }
            d(O0, null, M0, z);
        }
    }

    public Object getCurrentObject() {
        return this.K;
    }

    public long getDialogId() {
        return this.b0;
    }

    public CharSequence getName() {
        return this.b.getText();
    }

    public final void h(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (i > 0) {
            i += an.M(6.0f);
        }
        if (qo6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (qo6.a0) {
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

    public void i(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jfe.i(int):void");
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
        e38.e().b(this, e38.r4);
        this.x.a();
        this.w.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.e().n(this, e38.r4);
        this.x.b();
        this.w.b();
        this.a0.g();
    }

    @Override
    public void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.W) {
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(68.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(68.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ord.h0);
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
            wk2 wk2Var = this.e;
            if (wk2Var != null && wk2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(wk2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        }
        StringBuilder sb = new StringBuilder();
        i5b i5bVar = this.b;
        if (i5bVar != null) {
            CharSequence text = i5bVar.getText();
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
        i5b i5bVar2 = this.c;
        if (i5bVar2 != null) {
            CharSequence text3 = i5bVar2.getText();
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
        if (this.d0) {
            f = 56.0f;
        } else {
            f = 58.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(an.M(f) + (this.W ? 1 : 0), 1073741824));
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
        this.d0 = true;
        i5b i5bVar = this.b;
        i5bVar.setTextSize(15);
        boolean z = qo6.a0;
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
        i5bVar.setLayoutParams(tzg.d(-1, 20.0f, i6, f, 10.0f, f2, 0.0f));
        i5b i5bVar2 = this.c;
        i5bVar2.setTextSize(13);
        boolean z2 = qo6.a0;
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
        i5bVar2.setLayoutParams(tzg.d(-1, 20.0f, i7, f3, 32.0f, f7, 0.0f));
        int M = an.M(22.0f);
        ee0 ee0Var = this.a;
        ee0Var.setRoundRadius(M);
        boolean z3 = qo6.a0;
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
        ee0Var.setLayoutParams(tzg.d(44, 44.0f, i8, f4, 6.0f, f5, 0.0f));
        wk2 wk2Var = this.e;
        if (wk2Var != null) {
            boolean z4 = qo6.a0;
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
            wk2Var.setLayoutParams(tzg.d(24, 24.0f, i9, f6, 32.0f, f8, 0.0f));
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
            m6h.a(this.y);
            this.y.setImageResource(2131231278);
            ImageView imageView3 = this.y;
            int i = ord.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            krd krdVar = this.H;
            qsd.s(imageView3, i, krdVar, mode);
            ImageView imageView4 = this.y;
            int i2 = ord.c6;
            int i3 = 5;
            qsd.R(imageView4, ord.d0(ord.u0(i2, krdVar), 5, -1), null, qsd.M(i2), krdVar);
            ImageView imageView5 = this.y;
            boolean z = qo6.a0;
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
            addView(imageView5, tzg.d(30, 30.0f, i4, f, 0.0f, f2, 0.0f));
        }
        this.y.setOnClickListener(onClickListener);
    }

    public void setCurrentId(int i) {
        this.N = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.b.setTypeface(typeface);
    }

    public void setQuery(String str) {
        this.P = str;
        i(0);
    }

    public void setSelfAsSavedMessages(boolean z) {
        this.O = z;
    }

    @Override
    public final void updateColors() {
        try {
            int i = this.U;
            int i2 = this.V;
            krd krdVar = this.H;
            if (!this.e0) {
                this.U = ord.u0(ord.s6, krdVar);
                this.V = ord.u0(ord.Rl, krdVar);
            }
            i5b i5bVar = this.c;
            if (i5bVar != null) {
                int textColor = i5bVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    i5bVar.setTextColor(this.V);
                } else if (textColor == i) {
                    i5bVar.setTextColor(this.U);
                }
            }
            ee0 ee0Var = this.a;
            if (ee0Var != null) {
                ee0Var.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public jfe(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
