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
public class tf5 extends FrameLayout implements otb {
    public final oc0 E;
    public le2 F;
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
    public final of5 S;
    public final of5 T;
    public int U;
    public final of5 V;
    public final of5 W;
    public final sf5 a;
    public boolean a0;
    public final af0 b;
    public boolean b0;
    public final tra c;
    public boolean c0;
    public final tra[] d;
    public final Drawable d0;
    public final tra e;
    public AnimatorSet e0;
    public final n79 f;
    public float f0;
    public int g0;
    public final k79 h;
    public final k79 n;
    public final bm r;
    public final bm s;
    public dk5 w;
    public Drawable x;
    public final pf5 y;

    public tf5(Context context) {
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
        this.d = new tra[5];
        this.S = new Runnable(this) {
            public final tf5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                tf5 tf5Var = this.b;
                switch (b) {
                    case 0:
                        tf5Var.n.O(0, null);
                        k79 k79Var = tf5Var.h;
                        k79Var.O(0, null);
                        tf5Var.f.setAnimation(k79Var);
                        return;
                    case 1:
                        n79 n79Var = tf5Var.f;
                        k79 k79Var2 = tf5Var.n;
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
                        k79Var2.L(i11);
                        k79Var2.O(i11 - 1, tf5Var.S);
                        n79Var.setAnimation(k79Var2);
                        k79Var2.I(i10);
                        n79Var.d();
                        return;
                    case 2:
                        tf5Var.a(true, true);
                        return;
                    case 3:
                        tf5Var.b0 = false;
                        tf5Var.a(true, true);
                        tf5Var.a.c(0.0d);
                        tf5Var.a0 = false;
                        return;
                    default:
                        tf5Var.a(true, true);
                        return;
                }
            }
        };
        this.T = new Runnable(this) {
            public final tf5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                tf5 tf5Var = this.b;
                switch (b) {
                    case 0:
                        tf5Var.n.O(0, null);
                        k79 k79Var = tf5Var.h;
                        k79Var.O(0, null);
                        tf5Var.f.setAnimation(k79Var);
                        return;
                    case 1:
                        n79 n79Var = tf5Var.f;
                        k79 k79Var2 = tf5Var.n;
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
                        k79Var2.L(i11);
                        k79Var2.O(i11 - 1, tf5Var.S);
                        n79Var.setAnimation(k79Var2);
                        k79Var2.I(i10);
                        n79Var.d();
                        return;
                    case 2:
                        tf5Var.a(true, true);
                        return;
                    case 3:
                        tf5Var.b0 = false;
                        tf5Var.a(true, true);
                        tf5Var.a.c(0.0d);
                        tf5Var.a0 = false;
                        return;
                    default:
                        tf5Var.a(true, true);
                        return;
                }
            }
        };
        this.U = wtb.ih;
        this.V = new Runnable(this) {
            public final tf5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                tf5 tf5Var = this.b;
                switch (b) {
                    case 0:
                        tf5Var.n.O(0, null);
                        k79 k79Var = tf5Var.h;
                        k79Var.O(0, null);
                        tf5Var.f.setAnimation(k79Var);
                        return;
                    case 1:
                        n79 n79Var = tf5Var.f;
                        k79 k79Var2 = tf5Var.n;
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
                        k79Var2.L(i11);
                        k79Var2.O(i11 - 1, tf5Var.S);
                        n79Var.setAnimation(k79Var2);
                        k79Var2.I(i10);
                        n79Var.d();
                        return;
                    case 2:
                        tf5Var.a(true, true);
                        return;
                    case 3:
                        tf5Var.b0 = false;
                        tf5Var.a(true, true);
                        tf5Var.a.c(0.0d);
                        tf5Var.a0 = false;
                        return;
                    default:
                        tf5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final tf5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                tf5 tf5Var = this.b;
                switch (b) {
                    case 0:
                        tf5Var.n.O(0, null);
                        k79 k79Var = tf5Var.h;
                        k79Var.O(0, null);
                        tf5Var.f.setAnimation(k79Var);
                        return;
                    case 1:
                        n79 n79Var = tf5Var.f;
                        k79 k79Var2 = tf5Var.n;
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
                        k79Var2.L(i11);
                        k79Var2.O(i11 - 1, tf5Var.S);
                        n79Var.setAnimation(k79Var2);
                        k79Var2.I(i10);
                        n79Var.d();
                        return;
                    case 2:
                        tf5Var.a(true, true);
                        return;
                    case 3:
                        tf5Var.b0 = false;
                        tf5Var.a(true, true);
                        tf5Var.a.c(0.0d);
                        tf5Var.a0 = false;
                        return;
                    default:
                        tf5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final tf5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                tf5 tf5Var = this.b;
                switch (b) {
                    case 0:
                        tf5Var.n.O(0, null);
                        k79 k79Var = tf5Var.h;
                        k79Var.O(0, null);
                        tf5Var.f.setAnimation(k79Var);
                        return;
                    case 1:
                        n79 n79Var = tf5Var.f;
                        k79 k79Var2 = tf5Var.n;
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
                        k79Var2.L(i11);
                        k79Var2.O(i11 - 1, tf5Var.S);
                        n79Var.setAnimation(k79Var2);
                        k79Var2.I(i10);
                        n79Var.d();
                        return;
                    case 2:
                        tf5Var.a(true, true);
                        return;
                    case 3:
                        tf5Var.b0 = false;
                        tf5Var.a(true, true);
                        tf5Var.a.c(0.0d);
                        tf5Var.a0 = false;
                        return;
                    default:
                        tf5Var.a(true, true);
                        return;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(wtb.w0(null, wtb.Xg, false));
        this.E = new oc0((rtb) null);
        setClipChildren(false);
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(24.0f));
        boolean z = of6.a0;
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
        addView(af0Var, sye.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        pf5 pf5Var = new pf5(this, context);
        this.y = pf5Var;
        pf5Var.setSize(ol.M(26.0f));
        pf5Var.setProgressColor(-1);
        pf5Var.setNoProgress(false);
        boolean z2 = of6.a0;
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
        addView(pf5Var, sye.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        ol.U3(pf5Var, false, 1.0f, true, false);
        tra traVar = new tra(context);
        this.c = traVar;
        uub.W(traVar, wtb.eh, null);
        traVar.setTypeface(ol.o());
        traVar.setTextSize(16);
        traVar.setDrawablePadding(ol.M(6.0f));
        if (of6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        traVar.setGravity(i3 | 48);
        boolean z3 = of6.a0;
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
        addView(traVar, sye.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new bm(ol.M(20.0f), 9, traVar, false);
        this.s = new bm(ol.M(20.0f), 9, traVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232830);
        this.d0 = drawable;
        uub.x(this, drawable, wtb.hh, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            tra[] traVarArr = this.d;
            if (i13 >= traVarArr.length) {
                break;
            }
            traVarArr[i13] = new qf5(this, context, i13);
            this.d[i13].setTextSize(15);
            tra traVar2 = this.d[i13];
            if (of6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            traVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                uub.W(this.d[i13], wtb.ih, null);
                tra traVar3 = this.d[i13];
                boolean z4 = of6.a0;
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
                addView(traVar3, sye.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    uub.W(this.d[i13], wtb.gh, null);
                    this.d[i13].k(of6.M0(2131748620, null));
                } else if (i13 == 1) {
                    uub.W(this.d[i13], wtb.hh, null);
                    this.d[i13].k(of6.M0(2131744986, null));
                    this.d[i13].setDrawablePadding(ol.M(2.0f));
                } else if (i13 == 2) {
                    uub.W(this.d[i13], wtb.jh, null);
                    this.d[i13].k(of6.M0(2131742995, null));
                } else if (i13 == 3) {
                    uub.W(this.d[i13], wtb.gh, null);
                    this.d[i13].k(of6.M0(2131742494, null));
                }
                tra traVar4 = this.d[i13];
                boolean z5 = of6.a0;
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
                addView(traVar4, sye.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        tra traVar5 = new tra(context);
        this.e = traVar5;
        traVar5.setMaxLines(3);
        traVar5.setTextSize(15);
        uub.W(traVar5, wtb.ih, null);
        traVar5.setVisibility(8);
        if (of6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(traVar5, sye.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        k79 k79Var = new k79(2131624332, ol.M(34.0f), ol.M(32.0f), true, null);
        this.h = k79Var;
        this.n = new k79(2131624044, ol.M(34.0f), ol.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(k79Var);
        eg0 f0 = wtb.f0(wtb.w0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(f0);
        imageView.setImportantForAccessibility(2);
        if (of6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, sye.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new me5(this, (byte) 3));
        this.a = new sf5(ol.M(26.0f), ol.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        tra[] traVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            traVarArr = this.d;
            if (i4 >= traVarArr.length) {
                break;
            }
            tra traVar = traVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            traVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < traVarArr.length) {
                tra traVar2 = traVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = ol.M(-2.0f);
                }
                traVar2.setTranslationY(M2);
                tra traVar3 = traVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                traVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < traVarArr.length) {
            tra traVar4 = traVarArr[i3];
            if (i3 == i) {
                M = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                M = ol.M(f);
            }
            traVar4.setTranslationY(M);
            tra traVar5 = traVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            traVar5.setAlpha(f2);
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
            if (of6.a0) {
                M = 0.0f;
            } else {
                M = ol.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (of6.a0) {
                i = ol.M(68.0f);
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
        af0 af0Var = this.b;
        int measuredWidth2 = (af0Var.getMeasuredWidth() / 2) + af0Var.getLeft();
        int measuredHeight2 = (af0Var.getMeasuredHeight() / 2) + af0Var.getTop();
        sf5 sf5Var = this.a;
        sf5Var.f();
        if (this.f0 == 0.0f) {
            sf5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        af0Var.setScaleX(sf5Var.b());
        af0Var.setScaleY(sf5Var.b());
        float b = sf5Var.b();
        pf5 pf5Var = this.y;
        pf5Var.setScaleX(b);
        pf5Var.setScaleY(sf5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.le2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, le2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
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
            n79 n79Var = this.f;
            n79Var.setColorFilter(porterDuffColorFilter);
            wtb.F1(n79Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public af0 getAvatarImageView() {
        return this.b;
    }

    public sf5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        tra traVar = this.e;
        if (TextUtils.isEmpty(traVar.getText()) || !this.c0) {
            traVar = this.d[4];
        }
        if (traVar.getLineCount() > 1) {
            return ol.M(8.0f) + traVar.getTop() + traVar.getTextHeight();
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
        return s87.B1(groupCallParticipant.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        bm bmVar = this.s;
        if (bmVar != null) {
            bmVar.a();
        }
        bm bmVar2 = this.r;
        if (bmVar2 != null) {
            bmVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            ol.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        bm bmVar = this.s;
        if (bmVar != null) {
            bmVar.b();
        }
        bm bmVar2 = this.r;
        if (bmVar2 != null) {
            bmVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            if (groupCallParticipant.muted && !groupCallParticipant.can_self_unmute) {
                i = 2131742868;
            } else {
                i = 2131742931;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, of6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        tra[] traVarArr = this.d;
        if (z) {
            traVarArr[4].setTranslationY(0.0f);
        } else {
            traVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        sf5 sf5Var = this.a;
        if (i > 0) {
            boolean z = this.a0;
            of5 of5Var = this.W;
            if (z) {
                ol.r(of5Var);
            }
            if (!this.b0) {
                this.b0 = true;
                a(true, false);
            }
            sf5Var.c(d);
            ol.e3(of5Var, 500L);
            this.a0 = true;
            return;
        }
        sf5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        af0 af0Var = this.b;
        if (af0Var.getImageReceiver().R0 != z) {
            af0Var.getImageReceiver().v0(z, true);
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
        if (of6.a0) {
            i = ol.M(53.0f);
        } else {
            i = -ol.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        tra traVar = this.e;
        float f2 = 0.0f;
        tra[] traVarArr = this.d;
        if (c && f > 0.0f) {
            if (of6.a0) {
                M2 = -ol.M(53.0f);
            } else {
                M2 = ol.M(53.0f);
            }
            float f3 = 1.0f - f;
            traVar.setTranslationX(M2 * f3);
            traVar.setVisibility(0);
            traVar.setAlpha(f);
            traVarArr[4].setAlpha(f3);
            tra traVar2 = traVarArr[4];
            boolean z2 = of6.a0;
            int M3 = ol.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            traVar2.setTranslationX(M3 * f);
        } else {
            traVar.setVisibility(8);
            for (int i3 = 0; i3 < traVarArr.length; i3++) {
                if (!TextUtils.isEmpty(traVarArr[4].getText()) && traVarArr[4].getLineCount() > 1) {
                    tra traVar3 = traVarArr[i3];
                    int M4 = ol.M(92.0f);
                    if (of6.a0) {
                        M = ol.M(48.0f);
                    } else {
                        M = ol.M(53.0f);
                    }
                    traVar3.h(M4, M);
                    traVarArr[i3].setFullAlpha(f);
                    traVarArr[i3].setTranslationX(0.0f);
                    traVarArr[i3].invalidate();
                } else {
                    tra traVar4 = traVarArr[i3];
                    if (of6.a0) {
                        i2 = ol.M(53.0f);
                    } else {
                        i2 = -ol.M(53.0f);
                    }
                    traVar4.setTranslationX(i2 * f);
                    traVarArr[i3].h(0, 0);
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
        n79 n79Var = this.f;
        n79Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        n79Var.setScaleX(f5);
        n79Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        tra traVar;
        tra[] traVarArr;
        tra traVar2;
        try {
            this.J.setColor(wtb.w0(null, wtb.Xg, false));
            int i = this.g0;
            if (i >= 0 && (traVar = this.e) != null && (traVarArr = this.d) != null && i < traVarArr.length && (traVar2 = traVarArr[i]) != null) {
                uub.a0(traVar2);
                traVar.setTextColor(traVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(tf5 tf5Var) {
    }
}
