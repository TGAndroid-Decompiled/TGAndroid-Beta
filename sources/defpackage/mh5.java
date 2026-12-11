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
public class mh5 extends FrameLayout implements bwb {
    public final zc0 E;
    public te2 F;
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
    public final hh5 S;
    public final hh5 T;
    public int U;
    public final hh5 V;
    public final hh5 W;
    public final lh5 a;
    public boolean a0;
    public final lf0 b;
    public boolean b0;
    public final kua c;
    public boolean c0;
    public final kua[] d;
    public final Drawable d0;
    public final kua e;
    public AnimatorSet e0;
    public final ca9 f;
    public float f0;
    public int g0;
    public final z99 h;
    public final z99 n;
    public final nm r;
    public final nm s;
    public wl5 w;
    public Drawable x;
    public final ih5 y;

    public mh5(Context context) {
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
        float f7;
        float f8;
        int i8;
        float f9;
        float f10;
        this.d = new kua[5];
        this.S = new Runnable(this) {
            public final mh5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                mh5 mh5Var = this.b;
                switch (b) {
                    case 0:
                        mh5Var.n.O(0, null);
                        z99 z99Var = mh5Var.h;
                        z99Var.O(0, null);
                        mh5Var.f.setAnimation(z99Var);
                        return;
                    case 1:
                        ca9 ca9Var = mh5Var.f;
                        z99 z99Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i10 = 120;
                        if (nextInt >= 32) {
                            int i11 = 240;
                            if (nextInt >= 64) {
                                i10 = 420;
                                if (nextInt >= 97) {
                                    i11 = 540;
                                    if (nextInt != 98) {
                                        i10 = 720;
                                    }
                                }
                                i9 = i11;
                            }
                            i9 = i10;
                            i10 = i11;
                        }
                        z99Var2.L(i10);
                        z99Var2.O(i10 - 1, mh5Var.S);
                        ca9Var.setAnimation(z99Var2);
                        z99Var2.I(i9);
                        ca9Var.d();
                        return;
                    case 2:
                        mh5Var.a(true, true);
                        return;
                    case 3:
                        mh5Var.b0 = false;
                        mh5Var.a(true, true);
                        mh5Var.a.c(0.0d);
                        mh5Var.a0 = false;
                        return;
                    default:
                        mh5Var.a(true, true);
                        return;
                }
            }
        };
        this.T = new Runnable(this) {
            public final mh5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                mh5 mh5Var = this.b;
                switch (b) {
                    case 0:
                        mh5Var.n.O(0, null);
                        z99 z99Var = mh5Var.h;
                        z99Var.O(0, null);
                        mh5Var.f.setAnimation(z99Var);
                        return;
                    case 1:
                        ca9 ca9Var = mh5Var.f;
                        z99 z99Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i10 = 120;
                        if (nextInt >= 32) {
                            int i11 = 240;
                            if (nextInt >= 64) {
                                i10 = 420;
                                if (nextInt >= 97) {
                                    i11 = 540;
                                    if (nextInt != 98) {
                                        i10 = 720;
                                    }
                                }
                                i9 = i11;
                            }
                            i9 = i10;
                            i10 = i11;
                        }
                        z99Var2.L(i10);
                        z99Var2.O(i10 - 1, mh5Var.S);
                        ca9Var.setAnimation(z99Var2);
                        z99Var2.I(i9);
                        ca9Var.d();
                        return;
                    case 2:
                        mh5Var.a(true, true);
                        return;
                    case 3:
                        mh5Var.b0 = false;
                        mh5Var.a(true, true);
                        mh5Var.a.c(0.0d);
                        mh5Var.a0 = false;
                        return;
                    default:
                        mh5Var.a(true, true);
                        return;
                }
            }
        };
        this.U = jwb.gh;
        this.V = new Runnable(this) {
            public final mh5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                mh5 mh5Var = this.b;
                switch (b) {
                    case 0:
                        mh5Var.n.O(0, null);
                        z99 z99Var = mh5Var.h;
                        z99Var.O(0, null);
                        mh5Var.f.setAnimation(z99Var);
                        return;
                    case 1:
                        ca9 ca9Var = mh5Var.f;
                        z99 z99Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i10 = 120;
                        if (nextInt >= 32) {
                            int i11 = 240;
                            if (nextInt >= 64) {
                                i10 = 420;
                                if (nextInt >= 97) {
                                    i11 = 540;
                                    if (nextInt != 98) {
                                        i10 = 720;
                                    }
                                }
                                i9 = i11;
                            }
                            i9 = i10;
                            i10 = i11;
                        }
                        z99Var2.L(i10);
                        z99Var2.O(i10 - 1, mh5Var.S);
                        ca9Var.setAnimation(z99Var2);
                        z99Var2.I(i9);
                        ca9Var.d();
                        return;
                    case 2:
                        mh5Var.a(true, true);
                        return;
                    case 3:
                        mh5Var.b0 = false;
                        mh5Var.a(true, true);
                        mh5Var.a.c(0.0d);
                        mh5Var.a0 = false;
                        return;
                    default:
                        mh5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final mh5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                mh5 mh5Var = this.b;
                switch (b) {
                    case 0:
                        mh5Var.n.O(0, null);
                        z99 z99Var = mh5Var.h;
                        z99Var.O(0, null);
                        mh5Var.f.setAnimation(z99Var);
                        return;
                    case 1:
                        ca9 ca9Var = mh5Var.f;
                        z99 z99Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i10 = 120;
                        if (nextInt >= 32) {
                            int i11 = 240;
                            if (nextInt >= 64) {
                                i10 = 420;
                                if (nextInt >= 97) {
                                    i11 = 540;
                                    if (nextInt != 98) {
                                        i10 = 720;
                                    }
                                }
                                i9 = i11;
                            }
                            i9 = i10;
                            i10 = i11;
                        }
                        z99Var2.L(i10);
                        z99Var2.O(i10 - 1, mh5Var.S);
                        ca9Var.setAnimation(z99Var2);
                        z99Var2.I(i9);
                        ca9Var.d();
                        return;
                    case 2:
                        mh5Var.a(true, true);
                        return;
                    case 3:
                        mh5Var.b0 = false;
                        mh5Var.a(true, true);
                        mh5Var.a.c(0.0d);
                        mh5Var.a0 = false;
                        return;
                    default:
                        mh5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final mh5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                mh5 mh5Var = this.b;
                switch (b) {
                    case 0:
                        mh5Var.n.O(0, null);
                        z99 z99Var = mh5Var.h;
                        z99Var.O(0, null);
                        mh5Var.f.setAnimation(z99Var);
                        return;
                    case 1:
                        ca9 ca9Var = mh5Var.f;
                        z99 z99Var2 = mh5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i10 = 120;
                        if (nextInt >= 32) {
                            int i11 = 240;
                            if (nextInt >= 64) {
                                i10 = 420;
                                if (nextInt >= 97) {
                                    i11 = 540;
                                    if (nextInt != 98) {
                                        i10 = 720;
                                    }
                                }
                                i9 = i11;
                            }
                            i9 = i10;
                            i10 = i11;
                        }
                        z99Var2.L(i10);
                        z99Var2.O(i10 - 1, mh5Var.S);
                        ca9Var.setAnimation(z99Var2);
                        z99Var2.I(i9);
                        ca9Var.d();
                        return;
                    case 2:
                        mh5Var.a(true, true);
                        return;
                    case 3:
                        mh5Var.b0 = false;
                        mh5Var.a(true, true);
                        mh5Var.a.c(0.0d);
                        mh5Var.a0 = false;
                        return;
                    default:
                        mh5Var.a(true, true);
                        return;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(jwb.x0(null, jwb.Vg, false));
        this.E = new zc0((ewb) null);
        setClipChildren(false);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(am.M(24.0f));
        boolean z = jh6.a0;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        int i9 = i | 48;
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
        addView(lf0Var, b1f.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
        ih5 ih5Var = new ih5(this, context);
        this.y = ih5Var;
        ih5Var.setSize(am.M(26.0f));
        ih5Var.setProgressColor(-1);
        ih5Var.setNoProgress(false);
        boolean z2 = jh6.a0;
        if (z2) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i10 = i2 | 48;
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
        addView(ih5Var, b1f.d(46, 46.0f, i10, f3, 6.0f, f4, 0.0f));
        am.W3(ih5Var, false, 1.0f, true, false);
        kua kuaVar = new kua(context);
        this.c = kuaVar;
        hxb.W(kuaVar, jwb.ch, null);
        kuaVar.setTypeface(am.o());
        kuaVar.setTextSize(16);
        kuaVar.setDrawablePadding(am.M(6.0f));
        if (jh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kuaVar.setGravity(i3 | 48);
        boolean z3 = jh6.a0;
        if (z3) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i11 = i4 | 48;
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
        addView(kuaVar, b1f.d(-1, 20.0f, i11, f5, 10.0f, f6, 0.0f));
        this.r = new nm(am.M(20.0f), 9, kuaVar, false);
        this.s = new nm(am.M(20.0f), 9, kuaVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232837);
        this.d0 = drawable;
        hxb.x(this, drawable, jwb.fh, null, PorterDuff.Mode.MULTIPLY);
        int i12 = 0;
        while (true) {
            kua[] kuaVarArr = this.d;
            if (i12 >= kuaVarArr.length) {
                break;
            }
            kuaVarArr[i12] = new jh5(this, context, i12);
            this.d[i12].setTextSize(15);
            kua kuaVar2 = this.d[i12];
            if (jh6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            kuaVar2.setGravity(i6 | 48);
            if (i12 == 4) {
                this.d[i12].setBuildFullLayout(true);
                hxb.W(this.d[i12], jwb.gh, null);
                kua kuaVar3 = this.d[i12];
                boolean z4 = jh6.a0;
                if (z4) {
                    i8 = 5;
                } else {
                    i8 = 3;
                }
                int i13 = i8 | 48;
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
                addView(kuaVar3, b1f.d(-1, -2.0f, i13, f9, 32.0f, f10, 0.0f));
            } else {
                if (i12 == 0) {
                    hxb.W(this.d[i12], jwb.eh, null);
                    this.d[i12].k(jh6.M0(2131748604, null));
                } else if (i12 == 1) {
                    hxb.W(this.d[i12], jwb.fh, null);
                    this.d[i12].k(jh6.M0(2131744921, null));
                    this.d[i12].setDrawablePadding(am.M(2.0f));
                } else if (i12 == 2) {
                    hxb.W(this.d[i12], jwb.hh, null);
                    this.d[i12].k(jh6.M0(2131742928, null));
                } else if (i12 == 3) {
                    hxb.W(this.d[i12], jwb.eh, null);
                    this.d[i12].k(jh6.M0(2131742427, null));
                }
                kua kuaVar4 = this.d[i12];
                boolean z5 = jh6.a0;
                if (z5) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                int i14 = i7 | 48;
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
                addView(kuaVar4, b1f.d(-1, 20.0f, i14, f7, 32.0f, f8, 0.0f));
            }
            i12++;
        }
        kua kuaVar5 = new kua(context);
        this.e = kuaVar5;
        kuaVar5.setMaxLines(3);
        kuaVar5.setTextSize(15);
        hxb.W(kuaVar5, jwb.gh, null);
        kuaVar5.setVisibility(8);
        if (jh6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(kuaVar5, b1f.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        z99 z99Var = new z99(2131624333, am.M(34.0f), am.M(32.0f), true, null);
        this.h = z99Var;
        this.n = new z99(2131624045, am.M(34.0f), am.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(z99Var);
        pg0 f0 = jwb.f0(jwb.x0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(f0);
        imageView.setImportantForAccessibility(2);
        addView((View) imageView, b1f.d(48, -1.0f, (jh6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new tf5(this, (byte) 5));
        this.a = new lh5(am.M(26.0f), am.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        kua[] kuaVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            kuaVarArr = this.d;
            if (i4 >= kuaVarArr.length) {
                break;
            }
            kua kuaVar = kuaVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            kuaVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < kuaVarArr.length) {
                kua kuaVar2 = kuaVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = am.M(-2.0f);
                }
                kuaVar2.setTranslationY(M2);
                kua kuaVar3 = kuaVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                kuaVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < kuaVarArr.length) {
            kua kuaVar4 = kuaVarArr[i3];
            if (i3 == i) {
                M = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                M = am.M(f);
            }
            kuaVar4.setTranslationY(M);
            kua kuaVar5 = kuaVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            kuaVar5.setAlpha(f2);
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
            if (jh6.a0) {
                M = 0.0f;
            } else {
                M = am.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (jh6.a0) {
                i = am.M(68.0f);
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
        lf0 lf0Var = this.b;
        int measuredWidth2 = (lf0Var.getMeasuredWidth() / 2) + lf0Var.getLeft();
        int measuredHeight2 = (lf0Var.getMeasuredHeight() / 2) + lf0Var.getTop();
        lh5 lh5Var = this.a;
        lh5Var.f();
        if (this.f0 == 0.0f) {
            lh5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        lf0Var.setScaleX(lh5Var.b());
        lf0Var.setScaleY(lh5Var.b());
        float b = lh5Var.b();
        ih5 ih5Var = this.y;
        ih5Var.setScaleX(b);
        ih5Var.setScaleY(lh5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.te2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, te2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = jwb.x0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            ca9 ca9Var = this.f;
            ca9Var.setColorFilter(porterDuffColorFilter);
            jwb.H1(ca9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public lf0 getAvatarImageView() {
        return this.b;
    }

    public lh5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        kua kuaVar = this.e;
        if (TextUtils.isEmpty(kuaVar.getText()) || !this.c0) {
            kuaVar = this.d[4];
        }
        if (kuaVar.getLineCount() > 1) {
            return am.M(8.0f) + kuaVar.getTop() + kuaVar.getTextHeight();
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
        return ca7.C1(groupCallParticipant.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        nm nmVar = this.s;
        if (nmVar != null) {
            nmVar.a();
        }
        nm nmVar2 = this.r;
        if (nmVar2 != null) {
            nmVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            am.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        nm nmVar = this.s;
        if (nmVar != null) {
            nmVar.b();
        }
        nm nmVar2 = this.r;
        if (nmVar2 != null) {
            nmVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            if (groupCallParticipant.muted && !groupCallParticipant.can_self_unmute) {
                i = 2131742801;
            } else {
                i = 2131742864;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, jh6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        kua[] kuaVarArr = this.d;
        if (z) {
            kuaVarArr[4].setTranslationY(0.0f);
        } else {
            kuaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        lh5 lh5Var = this.a;
        if (i > 0) {
            boolean z = this.a0;
            hh5 hh5Var = this.W;
            if (z) {
                am.r(hh5Var);
            }
            if (!this.b0) {
                this.b0 = true;
                a(true, false);
            }
            lh5Var.c(d);
            am.g3(hh5Var, 500L);
            this.a0 = true;
            return;
        }
        lh5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        lf0 lf0Var = this.b;
        if (lf0Var.getImageReceiver().R0 != z) {
            lf0Var.getImageReceiver().v0(z, true);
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
        if (jh6.a0) {
            i = am.M(53.0f);
        } else {
            i = -am.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        kua kuaVar = this.e;
        float f2 = 0.0f;
        kua[] kuaVarArr = this.d;
        if (c && f > 0.0f) {
            if (jh6.a0) {
                M2 = -am.M(53.0f);
            } else {
                M2 = am.M(53.0f);
            }
            float f3 = 1.0f - f;
            kuaVar.setTranslationX(M2 * f3);
            kuaVar.setVisibility(0);
            kuaVar.setAlpha(f);
            kuaVarArr[4].setAlpha(f3);
            kua kuaVar2 = kuaVarArr[4];
            boolean z2 = jh6.a0;
            int M3 = am.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            kuaVar2.setTranslationX(M3 * f);
        } else {
            kuaVar.setVisibility(8);
            for (int i3 = 0; i3 < kuaVarArr.length; i3++) {
                if (!TextUtils.isEmpty(kuaVarArr[4].getText()) && kuaVarArr[4].getLineCount() > 1) {
                    kua kuaVar3 = kuaVarArr[i3];
                    int M4 = am.M(92.0f);
                    if (jh6.a0) {
                        M = am.M(48.0f);
                    } else {
                        M = am.M(53.0f);
                    }
                    kuaVar3.h(M4, M);
                    kuaVarArr[i3].setFullAlpha(f);
                    kuaVarArr[i3].setTranslationX(0.0f);
                    kuaVarArr[i3].invalidate();
                } else {
                    kua kuaVar4 = kuaVarArr[i3];
                    if (jh6.a0) {
                        i2 = am.M(53.0f);
                    } else {
                        i2 = -am.M(53.0f);
                    }
                    kuaVar4.setTranslationX(i2 * f);
                    kuaVarArr[i3].h(0, 0);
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
        ca9 ca9Var = this.f;
        ca9Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        ca9Var.setScaleX(f5);
        ca9Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        kua kuaVar;
        kua[] kuaVarArr;
        kua kuaVar2;
        try {
            this.J.setColor(jwb.x0(null, jwb.Vg, false));
            int i = this.g0;
            if (i >= 0 && (kuaVar = this.e) != null && (kuaVarArr = this.d) != null && i < kuaVarArr.length && (kuaVar2 = kuaVarArr[i]) != null) {
                hxb.a0(kuaVar2);
                kuaVar.setTextColor(kuaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(mh5 mh5Var) {
    }
}
