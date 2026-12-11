package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class jd1 extends ad1 {
    public static final int[] Q1 = {21600, 43200, 86400, 172800};
    public ysb A1;
    public xkc B1;
    public xkc C1;
    public hd1 D1;
    public float E1;
    public float F1;
    public final fn G1;
    public final fn H1;
    public final fn I1;
    public final fn J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public boolean O1;
    public final fd1 P1;
    public final ImageView S0;
    public final ImageView T0;
    public final zc1 U0;
    public uz5 V0;
    public boolean W0;
    public int X0;
    public Drawable Y0;
    public boolean Z0;
    public final id1 a1;
    public final ho b1;
    public float c1;
    public float d1;
    public long e1;
    public final Paint f1;
    public final Paint g1;
    public final ql0 h1;
    public final ql0 i1;
    public final Drawable j1;
    public float k1;
    public final fn l1;
    private final Path m1;
    private final Path n1;
    public final Paint o1;
    public final Paint p1;
    public final Paint q1;
    public final Paint r1;
    public final fn s1;
    public final RectF t1;
    public final RectF u1;
    public final RectF v1;
    private final Path w1;
    public ysb x1;
    private Path y1;
    public Paint z1;

    public jd1(Activity activity, FrameLayout frameLayout, bva bvaVar, FrameLayout frameLayout2, e83 e83Var, cn0 cn0Var) {
        super(activity, frameLayout, bvaVar, frameLayout2, e83Var, cn0Var);
        this.W0 = true;
        this.X0 = 0;
        rjb rjbVar = (rjb) this;
        this.a1 = new id1(rjbVar, rjbVar);
        ho hoVar = new ho(false, true, true);
        this.b1 = hoVar;
        r63 r63Var = r63.f;
        hoVar.n(0.16f, 50L, r63Var);
        hoVar.w(am.M(15.0f));
        hoVar.x(am.o());
        hoVar.t("0:00.0", true, true);
        hoVar.u(-1);
        Paint paint = new Paint(1);
        this.f1 = paint;
        Paint paint2 = new Paint(1);
        this.g1 = paint2;
        ql0 ql0Var = new ql0(11, 360928);
        this.h1 = ql0Var;
        ql0 ql0Var2 = new ql0(12, 360928);
        this.i1 = ql0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        ql0Var.a = am.M(47.0f);
        ql0Var.b = am.M(55.0f);
        ql0Var.b();
        ql0Var2.a = am.M(47.0f);
        ql0Var2.b = am.M(55.0f);
        ql0Var2.b();
        this.j1 = getContext().getResources().getDrawable(2131231522).mutate();
        this.l1 = new fn(new fd1(rjbVar, (byte) 0), 200L, r63Var, 0);
        this.m1 = new Path();
        this.n1 = new Path();
        this.o1 = new Paint(1);
        this.p1 = new Paint(1);
        this.q1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.r1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        fd1 fd1Var = new fd1(rjbVar, (byte) 0);
        r63 r63Var2 = r63.h;
        this.s1 = new fn(fd1Var, 350L, r63Var2);
        this.t1 = new RectF();
        this.u1 = new RectF();
        this.v1 = new RectF();
        this.w1 = new Path();
        this.G1 = new fn(this, 0L, 350L, r63Var2);
        this.H1 = new fn(new fd1(rjbVar, (byte) 0), 420L, r63Var2, 0);
        this.I1 = new fn(this, 0L, 350L, r63Var2);
        this.J1 = new fn(new fd1(rjbVar, (byte) 0), 350L, r63Var2, 0);
        this.P1 = new fd1(rjbVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        imageView.setImageResource(2131231523);
        imageView.setBackground(jwb.f0(1090519039, 1, am.M(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(jh6.M0(2131754731, null));
        addView(imageView, b1f.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new u81(rjbVar, (byte) 6));
        ImageView imageView2 = new ImageView(activity);
        this.T0 = imageView2;
        zc1 zc1Var = new zc1(5);
        this.U0 = zc1Var;
        imageView2.setImageDrawable(zc1Var);
        imageView2.setBackground(jwb.f0(1090519039, 1, am.M(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(jh6.M0(2131744163, null));
        B(86400, false);
        addView(imageView2, b1f.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new c0(rjbVar, frameLayout, e83Var, (byte) 13));
    }

    public final void A(boolean z, boolean z2) {
        am.r(this.P1);
        this.L1 = true;
        this.O1 = false;
        this.K0 = false;
        this.L0 = (int) ((getBounds().right - am.M(20.0f)) - ((getWidth() * 0.35f) * this.c1));
        invalidate();
        hd1 hd1Var = this.D1;
        if (hd1Var != null) {
            if (!z) {
                if (z2) {
                    hd1Var.y = true;
                    am.r(hd1Var.h);
                    CameraController.getInstance().stopVideoRecording(hd1Var.a.getCameraSessionRecording(), false, false);
                    hd1Var.a(false);
                } else {
                    hd1Var.c();
                }
            }
            this.D1 = null;
        }
        n();
    }

    public final void B(int i, boolean z) {
        int i2 = 0;
        while (true) {
            if (i2 < 4) {
                if (Q1[i2] == i) {
                    break;
                }
                i2++;
            } else {
                i2 = 2;
                break;
            }
        }
        if (this.X0 == i2) {
            return;
        }
        this.X0 = i2;
        this.U0.f(i / 3600, false, z);
    }

    public final void C() {
        if (this.Z0) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
            String M0 = jh6.M0(2131744071, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131744072, null);
            alertDialog$Builder.j(jh6.M0(2131745979, null), new mh0(this, (byte) 28));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, this.a);
            }
        }
    }

    @Override
    public final int b() {
        return 36;
    }

    @Override
    public final void c(boolean z) {
        int i;
        int i2 = 0;
        if (!z && this.W0) {
            i = 0;
        } else {
            i = 8;
        }
        ImageView imageView = this.T0;
        imageView.setVisibility(i);
        if (z) {
            i2 = 8;
        }
        this.S0.setVisibility(i2);
        if (z) {
            imageView.setVisibility(8);
        }
    }

    @Override
    public final void d(boolean z) {
        int i;
        if (!z) {
            if (this.W0) {
                i = 0;
            } else {
                i = 8;
            }
            this.T0.setVisibility(i);
            this.S0.setVisibility(0);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public int getCaptionDefaultLimit() {
        return li7.s1(this.V).n4.s1.f();
    }

    @Override
    public int getCaptionPremiumLimit() {
        return li7.s1(this.V).n4.t1.f();
    }

    public int getTimelineHeight() {
        return 0;
    }

    @Override
    public final void j(Canvas canvas, RectF rectF) {
        String str;
        float f;
        float f2;
        float f3;
        Paint paint;
        float f4;
        String str2;
        Canvas canvas2;
        int i;
        int i2;
        Canvas canvas3 = canvas;
        if (this.D1 != null) {
            float d = this.G1.d(this.K1);
            float d2 = this.I1.d(this.M1);
            if (this.e1 <= 0) {
                this.e1 = System.currentTimeMillis();
            }
            float sin = (((float) Math.sin((((float) (System.currentTimeMillis() - this.e1)) / 900.0f) * 3.141592653589793d)) + 1.0f) / 2.0f;
            float M = rectF.left + am.M(21.0f);
            float M2 = rectF.bottom - am.M(20.0f);
            id1 id1Var = this.a1;
            id1Var.setBounds((int) (M - am.M(12.0f)), (int) (M2 - am.M(12.0f)), (int) (M + am.M(12.0f)), (int) (M2 + am.M(12.0f)));
            id1Var.draw(canvas3);
            int M3 = (int) ((rectF.bottom - am.M(20.0f)) + am.M(9.0f));
            ho hoVar = this.b1;
            hoVar.setBounds((int) ((rectF.left + am.M(33.3f)) - (am.M(10.0f) * d)), (int) ((rectF.bottom - am.M(20.0f)) - am.M(9.0f)), (int) (rectF.left + am.M(133.3f)), M3);
            long b = this.D1.b();
            int i3 = (int) (b / 1000);
            int i4 = (int) ((b - (i3 * 1000)) / 100);
            int i5 = i3 / 60;
            int i6 = i3 % 60;
            StringBuilder sb = new StringBuilder();
            sb.append(i5);
            sb.append(":");
            if (i6 < 10) {
                str = "0";
            } else {
                str = "";
            }
            sb.append(str);
            sb.append(i6);
            sb.append(".");
            sb.append(i4);
            hoVar.t(sb.toString(), true, true);
            hoVar.C = (int) ((1.0f - d) * 255.0f);
            hoVar.draw(canvas3);
            float f5 = 1.0f - d2;
            float f6 = (1.0f - this.c1) * f5;
            Paint c = this.Q.c(1.0f);
            if (c != null) {
                f2 = 10.0f;
                paint = c;
                f = 12.0f;
                f3 = f6;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, 255, 31);
                canvas3 = canvas;
            } else {
                f = 12.0f;
                f2 = 10.0f;
                f3 = f6;
                paint = c;
            }
            if (f3 > 0.0f) {
                if (this.x1 == null) {
                    this.x1 = new ysb(jh6.M0(2131744963, null), 15.0f, null);
                }
                if (this.y1 == null) {
                    Path path = new Path();
                    this.y1 = path;
                    path.moveTo(am.M(3.83f), 0.0f);
                    this.y1.lineTo(0.0f, am.M(5.0f));
                    this.y1.lineTo(am.M(3.83f), am.M(f2));
                    Paint paint2 = new Paint(1);
                    this.z1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.z1.setStrokeCap(Paint.Cap.ROUND);
                    this.z1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.z1.setStrokeWidth(am.M(1.33f));
                this.x1.p = (int) ((rectF.width() - am.M(116.0f)) - hoVar.c());
                float B = xz6.B(1.0f, this.c1, am.M(6.0f) * sin, (rectF.centerX() - ((this.x1.j() + am.M(11.33f)) / 2.0f)) - (am.U1(this.c1, 1.0f, d2) * (rectF.width() / 6.0f)));
                if (paint != null) {
                    i2 = -1;
                } else {
                    i2 = -2130706433;
                }
                int r1 = jwb.r1(f3, i2);
                canvas3.save();
                canvas3.translate(B, rectF.centerY() - am.M(5.0f));
                this.z1.setColor(r1);
                canvas3.drawPath(this.y1, this.z1);
                canvas3.restore();
                str2 = null;
                f4 = 15.0f;
                this.x1.c(B + am.M(11.33f), rectF.centerY(), 1.0f, r1, canvas3);
            } else {
                f4 = 15.0f;
                str2 = null;
            }
            if (d2 > 0.0f) {
                ysb ysbVar = this.A1;
                if (ysbVar == null) {
                    ysbVar = new ysb(jh6.M0(2131752545, str2), f4, am.o());
                    this.A1 = ysbVar;
                }
                ysbVar.p = (int) ((rectF.width() - am.M(116.0f)) - hoVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.A1.j() / 2.0f));
                if (paint != null) {
                    i = -1;
                } else {
                    i = -2130706433;
                }
                canvas2 = canvas;
                this.A1.c(width, rectF.centerY(), 1.0f, jwb.r1(d2, i), canvas2);
                this.u1.set(width - am.M(f), rectF.top, this.A1.j() + width + am.M(f), rectF.bottom);
            } else {
                canvas2 = canvas;
            }
            if (paint != null) {
                canvas2.drawRect(rectF, paint);
                canvas2.restore();
            }
            invalidate();
        }
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        boolean z;
        if (f <= 0.0f) {
            return;
        }
        boolean z2 = this.K1;
        fn fnVar = this.H1;
        float d = fnVar.d(z2);
        boolean z3 = this.M1;
        fn fnVar2 = this.J1;
        float d2 = fnVar2.d(z3);
        float e = this.l1.e(false, this.k1);
        float A = ah4.A(1.0f, this.c1, am.M(30.0f) * e, am.M(41.0f));
        float f10 = 1.0f - d;
        float f11 = A * f10 * f;
        float U1 = am.U1(xz6.B(1.0f, d2, getWidth() * 0.35f * this.c1, rectF.right - am.M(20.0f)), rectF.left + am.M(20.0f), d);
        float M = rectF.bottom - am.M(20.0f);
        boolean e2 = ae6.e(360928);
        Paint paint = this.g1;
        if (e2) {
            ql0 ql0Var = this.h1;
            ql0Var.a = am.M(47.0f);
            Paint paint2 = ql0Var.d;
            f2 = 0.0f;
            ql0Var.b = (am.M(15.0f) * 0.6f) + am.M(47.0f);
            f3 = d2;
            ql0 ql0Var2 = this.i1;
            ql0Var2.a = am.M(50.0f);
            Paint paint3 = ql0Var2.d;
            f4 = f10;
            ql0Var2.b = (am.M(12.0f) * 0.6f) + am.M(50.0f);
            ql0Var2.e(e, 1.01f);
            ql0Var.e(e, 1.02f);
            paint3.setColor(jwb.r1(0.15f * f, paint.getColor()));
            canvas.save();
            float f12 = f11 / ql0Var2.a;
            canvas.scale(f12, f12, U1, M);
            ql0Var2.a(U1, M, canvas, paint3);
            canvas.restore();
            paint2.setColor(jwb.r1(0.3f * f, paint.getColor()));
            canvas.save();
            float f13 = f11 / ql0Var.a;
            canvas.scale(f13, f13, U1, M);
            ql0Var.a(U1, M, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = d2;
            f4 = f10;
        }
        float min = Math.min(f11, am.M(55.0f));
        float f14 = f * 255.0f;
        paint.setAlpha((int) f14);
        canvas.drawCircle(U1, M, min, paint);
        canvas.save();
        this.m1.rewind();
        Path path = this.m1;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(U1, M, min, direction);
        canvas.clipPath(this.m1);
        Drawable drawable = this.j1;
        float intrinsicWidth = (drawable.getIntrinsicWidth() / 2.0f) * f4;
        if (this.L1) {
            f5 = f;
        } else {
            f5 = 1.0f;
        }
        int i = (int) (U1 - (intrinsicWidth * f5));
        float intrinsicHeight = (drawable.getIntrinsicHeight() / 2.0f) * f4;
        if (this.L1) {
            f6 = f;
        } else {
            f6 = 1.0f;
        }
        int i2 = (int) (M - (intrinsicHeight * f6));
        float intrinsicWidth2 = (drawable.getIntrinsicWidth() / 2.0f) * f4;
        if (this.L1) {
            f7 = f;
        } else {
            f7 = 1.0f;
        }
        int i3 = (int) ((intrinsicWidth2 * f7) + U1);
        float intrinsicHeight2 = (drawable.getIntrinsicHeight() / 2.0f) * f4;
        if (this.L1) {
            f8 = f;
        } else {
            f8 = 1.0f;
        }
        drawable.setBounds(i, i2, i3, (int) ((intrinsicHeight2 * f8) + M));
        float f15 = f4 * 255.0f;
        if (this.L1) {
            f9 = f;
        } else {
            f9 = 1.0f;
        }
        drawable.setAlpha((int) (f15 * f9));
        drawable.draw(canvas);
        if (f3 > f2) {
            float O = (am.O(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = am.P;
            rectF2.set(U1 - O, M - O, U1 + O, M + O);
            canvas.drawRoundRect(rectF2, am.M(5.33f), am.M(5.33f), this.f1);
        }
        canvas.restore();
        float f16 = fnVar.c;
        float f17 = fnVar2.c;
        if (this.c1 < 0.4f) {
            z = true;
        } else {
            z = false;
        }
        float z4 = ah4.z(1.0f, f16, am.U1(this.s1.d(z), f2, f17), f);
        float M2 = rectF.right - am.M(20.0f);
        float X1 = (am.X1(f17, am.M(50.0f), am.M(36.0f)) * z4) / 2.0f;
        float f18 = 1.0f - f17;
        float U12 = am.U1(((rectF.bottom - am.M(80.0f)) - X1) - ((am.M(120.0f) * this.d1) * f18), rectF.bottom - am.M(20.0f), 1.0f - z4);
        float M3 = (am.M(36.0f) * z4) / 2.0f;
        RectF rectF3 = this.t1;
        rectF3.set(M2 - M3, U12 - X1, M3 + M2, X1 + U12);
        float X12 = am.X1(f17, am.M(18.0f), am.M(14.0f));
        int r1 = jwb.r1(z4, 536870912);
        Paint paint4 = this.p1;
        paint4.setShadowLayer(am.M(1.0f), 0.0f, am.M(0.66f), r1);
        paint4.setColor(0);
        canvas.drawRoundRect(rectF3, X12, X12, paint4);
        Paint c = this.S.c(z4);
        if (c == null) {
            Paint paint5 = this.o1;
            paint5.setColor(1073741824);
            paint5.setAlpha((int) (64.0f * z4));
            canvas.drawRoundRect(rectF3, X12, X12, paint5);
        } else {
            canvas.drawRoundRect(rectF3, X12, X12, c);
            Paint paint6 = this.e;
            paint6.setAlpha((int) (51.0f * z4));
            canvas.drawRoundRect(rectF3, X12, X12, paint6);
        }
        canvas.save();
        canvas.scale(z4, z4, M2, U12);
        int r12 = jwb.r1(z4, -1);
        Paint paint7 = this.q1;
        paint7.setColor(r12);
        int r13 = jwb.r1(z4 * f18, -1);
        Paint paint8 = this.r1;
        paint8.setColor(r13);
        float M4 = (am.M(4.0f) * f18) + U12;
        canvas.rotate(this.d1 * 12.0f * f18, M2, M4);
        float X13 = am.X1(f17, am.M(15.33f), am.M(13.0f)) / 2.0f;
        float X14 = am.X1(f17, am.M(12.66f), am.M(13.0f)) / 2.0f;
        float f19 = M4 - X14;
        RectF rectF4 = this.v1;
        rectF4.set(M2 - X13, f19, X13 + M2, M4 + X14);
        canvas.drawRoundRect(rectF4, am.M(3.66f), am.M(3.66f), paint7);
        if (f17 < 1.0f) {
            canvas.save();
            canvas.rotate(this.d1 * 12.0f * f18, M2, f19);
            canvas.translate(0.0f, X14 * f17);
            canvas.scale(f18, f18, M2, f19);
            this.w1.rewind();
            float M5 = am.M(4.33f);
            float M6 = f19 - am.M(3.66f);
            float f20 = M2 + M5;
            this.w1.moveTo(f20, am.M(3.66f) + M6);
            this.w1.lineTo(f20, M6);
            RectF rectF5 = am.P;
            float f21 = M2 - M5;
            rectF5.set(f21, M6 - M5, f20, M5 + M6);
            this.w1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.w1.lineTo(f21, (am.U1(am.U1(0.4f, 0.0f, this.d1), 1.0f, f17) * am.M(3.66f)) + M6);
            paint8.setStrokeWidth(am.M(2.0f));
            canvas.drawPath(this.w1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.K1) {
            ImageView imageView = this.S0;
            int visibility = imageView.getVisibility();
            fn fnVar3 = this.M0;
            ImageView imageView2 = this.T0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || fnVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.o0) * 255.0f), 31);
                this.n1.rewind();
                this.n1.addRoundRect(rectF, am.M(21.0f), am.M(21.0f), direction);
                canvas.clipPath(this.n1);
                if (imageView.getVisibility() == 4 || fnVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((am.M(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || fnVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((am.M(180.0f) * f4) + imageView2.getX(), imageView2.getY());
                    imageView2.draw(canvas);
                    canvas.restore();
                }
                canvas.restore();
            }
        }
        Drawable drawable2 = this.Y0;
        if (drawable2 == null) {
            drawable2 = getContext().getDrawable(2131230881);
            this.Y0 = drawable2;
        }
        drawable2.setAlpha((int) (f14 * f4));
        float timelineHeight = getTimelineHeight();
        this.Y0.setBounds(am.M(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - am.M(48.0f)), (int) (rectF.left + am.M(40.0f)), (int) ((rectF.top - timelineHeight) - am.M(12.0f)));
        this.Y0.draw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        id1 id1Var = this.a1;
        z99 z99Var = id1Var.h;
        id1Var.f = true;
        if (id1Var.g) {
            z99Var.start();
        }
        z99Var.N(id1Var.i);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        id1 id1Var = this.a1;
        id1Var.f = false;
        z99 z99Var = id1Var.h;
        z99Var.stop();
        z99Var.N(null);
    }

    public void setAmplitude(double d) {
        this.k1 = (float) (Math.min(1800.0d, d) / 1800.0d);
        invalidate();
    }

    public void setHasRoundVideo(boolean z) {
        int i;
        int i2;
        if (z) {
            i = 2131231524;
        } else {
            i = 2131231523;
        }
        ImageView imageView = this.S0;
        imageView.setImageResource(i);
        if (z) {
            i2 = 2131754783;
        } else {
            i2 = 2131754731;
        }
        imageView.setContentDescription(jh6.M0(i2, null));
        this.Z0 = z;
    }

    public void setOnPeriodUpdate(xkc xkcVar) {
        this.B1 = xkcVar;
    }

    public void setOnPremiumHint(xkc xkcVar) {
        this.C1 = xkcVar;
    }

    public void setPeriod(int i) {
        B(i, true);
    }

    public void setPeriodVisible(boolean z) {
        int i;
        this.W0 = z;
        if (z && !this.p0) {
            i = 0;
        } else {
            i = 8;
        }
        this.T0.setVisibility(i);
    }

    @Override
    public final void u(float f) {
        float f2 = 1.0f - f;
        this.T0.setAlpha(f2);
        this.S0.setAlpha(f2);
    }

    public final void z() {
        uz5 uz5Var = this.V0;
        if (uz5Var != null) {
            uz5Var.v();
            this.V0 = null;
        }
    }
}
