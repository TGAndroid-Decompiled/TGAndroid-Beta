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
public abstract class de1 extends ud1 {
    public static final int[] T1 = {21600, 43200, 86400, 172800};
    public y2c A1;
    private Path B1;
    public Paint C1;
    public y2c D1;
    public yvc E1;
    public yvc F1;
    public be1 G1;
    public float H1;
    public float I1;
    public final hn J1;
    public final hn K1;
    public final hn L1;
    public final hn M1;
    public boolean N1;
    public boolean O1;
    public boolean P1;
    public boolean Q1;
    public boolean R1;
    public final zd1 S1;
    public final ImageView V0;
    public final ImageView W0;
    public final td1 X0;
    public y56 Y0;
    public boolean Z0;
    public int a1;
    public Drawable b1;
    public boolean c1;
    public final ce1 d1;
    public final jo e1;
    public float f1;
    public float g1;
    public long h1;
    public final Paint i1;
    public final Paint j1;
    public final gm0 k1;
    public final gm0 l1;
    public final Drawable m1;
    public float n1;
    public final hn o1;
    private final Path p1;
    private final Path q1;
    public final Paint r1;
    public final Paint s1;
    public final Paint t1;
    public final Paint u1;
    public final hn v1;
    public final RectF w1;
    public final RectF x1;
    public final RectF y1;
    private final Path z1;

    public de1(Activity activity, FrameLayout frameLayout, l4b l4bVar, FrameLayout frameLayout2, y93 y93Var, tn0 tn0Var) {
        super(activity, frameLayout, l4bVar, frameLayout2, y93Var, tn0Var);
        this.Z0 = true;
        this.a1 = 0;
        htb htbVar = (htb) this;
        this.d1 = new ce1(htbVar, htbVar);
        jo joVar = new jo(false, true, true);
        this.e1 = joVar;
        i83 i83Var = i83.f;
        joVar.n(0.16f, 50L, i83Var);
        joVar.w(cm.M(15.0f));
        joVar.x(cm.o());
        joVar.t("0:00.0", true, true);
        joVar.u(-1);
        Paint paint = new Paint(1);
        this.i1 = paint;
        Paint paint2 = new Paint(1);
        this.j1 = paint2;
        gm0 gm0Var = new gm0(11, 360928);
        this.k1 = gm0Var;
        gm0 gm0Var2 = new gm0(12, 360928);
        this.l1 = gm0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        gm0Var.a = cm.M(47.0f);
        gm0Var.b = cm.M(55.0f);
        gm0Var.b();
        gm0Var2.a = cm.M(47.0f);
        gm0Var2.b = cm.M(55.0f);
        gm0Var2.b();
        this.m1 = getContext().getResources().getDrawable(2131231524).mutate();
        this.o1 = new hn(new zd1(htbVar, (byte) 0), 200L, i83Var, 0);
        this.p1 = new Path();
        this.q1 = new Path();
        this.r1 = new Paint(1);
        this.s1 = new Paint(1);
        this.t1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.u1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        zd1 zd1Var = new zd1(htbVar, (byte) 0);
        i83 i83Var2 = i83.h;
        this.v1 = new hn(zd1Var, 350L, i83Var2);
        this.w1 = new RectF();
        this.x1 = new RectF();
        this.y1 = new RectF();
        this.z1 = new Path();
        this.J1 = new hn(this, 0L, 350L, i83Var2);
        this.K1 = new hn(new zd1(htbVar, (byte) 0), 420L, i83Var2, 0);
        this.L1 = new hn(this, 0L, 350L, i83Var2);
        this.M1 = new hn(new zd1(htbVar, (byte) 0), 350L, i83Var2, 0);
        this.S1 = new zd1(htbVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        imageView.setImageResource(2131231525);
        imageView.setBackground(j6c.c0(1090519039, 1, cm.M(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(on6.M0(2131754731, null));
        addView(imageView, zdf.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new o91(htbVar, (byte) 6));
        ImageView imageView2 = new ImageView(activity);
        this.W0 = imageView2;
        td1 td1Var = new td1(5);
        this.X0 = td1Var;
        imageView2.setImageDrawable(td1Var);
        imageView2.setBackground(j6c.c0(1090519039, 1, cm.M(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(on6.M0(2131744111, null));
        A(86400, false);
        addView(imageView2, zdf.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new b0(htbVar, frameLayout, y93Var, (byte) 13));
    }

    public final void A(int i, boolean z) {
        int i2 = 0;
        while (true) {
            if (i2 < 4) {
                if (T1[i2] == i) {
                    break;
                }
                i2++;
            } else {
                i2 = 2;
                break;
            }
        }
        if (this.a1 == i2) {
            return;
        }
        this.a1 = i2;
        this.X0.f(i / 3600, false, z);
    }

    public final void B() {
        if (this.c1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
            String M0 = on6.M0(2131744019, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131744020, null);
            alertDialog$Builder.j(on6.M0(2131745927, null), new xh0(this, (byte) 28));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, this.a);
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
        if (!z && this.Z0) {
            i = 0;
        } else {
            i = 8;
        }
        ImageView imageView = this.W0;
        imageView.setVisibility(i);
        if (z) {
            i2 = 8;
        }
        this.V0.setVisibility(i2);
        if (z) {
            imageView.setVisibility(8);
        }
    }

    @Override
    public final void d(boolean z) {
        int i;
        if (!z) {
            if (this.Z0) {
                i = 0;
            } else {
                i = 8;
            }
            this.W0.setVisibility(i);
            this.V0.setVisibility(0);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public int getCaptionDefaultLimit() {
        return ep7.s1(this.b0).q4.s1.f();
    }

    @Override
    public int getCaptionPremiumLimit() {
        return ep7.s1(this.b0).q4.t1.f();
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
        if (this.G1 != null) {
            float d = this.J1.d(this.N1);
            float d2 = this.L1.d(this.P1);
            if (this.h1 <= 0) {
                this.h1 = System.currentTimeMillis();
            }
            float sin = (((float) Math.sin((((float) (System.currentTimeMillis() - this.h1)) / 900.0f) * 3.141592653589793d)) + 1.0f) / 2.0f;
            float M = rectF.left + cm.M(21.0f);
            float M2 = rectF.bottom - cm.M(20.0f);
            ce1 ce1Var = this.d1;
            ce1Var.setBounds((int) (M - cm.M(12.0f)), (int) (M2 - cm.M(12.0f)), (int) (M + cm.M(12.0f)), (int) (M2 + cm.M(12.0f)));
            ce1Var.draw(canvas3);
            int M3 = (int) ((rectF.bottom - cm.M(20.0f)) + cm.M(9.0f));
            jo joVar = this.e1;
            joVar.setBounds((int) ((rectF.left + cm.M(33.3f)) - (cm.M(10.0f) * d)), (int) ((rectF.bottom - cm.M(20.0f)) - cm.M(9.0f)), (int) (rectF.left + cm.M(133.3f)), M3);
            long b = this.G1.b();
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
            joVar.t(sb.toString(), true, true);
            joVar.C = (int) ((1.0f - d) * 255.0f);
            joVar.draw(canvas3);
            float f5 = 1.0f - d2;
            float f6 = (1.0f - this.f1) * f5;
            Paint c = this.T.c(1.0f);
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
                if (this.A1 == null) {
                    this.A1 = new y2c(on6.M0(2131744911, null), 15.0f, null);
                }
                if (this.B1 == null) {
                    Path path = new Path();
                    this.B1 = path;
                    path.moveTo(cm.M(3.83f), 0.0f);
                    this.B1.lineTo(0.0f, cm.M(5.0f));
                    this.B1.lineTo(cm.M(3.83f), cm.M(f2));
                    Paint paint2 = new Paint(1);
                    this.C1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.C1.setStrokeCap(Paint.Cap.ROUND);
                    this.C1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.C1.setStrokeWidth(cm.M(1.33f));
                this.A1.p = (int) ((rectF.width() - cm.M(116.0f)) - joVar.c());
                float e = le9.e(1.0f, this.f1, cm.M(6.0f) * sin, (rectF.centerX() - ((this.A1.j() + cm.M(11.33f)) / 2.0f)) - (cm.U1(this.f1, 1.0f, d2) * (rectF.width() / 6.0f)));
                if (paint != null) {
                    i2 = -1;
                } else {
                    i2 = -2130706433;
                }
                int p1 = j6c.p1(f3, i2);
                canvas3.save();
                canvas3.translate(e, rectF.centerY() - cm.M(5.0f));
                this.C1.setColor(p1);
                canvas3.drawPath(this.B1, this.C1);
                canvas3.restore();
                str2 = null;
                f4 = 15.0f;
                this.A1.c(e + cm.M(11.33f), rectF.centerY(), 1.0f, p1, canvas3);
            } else {
                f4 = 15.0f;
                str2 = null;
            }
            if (d2 > 0.0f) {
                y2c y2cVar = this.D1;
                if (y2cVar == null) {
                    y2cVar = new y2c(on6.M0(2131752545, str2), f4, cm.o());
                    this.D1 = y2cVar;
                }
                y2cVar.p = (int) ((rectF.width() - cm.M(116.0f)) - joVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.D1.j() / 2.0f));
                if (paint != null) {
                    i = -1;
                } else {
                    i = -2130706433;
                }
                canvas2 = canvas;
                this.D1.c(width, rectF.centerY(), 1.0f, j6c.p1(d2, i), canvas2);
                this.x1.set(width - cm.M(f), rectF.top, this.D1.j() + width + cm.M(f), rectF.bottom);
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
        boolean z2 = this.N1;
        hn hnVar = this.K1;
        float d = hnVar.d(z2);
        boolean z3 = this.P1;
        hn hnVar2 = this.M1;
        float d2 = hnVar2.d(z3);
        float e = this.o1.e(false, this.n1);
        float z4 = nk4.z(1.0f, this.f1, cm.M(30.0f) * e, cm.M(41.0f));
        float f10 = 1.0f - d;
        float f11 = z4 * f10 * f;
        float U1 = cm.U1(le9.e(1.0f, d2, getWidth() * 0.35f * this.f1, rectF.right - cm.M(20.0f)), rectF.left + cm.M(20.0f), d);
        float M = rectF.bottom - cm.M(20.0f);
        boolean e2 = fk6.e(360928);
        Paint paint = this.j1;
        if (e2) {
            gm0 gm0Var = this.k1;
            gm0Var.a = cm.M(47.0f);
            Paint paint2 = gm0Var.d;
            f2 = 0.0f;
            gm0Var.b = (cm.M(15.0f) * 0.6f) + cm.M(47.0f);
            f3 = d2;
            gm0 gm0Var2 = this.l1;
            gm0Var2.a = cm.M(50.0f);
            Paint paint3 = gm0Var2.d;
            f4 = f10;
            gm0Var2.b = (cm.M(12.0f) * 0.6f) + cm.M(50.0f);
            gm0Var2.e(e, 1.01f);
            gm0Var.e(e, 1.02f);
            paint3.setColor(j6c.p1(0.15f * f, paint.getColor()));
            canvas.save();
            float f12 = f11 / gm0Var2.a;
            canvas.scale(f12, f12, U1, M);
            gm0Var2.a(U1, M, canvas, paint3);
            canvas.restore();
            paint2.setColor(j6c.p1(0.3f * f, paint.getColor()));
            canvas.save();
            float f13 = f11 / gm0Var.a;
            canvas.scale(f13, f13, U1, M);
            gm0Var.a(U1, M, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = d2;
            f4 = f10;
        }
        float min = Math.min(f11, cm.M(55.0f));
        float f14 = f * 255.0f;
        paint.setAlpha((int) f14);
        canvas.drawCircle(U1, M, min, paint);
        canvas.save();
        this.p1.rewind();
        Path path = this.p1;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(U1, M, min, direction);
        canvas.clipPath(this.p1);
        Drawable drawable = this.m1;
        float intrinsicWidth = (drawable.getIntrinsicWidth() / 2.0f) * f4;
        if (this.O1) {
            f5 = f;
        } else {
            f5 = 1.0f;
        }
        int i = (int) (U1 - (intrinsicWidth * f5));
        float intrinsicHeight = (drawable.getIntrinsicHeight() / 2.0f) * f4;
        if (this.O1) {
            f6 = f;
        } else {
            f6 = 1.0f;
        }
        int i2 = (int) (M - (intrinsicHeight * f6));
        float intrinsicWidth2 = (drawable.getIntrinsicWidth() / 2.0f) * f4;
        if (this.O1) {
            f7 = f;
        } else {
            f7 = 1.0f;
        }
        int i3 = (int) ((intrinsicWidth2 * f7) + U1);
        float intrinsicHeight2 = (drawable.getIntrinsicHeight() / 2.0f) * f4;
        if (this.O1) {
            f8 = f;
        } else {
            f8 = 1.0f;
        }
        drawable.setBounds(i, i2, i3, (int) ((intrinsicHeight2 * f8) + M));
        float f15 = f4 * 255.0f;
        if (this.O1) {
            f9 = f;
        } else {
            f9 = 1.0f;
        }
        drawable.setAlpha((int) (f15 * f9));
        drawable.draw(canvas);
        if (f3 > f2) {
            float O = (cm.O(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = cm.P;
            rectF2.set(U1 - O, M - O, U1 + O, M + O);
            canvas.drawRoundRect(rectF2, cm.M(5.33f), cm.M(5.33f), this.i1);
        }
        canvas.restore();
        float f16 = hnVar.c;
        float f17 = hnVar2.c;
        if (this.f1 < 0.4f) {
            z = true;
        } else {
            z = false;
        }
        float h = nk4.h(1.0f, f16, cm.U1(this.v1.d(z), f2, f17), f);
        float M2 = rectF.right - cm.M(20.0f);
        float X1 = (cm.X1(f17, cm.M(50.0f), cm.M(36.0f)) * h) / 2.0f;
        float f18 = 1.0f - f17;
        float U12 = cm.U1(((rectF.bottom - cm.M(80.0f)) - X1) - ((cm.M(120.0f) * this.g1) * f18), rectF.bottom - cm.M(20.0f), 1.0f - h);
        float M3 = (cm.M(36.0f) * h) / 2.0f;
        RectF rectF3 = this.w1;
        rectF3.set(M2 - M3, U12 - X1, M3 + M2, X1 + U12);
        float X12 = cm.X1(f17, cm.M(18.0f), cm.M(14.0f));
        int p1 = j6c.p1(h, 536870912);
        Paint paint4 = this.s1;
        paint4.setShadowLayer(cm.M(1.0f), 0.0f, cm.M(0.66f), p1);
        paint4.setColor(0);
        canvas.drawRoundRect(rectF3, X12, X12, paint4);
        Paint c = this.V.c(h);
        if (c == null) {
            Paint paint5 = this.r1;
            paint5.setColor(1073741824);
            paint5.setAlpha((int) (64.0f * h));
            canvas.drawRoundRect(rectF3, X12, X12, paint5);
        } else {
            canvas.drawRoundRect(rectF3, X12, X12, c);
            Paint paint6 = this.e;
            paint6.setAlpha((int) (51.0f * h));
            canvas.drawRoundRect(rectF3, X12, X12, paint6);
        }
        canvas.save();
        canvas.scale(h, h, M2, U12);
        int p12 = j6c.p1(h, -1);
        Paint paint7 = this.t1;
        paint7.setColor(p12);
        int p13 = j6c.p1(h * f18, -1);
        Paint paint8 = this.u1;
        paint8.setColor(p13);
        float M4 = (cm.M(4.0f) * f18) + U12;
        canvas.rotate(this.g1 * 12.0f * f18, M2, M4);
        float X13 = cm.X1(f17, cm.M(15.33f), cm.M(13.0f)) / 2.0f;
        float X14 = cm.X1(f17, cm.M(12.66f), cm.M(13.0f)) / 2.0f;
        float f19 = M4 - X14;
        RectF rectF4 = this.y1;
        rectF4.set(M2 - X13, f19, X13 + M2, M4 + X14);
        canvas.drawRoundRect(rectF4, cm.M(3.66f), cm.M(3.66f), paint7);
        if (f17 < 1.0f) {
            canvas.save();
            canvas.rotate(this.g1 * 12.0f * f18, M2, f19);
            canvas.translate(0.0f, X14 * f17);
            canvas.scale(f18, f18, M2, f19);
            this.z1.rewind();
            float M5 = cm.M(4.33f);
            float M6 = f19 - cm.M(3.66f);
            float f20 = M2 + M5;
            this.z1.moveTo(f20, cm.M(3.66f) + M6);
            this.z1.lineTo(f20, M6);
            RectF rectF5 = cm.P;
            float f21 = M2 - M5;
            rectF5.set(f21, M6 - M5, f20, M5 + M6);
            this.z1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.z1.lineTo(f21, (cm.U1(cm.U1(0.4f, 0.0f, this.g1), 1.0f, f17) * cm.M(3.66f)) + M6);
            paint8.setStrokeWidth(cm.M(2.0f));
            canvas.drawPath(this.z1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.N1) {
            ImageView imageView = this.V0;
            int visibility = imageView.getVisibility();
            hn hnVar3 = this.P0;
            ImageView imageView2 = this.W0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || hnVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.r0) * 255.0f), 31);
                this.q1.rewind();
                this.q1.addRoundRect(rectF, cm.M(21.0f), cm.M(21.0f), direction);
                canvas.clipPath(this.q1);
                if (imageView.getVisibility() == 4 || hnVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((cm.M(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || hnVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((cm.M(180.0f) * f4) + imageView2.getX(), imageView2.getY());
                    imageView2.draw(canvas);
                    canvas.restore();
                }
                canvas.restore();
            }
        }
        Drawable drawable2 = this.b1;
        if (drawable2 == null) {
            drawable2 = getContext().getDrawable(2131230881);
            this.b1 = drawable2;
        }
        drawable2.setAlpha((int) (f14 * f4));
        float timelineHeight = getTimelineHeight();
        this.b1.setBounds(cm.M(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - cm.M(48.0f)), (int) (rectF.left + cm.M(40.0f)), (int) ((rectF.top - timelineHeight) - cm.M(12.0f)));
        this.b1.draw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ce1 ce1Var = this.d1;
        bi9 bi9Var = ce1Var.h;
        ce1Var.f = true;
        if (ce1Var.g) {
            bi9Var.start();
        }
        bi9Var.N(ce1Var.i);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ce1 ce1Var = this.d1;
        ce1Var.f = false;
        bi9 bi9Var = ce1Var.h;
        bi9Var.stop();
        bi9Var.N(null);
    }

    public void setAmplitude(double d) {
        this.n1 = (float) (Math.min(1800.0d, d) / 1800.0d);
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
        ImageView imageView = this.V0;
        imageView.setImageResource(i);
        if (z) {
            i2 = 2131754783;
        } else {
            i2 = 2131754731;
        }
        imageView.setContentDescription(on6.M0(i2, null));
        this.c1 = z;
    }

    public void setOnPeriodUpdate(yvc yvcVar) {
        this.E1 = yvcVar;
    }

    public void setOnPremiumHint(yvc yvcVar) {
        this.F1 = yvcVar;
    }

    public void setPeriod(int i) {
        A(i, true);
    }

    public void setPeriodVisible(boolean z) {
        int i;
        this.Z0 = z;
        if (z && !this.s0) {
            i = 0;
        } else {
            i = 8;
        }
        this.W0.setVisibility(i);
    }

    @Override
    public final void u(float f) {
        float f2 = 1.0f - f;
        this.W0.setAlpha(f2);
        this.V0.setAlpha(f2);
    }

    public final void z(boolean z, boolean z2) {
        cm.r(this.S1);
        this.O1 = true;
        this.R1 = false;
        this.N0 = false;
        this.O0 = (int) ((getBounds().right - cm.M(20.0f)) - ((getWidth() * 0.35f) * this.f1));
        invalidate();
        be1 be1Var = this.G1;
        if (be1Var != null) {
            if (!z) {
                if (z2) {
                    be1Var.y = true;
                    cm.r(be1Var.h);
                    CameraController.getInstance().stopVideoRecording(be1Var.a.getCameraSessionRecording(), false, false);
                    be1Var.a(false);
                } else {
                    be1Var.c();
                }
            }
            this.G1 = null;
        }
        n();
    }
}
