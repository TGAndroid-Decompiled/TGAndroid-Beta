package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public class fn5 extends FrameLayout implements c6c {
    public final ld0 H;
    public bg2 I;
    public TLRPC.GroupCallParticipant J;
    public TLRPC.User K;
    public TLRPC.Chat L;
    public final Paint M;
    public boolean N;
    public boolean O;
    public int P;
    public k5 Q;
    public boolean R;
    public boolean S;
    public byte T;
    public long U;
    public final an5 V;
    public final an5 W;
    public final en5 a;
    public int a0;
    public final xf0 b;
    public final an5 b0;
    public final t3b c;
    public final an5 c0;
    public final t3b[] d;
    public boolean d0;
    public final t3b e;
    public boolean e0;
    public final ei9 f;
    public boolean f0;
    public final Drawable g0;
    public final bi9 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final bi9 n;
    public final pm r;
    public final pm s;
    public or5 w;
    public Drawable x;
    public final bn5 y;

    public fn5(Context context) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        int i3;
        int i4;
        float f5;
        float f6;
        int i5;
        int i6;
        int i7;
        int i8;
        float f7;
        float f8;
        int i9;
        float f9;
        float f10;
        this.d = new t3b[5];
        this.V = new Runnable(this) {
            public final fn5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                fn5 fn5Var = this.b;
                switch (b) {
                    case 0:
                        fn5Var.n.O(0, null);
                        bi9 bi9Var = fn5Var.h;
                        bi9Var.O(0, null);
                        fn5Var.f.setAnimation(bi9Var);
                        return;
                    case 1:
                        ei9 ei9Var = fn5Var.f;
                        bi9 bi9Var2 = fn5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i11 = 120;
                        if (nextInt >= 32) {
                            int i12 = 240;
                            if (nextInt >= 64) {
                                i11 = 420;
                                if (nextInt >= 97) {
                                    i12 = 540;
                                    if (nextInt != 98) {
                                        i11 = 720;
                                    }
                                }
                                i10 = i12;
                            }
                            i10 = i11;
                            i11 = i12;
                        }
                        bi9Var2.L(i11);
                        bi9Var2.O(i11 - 1, fn5Var.V);
                        ei9Var.setAnimation(bi9Var2);
                        bi9Var2.I(i10);
                        ei9Var.d();
                        return;
                    case 2:
                        fn5Var.a(true, true);
                        return;
                    case 3:
                        fn5Var.e0 = false;
                        fn5Var.a(true, true);
                        fn5Var.a.c(0.0d);
                        fn5Var.d0 = false;
                        return;
                    default:
                        fn5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final fn5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                fn5 fn5Var = this.b;
                switch (b) {
                    case 0:
                        fn5Var.n.O(0, null);
                        bi9 bi9Var = fn5Var.h;
                        bi9Var.O(0, null);
                        fn5Var.f.setAnimation(bi9Var);
                        return;
                    case 1:
                        ei9 ei9Var = fn5Var.f;
                        bi9 bi9Var2 = fn5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i11 = 120;
                        if (nextInt >= 32) {
                            int i12 = 240;
                            if (nextInt >= 64) {
                                i11 = 420;
                                if (nextInt >= 97) {
                                    i12 = 540;
                                    if (nextInt != 98) {
                                        i11 = 720;
                                    }
                                }
                                i10 = i12;
                            }
                            i10 = i11;
                            i11 = i12;
                        }
                        bi9Var2.L(i11);
                        bi9Var2.O(i11 - 1, fn5Var.V);
                        ei9Var.setAnimation(bi9Var2);
                        bi9Var2.I(i10);
                        ei9Var.d();
                        return;
                    case 2:
                        fn5Var.a(true, true);
                        return;
                    case 3:
                        fn5Var.e0 = false;
                        fn5Var.a(true, true);
                        fn5Var.a.c(0.0d);
                        fn5Var.d0 = false;
                        return;
                    default:
                        fn5Var.a(true, true);
                        return;
                }
            }
        };
        this.a0 = j6c.ah;
        this.b0 = new Runnable(this) {
            public final fn5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                fn5 fn5Var = this.b;
                switch (b) {
                    case 0:
                        fn5Var.n.O(0, null);
                        bi9 bi9Var = fn5Var.h;
                        bi9Var.O(0, null);
                        fn5Var.f.setAnimation(bi9Var);
                        return;
                    case 1:
                        ei9 ei9Var = fn5Var.f;
                        bi9 bi9Var2 = fn5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i11 = 120;
                        if (nextInt >= 32) {
                            int i12 = 240;
                            if (nextInt >= 64) {
                                i11 = 420;
                                if (nextInt >= 97) {
                                    i12 = 540;
                                    if (nextInt != 98) {
                                        i11 = 720;
                                    }
                                }
                                i10 = i12;
                            }
                            i10 = i11;
                            i11 = i12;
                        }
                        bi9Var2.L(i11);
                        bi9Var2.O(i11 - 1, fn5Var.V);
                        ei9Var.setAnimation(bi9Var2);
                        bi9Var2.I(i10);
                        ei9Var.d();
                        return;
                    case 2:
                        fn5Var.a(true, true);
                        return;
                    case 3:
                        fn5Var.e0 = false;
                        fn5Var.a(true, true);
                        fn5Var.a.c(0.0d);
                        fn5Var.d0 = false;
                        return;
                    default:
                        fn5Var.a(true, true);
                        return;
                }
            }
        };
        this.c0 = new Runnable(this) {
            public final fn5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                fn5 fn5Var = this.b;
                switch (b) {
                    case 0:
                        fn5Var.n.O(0, null);
                        bi9 bi9Var = fn5Var.h;
                        bi9Var.O(0, null);
                        fn5Var.f.setAnimation(bi9Var);
                        return;
                    case 1:
                        ei9 ei9Var = fn5Var.f;
                        bi9 bi9Var2 = fn5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i11 = 120;
                        if (nextInt >= 32) {
                            int i12 = 240;
                            if (nextInt >= 64) {
                                i11 = 420;
                                if (nextInt >= 97) {
                                    i12 = 540;
                                    if (nextInt != 98) {
                                        i11 = 720;
                                    }
                                }
                                i10 = i12;
                            }
                            i10 = i11;
                            i11 = i12;
                        }
                        bi9Var2.L(i11);
                        bi9Var2.O(i11 - 1, fn5Var.V);
                        ei9Var.setAnimation(bi9Var2);
                        bi9Var2.I(i10);
                        ei9Var.d();
                        return;
                    case 2:
                        fn5Var.a(true, true);
                        return;
                    case 3:
                        fn5Var.e0 = false;
                        fn5Var.a(true, true);
                        fn5Var.a.c(0.0d);
                        fn5Var.d0 = false;
                        return;
                    default:
                        fn5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final fn5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                fn5 fn5Var = this.b;
                switch (b) {
                    case 0:
                        fn5Var.n.O(0, null);
                        bi9 bi9Var = fn5Var.h;
                        bi9Var.O(0, null);
                        fn5Var.f.setAnimation(bi9Var);
                        return;
                    case 1:
                        ei9 ei9Var = fn5Var.f;
                        bi9 bi9Var2 = fn5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i11 = 120;
                        if (nextInt >= 32) {
                            int i12 = 240;
                            if (nextInt >= 64) {
                                i11 = 420;
                                if (nextInt >= 97) {
                                    i12 = 540;
                                    if (nextInt != 98) {
                                        i11 = 720;
                                    }
                                }
                                i10 = i12;
                            }
                            i10 = i11;
                            i11 = i12;
                        }
                        bi9Var2.L(i11);
                        bi9Var2.O(i11 - 1, fn5Var.V);
                        ei9Var.setAnimation(bi9Var2);
                        bi9Var2.I(i10);
                        ei9Var.d();
                        return;
                    case 2:
                        fn5Var.a(true, true);
                        return;
                    case 3:
                        fn5Var.e0 = false;
                        fn5Var.a(true, true);
                        fn5Var.a.c(0.0d);
                        fn5Var.d0 = false;
                        return;
                    default:
                        fn5Var.a(true, true);
                        return;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(j6c.v0(null, j6c.Pg, false));
        this.H = new ld0((f6c) null);
        setClipChildren(false);
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        xf0Var.setRoundRadius(cm.M(24.0f));
        boolean z = on6.a0;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        int i10 = i | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 11.0f;
        }
        if (z) {
            f2 = 11.0f;
        } else {
            f2 = 0.0f;
        }
        addView(xf0Var, zdf.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        bn5 bn5Var = new bn5(this, context);
        this.y = bn5Var;
        bn5Var.setSize(cm.M(26.0f));
        bn5Var.setProgressColor(-1);
        bn5Var.setNoProgress(false);
        boolean z2 = on6.a0;
        if (z2) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i11 = i2 | 48;
        if (z2) {
            f3 = 0.0f;
        } else {
            f3 = 11.0f;
        }
        if (z2) {
            f4 = 11.0f;
        } else {
            f4 = 0.0f;
        }
        addView(bn5Var, zdf.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        cm.W3(bn5Var, false, 1.0f, true, false);
        t3b t3bVar = new t3b(context);
        this.c = t3bVar;
        m7c.W(t3bVar, j6c.Wg, null);
        t3bVar.setTypeface(cm.o());
        t3bVar.setTextSize(16);
        t3bVar.setDrawablePadding(cm.M(6.0f));
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        t3bVar.setGravity(i3 | 48);
        boolean z3 = on6.a0;
        if (z3) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i12 = i4 | 48;
        if (z3) {
            f5 = 54.0f;
        } else {
            f5 = 67.0f;
        }
        if (z3) {
            f6 = 67.0f;
        } else {
            f6 = 54.0f;
        }
        addView(t3bVar, zdf.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new pm(cm.M(20.0f), 9, t3bVar, false);
        this.s = new pm(cm.M(20.0f), 9, t3bVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232841);
        this.g0 = drawable;
        m7c.x(this, drawable, j6c.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            t3b[] t3bVarArr = this.d;
            if (i13 >= t3bVarArr.length) {
                break;
            }
            t3bVarArr[i13] = new cn5(this, context, i13);
            this.d[i13].setTextSize(15);
            t3b t3bVar2 = this.d[i13];
            if (on6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            t3bVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                m7c.W(this.d[i13], j6c.ah, null);
                t3b t3bVar3 = this.d[i13];
                boolean z4 = on6.a0;
                if (z4) {
                    i9 = 5;
                } else {
                    i9 = 3;
                }
                int i14 = i9 | 48;
                if (z4) {
                    f9 = 54.0f;
                } else {
                    f9 = 67.0f;
                }
                if (z4) {
                    f10 = 67.0f;
                } else {
                    f10 = 54.0f;
                }
                addView(t3bVar3, zdf.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    m7c.W(this.d[i13], j6c.Yg, null);
                    this.d[i13].k(on6.M0(2131748559, null));
                } else if (i13 == 1) {
                    m7c.W(this.d[i13], j6c.Zg, null);
                    this.d[i13].k(on6.M0(2131744869, null));
                    this.d[i13].setDrawablePadding(cm.M(2.0f));
                } else if (i13 == 2) {
                    m7c.W(this.d[i13], j6c.bh, null);
                    this.d[i13].k(on6.M0(2131742875, null));
                } else if (i13 == 3) {
                    m7c.W(this.d[i13], j6c.Yg, null);
                    this.d[i13].k(on6.M0(2131742369, null));
                }
                t3b t3bVar4 = this.d[i13];
                boolean z5 = on6.a0;
                if (z5) {
                    i8 = 5;
                } else {
                    i8 = 3;
                }
                int i15 = i8 | 48;
                if (z5) {
                    f7 = 54.0f;
                } else {
                    f7 = 67.0f;
                }
                if (z5) {
                    f8 = 67.0f;
                } else {
                    f8 = 54.0f;
                }
                addView(t3bVar4, zdf.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        t3b t3bVar5 = new t3b(context);
        this.e = t3bVar5;
        t3bVar5.setMaxLines(3);
        t3bVar5.setTextSize(15);
        m7c.W(t3bVar5, j6c.ah, null);
        t3bVar5.setVisibility(8);
        if (on6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(t3bVar5, zdf.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        bi9 bi9Var = new bi9(2131624349, cm.M(34.0f), cm.M(32.0f), true, null);
        this.h = bi9Var;
        this.n = new bi9(2131624059, cm.M(34.0f), cm.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(bi9Var);
        w2a c0 = j6c.c0(j6c.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(c0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(c0);
        imageView.setImportantForAccessibility(2);
        if (on6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, zdf.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new ck5(this, (byte) 6));
        this.a = new en5(cm.M(26.0f), cm.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        t3b[] t3bVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            t3bVarArr = this.d;
            if (i4 >= t3bVarArr.length) {
                break;
            }
            t3b t3bVar = t3bVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            t3bVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < t3bVarArr.length) {
                t3b t3bVar2 = t3bVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = cm.M(-2.0f);
                }
                t3bVar2.setTranslationY(M2);
                t3b t3bVar3 = t3bVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                t3bVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < t3bVarArr.length) {
            t3b t3bVar4 = t3bVarArr[i3];
            if (i3 == i) {
                M = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                M = cm.M(f);
            }
            t3bVar4.setTranslationY(M);
            t3b t3bVar5 = t3bVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            t3bVar5.setAlpha(f2);
            i3++;
        }
    }

    public final boolean c() {
        long j = this.U;
        if (j > 0) {
            TLRPC.User user = this.K;
            if (user == null || user.id != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat chat = this.L;
        if (chat == null || chat.id != (-j)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float M;
        int i;
        if (this.R) {
            Paint paint = this.M;
            int alpha = paint.getAlpha();
            float f = this.i0;
            if (f != 0.0f) {
                paint.setAlpha((int) ((1.0f - f) * alpha));
            } else {
                paint.setAlpha((int) ((1.0f - this.d[4].getFullAlpha()) * alpha));
            }
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(68.0f);
            } else {
                i = 0;
            }
            float f2 = M;
            canvas2 = canvas;
            canvas2.drawLine(f2, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        xf0 xf0Var = this.b;
        int measuredWidth2 = (xf0Var.getMeasuredWidth() / 2) + xf0Var.getLeft();
        int measuredHeight2 = (xf0Var.getMeasuredHeight() / 2) + xf0Var.getTop();
        en5 en5Var = this.a;
        en5Var.f();
        if (this.i0 == 0.0f) {
            en5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        xf0Var.setScaleX(en5Var.b());
        xf0Var.setScaleY(en5Var.b());
        float b = en5Var.b();
        bn5 bn5Var = this.y;
        bn5Var.setScaleX(b);
        bn5Var.setScaleY(en5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.bg2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, bg2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = j6c.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            ei9 ei9Var = this.f;
            ei9Var.setColorFilter(porterDuffColorFilter);
            j6c.F1(ei9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public xf0 getAvatarImageView() {
        return this.b;
    }

    public en5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        t3b t3bVar = this.e;
        if (TextUtils.isEmpty(t3bVar.getText()) || !this.f0) {
            t3bVar = this.d[4];
        }
        if (t3bVar.getLineCount() > 1) {
            return cm.M(8.0f) + t3bVar.getTop() + t3bVar.getTextHeight();
        }
        return getMeasuredHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public TLRPC.GroupCallParticipant getParticipant() {
        return this.J;
    }

    public long getPeerId() {
        TLRPC.GroupCallParticipant groupCallParticipant = this.J;
        if (groupCallParticipant == null) {
            return 0L;
        }
        return ug7.C1(groupCallParticipant.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        pm pmVar = this.s;
        if (pmVar != null) {
            pmVar.a();
        }
        pm pmVar2 = this.r;
        if (pmVar2 != null) {
            pmVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d0) {
            cm.r(this.c0);
            this.d0 = false;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        pm pmVar = this.s;
        if (pmVar != null) {
            pmVar.b();
        }
        pm pmVar2 = this.r;
        if (pmVar2 != null) {
            pmVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.J;
            if (groupCallParticipant.muted && !groupCallParticipant.can_self_unmute) {
                i = 2131742748;
            } else {
                i = 2131742811;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, on6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        t3b[] t3bVarArr = this.d;
        if (z) {
            t3bVarArr[4].setTranslationY(0.0f);
        } else {
            t3bVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        en5 en5Var = this.a;
        if (i > 0) {
            boolean z = this.d0;
            an5 an5Var = this.c0;
            if (z) {
                cm.r(an5Var);
            }
            if (!this.e0) {
                this.e0 = true;
                a(true, false);
            }
            en5Var.c(d);
            cm.g3(an5Var, 500L);
            this.d0 = true;
            return;
        }
        en5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        xf0 xf0Var = this.b;
        if (xf0Var.getImageReceiver().U0 != z) {
            xf0Var.getImageReceiver().u0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.R = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        int i;
        int i2;
        int M;
        int M2;
        this.i0 = f;
        if (on6.a0) {
            i = cm.M(53.0f);
        } else {
            i = -cm.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        t3b t3bVar = this.e;
        float f2 = 0.0f;
        t3b[] t3bVarArr = this.d;
        if (c && f > 0.0f) {
            if (on6.a0) {
                M2 = -cm.M(53.0f);
            } else {
                M2 = cm.M(53.0f);
            }
            float f3 = 1.0f - f;
            t3bVar.setTranslationX(M2 * f3);
            t3bVar.setVisibility(0);
            t3bVar.setAlpha(f);
            t3bVarArr[4].setAlpha(f3);
            t3b t3bVar2 = t3bVarArr[4];
            boolean z2 = on6.a0;
            int M3 = cm.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            t3bVar2.setTranslationX(M3 * f);
        } else {
            t3bVar.setVisibility(8);
            for (int i3 = 0; i3 < t3bVarArr.length; i3++) {
                if (!TextUtils.isEmpty(t3bVarArr[4].getText()) && t3bVarArr[4].getLineCount() > 1) {
                    t3b t3bVar3 = t3bVarArr[i3];
                    int M4 = cm.M(92.0f);
                    if (on6.a0) {
                        M = cm.M(48.0f);
                    } else {
                        M = cm.M(53.0f);
                    }
                    t3bVar3.h(M4, M);
                    t3bVarArr[i3].setFullAlpha(f);
                    t3bVarArr[i3].setTranslationX(0.0f);
                    t3bVarArr[i3].invalidate();
                } else {
                    t3b t3bVar4 = t3bVarArr[i3];
                    if (on6.a0) {
                        i2 = cm.M(53.0f);
                    } else {
                        i2 = -cm.M(53.0f);
                    }
                    t3bVar4.setTranslationX(i2 * f);
                    t3bVarArr[i3].h(0, 0);
                }
            }
        }
        int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i4 == 0) {
            f2 = 1.0f;
        }
        this.b.setAlpha(f2);
        this.a.e(this, (this.e0 && i4 == 0) ? false : false);
        float f4 = 1.0f - f;
        ei9 ei9Var = this.f;
        ei9Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        ei9Var.setScaleX(f5);
        ei9Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        t3b t3bVar;
        t3b[] t3bVarArr;
        t3b t3bVar2;
        try {
            this.M.setColor(j6c.v0(null, j6c.Pg, false));
            int i = this.j0;
            if (i >= 0 && (t3bVar = this.e) != null && (t3bVarArr = this.d) != null && i < t3bVarArr.length && (t3bVar2 = t3bVarArr[i]) != null) {
                m7c.a0(t3bVar2);
                t3bVar.setTextColor(t3bVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(fn5 fn5Var) {
    }
}
