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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class rg5 extends RecyclerView {
    public final og5 T0;
    public final Paint U0;
    public RenderNode V0;
    public float W0;
    public View X0;
    public qg5 Y0;
    public gg5 Z0;
    public int a1;
    public int b1;
    public int c1;

    public rg5(LaunchActivity launchActivity) {
        super(launchActivity);
        Paint paint = new Paint(1);
        this.U0 = paint;
        this.b1 = Integer.MIN_VALUE;
        this.c1 = Integer.MIN_VALUE;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(16.0f), 0, -16777216, Shader.TileMode.CLAMP));
        setLayoutManager(new ys((byte) 7, 1, true));
        i(new js1((byte) 7));
        og5 og5Var = new og5(this);
        this.T0 = og5Var;
        setAdapter(og5Var);
        pg5 pg5Var = new pg5(this);
        pg5Var.m = false;
        pg5Var.C = false;
        pg5Var.o(f73.h);
        pg5Var.n(320L);
        setItemAnimator(pg5Var);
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

    public final void I0(int i, TLRPC.InputGroupCall inputGroupCall) {
        int i2;
        og5 og5Var = this.T0;
        if (og5Var.d && (i2 = og5Var.e) != -1 && og5Var.f != null) {
            GroupCallMessagesController.getInstance(i2).unsubscribeFromCallMessages(og5Var.f.id, og5Var);
        }
        og5Var.e = i;
        og5Var.f = inputGroupCall;
        if (og5Var.d) {
            og5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(og5Var.f.id);
            og5Var.f();
            GroupCallMessagesController.getInstance(i).subscribeToCallMessages(og5Var.f.id, og5Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int measuredHeight = getMeasuredHeight() - this.a1;
        int M = bm.M(16.0f);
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
        this.b1 = measuredHeight;
        this.c1 = i;
        super.dispatchDraw(canvas);
        canvas.translate(0.0f, f2);
        canvas.drawRect(0.0f, 0.0f, f3, M, this.U0);
        canvas.restoreToCount(saveLayer);
        canvas.save();
        canvas.clipRect(0, i, measuredWidth, measuredHeight2);
        this.b1 = i;
        this.c1 = getMeasuredHeight();
        super.dispatchDraw(canvas);
        canvas.restore();
        this.b1 = Integer.MIN_VALUE;
        this.c1 = Integer.MIN_VALUE;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean contains;
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (y >= getMeasuredHeight() - this.a1) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof jg5) {
                        jg5 jg5Var = (jg5) childAt;
                        if (jg5Var.getVisibility() == 0) {
                            float x2 = x - childAt.getX();
                            float y2 = y - childAt.getY();
                            hg5 hg5Var = jg5Var.x;
                            if (hg5Var == null) {
                                contains = false;
                            } else {
                                contains = hg5Var.c.contains(x2, y2);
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
        if (this.b1 != Integer.MIN_VALUE && view.getY() + view.getHeight() < this.b1) {
            return true;
        }
        if (this.c1 != Integer.MIN_VALUE && view.getY() > this.c1) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        og5 og5Var = this.T0;
        og5Var.d = true;
        int i = og5Var.e;
        if (i != -1 && og5Var.f != null) {
            og5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(og5Var.f.id);
            og5Var.f();
            GroupCallMessagesController.getInstance(og5Var.e).subscribeToCallMessages(og5Var.f.id, og5Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        og5 og5Var = this.T0;
        og5Var.d = false;
        int i = og5Var.e;
        if (i != -1 && og5Var.f != null) {
            GroupCallMessagesController.getInstance(i).unsubscribeFromCallMessages(og5Var.f.id, og5Var);
        }
    }

    public void setBlurRoot(View view) {
        this.X0 = view;
    }

    public void setClickCellDelegate(gg5 gg5Var) {
        this.Z0 = gg5Var;
    }

    public void setDelegate(qg5 qg5Var) {
        this.Y0 = qg5Var;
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
        if (this.a1 != i) {
            this.a1 = i;
            invalidate();
        }
    }
}
