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
public class ig5 extends FrameLayout implements kvb {
    public final uc0 E;
    public qe2 F;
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
    public final dg5 S;
    public final dg5 T;
    public int U;
    public final dg5 V;
    public final dg5 W;
    public final hg5 a;
    public boolean a0;
    public final gf0 b;
    public boolean b0;
    public final tta c;
    public boolean c0;
    public final tta[] d;
    public final Drawable d0;
    public final tta e;
    public AnimatorSet e0;
    public final g99 f;
    public float f0;
    public int g0;
    public final d99 h;
    public final d99 n;
    public final hm r;
    public final hm s;
    public tk5 w;
    public Drawable x;
    public final eg5 y;

    public ig5(Context context) {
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
        this.d = new tta[5];
        this.S = new Runnable(this) {
            public final ig5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ig5 ig5Var = this.b;
                switch (b) {
                    case 0:
                        ig5Var.n.O(0, null);
                        d99 d99Var = ig5Var.h;
                        d99Var.O(0, null);
                        ig5Var.f.setAnimation(d99Var);
                        return;
                    case 1:
                        g99 g99Var = ig5Var.f;
                        d99 d99Var2 = ig5Var.n;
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
                        d99Var2.L(i11);
                        d99Var2.O(i11 - 1, ig5Var.S);
                        g99Var.setAnimation(d99Var2);
                        d99Var2.I(i10);
                        g99Var.d();
                        return;
                    case 2:
                        ig5Var.a(true, true);
                        return;
                    case 3:
                        ig5Var.b0 = false;
                        ig5Var.a(true, true);
                        ig5Var.a.c(0.0d);
                        ig5Var.a0 = false;
                        return;
                    default:
                        ig5Var.a(true, true);
                        return;
                }
            }
        };
        this.T = new Runnable(this) {
            public final ig5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ig5 ig5Var = this.b;
                switch (b) {
                    case 0:
                        ig5Var.n.O(0, null);
                        d99 d99Var = ig5Var.h;
                        d99Var.O(0, null);
                        ig5Var.f.setAnimation(d99Var);
                        return;
                    case 1:
                        g99 g99Var = ig5Var.f;
                        d99 d99Var2 = ig5Var.n;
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
                        d99Var2.L(i11);
                        d99Var2.O(i11 - 1, ig5Var.S);
                        g99Var.setAnimation(d99Var2);
                        d99Var2.I(i10);
                        g99Var.d();
                        return;
                    case 2:
                        ig5Var.a(true, true);
                        return;
                    case 3:
                        ig5Var.b0 = false;
                        ig5Var.a(true, true);
                        ig5Var.a.c(0.0d);
                        ig5Var.a0 = false;
                        return;
                    default:
                        ig5Var.a(true, true);
                        return;
                }
            }
        };
        this.U = svb.gh;
        this.V = new Runnable(this) {
            public final ig5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ig5 ig5Var = this.b;
                switch (b) {
                    case 0:
                        ig5Var.n.O(0, null);
                        d99 d99Var = ig5Var.h;
                        d99Var.O(0, null);
                        ig5Var.f.setAnimation(d99Var);
                        return;
                    case 1:
                        g99 g99Var = ig5Var.f;
                        d99 d99Var2 = ig5Var.n;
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
                        d99Var2.L(i11);
                        d99Var2.O(i11 - 1, ig5Var.S);
                        g99Var.setAnimation(d99Var2);
                        d99Var2.I(i10);
                        g99Var.d();
                        return;
                    case 2:
                        ig5Var.a(true, true);
                        return;
                    case 3:
                        ig5Var.b0 = false;
                        ig5Var.a(true, true);
                        ig5Var.a.c(0.0d);
                        ig5Var.a0 = false;
                        return;
                    default:
                        ig5Var.a(true, true);
                        return;
                }
            }
        };
        this.W = new Runnable(this) {
            public final ig5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ig5 ig5Var = this.b;
                switch (b) {
                    case 0:
                        ig5Var.n.O(0, null);
                        d99 d99Var = ig5Var.h;
                        d99Var.O(0, null);
                        ig5Var.f.setAnimation(d99Var);
                        return;
                    case 1:
                        g99 g99Var = ig5Var.f;
                        d99 d99Var2 = ig5Var.n;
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
                        d99Var2.L(i11);
                        d99Var2.O(i11 - 1, ig5Var.S);
                        g99Var.setAnimation(d99Var2);
                        d99Var2.I(i10);
                        g99Var.d();
                        return;
                    case 2:
                        ig5Var.a(true, true);
                        return;
                    case 3:
                        ig5Var.b0 = false;
                        ig5Var.a(true, true);
                        ig5Var.a.c(0.0d);
                        ig5Var.a0 = false;
                        return;
                    default:
                        ig5Var.a(true, true);
                        return;
                }
            }
        };
        new Runnable(this) {
            public final ig5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                int i10 = 0;
                ig5 ig5Var = this.b;
                switch (b) {
                    case 0:
                        ig5Var.n.O(0, null);
                        d99 d99Var = ig5Var.h;
                        d99Var.O(0, null);
                        ig5Var.f.setAnimation(d99Var);
                        return;
                    case 1:
                        g99 g99Var = ig5Var.f;
                        d99 d99Var2 = ig5Var.n;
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
                        d99Var2.L(i11);
                        d99Var2.O(i11 - 1, ig5Var.S);
                        g99Var.setAnimation(d99Var2);
                        d99Var2.I(i10);
                        g99Var.d();
                        return;
                    case 2:
                        ig5Var.a(true, true);
                        return;
                    case 3:
                        ig5Var.b0 = false;
                        ig5Var.a(true, true);
                        ig5Var.a.c(0.0d);
                        ig5Var.a0 = false;
                        return;
                    default:
                        ig5Var.a(true, true);
                        return;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(svb.x0(null, svb.Vg, false));
        this.E = new uc0((nvb) null);
        setClipChildren(false);
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        gf0Var.setRoundRadius(ul.M(24.0f));
        boolean z = fg6.a0;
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
        addView(gf0Var, n0f.d(46, 46.0f, i10, f, 6.0f, f2, 0.0f));
        eg5 eg5Var = new eg5(this, context);
        this.y = eg5Var;
        eg5Var.setSize(ul.M(26.0f));
        eg5Var.setProgressColor(-1);
        eg5Var.setNoProgress(false);
        boolean z2 = fg6.a0;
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
        addView(eg5Var, n0f.d(46, 46.0f, i11, f3, 6.0f, f4, 0.0f));
        ul.V3(eg5Var, false, 1.0f, true, false);
        tta ttaVar = new tta(context);
        this.c = ttaVar;
        qwb.W(ttaVar, svb.ch, null);
        ttaVar.setTypeface(ul.o());
        ttaVar.setTextSize(16);
        ttaVar.setDrawablePadding(ul.M(6.0f));
        if (fg6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        ttaVar.setGravity(i3 | 48);
        boolean z3 = fg6.a0;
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
        addView(ttaVar, n0f.d(-1, 20.0f, i12, f5, 10.0f, f6, 0.0f));
        this.r = new hm(ul.M(20.0f), 9, ttaVar, false);
        this.s = new hm(ul.M(20.0f), 9, ttaVar, false);
        Drawable drawable = context.getResources().getDrawable(2131232834);
        this.d0 = drawable;
        qwb.x(this, drawable, svb.fh, null, PorterDuff.Mode.MULTIPLY);
        int i13 = 0;
        while (true) {
            tta[] ttaVarArr = this.d;
            if (i13 >= ttaVarArr.length) {
                break;
            }
            ttaVarArr[i13] = new fg5(this, context, i13);
            this.d[i13].setTextSize(15);
            tta ttaVar2 = this.d[i13];
            if (fg6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            ttaVar2.setGravity(i7 | 48);
            if (i13 == 4) {
                this.d[i13].setBuildFullLayout(true);
                qwb.W(this.d[i13], svb.gh, null);
                tta ttaVar3 = this.d[i13];
                boolean z4 = fg6.a0;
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
                addView(ttaVar3, n0f.d(-1, -2.0f, i14, f9, 32.0f, f10, 0.0f));
            } else {
                if (i13 == 0) {
                    qwb.W(this.d[i13], svb.eh, null);
                    this.d[i13].k(fg6.M0(2131748621, null));
                } else if (i13 == 1) {
                    qwb.W(this.d[i13], svb.fh, null);
                    this.d[i13].k(fg6.M0(2131744944, null));
                    this.d[i13].setDrawablePadding(ul.M(2.0f));
                } else if (i13 == 2) {
                    qwb.W(this.d[i13], svb.hh, null);
                    this.d[i13].k(fg6.M0(2131742951, null));
                } else if (i13 == 3) {
                    qwb.W(this.d[i13], svb.eh, null);
                    this.d[i13].k(fg6.M0(2131742450, null));
                }
                tta ttaVar4 = this.d[i13];
                boolean z5 = fg6.a0;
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
                addView(ttaVar4, n0f.d(-1, 20.0f, i15, f7, 32.0f, f8, 0.0f));
            }
            i13++;
        }
        tta ttaVar5 = new tta(context);
        this.e = ttaVar5;
        ttaVar5.setMaxLines(3);
        ttaVar5.setTextSize(15);
        qwb.W(ttaVar5, svb.gh, null);
        ttaVar5.setVisibility(8);
        if (fg6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(ttaVar5, n0f.d(-1, 60.0f, i5 | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        d99 d99Var = new d99(2131624333, ul.M(34.0f), ul.M(32.0f), true, null);
        this.h = d99Var;
        this.n = new d99(2131624045, ul.M(34.0f), ul.M(32.0f), true, null);
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(d99Var);
        kg0 f0 = svb.f0(svb.x0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        imageView.setBackground(f0);
        imageView.setImportantForAccessibility(2);
        if (fg6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView((View) imageView, n0f.d(48, -1.0f, i6 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        imageView.setOnClickListener(new bf5(this, (byte) 3));
        this.a = new hg5(ul.M(26.0f), ul.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    public final void a(boolean r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig5.a(boolean, boolean):void");
    }

    public final void b(int i) {
        tta[] ttaVarArr;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ttaVarArr = this.d;
            if (i4 >= ttaVarArr.length) {
                break;
            }
            tta ttaVar = ttaVarArr[i4];
            if (i4 == i) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            ttaVar.setImportantForAccessibility(i2);
            i4++;
        }
        if (i == 0) {
            while (i3 < ttaVarArr.length) {
                tta ttaVar2 = ttaVarArr[i3];
                if (i3 == i) {
                    M2 = 0.0f;
                } else {
                    M2 = ul.M(-2.0f);
                }
                ttaVar2.setTranslationY(M2);
                tta ttaVar3 = ttaVarArr[i3];
                if (i3 == i) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ttaVar3.setAlpha(f3);
                i3++;
            }
            return;
        }
        while (i3 < ttaVarArr.length) {
            tta ttaVar4 = ttaVarArr[i3];
            if (i3 == i) {
                M = 0.0f;
            } else {
                if (i3 == 0) {
                    f = 2.0f;
                } else {
                    f = -2.0f;
                }
                M = ul.M(f);
            }
            ttaVar4.setTranslationY(M);
            tta ttaVar5 = ttaVarArr[i3];
            if (i3 == i) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ttaVar5.setAlpha(f2);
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
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(68.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(68.0f);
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
        gf0 gf0Var = this.b;
        int measuredWidth2 = (gf0Var.getMeasuredWidth() / 2) + gf0Var.getLeft();
        int measuredHeight2 = (gf0Var.getMeasuredHeight() / 2) + gf0Var.getTop();
        hg5 hg5Var = this.a;
        hg5Var.f();
        if (this.f0 == 0.0f) {
            hg5Var.a(canvas2, measuredWidth2, measuredHeight2, this);
        }
        gf0Var.setScaleX(hg5Var.b());
        gf0Var.setScaleY(hg5Var.b());
        float b = hg5Var.b();
        eg5 eg5Var = this.y;
        eg5Var.setScaleX(b);
        eg5Var.setScaleY(hg5Var.b());
        super.dispatchDraw(canvas2);
    }

    public final void e(defpackage.k5 r17, org.telegram.tgnet.TLRPC.GroupCallParticipant r18, defpackage.qe2 r19, long r20, org.telegram.tgnet.TLRPC.FileLocation r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig5.e(k5, org.telegram.tgnet.TLRPC$GroupCallParticipant, qe2, long, org.telegram.tgnet.TLRPC$FileLocation, boolean):void");
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = svb.x0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            g99 g99Var = this.f;
            g99Var.setColorFilter(porterDuffColorFilter);
            svb.H1(g99Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public gf0 getAvatarImageView() {
        return this.b;
    }

    public hg5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        tta ttaVar = this.e;
        if (TextUtils.isEmpty(ttaVar.getText()) || !this.c0) {
            ttaVar = this.d[4];
        }
        if (ttaVar.getLineCount() > 1) {
            return ul.M(8.0f) + ttaVar.getTop() + ttaVar.getTextHeight();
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
        return k97.C1(groupCallParticipant.peer);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        hm hmVar = this.s;
        if (hmVar != null) {
            hmVar.a();
        }
        hm hmVar2 = this.r;
        if (hmVar2 != null) {
            hmVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            ul.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        hm hmVar = this.s;
        if (hmVar != null) {
            hmVar.b();
        }
        hm hmVar2 = this.r;
        if (hmVar2 != null) {
            hmVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            if (groupCallParticipant.muted && !groupCallParticipant.can_self_unmute) {
                i = 2131742824;
            } else {
                i = 2131742887;
            }
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fg6.M0(i, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(58.0f), 1073741824));
    }

    public void setAboutVisible(boolean z) {
        tta[] ttaVarArr = this.d;
        if (z) {
            ttaVarArr[4].setTranslationY(0.0f);
        } else {
            ttaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        hg5 hg5Var = this.a;
        if (i > 0) {
            boolean z = this.a0;
            dg5 dg5Var = this.W;
            if (z) {
                ul.r(dg5Var);
            }
            if (!this.b0) {
                this.b0 = true;
                a(true, false);
            }
            hg5Var.c(d);
            ul.f3(dg5Var, 500L);
            this.a0 = true;
            return;
        }
        hg5Var.c(0.0d);
    }

    public void setDrawAvatar(boolean z) {
        gf0 gf0Var = this.b;
        if (gf0Var.getImageReceiver().R0 != z) {
            gf0Var.getImageReceiver().v0(z, true);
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
        if (fg6.a0) {
            i = ul.M(53.0f);
        } else {
            i = -ul.M(53.0f);
        }
        this.c.setTranslationX(i * f);
        boolean c = c();
        boolean z = true;
        tta ttaVar = this.e;
        float f2 = 0.0f;
        tta[] ttaVarArr = this.d;
        if (c && f > 0.0f) {
            if (fg6.a0) {
                M2 = -ul.M(53.0f);
            } else {
                M2 = ul.M(53.0f);
            }
            float f3 = 1.0f - f;
            ttaVar.setTranslationX(M2 * f3);
            ttaVar.setVisibility(0);
            ttaVar.setAlpha(f);
            ttaVarArr[4].setAlpha(f3);
            tta ttaVar2 = ttaVarArr[4];
            boolean z2 = fg6.a0;
            int M3 = ul.M(53.0f);
            if (!z2) {
                M3 = -M3;
            }
            ttaVar2.setTranslationX(M3 * f);
        } else {
            ttaVar.setVisibility(8);
            for (int i3 = 0; i3 < ttaVarArr.length; i3++) {
                if (!TextUtils.isEmpty(ttaVarArr[4].getText()) && ttaVarArr[4].getLineCount() > 1) {
                    tta ttaVar3 = ttaVarArr[i3];
                    int M4 = ul.M(92.0f);
                    if (fg6.a0) {
                        M = ul.M(48.0f);
                    } else {
                        M = ul.M(53.0f);
                    }
                    ttaVar3.h(M4, M);
                    ttaVarArr[i3].setFullAlpha(f);
                    ttaVarArr[i3].setTranslationX(0.0f);
                    ttaVarArr[i3].invalidate();
                } else {
                    tta ttaVar4 = ttaVarArr[i3];
                    if (fg6.a0) {
                        i2 = ul.M(53.0f);
                    } else {
                        i2 = -ul.M(53.0f);
                    }
                    ttaVar4.setTranslationX(i2 * f);
                    ttaVarArr[i3].h(0, 0);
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
        g99 g99Var = this.f;
        g99Var.setAlpha(f4);
        float f5 = (f4 * 0.4f) + 0.6f;
        g99Var.setScaleX(f5);
        g99Var.setScaleY(f5);
        invalidate();
    }

    @Override
    public final void updateColors() {
        tta ttaVar;
        tta[] ttaVarArr;
        tta ttaVar2;
        try {
            this.J.setColor(svb.x0(null, svb.Vg, false));
            int i = this.g0;
            if (i >= 0 && (ttaVar = this.e) != null && (ttaVarArr = this.d) != null && i < ttaVarArr.length && (ttaVar2 = ttaVarArr[i]) != null) {
                qwb.a0(ttaVar2);
                ttaVar.setTextColor(ttaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(ig5 ig5Var) {
    }
}
