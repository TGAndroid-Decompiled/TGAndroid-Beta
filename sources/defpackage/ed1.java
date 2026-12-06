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
public abstract class ed1 extends vc1 {
    public static final int[] Q1 = {21600, 43200, 86400, 172800};
    public hsb A1;
    public mkc B1;
    public mkc C1;
    public cd1 D1;
    public float E1;
    public float F1;
    public final zm G1;
    public final zm H1;
    public final zm I1;
    public final zm J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public boolean O1;
    public final ad1 P1;
    public final ImageView S0;
    public final ImageView T0;
    public final uc1 U0;
    public sy5 V0;
    public boolean W0;
    public int X0;
    public Drawable Y0;
    public boolean Z0;
    public final dd1 a1;
    public final zn b1;
    public float c1;
    public float d1;
    public long e1;
    public final Paint f1;
    public final Paint g1;
    public final kl0 h1;
    public final kl0 i1;
    public final Drawable j1;
    public float k1;
    public final zm l1;
    private final Path m1;
    private final Path n1;
    public final Paint o1;
    public final Paint p1;
    public final Paint q1;
    public final Paint r1;
    public final zm s1;
    public final RectF t1;
    public final RectF u1;
    public final RectF v1;
    private final Path w1;
    public hsb x1;
    private Path y1;
    public Paint z1;

    public ed1(Activity activity, FrameLayout frameLayout, kua kuaVar, FrameLayout frameLayout2, b83 b83Var, wm0 wm0Var) {
        super(activity, frameLayout, kuaVar, frameLayout2, b83Var, wm0Var);
        this.W0 = true;
        this.X0 = 0;
        ajb ajbVar = (ajb) this;
        this.a1 = new dd1(ajbVar, ajbVar);
        zn znVar = new zn(false, true, true);
        this.b1 = znVar;
        n63 n63Var = n63.f;
        znVar.n(0.16f, 50L, n63Var);
        znVar.w(ul.M(15.0f));
        znVar.x(ul.o());
        znVar.t("0:00.0", true, true);
        znVar.u(-1);
        Paint paint = new Paint(1);
        this.f1 = paint;
        Paint paint2 = new Paint(1);
        this.g1 = paint2;
        kl0 kl0Var = new kl0(11, 360928);
        this.h1 = kl0Var;
        kl0 kl0Var2 = new kl0(12, 360928);
        this.i1 = kl0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        kl0Var.a = ul.M(47.0f);
        kl0Var.b = ul.M(55.0f);
        kl0Var.b();
        kl0Var2.a = ul.M(47.0f);
        kl0Var2.b = ul.M(55.0f);
        kl0Var2.b();
        this.j1 = getContext().getResources().getDrawable(2131231522).mutate();
        this.l1 = new zm(new ad1(ajbVar, (byte) 0), 200L, n63Var, 0);
        this.m1 = new Path();
        this.n1 = new Path();
        this.o1 = new Paint(1);
        this.p1 = new Paint(1);
        this.q1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.r1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        ad1 ad1Var = new ad1(ajbVar, (byte) 0);
        n63 n63Var2 = n63.h;
        this.s1 = new zm(ad1Var, 350L, n63Var2);
        this.t1 = new RectF();
        this.u1 = new RectF();
        this.v1 = new RectF();
        this.w1 = new Path();
        this.G1 = new zm(this, 0L, 350L, n63Var2);
        this.H1 = new zm(new ad1(ajbVar, (byte) 0), 420L, n63Var2, 0);
        this.I1 = new zm(this, 0L, 350L, n63Var2);
        this.J1 = new zm(new ad1(ajbVar, (byte) 0), 350L, n63Var2, 0);
        this.P1 = new ad1(ajbVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        imageView.setImageResource(2131231523);
        imageView.setBackground(svb.f0(1090519039, 1, ul.M(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(fg6.M0(2131754731, null));
        addView(imageView, n0f.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new x91(ajbVar, (byte) 5));
        ImageView imageView2 = new ImageView(activity);
        this.T0 = imageView2;
        uc1 uc1Var = new uc1(5);
        this.U0 = uc1Var;
        imageView2.setImageDrawable(uc1Var);
        imageView2.setBackground(svb.f0(1090519039, 1, ul.M(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(fg6.M0(2131744186, null));
        A(86400, false);
        addView(imageView2, n0f.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new c0(ajbVar, frameLayout, b83Var, (byte) 13));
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
            String M0 = fg6.M0(2131744094, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131744095, null);
            alertDialog$Builder.j(fg6.M0(2131745996, null), new wh0(this, (byte) 27));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, this.a);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public int getCaptionDefaultLimit() {
        return qh7.s1(this.V).n4.t1.f();
    }

    @Override
    public int getCaptionPremiumLimit() {
        return qh7.s1(this.V).n4.u1.f();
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
            float M = rectF.left + ul.M(21.0f);
            float M2 = rectF.bottom - ul.M(20.0f);
            dd1 dd1Var = this.a1;
            dd1Var.setBounds((int) (M - ul.M(12.0f)), (int) (M2 - ul.M(12.0f)), (int) (M + ul.M(12.0f)), (int) (M2 + ul.M(12.0f)));
            dd1Var.draw(canvas3);
            int M3 = (int) ((rectF.bottom - ul.M(20.0f)) + ul.M(9.0f));
            zn znVar = this.b1;
            znVar.setBounds((int) ((rectF.left + ul.M(33.3f)) - (ul.M(10.0f) * d)), (int) ((rectF.bottom - ul.M(20.0f)) - ul.M(9.0f)), (int) (rectF.left + ul.M(133.3f)), M3);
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
            znVar.t(sb.toString(), true, true);
            znVar.C = (int) ((1.0f - d) * 255.0f);
            znVar.draw(canvas3);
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
                    this.x1 = new hsb(fg6.M0(2131744986, null), 15.0f, null);
                }
                if (this.y1 == null) {
                    Path path = new Path();
                    this.y1 = path;
                    path.moveTo(ul.M(3.83f), 0.0f);
                    this.y1.lineTo(0.0f, ul.M(5.0f));
                    this.y1.lineTo(ul.M(3.83f), ul.M(f2));
                    Paint paint2 = new Paint(1);
                    this.z1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.z1.setStrokeCap(Paint.Cap.ROUND);
                    this.z1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.z1.setStrokeWidth(ul.M(1.33f));
                this.x1.p = (int) ((rectF.width() - ul.M(116.0f)) - znVar.c());
                float B = ez6.B(1.0f, this.c1, ul.M(6.0f) * sin, (rectF.centerX() - ((this.x1.j() + ul.M(11.33f)) / 2.0f)) - (ul.T1(this.c1, 1.0f, d2) * (rectF.width() / 6.0f)));
                if (paint != null) {
                    i2 = -1;
                } else {
                    i2 = -2130706433;
                }
                int r1 = svb.r1(f3, i2);
                canvas3.save();
                canvas3.translate(B, rectF.centerY() - ul.M(5.0f));
                this.z1.setColor(r1);
                canvas3.drawPath(this.y1, this.z1);
                canvas3.restore();
                str2 = null;
                f4 = 15.0f;
                this.x1.c(B + ul.M(11.33f), rectF.centerY(), 1.0f, r1, canvas3);
            } else {
                f4 = 15.0f;
                str2 = null;
            }
            if (d2 > 0.0f) {
                hsb hsbVar = this.A1;
                if (hsbVar == null) {
                    hsbVar = new hsb(fg6.M0(2131752544, str2), f4, ul.o());
                    this.A1 = hsbVar;
                }
                hsbVar.p = (int) ((rectF.width() - ul.M(116.0f)) - znVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.A1.j() / 2.0f));
                if (paint != null) {
                    i = -1;
                } else {
                    i = -2130706433;
                }
                canvas2 = canvas;
                this.A1.c(width, rectF.centerY(), 1.0f, svb.r1(d2, i), canvas2);
                this.u1.set(width - ul.M(f), rectF.top, this.A1.j() + width + ul.M(f), rectF.bottom);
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
        zm zmVar = this.H1;
        float d = zmVar.d(z2);
        boolean z3 = this.M1;
        zm zmVar2 = this.J1;
        float d2 = zmVar2.d(z3);
        float e = this.l1.e(false, this.k1);
        float A = xg4.A(1.0f, this.c1, ul.M(30.0f) * e, ul.M(41.0f));
        float f10 = 1.0f - d;
        float f11 = A * f10 * f;
        float T1 = ul.T1(ez6.B(1.0f, d2, getWidth() * 0.35f * this.c1, rectF.right - ul.M(20.0f)), rectF.left + ul.M(20.0f), d);
        float M = rectF.bottom - ul.M(20.0f);
        boolean e2 = wc6.e(360928);
        Paint paint = this.g1;
        if (e2) {
            kl0 kl0Var = this.h1;
            kl0Var.a = ul.M(47.0f);
            Paint paint2 = kl0Var.d;
            f2 = 0.0f;
            kl0Var.b = (ul.M(15.0f) * 0.6f) + ul.M(47.0f);
            f3 = d2;
            kl0 kl0Var2 = this.i1;
            kl0Var2.a = ul.M(50.0f);
            Paint paint3 = kl0Var2.d;
            f4 = f10;
            kl0Var2.b = (ul.M(12.0f) * 0.6f) + ul.M(50.0f);
            kl0Var2.e(e, 1.01f);
            kl0Var.e(e, 1.02f);
            paint3.setColor(svb.r1(0.15f * f, paint.getColor()));
            canvas.save();
            float f12 = f11 / kl0Var2.a;
            canvas.scale(f12, f12, T1, M);
            kl0Var2.a(T1, M, canvas, paint3);
            canvas.restore();
            paint2.setColor(svb.r1(0.3f * f, paint.getColor()));
            canvas.save();
            float f13 = f11 / kl0Var.a;
            canvas.scale(f13, f13, T1, M);
            kl0Var.a(T1, M, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = d2;
            f4 = f10;
        }
        float min = Math.min(f11, ul.M(55.0f));
        float f14 = f * 255.0f;
        paint.setAlpha((int) f14);
        canvas.drawCircle(T1, M, min, paint);
        canvas.save();
        this.m1.rewind();
        Path path = this.m1;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(T1, M, min, direction);
        canvas.clipPath(this.m1);
        Drawable drawable = this.j1;
        float intrinsicWidth = (drawable.getIntrinsicWidth() / 2.0f) * f4;
        if (this.L1) {
            f5 = f;
        } else {
            f5 = 1.0f;
        }
        int i = (int) (T1 - (intrinsicWidth * f5));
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
        int i3 = (int) ((intrinsicWidth2 * f7) + T1);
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
            float O = (ul.O(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = ul.P;
            rectF2.set(T1 - O, M - O, T1 + O, M + O);
            canvas.drawRoundRect(rectF2, ul.M(5.33f), ul.M(5.33f), this.f1);
        }
        canvas.restore();
        float f16 = zmVar.c;
        float f17 = zmVar2.c;
        if (this.c1 < 0.4f) {
            z = true;
        } else {
            z = false;
        }
        float z4 = xg4.z(1.0f, f16, ul.T1(this.s1.d(z), f2, f17), f);
        float M2 = rectF.right - ul.M(20.0f);
        float W1 = (ul.W1(f17, ul.M(50.0f), ul.M(36.0f)) * z4) / 2.0f;
        float f18 = 1.0f - f17;
        float T12 = ul.T1(((rectF.bottom - ul.M(80.0f)) - W1) - ((ul.M(120.0f) * this.d1) * f18), rectF.bottom - ul.M(20.0f), 1.0f - z4);
        float M3 = (ul.M(36.0f) * z4) / 2.0f;
        RectF rectF3 = this.t1;
        rectF3.set(M2 - M3, T12 - W1, M3 + M2, W1 + T12);
        float W12 = ul.W1(f17, ul.M(18.0f), ul.M(14.0f));
        int r1 = svb.r1(z4, 536870912);
        Paint paint4 = this.p1;
        paint4.setShadowLayer(ul.M(1.0f), 0.0f, ul.M(0.66f), r1);
        paint4.setColor(0);
        canvas.drawRoundRect(rectF3, W12, W12, paint4);
        Paint c = this.S.c(z4);
        if (c == null) {
            Paint paint5 = this.o1;
            paint5.setColor(1073741824);
            paint5.setAlpha((int) (64.0f * z4));
            canvas.drawRoundRect(rectF3, W12, W12, paint5);
        } else {
            canvas.drawRoundRect(rectF3, W12, W12, c);
            Paint paint6 = this.e;
            paint6.setAlpha((int) (51.0f * z4));
            canvas.drawRoundRect(rectF3, W12, W12, paint6);
        }
        canvas.save();
        canvas.scale(z4, z4, M2, T12);
        int r12 = svb.r1(z4, -1);
        Paint paint7 = this.q1;
        paint7.setColor(r12);
        int r13 = svb.r1(z4 * f18, -1);
        Paint paint8 = this.r1;
        paint8.setColor(r13);
        float M4 = (ul.M(4.0f) * f18) + T12;
        canvas.rotate(this.d1 * 12.0f * f18, M2, M4);
        float W13 = ul.W1(f17, ul.M(15.33f), ul.M(13.0f)) / 2.0f;
        float W14 = ul.W1(f17, ul.M(12.66f), ul.M(13.0f)) / 2.0f;
        float f19 = M4 - W14;
        RectF rectF4 = this.v1;
        rectF4.set(M2 - W13, f19, W13 + M2, M4 + W14);
        canvas.drawRoundRect(rectF4, ul.M(3.66f), ul.M(3.66f), paint7);
        if (f17 < 1.0f) {
            canvas.save();
            canvas.rotate(this.d1 * 12.0f * f18, M2, f19);
            canvas.translate(0.0f, W14 * f17);
            canvas.scale(f18, f18, M2, f19);
            this.w1.rewind();
            float M5 = ul.M(4.33f);
            float M6 = f19 - ul.M(3.66f);
            float f20 = M2 + M5;
            this.w1.moveTo(f20, ul.M(3.66f) + M6);
            this.w1.lineTo(f20, M6);
            RectF rectF5 = ul.P;
            float f21 = M2 - M5;
            rectF5.set(f21, M6 - M5, f20, M5 + M6);
            this.w1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.w1.lineTo(f21, (ul.T1(ul.T1(0.4f, 0.0f, this.d1), 1.0f, f17) * ul.M(3.66f)) + M6);
            paint8.setStrokeWidth(ul.M(2.0f));
            canvas.drawPath(this.w1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.K1) {
            ImageView imageView = this.S0;
            int visibility = imageView.getVisibility();
            zm zmVar3 = this.M0;
            ImageView imageView2 = this.T0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || zmVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.o0) * 255.0f), 31);
                this.n1.rewind();
                this.n1.addRoundRect(rectF, ul.M(21.0f), ul.M(21.0f), direction);
                canvas.clipPath(this.n1);
                if (imageView.getVisibility() == 4 || zmVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((ul.M(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || zmVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((ul.M(180.0f) * f4) + imageView2.getX(), imageView2.getY());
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
        this.Y0.setBounds(ul.M(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - ul.M(48.0f)), (int) (rectF.left + ul.M(40.0f)), (int) ((rectF.top - timelineHeight) - ul.M(12.0f)));
        this.Y0.draw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dd1 dd1Var = this.a1;
        d99 d99Var = dd1Var.h;
        dd1Var.f = true;
        if (dd1Var.g) {
            d99Var.start();
        }
        d99Var.N(dd1Var.i);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dd1 dd1Var = this.a1;
        dd1Var.f = false;
        d99 d99Var = dd1Var.h;
        d99Var.stop();
        d99Var.N(null);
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
        imageView.setContentDescription(fg6.M0(i2, null));
        this.Z0 = z;
    }

    public void setOnPeriodUpdate(mkc mkcVar) {
        this.B1 = mkcVar;
    }

    public void setOnPremiumHint(mkc mkcVar) {
        this.C1 = mkcVar;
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
        ul.r(this.P1);
        this.L1 = true;
        this.O1 = false;
        this.K0 = false;
        this.L0 = (int) ((getBounds().right - ul.M(20.0f)) - ((getWidth() * 0.35f) * this.c1));
        invalidate();
        cd1 cd1Var = this.D1;
        if (cd1Var != null) {
            if (!z) {
                if (z2) {
                    cd1Var.y = true;
                    ul.r(cd1Var.h);
                    CameraController.getInstance().stopVideoRecording(cd1Var.a.getCameraSessionRecording(), false, false);
                    cd1Var.a(false);
                } else {
                    cd1Var.c();
                }
            }
            this.D1 = null;
        }
        n();
    }
}
