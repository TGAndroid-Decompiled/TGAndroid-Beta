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
public abstract class rqb extends FrameLayout implements View.OnClickListener {
    public final hn H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public pqb a;
    public pqb b;
    public pr5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final el8 h;
    public final y93 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final hn y;

    public rqb(Context context, el8 el8Var, y93 y93Var) {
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
        this.h = el8Var;
        this.n = y93Var;
        this.y = new hn(el8Var, 0L, 120L, new LinearInterpolator());
        this.H = new hn(el8Var, 0L, 360L, i83.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(aqb aqbVar) {
        if (aqbVar != null && aqbVar.T0 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < aqbVar.T0.size(); i++) {
                if (((zxc) aqbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                    arrayList.add(((zxc) aqbVar.T0.get(i)).N);
                }
            }
            return arrayList;
        }
        return null;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, q14 q14Var) {
        ArrayList<TL_stories.MediaArea> arrayList;
        if (storyItem != null) {
            arrayList = storyItem.media_areas;
        } else {
            arrayList = null;
        }
        d(storyItem, arrayList, q14Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, q14 q14Var) {
        FrameLayout frameLayout;
        yrb yrbVar;
        ArrayList arrayList2 = this.r;
        if (arrayList != arrayList2 || (arrayList != null && arrayList2 != null && arrayList.size() != this.r.size())) {
            pr5 pr5Var = this.c;
            if (pr5Var != null) {
                pr5Var.f(true);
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
            this.H.e(true, 0.0f);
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
                        yrb yrbVar2 = new yrb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, q14Var);
                        if (storyItem != null) {
                            yrbVar2.c(storyItem.views, false);
                        }
                        nkf.a(yrbVar2);
                        yrbVar = yrbVar2;
                    } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                        ?? tLObject = new TLObject();
                        tLObject.c = tL_mediaAreaWeather.emoji;
                        tLObject.d = (float) tL_mediaAreaWeather.temperature_c;
                        mp6 mp6Var = new mp6(getContext(), cm.p);
                        mp6Var.setMaxWidth(cm.q.x);
                        mp6Var.setIsVideo(true);
                        mp6Var.d(ztc.w0, tLObject.c);
                        mp6Var.setText(tLObject.a());
                        mp6Var.e(3, tL_mediaAreaWeather.color);
                        yrbVar = new qqb(getContext(), mp6Var, mediaArea);
                    } else {
                        yrbVar = new pqb(getContext(), this.h, mediaArea);
                    }
                    yrbVar.setOnClickListener(this);
                    addView(yrbVar);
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
        pqb pqbVar;
        float measuredHeight;
        boolean z3;
        if (view == this.d) {
            pqb pqbVar2 = this.b;
            if (pqbVar2 != null && pqbVar2.s && !pqbVar2.x) {
                z = true;
            } else {
                z = false;
            }
            float d = this.y.d(z);
            pqb pqbVar3 = this.b;
            if (pqbVar3 != null && pqbVar3.x) {
                z2 = true;
            } else {
                z2 = false;
            }
            float d2 = this.H.d(z2);
            int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
            RectF rectF2 = this.w;
            if (i > 0) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                canvas2.drawColor(j6c.p1(d, 402653184));
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    View childAt = getChildAt(i2);
                    if (childAt instanceof pqb) {
                        hn hnVar = ((pqb) childAt).a;
                        pqb pqbVar4 = this.b;
                        if (childAt == pqbVar4 && pqbVar4.s) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float d3 = hnVar.d(z3);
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
                Bitmap bitmap = this.J;
                if (bitmap == null) {
                    bitmap = ((cl8) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(j6c.p1(d2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    pqb pqbVar5 = this.a;
                    if (pqbVar5.y) {
                        f2 = pqbVar5.r.a(0.05f);
                    } else {
                        f2 = 1.0f;
                    }
                    float U1 = cm.U1(1.0f, f2 * 1.05f, d2);
                    canvas2.scale(U1, U1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    if ((mediaAreaCoordinates.flags & 1) != 0) {
                        measuredHeight = (float) ((mediaAreaCoordinates.radius / 100.0d) * pqbVar.getMeasuredWidth());
                    } else {
                        measuredHeight = pqbVar.getMeasuredHeight() * f;
                    }
                    this.I.addRoundRect(rectF, measuredHeight, measuredHeight, Path.Direction.CW);
                    canvas2.clipPath(this.I);
                    RectF rectF3 = cm.P;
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
                    canvas2.scale(this.a.getScaleX() * U1, this.a.getScaleY() * U1, this.a.getPivotX(), this.a.getPivotY());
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
        } else if (view instanceof pqb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((pqb) view).a(canvas);
            canvas.restore();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (!this.K) {
            this.K = true;
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof pqb) {
                    pqb pqbVar = (pqb) childAt;
                    ibb ibbVar = pqbVar.L;
                    if (pqbVar.w) {
                        cm.r(ibbVar);
                        cm.g3(ibbVar, 400L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rqb.onClick(android.view.View):void");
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
            } else if (childAt instanceof pqb) {
                pqb pqbVar = (pqb) childAt;
                TL_stories.MediaArea mediaArea = pqbVar.b;
                int measuredWidth = pqbVar.getMeasuredWidth();
                int measuredHeight = pqbVar.getMeasuredHeight();
                pqbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                pqbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                pqbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                pqbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof qqb) {
                qqb qqbVar = (qqb) childAt;
                TL_stories.MediaArea mediaArea2 = qqbVar.a;
                int measuredWidth2 = qqbVar.getMeasuredWidth();
                int measuredHeight2 = qqbVar.getMeasuredHeight();
                qqbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                qqbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                qqbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                qqbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof pqb) {
                pqb pqbVar = (pqb) getChildAt(i3);
                pqbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((pqbVar.b.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((pqbVar.b.coordinates.h / 100.0d) * size2), 1073741824));
            } else if (childAt instanceof qqb) {
                qqb qqbVar = (qqb) getChildAt(i3);
                qqbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((qqbVar.a.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((qqbVar.a.coordinates.h / 100.0d) * size2), 1073741824));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pr5 pr5Var;
        if (getChildCount() == 0 || (pr5Var = this.c) == null || !pr5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            pr5 pr5Var2 = this.c;
            if (pr5Var2 != null) {
                pr5Var2.f(true);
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
