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
public class io5 extends FrameLayout implements w6c {
    public final le0 H;
    public dh2 I;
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
    public final do5 V;
    public final do5 W;
    public final ho5 a;
    public int a0;
    public final yg0 b;
    public final do5 b0;
    public final q4b c;
    public final do5 c0;
    public final q4b[] d;
    public boolean d0;
    public final q4b e;
    public boolean e0;
    public final yi9 f;
    public boolean f0;
    public final Drawable g0;
    public final vi9 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final vi9 n;
    public final pn r;
    public final pn s;
    public rs5 w;
    public Drawable x;
    public final eo5 y;

    public io5(Context context) {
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
        this.d = new q4b[5];
        this.V = new Runnable(this) {
            public final io5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                io5 io5Var = this.b;
                switch (b) {
                    case 0:
                        io5Var.n.O(0, null);
                        vi9 vi9Var = io5Var.h;
                        vi9Var.O(0, null);
                        io5Var.f.setAnimation(vi9Var);
                        return;
                    case 1:
                        yi9 yi9Var = io5Var.f;
                        vi9 vi9Var2 = io5Var.n;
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
                        vi9Var2.L(i11);
                        vi9Var2.O(i11 - 1, io5Var.V);
                        yi9Var.setAnimation(vi9Var2);
                        vi9Var2.I(i10);
                        yi9Var.d();
                        return;
                    case 2:
                        io5Var.a(true, true);
                        return;
                    case 3:
                        io5Var.e0 = false;
                        io5Var.a(true, true);
                        io5Var.a.c(0.0d);
                        io5Var.d0 = false;
                        return;
                    default:
                        io5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final io5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                io5 io5Var = this.b;
                switch (b) {
                    case 0:
                        io5Var.n.O(0, null);
                        vi9 vi9Var = io5Var.h;
                        vi9Var.O(0, null);
                        io5Var.f.setAnimation(vi9Var);
                        return;
                    case 1:
                        yi9 yi9Var = io5Var.f;
                        vi9 vi9Var2 = io5Var.n;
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
                        vi9Var2.L(i11);
                        vi9Var2.O(i11 - 1, io5Var.V);
                        yi9Var.setAnimation(vi9Var2);
                        vi9Var2.I(i10);
                        yi9Var.d();
                        return;
                    case 2:
                        io5Var.a(true, true);
                        return;
                    case 3:
                        io5Var.e0 = false;
                        io5Var.a(true, true);
                        io5Var.a.c(0.0d);
                        io5Var.d0 = false;
                        return;
                    default:
                        io5Var.a(true, true);
                        return;
                }
            }
        };
        this.a0 = d7c.ah;
        this.b0 = new Runnable(this) {
            public final io5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                io5 io5Var = this.b;
                switch (b) {
                    case 0:
                        io5Var.n.O(0, null);
                        vi9 vi9Var = io5Var.h;
                        vi9Var.O(0, null);
                        io5Var.f.setAnimation(vi9Var);
                        return;
                    case 1:
                        yi9 yi9Var = io5Var.f;
                        vi9 vi9Var2 = io5Var.n;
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
                        vi9Var2.L(i11);
                        vi9Var2.O(i11 - 1, io5Var.V);
                        yi9Var.setAnimation(vi9Var2);
                        vi9Var2.I(i10);
                        yi9Var.d();
                        return;
                    case 2:
                        io5Var.a(true, true);
                        return;
                    case 3:
                        io5Var.e0 = false;
                        io5Var.a(true, true);
                        io5Var.a.c(0.0d);
                        io5Var.d0 = false;
                        return;
                    default:
                        io5Var.a(true, true);
                        return;
                }
            }
        };
        this.c0 = new Runnable(this) {
            public final io5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                io5 io5Var = this.b;
                switch (b) {
                    case 0:
                        io5Var.n.O(0, null);
                        vi9 vi9Var = io5Var.h;
                        vi9Var.O(0, null);
                        io5Var.f.setAnimation(vi9Var);
                        return;
                    case 1:
                        yi9 yi9Var = io5Var.f;
                        vi9 vi9Var2 = io5Var.n;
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
                        vi9Var2.L(i11);
                        vi9Var2.O(i11 - 1, io5Var.V);
                        yi9Var.setAnimation(vi9Var2);
                        vi9Var2.I(i10);
                        yi9Var.d();
                        return;
                    case 2:
                        io5Var.a(true, true);
                        return;
                    case 3:
                        io5Var.e0 = false;
                        io5Var.a(true, true);
                        io5Var.a.c(0.0d);
                        io5Var.d0 = false;
                        return;
                    default:
                        io5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final io5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                io5 io5Var = this.b;
                switch (b) {
                    case 0:
                        io5Var.n.O(0, null);
                        vi9 vi9Var = io5Var.h;
                        vi9Var.O(0, null);
                        io5Var.f.setAnimation(vi9Var);
                        return;
                    case 1:
                        yi9 yi9Var = io5Var.f;
                        vi9 vi9Var2 = io5Var.n;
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
                        vi9Var2.L(i11);
                        vi9Var2.O(i11 - 1, io5Var.V);
                        yi9Var.setAnimation(vi9Var2);
                        vi9Var2.I(i10);
                        yi9Var.d();
                        return;
                    case 2:
                        io5Var.a(true, true);
                        return;
                    case 3:
                        io5Var.e0 = false;
                        io5Var.a(true, true);
                        io5Var.a.c(0.0d);
                        io5Var.d0 = false;
                        return;
                    default:
                        io5Var.a(true, true);
                        return;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(d7c.v0(null, d7c.Pg, false));
        this.H = new le0((z6c) null);
        setClipChildren(false);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(24.0f));
        boolean z = uo6.a0;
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
        addView(yg0Var, eff.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        eo5 eo5Var = new eo5(this, context);
        this.y = eo5Var;
        eo5Var.setSize(cn.M(26.0f));
        eo5Var.setProgressColor(-1);
        eo5Var.setNoProgress(false);
        boolean z2 = uo6.a0;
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
        addView(eo5Var, eff.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        cn.X3(eo5Var, false, 1.0f, true, false);
        q4b q4bVar = new q4b(context);
        this.c = q4bVar;
        f8c.W(q4bVar, d7c.Wg, null);
        q4bVar.setTypeface(cn.o());
        q4bVar.setTextSize(16);
        q4bVar.setDrawablePadding(cn.M(6.0f));
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        q4bVar.setGravity(i3 | 48);
        boolean z3 = uo6.a0;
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
        addView(q4bVar, eff.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new pn(cn.M(20.0f), 9, q4bVar, false);
        this.s = new pn(cn.M(20.0f), 9, q4bVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232842);
        this.g0 = drawable;
        f8c.x(this, drawable, d7c.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            q4b[] q4bVarArr = this.d;
            if (i13 >= q4bVarArr.length) {
                break;
            }
            q4bVarArr[i13] = new fo5(this, context, i13);
            this.d[i13].setTextSize(15);
            q4b q4bVar2 = this.d[i13];
            if (uo6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            q4bVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                f8c.W(this.d[i13], d7c.ah, null);
                q4b q4bVar3 = this.d[i13];
                boolean z4 = uo6.a0;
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
                addView(q4bVar3, eff.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    f8c.W(this.d[i13], d7c.Yg, null);
                    this.d[i13].k(uo6.M0(2131748516, null));
                } else if (i13 == 1) {
                    f8c.W(this.d[i13], d7c.Zg, null);
                    this.d[i13].k(uo6.M0(2131744798, null));
                    this.d[i13].setDrawablePadding(cn.M(2.0f));
                } else if (i13 == 2) {
                    f8c.W(this.d[i13], d7c.bh, null);
                    this.d[i13].k(uo6.M0(2131742802, null));
                } else if (i13 == 3) {
                    f8c.W(this.d[i13], d7c.Yg, null);
                    this.d[i13].k(uo6.M0(2131742296, null));
                }
                q4b q4bVar4 = this.d[i13];
                boolean z5 = uo6.a0;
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
                addView(q4bVar4, eff.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        q4b q4bVar5 = new q4b(context);
        this.e = q4bVar5;
        q4bVar5.setMaxLines(3);
        q4bVar5.setTextSize(15);
        f8c.W(q4bVar5, d7c.ah, null);
        q4bVar5.setVisibility(8);
        if (uo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(q4bVar5, eff.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        vi9 vi9Var = new vi9(2131624350, cn.M(34.0f), cn.M(32.0f), true, null);
        this.h = vi9Var;
        this.n = new vi9(2131624060, cn.M(34.0f), cn.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(vi9Var);
        k3a d0 = d7c.d0(d7c.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(d0);
        imageView.setImportantForAccessibility(2);
        if (uo6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, eff.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new w75(this, (byte) 8));
        this.a = new ho5(cn.M(26.0f), cn.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        q4b[] q4bVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            q4bVarArr = this.d;
            if (i4 >= q4bVarArr.length) {
                break;
            }
            q4b q4bVar = q4bVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            q4bVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < q4bVarArr.length) {
                q4b q4bVar2 = q4bVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = cn.M(-2.0f);
                }
                q4bVar2.setTranslationY(M2);
                q4b q4bVar3 = q4bVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                q4bVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < q4bVarArr.length) {
            q4b q4bVar4 = q4bVarArr[i3];
            if (i3 == i) {
                M = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                M = cn.M(f);
            }
            q4bVar4.setTranslationY(M);
            q4b q4bVar5 = q4bVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            q4bVar5.setAlpha(f2);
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
            if (uo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (uo6.a0) {
                i = cn.M(68.0f);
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
        yg0 yg0Var = this.b;
        int measuredWidth2 = (yg0Var.getMeasuredWidth() / 2) + yg0Var.getLeft();
        int measuredHeight2 = (yg0Var.getMeasuredHeight() / 2) + yg0Var.getTop();
        ho5 ho5Var = this.a;
        ho5Var.f();
        if (this.i0 == 0.0f) {
            ho5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        yg0Var.setScaleX(ho5Var.b());
        yg0Var.setScaleY(ho5Var.b());
        float b = ho5Var.b();
        eo5 eo5Var = this.y;
        eo5Var.setScaleX(b);
        eo5Var.setScaleY(ho5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.dh2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, dh2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = d7c.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            yi9 yi9Var = this.f;
            yi9Var.setColorFilter(porterDuffColorFilter);
            d7c.G1(yi9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public yg0 getAvatarImageView() {
        return this.b;
    }

    public ho5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        q4b q4bVar = this.e;
        if (TextUtils.isEmpty(q4bVar.getText()) || !this.f0) {
            q4bVar = this.d[4];
        }
        if (q4bVar.getLineCount() > 1) {
            return cn.M(8.0f) + q4bVar.getTop() + q4bVar.getTextHeight();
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
        return qh7.F1(groupCallParticipant.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        pn pnVar = this.s;
        if (pnVar != null) {
            pnVar.a();
        }
        pn pnVar2 = this.r;
        if (pnVar2 != null) {
            pnVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d0) {
            cn.r(this.c0);
            this.d0 = false;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        pn pnVar = this.s;
        if (pnVar != null) {
            pnVar.b();
        }
        pn pnVar2 = this.r;
        if (pnVar2 != null) {
            pnVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.J;
            if (groupCallParticipant.muted && !groupCallParticipant.can_self_unmute) {
                i = 2131742675;
            } else {
                i = 2131742738;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, uo6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        q4b[] q4bVarArr = this.d;
        if (z) {
            q4bVarArr[4].setTranslationY(0.0f);
        } else {
            q4bVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        ho5 ho5Var = this.a;
        if (i > 0) {
            boolean z = this.d0;
            do5 do5Var = this.c0;
            if (z) {
                cn.r(do5Var);
            }
            if (!this.e0) {
                this.e0 = true;
                a(true, false);
            }
            ho5Var.c(d);
            cn.h3(do5Var, 500L);
            this.d0 = true;
            return;
        }
        ho5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        yg0 yg0Var = this.b;
        if (yg0Var.getImageReceiver().U0 != z) {
            yg0Var.getImageReceiver().u0(z, true);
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
        if (uo6.a0) {
            i = cn.M(53.0f);
        } else {
            i = -cn.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        q4b q4bVar = this.e;
        float f2 = 0.0f;
        q4b[] q4bVarArr = this.d;
        if (c && f > 0.0f) {
            if (uo6.a0) {
                M2 = -cn.M(53.0f);
            } else {
                M2 = cn.M(53.0f);
            }
            float f3 = 1.0f - f;
            q4bVar.setTranslationX(M2 * f3);
            q4bVar.setVisibility(0);
            q4bVar.setAlpha(f);
            q4bVarArr[4].setAlpha(f3);
            q4b q4bVar2 = q4bVarArr[4];
            boolean z2 = uo6.a0;
            int M3 = cn.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            q4bVar2.setTranslationX(M3 * f);
        } else {
            q4bVar.setVisibility(8);
            for (int i3 = 0; i3 < q4bVarArr.length; i3++) {
                if (!TextUtils.isEmpty(q4bVarArr[4].getText()) && q4bVarArr[4].getLineCount() > 1) {
                    q4b q4bVar3 = q4bVarArr[i3];
                    int M4 = cn.M(92.0f);
                    if (uo6.a0) {
                        M = cn.M(48.0f);
                    } else {
                        M = cn.M(53.0f);
                    }
                    q4bVar3.h(M4, M);
                    q4bVarArr[i3].setFullAlpha(f);
                    q4bVarArr[i3].setTranslationX(0.0f);
                    q4bVarArr[i3].invalidate();
                } else {
                    q4b q4bVar4 = q4bVarArr[i3];
                    if (uo6.a0) {
                        i2 = cn.M(53.0f);
                    } else {
                        i2 = -cn.M(53.0f);
                    }
                    q4bVar4.setTranslationX(i2 * f);
                    q4bVarArr[i3].h(0, 0);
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
        yi9 yi9Var = this.f;
        yi9Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        yi9Var.setScaleX(f5);
        yi9Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        q4b q4bVar;
        q4b[] q4bVarArr;
        q4b q4bVar2;
        try {
            this.M.setColor(d7c.v0(null, d7c.Pg, false));
            int i = this.j0;
            if (i >= 0 && (q4bVar = this.e) != null && (q4bVarArr = this.d) != null && i < q4bVarArr.length && (q4bVar2 = q4bVarArr[i]) != null) {
                f8c.a0(q4bVar2);
                q4bVar.setTextColor(q4bVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(io5 io5Var) {
    }
}
