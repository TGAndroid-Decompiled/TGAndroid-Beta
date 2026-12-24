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
public class mo5 extends FrameLayout implements e8c {
    public final le0 H;
    public fh2 I;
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
    public final ho5 V;
    public final ho5 W;
    public final lo5 a;
    public int a0;
    public final yg0 b;
    public final ho5 b0;
    public final p5b c;
    public final ho5 c0;
    public final p5b[] d;
    public boolean d0;
    public final p5b e;
    public boolean e0;
    public final yj9 f;
    public boolean f0;
    public final Drawable g0;
    public final vj9 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final vj9 n;
    public final pn r;
    public final pn s;
    public vs5 w;
    public Drawable x;
    public final io5 y;

    public mo5(Context context) {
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
        this.d = new p5b[5];
        this.V = new Runnable(this) {
            public final mo5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                mo5 mo5Var = this.b;
                switch (b) {
                    case 0:
                        mo5Var.n.O(0, null);
                        vj9 vj9Var = mo5Var.h;
                        vj9Var.O(0, null);
                        mo5Var.f.setAnimation(vj9Var);
                        return;
                    case 1:
                        yj9 yj9Var = mo5Var.f;
                        vj9 vj9Var2 = mo5Var.n;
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
                        vj9Var2.L(i11);
                        vj9Var2.O(i11 - 1, mo5Var.V);
                        yj9Var.setAnimation(vj9Var2);
                        vj9Var2.I(i10);
                        yj9Var.d();
                        return;
                    case 2:
                        mo5Var.a(true, true);
                        return;
                    case 3:
                        mo5Var.e0 = false;
                        mo5Var.a(true, true);
                        mo5Var.a.c(0.0d);
                        mo5Var.d0 = false;
                        return;
                    default:
                        mo5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final mo5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                mo5 mo5Var = this.b;
                switch (b) {
                    case 0:
                        mo5Var.n.O(0, null);
                        vj9 vj9Var = mo5Var.h;
                        vj9Var.O(0, null);
                        mo5Var.f.setAnimation(vj9Var);
                        return;
                    case 1:
                        yj9 yj9Var = mo5Var.f;
                        vj9 vj9Var2 = mo5Var.n;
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
                        vj9Var2.L(i11);
                        vj9Var2.O(i11 - 1, mo5Var.V);
                        yj9Var.setAnimation(vj9Var2);
                        vj9Var2.I(i10);
                        yj9Var.d();
                        return;
                    case 2:
                        mo5Var.a(true, true);
                        return;
                    case 3:
                        mo5Var.e0 = false;
                        mo5Var.a(true, true);
                        mo5Var.a.c(0.0d);
                        mo5Var.d0 = false;
                        return;
                    default:
                        mo5Var.a(true, true);
                        return;
                }
            }
        };
        this.a0 = l8c.ah;
        this.b0 = new Runnable(this) {
            public final mo5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                mo5 mo5Var = this.b;
                switch (b) {
                    case 0:
                        mo5Var.n.O(0, null);
                        vj9 vj9Var = mo5Var.h;
                        vj9Var.O(0, null);
                        mo5Var.f.setAnimation(vj9Var);
                        return;
                    case 1:
                        yj9 yj9Var = mo5Var.f;
                        vj9 vj9Var2 = mo5Var.n;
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
                        vj9Var2.L(i11);
                        vj9Var2.O(i11 - 1, mo5Var.V);
                        yj9Var.setAnimation(vj9Var2);
                        vj9Var2.I(i10);
                        yj9Var.d();
                        return;
                    case 2:
                        mo5Var.a(true, true);
                        return;
                    case 3:
                        mo5Var.e0 = false;
                        mo5Var.a(true, true);
                        mo5Var.a.c(0.0d);
                        mo5Var.d0 = false;
                        return;
                    default:
                        mo5Var.a(true, true);
                        return;
                }
            }
        };
        this.c0 = new Runnable(this) {
            public final mo5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                mo5 mo5Var = this.b;
                switch (b) {
                    case 0:
                        mo5Var.n.O(0, null);
                        vj9 vj9Var = mo5Var.h;
                        vj9Var.O(0, null);
                        mo5Var.f.setAnimation(vj9Var);
                        return;
                    case 1:
                        yj9 yj9Var = mo5Var.f;
                        vj9 vj9Var2 = mo5Var.n;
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
                        vj9Var2.L(i11);
                        vj9Var2.O(i11 - 1, mo5Var.V);
                        yj9Var.setAnimation(vj9Var2);
                        vj9Var2.I(i10);
                        yj9Var.d();
                        return;
                    case 2:
                        mo5Var.a(true, true);
                        return;
                    case 3:
                        mo5Var.e0 = false;
                        mo5Var.a(true, true);
                        mo5Var.a.c(0.0d);
                        mo5Var.d0 = false;
                        return;
                    default:
                        mo5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final mo5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                mo5 mo5Var = this.b;
                switch (b) {
                    case 0:
                        mo5Var.n.O(0, null);
                        vj9 vj9Var = mo5Var.h;
                        vj9Var.O(0, null);
                        mo5Var.f.setAnimation(vj9Var);
                        return;
                    case 1:
                        yj9 yj9Var = mo5Var.f;
                        vj9 vj9Var2 = mo5Var.n;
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
                        vj9Var2.L(i11);
                        vj9Var2.O(i11 - 1, mo5Var.V);
                        yj9Var.setAnimation(vj9Var2);
                        vj9Var2.I(i10);
                        yj9Var.d();
                        return;
                    case 2:
                        mo5Var.a(true, true);
                        return;
                    case 3:
                        mo5Var.e0 = false;
                        mo5Var.a(true, true);
                        mo5Var.a.c(0.0d);
                        mo5Var.d0 = false;
                        return;
                    default:
                        mo5Var.a(true, true);
                        return;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(l8c.v0(null, l8c.Pg, false));
        this.H = new le0((h8c) null);
        setClipChildren(false);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(24.0f));
        boolean z = xo6.a0;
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
        addView(yg0Var, mgf.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        io5 io5Var = new io5(this, context);
        this.y = io5Var;
        io5Var.setSize(cn.M(26.0f));
        io5Var.setProgressColor(-1);
        io5Var.setNoProgress(false);
        boolean z2 = xo6.a0;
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
        addView(io5Var, mgf.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        cn.X3(io5Var, false, 1.0f, true, false);
        p5b p5bVar = new p5b(context);
        this.c = p5bVar;
        n9c.W(p5bVar, l8c.Wg, null);
        p5bVar.setTypeface(cn.o());
        p5bVar.setTextSize(16);
        p5bVar.setDrawablePadding(cn.M(6.0f));
        if (xo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        p5bVar.setGravity(i3 | 48);
        boolean z3 = xo6.a0;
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
        addView(p5bVar, mgf.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new pn(cn.M(20.0f), 9, p5bVar, false);
        this.s = new pn(cn.M(20.0f), 9, p5bVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232842);
        this.g0 = drawable;
        n9c.x(this, drawable, l8c.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            p5b[] p5bVarArr = this.d;
            if (i13 >= p5bVarArr.length) {
                break;
            }
            p5bVarArr[i13] = new jo5(this, context, i13);
            this.d[i13].setTextSize(15);
            p5b p5bVar2 = this.d[i13];
            if (xo6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            p5bVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                n9c.W(this.d[i13], l8c.ah, null);
                p5b p5bVar3 = this.d[i13];
                boolean z4 = xo6.a0;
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
                addView(p5bVar3, mgf.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    n9c.W(this.d[i13], l8c.Yg, null);
                    this.d[i13].k(xo6.M0(2131748513, null));
                } else if (i13 == 1) {
                    n9c.W(this.d[i13], l8c.Zg, null);
                    this.d[i13].k(xo6.M0(2131744795, null));
                    this.d[i13].setDrawablePadding(cn.M(2.0f));
                } else if (i13 == 2) {
                    n9c.W(this.d[i13], l8c.bh, null);
                    this.d[i13].k(xo6.M0(2131742799, null));
                } else if (i13 == 3) {
                    n9c.W(this.d[i13], l8c.Yg, null);
                    this.d[i13].k(xo6.M0(2131742293, null));
                }
                p5b p5bVar4 = this.d[i13];
                boolean z5 = xo6.a0;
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
                addView(p5bVar4, mgf.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        p5b p5bVar5 = new p5b(context);
        this.e = p5bVar5;
        p5bVar5.setMaxLines(3);
        p5bVar5.setTextSize(15);
        n9c.W(p5bVar5, l8c.ah, null);
        p5bVar5.setVisibility(8);
        if (xo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(p5bVar5, mgf.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        vj9 vj9Var = new vj9(2131624350, cn.M(34.0f), cn.M(32.0f), true, null);
        this.h = vj9Var;
        this.n = new vj9(2131624060, cn.M(34.0f), cn.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(vj9Var);
        l4a d0 = l8c.d0(l8c.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(d0);
        imageView.setImportantForAccessibility(2);
        if (xo6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, mgf.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new e95(this, (byte) 7));
        this.a = new lo5(cn.M(26.0f), cn.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        p5b[] p5bVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            p5bVarArr = this.d;
            if (i4 >= p5bVarArr.length) {
                break;
            }
            p5b p5bVar = p5bVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            p5bVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < p5bVarArr.length) {
                p5b p5bVar2 = p5bVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = cn.M(-2.0f);
                }
                p5bVar2.setTranslationY(M2);
                p5b p5bVar3 = p5bVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                p5bVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < p5bVarArr.length) {
            p5b p5bVar4 = p5bVarArr[i3];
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
            p5bVar4.setTranslationY(M);
            p5b p5bVar5 = p5bVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            p5bVar5.setAlpha(f2);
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
            if (xo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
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
        lo5 lo5Var = this.a;
        lo5Var.f();
        if (this.i0 == 0.0f) {
            lo5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        yg0Var.setScaleX(lo5Var.b());
        yg0Var.setScaleY(lo5Var.b());
        float b = lo5Var.b();
        io5 io5Var = this.y;
        io5Var.setScaleX(b);
        io5Var.setScaleY(lo5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.fh2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, fh2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = l8c.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            yj9 yj9Var = this.f;
            yj9Var.setColorFilter(porterDuffColorFilter);
            l8c.G1(yj9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public yg0 getAvatarImageView() {
        return this.b;
    }

    public lo5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        p5b p5bVar = this.e;
        if (TextUtils.isEmpty(p5bVar.getText()) || !this.f0) {
            p5bVar = this.d[4];
        }
        if (p5bVar.getLineCount() > 1) {
            return cn.M(8.0f) + p5bVar.getTop() + p5bVar.getTextHeight();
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
        return fi7.F1(groupCallParticipant.peer);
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
                i = 2131742672;
            } else {
                i = 2131742735;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xo6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        p5b[] p5bVarArr = this.d;
        if (z) {
            p5bVarArr[4].setTranslationY(0.0f);
        } else {
            p5bVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        lo5 lo5Var = this.a;
        if (i > 0) {
            boolean z = this.d0;
            ho5 ho5Var = this.c0;
            if (z) {
                cn.r(ho5Var);
            }
            if (!this.e0) {
                this.e0 = true;
                a(true, false);
            }
            lo5Var.c(d);
            cn.h3(ho5Var, 500L);
            this.d0 = true;
            return;
        }
        lo5Var.c(0.0d);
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
        if (xo6.a0) {
            i = cn.M(53.0f);
        } else {
            i = -cn.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        p5b p5bVar = this.e;
        float f2 = 0.0f;
        p5b[] p5bVarArr = this.d;
        if (c && f > 0.0f) {
            if (xo6.a0) {
                M2 = -cn.M(53.0f);
            } else {
                M2 = cn.M(53.0f);
            }
            float f3 = 1.0f - f;
            p5bVar.setTranslationX(M2 * f3);
            p5bVar.setVisibility(0);
            p5bVar.setAlpha(f);
            p5bVarArr[4].setAlpha(f3);
            p5b p5bVar2 = p5bVarArr[4];
            boolean z2 = xo6.a0;
            int M3 = cn.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            p5bVar2.setTranslationX(M3 * f);
        } else {
            p5bVar.setVisibility(8);
            for (int i3 = 0; i3 < p5bVarArr.length; i3++) {
                if (!TextUtils.isEmpty(p5bVarArr[4].getText()) && p5bVarArr[4].getLineCount() > 1) {
                    p5b p5bVar3 = p5bVarArr[i3];
                    int M4 = cn.M(92.0f);
                    if (xo6.a0) {
                        M = cn.M(48.0f);
                    } else {
                        M = cn.M(53.0f);
                    }
                    p5bVar3.h(M4, M);
                    p5bVarArr[i3].setFullAlpha(f);
                    p5bVarArr[i3].setTranslationX(0.0f);
                    p5bVarArr[i3].invalidate();
                } else {
                    p5b p5bVar4 = p5bVarArr[i3];
                    if (xo6.a0) {
                        i2 = cn.M(53.0f);
                    } else {
                        i2 = -cn.M(53.0f);
                    }
                    p5bVar4.setTranslationX(i2 * f);
                    p5bVarArr[i3].h(0, 0);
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
        yj9 yj9Var = this.f;
        yj9Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        yj9Var.setScaleX(f5);
        yj9Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        p5b p5bVar;
        p5b[] p5bVarArr;
        p5b p5bVar2;
        try {
            this.M.setColor(l8c.v0(null, l8c.Pg, false));
            int i = this.j0;
            if (i >= 0 && (p5bVar = this.e) != null && (p5bVarArr = this.d) != null && i < p5bVarArr.length && (p5bVar2 = p5bVarArr[i]) != null) {
                n9c.a0(p5bVar2);
                p5bVar.setTextColor(p5bVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(mo5 mo5Var) {
    }
}
