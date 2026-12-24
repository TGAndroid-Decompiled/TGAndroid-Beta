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
public final class dh5 extends RecyclerView {
    public final ah5 T0;
    public final Paint U0;
    public RenderNode V0;
    public float W0;
    public View X0;
    public ch5 Y0;
    public sg5 Z0;
    public int a1;
    public int b1;
    public int c1;

    public dh5(LaunchActivity launchActivity) {
        super(launchActivity);
        Paint paint = new Paint(1);
        this.U0 = paint;
        this.b1 = Integer.MIN_VALUE;
        this.c1 = Integer.MIN_VALUE;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(16.0f), 0, -16777216, Shader.TileMode.CLAMP));
        setLayoutManager(new ys((byte) 7, 1, true));
        i(new ej3((byte) 6));
        ah5 ah5Var = new ah5(this);
        this.T0 = ah5Var;
        setAdapter(ah5Var);
        bh5 bh5Var = new bh5(this);
        bh5Var.m = false;
        bh5Var.C = false;
        bh5Var.o(a73.h);
        bh5Var.n(320L);
        setItemAnimator(bh5Var);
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

    public final void J0(int i, TLRPC.InputGroupCall inputGroupCall) {
        int i2;
        ah5 ah5Var = this.T0;
        if (ah5Var.d && (i2 = ah5Var.e) != -1 && ah5Var.f != null) {
            GroupCallMessagesController.getInstance(i2).unsubscribeFromCallMessages(ah5Var.f.id, ah5Var);
        }
        ah5Var.e = i;
        ah5Var.f = inputGroupCall;
        if (ah5Var.d) {
            ah5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(ah5Var.f.id);
            ah5Var.f();
            GroupCallMessagesController.getInstance(i).subscribeToCallMessages(ah5Var.f.id, ah5Var);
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
                    if (childAt instanceof vg5) {
                        vg5 vg5Var = (vg5) childAt;
                        if (vg5Var.getVisibility() == 0) {
                            float x2 = x - childAt.getX();
                            float y2 = y - childAt.getY();
                            tg5 tg5Var = vg5Var.x;
                            if (tg5Var == null) {
                                contains = false;
                            } else {
                                contains = tg5Var.c.contains(x2, y2);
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
        ah5 ah5Var = this.T0;
        ah5Var.d = true;
        int i = ah5Var.e;
        if (i != -1 && ah5Var.f != null) {
            ah5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(ah5Var.f.id);
            ah5Var.f();
            GroupCallMessagesController.getInstance(ah5Var.e).subscribeToCallMessages(ah5Var.f.id, ah5Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ah5 ah5Var = this.T0;
        ah5Var.d = false;
        int i = ah5Var.e;
        if (i != -1 && ah5Var.f != null) {
            GroupCallMessagesController.getInstance(i).unsubscribeFromCallMessages(ah5Var.f.id, ah5Var);
        }
    }

    public void setBlurRoot(View view) {
        this.X0 = view;
    }

    public void setClickCellDelegate(sg5 sg5Var) {
        this.Z0 = sg5Var;
    }

    public void setDelegate(ch5 ch5Var) {
        this.Y0 = ch5Var;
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
