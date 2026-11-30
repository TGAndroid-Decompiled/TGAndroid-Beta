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
public abstract class bc1 extends sb1 {
    public static final int[] Q1 = {21600, 43200, 86400, 172800};
    public mob A1;
    public ngc B1;
    public ngc C1;
    public zb1 D1;
    public float E1;
    public float F1;
    public final mm G1;
    public final mm H1;
    public final mm I1;
    public final mm J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public boolean O1;
    public final xb1 P1;
    public final ImageView S0;
    public final ImageView T0;
    public final rb1 U0;
    public jw5 V0;
    public boolean W0;
    public int X0;
    public Drawable Y0;
    public boolean Z0;
    public final ac1 a1;
    public final hn b1;
    public float c1;
    public float d1;
    public long e1;
    public final Paint f1;
    public final Paint g1;
    public final gk0 h1;
    public final gk0 i1;
    public final Drawable j1;
    public float k1;
    public final mm l1;
    private final Path m1;
    private final Path n1;
    public final Paint o1;
    public final Paint p1;
    public final Paint q1;
    public final Paint r1;
    public final mm s1;
    public final RectF t1;
    public final RectF u1;
    public final RectF v1;
    private final Path w1;
    public mob x1;
    private Path y1;
    public Paint z1;

    public bc1(Activity activity, FrameLayout frameLayout, rqa rqaVar, FrameLayout frameLayout2, j63 j63Var, tl0 tl0Var) {
        super(activity, frameLayout, rqaVar, frameLayout2, j63Var, tl0Var);
        this.W0 = true;
        this.X0 = 0;
        gfb gfbVar = (gfb) this;
        this.a1 = new ac1(gfbVar, gfbVar);
        hn hnVar = new hn(false, true, true);
        this.b1 = hnVar;
        v43 v43Var = v43.f;
        hnVar.n(0.16f, 50L, v43Var);
        hnVar.w(hl.M(15.0f));
        hnVar.x(hl.o());
        hnVar.t("0:00.0", true, true);
        hnVar.u(-1);
        Paint paint = new Paint(1);
        this.f1 = paint;
        Paint paint2 = new Paint(1);
        this.g1 = paint2;
        gk0 gk0Var = new gk0(11, 360928);
        this.h1 = gk0Var;
        gk0 gk0Var2 = new gk0(12, 360928);
        this.i1 = gk0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        gk0Var.a = hl.M(47.0f);
        gk0Var.b = hl.M(55.0f);
        gk0Var.b();
        gk0Var2.a = hl.M(47.0f);
        gk0Var2.b = hl.M(55.0f);
        gk0Var2.b();
        this.j1 = getContext().getResources().getDrawable(2131231522).mutate();
        this.l1 = new mm(new xb1(gfbVar, (byte) 0), 200L, v43Var, 0);
        this.m1 = new Path();
        this.n1 = new Path();
        this.o1 = new Paint(1);
        this.p1 = new Paint(1);
        this.q1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.r1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        xb1 xb1Var = new xb1(gfbVar, (byte) 0);
        v43 v43Var2 = v43.h;
        this.s1 = new mm(xb1Var, 350L, v43Var2);
        this.t1 = new RectF();
        this.u1 = new RectF();
        this.v1 = new RectF();
        this.w1 = new Path();
        this.G1 = new mm(this, 0L, 350L, v43Var2);
        this.H1 = new mm(new xb1(gfbVar, (byte) 0), 420L, v43Var2, 0);
        this.I1 = new mm(this, 0L, 350L, v43Var2);
        this.J1 = new mm(new xb1(gfbVar, (byte) 0), 350L, v43Var2, 0);
        this.P1 = new xb1(gfbVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        imageView.setImageResource(2131231523);
        imageView.setBackground(xrb.f0(1090519039, 1, hl.M(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(xd6.M0(2131754731, null));
        addView(imageView, rwe.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new t81(gfbVar, (byte) 5));
        ImageView imageView2 = new ImageView(activity);
        this.T0 = imageView2;
        rb1 rb1Var = new rb1(5);
        this.U0 = rb1Var;
        imageView2.setImageDrawable(rb1Var);
        imageView2.setBackground(xrb.f0(1090519039, 1, hl.M(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(xd6.M0(2131744236, null));
        A(86400, false);
        addView(imageView2, rwe.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new c0(gfbVar, frameLayout, j63Var, (byte) 13));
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
            String M0 = xd6.M0(2131744144, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131744145, null);
            alertDialog$Builder.j(xd6.M0(2131746040, null), new tg0(this, (byte) 27));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, this.a);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public int getCaptionDefaultLimit() {
        return ef7.s1(this.V).l4.r1.f();
    }

    @Override
    public int getCaptionPremiumLimit() {
        return ef7.s1(this.V).l4.s1.f();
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
            float M = rectF.left + hl.M(21.0f);
            float M2 = rectF.bottom - hl.M(20.0f);
            ac1 ac1Var = this.a1;
            ac1Var.setBounds((int) (M - hl.M(12.0f)), (int) (M2 - hl.M(12.0f)), (int) (M + hl.M(12.0f)), (int) (M2 + hl.M(12.0f)));
            ac1Var.draw(canvas3);
            int M3 = (int) ((rectF.bottom - hl.M(20.0f)) + hl.M(9.0f));
            hn hnVar = this.b1;
            hnVar.setBounds((int) ((rectF.left + hl.M(33.3f)) - (hl.M(10.0f) * d)), (int) ((rectF.bottom - hl.M(20.0f)) - hl.M(9.0f)), (int) (rectF.left + hl.M(133.3f)), M3);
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
            hnVar.t(sb.toString(), true, true);
            hnVar.C = (int) ((1.0f - d) * 255.0f);
            hnVar.draw(canvas3);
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
                    this.x1 = new mob(xd6.M0(2131745033, null), 15.0f, null);
                }
                if (this.y1 == null) {
                    Path path = new Path();
                    this.y1 = path;
                    path.moveTo(hl.M(3.83f), 0.0f);
                    this.y1.lineTo(0.0f, hl.M(5.0f));
                    this.y1.lineTo(hl.M(3.83f), hl.M(f2));
                    Paint paint2 = new Paint(1);
                    this.z1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.z1.setStrokeCap(Paint.Cap.ROUND);
                    this.z1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.z1.setStrokeWidth(hl.M(1.33f));
                this.x1.p = (int) ((rectF.width() - hl.M(116.0f)) - hnVar.c());
                float B = uv6.B(1.0f, this.c1, hl.M(6.0f) * sin, (rectF.centerX() - ((this.x1.j() + hl.M(11.33f)) / 2.0f)) - (hl.S1(this.c1, 1.0f, d2) * (rectF.width() / 6.0f)));
                if (paint != null) {
                    i2 = -1;
                } else {
                    i2 = -2130706433;
                }
                int p1 = xrb.p1(f3, i2);
                canvas3.save();
                canvas3.translate(B, rectF.centerY() - hl.M(5.0f));
                this.z1.setColor(p1);
                canvas3.drawPath(this.y1, this.z1);
                canvas3.restore();
                str2 = null;
                f4 = 15.0f;
                this.x1.c(B + hl.M(11.33f), rectF.centerY(), 1.0f, p1, canvas3);
            } else {
                f4 = 15.0f;
                str2 = null;
            }
            if (d2 > 0.0f) {
                mob mobVar = this.A1;
                if (mobVar == null) {
                    mobVar = new mob(xd6.M0(2131752543, str2), f4, hl.o());
                    this.A1 = mobVar;
                }
                mobVar.p = (int) ((rectF.width() - hl.M(116.0f)) - hnVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.A1.j() / 2.0f));
                if (paint != null) {
                    i = -1;
                } else {
                    i = -2130706433;
                }
                canvas2 = canvas;
                this.A1.c(width, rectF.centerY(), 1.0f, xrb.p1(d2, i), canvas2);
                this.u1.set(width - hl.M(f), rectF.top, this.A1.j() + width + hl.M(f), rectF.bottom);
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
        mm mmVar = this.H1;
        float d = mmVar.d(z2);
        boolean z3 = this.M1;
        mm mmVar2 = this.J1;
        float d2 = mmVar2.d(z3);
        float e = this.l1.e(false, this.k1);
        float A = se4.A(1.0f, this.c1, hl.M(30.0f) * e, hl.M(41.0f));
        float f10 = 1.0f - d;
        float f11 = A * f10 * f;
        float S1 = hl.S1(uv6.B(1.0f, d2, getWidth() * 0.35f * this.c1, rectF.right - hl.M(20.0f)), rectF.left + hl.M(20.0f), d);
        float M = rectF.bottom - hl.M(20.0f);
        boolean e2 = oa6.e(360928);
        Paint paint = this.g1;
        if (e2) {
            gk0 gk0Var = this.h1;
            gk0Var.a = hl.M(47.0f);
            Paint paint2 = gk0Var.d;
            f2 = 0.0f;
            gk0Var.b = (hl.M(15.0f) * 0.6f) + hl.M(47.0f);
            f3 = d2;
            gk0 gk0Var2 = this.i1;
            gk0Var2.a = hl.M(50.0f);
            Paint paint3 = gk0Var2.d;
            f4 = f10;
            gk0Var2.b = (hl.M(12.0f) * 0.6f) + hl.M(50.0f);
            gk0Var2.e(e, 1.01f);
            gk0Var.e(e, 1.02f);
            paint3.setColor(xrb.p1(0.15f * f, paint.getColor()));
            canvas.save();
            float f12 = f11 / gk0Var2.a;
            canvas.scale(f12, f12, S1, M);
            gk0Var2.a(S1, M, canvas, paint3);
            canvas.restore();
            paint2.setColor(xrb.p1(0.3f * f, paint.getColor()));
            canvas.save();
            float f13 = f11 / gk0Var.a;
            canvas.scale(f13, f13, S1, M);
            gk0Var.a(S1, M, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = d2;
            f4 = f10;
        }
        float min = Math.min(f11, hl.M(55.0f));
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
            float O = (hl.O(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = hl.P;
            rectF2.set(S1 - O, M - O, S1 + O, M + O);
            canvas.drawRoundRect(rectF2, hl.M(5.33f), hl.M(5.33f), this.f1);
        }
        canvas.restore();
        float f16 = mmVar.c;
        float f17 = mmVar2.c;
        if (this.c1 < 0.4f) {
            z = true;
        } else {
            z = false;
        }
        float z4 = se4.z(1.0f, f16, hl.S1(this.s1.d(z), f2, f17), f);
        float M2 = rectF.right - hl.M(20.0f);
        float V1 = (hl.V1(f17, hl.M(50.0f), hl.M(36.0f)) * z4) / 2.0f;
        float f18 = 1.0f - f17;
        float S12 = hl.S1(((rectF.bottom - hl.M(80.0f)) - V1) - ((hl.M(120.0f) * this.d1) * f18), rectF.bottom - hl.M(20.0f), 1.0f - z4);
        float M3 = (hl.M(36.0f) * z4) / 2.0f;
        RectF rectF3 = this.t1;
        rectF3.set(M2 - M3, S12 - V1, M3 + M2, V1 + S12);
        float V12 = hl.V1(f17, hl.M(18.0f), hl.M(14.0f));
        int p1 = xrb.p1(z4, 536870912);
        Paint paint4 = this.p1;
        paint4.setShadowLayer(hl.M(1.0f), 0.0f, hl.M(0.66f), p1);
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
        int p12 = xrb.p1(z4, -1);
        Paint paint7 = this.q1;
        paint7.setColor(p12);
        int p13 = xrb.p1(z4 * f18, -1);
        Paint paint8 = this.r1;
        paint8.setColor(p13);
        float M4 = (hl.M(4.0f) * f18) + S12;
        canvas.rotate(this.d1 * 12.0f * f18, M2, M4);
        float V13 = hl.V1(f17, hl.M(15.33f), hl.M(13.0f)) / 2.0f;
        float V14 = hl.V1(f17, hl.M(12.66f), hl.M(13.0f)) / 2.0f;
        float f19 = M4 - V14;
        RectF rectF4 = this.v1;
        rectF4.set(M2 - V13, f19, V13 + M2, M4 + V14);
        canvas.drawRoundRect(rectF4, hl.M(3.66f), hl.M(3.66f), paint7);
        if (f17 < 1.0f) {
            canvas.save();
            canvas.rotate(this.d1 * 12.0f * f18, M2, f19);
            canvas.translate(0.0f, V14 * f17);
            canvas.scale(f18, f18, M2, f19);
            this.w1.rewind();
            float M5 = hl.M(4.33f);
            float M6 = f19 - hl.M(3.66f);
            float f20 = M2 + M5;
            this.w1.moveTo(f20, hl.M(3.66f) + M6);
            this.w1.lineTo(f20, M6);
            RectF rectF5 = hl.P;
            float f21 = M2 - M5;
            rectF5.set(f21, M6 - M5, f20, M5 + M6);
            this.w1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.w1.lineTo(f21, (hl.S1(hl.S1(0.4f, 0.0f, this.d1), 1.0f, f17) * hl.M(3.66f)) + M6);
            paint8.setStrokeWidth(hl.M(2.0f));
            canvas.drawPath(this.w1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.K1) {
            ImageView imageView = this.S0;
            int visibility = imageView.getVisibility();
            mm mmVar3 = this.M0;
            ImageView imageView2 = this.T0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || mmVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.o0) * 255.0f), 31);
                this.n1.rewind();
                this.n1.addRoundRect(rectF, hl.M(21.0f), hl.M(21.0f), direction);
                canvas.clipPath(this.n1);
                if (imageView.getVisibility() == 4 || mmVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((hl.M(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || mmVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((hl.M(180.0f) * f4) + imageView2.getX(), imageView2.getY());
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
        this.Y0.setBounds(hl.M(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - hl.M(48.0f)), (int) (rectF.left + hl.M(40.0f)), (int) ((rectF.top - timelineHeight) - hl.M(12.0f)));
        this.Y0.draw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ac1 ac1Var = this.a1;
        p59 p59Var = ac1Var.h;
        ac1Var.f = true;
        if (ac1Var.g) {
            p59Var.start();
        }
        p59Var.M(ac1Var.i);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ac1 ac1Var = this.a1;
        ac1Var.f = false;
        p59 p59Var = ac1Var.h;
        p59Var.stop();
        p59Var.M(null);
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
        imageView.setContentDescription(xd6.M0(i2, null));
        this.Z0 = z;
    }

    public void setOnPeriodUpdate(ngc ngcVar) {
        this.B1 = ngcVar;
    }

    public void setOnPremiumHint(ngc ngcVar) {
        this.C1 = ngcVar;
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
        hl.r(this.P1);
        this.L1 = true;
        this.O1 = false;
        this.K0 = false;
        this.L0 = (int) ((getBounds().right - hl.M(20.0f)) - ((getWidth() * 0.35f) * this.c1));
        invalidate();
        zb1 zb1Var = this.D1;
        if (zb1Var != null) {
            if (!z) {
                if (z2) {
                    zb1Var.y = true;
                    hl.r(zb1Var.h);
                    CameraController.getInstance().stopVideoRecording(zb1Var.a.getCameraSessionRecording(), false, false);
                    zb1Var.a(false);
                } else {
                    zb1Var.c();
                }
            }
            this.D1 = null;
        }
        n();
    }
}
