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
public abstract class nsb extends FrameLayout implements View.OnClickListener {
    public final go H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public lsb a;
    public lsb b;
    public ns5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final mm8 h;
    public final ua3 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final go y;

    public nsb(Context context, mm8 mm8Var, ua3 ua3Var) {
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
        this.h = mm8Var;
        this.n = ua3Var;
        this.y = new go(mm8Var, 0L, 120L, new LinearInterpolator());
        this.H = new go(mm8Var, 0L, 360L, d93.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(urb urbVar) {
        if (urbVar != null && urbVar.T0 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < urbVar.T0.size(); i++) {
                if (((qje) urbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                    arrayList.add(((qje) urbVar.T0.get(i)).N);
                }
            }
            return arrayList;
        }
        return null;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, t24 t24Var) {
        ArrayList<TL_stories.MediaArea> arrayList;
        if (storyItem != null) {
            arrayList = storyItem.media_areas;
        } else {
            arrayList = null;
        }
        d(storyItem, arrayList, t24Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, t24 t24Var) {
        FrameLayout frameLayout;
        ttb ttbVar;
        ArrayList arrayList2 = this.r;
        if (arrayList != arrayList2 || (arrayList != null && arrayList2 != null && arrayList.size() != this.r.size())) {
            ns5 ns5Var = this.c;
            if (ns5Var != null) {
                ns5Var.f(true);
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
                TL_stories.MediaArea mediaArea = (TL_stories.MediaArea) arrayList.get(i2);
                if (mediaArea != null && mediaArea.coordinates != null) {
                    if (mediaArea instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                        ttb ttbVar2 = new ttb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, t24Var);
                        if (storyItem != null) {
                            ttbVar2.c(storyItem.views, false);
                        }
                        m6h.a(ttbVar2);
                        ttbVar = ttbVar2;
                    } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                        ?? tLObject = new TLObject();
                        tLObject.c = tL_mediaAreaWeather.emoji;
                        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
                        oq6 oq6Var = new oq6(getContext(), an.p);
                        oq6Var.setMaxWidth(an.q.x);
                        oq6Var.setIsVideo(true);
                        oq6Var.d(mfe.w0, tLObject.c);
                        oq6Var.setText(tLObject.a());
                        oq6Var.e(3, tL_mediaAreaWeather.color);
                        ttbVar = new msb(getContext(), oq6Var, mediaArea);
                    } else {
                        ttbVar = new lsb(getContext(), this.h, mediaArea);
                    }
                    ttbVar.setOnClickListener(this);
                    addView(ttbVar);
                    double d = mediaArea.coordinates.w;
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
        lsb lsbVar;
        float measuredHeight;
        boolean z3;
        if (view == this.d) {
            lsb lsbVar2 = this.b;
            if (lsbVar2 != null && lsbVar2.s && !lsbVar2.x) {
                z = true;
            } else {
                z = false;
            }
            float e = this.y.e(z);
            lsb lsbVar3 = this.b;
            if (lsbVar3 != null && lsbVar3.x) {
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
                canvas2.drawColor(ord.q1(e, 402653184));
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    View childAt = getChildAt(i2);
                    if (childAt instanceof lsb) {
                        go goVar = ((lsb) childAt).a;
                        lsb lsbVar4 = this.b;
                        if (childAt == lsbVar4 && lsbVar4.s) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float e3 = goVar.e(z3);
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
                    bitmap = ((km8) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(ord.q1(e2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    lsb lsbVar5 = this.a;
                    if (lsbVar5.y) {
                        f2 = lsbVar5.r.a(0.05f);
                    } else {
                        f2 = 1.0f;
                    }
                    float V1 = an.V1(1.0f, f2 * 1.05f, e2);
                    canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    if ((mediaAreaCoordinates.flags & 1) != 0) {
                        measuredHeight = (float) ((mediaAreaCoordinates.radius / 100.0d) * lsbVar.getMeasuredWidth());
                    } else {
                        measuredHeight = lsbVar.getMeasuredHeight() * f;
                    }
                    this.I.addRoundRect(rectF, measuredHeight, measuredHeight, Path.Direction.CW);
                    canvas2.clipPath(this.I);
                    RectF rectF3 = an.P;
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
        } else if (view instanceof lsb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((lsb) view).a(canvas);
            canvas.restore();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (!this.K) {
            this.K = true;
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof lsb) {
                    lsb lsbVar = (lsb) childAt;
                    tcb tcbVar = lsbVar.L;
                    if (lsbVar.w) {
                        an.r(tcbVar);
                        an.i3(tcbVar, 400L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsb.onClick(android.view.View):void");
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
            } else if (childAt instanceof lsb) {
                lsb lsbVar = (lsb) childAt;
                TL_stories.MediaArea mediaArea = lsbVar.b;
                int measuredWidth = lsbVar.getMeasuredWidth();
                int measuredHeight = lsbVar.getMeasuredHeight();
                lsbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                lsbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                lsbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                lsbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof msb) {
                msb msbVar = (msb) childAt;
                TL_stories.MediaArea mediaArea2 = msbVar.a;
                int measuredWidth2 = msbVar.getMeasuredWidth();
                int measuredHeight2 = msbVar.getMeasuredHeight();
                msbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                msbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                msbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                msbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof lsb) {
                lsb lsbVar = (lsb) getChildAt(i3);
                lsbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((lsbVar.b.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((lsbVar.b.coordinates.h / 100.0d) * size2), 1073741824));
            } else if (childAt instanceof msb) {
                msb msbVar = (msb) getChildAt(i3);
                msbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((msbVar.a.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((msbVar.a.coordinates.h / 100.0d) * size2), 1073741824));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ns5 ns5Var;
        if (getChildCount() == 0 || (ns5Var = this.c) == null || !ns5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            ns5 ns5Var2 = this.c;
            if (ns5Var2 != null) {
                ns5Var2.f(true);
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
