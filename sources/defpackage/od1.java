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
public abstract class od1 extends ed1 {
    public static final int[] T1 = {21600, 43200, 86400, 172800};
    public qfe A1;
    private Path B1;
    public Paint C1;
    public qfe D1;
    public d8f E1;
    public d8f F1;
    public md1 G1;
    public float H1;
    public float I1;
    public final sn J1;
    public final sn K1;
    public final sn L1;
    public final sn M1;
    public boolean N1;
    public boolean O1;
    public boolean P1;
    public boolean Q1;
    public boolean R1;
    public final jd1 S1;
    public final ImageView V0;
    public final ImageView W0;
    public final dd1 X0;
    public g16 Y0;
    public boolean Z0;
    public int a1;
    public Drawable b1;
    public boolean c1;
    public final nd1 d1;
    public final uo e1;
    public float f1;
    public float g1;
    public long h1;
    public final Paint i1;
    public final Paint j1;
    public final hm0 k1;
    public final hm0 l1;
    public final Drawable m1;
    public float n1;
    public final sn o1;
    private final Path p1;
    private final Path q1;
    public final Paint r1;
    public final Paint s1;
    public final Paint t1;
    public final Paint u1;
    public final sn v1;
    public final RectF w1;
    public final RectF x1;
    public final RectF y1;
    private final Path z1;

    public od1(Activity activity, FrameLayout frameLayout, zua zuaVar, FrameLayout frameLayout2, x73 x73Var, tn0 tn0Var) {
        super(activity, frameLayout, zuaVar, frameLayout2, x73Var, tn0Var);
        this.Z0 = true;
        this.a1 = 0;
        njb njbVar = (njb) this;
        this.d1 = new nd1(njbVar, njbVar);
        uo uoVar = new uo(false, true, true);
        this.e1 = uoVar;
        h63 h63Var = h63.f;
        uoVar.n(0.16f, 50L, h63Var);
        uoVar.w(nm.M(15.0f));
        uoVar.x(nm.o());
        uoVar.t("0:00.0", true, true);
        uoVar.u(-1);
        Paint paint = new Paint(1);
        this.i1 = paint;
        Paint paint2 = new Paint(1);
        this.j1 = paint2;
        hm0 hm0Var = new hm0(11, 360928);
        this.k1 = hm0Var;
        hm0 hm0Var2 = new hm0(12, 360928);
        this.l1 = hm0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        hm0Var.a = nm.M(47.0f);
        hm0Var.b = nm.M(55.0f);
        hm0Var.b();
        hm0Var2.a = nm.M(47.0f);
        hm0Var2.b = nm.M(55.0f);
        hm0Var2.b();
        this.m1 = getContext().getResources().getDrawable(2131231525).mutate();
        this.o1 = new sn(new jd1(njbVar, (byte) 0), 200L, h63Var, 0);
        this.p1 = new Path();
        this.q1 = new Path();
        this.r1 = new Paint(1);
        this.s1 = new Paint(1);
        this.t1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.u1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        jd1 jd1Var = new jd1(njbVar, (byte) 0);
        h63 h63Var2 = h63.h;
        this.v1 = new sn(jd1Var, 350L, h63Var2);
        this.w1 = new RectF();
        this.x1 = new RectF();
        this.y1 = new RectF();
        this.z1 = new Path();
        this.J1 = new sn(this, 0L, 350L, h63Var2);
        this.K1 = new sn(new jd1(njbVar, (byte) 0), 420L, h63Var2, 0);
        this.L1 = new sn(this, 0L, 350L, h63Var2);
        this.M1 = new sn(new jd1(njbVar, (byte) 0), 350L, h63Var2, 0);
        this.S1 = new jd1(njbVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.V0 = imageView;
        imageView.setImageResource(2131231526);
        imageView.setBackground(aje.d0(1090519039, 1, nm.M(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(ki6.M0(2131754731, null));
        addView(imageView, nqh.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new o81(njbVar, (byte) 7));
        ImageView imageView2 = new ImageView(activity);
        this.W0 = imageView2;
        dd1 dd1Var = new dd1(5);
        this.X0 = dd1Var;
        imageView2.setImageDrawable(dd1Var);
        imageView2.setBackground(aje.d0(1090519039, 1, nm.M(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(ki6.M0(2131744040, null));
        A(86400, false);
        addView(imageView2, nqh.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new b0(njbVar, frameLayout, x73Var, (byte) 13));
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
            String M0 = ki6.M0(2131743948, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131743949, null);
            alertDialog$Builder.j(ki6.M0(2131745885, null), new ld1(this, (byte) 0));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, this.a);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public int getCaptionDefaultLimit() {
        return gj7.w1(this.b0).r4.y1.f();
    }

    @Override
    public int getCaptionPremiumLimit() {
        return gj7.w1(this.b0).r4.z1.f();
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
            float e = this.J1.e(this.N1);
            float e2 = this.L1.e(this.P1);
            if (this.h1 <= 0) {
                this.h1 = System.currentTimeMillis();
            }
            float sin = (((float) Math.sin((((float) (System.currentTimeMillis() - this.h1)) / 900.0f) * 3.141592653589793d)) + 1.0f) / 2.0f;
            float M = rectF.left + nm.M(21.0f);
            float M2 = rectF.bottom - nm.M(20.0f);
            nd1 nd1Var = this.d1;
            nd1Var.setBounds((int) (M - nm.M(12.0f)), (int) (M2 - nm.M(12.0f)), (int) (M + nm.M(12.0f)), (int) (M2 + nm.M(12.0f)));
            nd1Var.draw(canvas3);
            int M3 = (int) ((rectF.bottom - nm.M(20.0f)) + nm.M(9.0f));
            uo uoVar = this.e1;
            uoVar.setBounds((int) ((rectF.left + nm.M(33.3f)) - (nm.M(10.0f) * e)), (int) ((rectF.bottom - nm.M(20.0f)) - nm.M(9.0f)), (int) (rectF.left + nm.M(133.3f)), M3);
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
            uoVar.t(sb.toString(), true, true);
            uoVar.C = (int) ((1.0f - e) * 255.0f);
            uoVar.draw(canvas3);
            float f5 = 1.0f - e2;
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
                    this.A1 = new qfe(ki6.M0(2131744840, null), 15.0f, null);
                }
                if (this.B1 == null) {
                    Path path = new Path();
                    this.B1 = path;
                    path.moveTo(nm.M(3.83f), 0.0f);
                    this.B1.lineTo(0.0f, nm.M(5.0f));
                    this.B1.lineTo(nm.M(3.83f), nm.M(f2));
                    Paint paint2 = new Paint(1);
                    this.C1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.C1.setStrokeCap(Paint.Cap.ROUND);
                    this.C1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.C1.setStrokeWidth(nm.M(1.33f));
                this.A1.p = (int) ((rectF.width() - nm.M(116.0f)) - uoVar.c());
                float d = g59.d(1.0f, this.f1, nm.M(6.0f) * sin, (rectF.centerX() - ((this.A1.j() + nm.M(11.33f)) / 2.0f)) - (nm.V1(this.f1, 1.0f, e2) * (rectF.width() / 6.0f)));
                if (paint != null) {
                    i2 = -1;
                } else {
                    i2 = -2130706433;
                }
                int q1 = aje.q1(f3, i2);
                canvas3.save();
                canvas3.translate(d, rectF.centerY() - nm.M(5.0f));
                this.C1.setColor(q1);
                canvas3.drawPath(this.B1, this.C1);
                canvas3.restore();
                str2 = null;
                f4 = 15.0f;
                this.A1.c(d + nm.M(11.33f), rectF.centerY(), 1.0f, q1, canvas3);
            } else {
                f4 = 15.0f;
                str2 = null;
            }
            if (e2 > 0.0f) {
                qfe qfeVar = this.D1;
                if (qfeVar == null) {
                    qfeVar = new qfe(ki6.M0(2131752513, str2), f4, nm.o());
                    this.D1 = qfeVar;
                }
                qfeVar.p = (int) ((rectF.width() - nm.M(116.0f)) - uoVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.D1.j() / 2.0f));
                if (paint != null) {
                    i = -1;
                } else {
                    i = -2130706433;
                }
                canvas2 = canvas;
                this.D1.c(width, rectF.centerY(), 1.0f, aje.q1(e2, i), canvas2);
                this.x1.set(width - nm.M(f), rectF.top, this.D1.j() + width + nm.M(f), rectF.bottom);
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
        sn snVar = this.K1;
        float e = snVar.e(z2);
        boolean z3 = this.P1;
        sn snVar2 = this.M1;
        float e2 = snVar2.e(z3);
        float f10 = this.o1.f(false, this.n1);
        float z4 = rh4.z(1.0f, this.f1, nm.M(30.0f) * f10, nm.M(41.0f));
        float f11 = 1.0f - e;
        float f12 = z4 * f11 * f;
        float V1 = nm.V1(g59.d(1.0f, e2, getWidth() * 0.35f * this.f1, rectF.right - nm.M(20.0f)), rectF.left + nm.M(20.0f), e);
        float M = rectF.bottom - nm.M(20.0f);
        boolean e3 = crh.e(360928);
        Paint paint = this.j1;
        if (e3) {
            hm0 hm0Var = this.k1;
            hm0Var.a = nm.M(47.0f);
            Paint paint2 = hm0Var.d;
            f2 = 0.0f;
            hm0Var.b = (nm.M(15.0f) * 0.6f) + nm.M(47.0f);
            f3 = e2;
            hm0 hm0Var2 = this.l1;
            hm0Var2.a = nm.M(50.0f);
            Paint paint3 = hm0Var2.d;
            f4 = f11;
            hm0Var2.b = (nm.M(12.0f) * 0.6f) + nm.M(50.0f);
            hm0Var2.e(f10, 1.01f);
            hm0Var.e(f10, 1.02f);
            paint3.setColor(aje.q1(0.15f * f, paint.getColor()));
            canvas.save();
            float f13 = f12 / hm0Var2.a;
            canvas.scale(f13, f13, V1, M);
            hm0Var2.a(V1, M, canvas, paint3);
            canvas.restore();
            paint2.setColor(aje.q1(0.3f * f, paint.getColor()));
            canvas.save();
            float f14 = f12 / hm0Var.a;
            canvas.scale(f14, f14, V1, M);
            hm0Var.a(V1, M, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = e2;
            f4 = f11;
        }
        float min = Math.min(f12, nm.M(55.0f));
        float f15 = f * 255.0f;
        paint.setAlpha((int) f15);
        canvas.drawCircle(V1, M, min, paint);
        canvas.save();
        this.p1.rewind();
        Path path = this.p1;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(V1, M, min, direction);
        canvas.clipPath(this.p1);
        Drawable drawable = this.m1;
        float intrinsicWidth = (drawable.getIntrinsicWidth() / 2.0f) * f4;
        if (this.O1) {
            f5 = f;
        } else {
            f5 = 1.0f;
        }
        int i = (int) (V1 - (intrinsicWidth * f5));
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
        int i3 = (int) ((intrinsicWidth2 * f7) + V1);
        float intrinsicHeight2 = (drawable.getIntrinsicHeight() / 2.0f) * f4;
        if (this.O1) {
            f8 = f;
        } else {
            f8 = 1.0f;
        }
        drawable.setBounds(i, i2, i3, (int) ((intrinsicHeight2 * f8) + M));
        float f16 = f4 * 255.0f;
        if (this.O1) {
            f9 = f;
        } else {
            f9 = 1.0f;
        }
        drawable.setAlpha((int) (f16 * f9));
        drawable.draw(canvas);
        if (f3 > f2) {
            float O = (nm.O(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = nm.P;
            rectF2.set(V1 - O, M - O, V1 + O, M + O);
            canvas.drawRoundRect(rectF2, nm.M(5.33f), nm.M(5.33f), this.i1);
        }
        canvas.restore();
        float f17 = snVar.c;
        float f18 = snVar2.c;
        if (this.f1 < 0.4f) {
            z = true;
        } else {
            z = false;
        }
        float h = rh4.h(1.0f, f17, nm.V1(this.v1.e(z), f2, f18), f);
        float M2 = rectF.right - nm.M(20.0f);
        float Y1 = (nm.Y1(f18, nm.M(50.0f), nm.M(36.0f)) * h) / 2.0f;
        float f19 = 1.0f - f18;
        float V12 = nm.V1(((rectF.bottom - nm.M(80.0f)) - Y1) - ((nm.M(120.0f) * this.g1) * f19), rectF.bottom - nm.M(20.0f), 1.0f - h);
        float M3 = (nm.M(36.0f) * h) / 2.0f;
        RectF rectF3 = this.w1;
        rectF3.set(M2 - M3, V12 - Y1, M3 + M2, Y1 + V12);
        float Y12 = nm.Y1(f18, nm.M(18.0f), nm.M(14.0f));
        int q1 = aje.q1(h, 536870912);
        Paint paint4 = this.s1;
        paint4.setShadowLayer(nm.M(1.0f), 0.0f, nm.M(0.66f), q1);
        paint4.setColor(0);
        canvas.drawRoundRect(rectF3, Y12, Y12, paint4);
        Paint c = this.V.c(h);
        if (c == null) {
            Paint paint5 = this.r1;
            paint5.setColor(1073741824);
            paint5.setAlpha((int) (64.0f * h));
            canvas.drawRoundRect(rectF3, Y12, Y12, paint5);
        } else {
            canvas.drawRoundRect(rectF3, Y12, Y12, c);
            Paint paint6 = this.e;
            paint6.setAlpha((int) (51.0f * h));
            canvas.drawRoundRect(rectF3, Y12, Y12, paint6);
        }
        canvas.save();
        canvas.scale(h, h, M2, V12);
        int q12 = aje.q1(h, -1);
        Paint paint7 = this.t1;
        paint7.setColor(q12);
        int q13 = aje.q1(h * f19, -1);
        Paint paint8 = this.u1;
        paint8.setColor(q13);
        float M4 = (nm.M(4.0f) * f19) + V12;
        canvas.rotate(this.g1 * 12.0f * f19, M2, M4);
        float Y13 = nm.Y1(f18, nm.M(15.33f), nm.M(13.0f)) / 2.0f;
        float Y14 = nm.Y1(f18, nm.M(12.66f), nm.M(13.0f)) / 2.0f;
        float f20 = M4 - Y14;
        RectF rectF4 = this.y1;
        rectF4.set(M2 - Y13, f20, Y13 + M2, M4 + Y14);
        canvas.drawRoundRect(rectF4, nm.M(3.66f), nm.M(3.66f), paint7);
        if (f18 < 1.0f) {
            canvas.save();
            canvas.rotate(this.g1 * 12.0f * f19, M2, f20);
            canvas.translate(0.0f, Y14 * f18);
            canvas.scale(f19, f19, M2, f20);
            this.z1.rewind();
            float M5 = nm.M(4.33f);
            float M6 = f20 - nm.M(3.66f);
            float f21 = M2 + M5;
            this.z1.moveTo(f21, nm.M(3.66f) + M6);
            this.z1.lineTo(f21, M6);
            RectF rectF5 = nm.P;
            float f22 = M2 - M5;
            rectF5.set(f22, M6 - M5, f21, M5 + M6);
            this.z1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.z1.lineTo(f22, (nm.V1(nm.V1(0.4f, 0.0f, this.g1), 1.0f, f18) * nm.M(3.66f)) + M6);
            paint8.setStrokeWidth(nm.M(2.0f));
            canvas.drawPath(this.z1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.N1) {
            ImageView imageView = this.V0;
            int visibility = imageView.getVisibility();
            sn snVar3 = this.P0;
            ImageView imageView2 = this.W0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || snVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.r0) * 255.0f), 31);
                this.q1.rewind();
                this.q1.addRoundRect(rectF, nm.M(21.0f), nm.M(21.0f), direction);
                canvas.clipPath(this.q1);
                if (imageView.getVisibility() == 4 || snVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((nm.M(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || snVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((nm.M(180.0f) * f4) + imageView2.getX(), imageView2.getY());
                    imageView2.draw(canvas);
                    canvas.restore();
                }
                canvas.restore();
            }
        }
        Drawable drawable2 = this.b1;
        if (drawable2 == null) {
            drawable2 = getContext().getDrawable(2131230882);
            this.b1 = drawable2;
        }
        drawable2.setAlpha((int) (f15 * f4));
        float timelineHeight = getTimelineHeight();
        this.b1.setBounds(nm.M(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - nm.M(48.0f)), (int) (rectF.left + nm.M(40.0f)), (int) ((rectF.top - timelineHeight) - nm.M(12.0f)));
        this.b1.draw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nd1 nd1Var = this.d1;
        pa9 pa9Var = nd1Var.h;
        nd1Var.f = true;
        if (nd1Var.g) {
            pa9Var.start();
        }
        pa9Var.N(nd1Var.i);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nd1 nd1Var = this.d1;
        nd1Var.f = false;
        pa9 pa9Var = nd1Var.h;
        pa9Var.stop();
        pa9Var.N(null);
    }

    public void setAmplitude(double d) {
        this.n1 = (float) (Math.min(1800.0d, d) / 1800.0d);
        invalidate();
    }

    public void setHasRoundVideo(boolean z) {
        int i;
        int i2;
        if (z) {
            i = 2131231527;
        } else {
            i = 2131231526;
        }
        ImageView imageView = this.V0;
        imageView.setImageResource(i);
        if (z) {
            i2 = 2131754783;
        } else {
            i2 = 2131754731;
        }
        imageView.setContentDescription(ki6.M0(i2, null));
        this.c1 = z;
    }

    public void setOnPeriodUpdate(d8f d8fVar) {
        this.E1 = d8fVar;
    }

    public void setOnPremiumHint(d8f d8fVar) {
        this.F1 = d8fVar;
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
        nm.r(this.S1);
        this.O1 = true;
        this.R1 = false;
        this.N0 = false;
        this.O0 = (int) ((getBounds().right - nm.M(20.0f)) - ((getWidth() * 0.35f) * this.f1));
        invalidate();
        md1 md1Var = this.G1;
        if (md1Var != null) {
            if (!z) {
                if (z2) {
                    md1Var.y = true;
                    nm.r(md1Var.h);
                    CameraController.getInstance().stopVideoRecording(md1Var.a.getCameraSessionRecording(), false, false);
                    md1Var.a(false);
                } else {
                    md1Var.c();
                }
            }
            this.G1 = null;
        }
        n();
    }
}
