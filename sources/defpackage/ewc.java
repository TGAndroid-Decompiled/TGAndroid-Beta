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
public class ewc extends FrameLayout implements f38, e8c {
    public final h8c H;
    public final le0 I;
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
    public final ge0 a;
    public final zb2 a0;
    public final p5b b;
    public long b0;
    public final p5b c;
    public boolean c0;
    public final ImageView d;
    public boolean d0;
    public final fl2 e;
    public boolean e0;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final pn w;
    public final pn x;
    public ImageView y;

    public ewc(int i, int i2, h8c h8cVar, Context context, boolean z, boolean z2) {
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
        this.T = hwc.w0;
        this.a0 = new zb2(this);
        this.H = h8cVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            rl4.w(textView, l8c.Bi, h8cVar, 1, 14.0f);
            textView.setBackground(d8c.f(l8c.xi, 14.0f));
            textView.setText(xo6.M0(2131754479, null));
            textView.setPadding(cn.M(17.0f), 0, cn.M(17.0f), 0);
            boolean z3 = xo6.a0;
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
            addView(textView, mgf.d(-2, 28.0f, i20, f13, 15.0f, f14, 0.0f));
            i3 = (int) Math.ceil((j19.e(textView, textView.getPaint()) + cn.M(48.0f)) / cn.p);
        } else {
            i3 = 0;
        }
        this.U = l8c.u0(l8c.s6, h8cVar);
        this.V = l8c.u0(l8c.Rl, h8cVar);
        this.I = new le0((h8c) null);
        ge0 ge0Var = new ge0((byte) 10, context, this);
        this.a = ge0Var;
        ge0Var.setRoundRadius(cn.M(24.0f));
        boolean z4 = xo6.a0;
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
        addView(ge0Var, mgf.d(46, 46.0f, i21, f, 6.0f, f2, 0.0f));
        setClipChildren(false);
        p5b p5bVar = new p5b(context);
        this.b = p5bVar;
        n9c.W(p5bVar, l8c.A6, h8cVar);
        p5bVar.setTypeface(cn.o());
        p5bVar.setTextSize(16);
        if (xo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        p5bVar.setGravity(i5 | 48);
        boolean z5 = xo6.a0;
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
        addView(p5bVar, mgf.d(-1, 20.0f, i22, f15, 10.0f, i8, 0.0f));
        this.w = new pn(cn.M(20.0f), p5bVar);
        this.x = new pn(cn.M(20.0f), p5bVar);
        p5b p5bVar2 = new p5b(context);
        this.c = p5bVar2;
        p5bVar2.setTextSize(15);
        if (xo6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        p5bVar2.setGravity(i9 | 48);
        boolean z6 = xo6.a0;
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
        addView(p5bVar2, mgf.d(-1, 20.0f, i23, f16, 32.0f, i12, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i24 = l8c.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView, i24, h8cVar, mode);
        imageView.setVisibility(8);
        boolean z7 = xo6.a0;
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
        addView(imageView, mgf.d(-2, -2.0f, i25, f3, 0.0f, f4, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = xo6.a0;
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
            addView(checkBoxSquare, mgf.d(18, 18.0f, i26, f11, 0.0f, f12, 0.0f));
        } else if (i2 == 1) {
            fl2 fl2Var = new fl2(21, h8cVar, context);
            this.e = fl2Var;
            fl2Var.setDrawUnchecked(false);
            fl2Var.setDrawBackgroundAsArc(3);
            fl2Var.b(-1, l8c.X5, l8c.e7);
            boolean z9 = xo6.a0;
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
            addView(fl2Var, mgf.d(24, 24.0f, i27, f7, 36.0f, f8, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131230862);
            n9c.s(imageView2, l8c.xi, h8cVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = xo6.a0;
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
            addView(imageView2, mgf.d(24, 24.0f, i28, f5, 0.0f, f6, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            anf.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            n9c.X(textView2, l8c.di, h8cVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = xo6.a0;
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
            addView(textView2, mgf.d(-2, -2.0f, i29, f9, 10.0f, f10, 0.0f));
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
            i = l8c.mi;
        } else if (z) {
            i = l8c.li;
        } else if (z3 && TextUtils.isEmpty(str)) {
            i = l8c.xi;
        } else {
            i = l8c.Wd;
        }
        h8c h8cVar = this.H;
        int u0 = l8c.u0(i, h8cVar);
        n9c.X(textView, i, h8cVar);
        if (!z && !z2) {
            if (z3 && TextUtils.isEmpty(str)) {
                textView.setText(xo6.M0(2131754375, null));
                textView.setPadding(cn.M(6.0f), cn.M(0.66f), cn.M(6.0f), cn.M(1.0f));
                textView.setTranslationX(cn.M(6.0f));
                l4a W = l8c.W(l8c.q1(0.12f, u0), cn.M(32.0f), cn.M(32.0f));
                j9c K = n9c.K(0.12f, i);
                textView.setBackground(W);
                n9c.j(textView, W, null, K, h8cVar);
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
            textView.setPadding(cn.M(6.0f), cn.M(0.66f), cn.M(6.0f), cn.M(1.0f));
            textView.setTranslationX(cn.M(6.0f));
            ShapeDrawable Z = l8c.Z(cn.M(32.0f), l8c.q1(0.12f, u0));
            j9c K2 = n9c.K(0.12f, i);
            textView.setBackground(Z);
            n9c.j(textView, Z, K2, null, h8cVar);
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
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.Rl));
        hashSet.add(Integer.valueOf(l8c.X5));
        hashSet.add(Integer.valueOf(l8c.e7));
        hashSet.add(Integer.valueOf(l8c.mi));
        hashSet.add(Integer.valueOf(l8c.li));
        hashSet.add(Integer.valueOf(l8c.Wd));
    }

    public final void b(int i, int i2) {
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        float f5;
        int i4;
        ge0 ge0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ge0Var.getLayoutParams();
        float f6 = 0.0f;
        if (xo6.a0) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        layoutParams.leftMargin = cn.M(f);
        if (xo6.a0) {
            f2 = i + 7;
        } else {
            f2 = 0.0f;
        }
        layoutParams.rightMargin = cn.M(f2);
        ge0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = xo6.a0;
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
        layoutParams2.leftMargin = cn.M(i3);
        if (xo6.a0) {
            f3 = i + 64 + i2;
        } else {
            if (checkBoxSquare != null) {
                i5 = 18;
            }
            f3 = i5 + 28;
        }
        layoutParams2.rightMargin = cn.M(f3);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        float f7 = 28.0f;
        if (xo6.a0) {
            f4 = 28.0f;
        } else {
            f4 = i + 64 + i2;
        }
        layoutParams3.leftMargin = cn.M(f4);
        if (xo6.a0) {
            f7 = i + 64 + i2;
        }
        layoutParams3.rightMargin = cn.M(f7);
        fl2 fl2Var = this.e;
        if (fl2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) fl2Var.getLayoutParams();
            if (xo6.a0) {
                f5 = 0.0f;
            } else {
                f5 = i + 32 + i2;
            }
            layoutParams4.leftMargin = cn.M(f5);
            if (xo6.a0) {
                f6 = i + 32 + i2;
            }
            layoutParams4.rightMargin = cn.M(f6);
        }
    }

    public final void c(boolean z, boolean z2) {
        int i = 0;
        fl2 fl2Var = this.e;
        if (fl2Var != null) {
            if (fl2Var.getVisibility() != 0) {
                fl2Var.setVisibility(0);
            }
            fl2Var.a(z, z2);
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
        p5b p5bVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.M = null;
            this.L = null;
            this.J = false;
            this.K = null;
            p5bVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.M = charSequence2;
        if (charSequence != null && p5bVar != null) {
            try {
                charSequence = u24.m(charSequence, p5bVar.getPaint().getFontMetricsInt(), false, null, 0);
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
        if (i == j38.r4) {
            this.b.invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.c0 && view == this.a) {
            yx3.a(canvas, l8c.P0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(v58 v58Var, CharSequence charSequence, boolean z) {
        String M0;
        Object a2;
        boolean z2 = v58Var.e;
        int i = this.T;
        if (z2) {
            if (v58Var.c <= 0) {
                if (v58Var.f) {
                    M0 = xo6.M0(2131747602, null);
                } else {
                    M0 = xo6.M0(2131747603, null);
                }
            } else {
                M0 = xo6.M0(2131747607, null);
            }
        } else {
            boolean z3 = v58Var.b;
            int i2 = v58Var.c;
            int i3 = v58Var.a;
            int i4 = 2131747418;
            if (i2 == 3 && i3 != Integer.MAX_VALUE) {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime <= 0) {
                    if (z3) {
                        M0 = xo6.M0(2131747480, null);
                    } else {
                        M0 = xo6.M0(2131747418, null);
                    }
                } else if (currentTime < 3600) {
                    M0 = xo6.a0("WillUnmuteIn", null, 2131742208, xo6.G(currentTime / 60, "Minutes", new Object[0]));
                } else if (currentTime < 86400) {
                    M0 = xo6.a0("WillUnmuteIn", null, 2131742208, xo6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else if (currentTime < 31536000) {
                    M0 = xo6.a0("WillUnmuteIn", null, 2131742208, xo6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                } else {
                    M0 = null;
                }
            } else {
                if (i2 == 0 || i2 == 1) {
                    if (z3) {
                        M0 = xo6.M0(2131747480, null);
                    }
                } else {
                    i4 = 2131747463;
                }
                M0 = xo6.M0(i4, null);
            }
            if (M0 == null) {
                M0 = xo6.M0(2131747456, null);
            }
            if (v58Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (km3.B(v58Var.d)) {
            TLRPC.EncryptedChat b1 = pq7.v1(i).b1(Integer.valueOf((int) (v58Var.d & 4294967295L)));
            if (b1 != null && (a2 = pq7.v1(i).a2(Long.valueOf(b1.user_id))) != null) {
                d(a2, charSequence, M0, false);
            }
        } else if (km3.D(v58Var.d)) {
            Object a22 = pq7.v1(i).a2(Long.valueOf(v58Var.d));
            if (a22 != null) {
                d(a22, charSequence, M0, z);
            }
        } else {
            Object N0 = pq7.v1(i).N0(Long.valueOf(-v58Var.d));
            if (N0 != null) {
                d(N0, charSequence, M0, z);
            }
        }
    }

    public final void g(int i, htc htcVar, boolean z) {
        CharSequence M0;
        CharSequence M02;
        long j = htcVar.y;
        if (j > 0) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
            String p = uwc.p(a2);
            if (a2 != null) {
                if (!TextUtils.isEmpty(p)) {
                    M02 = y50.i("@", p);
                } else if (a2.bot) {
                    M02 = xo6.M0(2131753111, null);
                } else if (a2.contact) {
                    M02 = xo6.M0(2131750715, null);
                } else {
                    M02 = xo6.M0(2131750642, null);
                }
                d(a2, null, M02, z);
                return;
            }
            return;
        }
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
        if (N0 != null) {
            if (N0.participants_count != 0) {
                boolean V = hh2.V(N0);
                int i2 = N0.participants_count;
                if (V) {
                    M0 = xo6.H(',', "Subscribers", i2);
                } else {
                    M0 = xo6.H(',', "Members", i2);
                }
            } else if (!hh2.t0(N0)) {
                if (hh2.T(N0) && !N0.megagroup) {
                    M0 = xo6.M0(2131752258, null);
                } else {
                    M0 = xo6.M0(2131748277, null);
                }
            } else if (hh2.T(N0) && !N0.megagroup) {
                M0 = xo6.M0(2131752247, null);
            } else {
                M0 = xo6.M0(2131748274, null);
            }
            d(N0, null, M0, z);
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
            i += cn.M(6.0f);
        }
        if (xo6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (xo6.a0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewc.i(int):void");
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
        j38.e().b(this, j38.r4);
        this.x.a();
        this.w.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.e().n(this, j38.r4);
        this.x.b();
        this.w.b();
        this.a0.g();
    }

    @Override
    public void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.W) {
            if (xo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(68.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
                i = cn.M(68.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, l8c.h0);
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
            fl2 fl2Var = this.e;
            if (fl2Var != null && fl2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(fl2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        }
        StringBuilder sb = new StringBuilder();
        p5b p5bVar = this.b;
        if (p5bVar != null) {
            CharSequence text = p5bVar.getText();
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
        p5b p5bVar2 = this.c;
        if (p5bVar2 != null) {
            CharSequence text3 = p5bVar2.getText();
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cn.M(f) + (this.W ? 1 : 0), 1073741824));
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
        p5b p5bVar = this.b;
        p5bVar.setTextSize(15);
        boolean z = xo6.a0;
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
        p5bVar.setLayoutParams(mgf.d(-1, 20.0f, i6, f, 10.0f, f2, 0.0f));
        p5b p5bVar2 = this.c;
        p5bVar2.setTextSize(13);
        boolean z2 = xo6.a0;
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
        p5bVar2.setLayoutParams(mgf.d(-1, 20.0f, i7, f3, 32.0f, f7, 0.0f));
        int M = cn.M(22.0f);
        ge0 ge0Var = this.a;
        ge0Var.setRoundRadius(M);
        boolean z3 = xo6.a0;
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
        ge0Var.setLayoutParams(mgf.d(44, 44.0f, i8, f4, 6.0f, f5, 0.0f));
        fl2 fl2Var = this.e;
        if (fl2Var != null) {
            boolean z4 = xo6.a0;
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
            fl2Var.setLayoutParams(mgf.d(24, 24.0f, i9, f6, 32.0f, f8, 0.0f));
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
            anf.a(this.y);
            this.y.setImageResource(2131231278);
            ImageView imageView3 = this.y;
            int i = l8c.u6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            h8c h8cVar = this.H;
            n9c.s(imageView3, i, h8cVar, mode);
            ImageView imageView4 = this.y;
            int i2 = l8c.c6;
            int i3 = 5;
            n9c.R(imageView4, l8c.d0(l8c.u0(i2, h8cVar), 5, -1), null, n9c.M(i2), h8cVar);
            ImageView imageView5 = this.y;
            boolean z = xo6.a0;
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
            addView(imageView5, mgf.d(30, 30.0f, i4, f, 0.0f, f2, 0.0f));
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
            h8c h8cVar = this.H;
            if (!this.e0) {
                this.U = l8c.u0(l8c.s6, h8cVar);
                this.V = l8c.u0(l8c.Rl, h8cVar);
            }
            p5b p5bVar = this.c;
            if (p5bVar != null) {
                int textColor = p5bVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    p5bVar.setTextColor(this.V);
                } else if (textColor == i) {
                    p5bVar.setTextColor(this.U);
                }
            }
            ge0 ge0Var = this.a;
            if (ge0Var != null) {
                ge0Var.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public ewc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
