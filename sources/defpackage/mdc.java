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
public class mdc extends FrameLayout implements ap7, hqb {
    public final kqb E;
    public final rb0 F;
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
    public final g82 U;
    public long V;
    public boolean W;
    public final mb0 a;
    public boolean a0;
    public final qoa b;
    public boolean b0;
    public final qoa c;
    public final ImageView d;
    public final xg2 e;
    public final CheckBoxSquare f;
    public final ImageView h;
    public final TextView n;
    public final TextView r;
    public Drawable s;
    public final tl w;
    public final tl x;
    public ImageView y;

    public mdc(int i, int i2, kqb kqbVar, Context context, boolean z, boolean z2) {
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
        this.Q = pdc.t0;
        this.U = new g82(this);
        this.E = kqbVar;
        if (z2) {
            TextView textView = new TextView(context);
            this.r = textView;
            textView.setGravity(17);
            me4.w(textView, pqb.Ji, kqbVar, 1, 14.0f);
            textView.setBackground(gqb.f(pqb.Fi, 14.0f));
            textView.setText(sc6.M0(2131754479, null));
            textView.setPadding(gl.M(17.0f), 0, gl.M(17.0f), 0);
            boolean z3 = sc6.a0;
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
            addView(textView, que.d(-2, 28.0f, i20, f13, 15.0f, f14, 0.0f));
            i3 = (int) Math.ceil((textView.getPaint().measureText(textView.getText().toString()) + gl.M(48.0f)) / gl.p);
        } else {
            i3 = 0;
        }
        this.R = pqb.v0(pqb.y6, kqbVar);
        this.S = pqb.v0(pqb.Zl, kqbVar);
        this.F = new rb0((kqb) null);
        mb0 mb0Var = new mb0((byte) 10, context, this);
        this.a = mb0Var;
        mb0Var.setRoundRadius(gl.M(24.0f));
        boolean z4 = sc6.a0;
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
        addView(mb0Var, que.d(46, 46.0f, i21, f, 6.0f, f2, 0.0f));
        setClipChildren(false);
        qoa qoaVar = new qoa(context);
        this.b = qoaVar;
        nrb.W(qoaVar, pqb.G6, kqbVar);
        qoaVar.setTypeface(gl.o());
        qoaVar.setTextSize(16);
        if (sc6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        qoaVar.setGravity(i5 | 48);
        boolean z5 = sc6.a0;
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
        addView(qoaVar, que.d(-1, 20.0f, i22, f15, 10.0f, i8, 0.0f));
        this.w = new tl(gl.M(20.0f), qoaVar);
        this.x = new tl(gl.M(20.0f), qoaVar);
        qoa qoaVar2 = new qoa(context);
        this.c = qoaVar2;
        qoaVar2.setTextSize(15);
        if (sc6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        qoaVar2.setGravity(i9 | 48);
        boolean z6 = sc6.a0;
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
        addView(qoaVar2, que.d(-1, 20.0f, i23, f16, 32.0f, i12, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i24 = pqb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.s(imageView, i24, kqbVar, mode);
        imageView.setVisibility(8);
        boolean z7 = sc6.a0;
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
        addView(imageView, que.d(-2, -2.0f, i25, f3, 0.0f, f4, 0.0f));
        if (i2 == 2) {
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, context, false);
            this.f = checkBoxSquare;
            boolean z8 = sc6.a0;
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
            addView(checkBoxSquare, que.d(18, 18.0f, i26, f11, 0.0f, f12, 0.0f));
        } else if (i2 == 1) {
            xg2 xg2Var = new xg2(21, kqbVar, context);
            this.e = xg2Var;
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            xg2Var.b(-1, pqb.d6, pqb.k7);
            boolean z9 = sc6.a0;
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
            addView(xg2Var, que.d(24, 24.0f, i27, f7, 36.0f, f8, 0.0f));
        } else if (i2 == 3) {
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(2131230862);
            nrb.s(imageView2, pqb.Fi, kqbVar, mode);
            imageView2.setVisibility(8);
            boolean z10 = sc6.a0;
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
            addView(imageView2, que.d(24, 24.0f, i28, f5, 0.0f, f6, 0.0f));
        }
        if (z) {
            TextView textView2 = new TextView(context);
            this.n = textView2;
            g1f.b(textView2, 0.05f, 1.2f);
            textView2.setTextSize(1, 14.0f);
            nrb.X(textView2, pqb.li, kqbVar);
            textView2.setImportantForAccessibility(2);
            boolean z11 = sc6.a0;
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
            addView(textView2, que.d(-2, -2.0f, i29, f9, 10.0f, f10, 0.0f));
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
            i = pqb.ui;
        } else if (z) {
            i = pqb.ti;
        } else if (z3 && TextUtils.isEmpty(str)) {
            i = pqb.Fi;
        } else {
            i = pqb.ce;
        }
        kqb kqbVar = this.E;
        int v0 = pqb.v0(i, kqbVar);
        nrb.X(textView, i, kqbVar);
        if (!z && !z2) {
            if (z3 && TextUtils.isEmpty(str)) {
                textView.setText(sc6.M0(2131754375, null));
                textView.setPadding(gl.M(6.0f), gl.M(0.66f), gl.M(6.0f), gl.M(1.0f));
                textView.setTranslationX(gl.M(6.0f));
                hf0 Y = pqb.Y(pqb.p1(0.12f, v0), gl.M(32.0f), gl.M(32.0f));
                jrb K = nrb.K(0.12f, i);
                textView.setBackground(Y);
                nrb.j(textView, Y, null, K, kqbVar);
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
            ShapeDrawable b0 = pqb.b0(gl.M(32.0f), pqb.p1(0.12f, v0));
            jrb K2 = nrb.K(0.12f, i);
            textView.setBackground(b0);
            nrb.j(textView, b0, K2, null, kqbVar);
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
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.Zl));
        hashSet.add(Integer.valueOf(pqb.d6));
        hashSet.add(Integer.valueOf(pqb.k7));
        hashSet.add(Integer.valueOf(pqb.ui));
        hashSet.add(Integer.valueOf(pqb.ti));
        hashSet.add(Integer.valueOf(pqb.ce));
    }

    public final void b(int i, int i2) {
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        float f5;
        int i4;
        mb0 mb0Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mb0Var.getLayoutParams();
        float f6 = 0.0f;
        if (sc6.a0) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        layoutParams.leftMargin = gl.M(f);
        if (sc6.a0) {
            f2 = i + 7;
        } else {
            f2 = 0.0f;
        }
        layoutParams.rightMargin = gl.M(f2);
        mb0Var.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        boolean z = sc6.a0;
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
        if (sc6.a0) {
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
        if (sc6.a0) {
            f4 = 28.0f;
        } else {
            f4 = i + 64 + i2;
        }
        layoutParams3.leftMargin = gl.M(f4);
        if (sc6.a0) {
            f7 = i + 64 + i2;
        }
        layoutParams3.rightMargin = gl.M(f7);
        xg2 xg2Var = this.e;
        if (xg2Var != null) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) xg2Var.getLayoutParams();
            if (sc6.a0) {
                f5 = 0.0f;
            } else {
                f5 = i + 32 + i2;
            }
            layoutParams4.leftMargin = gl.M(f5);
            if (sc6.a0) {
                f6 = i + 32 + i2;
            }
            layoutParams4.rightMargin = gl.M(f6);
        }
    }

    public final void c(boolean z, boolean z2) {
        int i = 0;
        xg2 xg2Var = this.e;
        if (xg2Var != null) {
            if (xg2Var.getVisibility() != 0) {
                xg2Var.setVisibility(0);
            }
            xg2Var.a(z, z2);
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
        qoa qoaVar = this.b;
        if (obj == null && charSequence == null && charSequence2 == null) {
            this.J = null;
            this.I = null;
            this.G = false;
            this.H = null;
            qoaVar.l("", false);
            this.c.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.J = charSequence2;
        if (charSequence != null && qoaVar != null) {
            try {
                charSequence = yv3.m(charSequence, qoaVar.getPaint().getFontMetricsInt(), false, null, 0);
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
        if (i == ep7.l4) {
            this.b.invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.W && view == this.a) {
            lr3.a(canvas, pqb.R0, (view.getWidth() / 2.0f) + view.getX(), (view.getHeight() / 2.0f) + view.getY(), view.getHeight());
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(TLRPC.User user, boolean z) {
        d(user, null, null, z);
    }

    public final void f(qr7 qr7Var, CharSequence charSequence, boolean z) {
        String M0;
        Object X1;
        boolean z2 = qr7Var.e;
        int i = this.Q;
        if (z2) {
            if (qr7Var.c <= 0) {
                if (qr7Var.f) {
                    M0 = sc6.M0(2131747759, null);
                } else {
                    M0 = sc6.M0(2131747760, null);
                }
            } else {
                M0 = sc6.M0(2131747764, null);
            }
        } else {
            boolean z3 = qr7Var.b;
            int i2 = qr7Var.c;
            int i3 = qr7Var.a;
            int i4 = 2131747575;
            if (i2 == 3 && i3 != Integer.MAX_VALUE) {
                int currentTime = i3 - ConnectionsManager.getInstance(i).getCurrentTime();
                if (currentTime <= 0) {
                    if (z3) {
                        M0 = sc6.M0(2131747637, null);
                    } else {
                        M0 = sc6.M0(2131747575, null);
                    }
                } else if (currentTime < 3600) {
                    M0 = sc6.a0("WillUnmuteIn", null, 2131742488, sc6.G(currentTime / 60, "Minutes", new Object[0]));
                } else if (currentTime < 86400) {
                    M0 = sc6.a0("WillUnmuteIn", null, 2131742488, sc6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else if (currentTime < 31536000) {
                    M0 = sc6.a0("WillUnmuteIn", null, 2131742488, sc6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                } else {
                    M0 = null;
                }
            } else {
                if (i2 == 0 || i2 == 1) {
                    if (z3) {
                        M0 = sc6.M0(2131747637, null);
                    }
                } else {
                    i4 = 2131747620;
                }
                M0 = sc6.M0(i4, null);
            }
            if (M0 == null) {
                M0 = sc6.M0(2131747613, null);
            }
            if (qr7Var.f) {
                M0 = M0.concat(", Auto");
            }
        }
        if (fg3.B(qr7Var.d)) {
            TLRPC.EncryptedChat a1 = ce7.s1(i).a1(Integer.valueOf((int) (qr7Var.d & 4294967295L)));
            if (a1 != null && (X1 = ce7.s1(i).X1(Long.valueOf(a1.user_id))) != null) {
                d(X1, charSequence, M0, false);
            }
        } else if (fg3.D(qr7Var.d)) {
            Object X12 = ce7.s1(i).X1(Long.valueOf(qr7Var.d));
            if (X12 != null) {
                d(X12, charSequence, M0, z);
            }
        } else {
            Object M02 = ce7.s1(i).M0(Long.valueOf(-qr7Var.d));
            if (M02 != null) {
                d(M02, charSequence, M0, z);
            }
        }
    }

    public final void g(int i, tac tacVar, boolean z) {
        CharSequence M0;
        CharSequence M02;
        long j = tacVar.y;
        if (j > 0) {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
            String p = cec.p(X1);
            if (X1 != null) {
                if (!TextUtils.isEmpty(p)) {
                    M02 = b00.i("@", p);
                } else if (X1.bot) {
                    M02 = sc6.M0(2131753141, null);
                } else if (X1.contact) {
                    M02 = sc6.M0(2131750749, null);
                } else {
                    M02 = sc6.M0(2131750676, null);
                }
                d(X1, null, M02, z);
                return;
            }
            return;
        }
        TLRPC.Chat M03 = ce7.s1(i).M0(Long.valueOf(-j));
        if (M03 != null) {
            if (M03.participants_count != 0) {
                boolean V = fd2.V(M03);
                int i2 = M03.participants_count;
                if (V) {
                    M0 = sc6.H(',', "Subscribers", i2);
                } else {
                    M0 = sc6.H(',', "Members", i2);
                }
            } else if (!fd2.t0(M03)) {
                if (fd2.T(M03) && !M03.megagroup) {
                    M0 = sc6.M0(2131752291, null);
                } else {
                    M0 = sc6.M0(2131748387, null);
                }
            } else if (fd2.T(M03) && !M03.megagroup) {
                M0 = sc6.M0(2131752280, null);
            } else {
                M0 = sc6.M0(2131748384, null);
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
        if (sc6.a0) {
            i3 = i;
            i2 = 0;
        } else {
            i2 = i;
            i3 = 0;
        }
        this.b.setPadding(i3, 0, i2, 0);
        if (z) {
            if (sc6.a0) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mdc.i(int):void");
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
        ep7.e().b(this, ep7.l4);
        this.x.a();
        this.w.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.l4);
        this.x.b();
        this.w.b();
        this.U.g();
    }

    @Override
    public void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.T) {
            if (sc6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(68.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (sc6.a0) {
                i = gl.M(68.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, pqb.j0);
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
            xg2 xg2Var = this.e;
            if (xg2Var != null && xg2Var.getVisibility() == 0) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(xg2Var.a.q);
                accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            }
        }
        StringBuilder sb = new StringBuilder();
        qoa qoaVar = this.b;
        if (qoaVar != null) {
            CharSequence text = qoaVar.getText();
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
        qoa qoaVar2 = this.c;
        if (qoaVar2 != null) {
            CharSequence text3 = qoaVar2.getText();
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
        qoa qoaVar = this.b;
        qoaVar.setTextSize(15);
        boolean z = sc6.a0;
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
        qoaVar.setLayoutParams(que.d(-1, 20.0f, i6, f, 10.0f, f2, 0.0f));
        qoa qoaVar2 = this.c;
        qoaVar2.setTextSize(13);
        boolean z2 = sc6.a0;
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
        qoaVar2.setLayoutParams(que.d(-1, 20.0f, i7, f3, 32.0f, f7, 0.0f));
        int M = gl.M(22.0f);
        mb0 mb0Var = this.a;
        mb0Var.setRoundRadius(M);
        boolean z3 = sc6.a0;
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
        mb0Var.setLayoutParams(que.d(44, 44.0f, i8, f4, 6.0f, f5, 0.0f));
        xg2 xg2Var = this.e;
        if (xg2Var != null) {
            boolean z4 = sc6.a0;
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
            xg2Var.setLayoutParams(que.d(24, 24.0f, i9, f6, 32.0f, f8, 0.0f));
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
            g1f.a(this.y);
            this.y.setImageResource(2131231275);
            ImageView imageView3 = this.y;
            int i = pqb.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            kqb kqbVar = this.E;
            nrb.s(imageView3, i, kqbVar, mode);
            ImageView imageView4 = this.y;
            int i2 = pqb.i6;
            int i3 = 5;
            nrb.R(imageView4, pqb.f0(pqb.v0(i2, kqbVar), 5, -1), null, nrb.M(i2), kqbVar);
            ImageView imageView5 = this.y;
            boolean z = sc6.a0;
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
            addView(imageView5, que.d(30, 30.0f, i4, f, 0.0f, f2, 0.0f));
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
            kqb kqbVar = this.E;
            if (!this.b0) {
                this.R = pqb.v0(pqb.y6, kqbVar);
                this.S = pqb.v0(pqb.Zl, kqbVar);
            }
            qoa qoaVar = this.c;
            if (qoaVar != null) {
                int textColor = qoaVar.getTextColor();
                if (textColor == i2 && i2 != i) {
                    qoaVar.setTextColor(this.S);
                } else if (textColor == i) {
                    qoaVar.setTextColor(this.R);
                }
            }
            mb0 mb0Var = this.a;
            if (mb0Var != null) {
                mb0Var.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public mdc(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
