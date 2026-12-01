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
public abstract class mc1 extends dc1 {
    public static final int[] Q1 = {21600, 43200, 86400, 172800};
    public ppb A1;
    public phc B1;
    public phc C1;
    public kc1 D1;
    public float E1;
    public float F1;
    public final lm G1;
    public final lm H1;
    public final lm I1;
    public final lm J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public boolean O1;
    public final ic1 P1;
    public final ImageView S0;
    public final ImageView T0;
    public final cc1 U0;
    public hx5 V0;
    public boolean W0;
    public int X0;
    public Drawable Y0;
    public boolean Z0;
    public final lc1 a1;
    public final gn b1;
    public float c1;
    public float d1;
    public long e1;
    public final Paint f1;
    public final Paint g1;
    public final rk0 h1;
    public final rk0 i1;
    public final Drawable j1;
    public float k1;
    public final lm l1;
    private final Path m1;
    private final Path n1;
    public final Paint o1;
    public final Paint p1;
    public final Paint q1;
    public final Paint r1;
    public final lm s1;
    public final RectF t1;
    public final RectF u1;
    public final RectF v1;
    private final Path w1;
    public ppb x1;
    private Path y1;
    public Paint z1;

    public mc1(Activity activity, FrameLayout frameLayout, sra sraVar, FrameLayout frameLayout2, d73 d73Var, em0 em0Var) {
        super(activity, frameLayout, sraVar, frameLayout2, d73Var, em0Var);
        this.W0 = true;
        this.X0 = 0;
        hgb hgbVar = (hgb) this;
        this.a1 = new lc1(hgbVar, hgbVar);
        gn gnVar = new gn(false, true, true);
        this.b1 = gnVar;
        q53 q53Var = q53.f;
        gnVar.n(0.16f, 50L, q53Var);
        gnVar.w(gl.M(15.0f));
        gnVar.x(gl.o());
        gnVar.t("0:00.0", true, true);
        gnVar.u(-1);
        Paint paint = new Paint(1);
        this.f1 = paint;
        Paint paint2 = new Paint(1);
        this.g1 = paint2;
        rk0 rk0Var = new rk0(11, 360928);
        this.h1 = rk0Var;
        rk0 rk0Var2 = new rk0(12, 360928);
        this.i1 = rk0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        rk0Var.a = gl.M(47.0f);
        rk0Var.b = gl.M(55.0f);
        rk0Var.b();
        rk0Var2.a = gl.M(47.0f);
        rk0Var2.b = gl.M(55.0f);
        rk0Var2.b();
        this.j1 = getContext().getResources().getDrawable(2131231522).mutate();
        this.l1 = new lm(new ic1(hgbVar, (byte) 0), 200L, q53Var, 0);
        this.m1 = new Path();
        this.n1 = new Path();
        this.o1 = new Paint(1);
        this.p1 = new Paint(1);
        this.q1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.r1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        ic1 ic1Var = new ic1(hgbVar, (byte) 0);
        q53 q53Var2 = q53.h;
        this.s1 = new lm(ic1Var, 350L, q53Var2);
        this.t1 = new RectF();
        this.u1 = new RectF();
        this.v1 = new RectF();
        this.w1 = new Path();
        this.G1 = new lm(this, 0L, 350L, q53Var2);
        this.H1 = new lm(new ic1(hgbVar, (byte) 0), 420L, q53Var2, 0);
        this.I1 = new lm(this, 0L, 350L, q53Var2);
        this.J1 = new lm(new ic1(hgbVar, (byte) 0), 350L, q53Var2, 0);
        this.P1 = new ic1(hgbVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        imageView.setImageResource(2131231523);
        imageView.setBackground(zsb.f0(1090519039, 1, gl.M(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(ue6.M0(2131754731, null));
        addView(imageView, rxe.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new f91(hgbVar, (byte) 5));
        ImageView imageView2 = new ImageView(activity);
        this.T0 = imageView2;
        cc1 cc1Var = new cc1(5);
        this.U0 = cc1Var;
        imageView2.setImageDrawable(cc1Var);
        imageView2.setBackground(zsb.f0(1090519039, 1, gl.M(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(ue6.M0(2131744236, null));
        A(86400, false);
        addView(imageView2, rxe.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new c0(hgbVar, frameLayout, d73Var, (byte) 13));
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
            String M0 = ue6.M0(2131744144, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131744145, null);
            alertDialog$Builder.j(ue6.M0(2131746040, null), new ng0(this, (byte) 28));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                xtb.X(textView, zsb.q7, this.a);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public int getCaptionDefaultLimit() {
        return fg7.s1(this.V).l4.r1.f();
    }

    @Override
    public int getCaptionPremiumLimit() {
        return fg7.s1(this.V).l4.s1.f();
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
            float M = rectF.left + gl.M(21.0f);
            float M2 = rectF.bottom - gl.M(20.0f);
            lc1 lc1Var = this.a1;
            lc1Var.setBounds((int) (M - gl.M(12.0f)), (int) (M2 - gl.M(12.0f)), (int) (M + gl.M(12.0f)), (int) (M2 + gl.M(12.0f)));
            lc1Var.draw(canvas3);
            int M3 = (int) ((rectF.bottom - gl.M(20.0f)) + gl.M(9.0f));
            gn gnVar = this.b1;
            gnVar.setBounds((int) ((rectF.left + gl.M(33.3f)) - (gl.M(10.0f) * d)), (int) ((rectF.bottom - gl.M(20.0f)) - gl.M(9.0f)), (int) (rectF.left + gl.M(133.3f)), M3);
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
            gnVar.t(sb.toString(), true, true);
            gnVar.C = (int) ((1.0f - d) * 255.0f);
            gnVar.draw(canvas3);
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
                    this.x1 = new ppb(ue6.M0(2131745033, null), 15.0f, null);
                }
                if (this.y1 == null) {
                    Path path = new Path();
                    this.y1 = path;
                    path.moveTo(gl.M(3.83f), 0.0f);
                    this.y1.lineTo(0.0f, gl.M(5.0f));
                    this.y1.lineTo(gl.M(3.83f), gl.M(f2));
                    Paint paint2 = new Paint(1);
                    this.z1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.z1.setStrokeCap(Paint.Cap.ROUND);
                    this.z1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.z1.setStrokeWidth(gl.M(1.33f));
                this.x1.p = (int) ((rectF.width() - gl.M(116.0f)) - gnVar.c());
                float B = rw6.B(1.0f, this.c1, gl.M(6.0f) * sin, (rectF.centerX() - ((this.x1.j() + gl.M(11.33f)) / 2.0f)) - (gl.S1(this.c1, 1.0f, d2) * (rectF.width() / 6.0f)));
                if (paint != null) {
                    i2 = -1;
                } else {
                    i2 = -2130706433;
                }
                int p1 = zsb.p1(f3, i2);
                canvas3.save();
                canvas3.translate(B, rectF.centerY() - gl.M(5.0f));
                this.z1.setColor(p1);
                canvas3.drawPath(this.y1, this.z1);
                canvas3.restore();
                str2 = null;
                f4 = 15.0f;
                this.x1.c(B + gl.M(11.33f), rectF.centerY(), 1.0f, p1, canvas3);
            } else {
                f4 = 15.0f;
                str2 = null;
            }
            if (d2 > 0.0f) {
                ppb ppbVar = this.A1;
                if (ppbVar == null) {
                    ppbVar = new ppb(ue6.M0(2131752543, str2), f4, gl.o());
                    this.A1 = ppbVar;
                }
                ppbVar.p = (int) ((rectF.width() - gl.M(116.0f)) - gnVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.A1.j() / 2.0f));
                if (paint != null) {
                    i = -1;
                } else {
                    i = -2130706433;
                }
                canvas2 = canvas;
                this.A1.c(width, rectF.centerY(), 1.0f, zsb.p1(d2, i), canvas2);
                this.u1.set(width - gl.M(f), rectF.top, this.A1.j() + width + gl.M(f), rectF.bottom);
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
        lm lmVar = this.H1;
        float d = lmVar.d(z2);
        boolean z3 = this.M1;
        lm lmVar2 = this.J1;
        float d2 = lmVar2.d(z3);
        float e = this.l1.e(false, this.k1);
        float A = nf4.A(1.0f, this.c1, gl.M(30.0f) * e, gl.M(41.0f));
        float f10 = 1.0f - d;
        float f11 = A * f10 * f;
        float S1 = gl.S1(rw6.B(1.0f, d2, getWidth() * 0.35f * this.c1, rectF.right - gl.M(20.0f)), rectF.left + gl.M(20.0f), d);
        float M = rectF.bottom - gl.M(20.0f);
        boolean e2 = mb6.e(360928);
        Paint paint = this.g1;
        if (e2) {
            rk0 rk0Var = this.h1;
            rk0Var.a = gl.M(47.0f);
            Paint paint2 = rk0Var.d;
            f2 = 0.0f;
            rk0Var.b = (gl.M(15.0f) * 0.6f) + gl.M(47.0f);
            f3 = d2;
            rk0 rk0Var2 = this.i1;
            rk0Var2.a = gl.M(50.0f);
            Paint paint3 = rk0Var2.d;
            f4 = f10;
            rk0Var2.b = (gl.M(12.0f) * 0.6f) + gl.M(50.0f);
            rk0Var2.e(e, 1.01f);
            rk0Var.e(e, 1.02f);
            paint3.setColor(zsb.p1(0.15f * f, paint.getColor()));
            canvas.save();
            float f12 = f11 / rk0Var2.a;
            canvas.scale(f12, f12, S1, M);
            rk0Var2.a(S1, M, canvas, paint3);
            canvas.restore();
            paint2.setColor(zsb.p1(0.3f * f, paint.getColor()));
            canvas.save();
            float f13 = f11 / rk0Var.a;
            canvas.scale(f13, f13, S1, M);
            rk0Var.a(S1, M, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = d2;
            f4 = f10;
        }
        float min = Math.min(f11, gl.M(55.0f));
        float f14 = f * 255.0f;
        paint.setAlpha((int) f14);
        canvas.drawCircle(S1, M, min, paint);
        canvas.save();
        this.m1.rewind();
        Path path = this.m1;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(S1, M, min, direction);
        canvas.clipPath(this.m1);
        Drawable drawable = this.j1;
        float intrinsicWidth = (drawable.getIntrinsicWidth() / 2.0f) * f4;
        if (this.L1) {
            f5 = f;
        } else {
            f5 = 1.0f;
        }
        int i = (int) (S1 - (intrinsicWidth * f5));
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
        int i3 = (int) ((intrinsicWidth2 * f7) + S1);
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
            float O = (gl.O(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = gl.P;
            rectF2.set(S1 - O, M - O, S1 + O, M + O);
            canvas.drawRoundRect(rectF2, gl.M(5.33f), gl.M(5.33f), this.f1);
        }
        canvas.restore();
        float f16 = lmVar.c;
        float f17 = lmVar2.c;
        if (this.c1 < 0.4f) {
            z = true;
        } else {
            z = false;
        }
        float z4 = nf4.z(1.0f, f16, gl.S1(this.s1.d(z), f2, f17), f);
        float M2 = rectF.right - gl.M(20.0f);
        float V1 = (gl.V1(f17, gl.M(50.0f), gl.M(36.0f)) * z4) / 2.0f;
        float f18 = 1.0f - f17;
        float S12 = gl.S1(((rectF.bottom - gl.M(80.0f)) - V1) - ((gl.M(120.0f) * this.d1) * f18), rectF.bottom - gl.M(20.0f), 1.0f - z4);
        float M3 = (gl.M(36.0f) * z4) / 2.0f;
        RectF rectF3 = this.t1;
        rectF3.set(M2 - M3, S12 - V1, M3 + M2, V1 + S12);
        float V12 = gl.V1(f17, gl.M(18.0f), gl.M(14.0f));
        int p1 = zsb.p1(z4, 536870912);
        Paint paint4 = this.p1;
        paint4.setShadowLayer(gl.M(1.0f), 0.0f, gl.M(0.66f), p1);
        paint4.setColor(0);
        canvas.drawRoundRect(rectF3, V12, V12, paint4);
        Paint c = this.S.c(z4);
        if (c == null) {
            Paint paint5 = this.o1;
            paint5.setColor(1073741824);
            paint5.setAlpha((int) (64.0f * z4));
            canvas.drawRoundRect(rectF3, V12, V12, paint5);
        } else {
            canvas.drawRoundRect(rectF3, V12, V12, c);
            Paint paint6 = this.e;
            paint6.setAlpha((int) (51.0f * z4));
            canvas.drawRoundRect(rectF3, V12, V12, paint6);
        }
        canvas.save();
        canvas.scale(z4, z4, M2, S12);
        int p12 = zsb.p1(z4, -1);
        Paint paint7 = this.q1;
        paint7.setColor(p12);
        int p13 = zsb.p1(z4 * f18, -1);
        Paint paint8 = this.r1;
        paint8.setColor(p13);
        float M4 = (gl.M(4.0f) * f18) + S12;
        canvas.rotate(this.d1 * 12.0f * f18, M2, M4);
        float V13 = gl.V1(f17, gl.M(15.33f), gl.M(13.0f)) / 2.0f;
        float V14 = gl.V1(f17, gl.M(12.66f), gl.M(13.0f)) / 2.0f;
        float f19 = M4 - V14;
        RectF rectF4 = this.v1;
        rectF4.set(M2 - V13, f19, V13 + M2, M4 + V14);
        canvas.drawRoundRect(rectF4, gl.M(3.66f), gl.M(3.66f), paint7);
        if (f17 < 1.0f) {
            canvas.save();
            canvas.rotate(this.d1 * 12.0f * f18, M2, f19);
            canvas.translate(0.0f, V14 * f17);
            canvas.scale(f18, f18, M2, f19);
            this.w1.rewind();
            float M5 = gl.M(4.33f);
            float M6 = f19 - gl.M(3.66f);
            float f20 = M2 + M5;
            this.w1.moveTo(f20, gl.M(3.66f) + M6);
            this.w1.lineTo(f20, M6);
            RectF rectF5 = gl.P;
            float f21 = M2 - M5;
            rectF5.set(f21, M6 - M5, f20, M5 + M6);
            this.w1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.w1.lineTo(f21, (gl.S1(gl.S1(0.4f, 0.0f, this.d1), 1.0f, f17) * gl.M(3.66f)) + M6);
            paint8.setStrokeWidth(gl.M(2.0f));
            canvas.drawPath(this.w1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.K1) {
            ImageView imageView = this.S0;
            int visibility = imageView.getVisibility();
            lm lmVar3 = this.M0;
            ImageView imageView2 = this.T0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || lmVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.o0) * 255.0f), 31);
                this.n1.rewind();
                this.n1.addRoundRect(rectF, gl.M(21.0f), gl.M(21.0f), direction);
                canvas.clipPath(this.n1);
                if (imageView.getVisibility() == 4 || lmVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((gl.M(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || lmVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((gl.M(180.0f) * f4) + imageView2.getX(), imageView2.getY());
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
        this.Y0.setBounds(gl.M(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - gl.M(48.0f)), (int) (rectF.left + gl.M(40.0f)), (int) ((rectF.top - timelineHeight) - gl.M(12.0f)));
        this.Y0.draw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lc1 lc1Var = this.a1;
        o69 o69Var = lc1Var.h;
        lc1Var.f = true;
        if (lc1Var.g) {
            o69Var.start();
        }
        o69Var.M(lc1Var.i);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lc1 lc1Var = this.a1;
        lc1Var.f = false;
        o69 o69Var = lc1Var.h;
        o69Var.stop();
        o69Var.M(null);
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
        imageView.setContentDescription(ue6.M0(i2, null));
        this.Z0 = z;
    }

    public void setOnPeriodUpdate(phc phcVar) {
        this.B1 = phcVar;
    }

    public void setOnPremiumHint(phc phcVar) {
        this.C1 = phcVar;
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
        gl.r(this.P1);
        this.L1 = true;
        this.O1 = false;
        this.K0 = false;
        this.L0 = (int) ((getBounds().right - gl.M(20.0f)) - ((getWidth() * 0.35f) * this.c1));
        invalidate();
        kc1 kc1Var = this.D1;
        if (kc1Var != null) {
            if (!z) {
                if (z2) {
                    kc1Var.y = true;
                    gl.r(kc1Var.h);
                    CameraController.getInstance().stopVideoRecording(kc1Var.a.getCameraSessionRecording(), false, false);
                    kc1Var.a(false);
                } else {
                    kc1Var.c();
                }
            }
            this.D1 = null;
        }
        n();
    }
}
