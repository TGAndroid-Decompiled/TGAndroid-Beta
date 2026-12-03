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
public abstract class oeb extends FrameLayout implements View.OnClickListener {
    public final tm E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public meb a;
    public meb b;
    public ek5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final sa8 h;
    public final w73 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final tm y;

    public oeb(Context context, sa8 sa8Var, w73 w73Var) {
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
        this.h = sa8Var;
        this.n = w73Var;
        this.y = new tm(sa8Var, 0L, 120L, new LinearInterpolator());
        this.E = new tm(sa8Var, 0L, 360L, j63.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(vdb vdbVar) {
        if (vdbVar != null && vdbVar.T0 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < vdbVar.T0.size(); i++) {
                if (((mkc) vdbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                    arrayList.add(((mkc) vdbVar.T0.get(i)).N);
                }
            }
            return arrayList;
        }
        return null;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, wx3 wx3Var) {
        ArrayList<TL_stories.MediaArea> arrayList;
        if (storyItem != null) {
            arrayList = storyItem.media_areas;
        } else {
            arrayList = null;
        }
        d(storyItem, arrayList, wx3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, wx3 wx3Var) {
        FrameLayout frameLayout;
        vfb vfbVar;
        ArrayList arrayList2 = this.r;
        if (arrayList != arrayList2 || (arrayList != null && arrayList2 != null && arrayList.size() != this.r.size())) {
            ek5 ek5Var = this.c;
            if (ek5Var != null) {
                ek5Var.f(true);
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
                        vfb vfbVar2 = new vfb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, wx3Var);
                        if (storyItem != null) {
                            vfbVar2.c(storyItem.views, false);
                        }
                        d5f.a(vfbVar2);
                        vfbVar = vfbVar2;
                    } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                        ?? tLObject = new TLObject();
                        tLObject.c = tL_mediaAreaWeather.emoji;
                        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
                        lh6 lh6Var = new lh6(getContext(), ol.p);
                        lh6Var.setMaxWidth(ol.q.x);
                        lh6Var.setIsVideo(true);
                        lh6Var.d(xgc.t0, tLObject.c);
                        lh6Var.setText(tLObject.a());
                        lh6Var.e(3, tL_mediaAreaWeather.color);
                        vfbVar = new neb(getContext(), lh6Var, mediaArea);
                    } else {
                        vfbVar = new meb(getContext(), this.h, mediaArea);
                    }
                    vfbVar.setOnClickListener(this);
                    addView(vfbVar);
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
        meb mebVar;
        float measuredHeight;
        boolean z3;
        if (view == this.d) {
            meb mebVar2 = this.b;
            if (mebVar2 != null && mebVar2.s && !mebVar2.x) {
                z = true;
            } else {
                z = false;
            }
            float d = this.y.d(z);
            meb mebVar3 = this.b;
            if (mebVar3 != null && mebVar3.x) {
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
                canvas2.drawColor(wtb.p1(d, 402653184));
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    View childAt = getChildAt(i2);
                    if (childAt instanceof meb) {
                        tm tmVar = ((meb) childAt).a;
                        meb mebVar4 = this.b;
                        if (childAt == mebVar4 && mebVar4.s) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float d3 = tmVar.d(z3);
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
                    bitmap = ((qa8) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(wtb.p1(d2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    meb mebVar5 = this.a;
                    if (mebVar5.y) {
                        f2 = mebVar5.r.a(0.05f);
                    } else {
                        f2 = 1.0f;
                    }
                    float S1 = ol.S1(1.0f, f2 * 1.05f, d2);
                    canvas2.scale(S1, S1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    if ((mediaAreaCoordinates.flags & 1) != 0) {
                        measuredHeight = (float) ((mediaAreaCoordinates.radius / 100.0d) * mebVar.getMeasuredWidth());
                    } else {
                        measuredHeight = mebVar.getMeasuredHeight() * f;
                    }
                    this.F.addRoundRect(rectF, measuredHeight, measuredHeight, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = ol.P;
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
        } else if (view instanceof meb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((meb) view).a(canvas);
            canvas.restore();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (!this.H) {
            this.H = true;
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof meb) {
                    meb mebVar = (meb) childAt;
                    ncb ncbVar = mebVar.I;
                    if (mebVar.w) {
                        ol.r(ncbVar);
                        ol.e3(ncbVar, 400L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oeb.onClick(android.view.View):void");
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
            } else if (childAt instanceof meb) {
                meb mebVar = (meb) childAt;
                TL_stories.MediaArea mediaArea = mebVar.b;
                int measuredWidth = mebVar.getMeasuredWidth();
                int measuredHeight = mebVar.getMeasuredHeight();
                mebVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                mebVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                mebVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                mebVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof neb) {
                neb nebVar = (neb) childAt;
                TL_stories.MediaArea mediaArea2 = nebVar.a;
                int measuredWidth2 = nebVar.getMeasuredWidth();
                int measuredHeight2 = nebVar.getMeasuredHeight();
                nebVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                nebVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                nebVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                nebVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof meb) {
                meb mebVar = (meb) getChildAt(i3);
                mebVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((mebVar.b.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((mebVar.b.coordinates.h / 100.0d) * size2), 1073741824));
            } else if (childAt instanceof neb) {
                neb nebVar = (neb) getChildAt(i3);
                nebVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((nebVar.a.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((nebVar.a.coordinates.h / 100.0d) * size2), 1073741824));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ek5 ek5Var;
        if (getChildCount() == 0 || (ek5Var = this.c) == null || !ek5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            ek5 ek5Var2 = this.c;
            if (ek5Var2 != null) {
                ek5Var2.f(true);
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
