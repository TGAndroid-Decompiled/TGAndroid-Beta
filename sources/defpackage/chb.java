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
import org.telegram.tgnet.tl.TL_stories;
public abstract class chb extends FrameLayout implements View.OnClickListener {
    public final sn H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public ahb a;
    public ahb b;
    public ym5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final ie8 h;
    public final x73 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final sn y;

    public chb(Context context, ie8 ie8Var, x73 x73Var) {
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
        this.h = ie8Var;
        this.n = x73Var;
        this.y = new sn(ie8Var, 0L, 120L, new LinearInterpolator());
        this.H = new sn(ie8Var, 0L, 360L, h63.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(kgb kgbVar) {
        if (kgbVar != null && kgbVar.T0 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < kgbVar.T0.size(); i++) {
                if (((baf) kgbVar.T0.get(i)).N instanceof ebc) {
                    arrayList.add(((baf) kgbVar.T0.get(i)).N);
                }
            }
            return arrayList;
        }
        return null;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, rz3 rz3Var) {
        ArrayList<uac> arrayList;
        if (storyItem != null) {
            arrayList = storyItem.media_areas;
        } else {
            arrayList = null;
        }
        d(storyItem, arrayList, rz3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, rz3 rz3Var) {
        FrameLayout frameLayout;
        fib fibVar;
        ArrayList arrayList2 = this.r;
        if (arrayList != arrayList2 || (arrayList != null && arrayList2 != null && arrayList.size() != this.r.size())) {
            ym5 ym5Var = this.c;
            if (ym5Var != null) {
                ym5Var.f(true);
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
                uac uacVar = (uac) arrayList.get(i2);
                if (uacVar != null && uacVar.coordinates != null) {
                    if (uacVar instanceof ebc) {
                        fib fibVar2 = new fib(getContext(), this, (ebc) uacVar, rz3Var);
                        if (storyItem != null) {
                            fibVar2.c(storyItem.views, false);
                        }
                        cxh.a(fibVar2);
                        fibVar = fibVar2;
                    } else if (uacVar instanceof hbc) {
                        hbc hbcVar = (hbc) uacVar;
                        ?? tLObject = new TLObject();
                        tLObject.c = hbcVar.emoji;
                        tLObject.d = (float) hbcVar.temperature_c;
                        hk6 hk6Var = new hk6(getContext(), nm.p);
                        hk6Var.setMaxWidth(nm.q.x);
                        hk6Var.setIsVideo(true);
                        hk6Var.d(b6f.w0, tLObject.c);
                        hk6Var.setText(tLObject.a());
                        hk6Var.e(3, hbcVar.color);
                        fibVar = new bhb(getContext(), hk6Var, uacVar);
                    } else {
                        fibVar = new ahb(getContext(), this.h, uacVar);
                    }
                    fibVar.setOnClickListener(this);
                    addView(fibVar);
                    double d = uacVar.coordinates.w;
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
        ahb ahbVar;
        float measuredHeight;
        boolean z3;
        if (view == this.d) {
            ahb ahbVar2 = this.b;
            if (ahbVar2 != null && ahbVar2.s && !ahbVar2.x) {
                z = true;
            } else {
                z = false;
            }
            float e = this.y.e(z);
            ahb ahbVar3 = this.b;
            if (ahbVar3 != null && ahbVar3.x) {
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
                canvas2.drawColor(aje.q1(e, 402653184));
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    View childAt = getChildAt(i2);
                    if (childAt instanceof ahb) {
                        sn snVar = ((ahb) childAt).a;
                        ahb ahbVar4 = this.b;
                        if (childAt == ahbVar4 && ahbVar4.s) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float e3 = snVar.e(z3);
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
                    bitmap = ((ge8) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(aje.q1(e2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    ahb ahbVar5 = this.a;
                    if (ahbVar5.y) {
                        f2 = ahbVar5.r.a(0.05f);
                    } else {
                        f2 = 1.0f;
                    }
                    float V1 = nm.V1(1.0f, f2 * 1.05f, e2);
                    canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    vac vacVar = this.a.b.coordinates;
                    if ((vacVar.flags & 1) != 0) {
                        measuredHeight = (float) ((vacVar.radius / 100.0d) * ahbVar.getMeasuredWidth());
                    } else {
                        measuredHeight = ahbVar.getMeasuredHeight() * f;
                    }
                    this.I.addRoundRect(rectF, measuredHeight, measuredHeight, Path.Direction.CW);
                    canvas2.clipPath(this.I);
                    RectF rectF3 = nm.P;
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
        } else if (view instanceof ahb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((ahb) view).a(canvas);
            canvas.restore();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (!this.K) {
            this.K = true;
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof ahb) {
                    ahb ahbVar = (ahb) childAt;
                    zya zyaVar = ahbVar.L;
                    if (ahbVar.w) {
                        nm.r(zyaVar);
                        nm.i3(zyaVar, 400L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.chb.onClick(android.view.View):void");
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
            } else if (childAt instanceof ahb) {
                ahb ahbVar = (ahb) childAt;
                uac uacVar = ahbVar.b;
                int measuredWidth = ahbVar.getMeasuredWidth();
                int measuredHeight = ahbVar.getMeasuredHeight();
                ahbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                ahbVar.setTranslationX((float) ((uacVar.coordinates.x / 100.0d) * getMeasuredWidth()));
                ahbVar.setTranslationY((float) ((uacVar.coordinates.y / 100.0d) * getMeasuredHeight()));
                ahbVar.setRotation((float) uacVar.coordinates.rotation);
            } else if (childAt instanceof bhb) {
                bhb bhbVar = (bhb) childAt;
                uac uacVar2 = bhbVar.a;
                int measuredWidth2 = bhbVar.getMeasuredWidth();
                int measuredHeight2 = bhbVar.getMeasuredHeight();
                bhbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                bhbVar.setTranslationX((float) ((uacVar2.coordinates.x / 100.0d) * getMeasuredWidth()));
                bhbVar.setTranslationY((float) ((uacVar2.coordinates.y / 100.0d) * getMeasuredHeight()));
                bhbVar.setRotation((float) uacVar2.coordinates.rotation);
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
            } else if (childAt instanceof ahb) {
                ahb ahbVar = (ahb) getChildAt(i3);
                ahbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((ahbVar.b.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((ahbVar.b.coordinates.h / 100.0d) * size2), 1073741824));
            } else if (childAt instanceof bhb) {
                bhb bhbVar = (bhb) getChildAt(i3);
                bhbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((bhbVar.a.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((bhbVar.a.coordinates.h / 100.0d) * size2), 1073741824));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ym5 ym5Var;
        if (getChildCount() == 0 || (ym5Var = this.c) == null || !ym5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            ym5 ym5Var2 = this.c;
            if (ym5Var2 != null) {
                ym5Var2.f(true);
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
