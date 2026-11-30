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
public class be5 extends FrameLayout implements qrb {
    public final rb0 E;
    public ed2 F;
    public TLRPC.GroupCallParticipant G;
    public TLRPC.User H;
    public TLRPC.Chat I;
    public final Paint J;
    public boolean K;
    public boolean L;
    public int M;
    public k5 N;
    public boolean O;
    public boolean P;
    public byte Q;
    public long R;
    public final wd5 S;
    public final wd5 T;
    public int U;
    public final wd5 V;
    public final wd5 W;
    public final ae5 a;
    public boolean a0;
    public final de0 b;
    public boolean b0;
    public final xpa c;
    public boolean c0;
    public final xpa[] d;
    public final Drawable d0;
    public final xpa e;
    public AnimatorSet e0;
    public final s59 f;
    public float f0;
    public int g0;
    public final p59 h;
    public final p59 n;
    public final ul r;
    public final ul s;
    public mi5 w;
    public Drawable x;
    public final xd5 y;

    public be5(Context context) {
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
        this.d = new xpa[5];
        this.S = new Runnable(this) {
            public final be5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                be5 be5Var = this.b;
                switch (b) {
                    case 0:
                        be5Var.n.N(0, null);
                        p59 p59Var = be5Var.h;
                        p59Var.N(0, null);
                        be5Var.f.setAnimation(p59Var);
                        return;
                    case 1:
                        s59 s59Var = be5Var.f;
                        p59 p59Var2 = be5Var.n;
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
                        p59Var2.K(i11);
                        p59Var2.N(i11 - 1, be5Var.S);
                        s59Var.setAnimation(p59Var2);
                        p59Var2.H(i10);
                        s59Var.d();
                        return;
                    case 2:
                        be5Var.a(true, true);
                        return;
                    case 3:
                        be5Var.b0 = false;
                        be5Var.a(true, true);
                        be5Var.a.c(0.0d);
                        be5Var.a0 = false;
                        return;
                    default:
                        be5Var.a(true, true);
                        return;
                }
            }
        };
        this.T = new Runnable(this) {
            public final be5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                be5 be5Var = this.b;
                switch (b) {
                    case 0:
                        be5Var.n.N(0, null);
                        p59 p59Var = be5Var.h;
                        p59Var.N(0, null);
                        be5Var.f.setAnimation(p59Var);
                        return;
                    case 1:
                        s59 s59Var = be5Var.f;
                        p59 p59Var2 = be5Var.n;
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
                        p59Var2.K(i11);
                        p59Var2.N(i11 - 1, be5Var.S);
                        s59Var.setAnimation(p59Var2);
                        p59Var2.H(i10);
                        s59Var.d();
                        return;
                    case 2:
                        be5Var.a(true, true);
                        return;
                    case 3:
                        be5Var.b0 = false;
                        be5Var.a(true, true);
                        be5Var.a.c(0.0d);
                        be5Var.a0 = false;
                        return;
                    default:
                        be5Var.a(true, true);
                        return;
                }
            }
        };
        this.U = xrb.ih;
        this.V = new Runnable(this) {
            public final be5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                be5 be5Var = this.b;
                switch (b) {
                    case 0:
                        be5Var.n.N(0, null);
                        p59 p59Var = be5Var.h;
                        p59Var.N(0, null);
                        be5Var.f.setAnimation(p59Var);
                        return;
                    case 1:
                        s59 s59Var = be5Var.f;
                        p59 p59Var2 = be5Var.n;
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
                        p59Var2.K(i11);
                        p59Var2.N(i11 - 1, be5Var.S);
                        s59Var.setAnimation(p59Var2);
                        p59Var2.H(i10);
                        s59Var.d();
                        return;
                    case 2:
                        be5Var.a(true, true);
                        return;
                    case 3:
                        be5Var.b0 = false;
                        be5Var.a(true, true);
                        be5Var.a.c(0.0d);
                        be5Var.a0 = false;
                        return;
                    default:
                        be5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final be5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                be5 be5Var = this.b;
                switch (b) {
                    case 0:
                        be5Var.n.N(0, null);
                        p59 p59Var = be5Var.h;
                        p59Var.N(0, null);
                        be5Var.f.setAnimation(p59Var);
                        return;
                    case 1:
                        s59 s59Var = be5Var.f;
                        p59 p59Var2 = be5Var.n;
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
                        p59Var2.K(i11);
                        p59Var2.N(i11 - 1, be5Var.S);
                        s59Var.setAnimation(p59Var2);
                        p59Var2.H(i10);
                        s59Var.d();
                        return;
                    case 2:
                        be5Var.a(true, true);
                        return;
                    case 3:
                        be5Var.b0 = false;
                        be5Var.a(true, true);
                        be5Var.a.c(0.0d);
                        be5Var.a0 = false;
                        return;
                    default:
                        be5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final be5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                be5 be5Var = this.b;
                switch (b) {
                    case 0:
                        be5Var.n.N(0, null);
                        p59 p59Var = be5Var.h;
                        p59Var.N(0, null);
                        be5Var.f.setAnimation(p59Var);
                        return;
                    case 1:
                        s59 s59Var = be5Var.f;
                        p59 p59Var2 = be5Var.n;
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
                        p59Var2.K(i11);
                        p59Var2.N(i11 - 1, be5Var.S);
                        s59Var.setAnimation(p59Var2);
                        p59Var2.H(i10);
                        s59Var.d();
                        return;
                    case 2:
                        be5Var.a(true, true);
                        return;
                    case 3:
                        be5Var.b0 = false;
                        be5Var.a(true, true);
                        be5Var.a.c(0.0d);
                        be5Var.a0 = false;
                        return;
                    default:
                        be5Var.a(true, true);
                        return;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(xrb.w0(null, xrb.Xg, false));
        this.E = new rb0((trb) null);
        setClipChildren(false);
        de0 de0Var = new de0(context);
        this.b = de0Var;
        de0Var.setRoundRadius(hl.M(24.0f));
        boolean z = xd6.a0;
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
        addView(de0Var, rwe.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        xd5 xd5Var = new xd5(this, context);
        this.y = xd5Var;
        xd5Var.setSize(hl.M(26.0f));
        xd5Var.setProgressColor(-1);
        xd5Var.setNoProgress(false);
        boolean z2 = xd6.a0;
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
        addView(xd5Var, rwe.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        hl.U3(xd5Var, false, 1.0f, true, false);
        xpa xpaVar = new xpa(context);
        this.c = xpaVar;
        vsb.W(xpaVar, xrb.eh, null);
        xpaVar.setTypeface(hl.o());
        xpaVar.setTextSize(16);
        xpaVar.setDrawablePadding(hl.M(6.0f));
        if (xd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        xpaVar.setGravity(i3 | 48);
        boolean z3 = xd6.a0;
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
        addView(xpaVar, rwe.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new ul(hl.M(20.0f), 9, xpaVar, false);
        this.s = new ul(hl.M(20.0f), 9, xpaVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232829);
        this.d0 = drawable;
        vsb.x(this, drawable, xrb.hh, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            xpa[] xpaVarArr = this.d;
            if (i13 >= xpaVarArr.length) {
                break;
            }
            xpaVarArr[i13] = new yd5(this, context, i13);
            this.d[i13].setTextSize(15);
            xpa xpaVar2 = this.d[i13];
            if (xd6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            xpaVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                vsb.W(this.d[i13], xrb.ih, null);
                xpa xpaVar3 = this.d[i13];
                boolean z4 = xd6.a0;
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
                addView(xpaVar3, rwe.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    vsb.W(this.d[i13], xrb.gh, null);
                    this.d[i13].k(xd6.M0(2131748623, null));
                } else if (i13 == 1) {
                    vsb.W(this.d[i13], xrb.hh, null);
                    this.d[i13].k(xd6.M0(2131744991, null));
                    this.d[i13].setDrawablePadding(hl.M(2.0f));
                } else if (i13 == 2) {
                    vsb.W(this.d[i13], xrb.jh, null);
                    this.d[i13].k(xd6.M0(2131743001, null));
                } else if (i13 == 3) {
                    vsb.W(this.d[i13], xrb.gh, null);
                    this.d[i13].k(xd6.M0(2131742500, null));
                }
                xpa xpaVar4 = this.d[i13];
                boolean z5 = xd6.a0;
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
                addView(xpaVar4, rwe.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        xpa xpaVar5 = new xpa(context);
        this.e = xpaVar5;
        xpaVar5.setMaxLines(3);
        xpaVar5.setTextSize(15);
        vsb.W(xpaVar5, xrb.ih, null);
        xpaVar5.setVisibility(8);
        if (xd6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(xpaVar5, rwe.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        p59 p59Var = new p59(2131624332, hl.M(34.0f), hl.M(32.0f), true, null);
        this.h = p59Var;
        this.n = new p59(2131624044, hl.M(34.0f), hl.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(p59Var);
        hf0 f0 = xrb.f0(xrb.w0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(f0);
        imageView.setImportantForAccessibility(2);
        if (xd6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, rwe.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new uc5(this, (byte) 3));
        this.a = new ae5(hl.M(26.0f), hl.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        xpa[] xpaVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            xpaVarArr = this.d;
            if (i4 >= xpaVarArr.length) {
                break;
            }
            xpa xpaVar = xpaVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            xpaVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < xpaVarArr.length) {
                xpa xpaVar2 = xpaVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = hl.M(-2.0f);
                }
                xpaVar2.setTranslationY(M2);
                xpa xpaVar3 = xpaVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                xpaVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < xpaVarArr.length) {
            xpa xpaVar4 = xpaVarArr[i3];
            if (i3 == i) {
                M = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                M = hl.M(f);
            }
            xpaVar4.setTranslationY(M);
            xpa xpaVar5 = xpaVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            xpaVar5.setAlpha(f2);
            i3++;
        }
    }

    public final boolean c() {
        long j = this.R;
        if (j > 0) {
            TLRPC.User user = this.H;
            if (user == null || user.id != j) {
                return false;
            }
            return true;
        }
        TLRPC.Chat chat = this.I;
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
        if (this.O) {
            Paint paint = this.J;
            int alpha = paint.getAlpha();
            float f = this.f0;
            if (f != 0.0f) {
                paint.setAlpha((int) ((1.0f - f) * alpha));
            } else {
                paint.setAlpha((int) ((1.0f - this.d[4].getFullAlpha()) * alpha));
            }
            if (xd6.a0) {
                M = 0.0f;
            } else {
                M = hl.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                i = hl.M(68.0f);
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
        de0 de0Var = this.b;
        int measuredWidth2 = (de0Var.getMeasuredWidth() / 2) + de0Var.getLeft();
        int measuredHeight2 = (de0Var.getMeasuredHeight() / 2) + de0Var.getTop();
        ae5 ae5Var = this.a;
        ae5Var.f();
        if (this.f0 == 0.0f) {
            ae5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        de0Var.setScaleX(ae5Var.b());
        de0Var.setScaleY(ae5Var.b());
        float b = ae5Var.b();
        xd5 xd5Var = this.y;
        xd5Var.setScaleX(b);
        xd5Var.setScaleY(ae5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.ed2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, ed2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = xrb.w0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            s59 s59Var = this.f;
            s59Var.setColorFilter(porterDuffColorFilter);
            xrb.F1(s59Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public de0 getAvatarImageView() {
        return this.b;
    }

    public ae5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        xpa xpaVar = this.e;
        if (TextUtils.isEmpty(xpaVar.getText()) || !this.c0) {
            xpaVar = this.d[4];
        }
        if (xpaVar.getLineCount() > 1) {
            return hl.M(8.0f) + xpaVar.getTop() + xpaVar.getTextHeight();
        }
        return getMeasuredHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public TLRPC.GroupCallParticipant getParticipant() {
        return this.G;
    }

    public long getPeerId() {
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        if (groupCallParticipant == null) {
            return 0L;
        }
        return a77.B1(groupCallParticipant.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        ul ulVar = this.s;
        if (ulVar != null) {
            ulVar.a();
        }
        ul ulVar2 = this.r;
        if (ulVar2 != null) {
            ulVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            hl.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ul ulVar = this.s;
        if (ulVar != null) {
            ulVar.b();
        }
        ul ulVar2 = this.r;
        if (ulVar2 != null) {
            ulVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            if (groupCallParticipant.muted && !groupCallParticipant.can_self_unmute) {
                i = 2131742874;
            } else {
                i = 2131742937;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xd6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        xpa[] xpaVarArr = this.d;
        if (z) {
            xpaVarArr[4].setTranslationY(0.0f);
        } else {
            xpaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        ae5 ae5Var = this.a;
        if (i > 0) {
            boolean z = this.a0;
            wd5 wd5Var = this.W;
            if (z) {
                hl.r(wd5Var);
            }
            if (!this.b0) {
                this.b0 = true;
                a(true, false);
            }
            ae5Var.c(d);
            hl.e3(wd5Var, 500L);
            this.a0 = true;
            return;
        }
        ae5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        de0 de0Var = this.b;
        if (de0Var.getImageReceiver().R0 != z) {
            de0Var.getImageReceiver().v0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        int i;
        int i2;
        int M;
        int M2;
        this.f0 = f;
        if (xd6.a0) {
            i = hl.M(53.0f);
        } else {
            i = -hl.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        xpa xpaVar = this.e;
        float f2 = 0.0f;
        xpa[] xpaVarArr = this.d;
        if (c && f > 0.0f) {
            if (xd6.a0) {
                M2 = -hl.M(53.0f);
            } else {
                M2 = hl.M(53.0f);
            }
            float f3 = 1.0f - f;
            xpaVar.setTranslationX(M2 * f3);
            xpaVar.setVisibility(0);
            xpaVar.setAlpha(f);
            xpaVarArr[4].setAlpha(f3);
            xpa xpaVar2 = xpaVarArr[4];
            boolean z2 = xd6.a0;
            int M3 = hl.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            xpaVar2.setTranslationX(M3 * f);
        } else {
            xpaVar.setVisibility(8);
            for (int i3 = 0; i3 < xpaVarArr.length; i3++) {
                if (!TextUtils.isEmpty(xpaVarArr[4].getText()) && xpaVarArr[4].getLineCount() > 1) {
                    xpa xpaVar3 = xpaVarArr[i3];
                    int M4 = hl.M(92.0f);
                    if (xd6.a0) {
                        M = hl.M(48.0f);
                    } else {
                        M = hl.M(53.0f);
                    }
                    xpaVar3.h(M4, M);
                    xpaVarArr[i3].setFullAlpha(f);
                    xpaVarArr[i3].setTranslationX(0.0f);
                    xpaVarArr[i3].invalidate();
                } else {
                    xpa xpaVar4 = xpaVarArr[i3];
                    if (xd6.a0) {
                        i2 = hl.M(53.0f);
                    } else {
                        i2 = -hl.M(53.0f);
                    }
                    xpaVar4.setTranslationX(i2 * f);
                    xpaVarArr[i3].h(0, 0);
                }
            }
        }
        int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i4 == 0) {
            f2 = 1.0f;
        }
        this.b.setAlpha(f2);
        this.a.e(this, (this.b0 && i4 == 0) ? false : false);
        float f4 = 1.0f - f;
        s59 s59Var = this.f;
        s59Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        s59Var.setScaleX(f5);
        s59Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        xpa xpaVar;
        xpa[] xpaVarArr;
        xpa xpaVar2;
        try {
            this.J.setColor(xrb.w0(null, xrb.Xg, false));
            int i = this.g0;
            if (i >= 0 && (xpaVar = this.e) != null && (xpaVarArr = this.d) != null && i < xpaVarArr.length && (xpaVar2 = xpaVarArr[i]) != null) {
                vsb.a0(xpaVar2);
                xpaVar.setTextColor(xpaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(be5 be5Var) {
    }
}
