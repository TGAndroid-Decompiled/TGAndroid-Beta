package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.ArrayList;
public abstract class aw7 extends FrameLayout {
    public final RectF H;
    public final Paint I;
    public final RectF J;
    public final RectF K;
    private final Path L;
    public boolean M;
    public final hn N;
    public y2c O;
    private final Path P;
    public boolean Q;
    public final xn0 a;
    public final za b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;
    public int f;
    public final vf7 h;
    public final v61 n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public y2c x;
    private final Path y;

    public aw7(Activity activity, y93 y93Var, tn0 tn0Var) {
        super(activity);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        final nsb nsbVar = (nsb) this;
        this.h = new vf7(nsbVar, (byte) 10);
        this.n = new v61(this);
        this.r = new RectF();
        this.s = new RectF();
        Paint paint = new Paint(1);
        this.w = paint;
        Path path = new Path();
        this.y = path;
        this.H = new RectF();
        this.I = new Paint(1);
        this.J = new RectF();
        this.K = new RectF();
        this.L = new Path();
        this.N = new hn(this, 0L, 320L, i83.h);
        this.P = new Path();
        this.Q = true;
        path.rewind();
        path.moveTo(-cm.M(4.33f), -cm.M(4.33f));
        path.lineTo(cm.M(4.33f), cm.M(4.33f));
        path.moveTo(-cm.M(4.33f), cm.M(4.33f));
        path.lineTo(cm.M(4.33f), -cm.M(4.33f));
        this.a = new xn0(tn0Var, this, 0, !nsbVar.S.v0.c());
        setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(44.0f));
        za zaVar = new za(nsbVar, activity, ztc.w0, (vv7) new rvc() {
            @Override
            public final void a(Object obj, Object obj2) {
                boolean z;
                byte b = r2;
                int i = 0;
                nsb nsbVar2 = nsbVar;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ksc kscVar = (ksc) obj2;
                        kscVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < nsbVar2.d.size(); i3++) {
                            Integer num = (Integer) nsbVar2.d.get(i3);
                            int intValue = num.intValue();
                            int i4 = yv7.b;
                            zqc M = zqc.M(yv7.class);
                            M.d = intValue;
                            M.H = (aqb) nsbVar2.c.get(intValue);
                            M.A = i2;
                            if (nsbVar2.f == intValue) {
                                z = true;
                            } else {
                                z = false;
                            }
                            M.N(z);
                            M.f = nsbVar2.e.contains(num);
                            M.E = new v0(nsbVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (nsbVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        kscVar.L();
                        return;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        nsbVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            nsbVar2.d.add(Integer.valueOf(((zqc) obj3).d));
                        }
                        cm.e0(nsbVar2.b, new hi7(nsbVar2, (byte) 2));
                        return;
                }
            }
        }, new vw6(nsbVar, (byte) 16), y93Var);
        this.b = zaVar;
        zaVar.k3.r = false;
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        zaVar.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        addView(zaVar, zdf.e(-2, 120, 85));
        zaVar.G1(true);
        zaVar.L1(new rvc() {
            @Override
            public final void a(Object obj, Object obj2) {
                boolean z;
                byte b = r2;
                int i = 0;
                nsb nsbVar2 = nsbVar;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ksc kscVar = (ksc) obj2;
                        kscVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < nsbVar2.d.size(); i3++) {
                            Integer num = (Integer) nsbVar2.d.get(i3);
                            int intValue = num.intValue();
                            int i4 = yv7.b;
                            zqc M = zqc.M(yv7.class);
                            M.d = intValue;
                            M.H = (aqb) nsbVar2.c.get(intValue);
                            M.A = i2;
                            if (nsbVar2.f == intValue) {
                                z = true;
                            } else {
                                z = false;
                            }
                            M.N(z);
                            M.f = nsbVar2.e.contains(num);
                            M.E = new v0(nsbVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (nsbVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        kscVar.L();
                        return;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        nsbVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            nsbVar2.d.add(Integer.valueOf(((zqc) obj3).d));
                        }
                        cm.e0(nsbVar2.b, new hi7(nsbVar2, (byte) 2));
                        return;
                }
            }
        }, true);
        d(false, false);
        setWillNotDraw(false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-1);
    }

    public abstract void a(xn0 xn0Var, Canvas canvas, RectF rectF, float f);

    public final void b(Canvas canvas, RectF rectF, float f, float f2) {
        int i = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
        if (i < 0) {
            canvas.saveLayerAlpha(rectF, (int) (255.0f * f2), 31);
        }
        boolean c = ((nsb) this).S.v0.c();
        Paint paint = this.I;
        xn0 xn0Var = this.a;
        if (c) {
            a(xn0Var, canvas, rectF, f);
            paint.setAlpha(38);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            Paint[] d = xn0Var.d();
            if (d[1] == null) {
                paint.setAlpha(128);
                canvas.drawRoundRect(rectF, f, f, paint);
            } else {
                Paint paint2 = d[0];
                if (paint2 != null) {
                    canvas.drawRoundRect(rectF, f, f, paint2);
                }
                Paint paint3 = d[1];
                if (paint3 != null) {
                    canvas.drawRoundRect(rectF, f, f, paint3);
                }
                paint.setAlpha((int) (f2 * 51.0f));
                canvas.drawRoundRect(rectF, f, f, paint);
            }
        }
        if (i < 0) {
            canvas.restore();
        }
    }

    public final int c(int i) {
        if (!this.d.contains(Integer.valueOf(i))) {
            return -1;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < Math.min(i, this.c.size()); i3++) {
            if (this.d.contains(Integer.valueOf(i3))) {
                i2++;
            }
        }
        return i2;
    }

    public final void d(boolean z, boolean z2) {
        int i;
        float f;
        float f2;
        if (this.Q != z) {
            this.Q = z;
            za zaVar = this.b;
            zaVar.animate().cancel();
            float f3 = 0.0f;
            float f4 = 0.65f;
            if (z2) {
                zaVar.setVisibility(0);
                ViewPropertyAnimator animate = zaVar.animate();
                if (z) {
                    f3 = 1.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.65f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                if (z) {
                    f4 = 1.0f;
                }
                wz8.u(scaleX.scaleY(f4).setListener(new ro4((byte) 15, this, z)).setUpdateListener(new yk6(this, (byte) 7)), i83.h, 360L);
            } else {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                zaVar.setVisibility(i);
                if (z) {
                    f3 = 1.0f;
                }
                zaVar.setAlpha(f3);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.65f;
                }
                zaVar.setScaleX(f);
                if (z) {
                    f4 = 1.0f;
                }
                zaVar.setScaleY(f4);
                invalidate();
            }
            if (z && this.M) {
                this.M = false;
                invalidate();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float a = this.n.a(0.1f);
        canvas.save();
        RectF rectF = this.r;
        rectF.set(getWidth() - cm.M(42.0f), getHeight() - cm.M(34.0f), getWidth() - cm.M(12.0f), getHeight() - cm.M(4.0f));
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.inset(-cm.M(8.0f), -cm.M(8.0f));
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        b(canvas, rectF, rectF.width() / 2.0f, 1.0f);
        Paint paint = this.w;
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setAlpha(255);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), (rectF.width() / 2.0f) - cm.M(0.9f), paint);
        y2c y2cVar = this.x;
        za zaVar = this.b;
        if (y2cVar != null) {
            y2cVar.c(rectF.centerX() - (this.x.c / 2.0f), rectF.centerY() - cm.M(0.6f), 1.0f - zaVar.getAlpha(), -1, canvas);
        }
        if (zaVar.getAlpha() > 0.0f) {
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            paint.setAlpha((int) (zaVar.getAlpha() * 255.0f));
            canvas.drawPath(this.y, paint);
            canvas.restore();
        }
        canvas.restore();
        if (this.O != null) {
            float d = this.N.d(this.M);
            if (d > 0.0f) {
                float U1 = cm.U1(0.6f, 1.0f, d);
                float j = this.O.j() + cm.M(11.0f) + cm.M(11.0f);
                float M = cm.M(32.0f);
                float f = rectF.right;
                float M2 = rectF.top - cm.M(9.66f);
                RectF rectF3 = this.J;
                rectF3.set(rectF.right - j, (rectF.top - cm.M(9.66f)) - M, f, M2);
                rectF3.set(rectF3.right - (rectF3.width() * U1), rectF3.bottom - (rectF3.height() * U1), rectF3.right, rectF3.bottom);
                rectF3.offset(0.0f, (1.0f - d) * cm.M(4.0f));
                this.L.rewind();
                float M3 = cm.M(8.0f);
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                RectF rectF4 = this.K;
                rectF4.set(f2, f3, f2 + M3, f3 + M3);
                this.L.arcTo(rectF4, 180.0f, 90.0f, false);
                float f4 = rectF3.right;
                float f5 = rectF3.top;
                rectF4.set(f4 - M3, f5, f4, f5 + M3);
                this.L.arcTo(rectF4, 270.0f, 90.0f, false);
                float f6 = rectF3.right;
                float f7 = rectF3.bottom;
                rectF4.set(f6 - M3, f7 - M3, f6, f7);
                this.L.arcTo(rectF4, 0.0f, 90.0f, false);
                this.L.lineTo(rectF3.right - cm.M(8.0f), rectF3.bottom);
                this.L.lineTo(rectF3.right - cm.M(14.5f), rectF3.bottom + cm.M(5.66f));
                this.L.lineTo(rectF3.right - cm.M(21.0f), rectF3.bottom);
                float f8 = rectF3.left;
                float f9 = rectF3.bottom;
                rectF4.set(f8, f9 - M3, f8 + M3, f9);
                this.L.arcTo(rectF4, 90.0f, 90.0f, false);
                this.L.close();
                rectF3.bottom += cm.M(5.66f);
                canvas.save();
                canvas.clipPath(this.L);
                b(canvas, rectF3, M3, d);
                canvas.restore();
                canvas.save();
                canvas.scale(U1, U1, rectF3.right, rectF3.bottom);
                this.O.c((rectF.right - j) + cm.M(11.0f), (rectF.top - cm.M(9.66f)) - (M / 2.0f), d, -1, canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        za zaVar = this.b;
        if (view == zaVar) {
            float x = zaVar.getX();
            float y = zaVar.getY();
            float x2 = zaVar.getX() + zaVar.getWidth();
            float y2 = zaVar.getY() + zaVar.getHeight();
            RectF rectF = this.H;
            rectF.set(x, y, x2, y2);
            cm.h3(rectF, zaVar.getScaleX(), zaVar.getPivotX() + zaVar.getX(), zaVar.getPivotY() + zaVar.getY());
            b(canvas, rectF, cm.M(10.0f), zaVar.getAlpha());
            this.P.rewind();
            this.P.addRoundRect(rectF, cm.M(10.0f), cm.M(10.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.P);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        za zaVar = this.b;
        zaVar.setPivotX(zaVar.getWidth() - cm.M(15.0f));
        zaVar.setPivotY(zaVar.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(176.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.r.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        v61 v61Var = this.n;
        if (action == 0) {
            v61Var.c(contains);
            if (this.Q && !contains) {
                if (!this.H.contains(motionEvent.getX(), motionEvent.getY())) {
                    d(false, true);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                v61Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (v61Var.i) {
                d(!this.Q, true);
            }
            v61Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            v61Var.c(false);
        }
        if (!v61Var.i && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setSelected(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        cm.e0(this.b, new is0(this, i, (byte) 2));
    }
}
