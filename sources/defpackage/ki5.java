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
public class ki5 extends FrameLayout implements xxb {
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
    public final fi5 S;
    public final fi5 T;
    public int U;
    public final fi5 V;
    public final fi5 W;
    public final ji5 a;
    public boolean a0;
    public final mf0 b;
    public boolean b0;
    public final wva c;
    public boolean c0;
    public final wva[] d;
    public final Drawable d0;
    public final wva e;
    public AnimatorSet e0;
    public final hb9 f;
    public float f0;
    public int g0;
    public final eb9 h;
    public final eb9 n;
    public final om r;
    public final om s;
    public um5 w;
    public Drawable x;
    public final gi5 y;

    public ki5(Context context) {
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
        this.d = new wva[5];
        this.S = new Runnable(this) {
            public final ki5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                ki5 ki5Var = this.b;
                switch (b) {
                    case 0:
                        ki5Var.n.O(0, null);
                        eb9 eb9Var = ki5Var.h;
                        eb9Var.O(0, null);
                        ki5Var.f.setAnimation(eb9Var);
                        return;
                    case 1:
                        hb9 hb9Var = ki5Var.f;
                        eb9 eb9Var2 = ki5Var.n;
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
                        eb9Var2.L(i10);
                        eb9Var2.O(i10 - 1, ki5Var.S);
                        hb9Var.setAnimation(eb9Var2);
                        eb9Var2.I(i9);
                        hb9Var.d();
                        return;
                    case 2:
                        ki5Var.a(true, true);
                        return;
                    case 3:
                        ki5Var.b0 = false;
                        ki5Var.a(true, true);
                        ki5Var.a.c(0.0d);
                        ki5Var.a0 = false;
                        return;
                    default:
                        ki5Var.a(true, true);
                        return;
                }
            }
        };
        this.T = new Runnable(this) {
            public final ki5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                ki5 ki5Var = this.b;
                switch (b) {
                    case 0:
                        ki5Var.n.O(0, null);
                        eb9 eb9Var = ki5Var.h;
                        eb9Var.O(0, null);
                        ki5Var.f.setAnimation(eb9Var);
                        return;
                    case 1:
                        hb9 hb9Var = ki5Var.f;
                        eb9 eb9Var2 = ki5Var.n;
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
                        eb9Var2.L(i10);
                        eb9Var2.O(i10 - 1, ki5Var.S);
                        hb9Var.setAnimation(eb9Var2);
                        eb9Var2.I(i9);
                        hb9Var.d();
                        return;
                    case 2:
                        ki5Var.a(true, true);
                        return;
                    case 3:
                        ki5Var.b0 = false;
                        ki5Var.a(true, true);
                        ki5Var.a.c(0.0d);
                        ki5Var.a0 = false;
                        return;
                    default:
                        ki5Var.a(true, true);
                        return;
                }
            }
        };
        this.U = eyb.ah;
        this.V = new Runnable(this) {
            public final ki5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                ki5 ki5Var = this.b;
                switch (b) {
                    case 0:
                        ki5Var.n.O(0, null);
                        eb9 eb9Var = ki5Var.h;
                        eb9Var.O(0, null);
                        ki5Var.f.setAnimation(eb9Var);
                        return;
                    case 1:
                        hb9 hb9Var = ki5Var.f;
                        eb9 eb9Var2 = ki5Var.n;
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
                        eb9Var2.L(i10);
                        eb9Var2.O(i10 - 1, ki5Var.S);
                        hb9Var.setAnimation(eb9Var2);
                        eb9Var2.I(i9);
                        hb9Var.d();
                        return;
                    case 2:
                        ki5Var.a(true, true);
                        return;
                    case 3:
                        ki5Var.b0 = false;
                        ki5Var.a(true, true);
                        ki5Var.a.c(0.0d);
                        ki5Var.a0 = false;
                        return;
                    default:
                        ki5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final ki5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                ki5 ki5Var = this.b;
                switch (b) {
                    case 0:
                        ki5Var.n.O(0, null);
                        eb9 eb9Var = ki5Var.h;
                        eb9Var.O(0, null);
                        ki5Var.f.setAnimation(eb9Var);
                        return;
                    case 1:
                        hb9 hb9Var = ki5Var.f;
                        eb9 eb9Var2 = ki5Var.n;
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
                        eb9Var2.L(i10);
                        eb9Var2.O(i10 - 1, ki5Var.S);
                        hb9Var.setAnimation(eb9Var2);
                        eb9Var2.I(i9);
                        hb9Var.d();
                        return;
                    case 2:
                        ki5Var.a(true, true);
                        return;
                    case 3:
                        ki5Var.b0 = false;
                        ki5Var.a(true, true);
                        ki5Var.a.c(0.0d);
                        ki5Var.a0 = false;
                        return;
                    default:
                        ki5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final ki5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i9 = 0;
                ki5 ki5Var = this.b;
                switch (b) {
                    case 0:
                        ki5Var.n.O(0, null);
                        eb9 eb9Var = ki5Var.h;
                        eb9Var.O(0, null);
                        ki5Var.f.setAnimation(eb9Var);
                        return;
                    case 1:
                        hb9 hb9Var = ki5Var.f;
                        eb9 eb9Var2 = ki5Var.n;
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
                        eb9Var2.L(i10);
                        eb9Var2.O(i10 - 1, ki5Var.S);
                        hb9Var.setAnimation(eb9Var2);
                        eb9Var2.I(i9);
                        hb9Var.d();
                        return;
                    case 2:
                        ki5Var.a(true, true);
                        return;
                    case 3:
                        ki5Var.b0 = false;
                        ki5Var.a(true, true);
                        ki5Var.a.c(0.0d);
                        ki5Var.a0 = false;
                        return;
                    default:
                        ki5Var.a(true, true);
                        return;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(eyb.v0(null, eyb.Pg, false));
        this.E = new ad0((ayb) null);
        setClipChildren(false);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(24.0f));
        boolean z = ii6.a0;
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
        addView(mf0Var, j3f.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
        gi5 gi5Var = new gi5(this, context);
        this.y = gi5Var;
        gi5Var.setSize(bm.M(26.0f));
        gi5Var.setProgressColor(-1);
        gi5Var.setNoProgress(false);
        boolean z2 = ii6.a0;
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
        addView(gi5Var, j3f.d(46, 46.0f, i10, f3, 6.0f, f4, 0.0f));
        bm.W3(gi5Var, false, 1.0f, true, false);
        wva wvaVar = new wva(context);
        this.c = wvaVar;
        gzb.W(wvaVar, eyb.Wg, null);
        wvaVar.setTypeface(bm.o());
        wvaVar.setTextSize(16);
        wvaVar.setDrawablePadding(bm.M(6.0f));
        if (ii6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        wvaVar.setGravity(i3 | 48);
        boolean z3 = ii6.a0;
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
        addView(wvaVar, j3f.d(-1, 20.0f, i11, f5, 10.0f, f6, 0.0f));
        this.r = new om(bm.M(20.0f), 9, wvaVar, false);
        this.s = new om(bm.M(20.0f), 9, wvaVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232837);
        this.d0 = drawable;
        gzb.x(this, drawable, eyb.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i12 = 0;
        while (true) {
            wva[] wvaVarArr = this.d;
            if (i12 >= wvaVarArr.length) {
                break;
            }
            wvaVarArr[i12] = new hi5(this, context, i12);
            this.d[i12].setTextSize(15);
            wva wvaVar2 = this.d[i12];
            if (ii6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            wvaVar2.setGravity(i6 | 48);
            if (i12 == 4) {
                this.d[i12].setBuildFullLayout(true);
                gzb.W(this.d[i12], eyb.ah, null);
                wva wvaVar3 = this.d[i12];
                boolean z4 = ii6.a0;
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
                addView(wvaVar3, j3f.d(-1, -2.0f, i13, f9, 32.0f, f10, 0.0f));
            } else {
                if (i12 == 0) {
                    gzb.W(this.d[i12], eyb.Yg, null);
                    this.d[i12].k(ii6.M0(2131748595, null));
                } else if (i12 == 1) {
                    gzb.W(this.d[i12], eyb.Zg, null);
                    this.d[i12].k(ii6.M0(2131744905, null));
                    this.d[i12].setDrawablePadding(bm.M(2.0f));
                } else if (i12 == 2) {
                    gzb.W(this.d[i12], eyb.bh, null);
                    this.d[i12].k(ii6.M0(2131742911, null));
                } else if (i12 == 3) {
                    gzb.W(this.d[i12], eyb.Yg, null);
                    this.d[i12].k(ii6.M0(2131742407, null));
                }
                wva wvaVar4 = this.d[i12];
                boolean z5 = ii6.a0;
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
                addView(wvaVar4, j3f.d(-1, 20.0f, i14, f7, 32.0f, f8, 0.0f));
            }
            i12++;
        }
        wva wvaVar5 = new wva(context);
        this.e = wvaVar5;
        wvaVar5.setMaxLines(3);
        wvaVar5.setTextSize(15);
        gzb.W(wvaVar5, eyb.ah, null);
        wvaVar5.setVisibility(8);
        if (ii6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(wvaVar5, j3f.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        eb9 eb9Var = new eb9(2131624333, bm.M(34.0f), bm.M(32.0f), true, null);
        this.h = eb9Var;
        this.n = new eb9(2131624045, bm.M(34.0f), bm.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(eb9Var);
        xv9 c0 = eyb.c0(eyb.v0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(c0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(c0);
        imageView.setImportantForAccessibility(2);
        addView((View) imageView, j3f.d(48, -1.0f, (ii6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new rg5(this, (byte) 5));
        this.a = new ji5(bm.M(26.0f), bm.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        wva[] wvaVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            wvaVarArr = this.d;
            if (i4 >= wvaVarArr.length) {
                break;
            }
            wva wvaVar = wvaVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            wvaVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < wvaVarArr.length) {
                wva wvaVar2 = wvaVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = bm.M(-2.0f);
                }
                wvaVar2.setTranslationY(M2);
                wva wvaVar3 = wvaVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                wvaVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < wvaVarArr.length) {
            wva wvaVar4 = wvaVarArr[i3];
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
            wvaVar4.setTranslationY(M);
            wva wvaVar5 = wvaVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            wvaVar5.setAlpha(f2);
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
            if (ii6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ii6.a0) {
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
        ji5 ji5Var = this.a;
        ji5Var.f();
        if (this.f0 == 0.0f) {
            ji5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        mf0Var.setScaleX(ji5Var.b());
        mf0Var.setScaleY(ji5Var.b());
        float b = ji5Var.b();
        gi5 gi5Var = this.y;
        gi5Var.setScaleX(b);
        gi5Var.setScaleY(ji5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.ze2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, ze2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = eyb.v0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            hb9 hb9Var = this.f;
            hb9Var.setColorFilter(porterDuffColorFilter);
            eyb.F1(hb9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public mf0 getAvatarImageView() {
        return this.b;
    }

    public ji5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        wva wvaVar = this.e;
        if (TextUtils.isEmpty(wvaVar.getText()) || !this.c0) {
            wvaVar = this.d[4];
        }
        if (wvaVar.getLineCount() > 1) {
            return bm.M(8.0f) + wvaVar.getTop() + wvaVar.getTextHeight();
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
        return bb7.C1(groupCallParticipant.peer);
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
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ii6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        wva[] wvaVarArr = this.d;
        if (z) {
            wvaVarArr[4].setTranslationY(0.0f);
        } else {
            wvaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        ji5 ji5Var = this.a;
        if (i > 0) {
            boolean z = this.a0;
            fi5 fi5Var = this.W;
            if (z) {
                bm.r(fi5Var);
            }
            if (!this.b0) {
                this.b0 = true;
                a(true, false);
            }
            ji5Var.c(d);
            bm.g3(fi5Var, 500L);
            this.a0 = true;
            return;
        }
        ji5Var.c(0.0d);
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
        if (ii6.a0) {
            i = bm.M(53.0f);
        } else {
            i = -bm.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        wva wvaVar = this.e;
        float f2 = 0.0f;
        wva[] wvaVarArr = this.d;
        if (c && f > 0.0f) {
            if (ii6.a0) {
                M2 = -bm.M(53.0f);
            } else {
                M2 = bm.M(53.0f);
            }
            float f3 = 1.0f - f;
            wvaVar.setTranslationX(M2 * f3);
            wvaVar.setVisibility(0);
            wvaVar.setAlpha(f);
            wvaVarArr[4].setAlpha(f3);
            wva wvaVar2 = wvaVarArr[4];
            boolean z2 = ii6.a0;
            int M3 = bm.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            wvaVar2.setTranslationX(M3 * f);
        } else {
            wvaVar.setVisibility(8);
            for (int i3 = 0; i3 < wvaVarArr.length; i3++) {
                if (!TextUtils.isEmpty(wvaVarArr[4].getText()) && wvaVarArr[4].getLineCount() > 1) {
                    wva wvaVar3 = wvaVarArr[i3];
                    int M4 = bm.M(92.0f);
                    if (ii6.a0) {
                        M = bm.M(48.0f);
                    } else {
                        M = bm.M(53.0f);
                    }
                    wvaVar3.h(M4, M);
                    wvaVarArr[i3].setFullAlpha(f);
                    wvaVarArr[i3].setTranslationX(0.0f);
                    wvaVarArr[i3].invalidate();
                } else {
                    wva wvaVar4 = wvaVarArr[i3];
                    if (ii6.a0) {
                        i2 = bm.M(53.0f);
                    } else {
                        i2 = -bm.M(53.0f);
                    }
                    wvaVar4.setTranslationX(i2 * f);
                    wvaVarArr[i3].h(0, 0);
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
        hb9 hb9Var = this.f;
        hb9Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        hb9Var.setScaleX(f5);
        hb9Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        wva wvaVar;
        wva[] wvaVarArr;
        wva wvaVar2;
        try {
            this.J.setColor(eyb.v0(null, eyb.Pg, false));
            int i = this.g0;
            if (i >= 0 && (wvaVar = this.e) != null && (wvaVarArr = this.d) != null && i < wvaVarArr.length && (wvaVar2 = wvaVarArr[i]) != null) {
                gzb.a0(wvaVar2);
                wvaVar.setTextColor(wvaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(ki5 ki5Var) {
    }
}
