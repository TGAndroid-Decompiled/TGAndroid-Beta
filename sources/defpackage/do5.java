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
public class do5 extends FrameLayout implements hrd {
    public final je0 H;
    public wg2 I;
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
    public final yn5 V;
    public final yn5 W;
    public final co5 a;
    public int a0;
    public final vg0 b;
    public final yn5 b0;
    public final i5b c;
    public final yn5 c0;
    public final i5b[] d;
    public boolean d0;
    public final i5b e;
    public boolean e0;
    public final tj9 f;
    public boolean f0;
    public final Drawable g0;
    public final qj9 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final qj9 n;
    public final nn r;
    public final nn s;
    public ms5 w;
    public Drawable x;
    public final zn5 y;

    public do5(Context context) {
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
        this.d = new i5b[5];
        this.V = new Runnable(this) {
            public final do5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                do5 do5Var = this.b;
                switch (b) {
                    case 0:
                        do5Var.n.O(0, null);
                        qj9 qj9Var = do5Var.h;
                        qj9Var.O(0, null);
                        do5Var.f.setAnimation(qj9Var);
                        return;
                    case 1:
                        tj9 tj9Var = do5Var.f;
                        qj9 qj9Var2 = do5Var.n;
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
                        qj9Var2.L(i11);
                        qj9Var2.O(i11 - 1, do5Var.V);
                        tj9Var.setAnimation(qj9Var2);
                        qj9Var2.I(i10);
                        tj9Var.d();
                        return;
                    case 2:
                        do5Var.a(true, true);
                        return;
                    case 3:
                        do5Var.e0 = false;
                        do5Var.a(true, true);
                        do5Var.a.c(0.0d);
                        do5Var.d0 = false;
                        return;
                    default:
                        do5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final do5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                do5 do5Var = this.b;
                switch (b) {
                    case 0:
                        do5Var.n.O(0, null);
                        qj9 qj9Var = do5Var.h;
                        qj9Var.O(0, null);
                        do5Var.f.setAnimation(qj9Var);
                        return;
                    case 1:
                        tj9 tj9Var = do5Var.f;
                        qj9 qj9Var2 = do5Var.n;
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
                        qj9Var2.L(i11);
                        qj9Var2.O(i11 - 1, do5Var.V);
                        tj9Var.setAnimation(qj9Var2);
                        qj9Var2.I(i10);
                        tj9Var.d();
                        return;
                    case 2:
                        do5Var.a(true, true);
                        return;
                    case 3:
                        do5Var.e0 = false;
                        do5Var.a(true, true);
                        do5Var.a.c(0.0d);
                        do5Var.d0 = false;
                        return;
                    default:
                        do5Var.a(true, true);
                        return;
                }
            }
        };
        this.a0 = ord.ah;
        this.b0 = new Runnable(this) {
            public final do5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                do5 do5Var = this.b;
                switch (b) {
                    case 0:
                        do5Var.n.O(0, null);
                        qj9 qj9Var = do5Var.h;
                        qj9Var.O(0, null);
                        do5Var.f.setAnimation(qj9Var);
                        return;
                    case 1:
                        tj9 tj9Var = do5Var.f;
                        qj9 qj9Var2 = do5Var.n;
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
                        qj9Var2.L(i11);
                        qj9Var2.O(i11 - 1, do5Var.V);
                        tj9Var.setAnimation(qj9Var2);
                        qj9Var2.I(i10);
                        tj9Var.d();
                        return;
                    case 2:
                        do5Var.a(true, true);
                        return;
                    case 3:
                        do5Var.e0 = false;
                        do5Var.a(true, true);
                        do5Var.a.c(0.0d);
                        do5Var.d0 = false;
                        return;
                    default:
                        do5Var.a(true, true);
                        return;
                }
            }
        };
        this.c0 = new Runnable(this) {
            public final do5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                do5 do5Var = this.b;
                switch (b) {
                    case 0:
                        do5Var.n.O(0, null);
                        qj9 qj9Var = do5Var.h;
                        qj9Var.O(0, null);
                        do5Var.f.setAnimation(qj9Var);
                        return;
                    case 1:
                        tj9 tj9Var = do5Var.f;
                        qj9 qj9Var2 = do5Var.n;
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
                        qj9Var2.L(i11);
                        qj9Var2.O(i11 - 1, do5Var.V);
                        tj9Var.setAnimation(qj9Var2);
                        qj9Var2.I(i10);
                        tj9Var.d();
                        return;
                    case 2:
                        do5Var.a(true, true);
                        return;
                    case 3:
                        do5Var.e0 = false;
                        do5Var.a(true, true);
                        do5Var.a.c(0.0d);
                        do5Var.d0 = false;
                        return;
                    default:
                        do5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final do5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                do5 do5Var = this.b;
                switch (b) {
                    case 0:
                        do5Var.n.O(0, null);
                        qj9 qj9Var = do5Var.h;
                        qj9Var.O(0, null);
                        do5Var.f.setAnimation(qj9Var);
                        return;
                    case 1:
                        tj9 tj9Var = do5Var.f;
                        qj9 qj9Var2 = do5Var.n;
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
                        qj9Var2.L(i11);
                        qj9Var2.O(i11 - 1, do5Var.V);
                        tj9Var.setAnimation(qj9Var2);
                        qj9Var2.I(i10);
                        tj9Var.d();
                        return;
                    case 2:
                        do5Var.a(true, true);
                        return;
                    case 3:
                        do5Var.e0 = false;
                        do5Var.a(true, true);
                        do5Var.a.c(0.0d);
                        do5Var.d0 = false;
                        return;
                    default:
                        do5Var.a(true, true);
                        return;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(ord.v0(null, ord.Pg, false));
        this.H = new je0((krd) null);
        setClipChildren(false);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(24.0f));
        boolean z = qo6.a0;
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
        addView(vg0Var, tzg.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        zn5 zn5Var = new zn5(this, context);
        this.y = zn5Var;
        zn5Var.setSize(an.M(26.0f));
        zn5Var.setProgressColor(-1);
        zn5Var.setNoProgress(false);
        boolean z2 = qo6.a0;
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
        addView(zn5Var, tzg.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        an.Y3(zn5Var, false, 1.0f, true, false);
        i5b i5bVar = new i5b(context);
        this.c = i5bVar;
        qsd.W(i5bVar, ord.Wg, null);
        i5bVar.setTypeface(an.o());
        i5bVar.setTextSize(16);
        i5bVar.setDrawablePadding(an.M(6.0f));
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        i5bVar.setGravity(i3 | 48);
        boolean z3 = qo6.a0;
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
        addView(i5bVar, tzg.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new nn(an.M(20.0f), 9, i5bVar, false);
        this.s = new nn(an.M(20.0f), 9, i5bVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232842);
        this.g0 = drawable;
        qsd.x(this, drawable, ord.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            i5b[] i5bVarArr = this.d;
            if (i13 >= i5bVarArr.length) {
                break;
            }
            i5bVarArr[i13] = new ao5(this, context, i13);
            this.d[i13].setTextSize(15);
            i5b i5bVar2 = this.d[i13];
            if (qo6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            i5bVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                qsd.W(this.d[i13], ord.ah, null);
                i5b i5bVar3 = this.d[i13];
                boolean z4 = qo6.a0;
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
                addView(i5bVar3, tzg.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    qsd.W(this.d[i13], ord.Yg, null);
                    this.d[i13].k(qo6.M0(2131748516, null));
                } else if (i13 == 1) {
                    qsd.W(this.d[i13], ord.Zg, null);
                    this.d[i13].k(qo6.M0(2131744798, null));
                    this.d[i13].setDrawablePadding(an.M(2.0f));
                } else if (i13 == 2) {
                    qsd.W(this.d[i13], ord.bh, null);
                    this.d[i13].k(qo6.M0(2131742802, null));
                } else if (i13 == 3) {
                    qsd.W(this.d[i13], ord.Yg, null);
                    this.d[i13].k(qo6.M0(2131742296, null));
                }
                i5b i5bVar4 = this.d[i13];
                boolean z5 = qo6.a0;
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
                addView(i5bVar4, tzg.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        i5b i5bVar5 = new i5b(context);
        this.e = i5bVar5;
        i5bVar5.setMaxLines(3);
        i5bVar5.setTextSize(15);
        qsd.W(i5bVar5, ord.ah, null);
        i5bVar5.setVisibility(8);
        if (qo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(i5bVar5, tzg.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        qj9 qj9Var = new qj9(2131624350, an.M(34.0f), an.M(32.0f), true, null);
        this.h = qj9Var;
        this.n = new qj9(2131624060, an.M(34.0f), an.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(qj9Var);
        e4a d0 = ord.d0(ord.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(d0);
        imageView.setImportantForAccessibility(2);
        if (qo6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, tzg.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new t75(this, (byte) 8));
        this.a = new co5(an.M(26.0f), an.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        i5b[] i5bVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i5bVarArr = this.d;
            if (i4 >= i5bVarArr.length) {
                break;
            }
            i5b i5bVar = i5bVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            i5bVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < i5bVarArr.length) {
                i5b i5bVar2 = i5bVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = an.M(-2.0f);
                }
                i5bVar2.setTranslationY(M2);
                i5b i5bVar3 = i5bVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                i5bVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < i5bVarArr.length) {
            i5b i5bVar4 = i5bVarArr[i3];
            if (i3 == i) {
                M = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                M = an.M(f);
            }
            i5bVar4.setTranslationY(M);
            i5b i5bVar5 = i5bVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            i5bVar5.setAlpha(f2);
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
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(68.0f);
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
        vg0 vg0Var = this.b;
        int measuredWidth2 = (vg0Var.getMeasuredWidth() / 2) + vg0Var.getLeft();
        int measuredHeight2 = (vg0Var.getMeasuredHeight() / 2) + vg0Var.getTop();
        co5 co5Var = this.a;
        co5Var.f();
        if (this.i0 == 0.0f) {
            co5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        vg0Var.setScaleX(co5Var.b());
        vg0Var.setScaleY(co5Var.b());
        float b = co5Var.b();
        zn5 zn5Var = this.y;
        zn5Var.setScaleX(b);
        zn5Var.setScaleY(co5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.wg2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, wg2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = ord.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            tj9 tj9Var = this.f;
            tj9Var.setColorFilter(porterDuffColorFilter);
            ord.G1(tj9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public vg0 getAvatarImageView() {
        return this.b;
    }

    public co5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        i5b i5bVar = this.e;
        if (TextUtils.isEmpty(i5bVar.getText()) || !this.f0) {
            i5bVar = this.d[4];
        }
        if (i5bVar.getLineCount() > 1) {
            return an.M(8.0f) + i5bVar.getTop() + i5bVar.getTextHeight();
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
        return vh7.F1(groupCallParticipant.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        nn nnVar = this.s;
        if (nnVar != null) {
            nnVar.a();
        }
        nn nnVar2 = this.r;
        if (nnVar2 != null) {
            nnVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d0) {
            an.r(this.c0);
            this.d0 = false;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        nn nnVar = this.s;
        if (nnVar != null) {
            nnVar.b();
        }
        nn nnVar2 = this.r;
        if (nnVar2 != null) {
            nnVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.J;
            if (groupCallParticipant.muted && !groupCallParticipant.can_self_unmute) {
                i = 2131742675;
            } else {
                i = 2131742738;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, qo6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        i5b[] i5bVarArr = this.d;
        if (z) {
            i5bVarArr[4].setTranslationY(0.0f);
        } else {
            i5bVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        co5 co5Var = this.a;
        if (i > 0) {
            boolean z = this.d0;
            yn5 yn5Var = this.c0;
            if (z) {
                an.r(yn5Var);
            }
            if (!this.e0) {
                this.e0 = true;
                a(true, false);
            }
            co5Var.c(d);
            an.i3(yn5Var, 500L);
            this.d0 = true;
            return;
        }
        co5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        vg0 vg0Var = this.b;
        if (vg0Var.getImageReceiver().U0 != z) {
            vg0Var.getImageReceiver().u0(z, true);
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
        if (qo6.a0) {
            i = an.M(53.0f);
        } else {
            i = -an.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        i5b i5bVar = this.e;
        float f2 = 0.0f;
        i5b[] i5bVarArr = this.d;
        if (c && f > 0.0f) {
            if (qo6.a0) {
                M2 = -an.M(53.0f);
            } else {
                M2 = an.M(53.0f);
            }
            float f3 = 1.0f - f;
            i5bVar.setTranslationX(M2 * f3);
            i5bVar.setVisibility(0);
            i5bVar.setAlpha(f);
            i5bVarArr[4].setAlpha(f3);
            i5b i5bVar2 = i5bVarArr[4];
            boolean z2 = qo6.a0;
            int M3 = an.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            i5bVar2.setTranslationX(M3 * f);
        } else {
            i5bVar.setVisibility(8);
            for (int i3 = 0; i3 < i5bVarArr.length; i3++) {
                if (!TextUtils.isEmpty(i5bVarArr[4].getText()) && i5bVarArr[4].getLineCount() > 1) {
                    i5b i5bVar3 = i5bVarArr[i3];
                    int M4 = an.M(92.0f);
                    if (qo6.a0) {
                        M = an.M(48.0f);
                    } else {
                        M = an.M(53.0f);
                    }
                    i5bVar3.h(M4, M);
                    i5bVarArr[i3].setFullAlpha(f);
                    i5bVarArr[i3].setTranslationX(0.0f);
                    i5bVarArr[i3].invalidate();
                } else {
                    i5b i5bVar4 = i5bVarArr[i3];
                    if (qo6.a0) {
                        i2 = an.M(53.0f);
                    } else {
                        i2 = -an.M(53.0f);
                    }
                    i5bVar4.setTranslationX(i2 * f);
                    i5bVarArr[i3].h(0, 0);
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
        tj9 tj9Var = this.f;
        tj9Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        tj9Var.setScaleX(f5);
        tj9Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        i5b i5bVar;
        i5b[] i5bVarArr;
        i5b i5bVar2;
        try {
            this.M.setColor(ord.v0(null, ord.Pg, false));
            int i = this.j0;
            if (i >= 0 && (i5bVar = this.e) != null && (i5bVarArr = this.d) != null && i < i5bVarArr.length && (i5bVar2 = i5bVarArr[i]) != null) {
                qsd.a0(i5bVar2);
                i5bVar.setTextColor(i5bVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(do5 do5Var) {
    }
}
