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
public class ui5 extends FrameLayout implements rle {
    public final sd0 H;
    public oe2 I;
    public u3c J;
    public k2d K;
    public bxb L;
    public final Paint M;
    public boolean N;
    public boolean O;
    public int P;
    public j5 Q;
    public boolean R;
    public boolean S;
    public byte T;
    public long U;
    public final pi5 V;
    public final pi5 W;
    public final ti5 a;
    public int a0;
    public final cg0 b;
    public final pi5 b0;
    public final bwa c;
    public final pi5 c0;
    public final bwa[] d;
    public boolean d0;
    public final bwa e;
    public boolean e0;
    public final lc9 f;
    public boolean f0;
    public final Drawable g0;
    public final ic9 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final ic9 n;
    public final an r;
    public final an s;
    public zm5 w;
    public Drawable x;
    public final qi5 y;

    public ui5(Context context) {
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
        this.d = new bwa[5];
        this.V = new Runnable(this) {
            public final ui5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ui5 ui5Var = this.b;
                switch (b) {
                    case 0:
                        ui5Var.n.O(0, null);
                        ic9 ic9Var = ui5Var.h;
                        ic9Var.O(0, null);
                        ui5Var.f.setAnimation(ic9Var);
                        return;
                    case 1:
                        lc9 lc9Var = ui5Var.f;
                        ic9 ic9Var2 = ui5Var.n;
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
                        ic9Var2.L(i11);
                        ic9Var2.O(i11 - 1, ui5Var.V);
                        lc9Var.setAnimation(ic9Var2);
                        ic9Var2.I(i10);
                        lc9Var.d();
                        return;
                    case 2:
                        ui5Var.a(true, true);
                        return;
                    case 3:
                        ui5Var.e0 = false;
                        ui5Var.a(true, true);
                        ui5Var.a.c(0.0d);
                        ui5Var.d0 = false;
                        return;
                    default:
                        ui5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final ui5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ui5 ui5Var = this.b;
                switch (b) {
                    case 0:
                        ui5Var.n.O(0, null);
                        ic9 ic9Var = ui5Var.h;
                        ic9Var.O(0, null);
                        ui5Var.f.setAnimation(ic9Var);
                        return;
                    case 1:
                        lc9 lc9Var = ui5Var.f;
                        ic9 ic9Var2 = ui5Var.n;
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
                        ic9Var2.L(i11);
                        ic9Var2.O(i11 - 1, ui5Var.V);
                        lc9Var.setAnimation(ic9Var2);
                        ic9Var2.I(i10);
                        lc9Var.d();
                        return;
                    case 2:
                        ui5Var.a(true, true);
                        return;
                    case 3:
                        ui5Var.e0 = false;
                        ui5Var.a(true, true);
                        ui5Var.a.c(0.0d);
                        ui5Var.d0 = false;
                        return;
                    default:
                        ui5Var.a(true, true);
                        return;
                }
            }
        };
        this.a0 = yle.ah;
        this.b0 = new Runnable(this) {
            public final ui5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ui5 ui5Var = this.b;
                switch (b) {
                    case 0:
                        ui5Var.n.O(0, null);
                        ic9 ic9Var = ui5Var.h;
                        ic9Var.O(0, null);
                        ui5Var.f.setAnimation(ic9Var);
                        return;
                    case 1:
                        lc9 lc9Var = ui5Var.f;
                        ic9 ic9Var2 = ui5Var.n;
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
                        ic9Var2.L(i11);
                        ic9Var2.O(i11 - 1, ui5Var.V);
                        lc9Var.setAnimation(ic9Var2);
                        ic9Var2.I(i10);
                        lc9Var.d();
                        return;
                    case 2:
                        ui5Var.a(true, true);
                        return;
                    case 3:
                        ui5Var.e0 = false;
                        ui5Var.a(true, true);
                        ui5Var.a.c(0.0d);
                        ui5Var.d0 = false;
                        return;
                    default:
                        ui5Var.a(true, true);
                        return;
                }
            }
        };
        this.c0 = new Runnable(this) {
            public final ui5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ui5 ui5Var = this.b;
                switch (b) {
                    case 0:
                        ui5Var.n.O(0, null);
                        ic9 ic9Var = ui5Var.h;
                        ic9Var.O(0, null);
                        ui5Var.f.setAnimation(ic9Var);
                        return;
                    case 1:
                        lc9 lc9Var = ui5Var.f;
                        ic9 ic9Var2 = ui5Var.n;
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
                        ic9Var2.L(i11);
                        ic9Var2.O(i11 - 1, ui5Var.V);
                        lc9Var.setAnimation(ic9Var2);
                        ic9Var2.I(i10);
                        lc9Var.d();
                        return;
                    case 2:
                        ui5Var.a(true, true);
                        return;
                    case 3:
                        ui5Var.e0 = false;
                        ui5Var.a(true, true);
                        ui5Var.a.c(0.0d);
                        ui5Var.d0 = false;
                        return;
                    default:
                        ui5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final ui5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ui5 ui5Var = this.b;
                switch (b) {
                    case 0:
                        ui5Var.n.O(0, null);
                        ic9 ic9Var = ui5Var.h;
                        ic9Var.O(0, null);
                        ui5Var.f.setAnimation(ic9Var);
                        return;
                    case 1:
                        lc9 lc9Var = ui5Var.f;
                        ic9 ic9Var2 = ui5Var.n;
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
                        ic9Var2.L(i11);
                        ic9Var2.O(i11 - 1, ui5Var.V);
                        lc9Var.setAnimation(ic9Var2);
                        ic9Var2.I(i10);
                        lc9Var.d();
                        return;
                    case 2:
                        ui5Var.a(true, true);
                        return;
                    case 3:
                        ui5Var.e0 = false;
                        ui5Var.a(true, true);
                        ui5Var.a.c(0.0d);
                        ui5Var.d0 = false;
                        return;
                    default:
                        ui5Var.a(true, true);
                        return;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(yle.v0(null, yle.Pg, false));
        this.H = new sd0((ule) null);
        setClipChildren(false);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(24.0f));
        boolean z = fj6.a0;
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
        addView(cg0Var, euh.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        qi5 qi5Var = new qi5(this, context);
        this.y = qi5Var;
        qi5Var.setSize(nm.M(26.0f));
        qi5Var.setProgressColor(-1);
        qi5Var.setNoProgress(false);
        boolean z2 = fj6.a0;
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
        addView(qi5Var, euh.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        nm.Y3(qi5Var, false, 1.0f, true, false);
        bwa bwaVar = new bwa(context);
        this.c = bwaVar;
        ane.W(bwaVar, yle.Wg, null);
        bwaVar.setTypeface(nm.o());
        bwaVar.setTextSize(16);
        bwaVar.setDrawablePadding(nm.M(6.0f));
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        bwaVar.setGravity(i3 | 48);
        boolean z3 = fj6.a0;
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
        addView(bwaVar, euh.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new an(nm.M(20.0f), 9, bwaVar, false);
        this.s = new an(nm.M(20.0f), 9, bwaVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232842);
        this.g0 = drawable;
        ane.x(this, drawable, yle.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            bwa[] bwaVarArr = this.d;
            if (i13 >= bwaVarArr.length) {
                break;
            }
            bwaVarArr[i13] = new ri5(this, context, i13);
            this.d[i13].setTextSize(15);
            bwa bwaVar2 = this.d[i13];
            if (fj6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            bwaVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                ane.W(this.d[i13], yle.ah, null);
                bwa bwaVar3 = this.d[i13];
                boolean z4 = fj6.a0;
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
                addView(bwaVar3, euh.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    ane.W(this.d[i13], yle.Yg, null);
                    this.d[i13].k(fj6.M0(2131748513, null));
                } else if (i13 == 1) {
                    ane.W(this.d[i13], yle.Zg, null);
                    this.d[i13].k(fj6.M0(2131744765, null));
                    this.d[i13].setDrawablePadding(nm.M(2.0f));
                } else if (i13 == 2) {
                    ane.W(this.d[i13], yle.bh, null);
                    this.d[i13].k(fj6.M0(2131742767, null));
                } else if (i13 == 3) {
                    ane.W(this.d[i13], yle.Yg, null);
                    this.d[i13].k(fj6.M0(2131742261, null));
                }
                bwa bwaVar4 = this.d[i13];
                boolean z5 = fj6.a0;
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
                addView(bwaVar4, euh.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        bwa bwaVar5 = new bwa(context);
        this.e = bwaVar5;
        bwaVar5.setMaxLines(3);
        bwaVar5.setTextSize(15);
        ane.W(bwaVar5, yle.ah, null);
        bwaVar5.setVisibility(8);
        if (fj6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(bwaVar5, euh.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        ic9 ic9Var = new ic9(2131624350, nm.M(34.0f), nm.M(32.0f), true, null);
        this.h = ic9Var;
        this.n = new ic9(2131624060, nm.M(34.0f), nm.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(ic9Var);
        qw9 d0 = yle.d0(yle.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(d0);
        imageView.setImportantForAccessibility(2);
        if (fj6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, euh.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new t35(this, (byte) 8));
        this.a = new ti5(nm.M(26.0f), nm.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        bwa[] bwaVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            bwaVarArr = this.d;
            if (i4 >= bwaVarArr.length) {
                break;
            }
            bwa bwaVar = bwaVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            bwaVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < bwaVarArr.length) {
                bwa bwaVar2 = bwaVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = nm.M(-2.0f);
                }
                bwaVar2.setTranslationY(M2);
                bwa bwaVar3 = bwaVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                bwaVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < bwaVarArr.length) {
            bwa bwaVar4 = bwaVarArr[i3];
            if (i3 == i) {
                M = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                M = nm.M(f);
            }
            bwaVar4.setTranslationY(M);
            bwa bwaVar5 = bwaVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            bwaVar5.setAlpha(f2);
            i3++;
        }
    }

    public final boolean c() {
        long j = this.U;
        if (j > 0) {
            k2d k2dVar = this.K;
            if (k2dVar == null || k2dVar.id != j) {
                return false;
            }
            return true;
        }
        bxb bxbVar = this.L;
        if (bxbVar == null || bxbVar.id != (-j)) {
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
            if (fj6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                i = nm.M(68.0f);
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
        cg0 cg0Var = this.b;
        int measuredWidth2 = (cg0Var.getMeasuredWidth() / 2) + cg0Var.getLeft();
        int measuredHeight2 = (cg0Var.getMeasuredHeight() / 2) + cg0Var.getTop();
        ti5 ti5Var = this.a;
        ti5Var.f();
        if (this.i0 == 0.0f) {
            ti5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        cg0Var.setScaleX(ti5Var.b());
        cg0Var.setScaleY(ti5Var.b());
        float b = ti5Var.b();
        qi5 qi5Var = this.y;
        qi5Var.setScaleX(b);
        qi5Var.setScaleY(ti5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.j5 r17, defpackage.u3c r18, defpackage.oe2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui5.e(j5, u3c, oe2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = yle.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            lc9 lc9Var = this.f;
            lc9Var.setColorFilter(porterDuffColorFilter);
            yle.G1(lc9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public cg0 getAvatarImageView() {
        return this.b;
    }

    public ti5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        bwa bwaVar = this.e;
        if (TextUtils.isEmpty(bwaVar.getText()) || !this.f0) {
            bwaVar = this.d[4];
        }
        if (bwaVar.getLineCount() > 1) {
            return nm.M(8.0f) + bwaVar.getTop() + bwaVar.getTextHeight();
        }
        return getMeasuredHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public u3c getParticipant() {
        return this.J;
    }

    public long getPeerId() {
        u3c u3cVar = this.J;
        if (u3cVar == null) {
            return 0L;
        }
        return dc7.G1(u3cVar.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        an anVar = this.s;
        if (anVar != null) {
            anVar.a();
        }
        an anVar2 = this.r;
        if (anVar2 != null) {
            anVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d0) {
            nm.r(this.c0);
            this.d0 = false;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        an anVar = this.s;
        if (anVar != null) {
            anVar.b();
        }
        an anVar2 = this.r;
        if (anVar2 != null) {
            anVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            u3c u3cVar = this.J;
            if (u3cVar.muted && !u3cVar.can_self_unmute) {
                i = 2131742640;
            } else {
                i = 2131742703;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fj6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        bwa[] bwaVarArr = this.d;
        if (z) {
            bwaVarArr[4].setTranslationY(0.0f);
        } else {
            bwaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        ti5 ti5Var = this.a;
        if (i > 0) {
            boolean z = this.d0;
            pi5 pi5Var = this.c0;
            if (z) {
                nm.r(pi5Var);
            }
            if (!this.e0) {
                this.e0 = true;
                a(true, false);
            }
            ti5Var.c(d);
            nm.i3(pi5Var, 500L);
            this.d0 = true;
            return;
        }
        ti5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        cg0 cg0Var = this.b;
        if (cg0Var.getImageReceiver().U0 != z) {
            cg0Var.getImageReceiver().t0(z, true);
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
        if (fj6.a0) {
            i = nm.M(53.0f);
        } else {
            i = -nm.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        bwa bwaVar = this.e;
        float f2 = 0.0f;
        bwa[] bwaVarArr = this.d;
        if (c && f > 0.0f) {
            if (fj6.a0) {
                M2 = -nm.M(53.0f);
            } else {
                M2 = nm.M(53.0f);
            }
            float f3 = 1.0f - f;
            bwaVar.setTranslationX(M2 * f3);
            bwaVar.setVisibility(0);
            bwaVar.setAlpha(f);
            bwaVarArr[4].setAlpha(f3);
            bwa bwaVar2 = bwaVarArr[4];
            boolean z2 = fj6.a0;
            int M3 = nm.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            bwaVar2.setTranslationX(M3 * f);
        } else {
            bwaVar.setVisibility(8);
            for (int i3 = 0; i3 < bwaVarArr.length; i3++) {
                if (!TextUtils.isEmpty(bwaVarArr[4].getText()) && bwaVarArr[4].getLineCount() > 1) {
                    bwa bwaVar3 = bwaVarArr[i3];
                    int M4 = nm.M(92.0f);
                    if (fj6.a0) {
                        M = nm.M(48.0f);
                    } else {
                        M = nm.M(53.0f);
                    }
                    bwaVar3.h(M4, M);
                    bwaVarArr[i3].setFullAlpha(f);
                    bwaVarArr[i3].setTranslationX(0.0f);
                    bwaVarArr[i3].invalidate();
                } else {
                    bwa bwaVar4 = bwaVarArr[i3];
                    if (fj6.a0) {
                        i2 = nm.M(53.0f);
                    } else {
                        i2 = -nm.M(53.0f);
                    }
                    bwaVar4.setTranslationX(i2 * f);
                    bwaVarArr[i3].h(0, 0);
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
        lc9 lc9Var = this.f;
        lc9Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        lc9Var.setScaleX(f5);
        lc9Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        bwa bwaVar;
        bwa[] bwaVarArr;
        bwa bwaVar2;
        try {
            this.M.setColor(yle.v0(null, yle.Pg, false));
            int i = this.j0;
            if (i >= 0 && (bwaVar = this.e) != null && (bwaVarArr = this.d) != null && i < bwaVarArr.length && (bwaVar2 = bwaVarArr[i]) != null) {
                ane.a0(bwaVar2);
                bwaVar.setTextColor(bwaVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(ui5 ui5Var) {
    }
}
