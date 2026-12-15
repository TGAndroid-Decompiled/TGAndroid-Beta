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
public class mi5 extends FrameLayout implements zxb {
    public final ad0 E;
    public ze2 F;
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
    public final hi5 S;
    public final hi5 T;
    public int U;
    public final hi5 V;
    public final hi5 W;
    public final li5 a;
    public boolean a0;
    public final mf0 b;
    public boolean b0;
    public final yva c;
    public boolean c0;
    public final yva[] d;
    public final Drawable d0;
    public final yva e;
    public AnimatorSet e0;
    public final jb9 f;
    public float f0;
    public int g0;
    public final gb9 h;
    public final gb9 n;
    public final om r;
    public final om s;
    public wm5 w;
    public Drawable x;
    public final ii5 y;

    public mi5(Context context) {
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
        this.d = new yva[5];
        this.S = new Runnable(this) {
            public final mi5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                mi5 mi5Var = this.b;
                switch (b) {
                    case 0:
                        mi5Var.n.O(0, null);
                        gb9 gb9Var = mi5Var.h;
                        gb9Var.O(0, null);
                        mi5Var.f.setAnimation(gb9Var);
                        return;
                    case 1:
                        jb9 jb9Var = mi5Var.f;
                        gb9 gb9Var2 = mi5Var.n;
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
                        gb9Var2.L(i10);
                        gb9Var2.O(i10 - 1, mi5Var.S);
                        jb9Var.setAnimation(gb9Var2);
                        gb9Var2.I(i9);
                        jb9Var.d();
                        return;
                    case 2:
                        mi5Var.a(true, true);
                        return;
                    case 3:
                        mi5Var.b0 = false;
                        mi5Var.a(true, true);
                        mi5Var.a.c(0.0d);
                        mi5Var.a0 = false;
                        return;
                    default:
                        mi5Var.a(true, true);
                        return;
                }
            }
        };
        this.T = new Runnable(this) {
            public final mi5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                mi5 mi5Var = this.b;
                switch (b) {
                    case 0:
                        mi5Var.n.O(0, null);
                        gb9 gb9Var = mi5Var.h;
                        gb9Var.O(0, null);
                        mi5Var.f.setAnimation(gb9Var);
                        return;
                    case 1:
                        jb9 jb9Var = mi5Var.f;
                        gb9 gb9Var2 = mi5Var.n;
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
                        gb9Var2.L(i10);
                        gb9Var2.O(i10 - 1, mi5Var.S);
                        jb9Var.setAnimation(gb9Var2);
                        gb9Var2.I(i9);
                        jb9Var.d();
                        return;
                    case 2:
                        mi5Var.a(true, true);
                        return;
                    case 3:
                        mi5Var.b0 = false;
                        mi5Var.a(true, true);
                        mi5Var.a.c(0.0d);
                        mi5Var.a0 = false;
                        return;
                    default:
                        mi5Var.a(true, true);
                        return;
                }
            }
        };
        this.U = gyb.ah;
        this.V = new Runnable(this) {
            public final mi5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                mi5 mi5Var = this.b;
                switch (b) {
                    case 0:
                        mi5Var.n.O(0, null);
                        gb9 gb9Var = mi5Var.h;
                        gb9Var.O(0, null);
                        mi5Var.f.setAnimation(gb9Var);
                        return;
                    case 1:
                        jb9 jb9Var = mi5Var.f;
                        gb9 gb9Var2 = mi5Var.n;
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
                        gb9Var2.L(i10);
                        gb9Var2.O(i10 - 1, mi5Var.S);
                        jb9Var.setAnimation(gb9Var2);
                        gb9Var2.I(i9);
                        jb9Var.d();
                        return;
                    case 2:
                        mi5Var.a(true, true);
                        return;
                    case 3:
                        mi5Var.b0 = false;
                        mi5Var.a(true, true);
                        mi5Var.a.c(0.0d);
                        mi5Var.a0 = false;
                        return;
                    default:
                        mi5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final mi5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                mi5 mi5Var = this.b;
                switch (b) {
                    case 0:
                        mi5Var.n.O(0, null);
                        gb9 gb9Var = mi5Var.h;
                        gb9Var.O(0, null);
                        mi5Var.f.setAnimation(gb9Var);
                        return;
                    case 1:
                        jb9 jb9Var = mi5Var.f;
                        gb9 gb9Var2 = mi5Var.n;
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
                        gb9Var2.L(i10);
                        gb9Var2.O(i10 - 1, mi5Var.S);
                        jb9Var.setAnimation(gb9Var2);
                        gb9Var2.I(i9);
                        jb9Var.d();
                        return;
                    case 2:
                        mi5Var.a(true, true);
                        return;
                    case 3:
                        mi5Var.b0 = false;
                        mi5Var.a(true, true);
                        mi5Var.a.c(0.0d);
                        mi5Var.a0 = false;
                        return;
                    default:
                        mi5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final mi5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                mi5 mi5Var = this.b;
                switch (b) {
                    case 0:
                        mi5Var.n.O(0, null);
                        gb9 gb9Var = mi5Var.h;
                        gb9Var.O(0, null);
                        mi5Var.f.setAnimation(gb9Var);
                        return;
                    case 1:
                        jb9 jb9Var = mi5Var.f;
                        gb9 gb9Var2 = mi5Var.n;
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
                        gb9Var2.L(i10);
                        gb9Var2.O(i10 - 1, mi5Var.S);
                        jb9Var.setAnimation(gb9Var2);
                        gb9Var2.I(i9);
                        jb9Var.d();
                        return;
                    case 2:
                        mi5Var.a(true, true);
                        return;
                    case 3:
                        mi5Var.b0 = false;
                        mi5Var.a(true, true);
                        mi5Var.a.c(0.0d);
                        mi5Var.a0 = false;
                        return;
                    default:
                        mi5Var.a(true, true);
                        return;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(gyb.v0(null, gyb.Pg, false));
        this.E = new ad0((cyb) null);
        setClipChildren(false);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(24.0f));
        boolean z = ki6.a0;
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
        addView(mf0Var, l3f.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
        ii5 ii5Var = new ii5(this, context);
        this.y = ii5Var;
        ii5Var.setSize(bm.M(26.0f));
        ii5Var.setProgressColor(-1);
        ii5Var.setNoProgress(false);
        boolean z2 = ki6.a0;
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
        addView(ii5Var, l3f.d(46, 46.0f, i10, f3, 6.0f, f4, 0.0f));
        bm.W3(ii5Var, false, 1.0f, true, false);
        yva yvaVar = new yva(context);
        this.c = yvaVar;
        izb.W(yvaVar, gyb.Wg, null);
        yvaVar.setTypeface(bm.o());
        yvaVar.setTextSize(16);
        yvaVar.setDrawablePadding(bm.M(6.0f));
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        yvaVar.setGravity(i3 | 48);
        boolean z3 = ki6.a0;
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
        addView(yvaVar, l3f.d(-1, 20.0f, i11, f5, 10.0f, f6, 0.0f));
        this.r = new om(bm.M(20.0f), 9, yvaVar, false);
        this.s = new om(bm.M(20.0f), 9, yvaVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232837);
        this.d0 = drawable;
        izb.x(this, drawable, gyb.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i12 = 0;
        while (true) {
            yva[] yvaVarArr = this.d;
            if (i12 >= yvaVarArr.length) {
                break;
            }
            yvaVarArr[i12] = new ji5(this, context, i12);
            this.d[i12].setTextSize(15);
            yva yvaVar2 = this.d[i12];
            if (ki6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            yvaVar2.setGravity(i6 | 48);
            if (i12 == 4) {
                this.d[i12].setBuildFullLayout(true);
                izb.W(this.d[i12], gyb.ah, null);
                yva yvaVar3 = this.d[i12];
                boolean z4 = ki6.a0;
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
                addView(yvaVar3, l3f.d(-1, -2.0f, i13, f9, 32.0f, f10, 0.0f));
            } else {
                if (i12 == 0) {
                    izb.W(this.d[i12], gyb.Yg, null);
                    this.d[i12].k(ki6.M0(2131748595, null));
                } else if (i12 == 1) {
                    izb.W(this.d[i12], gyb.Zg, null);
                    this.d[i12].k(ki6.M0(2131744905, null));
                    this.d[i12].setDrawablePadding(bm.M(2.0f));
                } else if (i12 == 2) {
                    izb.W(this.d[i12], gyb.bh, null);
                    this.d[i12].k(ki6.M0(2131742911, null));
                } else if (i12 == 3) {
                    izb.W(this.d[i12], gyb.Yg, null);
                    this.d[i12].k(ki6.M0(2131742407, null));
                }
                yva yvaVar4 = this.d[i12];
                boolean z5 = ki6.a0;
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
                addView(yvaVar4, l3f.d(-1, 20.0f, i14, f7, 32.0f, f8, 0.0f));
            }
            i12++;
        }
        yva yvaVar5 = new yva(context);
        this.e = yvaVar5;
        yvaVar5.setMaxLines(3);
        yvaVar5.setTextSize(15);
        izb.W(yvaVar5, gyb.ah, null);
        yvaVar5.setVisibility(8);
        if (ki6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(yvaVar5, l3f.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        gb9 gb9Var = new gb9(2131624333, bm.M(34.0f), bm.M(32.0f), true, null);
        this.h = gb9Var;
        this.n = new gb9(2131624045, bm.M(34.0f), bm.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(gb9Var);
        zv9 c0 = gyb.c0(gyb.v0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(c0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(c0);
        imageView.setImportantForAccessibility(2);
        addView((View) imageView, l3f.d(48, -1.0f, (ki6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new tg5(this, (byte) 5));
        this.a = new li5(bm.M(26.0f), bm.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mi5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        yva[] yvaVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            yvaVarArr = this.d;
            if (i4 >= yvaVarArr.length) {
                break;
            }
            yva yvaVar = yvaVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            yvaVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < yvaVarArr.length) {
                yva yvaVar2 = yvaVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = bm.M(-2.0f);
                }
                yvaVar2.setTranslationY(M2);
                yva yvaVar3 = yvaVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                yvaVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < yvaVarArr.length) {
            yva yvaVar4 = yvaVarArr[i3];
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
            yvaVar4.setTranslationY(M);
            yva yvaVar5 = yvaVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            yvaVar5.setAlpha(f2);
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
            if (ki6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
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
        mf0 mf0Var = this.b;
        int measuredWidth2 = (mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft();
        int measuredHeight2 = (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop();
        li5 li5Var = this.a;
        li5Var.f();
        if (this.f0 == 0.0f) {
            li5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        mf0Var.setScaleX(li5Var.b());
        mf0Var.setScaleY(li5Var.b());
        float b = li5Var.b();
        ii5 ii5Var = this.y;
        ii5Var.setScaleX(b);
        ii5Var.setScaleY(li5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.ze2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mi5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, ze2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = gyb.v0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            jb9 jb9Var = this.f;
            jb9Var.setColorFilter(porterDuffColorFilter);
            gyb.F1(jb9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public mf0 getAvatarImageView() {
        return this.b;
    }

    public li5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        yva yvaVar = this.e;
        if (TextUtils.isEmpty(yvaVar.getText()) || !this.c0) {
            yvaVar = this.d[4];
        }
        if (yvaVar.getLineCount() > 1) {
            return bm.M(8.0f) + yvaVar.getTop() + yvaVar.getTextHeight();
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
        return db7.C1(groupCallParticipant.peer);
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
                i = 2131742784;
            } else {
                i = 2131742847;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ki6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        yva[] yvaVarArr = this.d;
        if (z) {
            yvaVarArr[4].setTranslationY(0.0f);
        } else {
            yvaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        li5 li5Var = this.a;
        if (i > 0) {
            boolean z = this.a0;
            hi5 hi5Var = this.W;
            if (z) {
                bm.r(hi5Var);
            }
            if (!this.b0) {
                this.b0 = true;
                a(true, false);
            }
            li5Var.c(d);
            bm.g3(hi5Var, 500L);
            this.a0 = true;
            return;
        }
        li5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        mf0 mf0Var = this.b;
        if (mf0Var.getImageReceiver().R0 != z) {
            mf0Var.getImageReceiver().v0(z, true);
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
        if (ki6.a0) {
            i = bm.M(53.0f);
        } else {
            i = -bm.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        yva yvaVar = this.e;
        float f2 = 0.0f;
        yva[] yvaVarArr = this.d;
        if (c && f > 0.0f) {
            if (ki6.a0) {
                M2 = -bm.M(53.0f);
            } else {
                M2 = bm.M(53.0f);
            }
            float f3 = 1.0f - f;
            yvaVar.setTranslationX(M2 * f3);
            yvaVar.setVisibility(0);
            yvaVar.setAlpha(f);
            yvaVarArr[4].setAlpha(f3);
            yva yvaVar2 = yvaVarArr[4];
            boolean z2 = ki6.a0;
            int M3 = bm.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            yvaVar2.setTranslationX(M3 * f);
        } else {
            yvaVar.setVisibility(8);
            for (int i3 = 0; i3 < yvaVarArr.length; i3++) {
                if (!TextUtils.isEmpty(yvaVarArr[4].getText()) && yvaVarArr[4].getLineCount() > 1) {
                    yva yvaVar3 = yvaVarArr[i3];
                    int M4 = bm.M(92.0f);
                    if (ki6.a0) {
                        M = bm.M(48.0f);
                    } else {
                        M = bm.M(53.0f);
                    }
                    yvaVar3.h(M4, M);
                    yvaVarArr[i3].setFullAlpha(f);
                    yvaVarArr[i3].setTranslationX(0.0f);
                    yvaVarArr[i3].invalidate();
                } else {
                    yva yvaVar4 = yvaVarArr[i3];
                    if (ki6.a0) {
                        i2 = bm.M(53.0f);
                    } else {
                        i2 = -bm.M(53.0f);
                    }
                    yvaVar4.setTranslationX(i2 * f);
                    yvaVarArr[i3].h(0, 0);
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
        jb9 jb9Var = this.f;
        jb9Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        jb9Var.setScaleX(f5);
        jb9Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        yva yvaVar;
        yva[] yvaVarArr;
        yva yvaVar2;
        try {
            this.J.setColor(gyb.v0(null, gyb.Pg, false));
            int i = this.g0;
            if (i >= 0 && (yvaVar = this.e) != null && (yvaVarArr = this.d) != null && i < yvaVarArr.length && (yvaVar2 = yvaVarArr[i]) != null) {
                izb.a0(yvaVar2);
                yvaVar.setTextColor(yvaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(mi5 mi5Var) {
    }
}
