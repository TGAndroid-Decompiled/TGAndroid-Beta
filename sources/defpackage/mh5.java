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
public class mh5 extends FrameLayout implements fwb {
    public final zc0 E;
    public ue2 F;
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
    public final qua c;
    public boolean c0;
    public final qua[] d;
    public final Drawable d0;
    public final qua e;
    public AnimatorSet e0;
    public final la9 f;
    public float f0;
    public int g0;
    public final ia9 h;
    public final ia9 n;
    public final om r;
    public final om s;
    public xl5 w;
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
        this.d = new qua[5];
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
                        ia9 ia9Var = mh5Var.h;
                        ia9Var.O(0, null);
                        mh5Var.f.setAnimation(ia9Var);
                        return;
                    case 1:
                        la9 la9Var = mh5Var.f;
                        ia9 ia9Var2 = mh5Var.n;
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
                        ia9Var2.L(i10);
                        ia9Var2.O(i10 - 1, mh5Var.S);
                        la9Var.setAnimation(ia9Var2);
                        ia9Var2.I(i9);
                        la9Var.d();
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
                        ia9 ia9Var = mh5Var.h;
                        ia9Var.O(0, null);
                        mh5Var.f.setAnimation(ia9Var);
                        return;
                    case 1:
                        la9 la9Var = mh5Var.f;
                        ia9 ia9Var2 = mh5Var.n;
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
                        ia9Var2.L(i10);
                        ia9Var2.O(i10 - 1, mh5Var.S);
                        la9Var.setAnimation(ia9Var2);
                        ia9Var2.I(i9);
                        la9Var.d();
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
        this.U = nwb.gh;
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
                        ia9 ia9Var = mh5Var.h;
                        ia9Var.O(0, null);
                        mh5Var.f.setAnimation(ia9Var);
                        return;
                    case 1:
                        la9 la9Var = mh5Var.f;
                        ia9 ia9Var2 = mh5Var.n;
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
                        ia9Var2.L(i10);
                        ia9Var2.O(i10 - 1, mh5Var.S);
                        la9Var.setAnimation(ia9Var2);
                        ia9Var2.I(i9);
                        la9Var.d();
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
                        ia9 ia9Var = mh5Var.h;
                        ia9Var.O(0, null);
                        mh5Var.f.setAnimation(ia9Var);
                        return;
                    case 1:
                        la9 la9Var = mh5Var.f;
                        ia9 ia9Var2 = mh5Var.n;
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
                        ia9Var2.L(i10);
                        ia9Var2.O(i10 - 1, mh5Var.S);
                        la9Var.setAnimation(ia9Var2);
                        ia9Var2.I(i9);
                        la9Var.d();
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
                        ia9 ia9Var = mh5Var.h;
                        ia9Var.O(0, null);
                        mh5Var.f.setAnimation(ia9Var);
                        return;
                    case 1:
                        la9 la9Var = mh5Var.f;
                        ia9 ia9Var2 = mh5Var.n;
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
                        ia9Var2.L(i10);
                        ia9Var2.O(i10 - 1, mh5Var.S);
                        la9Var.setAnimation(ia9Var2);
                        ia9Var2.I(i9);
                        la9Var.d();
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
        paint.setColor(nwb.x0(null, nwb.Vg, false));
        this.E = new zc0((iwb) null);
        setClipChildren(false);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(bm.M(24.0f));
        boolean z = kh6.a0;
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
        addView(lf0Var, k1f.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
        ih5 ih5Var = new ih5(this, context);
        this.y = ih5Var;
        ih5Var.setSize(bm.M(26.0f));
        ih5Var.setProgressColor(-1);
        ih5Var.setNoProgress(false);
        boolean z2 = kh6.a0;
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
        addView(ih5Var, k1f.d(46, 46.0f, i10, f3, 6.0f, f4, 0.0f));
        bm.W3(ih5Var, false, 1.0f, true, false);
        qua quaVar = new qua(context);
        this.c = quaVar;
        lxb.W(quaVar, nwb.ch, null);
        quaVar.setTypeface(bm.o());
        quaVar.setTextSize(16);
        quaVar.setDrawablePadding(bm.M(6.0f));
        if (kh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        quaVar.setGravity(i3 | 48);
        boolean z3 = kh6.a0;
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
        addView(quaVar, k1f.d(-1, 20.0f, i11, f5, 10.0f, f6, 0.0f));
        this.r = new om(bm.M(20.0f), 9, quaVar, false);
        this.s = new om(bm.M(20.0f), 9, quaVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232837);
        this.d0 = drawable;
        lxb.x(this, drawable, nwb.fh, null, PorterDuff.Mode.MULTIPLY);
        int i12 = 0;
        while (true) {
            qua[] quaVarArr = this.d;
            if (i12 >= quaVarArr.length) {
                break;
            }
            quaVarArr[i12] = new jh5(this, context, i12);
            this.d[i12].setTextSize(15);
            qua quaVar2 = this.d[i12];
            if (kh6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            quaVar2.setGravity(i6 | 48);
            if (i12 == 4) {
                this.d[i12].setBuildFullLayout(true);
                lxb.W(this.d[i12], nwb.gh, null);
                qua quaVar3 = this.d[i12];
                boolean z4 = kh6.a0;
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
                addView(quaVar3, k1f.d(-1, -2.0f, i13, f9, 32.0f, f10, 0.0f));
            } else {
                if (i12 == 0) {
                    lxb.W(this.d[i12], nwb.eh, null);
                    this.d[i12].k(kh6.M0(2131748612, null));
                } else if (i12 == 1) {
                    lxb.W(this.d[i12], nwb.fh, null);
                    this.d[i12].k(kh6.M0(2131744935, null));
                    this.d[i12].setDrawablePadding(bm.M(2.0f));
                } else if (i12 == 2) {
                    lxb.W(this.d[i12], nwb.hh, null);
                    this.d[i12].k(kh6.M0(2131742942, null));
                } else if (i12 == 3) {
                    lxb.W(this.d[i12], nwb.eh, null);
                    this.d[i12].k(kh6.M0(2131742441, null));
                }
                qua quaVar4 = this.d[i12];
                boolean z5 = kh6.a0;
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
                addView(quaVar4, k1f.d(-1, 20.0f, i14, f7, 32.0f, f8, 0.0f));
            }
            i12++;
        }
        qua quaVar5 = new qua(context);
        this.e = quaVar5;
        quaVar5.setMaxLines(3);
        quaVar5.setTextSize(15);
        lxb.W(quaVar5, nwb.gh, null);
        quaVar5.setVisibility(8);
        if (kh6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(quaVar5, k1f.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        ia9 ia9Var = new ia9(2131624333, bm.M(34.0f), bm.M(32.0f), true, null);
        this.h = ia9Var;
        this.n = new ia9(2131624045, bm.M(34.0f), bm.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(ia9Var);
        pg0 f0 = nwb.f0(nwb.x0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(f0);
        imageView.setImportantForAccessibility(2);
        addView((View) imageView, k1f.d(48, -1.0f, (kh6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new tf5(this, (byte) 5));
        this.a = new lh5(bm.M(26.0f), bm.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        qua[] quaVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            quaVarArr = this.d;
            if (i4 >= quaVarArr.length) {
                break;
            }
            qua quaVar = quaVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            quaVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < quaVarArr.length) {
                qua quaVar2 = quaVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = bm.M(-2.0f);
                }
                quaVar2.setTranslationY(M2);
                qua quaVar3 = quaVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                quaVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < quaVarArr.length) {
            qua quaVar4 = quaVarArr[i3];
            if (i3 == i) {
                M = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                M = bm.M(f);
            }
            quaVar4.setTranslationY(M);
            qua quaVar5 = quaVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            quaVar5.setAlpha(f2);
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
            if (kh6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (kh6.a0) {
                i = bm.M(68.0f);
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

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.ue2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mh5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, ue2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = nwb.x0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            la9 la9Var = this.f;
            la9Var.setColorFilter(porterDuffColorFilter);
            nwb.H1(la9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public lf0 getAvatarImageView() {
        return this.b;
    }

    public lh5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        qua quaVar = this.e;
        if (TextUtils.isEmpty(quaVar.getText()) || !this.c0) {
            quaVar = this.d[4];
        }
        if (quaVar.getLineCount() > 1) {
            return bm.M(8.0f) + quaVar.getTop() + quaVar.getTextHeight();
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
        return pa7.C1(groupCallParticipant.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        om omVar = this.s;
        if (omVar != null) {
            omVar.a();
        }
        om omVar2 = this.r;
        if (omVar2 != null) {
            omVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            bm.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        om omVar = this.s;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = this.r;
        if (omVar2 != null) {
            omVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            if (groupCallParticipant.muted && !groupCallParticipant.can_self_unmute) {
                i = 2131742815;
            } else {
                i = 2131742878;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, kh6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        qua[] quaVarArr = this.d;
        if (z) {
            quaVarArr[4].setTranslationY(0.0f);
        } else {
            quaVarArr[4].setFullAlpha(0.0f);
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
                bm.r(hh5Var);
            }
            if (!this.b0) {
                this.b0 = true;
                a(true, false);
            }
            lh5Var.c(d);
            bm.g3(hh5Var, 500L);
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
        if (kh6.a0) {
            i = bm.M(53.0f);
        } else {
            i = -bm.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        qua quaVar = this.e;
        float f2 = 0.0f;
        qua[] quaVarArr = this.d;
        if (c && f > 0.0f) {
            if (kh6.a0) {
                M2 = -bm.M(53.0f);
            } else {
                M2 = bm.M(53.0f);
            }
            float f3 = 1.0f - f;
            quaVar.setTranslationX(M2 * f3);
            quaVar.setVisibility(0);
            quaVar.setAlpha(f);
            quaVarArr[4].setAlpha(f3);
            qua quaVar2 = quaVarArr[4];
            boolean z2 = kh6.a0;
            int M3 = bm.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            quaVar2.setTranslationX(M3 * f);
        } else {
            quaVar.setVisibility(8);
            for (int i3 = 0; i3 < quaVarArr.length; i3++) {
                if (!TextUtils.isEmpty(quaVarArr[4].getText()) && quaVarArr[4].getLineCount() > 1) {
                    qua quaVar3 = quaVarArr[i3];
                    int M4 = bm.M(92.0f);
                    if (kh6.a0) {
                        M = bm.M(48.0f);
                    } else {
                        M = bm.M(53.0f);
                    }
                    quaVar3.h(M4, M);
                    quaVarArr[i3].setFullAlpha(f);
                    quaVarArr[i3].setTranslationX(0.0f);
                    quaVarArr[i3].invalidate();
                } else {
                    qua quaVar4 = quaVarArr[i3];
                    if (kh6.a0) {
                        i2 = bm.M(53.0f);
                    } else {
                        i2 = -bm.M(53.0f);
                    }
                    quaVar4.setTranslationX(i2 * f);
                    quaVarArr[i3].h(0, 0);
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
        la9 la9Var = this.f;
        la9Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        la9Var.setScaleX(f5);
        la9Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        qua quaVar;
        qua[] quaVarArr;
        qua quaVar2;
        try {
            this.J.setColor(nwb.x0(null, nwb.Vg, false));
            int i = this.g0;
            if (i >= 0 && (quaVar = this.e) != null && (quaVarArr = this.d) != null && i < quaVarArr.length && (quaVar2 = quaVarArr[i]) != null) {
                lxb.a0(quaVar2);
                quaVar.setTextColor(quaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(mh5 mh5Var) {
    }
}
