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
public abstract class dq7 extends FrameLayout {
    public final RectF H;
    public final Paint I;
    public final RectF J;
    public final RectF K;
    private final Path L;
    public boolean M;
    public final sn N;
    public qfe O;
    private final Path P;
    public boolean Q;
    public final xn0 a;
    public final xa b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;
    public int f;
    public final av6 h;
    public final l61 n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public qfe x;
    private final Path y;

    public dq7(Activity activity, x73 x73Var, tn0 tn0Var) {
        super(activity);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        final tib tibVar = (tib) this;
        this.h = new av6(tibVar, (byte) 18);
        this.n = new l61(this);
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
        this.N = new sn(this, 0L, 320L, h63.h);
        this.P = new Path();
        this.Q = true;
        path.rewind();
        path.moveTo(-nm.M(4.33f), -nm.M(4.33f));
        path.lineTo(nm.M(4.33f), nm.M(4.33f));
        path.moveTo(-nm.M(4.33f), nm.M(4.33f));
        path.lineTo(nm.M(4.33f), -nm.M(4.33f));
        this.a = new xn0(tn0Var, this, 0, !tibVar.S.v0.c());
        setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(44.0f));
        xa xaVar = new xa(tibVar, activity, b6f.w0, (yp7) new w7f() {
            @Override
            public final void a(Object obj, Object obj2) {
                boolean z;
                byte b = r2;
                int i = 0;
                tib tibVar2 = tibVar;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        o4f o4fVar = (o4f) obj2;
                        o4fVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < tibVar2.d.size(); i3++) {
                            Integer num = (Integer) tibVar2.d.get(i3);
                            int intValue = num.intValue();
                            int i4 = bq7.b;
                            d3f M = d3f.M(bq7.class);
                            M.d = intValue;
                            M.H = (kgb) tibVar2.c.get(intValue);
                            M.A = i2;
                            if (tibVar2.f == intValue) {
                                z = true;
                            } else {
                                z = false;
                            }
                            M.N(z);
                            M.f = tibVar2.e.contains(num);
                            M.E = new v0(tibVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (tibVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        o4fVar.L();
                        return;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        tibVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            tibVar2.d.add(Integer.valueOf(((d3f) obj3).d));
                        }
                        nm.e0(tibVar2.b, new gb7(tibVar2, (byte) 3));
                        return;
                }
            }
        }, new vl6(tibVar, (byte) 19), x73Var);
        this.b = xaVar;
        xaVar.j3.r = false;
        xaVar.setClipToPadding(false);
        xaVar.setClipChildren(false);
        xaVar.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        addView(xaVar, nqh.e(-2, 120, 85));
        xaVar.I1(true);
        xaVar.N1(new w7f() {
            @Override
            public final void a(Object obj, Object obj2) {
                boolean z;
                byte b = r2;
                int i = 0;
                tib tibVar2 = tibVar;
                switch (b) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        o4f o4fVar = (o4f) obj2;
                        o4fVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < tibVar2.d.size(); i3++) {
                            Integer num = (Integer) tibVar2.d.get(i3);
                            int intValue = num.intValue();
                            int i4 = bq7.b;
                            d3f M = d3f.M(bq7.class);
                            M.d = intValue;
                            M.H = (kgb) tibVar2.c.get(intValue);
                            M.A = i2;
                            if (tibVar2.f == intValue) {
                                z = true;
                            } else {
                                z = false;
                            }
                            M.N(z);
                            M.f = tibVar2.e.contains(num);
                            M.E = new v0(tibVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (tibVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        o4fVar.L();
                        return;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        tibVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            tibVar2.d.add(Integer.valueOf(((d3f) obj3).d));
                        }
                        nm.e0(tibVar2.b, new gb7(tibVar2, (byte) 3));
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
        boolean c = ((tib) this).S.v0.c();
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
            xa xaVar = this.b;
            xaVar.animate().cancel();
            float f3 = 0.0f;
            float f4 = 0.65f;
            if (z2) {
                xaVar.setVisibility(0);
                ViewPropertyAnimator animate = xaVar.animate();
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
                vs8.u(scaleX.scaleY(f4).setListener(new vl4(this, z, (byte) 15)).setUpdateListener(new ja6(this, (byte) 9)), h63.h, 360L);
            } else {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                xaVar.setVisibility(i);
                if (z) {
                    f3 = 1.0f;
                }
                xaVar.setAlpha(f3);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.65f;
                }
                xaVar.setScaleX(f);
                if (z) {
                    f4 = 1.0f;
                }
                xaVar.setScaleY(f4);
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
        rectF.set(getWidth() - nm.M(42.0f), getHeight() - nm.M(34.0f), getWidth() - nm.M(12.0f), getHeight() - nm.M(4.0f));
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.inset(-nm.M(8.0f), -nm.M(8.0f));
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        b(canvas, rectF, rectF.width() / 2.0f, 1.0f);
        Paint paint = this.w;
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setAlpha(255);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), (rectF.width() / 2.0f) - nm.M(0.9f), paint);
        qfe qfeVar = this.x;
        xa xaVar = this.b;
        if (qfeVar != null) {
            qfeVar.c(rectF.centerX() - (this.x.c / 2.0f), rectF.centerY() - nm.M(0.6f), 1.0f - xaVar.getAlpha(), -1, canvas);
        }
        if (xaVar.getAlpha() > 0.0f) {
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            paint.setAlpha((int) (xaVar.getAlpha() * 255.0f));
            canvas.drawPath(this.y, paint);
            canvas.restore();
        }
        canvas.restore();
        if (this.O != null) {
            float e = this.N.e(this.M);
            if (e > 0.0f) {
                float V1 = nm.V1(0.6f, 1.0f, e);
                float j = this.O.j() + nm.M(11.0f) + nm.M(11.0f);
                float M = nm.M(32.0f);
                float f = rectF.right;
                float M2 = rectF.top - nm.M(9.66f);
                RectF rectF3 = this.J;
                rectF3.set(rectF.right - j, (rectF.top - nm.M(9.66f)) - M, f, M2);
                rectF3.set(rectF3.right - (rectF3.width() * V1), rectF3.bottom - (rectF3.height() * V1), rectF3.right, rectF3.bottom);
                rectF3.offset(0.0f, (1.0f - e) * nm.M(4.0f));
                this.L.rewind();
                float M3 = nm.M(8.0f);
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
                this.L.lineTo(rectF3.right - nm.M(8.0f), rectF3.bottom);
                this.L.lineTo(rectF3.right - nm.M(14.5f), rectF3.bottom + nm.M(5.66f));
                this.L.lineTo(rectF3.right - nm.M(21.0f), rectF3.bottom);
                float f8 = rectF3.left;
                float f9 = rectF3.bottom;
                rectF4.set(f8, f9 - M3, f8 + M3, f9);
                this.L.arcTo(rectF4, 90.0f, 90.0f, false);
                this.L.close();
                rectF3.bottom += nm.M(5.66f);
                canvas.save();
                canvas.clipPath(this.L);
                b(canvas, rectF3, M3, e);
                canvas.restore();
                canvas.save();
                canvas.scale(V1, V1, rectF3.right, rectF3.bottom);
                this.O.c((rectF.right - j) + nm.M(11.0f), (rectF.top - nm.M(9.66f)) - (M / 2.0f), e, -1, canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xa xaVar = this.b;
        if (view == xaVar) {
            float x = xaVar.getX();
            float y = xaVar.getY();
            float x2 = xaVar.getX() + xaVar.getWidth();
            float y2 = xaVar.getY() + xaVar.getHeight();
            RectF rectF = this.H;
            rectF.set(x, y, x2, y2);
            nm.j3(rectF, xaVar.getScaleX(), xaVar.getPivotX() + xaVar.getX(), xaVar.getPivotY() + xaVar.getY());
            b(canvas, rectF, nm.M(10.0f), xaVar.getAlpha());
            this.P.rewind();
            this.P.addRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), Path.Direction.CW);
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
        xa xaVar = this.b;
        xaVar.setPivotX(xaVar.getWidth() - nm.M(15.0f));
        xaVar.setPivotY(xaVar.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(176.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.r.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        l61 l61Var = this.n;
        if (action == 0) {
            l61Var.c(contains);
            if (this.Q && !contains) {
                if (!this.H.contains(motionEvent.getX(), motionEvent.getY())) {
                    d(false, true);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                l61Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (l61Var.i) {
                d(!this.Q, true);
            }
            l61Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            l61Var.c(false);
        }
        if (!l61Var.i && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setSelected(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        nm.e0(this.b, new fs0(this, i, (byte) 2));
    }
}
