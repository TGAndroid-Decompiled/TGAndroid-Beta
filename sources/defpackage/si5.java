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
public class si5 extends FrameLayout implements tie {
    public final sd0 H;
    public ne2 I;
    public d1c J;
    public qzc K;
    public tub L;
    public final Paint M;
    public boolean N;
    public boolean O;
    public int P;
    public j5 Q;
    public boolean R;
    public boolean S;
    public byte T;
    public long U;
    public final ni5 V;
    public final ni5 W;
    public final ri5 a;
    public int a0;
    public final cg0 b;
    public final ni5 b0;
    public final hua c;
    public final ni5 c0;
    public final hua[] d;
    public boolean d0;
    public final hua e;
    public boolean e0;
    public final sa9 f;
    public boolean f0;
    public final Drawable g0;
    public final pa9 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final pa9 n;
    public final an r;
    public final an s;
    public xm5 w;
    public Drawable x;
    public final oi5 y;

    public si5(Context context) {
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
        this.d = new hua[5];
        this.V = new Runnable(this) {
            public final si5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                si5 si5Var = this.b;
                switch (b) {
                    case 0:
                        si5Var.n.O(0, null);
                        pa9 pa9Var = si5Var.h;
                        pa9Var.O(0, null);
                        si5Var.f.setAnimation(pa9Var);
                        return;
                    case 1:
                        sa9 sa9Var = si5Var.f;
                        pa9 pa9Var2 = si5Var.n;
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
                        pa9Var2.L(i11);
                        pa9Var2.O(i11 - 1, si5Var.V);
                        sa9Var.setAnimation(pa9Var2);
                        pa9Var2.I(i10);
                        sa9Var.d();
                        return;
                    case 2:
                        si5Var.a(true, true);
                        return;
                    case 3:
                        si5Var.e0 = false;
                        si5Var.a(true, true);
                        si5Var.a.c(0.0d);
                        si5Var.d0 = false;
                        return;
                    default:
                        si5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final si5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                si5 si5Var = this.b;
                switch (b) {
                    case 0:
                        si5Var.n.O(0, null);
                        pa9 pa9Var = si5Var.h;
                        pa9Var.O(0, null);
                        si5Var.f.setAnimation(pa9Var);
                        return;
                    case 1:
                        sa9 sa9Var = si5Var.f;
                        pa9 pa9Var2 = si5Var.n;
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
                        pa9Var2.L(i11);
                        pa9Var2.O(i11 - 1, si5Var.V);
                        sa9Var.setAnimation(pa9Var2);
                        pa9Var2.I(i10);
                        sa9Var.d();
                        return;
                    case 2:
                        si5Var.a(true, true);
                        return;
                    case 3:
                        si5Var.e0 = false;
                        si5Var.a(true, true);
                        si5Var.a.c(0.0d);
                        si5Var.d0 = false;
                        return;
                    default:
                        si5Var.a(true, true);
                        return;
                }
            }
        };
        this.a0 = aje.ah;
        this.b0 = new Runnable(this) {
            public final si5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                si5 si5Var = this.b;
                switch (b) {
                    case 0:
                        si5Var.n.O(0, null);
                        pa9 pa9Var = si5Var.h;
                        pa9Var.O(0, null);
                        si5Var.f.setAnimation(pa9Var);
                        return;
                    case 1:
                        sa9 sa9Var = si5Var.f;
                        pa9 pa9Var2 = si5Var.n;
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
                        pa9Var2.L(i11);
                        pa9Var2.O(i11 - 1, si5Var.V);
                        sa9Var.setAnimation(pa9Var2);
                        pa9Var2.I(i10);
                        sa9Var.d();
                        return;
                    case 2:
                        si5Var.a(true, true);
                        return;
                    case 3:
                        si5Var.e0 = false;
                        si5Var.a(true, true);
                        si5Var.a.c(0.0d);
                        si5Var.d0 = false;
                        return;
                    default:
                        si5Var.a(true, true);
                        return;
                }
            }
        };
        this.c0 = new Runnable(this) {
            public final si5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                si5 si5Var = this.b;
                switch (b) {
                    case 0:
                        si5Var.n.O(0, null);
                        pa9 pa9Var = si5Var.h;
                        pa9Var.O(0, null);
                        si5Var.f.setAnimation(pa9Var);
                        return;
                    case 1:
                        sa9 sa9Var = si5Var.f;
                        pa9 pa9Var2 = si5Var.n;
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
                        pa9Var2.L(i11);
                        pa9Var2.O(i11 - 1, si5Var.V);
                        sa9Var.setAnimation(pa9Var2);
                        pa9Var2.I(i10);
                        sa9Var.d();
                        return;
                    case 2:
                        si5Var.a(true, true);
                        return;
                    case 3:
                        si5Var.e0 = false;
                        si5Var.a(true, true);
                        si5Var.a.c(0.0d);
                        si5Var.d0 = false;
                        return;
                    default:
                        si5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final si5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                si5 si5Var = this.b;
                switch (b) {
                    case 0:
                        si5Var.n.O(0, null);
                        pa9 pa9Var = si5Var.h;
                        pa9Var.O(0, null);
                        si5Var.f.setAnimation(pa9Var);
                        return;
                    case 1:
                        sa9 sa9Var = si5Var.f;
                        pa9 pa9Var2 = si5Var.n;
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
                        pa9Var2.L(i11);
                        pa9Var2.O(i11 - 1, si5Var.V);
                        sa9Var.setAnimation(pa9Var2);
                        pa9Var2.I(i10);
                        sa9Var.d();
                        return;
                    case 2:
                        si5Var.a(true, true);
                        return;
                    case 3:
                        si5Var.e0 = false;
                        si5Var.a(true, true);
                        si5Var.a.c(0.0d);
                        si5Var.d0 = false;
                        return;
                    default:
                        si5Var.a(true, true);
                        return;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(aje.v0(null, aje.Pg, false));
        this.H = new sd0((wie) null);
        setClipChildren(false);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(24.0f));
        boolean z = ki6.a0;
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
        addView(cg0Var, nqh.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        oi5 oi5Var = new oi5(this, context);
        this.y = oi5Var;
        oi5Var.setSize(nm.M(26.0f));
        oi5Var.setProgressColor(-1);
        oi5Var.setNoProgress(false);
        boolean z2 = ki6.a0;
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
        addView(oi5Var, nqh.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        nm.Y3(oi5Var, false, 1.0f, true, false);
        hua huaVar = new hua(context);
        this.c = huaVar;
        cke.W(huaVar, aje.Wg, null);
        huaVar.setTypeface(nm.o());
        huaVar.setTextSize(16);
        huaVar.setDrawablePadding(nm.M(6.0f));
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        huaVar.setGravity(i3 | 48);
        boolean z3 = ki6.a0;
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
        addView(huaVar, nqh.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new an(nm.M(20.0f), 9, huaVar, false);
        this.s = new an(nm.M(20.0f), 9, huaVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232842);
        this.g0 = drawable;
        cke.x(this, drawable, aje.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            hua[] huaVarArr = this.d;
            if (i13 >= huaVarArr.length) {
                break;
            }
            huaVarArr[i13] = new pi5(this, context, i13);
            this.d[i13].setTextSize(15);
            hua huaVar2 = this.d[i13];
            if (ki6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            huaVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                cke.W(this.d[i13], aje.ah, null);
                hua huaVar3 = this.d[i13];
                boolean z4 = ki6.a0;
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
                addView(huaVar3, nqh.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    cke.W(this.d[i13], aje.Yg, null);
                    this.d[i13].k(ki6.M0(2131748516, null));
                } else if (i13 == 1) {
                    cke.W(this.d[i13], aje.Zg, null);
                    this.d[i13].k(ki6.M0(2131744798, null));
                    this.d[i13].setDrawablePadding(nm.M(2.0f));
                } else if (i13 == 2) {
                    cke.W(this.d[i13], aje.bh, null);
                    this.d[i13].k(ki6.M0(2131742802, null));
                } else if (i13 == 3) {
                    cke.W(this.d[i13], aje.Yg, null);
                    this.d[i13].k(ki6.M0(2131742296, null));
                }
                hua huaVar4 = this.d[i13];
                boolean z5 = ki6.a0;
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
                addView(huaVar4, nqh.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        hua huaVar5 = new hua(context);
        this.e = huaVar5;
        huaVar5.setMaxLines(3);
        huaVar5.setTextSize(15);
        cke.W(huaVar5, aje.ah, null);
        huaVar5.setVisibility(8);
        if (ki6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(huaVar5, nqh.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        pa9 pa9Var = new pa9(2131624350, nm.M(34.0f), nm.M(32.0f), true, null);
        this.h = pa9Var;
        this.n = new pa9(2131624060, nm.M(34.0f), nm.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(pa9Var);
        wu9 d0 = aje.d0(aje.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(d0);
        imageView.setImportantForAccessibility(2);
        if (ki6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, nqh.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new s35(this, (byte) 8));
        this.a = new ri5(nm.M(26.0f), nm.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        hua[] huaVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            huaVarArr = this.d;
            if (i4 >= huaVarArr.length) {
                break;
            }
            hua huaVar = huaVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            huaVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < huaVarArr.length) {
                hua huaVar2 = huaVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = nm.M(-2.0f);
                }
                huaVar2.setTranslationY(M2);
                hua huaVar3 = huaVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                huaVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < huaVarArr.length) {
            hua huaVar4 = huaVarArr[i3];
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
            huaVar4.setTranslationY(M);
            hua huaVar5 = huaVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            huaVar5.setAlpha(f2);
            i3++;
        }
    }

    public final boolean c() {
        long j = this.U;
        if (j > 0) {
            qzc qzcVar = this.K;
            if (qzcVar == null || qzcVar.id != j) {
                return false;
            }
            return true;
        }
        tub tubVar = this.L;
        if (tubVar == null || tubVar.id != (-j)) {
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
            if (ki6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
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
        ri5 ri5Var = this.a;
        ri5Var.f();
        if (this.i0 == 0.0f) {
            ri5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        cg0Var.setScaleX(ri5Var.b());
        cg0Var.setScaleY(ri5Var.b());
        float b = ri5Var.b();
        oi5 oi5Var = this.y;
        oi5Var.setScaleX(b);
        oi5Var.setScaleY(ri5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.j5 r17, defpackage.d1c r18, defpackage.ne2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si5.e(j5, d1c, ne2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = aje.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            sa9 sa9Var = this.f;
            sa9Var.setColorFilter(porterDuffColorFilter);
            aje.G1(sa9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public cg0 getAvatarImageView() {
        return this.b;
    }

    public ri5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        hua huaVar = this.e;
        if (TextUtils.isEmpty(huaVar.getText()) || !this.f0) {
            huaVar = this.d[4];
        }
        if (huaVar.getLineCount() > 1) {
            return nm.M(8.0f) + huaVar.getTop() + huaVar.getTextHeight();
        }
        return getMeasuredHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public d1c getParticipant() {
        return this.J;
    }

    public long getPeerId() {
        d1c d1cVar = this.J;
        if (d1cVar == null) {
            return 0L;
        }
        return xa7.G1(d1cVar.peer);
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
            d1c d1cVar = this.J;
            if (d1cVar.muted && !d1cVar.can_self_unmute) {
                i = 2131742675;
            } else {
                i = 2131742738;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ki6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        hua[] huaVarArr = this.d;
        if (z) {
            huaVarArr[4].setTranslationY(0.0f);
        } else {
            huaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        ri5 ri5Var = this.a;
        if (i > 0) {
            boolean z = this.d0;
            ni5 ni5Var = this.c0;
            if (z) {
                nm.r(ni5Var);
            }
            if (!this.e0) {
                this.e0 = true;
                a(true, false);
            }
            ri5Var.c(d);
            nm.i3(ni5Var, 500L);
            this.d0 = true;
            return;
        }
        ri5Var.c(0.0d);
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
        if (ki6.a0) {
            i = nm.M(53.0f);
        } else {
            i = -nm.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        hua huaVar = this.e;
        float f2 = 0.0f;
        hua[] huaVarArr = this.d;
        if (c && f > 0.0f) {
            if (ki6.a0) {
                M2 = -nm.M(53.0f);
            } else {
                M2 = nm.M(53.0f);
            }
            float f3 = 1.0f - f;
            huaVar.setTranslationX(M2 * f3);
            huaVar.setVisibility(0);
            huaVar.setAlpha(f);
            huaVarArr[4].setAlpha(f3);
            hua huaVar2 = huaVarArr[4];
            boolean z2 = ki6.a0;
            int M3 = nm.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            huaVar2.setTranslationX(M3 * f);
        } else {
            huaVar.setVisibility(8);
            for (int i3 = 0; i3 < huaVarArr.length; i3++) {
                if (!TextUtils.isEmpty(huaVarArr[4].getText()) && huaVarArr[4].getLineCount() > 1) {
                    hua huaVar3 = huaVarArr[i3];
                    int M4 = nm.M(92.0f);
                    if (ki6.a0) {
                        M = nm.M(48.0f);
                    } else {
                        M = nm.M(53.0f);
                    }
                    huaVar3.h(M4, M);
                    huaVarArr[i3].setFullAlpha(f);
                    huaVarArr[i3].setTranslationX(0.0f);
                    huaVarArr[i3].invalidate();
                } else {
                    hua huaVar4 = huaVarArr[i3];
                    if (ki6.a0) {
                        i2 = nm.M(53.0f);
                    } else {
                        i2 = -nm.M(53.0f);
                    }
                    huaVar4.setTranslationX(i2 * f);
                    huaVarArr[i3].h(0, 0);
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
        sa9 sa9Var = this.f;
        sa9Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        sa9Var.setScaleX(f5);
        sa9Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        hua huaVar;
        hua[] huaVarArr;
        hua huaVar2;
        try {
            this.M.setColor(aje.v0(null, aje.Pg, false));
            int i = this.j0;
            if (i >= 0 && (huaVar = this.e) != null && (huaVarArr = this.d) != null && i < huaVarArr.length && (huaVar2 = huaVarArr[i]) != null) {
                cke.a0(huaVar2);
                huaVar.setTextColor(huaVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(si5 si5Var) {
    }
}
