package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public abstract class tbb extends FrameLayout implements View.OnClickListener {
    public final un H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public rbb a;
    public rbb b;
    public wj5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final eb8 h;
    public final j63 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final un y;

    public tbb(Context context, eb8 eb8Var, j63 j63Var) {
        super(context);
        this.a = null;
        this.b = null;
        this.c = null;
        this.e = new Matrix();
        this.f = new float[2];
        this.s = new Rect();
        this.w = new RectF();
        Paint paint = new Paint(1);
        this.x = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        this.I = new Path();
        this.K = false;
        this.h = eb8Var;
        this.n = j63Var;
        this.y = new un(eb8Var, 0L, 120L, new LinearInterpolator());
        this.H = new un(eb8Var, 0L, 360L, t43.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(bbb bbbVar) {
        if (bbbVar != null && bbbVar.T0 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < bbbVar.T0.size(); i++) {
                if (((zlf) bbbVar.T0.get(i)).N instanceof bac) {
                    arrayList.add(((zlf) bbbVar.T0.get(i)).N);
                }
            }
            return arrayList;
        }
        return null;
    }

    public abstract void b(boolean z);

    public final void c(e0d e0dVar, by3 by3Var) {
        ArrayList<r9c> arrayList;
        if (e0dVar != null) {
            arrayList = e0dVar.media_areas;
        } else {
            arrayList = null;
        }
        d(e0dVar, arrayList, by3Var);
    }

    public final void d(e0d e0dVar, ArrayList arrayList, by3 by3Var) {
        FrameLayout frameLayout;
        wcb wcbVar;
        ArrayList arrayList2 = this.r;
        if (arrayList != arrayList2 || (arrayList != null && arrayList2 != null && arrayList.size() != this.r.size())) {
            wj5 wj5Var = this.c;
            if (wj5Var != null) {
                wj5Var.f(true);
                this.c = null;
            }
            int i = 0;
            while (true) {
                int childCount = getChildCount();
                frameLayout = this.d;
                if (i >= childCount) {
                    break;
                }
                View childAt = getChildAt(i);
                if (childAt != frameLayout) {
                    removeView(childAt);
                    i--;
                }
                i++;
            }
            this.b = null;
            this.H.f(true, 0.0f);
            invalidate();
            b(false);
            this.r = arrayList;
            if (arrayList == null) {
                return;
            }
            this.K = false;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                r9c r9cVar = (r9c) arrayList.get(i2);
                if (r9cVar != null && r9cVar.coordinates != null) {
                    if (r9cVar instanceof bac) {
                        wcb wcbVar2 = new wcb(getContext(), this, (bac) r9cVar, by3Var);
                        if (e0dVar != null) {
                            wcbVar2.c(e0dVar.views, false);
                        }
                        u8i.a(wcbVar2);
                        wcbVar = wcbVar2;
                    } else if (r9cVar instanceof eac) {
                        eac eacVar = (eac) r9cVar;
                        ?? tLObject = new TLObject();
                        tLObject.c = eacVar.emoji;
                        tLObject.d = (float) eacVar.temperature_c;
                        lh6 lh6Var = new lh6(getContext(), pm.p);
                        lh6Var.setMaxWidth(pm.q.x);
                        lh6Var.setIsVideo(true);
                        lh6Var.d(zhf.w0, tLObject.c);
                        lh6Var.setText(tLObject.a());
                        lh6Var.e(3, eacVar.color);
                        wcbVar = new sbb(getContext(), lh6Var, r9cVar);
                    } else {
                        wcbVar = new rbb(getContext(), this.h, r9cVar);
                    }
                    wcbVar.setOnClickListener(this);
                    addView(wcbVar);
                    double d = r9cVar.coordinates.w;
                }
            }
            frameLayout.bringToFront();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        boolean z2;
        Canvas canvas2;
        RectF rectF;
        float f;
        float f2;
        rbb rbbVar;
        float measuredHeight;
        boolean z3;
        if (view == this.d) {
            rbb rbbVar2 = this.b;
            if (rbbVar2 != null && rbbVar2.s && !rbbVar2.x) {
                z = true;
            } else {
                z = false;
            }
            float e = this.y.e(z);
            rbb rbbVar3 = this.b;
            if (rbbVar3 != null && rbbVar3.x) {
                z2 = true;
            } else {
                z2 = false;
            }
            float e2 = this.H.e(z2);
            int i = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
            RectF rectF2 = this.w;
            if (i > 0) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                canvas2.drawColor(ave.q1(e, 402653184));
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    View childAt = getChildAt(i2);
                    if (childAt instanceof rbb) {
                        un unVar = ((rbb) childAt).a;
                        rbb rbbVar4 = this.b;
                        if (childAt == rbbVar4 && rbbVar4.s) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float e3 = unVar.e(z3);
                        if (e3 > 0.0f) {
                            canvas2.save();
                            rectF.set(childAt.getX(), childAt.getY(), childAt.getX() + childAt.getMeasuredWidth(), childAt.getY() + childAt.getMeasuredHeight());
                            canvas2.rotate(childAt.getRotation(), rectF.centerX(), rectF.centerY());
                            int i3 = (int) (e3 * 255.0f);
                            Paint paint = this.x;
                            paint.setAlpha(i3);
                            canvas2.drawRoundRect(rectF, rectF.height() * 0.2f, rectF.height() * 0.2f, paint);
                            canvas2.restore();
                        }
                    }
                }
                f = 0.2f;
                canvas2.restore();
            } else {
                canvas2 = canvas;
                rectF = rectF2;
                f = 0.2f;
            }
            if ((z2 || e2 > 0.0f) && this.a != null) {
                Bitmap bitmap = this.J;
                if (bitmap == null) {
                    bitmap = ((cb8) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(ave.q1(e2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    rbb rbbVar5 = this.a;
                    if (rbbVar5.y) {
                        f2 = rbbVar5.r.a(0.05f);
                    } else {
                        f2 = 1.0f;
                    }
                    float V1 = pm.V1(1.0f, f2 * 1.05f, e2);
                    canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    s9c s9cVar = this.a.b.coordinates;
                    if ((s9cVar.flags & 1) != 0) {
                        measuredHeight = (float) ((s9cVar.radius / 100.0d) * rbbVar.getMeasuredWidth());
                    } else {
                        measuredHeight = rbbVar.getMeasuredHeight() * f;
                    }
                    this.I.addRoundRect(rectF, measuredHeight, measuredHeight, Path.Direction.CW);
                    canvas2.clipPath(this.I);
                    RectF rectF3 = pm.P;
                    rectF3.set(0.0f, 0.0f, getWidth(), getHeight());
                    int width = this.J.getWidth();
                    int height = this.J.getHeight();
                    Rect rect = this.s;
                    rect.set(0, 0, width, height);
                    canvas2.rotate(-this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    canvas2.drawBitmap(this.J, rect, rectF3, (Paint) null);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.translate(this.a.getX(), this.a.getY());
                    canvas2.rotate(this.a.getRotation(), this.a.getPivotX(), this.a.getPivotY());
                    canvas2.scale(this.a.getScaleX() * V1, this.a.getScaleY() * V1, this.a.getPivotX(), this.a.getPivotY());
                    this.a.b(canvas2);
                    canvas2.restore();
                }
            } else {
                Bitmap bitmap2 = this.J;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    this.J = null;
                }
            }
            invalidate();
        } else if (view instanceof rbb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((rbb) view).a(canvas);
            canvas.restore();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (!this.K) {
            this.K = true;
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof rbb) {
                    rbb rbbVar = (rbb) childAt;
                    jva jvaVar = rbbVar.L;
                    if (rbbVar.w) {
                        pm.r(jvaVar);
                        pm.i3(jvaVar, 400L);
                    }
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    @Override
    public final void onClick(android.view.View r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tbb.onClick(android.view.View):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.J;
        if (bitmap != null) {
            bitmap.recycle();
            this.J = null;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt == this.d) {
                childAt.layout(0, 0, i3 - i, i4 - i2);
            } else if (childAt instanceof rbb) {
                rbb rbbVar = (rbb) childAt;
                r9c r9cVar = rbbVar.b;
                int measuredWidth = rbbVar.getMeasuredWidth();
                int measuredHeight = rbbVar.getMeasuredHeight();
                rbbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                rbbVar.setTranslationX((float) ((r9cVar.coordinates.x / 100.0d) * getMeasuredWidth()));
                rbbVar.setTranslationY((float) ((r9cVar.coordinates.y / 100.0d) * getMeasuredHeight()));
                rbbVar.setRotation((float) r9cVar.coordinates.rotation);
            } else if (childAt instanceof sbb) {
                sbb sbbVar = (sbb) childAt;
                r9c r9cVar2 = sbbVar.a;
                int measuredWidth2 = sbbVar.getMeasuredWidth();
                int measuredHeight2 = sbbVar.getMeasuredHeight();
                sbbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                sbbVar.setTranslationX((float) ((r9cVar2.coordinates.x / 100.0d) * getMeasuredWidth()));
                sbbVar.setTranslationY((float) ((r9cVar2.coordinates.y / 100.0d) * getMeasuredHeight()));
                sbbVar.setRotation((float) r9cVar2.coordinates.rotation);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            FrameLayout frameLayout = this.d;
            if (childAt == frameLayout) {
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof rbb) {
                rbb rbbVar = (rbb) getChildAt(i3);
                rbbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((rbbVar.b.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((rbbVar.b.coordinates.h / 100.0d) * size2), 1073741824));
            } else if (childAt instanceof sbb) {
                sbb sbbVar = (sbb) getChildAt(i3);
                sbbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((sbbVar.a.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((sbbVar.a.coordinates.h / 100.0d) * size2), 1073741824));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wj5 wj5Var;
        if (getChildCount() == 0 || (wj5Var = this.c) == null || !wj5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            wj5 wj5Var2 = this.c;
            if (wj5Var2 != null) {
                wj5Var2.f(true);
                this.c = null;
            }
            this.b = null;
            invalidate();
            b(false);
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
