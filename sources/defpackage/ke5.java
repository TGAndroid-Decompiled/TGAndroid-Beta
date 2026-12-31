package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.ui.LaunchActivity;
public final class ke5 extends RecyclerView {
    public final he5 W0;
    public final Paint X0;
    public RenderNode Y0;
    public float Z0;
    public View a1;
    public je5 b1;
    public zd5 c1;
    public int d1;
    public int e1;
    public int f1;

    public ke5(LaunchActivity launchActivity) {
        super(launchActivity);
        Paint paint = new Paint(1);
        this.X0 = paint;
        this.e1 = Integer.MIN_VALUE;
        this.f1 = Integer.MIN_VALUE;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(16.0f), 0, -16777216, Shader.TileMode.CLAMP));
        setLayoutManager(new nt((byte) 7, 1, true));
        i(new di3((byte) 7));
        he5 he5Var = new he5(this);
        this.W0 = he5Var;
        setAdapter(he5Var);
        ie5 ie5Var = new ie5(this);
        ie5Var.m = false;
        ie5Var.C = false;
        ie5Var.o(t43.h);
        ie5Var.n(320L);
        setItemAnimator(ie5Var);
    }

    private float getMinChildY() {
        int childCount = getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0) {
                f = Math.min(f, childAt.getY());
            }
        }
        return f;
    }

    public final void J0(int i, c2c c2cVar) {
        int i2;
        he5 he5Var = this.W0;
        if (he5Var.d && (i2 = he5Var.e) != -1 && he5Var.f != null) {
            GroupCallMessagesController.getInstance(i2).unsubscribeFromCallMessages(he5Var.f.id, he5Var);
        }
        he5Var.e = i;
        he5Var.f = c2cVar;
        if (he5Var.d) {
            he5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(he5Var.f.id);
            he5Var.f();
            GroupCallMessagesController.getInstance(i).subscribeToCallMessages(he5Var.f.id, he5Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int measuredHeight = getMeasuredHeight() - this.d1;
        int M = pm.M(16.0f);
        int i = measuredHeight + M;
        int measuredHeight2 = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        float f = i;
        if (f < getMinChildY()) {
            super.dispatchDraw(canvas);
            return;
        }
        float f2 = measuredHeight;
        float f3 = measuredWidth;
        int saveLayer = canvas.saveLayer(0.0f, f2, f3, f, null);
        canvas.clipRect(0, measuredHeight, measuredWidth, i);
        this.e1 = measuredHeight;
        this.f1 = i;
        super.dispatchDraw(canvas);
        canvas.translate(0.0f, f2);
        canvas.drawRect(0.0f, 0.0f, f3, M, this.X0);
        canvas.restoreToCount(saveLayer);
        canvas.save();
        canvas.clipRect(0, i, measuredWidth, measuredHeight2);
        this.e1 = i;
        this.f1 = getMeasuredHeight();
        super.dispatchDraw(canvas);
        canvas.restore();
        this.e1 = Integer.MIN_VALUE;
        this.f1 = Integer.MIN_VALUE;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean contains;
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (y >= getMeasuredHeight() - this.d1) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof ce5) {
                        ce5 ce5Var = (ce5) childAt;
                        if (ce5Var.getVisibility() == 0) {
                            float x2 = x - childAt.getX();
                            float y2 = y - childAt.getY();
                            ae5 ae5Var = ce5Var.x;
                            if (ae5Var == null) {
                                contains = false;
                            } else {
                                contains = ae5Var.c.contains(x2, y2);
                            }
                            if (!contains) {
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.e1 != Integer.MIN_VALUE && view.getY() + view.getHeight() < this.e1) {
            return true;
        }
        if (this.f1 != Integer.MIN_VALUE && view.getY() > this.f1) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        he5 he5Var = this.W0;
        he5Var.d = true;
        int i = he5Var.e;
        if (i != -1 && he5Var.f != null) {
            he5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(he5Var.f.id);
            he5Var.f();
            GroupCallMessagesController.getInstance(he5Var.e).subscribeToCallMessages(he5Var.f.id, he5Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        he5 he5Var = this.W0;
        he5Var.d = false;
        int i = he5Var.e;
        if (i != -1 && he5Var.f != null) {
            GroupCallMessagesController.getInstance(i).unsubscribeFromCallMessages(he5Var.f.id, he5Var);
        }
    }

    public void setBlurRoot(View view) {
        this.a1 = view;
    }

    public void setClickCellDelegate(zd5 zd5Var) {
        this.c1 = zd5Var;
    }

    public void setDelegate(je5 je5Var) {
        this.b1 = je5Var;
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            invalidate();
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).invalidate();
            }
        }
    }

    public void setVisibleHeight(int i) {
        if (this.d1 != i) {
            this.d1 = i;
            invalidate();
        }
    }
}
