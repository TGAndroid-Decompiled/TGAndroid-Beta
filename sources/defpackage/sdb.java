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
public abstract class sdb extends FrameLayout implements View.OnClickListener {
    public final lm E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public qdb a;
    public qdb b;
    public kj5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final z98 h;
    public final d73 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final lm y;

    public sdb(Context context, z98 z98Var, d73 d73Var) {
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
        this.F = new Path();
        this.H = false;
        this.h = z98Var;
        this.n = d73Var;
        this.y = new lm(z98Var, 0L, 120L, new LinearInterpolator());
        this.E = new lm(z98Var, 0L, 360L, q53.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(zcb zcbVar) {
        if (zcbVar != null && zcbVar.T0 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < zcbVar.T0.size(); i++) {
                if (((njc) zcbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                    arrayList.add(((njc) zcbVar.T0.get(i)).N);
                }
            }
            return arrayList;
        }
        return null;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, dx3 dx3Var) {
        ArrayList<TL_stories.MediaArea> arrayList;
        if (storyItem != null) {
            arrayList = storyItem.media_areas;
        } else {
            arrayList = null;
        }
        d(storyItem, arrayList, dx3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, dx3 dx3Var) {
        FrameLayout frameLayout;
        zeb zebVar;
        ArrayList arrayList2 = this.r;
        if (arrayList != arrayList2 || (arrayList != null && arrayList2 != null && arrayList.size() != this.r.size())) {
            kj5 kj5Var = this.c;
            if (kj5Var != null) {
                kj5Var.f(true);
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
            this.E.e(true, 0.0f);
            invalidate();
            b(false);
            this.r = arrayList;
            if (arrayList == null) {
                return;
            }
            this.H = false;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TL_stories.MediaArea mediaArea = (TL_stories.MediaArea) arrayList.get(i2);
                if (mediaArea != null && mediaArea.coordinates != null) {
                    if (mediaArea instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                        zeb zebVar2 = new zeb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, dx3Var);
                        if (storyItem != null) {
                            zebVar2.c(storyItem.views, false);
                        }
                        c4f.a(zebVar2);
                        zebVar = zebVar2;
                    } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                        ?? tLObject = new TLObject();
                        tLObject.c = tL_mediaAreaWeather.emoji;
                        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
                        rg6 rg6Var = new rg6(getContext(), gl.p);
                        rg6Var.setMaxWidth(gl.q.x);
                        rg6Var.setIsVideo(true);
                        rg6Var.d(yfc.t0, tLObject.c);
                        rg6Var.setText(tLObject.a());
                        rg6Var.e(3, tL_mediaAreaWeather.color);
                        zebVar = new rdb(getContext(), rg6Var, mediaArea);
                    } else {
                        zebVar = new qdb(getContext(), this.h, mediaArea);
                    }
                    zebVar.setOnClickListener(this);
                    addView(zebVar);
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
        qdb qdbVar;
        float measuredHeight;
        boolean z3;
        if (view == this.d) {
            qdb qdbVar2 = this.b;
            if (qdbVar2 != null && qdbVar2.s && !qdbVar2.x) {
                z = true;
            } else {
                z = false;
            }
            float d = this.y.d(z);
            qdb qdbVar3 = this.b;
            if (qdbVar3 != null && qdbVar3.x) {
                z2 = true;
            } else {
                z2 = false;
            }
            float d2 = this.E.d(z2);
            int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
            RectF rectF2 = this.w;
            if (i > 0) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                canvas2.drawColor(zsb.p1(d, 402653184));
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    View childAt = getChildAt(i2);
                    if (childAt instanceof qdb) {
                        lm lmVar = ((qdb) childAt).a;
                        qdb qdbVar4 = this.b;
                        if (childAt == qdbVar4 && qdbVar4.s) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float d3 = lmVar.d(z3);
                        if (d3 > 0.0f) {
                            canvas2.save();
                            rectF.set(childAt.getX(), childAt.getY(), childAt.getX() + childAt.getMeasuredWidth(), childAt.getY() + childAt.getMeasuredHeight());
                            canvas2.rotate(childAt.getRotation(), rectF.centerX(), rectF.centerY());
                            int i3 = (int) (d3 * 255.0f);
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
            if ((z2 || d2 > 0.0f) && this.a != null) {
                Bitmap bitmap = this.G;
                if (bitmap == null) {
                    bitmap = ((x98) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(zsb.p1(d2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    qdb qdbVar5 = this.a;
                    if (qdbVar5.y) {
                        f2 = qdbVar5.r.a(0.05f);
                    } else {
                        f2 = 1.0f;
                    }
                    float S1 = gl.S1(1.0f, f2 * 1.05f, d2);
                    canvas2.scale(S1, S1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    if ((mediaAreaCoordinates.flags & 1) != 0) {
                        measuredHeight = (float) ((mediaAreaCoordinates.radius / 100.0d) * qdbVar.getMeasuredWidth());
                    } else {
                        measuredHeight = qdbVar.getMeasuredHeight() * f;
                    }
                    this.F.addRoundRect(rectF, measuredHeight, measuredHeight, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = gl.P;
                    rectF3.set(0.0f, 0.0f, getWidth(), getHeight());
                    int width = this.G.getWidth();
                    int height = this.G.getHeight();
                    Rect rect = this.s;
                    rect.set(0, 0, width, height);
                    canvas2.rotate(-this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    canvas2.drawBitmap(this.G, rect, rectF3, (Paint) null);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.translate(this.a.getX(), this.a.getY());
                    canvas2.rotate(this.a.getRotation(), this.a.getPivotX(), this.a.getPivotY());
                    canvas2.scale(this.a.getScaleX() * S1, this.a.getScaleY() * S1, this.a.getPivotX(), this.a.getPivotY());
                    this.a.b(canvas2);
                    canvas2.restore();
                }
            } else {
                Bitmap bitmap2 = this.G;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    this.G = null;
                }
            }
            invalidate();
        } else if (view instanceof qdb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((qdb) view).a(canvas);
            canvas.restore();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (!this.H) {
            this.H = true;
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof qdb) {
                    qdb qdbVar = (qdb) childAt;
                    lbb lbbVar = qdbVar.I;
                    if (qdbVar.w) {
                        gl.r(lbbVar);
                        gl.e3(lbbVar, 400L);
                    }
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    @Override
    public final void onClick(android.view.View r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sdb.onClick(android.view.View):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.G;
        if (bitmap != null) {
            bitmap.recycle();
            this.G = null;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt == this.d) {
                childAt.layout(0, 0, i3 - i, i4 - i2);
            } else if (childAt instanceof qdb) {
                qdb qdbVar = (qdb) childAt;
                TL_stories.MediaArea mediaArea = qdbVar.b;
                int measuredWidth = qdbVar.getMeasuredWidth();
                int measuredHeight = qdbVar.getMeasuredHeight();
                qdbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                qdbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                qdbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                qdbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof rdb) {
                rdb rdbVar = (rdb) childAt;
                TL_stories.MediaArea mediaArea2 = rdbVar.a;
                int measuredWidth2 = rdbVar.getMeasuredWidth();
                int measuredHeight2 = rdbVar.getMeasuredHeight();
                rdbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                rdbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                rdbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                rdbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof qdb) {
                qdb qdbVar = (qdb) getChildAt(i3);
                qdbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((qdbVar.b.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((qdbVar.b.coordinates.h / 100.0d) * size2), 1073741824));
            } else if (childAt instanceof rdb) {
                rdb rdbVar = (rdb) getChildAt(i3);
                rdbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((rdbVar.a.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((rdbVar.a.coordinates.h / 100.0d) * size2), 1073741824));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kj5 kj5Var;
        if (getChildCount() == 0 || (kj5Var = this.c) == null || !kj5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            kj5 kj5Var2 = this.c;
            if (kj5Var2 != null) {
                kj5Var2.f(true);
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
