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
    public dxb A1;
    public cqc B1;
    public cqc C1;
    public hd1 D1;
    public float E1;
    public float F1;
    public final gn G1;
    public final gn H1;
    public final gn I1;
    public final gn J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public boolean O1;
    public final fd1 P1;
    public final ImageView S0;
    public final ImageView T0;
    public final zc1 U0;
    public g16 V0;
    public boolean W0;
    public int X0;
    public Drawable Y0;
    public boolean Z0;
    public final id1 a1;
    public final io b1;
    public float c1;
    public float d1;
    public long e1;
    public final Paint f1;
    public final Paint g1;
    public final pl0 h1;
    public final pl0 i1;
    public final Drawable j1;
    public float k1;
    public final gn l1;
    private final Path m1;
    private final Path n1;
    public final Paint o1;
    public final Paint p1;
    public final Paint q1;
    public final Paint r1;
    public final gn s1;
    public final RectF t1;
    public final RectF u1;
    public final RectF v1;
    private final Path w1;
    public dxb x1;
    private Path y1;
    public Paint z1;

    public jd1(Activity activity, FrameLayout frameLayout, oya oyaVar, FrameLayout frameLayout2, n83 n83Var, an0 an0Var) {
        super(activity, frameLayout, oyaVar, frameLayout2, n83Var, an0Var);
        this.W0 = true;
        this.X0 = 0;
        onb onbVar = (onb) this;
        this.a1 = new id1(onbVar, onbVar);
        io ioVar = new io(false, true, true);
        this.b1 = ioVar;
        a73 a73Var = a73.f;
        ioVar.n(0.16f, 50L, a73Var);
        ioVar.w(bm.M(15.0f));
        ioVar.x(bm.o());
        ioVar.t("0:00.0", true, true);
        ioVar.u(-1);
        Paint paint = new Paint(1);
        this.f1 = paint;
        Paint paint2 = new Paint(1);
        this.g1 = paint2;
        pl0 pl0Var = new pl0(11, 360928);
        this.h1 = pl0Var;
        pl0 pl0Var2 = new pl0(12, 360928);
        this.i1 = pl0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        pl0Var.a = bm.M(47.0f);
        pl0Var.b = bm.M(55.0f);
        pl0Var.b();
        pl0Var2.a = bm.M(47.0f);
        pl0Var2.b = bm.M(55.0f);
        pl0Var2.b();
        this.j1 = getContext().getResources().getDrawable(2131231524).mutate();
        this.l1 = new gn(new fd1(onbVar, (byte) 0), 200L, a73Var, 0);
        this.m1 = new Path();
        this.n1 = new Path();
        this.o1 = new Paint(1);
        this.p1 = new Paint(1);
        this.q1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.r1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        fd1 fd1Var = new fd1(onbVar, (byte) 0);
        a73 a73Var2 = a73.h;
        this.s1 = new gn(fd1Var, 350L, a73Var2);
        this.t1 = new RectF();
        this.u1 = new RectF();
        this.v1 = new RectF();
        this.w1 = new Path();
        this.G1 = new gn(this, 0L, 350L, a73Var2);
        this.H1 = new gn(new fd1(onbVar, (byte) 0), 420L, a73Var2, 0);
        this.I1 = new gn(this, 0L, 350L, a73Var2);
        this.J1 = new gn(new fd1(onbVar, (byte) 0), 350L, a73Var2, 0);
        this.P1 = new fd1(onbVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        imageView.setImageResource(2131231525);
        imageView.setBackground(p0c.d0(1090519039, 1, bm.M(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(wi6.M0(2131754731, null));
        addView(imageView, n6f.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new u81(onbVar, (byte) 6));
        ImageView imageView2 = new ImageView(activity);
        this.T0 = imageView2;
        zc1 zc1Var = new zc1(5);
        this.U0 = zc1Var;
        imageView2.setImageDrawable(zc1Var);
        imageView2.setBackground(p0c.d0(1090519039, 1, bm.M(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(wi6.M0(2131744068, null));
        A(86400, false);
        addView(imageView2, n6f.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new c0(onbVar, frameLayout, n83Var, (byte) 13));
    }

    public final void A(int i, boolean z) {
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

    public final void B() {
        if (this.Z0) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
            String M0 = wi6.M0(2131743976, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131743977, null);
            alertDialog$Builder.j(wi6.M0(2131745913, null), new mh0(this, (byte) 28));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.k7, this.a);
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
        return pk7.u1(this.V).n4.x1.f();
    }

    @Override
    public int getCaptionPremiumLimit() {
        return pk7.u1(this.V).n4.y1.f();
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
            float e = this.G1.e(this.K1);
            float e2 = this.I1.e(this.M1);
            if (this.e1 <= 0) {
                this.e1 = System.currentTimeMillis();
            }
            float sin = (((float) Math.sin((((float) (System.currentTimeMillis() - this.e1)) / 900.0f) * 3.141592653589793d)) + 1.0f) / 2.0f;
            float M = rectF.left + bm.M(21.0f);
            float M2 = rectF.bottom - bm.M(20.0f);
            id1 id1Var = this.a1;
            id1Var.setBounds((int) (M - bm.M(12.0f)), (int) (M2 - bm.M(12.0f)), (int) (M + bm.M(12.0f)), (int) (M2 + bm.M(12.0f)));
            id1Var.draw(canvas3);
            int M3 = (int) ((rectF.bottom - bm.M(20.0f)) + bm.M(9.0f));
            io ioVar = this.b1;
            ioVar.setBounds((int) ((rectF.left + bm.M(33.3f)) - (bm.M(10.0f) * e)), (int) ((rectF.bottom - bm.M(20.0f)) - bm.M(9.0f)), (int) (rectF.left + bm.M(133.3f)), M3);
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
            ioVar.t(sb.toString(), true, true);
            ioVar.C = (int) ((1.0f - e) * 255.0f);
            ioVar.draw(canvas3);
            float f5 = 1.0f - e2;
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
                    this.x1 = new dxb(wi6.M0(2131744868, null), 15.0f, null);
                }
                if (this.y1 == null) {
                    Path path = new Path();
                    this.y1 = path;
                    path.moveTo(bm.M(3.83f), 0.0f);
                    this.y1.lineTo(0.0f, bm.M(5.0f));
                    this.y1.lineTo(bm.M(3.83f), bm.M(f2));
                    Paint paint2 = new Paint(1);
                    this.z1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.z1.setStrokeCap(Paint.Cap.ROUND);
                    this.z1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.z1.setStrokeWidth(bm.M(1.33f));
                this.x1.p = (int) ((rectF.width() - bm.M(116.0f)) - ioVar.c());
                float z = j47.z(1.0f, this.c1, bm.M(6.0f) * sin, (rectF.centerX() - ((this.x1.j() + bm.M(11.33f)) / 2.0f)) - (bm.V1(this.c1, 1.0f, e2) * (rectF.width() / 6.0f)));
                if (paint != null) {
                    i2 = -1;
                } else {
                    i2 = -2130706433;
                }
                int p1 = p0c.p1(f3, i2);
                canvas3.save();
                canvas3.translate(z, rectF.centerY() - bm.M(5.0f));
                this.z1.setColor(p1);
                canvas3.drawPath(this.y1, this.z1);
                canvas3.restore();
                str2 = null;
                f4 = 15.0f;
                this.x1.c(z + bm.M(11.33f), rectF.centerY(), 1.0f, p1, canvas3);
            } else {
                f4 = 15.0f;
                str2 = null;
            }
            if (e2 > 0.0f) {
                dxb dxbVar = this.A1;
                if (dxbVar == null) {
                    dxbVar = new dxb(wi6.M0(2131752545, str2), f4, bm.o());
                    this.A1 = dxbVar;
                }
                dxbVar.p = (int) ((rectF.width() - bm.M(116.0f)) - ioVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.A1.j() / 2.0f));
                if (paint != null) {
                    i = -1;
                } else {
                    i = -2130706433;
                }
                canvas2 = canvas;
                this.A1.c(width, rectF.centerY(), 1.0f, p0c.p1(e2, i), canvas2);
                this.u1.set(width - bm.M(f), rectF.top, this.A1.j() + width + bm.M(f), rectF.bottom);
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
        gn gnVar = this.H1;
        float e = gnVar.e(z2);
        boolean z3 = this.M1;
        gn gnVar2 = this.J1;
        float e2 = gnVar2.e(z3);
        float f10 = this.l1.f(false, this.k1);
        float z4 = ho4.z(1.0f, this.c1, bm.M(30.0f) * f10, bm.M(41.0f));
        float f11 = 1.0f - e;
        float f12 = z4 * f11 * f;
        float V1 = bm.V1(j47.z(1.0f, e2, getWidth() * 0.35f * this.c1, rectF.right - bm.M(20.0f)), rectF.left + bm.M(20.0f), e);
        float M = rectF.bottom - bm.M(20.0f);
        boolean e3 = nf6.e(360928);
        Paint paint = this.g1;
        if (e3) {
            pl0 pl0Var = this.h1;
            pl0Var.a = bm.M(47.0f);
            Paint paint2 = pl0Var.d;
            f2 = 0.0f;
            pl0Var.b = (bm.M(15.0f) * 0.6f) + bm.M(47.0f);
            f3 = e2;
            pl0 pl0Var2 = this.i1;
            pl0Var2.a = bm.M(50.0f);
            Paint paint3 = pl0Var2.d;
            f4 = f11;
            pl0Var2.b = (bm.M(12.0f) * 0.6f) + bm.M(50.0f);
            pl0Var2.e(f10, 1.01f);
            pl0Var.e(f10, 1.02f);
            paint3.setColor(p0c.p1(0.15f * f, paint.getColor()));
            canvas.save();
            float f13 = f12 / pl0Var2.a;
            canvas.scale(f13, f13, V1, M);
            pl0Var2.a(V1, M, canvas, paint3);
            canvas.restore();
            paint2.setColor(p0c.p1(0.3f * f, paint.getColor()));
            canvas.save();
            float f14 = f12 / pl0Var.a;
            canvas.scale(f14, f14, V1, M);
            pl0Var.a(V1, M, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = e2;
            f4 = f11;
        }
        float min = Math.min(f12, bm.M(55.0f));
        float f15 = f * 255.0f;
        paint.setAlpha((int) f15);
        canvas.drawCircle(V1, M, min, paint);
        canvas.save();
        this.m1.rewind();
        Path path = this.m1;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(V1, M, min, direction);
        canvas.clipPath(this.m1);
        Drawable drawable = this.j1;
        float intrinsicWidth = (drawable.getIntrinsicWidth() / 2.0f) * f4;
        if (this.L1) {
            f5 = f;
        } else {
            f5 = 1.0f;
        }
        int i = (int) (V1 - (intrinsicWidth * f5));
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
        int i3 = (int) ((intrinsicWidth2 * f7) + V1);
        float intrinsicHeight2 = (drawable.getIntrinsicHeight() / 2.0f) * f4;
        if (this.L1) {
            f8 = f;
        } else {
            f8 = 1.0f;
        }
        drawable.setBounds(i, i2, i3, (int) ((intrinsicHeight2 * f8) + M));
        float f16 = f4 * 255.0f;
        if (this.L1) {
            f9 = f;
        } else {
            f9 = 1.0f;
        }
        drawable.setAlpha((int) (f16 * f9));
        drawable.draw(canvas);
        if (f3 > f2) {
            float O = (bm.O(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = bm.P;
            rectF2.set(V1 - O, M - O, V1 + O, M + O);
            canvas.drawRoundRect(rectF2, bm.M(5.33f), bm.M(5.33f), this.f1);
        }
        canvas.restore();
        float f17 = gnVar.c;
        float f18 = gnVar2.c;
        if (this.c1 < 0.4f) {
            z = true;
        } else {
            z = false;
        }
        float f19 = ho4.f(1.0f, f17, bm.V1(this.s1.e(z), f2, f18), f);
        float M2 = rectF.right - bm.M(20.0f);
        float Y1 = (bm.Y1(f18, bm.M(50.0f), bm.M(36.0f)) * f19) / 2.0f;
        float f20 = 1.0f - f18;
        float V12 = bm.V1(((rectF.bottom - bm.M(80.0f)) - Y1) - ((bm.M(120.0f) * this.d1) * f20), rectF.bottom - bm.M(20.0f), 1.0f - f19);
        float M3 = (bm.M(36.0f) * f19) / 2.0f;
        RectF rectF3 = this.t1;
        rectF3.set(M2 - M3, V12 - Y1, M3 + M2, Y1 + V12);
        float Y12 = bm.Y1(f18, bm.M(18.0f), bm.M(14.0f));
        int p1 = p0c.p1(f19, 536870912);
        Paint paint4 = this.p1;
        paint4.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(0.66f), p1);
        paint4.setColor(0);
        canvas.drawRoundRect(rectF3, Y12, Y12, paint4);
        Paint c = this.S.c(f19);
        if (c == null) {
            Paint paint5 = this.o1;
            paint5.setColor(1073741824);
            paint5.setAlpha((int) (64.0f * f19));
            canvas.drawRoundRect(rectF3, Y12, Y12, paint5);
        } else {
            canvas.drawRoundRect(rectF3, Y12, Y12, c);
            Paint paint6 = this.e;
            paint6.setAlpha((int) (51.0f * f19));
            canvas.drawRoundRect(rectF3, Y12, Y12, paint6);
        }
        canvas.save();
        canvas.scale(f19, f19, M2, V12);
        int p12 = p0c.p1(f19, -1);
        Paint paint7 = this.q1;
        paint7.setColor(p12);
        int p13 = p0c.p1(f19 * f20, -1);
        Paint paint8 = this.r1;
        paint8.setColor(p13);
        float M4 = (bm.M(4.0f) * f20) + V12;
        canvas.rotate(this.d1 * 12.0f * f20, M2, M4);
        float Y13 = bm.Y1(f18, bm.M(15.33f), bm.M(13.0f)) / 2.0f;
        float Y14 = bm.Y1(f18, bm.M(12.66f), bm.M(13.0f)) / 2.0f;
        float f21 = M4 - Y14;
        RectF rectF4 = this.v1;
        rectF4.set(M2 - Y13, f21, Y13 + M2, M4 + Y14);
        canvas.drawRoundRect(rectF4, bm.M(3.66f), bm.M(3.66f), paint7);
        if (f18 < 1.0f) {
            canvas.save();
            canvas.rotate(this.d1 * 12.0f * f20, M2, f21);
            canvas.translate(0.0f, Y14 * f18);
            canvas.scale(f20, f20, M2, f21);
            this.w1.rewind();
            float M5 = bm.M(4.33f);
            float M6 = f21 - bm.M(3.66f);
            float f22 = M2 + M5;
            this.w1.moveTo(f22, bm.M(3.66f) + M6);
            this.w1.lineTo(f22, M6);
            RectF rectF5 = bm.P;
            float f23 = M2 - M5;
            rectF5.set(f23, M6 - M5, f22, M5 + M6);
            this.w1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.w1.lineTo(f23, (bm.V1(bm.V1(0.4f, 0.0f, this.d1), 1.0f, f18) * bm.M(3.66f)) + M6);
            paint8.setStrokeWidth(bm.M(2.0f));
            canvas.drawPath(this.w1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.K1) {
            ImageView imageView = this.S0;
            int visibility = imageView.getVisibility();
            gn gnVar3 = this.M0;
            ImageView imageView2 = this.T0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || gnVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.o0) * 255.0f), 31);
                this.n1.rewind();
                this.n1.addRoundRect(rectF, bm.M(21.0f), bm.M(21.0f), direction);
                canvas.clipPath(this.n1);
                if (imageView.getVisibility() == 4 || gnVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((bm.M(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || gnVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((bm.M(180.0f) * f4) + imageView2.getX(), imageView2.getY());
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
        drawable2.setAlpha((int) (f15 * f4));
        float timelineHeight = getTimelineHeight();
        this.Y0.setBounds(bm.M(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - bm.M(48.0f)), (int) (rectF.left + bm.M(40.0f)), (int) ((rectF.top - timelineHeight) - bm.M(12.0f)));
        this.Y0.draw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        id1 id1Var = this.a1;
        cd9 cd9Var = id1Var.h;
        id1Var.f = true;
        if (id1Var.g) {
            cd9Var.start();
        }
        cd9Var.N(id1Var.i);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        id1 id1Var = this.a1;
        id1Var.f = false;
        cd9 cd9Var = id1Var.h;
        cd9Var.stop();
        cd9Var.N(null);
    }

    public void setAmplitude(double d) {
        this.k1 = (float) (Math.min(1800.0d, d) / 1800.0d);
        invalidate();
    }

    public void setHasRoundVideo(boolean z) {
        int i;
        int i2;
        if (z) {
            i = 2131231526;
        } else {
            i = 2131231525;
        }
        ImageView imageView = this.S0;
        imageView.setImageResource(i);
        if (z) {
            i2 = 2131754783;
        } else {
            i2 = 2131754731;
        }
        imageView.setContentDescription(wi6.M0(i2, null));
        this.Z0 = z;
    }

    public void setOnPeriodUpdate(cqc cqcVar) {
        this.B1 = cqcVar;
    }

    public void setOnPremiumHint(cqc cqcVar) {
        this.C1 = cqcVar;
    }

    public void setPeriod(int i) {
        A(i, true);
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

    public final void z(boolean z, boolean z2) {
        bm.r(this.P1);
        this.L1 = true;
        this.O1 = false;
        this.K0 = false;
        this.L0 = (int) ((getBounds().right - bm.M(20.0f)) - ((getWidth() * 0.35f) * this.c1));
        invalidate();
        hd1 hd1Var = this.D1;
        if (hd1Var != null) {
            if (!z) {
                if (z2) {
                    hd1Var.y = true;
                    bm.r(hd1Var.h);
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
}
