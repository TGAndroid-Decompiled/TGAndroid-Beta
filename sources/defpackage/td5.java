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
public class td5 extends FrameLayout implements tqb {
    public final rc0 E;
    public be2 F;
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
    public final od5 S;
    public final od5 T;
    public int U;
    public final od5 V;
    public final od5 W;
    public final sd5 a;
    public boolean a0;
    public final df0 b;
    public boolean b0;
    public final yoa c;
    public boolean c0;
    public final yoa[] d;
    public final Drawable d0;
    public final yoa e;
    public AnimatorSet e0;
    public final t49 f;
    public float f0;
    public int g0;
    public final q49 h;
    public final q49 n;
    public final um r;
    public final um s;
    public di5 w;
    public Drawable x;
    public final pd5 y;

    public td5(Context context) {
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
        this.d = new yoa[5];
        this.S = new Runnable(this) {
            public final td5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                td5 td5Var = this.b;
                switch (b) {
                    case 0:
                        td5Var.n.N(0, null);
                        q49 q49Var = td5Var.h;
                        q49Var.N(0, null);
                        td5Var.f.setAnimation(q49Var);
                        return;
                    case 1:
                        t49 t49Var = td5Var.f;
                        q49 q49Var2 = td5Var.n;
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
                        q49Var2.K(i11);
                        q49Var2.N(i11 - 1, td5Var.S);
                        t49Var.setAnimation(q49Var2);
                        q49Var2.H(i10);
                        t49Var.d();
                        return;
                    case 2:
                        td5Var.a(true, true);
                        return;
                    case 3:
                        td5Var.b0 = false;
                        td5Var.a(true, true);
                        td5Var.a.c(0.0d);
                        td5Var.a0 = false;
                        return;
                    default:
                        td5Var.a(true, true);
                        return;
                }
            }
        };
        this.T = new Runnable(this) {
            public final td5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                td5 td5Var = this.b;
                switch (b) {
                    case 0:
                        td5Var.n.N(0, null);
                        q49 q49Var = td5Var.h;
                        q49Var.N(0, null);
                        td5Var.f.setAnimation(q49Var);
                        return;
                    case 1:
                        t49 t49Var = td5Var.f;
                        q49 q49Var2 = td5Var.n;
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
                        q49Var2.K(i11);
                        q49Var2.N(i11 - 1, td5Var.S);
                        t49Var.setAnimation(q49Var2);
                        q49Var2.H(i10);
                        t49Var.d();
                        return;
                    case 2:
                        td5Var.a(true, true);
                        return;
                    case 3:
                        td5Var.b0 = false;
                        td5Var.a(true, true);
                        td5Var.a.c(0.0d);
                        td5Var.a0 = false;
                        return;
                    default:
                        td5Var.a(true, true);
                        return;
                }
            }
        };
        this.U = brb.ih;
        this.V = new Runnable(this) {
            public final td5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                td5 td5Var = this.b;
                switch (b) {
                    case 0:
                        td5Var.n.N(0, null);
                        q49 q49Var = td5Var.h;
                        q49Var.N(0, null);
                        td5Var.f.setAnimation(q49Var);
                        return;
                    case 1:
                        t49 t49Var = td5Var.f;
                        q49 q49Var2 = td5Var.n;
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
                        q49Var2.K(i11);
                        q49Var2.N(i11 - 1, td5Var.S);
                        t49Var.setAnimation(q49Var2);
                        q49Var2.H(i10);
                        t49Var.d();
                        return;
                    case 2:
                        td5Var.a(true, true);
                        return;
                    case 3:
                        td5Var.b0 = false;
                        td5Var.a(true, true);
                        td5Var.a.c(0.0d);
                        td5Var.a0 = false;
                        return;
                    default:
                        td5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final td5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                td5 td5Var = this.b;
                switch (b) {
                    case 0:
                        td5Var.n.N(0, null);
                        q49 q49Var = td5Var.h;
                        q49Var.N(0, null);
                        td5Var.f.setAnimation(q49Var);
                        return;
                    case 1:
                        t49 t49Var = td5Var.f;
                        q49 q49Var2 = td5Var.n;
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
                        q49Var2.K(i11);
                        q49Var2.N(i11 - 1, td5Var.S);
                        t49Var.setAnimation(q49Var2);
                        q49Var2.H(i10);
                        t49Var.d();
                        return;
                    case 2:
                        td5Var.a(true, true);
                        return;
                    case 3:
                        td5Var.b0 = false;
                        td5Var.a(true, true);
                        td5Var.a.c(0.0d);
                        td5Var.a0 = false;
                        return;
                    default:
                        td5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final td5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                td5 td5Var = this.b;
                switch (b) {
                    case 0:
                        td5Var.n.N(0, null);
                        q49 q49Var = td5Var.h;
                        q49Var.N(0, null);
                        td5Var.f.setAnimation(q49Var);
                        return;
                    case 1:
                        t49 t49Var = td5Var.f;
                        q49 q49Var2 = td5Var.n;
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
                        q49Var2.K(i11);
                        q49Var2.N(i11 - 1, td5Var.S);
                        t49Var.setAnimation(q49Var2);
                        q49Var2.H(i10);
                        t49Var.d();
                        return;
                    case 2:
                        td5Var.a(true, true);
                        return;
                    case 3:
                        td5Var.b0 = false;
                        td5Var.a(true, true);
                        td5Var.a.c(0.0d);
                        td5Var.a0 = false;
                        return;
                    default:
                        td5Var.a(true, true);
                        return;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(brb.w0(null, brb.Xg, false));
        this.E = new rc0((wqb) null);
        setClipChildren(false);
        df0 df0Var = new df0(context);
        this.b = df0Var;
        df0Var.setRoundRadius(hm.L(24.0f));
        boolean z = nd6.a0;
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
        addView(df0Var, dve.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        pd5 pd5Var = new pd5(this, context);
        this.y = pd5Var;
        pd5Var.setSize(hm.L(26.0f));
        pd5Var.setProgressColor(-1);
        pd5Var.setNoProgress(false);
        boolean z2 = nd6.a0;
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
        addView(pd5Var, dve.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        hm.T3(pd5Var, false, 1.0f, true, false);
        yoa yoaVar = new yoa(context);
        this.c = yoaVar;
        asb.W(yoaVar, brb.eh, null);
        yoaVar.setTypeface(hm.o());
        yoaVar.setTextSize(16);
        yoaVar.setDrawablePadding(hm.L(6.0f));
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        yoaVar.setGravity(i3 | 48);
        boolean z3 = nd6.a0;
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
        addView(yoaVar, dve.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new um(hm.L(20.0f), 9, yoaVar, false);
        this.s = new um(hm.L(20.0f), 9, yoaVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232827);
        this.d0 = drawable;
        asb.x(this, drawable, brb.hh, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            yoa[] yoaVarArr = this.d;
            if (i13 >= yoaVarArr.length) {
                break;
            }
            yoaVarArr[i13] = new qd5(this, context, i13);
            this.d[i13].setTextSize(15);
            yoa yoaVar2 = this.d[i13];
            if (nd6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            yoaVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                asb.W(this.d[i13], brb.ih, null);
                yoa yoaVar3 = this.d[i13];
                boolean z4 = nd6.a0;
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
                addView(yoaVar3, dve.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    asb.W(this.d[i13], brb.gh, null);
                    this.d[i13].k(nd6.M0(2131748599, null));
                } else if (i13 == 1) {
                    asb.W(this.d[i13], brb.hh, null);
                    this.d[i13].k(nd6.M0(2131744967, null));
                    this.d[i13].setDrawablePadding(hm.L(2.0f));
                } else if (i13 == 2) {
                    asb.W(this.d[i13], brb.jh, null);
                    this.d[i13].k(nd6.M0(2131742977, null));
                } else if (i13 == 3) {
                    asb.W(this.d[i13], brb.gh, null);
                    this.d[i13].k(nd6.M0(2131742549, null));
                }
                yoa yoaVar4 = this.d[i13];
                boolean z5 = nd6.a0;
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
                addView(yoaVar4, dve.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        yoa yoaVar5 = new yoa(context);
        this.e = yoaVar5;
        yoaVar5.setMaxLines(3);
        yoaVar5.setTextSize(15);
        asb.W(yoaVar5, brb.ih, null);
        yoaVar5.setVisibility(8);
        if (nd6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(yoaVar5, dve.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        q49 q49Var = new q49(2131624330, hm.L(34.0f), hm.L(32.0f), true, null);
        this.h = q49Var;
        this.n = new q49(2131624044, hm.L(34.0f), hm.L(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(q49Var);
        hg0 f0 = brb.f0(brb.w0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(f0);
        imageView.setImportantForAccessibility(2);
        if (nd6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, dve.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new fc5(this, (byte) 4));
        this.a = new sd5(hm.L(26.0f), hm.L(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        yoa[] yoaVarArr;
        float f;
        float L;
        float f2;
        float L2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            yoaVarArr = this.d;
            if (i4 >= yoaVarArr.length) {
                break;
            }
            yoa yoaVar = yoaVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            yoaVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < yoaVarArr.length) {
                yoa yoaVar2 = yoaVarArr[i3];
                if (i3 == i) {
                    L2 = 0.0f;
                } else {
                    L2 = hm.L(-2.0f);
                }
                yoaVar2.setTranslationY(L2);
                yoa yoaVar3 = yoaVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                yoaVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < yoaVarArr.length) {
            yoa yoaVar4 = yoaVarArr[i3];
            if (i3 == i) {
                L = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                L = hm.L(f);
            }
            yoaVar4.setTranslationY(L);
            yoa yoaVar5 = yoaVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            yoaVar5.setAlpha(f2);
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
        float L;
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
            if (nd6.a0) {
                L = 0.0f;
            } else {
                L = hm.L(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i = hm.L(68.0f);
            } else {
                i = 0;
            }
            float f2 = L;
            canvas2 = canvas;
            canvas2.drawLine(f2, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        df0 df0Var = this.b;
        int measuredWidth2 = (df0Var.getMeasuredWidth() / 2) + df0Var.getLeft();
        int measuredHeight2 = (df0Var.getMeasuredHeight() / 2) + df0Var.getTop();
        sd5 sd5Var = this.a;
        sd5Var.f();
        if (this.f0 == 0.0f) {
            sd5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        df0Var.setScaleX(sd5Var.b());
        df0Var.setScaleY(sd5Var.b());
        float b = sd5Var.b();
        pd5 pd5Var = this.y;
        pd5Var.setScaleX(b);
        pd5Var.setScaleY(sd5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.be2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, be2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = brb.w0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            t49 t49Var = this.f;
            t49Var.setColorFilter(porterDuffColorFilter);
            brb.F1(t49Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public df0 getAvatarImageView() {
        return this.b;
    }

    public sd5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        yoa yoaVar = this.e;
        if (TextUtils.isEmpty(yoaVar.getText()) || !this.c0) {
            yoaVar = this.d[4];
        }
        if (yoaVar.getLineCount() > 1) {
            return hm.L(8.0f) + yoaVar.getTop() + yoaVar.getTextHeight();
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
        return s67.B1(groupCallParticipant.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        um umVar = this.s;
        if (umVar != null) {
            umVar.a();
        }
        um umVar2 = this.r;
        if (umVar2 != null) {
            umVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            hm.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        um umVar = this.s;
        if (umVar != null) {
            umVar.b();
        }
        um umVar2 = this.r;
        if (umVar2 != null) {
            umVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            if (groupCallParticipant.muted && !groupCallParticipant.can_self_unmute) {
                i = 2131742850;
            } else {
                i = 2131742913;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, nd6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        yoa[] yoaVarArr = this.d;
        if (z) {
            yoaVarArr[4].setTranslationY(0.0f);
        } else {
            yoaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        sd5 sd5Var = this.a;
        if (i > 0) {
            boolean z = this.a0;
            od5 od5Var = this.W;
            if (z) {
                hm.r(od5Var);
            }
            if (!this.b0) {
                this.b0 = true;
                a(true, false);
            }
            sd5Var.c(d);
            hm.d3(od5Var, 500L);
            this.a0 = true;
            return;
        }
        sd5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        df0 df0Var = this.b;
        if (df0Var.getImageReceiver().R0 != z) {
            df0Var.getImageReceiver().v0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        int i;
        int i2;
        int L;
        int L2;
        this.f0 = f;
        if (nd6.a0) {
            i = hm.L(53.0f);
        } else {
            i = -hm.L(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        yoa yoaVar = this.e;
        float f2 = 0.0f;
        yoa[] yoaVarArr = this.d;
        if (c && f > 0.0f) {
            if (nd6.a0) {
                L2 = -hm.L(53.0f);
            } else {
                L2 = hm.L(53.0f);
            }
            float f3 = 1.0f - f;
            yoaVar.setTranslationX(L2 * f3);
            yoaVar.setVisibility(0);
            yoaVar.setAlpha(f);
            yoaVarArr[4].setAlpha(f3);
            yoa yoaVar2 = yoaVarArr[4];
            boolean z2 = nd6.a0;
            int L3 = hm.L(53.0f);
            if (!z2) {
                L3 = -L3;
            }
            yoaVar2.setTranslationX(L3 * f);
        } else {
            yoaVar.setVisibility(8);
            for (int i3 = 0; i3 < yoaVarArr.length; i3++) {
                if (!TextUtils.isEmpty(yoaVarArr[4].getText()) && yoaVarArr[4].getLineCount() > 1) {
                    yoa yoaVar3 = yoaVarArr[i3];
                    int L4 = hm.L(92.0f);
                    if (nd6.a0) {
                        L = hm.L(48.0f);
                    } else {
                        L = hm.L(53.0f);
                    }
                    yoaVar3.h(L4, L);
                    yoaVarArr[i3].setFullAlpha(f);
                    yoaVarArr[i3].setTranslationX(0.0f);
                    yoaVarArr[i3].invalidate();
                } else {
                    yoa yoaVar4 = yoaVarArr[i3];
                    if (nd6.a0) {
                        i2 = hm.L(53.0f);
                    } else {
                        i2 = -hm.L(53.0f);
                    }
                    yoaVar4.setTranslationX(i2 * f);
                    yoaVarArr[i3].h(0, 0);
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
        t49 t49Var = this.f;
        t49Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        t49Var.setScaleX(f5);
        t49Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        yoa yoaVar;
        yoa[] yoaVarArr;
        yoa yoaVar2;
        try {
            this.J.setColor(brb.w0(null, brb.Xg, false));
            int i = this.g0;
            if (i >= 0 && (yoaVar = this.e) != null && (yoaVarArr = this.d) != null && i < yoaVarArr.length && (yoaVar2 = yoaVarArr[i]) != null) {
                asb.a0(yoaVar2);
                yoaVar.setTextColor(yoaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(td5 td5Var) {
    }
}
