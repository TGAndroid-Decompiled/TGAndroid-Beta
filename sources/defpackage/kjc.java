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
public class kjc extends FrameLayout implements zu7, fwb {
    public final iwb E;
    public final zc0 F;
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
    public final x92 U;
    public long V;
    public boolean W;
    public final uc0 a;
    public boolean a0;
    public final qua b;
    public boolean b0;
    public final qua c;
    public final ImageView d;
    public final mi2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final om w;
    public final om x;
    public ImageView y;

    public kjc(int i, int i2, iwb iwbVar, Context context, boolean z, boolean z2) {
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
        this.Q = njc.t0;
        this.U = new x92(this);
        this.E = iwbVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            bh4.w(textView, nwb.Hi, iwbVar, 1, 14.0f);
            textView.setBackground(ewb.f(nwb.Di, 14.0f));
            textView.setText(kh6.M0(2131754479, null));
            textView.setPadding(bm.M(17.0f), 0, bm.M(17.0f), 0);
            boolean z3 = kh6.a0;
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
            addView(textView, k1f.d(-2, 28.0f, i20, f13, 15.0f, f14, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + bm.M(48.0f)) / bm.p);
        } else {
            i3 = 0;
        }
        this.R = nwb.w0(nwb.y6, iwbVar);
        this.S = nwb.w0(nwb.Xl, iwbVar);
        this.F = new zc0((iwb) null);
        uc0 uc0Var = new uc0((byte) 10, context, this);
        this.a = uc0Var;
        uc0Var.setRoundRadius(bm.M(24.0f));
        boolean z4 = kh6.a0;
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
        addView(uc0Var, k1f.d(46, 46.0f, i21, f, 6.0f, f2, 0.0f));
        setClipChildren(false);
        qua quaVar = new qua(context);
        this.b = quaVar;
        lxb.W(quaVar, nwb.G6, iwbVar);
        quaVar.setTypeface(bm.o());
        quaVar.setTextSize(16);
        if (kh6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        quaVar.setGravity(i5 | 48);
        boolean z5 = kh6.a0;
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
        addView(quaVar, k1f.d(-1, 20.0f, i22, f15, 10.0f, i8, 0.0f));
        this.w = new om(bm.M(20.0f), quaVar);
        this.x = new om(bm.M(20.0f), quaVar);
        qua quaVar2 = new qua(context);
        this.c = quaVar2;
        quaVar2.setTextSize(15);
        if (kh6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        quaVar2.setGravity(i9 | 48);
        boolean z6 = kh6.a0;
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
        addView(quaVar2, k1f.d(-1, 20.0f, i23, f16, 32.0f, i12, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i24 = nwb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lxb.s(imageView, i24, iwbVar, mode);
        imageView.setVisibility(8);
        boolean z7 = kh6.a0;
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
        addView(imageView, k1f.d(-2, -2.0f, i25, f3, 0.0f, f4, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = kh6.a0;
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
            addView(checkBoxSquare, k1f.d(18, 18.0f, i26, f11, 0.0f, f12, 0.0f));
        } else if (i2 == 1) {
            mi2 mi2Var = new mi2(21, iwbVar, context);
            this.e = mi2Var;
            mi2Var.setDrawUnchecked(false);
            mi2Var.setDrawBackgroundAsArc(3);
            mi2Var.b(-1, nwb.d6, nwb.k7);
            boolean z9 = kh6.a0;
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
            addView(mi2Var, k1f.d(24, 24.0f, i27, f7, 36.0f, f8, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131230862);
            lxb.s(imageView2, nwb.Di, iwbVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = kh6.a0;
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
            addView(imageView2, k1f.d(24, 24.0f, i28, f5, 0.0f, f6, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            w7f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            lxb.X(textView2, nwb.ji, iwbVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = kh6.a0;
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
            addView(textView2, k1f.d(-2, -2.0f, i29, f9, 10.0f, f10, 0.0f));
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
            i = nwb.si;
        } else if (z) {
            i = nwb.ri;
        } else if (z3 && TextUtils.isEmpty(str)) {
            i = nwb.Di;
        } else {
            i = nwb.ce;
        }
        iwb iwbVar = this.E;
        int w0 = nwb.w0(i, iwbVar);
        lxb.X(textView, i, iwbVar);
        if (!z && !z2) {
            if (z3 && TextUtils.isEmpty(str)) {
                textView.setText(kh6.M0(2131754375, null));
                textView.setPadding(bm.M(6.0f), bm.M(0.66f), bm.M(6.0f), bm.M(1.0f));
                textView.setTranslationX(bm.M(6.0f));
                pg0 Y = nwb.Y(nwb.r1(0.12f, w0), bm.M(32.0f), bm.M(32.0f));
                hxb K = lxb.K(0.12f, i);
                textView.setBackground(Y);
                lxb.j(textView, Y, null, K, iwbVar);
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
            textView.setPadding(bm.M(6.0f), bm.M(0.66f), bm.M(6.0f), bm.M(1.0f));
            textView.setTranslationX(bm.M(6.0f));
            ShapeDrawable b0 = nwb.b0(bm.M(32.0f), nwb.r1(0.12f, w0));
            hxb K2 = lxb.K(0.12f, i);
            textView.setBackground(b0);
            lxb.j(textView, b0, K2, null, iwbVar);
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
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.Xl));
        hashSet.add(Integer.valueOf(nwb.d6));
        hashSet.add(Integer.valueOf(nwb.k7));
        hashSet.add(Integer.valueOf(nwb.si));
        hashSet.add(Integer.valueOf(nwb.ri));
        hashSet.add(Integer.valueOf(nwb.ce));
    }

    public final void b(int i, int i2) {
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        float f5;
        int i4;
        uc0 uc0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) uc0Var.getLayoutParams();
        float f6 = 0.0f;
        if (kh6.a0) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        layoutParams.leftMargin = bm.M(f);
        if (kh6.a0) {
            f2 = i + 7;
        } else {
            f2 = 0.0f;
        }
        layoutParams.rightMargin = bm.M(f2);
        uc0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = kh6.a0;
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
        layoutParams2.leftMargin = bm.M(i3);
        if (kh6.a0) {
            f3 = i + 64 + i2;
        } else {
            if (checkBoxSquare != null) {
                i5 = 18;
            }
            f3 = i5 + 28;
        }
        layoutParams2.rightMargin = bm.M(f3);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        float f7 = 28.0f;
        if (kh6.a0) {
            f4 = 28.0f;
        } else {
            f4 = i + 64 + i2;
        }
        layoutParams3.leftMargin = bm.M(f4);
        if (kh6.a0) {
            f7 = i + 64 + i2;
        }
        layoutParams3.rightMargin = bm.M(f7);
        mi2 mi2Var = this.e;
        if (mi2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) mi2Var.getLayoutParams();
            if (kh6.a0) {
                f5 = 0.0f;
            } else {
                f5 = i + 32 + i2;
            }
            layoutParams4.leftMargin = bm.M(f5);
            if (kh6.a0) {
                f6 = i + 32 + i2;
            }
            layoutParams4.rightMargin = bm.M(f6);
        }
    }

    public final void c(boolean z, boolean z2) {
        int i = 0;
        mi2 mi2Var = this.e;
        if (mi2Var != null) {
            if (mi2Var.getVisibility() != 0) {
                mi2Var.setVisibility(0);
            }
            mi2Var.a(z, z2);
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
        qua quaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            quaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && quaVar != null) {
            try {
                charSequence = dy3.m(charSequence, quaVar.getPaint().getFontMetricsInt(), false, null, 0);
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
        if (i == dv7.n4) {
            this.b.invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            mt3.a(canvas, nwb.R0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(px7 px7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = px7Var.e;
        int i = this.Q;
        if (z2) {
            if (px7Var.c <= 0) {
                if (px7Var.f) {
                    M0 = kh6.M0(2131747706, null);
                } else {
                    M0 = kh6.M0(2131747707, null);
                }
            } else {
                M0 = kh6.M0(2131747711, null);
            }
        } else {
            boolean z3 = px7Var.b;
            int i2 = px7Var.c;
            int i3 = px7Var.a;
            int i4 = 2131747522;
            if (i2 == 3 && i3 != Integer.MAX_VALUE) {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime <= 0) {
                    if (z3) {
                        M0 = kh6.M0(2131747584, null);
                    } else {
                        M0 = kh6.M0(2131747522, null);
                    }
                } else if (currentTime < 3600) {
                    M0 = kh6.a0("WillUnmuteIn", null, 2131742356, kh6.G(currentTime / 60, "Minutes", new Object[0]));
                } else if (currentTime < 86400) {
                    M0 = kh6.a0("WillUnmuteIn", null, 2131742356, kh6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else if (currentTime < 31536000) {
                    M0 = kh6.a0("WillUnmuteIn", null, 2131742356, kh6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                } else {
                    M0 = null;
                }
            } else {
                if (i2 == 0 || i2 == 1) {
                    if (z3) {
                        M0 = kh6.M0(2131747584, null);
                    }
                } else {
                    i4 = 2131747567;
                }
                M0 = kh6.M0(i4, null);
            }
            if (M0 == null) {
                M0 = kh6.M0(2131747560, null);
            }
            if (px7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (gi3.B(px7Var.d)) {
            TLRPC.EncryptedChat a1 = xi7.s1(i).a1(Integer.valueOf((int) (px7Var.d & 4294967295L)));
            if (a1 != null && (X1 = xi7.s1(i).X1(Long.valueOf(a1.user_id))) != null) {
                d(X1, charSequence, M0, false);
            }
        } else if (gi3.D(px7Var.d)) {
            Object X12 = xi7.s1(i).X1(Long.valueOf(px7Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
            }
        } else {
            Object M02 = xi7.s1(i).M0(Long.valueOf(-px7Var.d));
            if (M02 != null) {
                d(M02, charSequence, M0, z);
            }
        }
    }

    public final void g(int i, sgc sgcVar, boolean z) {
        CharSequence M0;
        CharSequence M02;
        long j = sgcVar.y;
        if (j > 0) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
            String p = bkc.p(X1);
            if (X1 != null) {
                if (!TextUtils.isEmpty(p)) {
                    M02 = k10.i("@", p);
                } else if (X1.bot) {
                    M02 = kh6.M0(2131753142, null);
                } else if (X1.contact) {
                    M02 = kh6.M0(2131750750, null);
                } else {
                    M02 = kh6.M0(2131750677, null);
                }
                d(X1, null, M02, z);
                return;
            }
            return;
        }
        TLRPC.Chat M03 = xi7.s1(i).M0(Long.valueOf(-j));
        if (M03 != null) {
            if (M03.participants_count != 0) {
                boolean V = we2.V(M03);
                int i2 = M03.participants_count;
                if (V) {
                    M0 = kh6.H(',', "Subscribers", i2);
                } else {
                    M0 = kh6.H(',', "Members", i2);
                }
            } else if (!we2.t0(M03)) {
                if (we2.T(M03) && !M03.megagroup) {
                    M0 = kh6.M0(2131752292, null);
                } else {
                    M0 = kh6.M0(2131748376, null);
                }
            } else if (we2.T(M03) && !M03.megagroup) {
                M0 = kh6.M0(2131752281, null);
            } else {
                M0 = kh6.M0(2131748373, null);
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
            i += bm.M(6.0f);
        }
        if (kh6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (kh6.a0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kjc.i(int):void");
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
        dv7.e().b(this, dv7.n4);
        this.x.a();
        this.w.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.e().n(this, dv7.n4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override
    public void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.T) {
            if (kh6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(68.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (kh6.a0) {
                i = bm.M(68.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, nwb.j0);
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
            mi2 mi2Var = this.e;
            if (mi2Var != null && mi2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(mi2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        }
        StringBuilder sb = new StringBuilder();
        qua quaVar = this.b;
        if (quaVar != null) {
            CharSequence text = quaVar.getText();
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
        qua quaVar2 = this.c;
        if (quaVar2 != null) {
            CharSequence text3 = quaVar2.getText();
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(f) + (this.T ? 1 : 0), 1073741824));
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
        qua quaVar = this.b;
        quaVar.setTextSize(15);
        boolean z = kh6.a0;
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
        quaVar.setLayoutParams(k1f.d(-1, 20.0f, i6, f, 10.0f, f2, 0.0f));
        qua quaVar2 = this.c;
        quaVar2.setTextSize(13);
        boolean z2 = kh6.a0;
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
        quaVar2.setLayoutParams(k1f.d(-1, 20.0f, i7, f3, 32.0f, f7, 0.0f));
        int M = bm.M(22.0f);
        uc0 uc0Var = this.a;
        uc0Var.setRoundRadius(M);
        boolean z3 = kh6.a0;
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
        uc0Var.setLayoutParams(k1f.d(44, 44.0f, i8, f4, 6.0f, f5, 0.0f));
        mi2 mi2Var = this.e;
        if (mi2Var != null) {
            boolean z4 = kh6.a0;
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
            mi2Var.setLayoutParams(k1f.d(24, 24.0f, i9, f6, 32.0f, f8, 0.0f));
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
            w7f.a(this.y);
            this.y.setImageResource(2131231275);
            ImageView imageView3 = this.y;
            int i = nwb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            iwb iwbVar = this.E;
            lxb.s(imageView3, i, iwbVar, mode);
            ImageView imageView4 = this.y;
            int i2 = nwb.i6;
            int i3 = 5;
            lxb.R(imageView4, nwb.f0(nwb.w0(i2, iwbVar), 5, -1), null, lxb.M(i2), iwbVar);
            ImageView imageView5 = this.y;
            boolean z = kh6.a0;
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
            addView(imageView5, k1f.d(30, 30.0f, i4, f, 0.0f, f2, 0.0f));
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
            iwb iwbVar = this.E;
            if (!this.b0) {
                this.R = nwb.w0(nwb.y6, iwbVar);
                this.S = nwb.w0(nwb.Xl, iwbVar);
            }
            qua quaVar = this.c;
            if (quaVar != null) {
                int textColor = quaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    quaVar.setTextColor(this.S);
                } else if (textColor == i) {
                    quaVar.setTextColor(this.R);
                }
            }
            uc0 uc0Var = this.a;
            if (uc0Var != null) {
                uc0Var.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public kjc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
