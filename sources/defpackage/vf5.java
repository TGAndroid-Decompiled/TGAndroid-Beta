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
public class vf5 extends FrameLayout implements tue {
    public final nd0 H;
    public ed2 I;
    public xyb J;
    public s8d K;
    public iqb L;
    public final Paint M;
    public boolean N;
    public boolean O;
    public int P;
    public l5 Q;
    public boolean R;
    public boolean S;
    public byte T;
    public long U;
    public final qf5 V;
    public final qf5 W;
    public final uf5 a;
    public int a0;
    public final wf0 b;
    public final qf5 b0;
    public final kpa c;
    public final qf5 c0;
    public final kpa[] d;
    public boolean d0;
    public final kpa e;
    public boolean e0;
    public final d79 f;
    public boolean f0;
    public final Drawable g0;
    public final a79 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final a79 n;
    public final cn r;
    public final cn s;
    public vj5 w;
    public Drawable x;
    public final rf5 y;

    public vf5(Context context) {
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
        this.d = new kpa[5];
        this.V = new Runnable(this) {
            public final vf5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                vf5 vf5Var = this.b;
                switch (b) {
                    case 0:
                        vf5Var.n.O(0, null);
                        a79 a79Var = vf5Var.h;
                        a79Var.O(0, null);
                        vf5Var.f.setAnimation(a79Var);
                        return;
                    case 1:
                        d79 d79Var = vf5Var.f;
                        a79 a79Var2 = vf5Var.n;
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
                        a79Var2.L(i11);
                        a79Var2.O(i11 - 1, vf5Var.V);
                        d79Var.setAnimation(a79Var2);
                        a79Var2.I(i10);
                        d79Var.d();
                        return;
                    case 2:
                        vf5Var.a(true, true);
                        return;
                    case 3:
                        vf5Var.e0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.d0 = false;
                        return;
                    default:
                        vf5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final vf5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                vf5 vf5Var = this.b;
                switch (b) {
                    case 0:
                        vf5Var.n.O(0, null);
                        a79 a79Var = vf5Var.h;
                        a79Var.O(0, null);
                        vf5Var.f.setAnimation(a79Var);
                        return;
                    case 1:
                        d79 d79Var = vf5Var.f;
                        a79 a79Var2 = vf5Var.n;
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
                        a79Var2.L(i11);
                        a79Var2.O(i11 - 1, vf5Var.V);
                        d79Var.setAnimation(a79Var2);
                        a79Var2.I(i10);
                        d79Var.d();
                        return;
                    case 2:
                        vf5Var.a(true, true);
                        return;
                    case 3:
                        vf5Var.e0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.d0 = false;
                        return;
                    default:
                        vf5Var.a(true, true);
                        return;
                }
            }
        };
        this.a0 = ave.ah;
        this.b0 = new Runnable(this) {
            public final vf5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                vf5 vf5Var = this.b;
                switch (b) {
                    case 0:
                        vf5Var.n.O(0, null);
                        a79 a79Var = vf5Var.h;
                        a79Var.O(0, null);
                        vf5Var.f.setAnimation(a79Var);
                        return;
                    case 1:
                        d79 d79Var = vf5Var.f;
                        a79 a79Var2 = vf5Var.n;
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
                        a79Var2.L(i11);
                        a79Var2.O(i11 - 1, vf5Var.V);
                        d79Var.setAnimation(a79Var2);
                        a79Var2.I(i10);
                        d79Var.d();
                        return;
                    case 2:
                        vf5Var.a(true, true);
                        return;
                    case 3:
                        vf5Var.e0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.d0 = false;
                        return;
                    default:
                        vf5Var.a(true, true);
                        return;
                }
            }
        };
        this.c0 = new Runnable(this) {
            public final vf5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                vf5 vf5Var = this.b;
                switch (b) {
                    case 0:
                        vf5Var.n.O(0, null);
                        a79 a79Var = vf5Var.h;
                        a79Var.O(0, null);
                        vf5Var.f.setAnimation(a79Var);
                        return;
                    case 1:
                        d79 d79Var = vf5Var.f;
                        a79 a79Var2 = vf5Var.n;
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
                        a79Var2.L(i11);
                        a79Var2.O(i11 - 1, vf5Var.V);
                        d79Var.setAnimation(a79Var2);
                        a79Var2.I(i10);
                        d79Var.d();
                        return;
                    case 2:
                        vf5Var.a(true, true);
                        return;
                    case 3:
                        vf5Var.e0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.d0 = false;
                        return;
                    default:
                        vf5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final vf5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                vf5 vf5Var = this.b;
                switch (b) {
                    case 0:
                        vf5Var.n.O(0, null);
                        a79 a79Var = vf5Var.h;
                        a79Var.O(0, null);
                        vf5Var.f.setAnimation(a79Var);
                        return;
                    case 1:
                        d79 d79Var = vf5Var.f;
                        a79 a79Var2 = vf5Var.n;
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
                        a79Var2.L(i11);
                        a79Var2.O(i11 - 1, vf5Var.V);
                        d79Var.setAnimation(a79Var2);
                        a79Var2.I(i10);
                        d79Var.d();
                        return;
                    case 2:
                        vf5Var.a(true, true);
                        return;
                    case 3:
                        vf5Var.e0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.d0 = false;
                        return;
                    default:
                        vf5Var.a(true, true);
                        return;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(ave.v0(null, ave.Pg, false));
        this.H = new nd0((wue) null);
        setClipChildren(false);
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        wf0Var.setRoundRadius(pm.M(24.0f));
        boolean z = rf6.a0;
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
        addView(wf0Var, g2i.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        rf5 rf5Var = new rf5(this, context);
        this.y = rf5Var;
        rf5Var.setSize(pm.M(26.0f));
        rf5Var.setProgressColor(-1);
        rf5Var.setNoProgress(false);
        boolean z2 = rf6.a0;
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
        addView(rf5Var, g2i.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        pm.Y3(rf5Var, false, 1.0f, true, false);
        kpa kpaVar = new kpa(context);
        this.c = kpaVar;
        bwe.W(kpaVar, ave.Wg, null);
        kpaVar.setTypeface(pm.o());
        kpaVar.setTextSize(16);
        kpaVar.setDrawablePadding(pm.M(6.0f));
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kpaVar.setGravity(i3 | 48);
        boolean z3 = rf6.a0;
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
        addView(kpaVar, g2i.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new cn(pm.M(20.0f), 9, kpaVar, false);
        this.s = new cn(pm.M(20.0f), 9, kpaVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232842);
        this.g0 = drawable;
        bwe.x(this, drawable, ave.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            kpa[] kpaVarArr = this.d;
            if (i13 >= kpaVarArr.length) {
                break;
            }
            kpaVarArr[i13] = new sf5(this, context, i13);
            this.d[i13].setTextSize(15);
            kpa kpaVar2 = this.d[i13];
            if (rf6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            kpaVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                bwe.W(this.d[i13], ave.ah, null);
                kpa kpaVar3 = this.d[i13];
                boolean z4 = rf6.a0;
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
                addView(kpaVar3, g2i.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    bwe.W(this.d[i13], ave.Yg, null);
                    this.d[i13].k(rf6.M0(2131748513, null));
                } else if (i13 == 1) {
                    bwe.W(this.d[i13], ave.Zg, null);
                    this.d[i13].k(rf6.M0(2131744763, null));
                    this.d[i13].setDrawablePadding(pm.M(2.0f));
                } else if (i13 == 2) {
                    bwe.W(this.d[i13], ave.bh, null);
                    this.d[i13].k(rf6.M0(2131742765, null));
                } else if (i13 == 3) {
                    bwe.W(this.d[i13], ave.Yg, null);
                    this.d[i13].k(rf6.M0(2131742259, null));
                }
                kpa kpaVar4 = this.d[i13];
                boolean z5 = rf6.a0;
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
                addView(kpaVar4, g2i.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        kpa kpaVar5 = new kpa(context);
        this.e = kpaVar5;
        kpaVar5.setMaxLines(3);
        kpaVar5.setTextSize(15);
        bwe.W(kpaVar5, ave.ah, null);
        kpaVar5.setVisibility(8);
        if (rf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(kpaVar5, g2i.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        a79 a79Var = new a79(2131624350, pm.M(34.0f), pm.M(32.0f), true, null);
        this.h = a79Var;
        this.n = new a79(2131624060, pm.M(34.0f), pm.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(a79Var);
        rq9 d0 = ave.d0(ave.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(d0);
        imageView.setImportantForAccessibility(2);
        if (rf6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, g2i.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new c15(this, (byte) 8));
        this.a = new uf5(pm.M(26.0f), pm.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        kpa[] kpaVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            kpaVarArr = this.d;
            if (i4 >= kpaVarArr.length) {
                break;
            }
            kpa kpaVar = kpaVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            kpaVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < kpaVarArr.length) {
                kpa kpaVar2 = kpaVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = pm.M(-2.0f);
                }
                kpaVar2.setTranslationY(M2);
                kpa kpaVar3 = kpaVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                kpaVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < kpaVarArr.length) {
            kpa kpaVar4 = kpaVarArr[i3];
            if (i3 == i) {
                M = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                M = pm.M(f);
            }
            kpaVar4.setTranslationY(M);
            kpa kpaVar5 = kpaVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            kpaVar5.setAlpha(f2);
            i3++;
        }
    }

    public final boolean c() {
        long j = this.U;
        if (j > 0) {
            s8d s8dVar = this.K;
            if (s8dVar == null || s8dVar.id != j) {
                return false;
            }
            return true;
        }
        iqb iqbVar = this.L;
        if (iqbVar == null || iqbVar.id != (-j)) {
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
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(68.0f);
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
        wf0 wf0Var = this.b;
        int measuredWidth2 = (wf0Var.getMeasuredWidth() / 2) + wf0Var.getLeft();
        int measuredHeight2 = (wf0Var.getMeasuredHeight() / 2) + wf0Var.getTop();
        uf5 uf5Var = this.a;
        uf5Var.f();
        if (this.i0 == 0.0f) {
            uf5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        wf0Var.setScaleX(uf5Var.b());
        wf0Var.setScaleY(uf5Var.b());
        float b = uf5Var.b();
        rf5 rf5Var = this.y;
        rf5Var.setScaleX(b);
        rf5Var.setScaleY(uf5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.l5 r17, defpackage.xyb r18, defpackage.ed2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.e(l5, xyb, ed2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = ave.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            d79 d79Var = this.f;
            d79Var.setColorFilter(porterDuffColorFilter);
            ave.G1(d79Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public wf0 getAvatarImageView() {
        return this.b;
    }

    public uf5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        kpa kpaVar = this.e;
        if (TextUtils.isEmpty(kpaVar.getText()) || !this.f0) {
            kpaVar = this.d[4];
        }
        if (kpaVar.getLineCount() > 1) {
            return pm.M(8.0f) + kpaVar.getTop() + kpaVar.getTextHeight();
        }
        return getMeasuredHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public xyb getParticipant() {
        return this.J;
    }

    public long getPeerId() {
        xyb xybVar = this.J;
        if (xybVar == null) {
            return 0L;
        }
        return z77.G1(xybVar.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        cn cnVar = this.s;
        if (cnVar != null) {
            cnVar.a();
        }
        cn cnVar2 = this.r;
        if (cnVar2 != null) {
            cnVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d0) {
            pm.r(this.c0);
            this.d0 = false;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        cn cnVar = this.s;
        if (cnVar != null) {
            cnVar.b();
        }
        cn cnVar2 = this.r;
        if (cnVar2 != null) {
            cnVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            xyb xybVar = this.J;
            if (xybVar.muted && !xybVar.can_self_unmute) {
                i = 2131742638;
            } else {
                i = 2131742701;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, rf6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        kpa[] kpaVarArr = this.d;
        if (z) {
            kpaVarArr[4].setTranslationY(0.0f);
        } else {
            kpaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        uf5 uf5Var = this.a;
        if (i > 0) {
            boolean z = this.d0;
            qf5 qf5Var = this.c0;
            if (z) {
                pm.r(qf5Var);
            }
            if (!this.e0) {
                this.e0 = true;
                a(true, false);
            }
            uf5Var.c(d);
            pm.i3(qf5Var, 500L);
            this.d0 = true;
            return;
        }
        uf5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        wf0 wf0Var = this.b;
        if (wf0Var.getImageReceiver().U0 != z) {
            wf0Var.getImageReceiver().t0(z, true);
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
        if (rf6.a0) {
            i = pm.M(53.0f);
        } else {
            i = -pm.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        kpa kpaVar = this.e;
        float f2 = 0.0f;
        kpa[] kpaVarArr = this.d;
        if (c && f > 0.0f) {
            if (rf6.a0) {
                M2 = -pm.M(53.0f);
            } else {
                M2 = pm.M(53.0f);
            }
            float f3 = 1.0f - f;
            kpaVar.setTranslationX(M2 * f3);
            kpaVar.setVisibility(0);
            kpaVar.setAlpha(f);
            kpaVarArr[4].setAlpha(f3);
            kpa kpaVar2 = kpaVarArr[4];
            boolean z2 = rf6.a0;
            int M3 = pm.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            kpaVar2.setTranslationX(M3 * f);
        } else {
            kpaVar.setVisibility(8);
            for (int i3 = 0; i3 < kpaVarArr.length; i3++) {
                if (!TextUtils.isEmpty(kpaVarArr[4].getText()) && kpaVarArr[4].getLineCount() > 1) {
                    kpa kpaVar3 = kpaVarArr[i3];
                    int M4 = pm.M(92.0f);
                    if (rf6.a0) {
                        M = pm.M(48.0f);
                    } else {
                        M = pm.M(53.0f);
                    }
                    kpaVar3.h(M4, M);
                    kpaVarArr[i3].setFullAlpha(f);
                    kpaVarArr[i3].setTranslationX(0.0f);
                    kpaVarArr[i3].invalidate();
                } else {
                    kpa kpaVar4 = kpaVarArr[i3];
                    if (rf6.a0) {
                        i2 = pm.M(53.0f);
                    } else {
                        i2 = -pm.M(53.0f);
                    }
                    kpaVar4.setTranslationX(i2 * f);
                    kpaVarArr[i3].h(0, 0);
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
        d79 d79Var = this.f;
        d79Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        d79Var.setScaleX(f5);
        d79Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        kpa kpaVar;
        kpa[] kpaVarArr;
        kpa kpaVar2;
        try {
            this.M.setColor(ave.v0(null, ave.Pg, false));
            int i = this.j0;
            if (i >= 0 && (kpaVar = this.e) != null && (kpaVarArr = this.d) != null && i < kpaVarArr.length && (kpaVar2 = kpaVarArr[i]) != null) {
                bwe.a0(kpaVar2);
                kpaVar.setTextColor(kpaVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(vf5 vf5Var) {
    }
}
