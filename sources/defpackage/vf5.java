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
public class vf5 extends FrameLayout implements ptb {
    public final pc0 E;
    public me2 F;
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
    public final qf5 S;
    public final qf5 T;
    public int U;
    public final qf5 V;
    public final qf5 W;
    public final uf5 a;
    public boolean a0;
    public final bf0 b;
    public boolean b0;
    public final ura c;
    public boolean c0;
    public final ura[] d;
    public final Drawable d0;
    public final ura e;
    public AnimatorSet e0;
    public final o79 f;
    public float f0;
    public int g0;
    public final l79 h;
    public final l79 n;
    public final cm r;
    public final cm s;
    public fk5 w;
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
        this.d = new ura[5];
        this.S = new Runnable(this) {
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
                        l79 l79Var = vf5Var.h;
                        l79Var.O(0, null);
                        vf5Var.f.setAnimation(l79Var);
                        return;
                    case 1:
                        o79 o79Var = vf5Var.f;
                        l79 l79Var2 = vf5Var.n;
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
                        l79Var2.L(i11);
                        l79Var2.O(i11 - 1, vf5Var.S);
                        o79Var.setAnimation(l79Var2);
                        l79Var2.I(i10);
                        o79Var.d();
                        return;
                    case 2:
                        vf5Var.a(true, true);
                        return;
                    case 3:
                        vf5Var.b0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.a0 = false;
                        return;
                    default:
                        vf5Var.a(true, true);
                        return;
                }
            }
        };
        this.T = new Runnable(this) {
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
                        l79 l79Var = vf5Var.h;
                        l79Var.O(0, null);
                        vf5Var.f.setAnimation(l79Var);
                        return;
                    case 1:
                        o79 o79Var = vf5Var.f;
                        l79 l79Var2 = vf5Var.n;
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
                        l79Var2.L(i11);
                        l79Var2.O(i11 - 1, vf5Var.S);
                        o79Var.setAnimation(l79Var2);
                        l79Var2.I(i10);
                        o79Var.d();
                        return;
                    case 2:
                        vf5Var.a(true, true);
                        return;
                    case 3:
                        vf5Var.b0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.a0 = false;
                        return;
                    default:
                        vf5Var.a(true, true);
                        return;
                }
            }
        };
        this.U = wtb.ih;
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
                        l79 l79Var = vf5Var.h;
                        l79Var.O(0, null);
                        vf5Var.f.setAnimation(l79Var);
                        return;
                    case 1:
                        o79 o79Var = vf5Var.f;
                        l79 l79Var2 = vf5Var.n;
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
                        l79Var2.L(i11);
                        l79Var2.O(i11 - 1, vf5Var.S);
                        o79Var.setAnimation(l79Var2);
                        l79Var2.I(i10);
                        o79Var.d();
                        return;
                    case 2:
                        vf5Var.a(true, true);
                        return;
                    case 3:
                        vf5Var.b0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.a0 = false;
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
                        l79 l79Var = vf5Var.h;
                        l79Var.O(0, null);
                        vf5Var.f.setAnimation(l79Var);
                        return;
                    case 1:
                        o79 o79Var = vf5Var.f;
                        l79 l79Var2 = vf5Var.n;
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
                        l79Var2.L(i11);
                        l79Var2.O(i11 - 1, vf5Var.S);
                        o79Var.setAnimation(l79Var2);
                        l79Var2.I(i10);
                        o79Var.d();
                        return;
                    case 2:
                        vf5Var.a(true, true);
                        return;
                    case 3:
                        vf5Var.b0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.a0 = false;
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
                        l79 l79Var = vf5Var.h;
                        l79Var.O(0, null);
                        vf5Var.f.setAnimation(l79Var);
                        return;
                    case 1:
                        o79 o79Var = vf5Var.f;
                        l79 l79Var2 = vf5Var.n;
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
                        l79Var2.L(i11);
                        l79Var2.O(i11 - 1, vf5Var.S);
                        o79Var.setAnimation(l79Var2);
                        l79Var2.I(i10);
                        o79Var.d();
                        return;
                    case 2:
                        vf5Var.a(true, true);
                        return;
                    case 3:
                        vf5Var.b0 = false;
                        vf5Var.a(true, true);
                        vf5Var.a.c(0.0d);
                        vf5Var.a0 = false;
                        return;
                    default:
                        vf5Var.a(true, true);
                        return;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(wtb.w0(null, wtb.Xg, false));
        this.E = new pc0((stb) null);
        setClipChildren(false);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(24.0f));
        boolean z = qf6.a0;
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
        addView(bf0Var, sye.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        rf5 rf5Var = new rf5(this, context);
        this.y = rf5Var;
        rf5Var.setSize(pl.M(26.0f));
        rf5Var.setProgressColor(-1);
        rf5Var.setNoProgress(false);
        boolean z2 = qf6.a0;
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
        addView(rf5Var, sye.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        pl.V3(rf5Var, false, 1.0f, true, false);
        ura uraVar = new ura(context);
        this.c = uraVar;
        uub.W(uraVar, wtb.eh, null);
        uraVar.setTypeface(pl.o());
        uraVar.setTextSize(16);
        uraVar.setDrawablePadding(pl.M(6.0f));
        if (qf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        uraVar.setGravity(i3 | 48);
        boolean z3 = qf6.a0;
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
        addView(uraVar, sye.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new cm(pl.M(20.0f), 9, uraVar, false);
        this.s = new cm(pl.M(20.0f), 9, uraVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232830);
        this.d0 = drawable;
        uub.x(this, drawable, wtb.hh, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            ura[] uraVarArr = this.d;
            if (i13 >= uraVarArr.length) {
                break;
            }
            uraVarArr[i13] = new sf5(this, context, i13);
            this.d[i13].setTextSize(15);
            ura uraVar2 = this.d[i13];
            if (qf6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            uraVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                uub.W(this.d[i13], wtb.ih, null);
                ura uraVar3 = this.d[i13];
                boolean z4 = qf6.a0;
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
                addView(uraVar3, sye.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    uub.W(this.d[i13], wtb.gh, null);
                    this.d[i13].k(qf6.M0(2131748620, null));
                } else if (i13 == 1) {
                    uub.W(this.d[i13], wtb.hh, null);
                    this.d[i13].k(qf6.M0(2131744983, null));
                    this.d[i13].setDrawablePadding(pl.M(2.0f));
                } else if (i13 == 2) {
                    uub.W(this.d[i13], wtb.jh, null);
                    this.d[i13].k(qf6.M0(2131742992, null));
                } else if (i13 == 3) {
                    uub.W(this.d[i13], wtb.gh, null);
                    this.d[i13].k(qf6.M0(2131742491, null));
                }
                ura uraVar4 = this.d[i13];
                boolean z5 = qf6.a0;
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
                addView(uraVar4, sye.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        ura uraVar5 = new ura(context);
        this.e = uraVar5;
        uraVar5.setMaxLines(3);
        uraVar5.setTextSize(15);
        uub.W(uraVar5, wtb.ih, null);
        uraVar5.setVisibility(8);
        if (qf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(uraVar5, sye.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        l79 l79Var = new l79(2131624332, pl.M(34.0f), pl.M(32.0f), true, null);
        this.h = l79Var;
        this.n = new l79(2131624044, pl.M(34.0f), pl.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(l79Var);
        fg0 f0 = wtb.f0(wtb.w0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(f0);
        imageView.setImportantForAccessibility(2);
        if (qf6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, sye.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new oe5(this, (byte) 3));
        this.a = new uf5(pl.M(26.0f), pl.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        ura[] uraVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            uraVarArr = this.d;
            if (i4 >= uraVarArr.length) {
                break;
            }
            ura uraVar = uraVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            uraVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < uraVarArr.length) {
                ura uraVar2 = uraVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = pl.M(-2.0f);
                }
                uraVar2.setTranslationY(M2);
                ura uraVar3 = uraVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                uraVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < uraVarArr.length) {
            ura uraVar4 = uraVarArr[i3];
            if (i3 == i) {
                M = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                M = pl.M(f);
            }
            uraVar4.setTranslationY(M);
            ura uraVar5 = uraVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            uraVar5.setAlpha(f2);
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
            if (qf6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qf6.a0) {
                i = pl.M(68.0f);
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
        bf0 bf0Var = this.b;
        int measuredWidth2 = (bf0Var.getMeasuredWidth() / 2) + bf0Var.getLeft();
        int measuredHeight2 = (bf0Var.getMeasuredHeight() / 2) + bf0Var.getTop();
        uf5 uf5Var = this.a;
        uf5Var.f();
        if (this.f0 == 0.0f) {
            uf5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        bf0Var.setScaleX(uf5Var.b());
        bf0Var.setScaleY(uf5Var.b());
        float b = uf5Var.b();
        rf5 rf5Var = this.y;
        rf5Var.setScaleX(b);
        rf5Var.setScaleY(uf5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.me2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, me2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = wtb.w0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            o79 o79Var = this.f;
            o79Var.setColorFilter(porterDuffColorFilter);
            wtb.F1(o79Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public bf0 getAvatarImageView() {
        return this.b;
    }

    public uf5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        ura uraVar = this.e;
        if (TextUtils.isEmpty(uraVar.getText()) || !this.c0) {
            uraVar = this.d[4];
        }
        if (uraVar.getLineCount() > 1) {
            return pl.M(8.0f) + uraVar.getTop() + uraVar.getTextHeight();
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
        return u87.C1(groupCallParticipant.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        cm cmVar = this.s;
        if (cmVar != null) {
            cmVar.a();
        }
        cm cmVar2 = this.r;
        if (cmVar2 != null) {
            cmVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            pl.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        cm cmVar = this.s;
        if (cmVar != null) {
            cmVar.b();
        }
        cm cmVar2 = this.r;
        if (cmVar2 != null) {
            cmVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            if (groupCallParticipant.muted && !groupCallParticipant.can_self_unmute) {
                i = 2131742865;
            } else {
                i = 2131742928;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, qf6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        ura[] uraVarArr = this.d;
        if (z) {
            uraVarArr[4].setTranslationY(0.0f);
        } else {
            uraVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        uf5 uf5Var = this.a;
        if (i > 0) {
            boolean z = this.a0;
            qf5 qf5Var = this.W;
            if (z) {
                pl.r(qf5Var);
            }
            if (!this.b0) {
                this.b0 = true;
                a(true, false);
            }
            uf5Var.c(d);
            pl.f3(qf5Var, 500L);
            this.a0 = true;
            return;
        }
        uf5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        bf0 bf0Var = this.b;
        if (bf0Var.getImageReceiver().R0 != z) {
            bf0Var.getImageReceiver().v0(z, true);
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
        if (qf6.a0) {
            i = pl.M(53.0f);
        } else {
            i = -pl.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        ura uraVar = this.e;
        float f2 = 0.0f;
        ura[] uraVarArr = this.d;
        if (c && f > 0.0f) {
            if (qf6.a0) {
                M2 = -pl.M(53.0f);
            } else {
                M2 = pl.M(53.0f);
            }
            float f3 = 1.0f - f;
            uraVar.setTranslationX(M2 * f3);
            uraVar.setVisibility(0);
            uraVar.setAlpha(f);
            uraVarArr[4].setAlpha(f3);
            ura uraVar2 = uraVarArr[4];
            boolean z2 = qf6.a0;
            int M3 = pl.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            uraVar2.setTranslationX(M3 * f);
        } else {
            uraVar.setVisibility(8);
            for (int i3 = 0; i3 < uraVarArr.length; i3++) {
                if (!TextUtils.isEmpty(uraVarArr[4].getText()) && uraVarArr[4].getLineCount() > 1) {
                    ura uraVar3 = uraVarArr[i3];
                    int M4 = pl.M(92.0f);
                    if (qf6.a0) {
                        M = pl.M(48.0f);
                    } else {
                        M = pl.M(53.0f);
                    }
                    uraVar3.h(M4, M);
                    uraVarArr[i3].setFullAlpha(f);
                    uraVarArr[i3].setTranslationX(0.0f);
                    uraVarArr[i3].invalidate();
                } else {
                    ura uraVar4 = uraVarArr[i3];
                    if (qf6.a0) {
                        i2 = pl.M(53.0f);
                    } else {
                        i2 = -pl.M(53.0f);
                    }
                    uraVar4.setTranslationX(i2 * f);
                    uraVarArr[i3].h(0, 0);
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
        o79 o79Var = this.f;
        o79Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        o79Var.setScaleX(f5);
        o79Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        ura uraVar;
        ura[] uraVarArr;
        ura uraVar2;
        try {
            this.J.setColor(wtb.w0(null, wtb.Xg, false));
            int i = this.g0;
            if (i >= 0 && (uraVar = this.e) != null && (uraVarArr = this.d) != null && i < uraVarArr.length && (uraVar2 = uraVarArr[i]) != null) {
                uub.a0(uraVar2);
                uraVar.setTextColor(uraVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(vf5 vf5Var) {
    }
}
