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
public final class ll5 extends RecyclerView {
    public final il5 W0;
    public final Paint X0;
    public RenderNode Y0;
    public float Z0;
    public View a1;
    public kl5 b1;
    public al5 c1;
    public int d1;
    public int e1;
    public int f1;

    public ll5(LaunchActivity launchActivity) {
        super(launchActivity);
        Paint paint = new Paint(1);
        this.X0 = paint;
        this.e1 = Integer.MIN_VALUE;
        this.f1 = Integer.MIN_VALUE;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(16.0f), 0, -16777216, Shader.TileMode.CLAMP));
        setLayoutManager(new zs((byte) 7, 1, true));
        i(new bt1((byte) 7));
        il5 il5Var = new il5(this);
        this.W0 = il5Var;
        setAdapter(il5Var);
        jl5 jl5Var = new jl5(this);
        jl5Var.m = false;
        jl5Var.C = false;
        jl5Var.o(i83.h);
        jl5Var.n(320L);
        setItemAnimator(jl5Var);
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
        il5 il5Var = this.W0;
        if (il5Var.d && (i2 = il5Var.e) != -1 && il5Var.f != null) {
            GroupCallMessagesController.getInstance(i2).unsubscribeFromCallMessages(il5Var.f.id, il5Var);
        }
        il5Var.e = i;
        il5Var.f = inputGroupCall;
        if (il5Var.d) {
            il5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(il5Var.f.id);
            il5Var.f();
            GroupCallMessagesController.getInstance(i).subscribeToCallMessages(il5Var.f.id, il5Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int measuredHeight = getMeasuredHeight() - this.d1;
        int M = cm.M(16.0f);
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
                    if (childAt instanceof dl5) {
                        dl5 dl5Var = (dl5) childAt;
                        if (dl5Var.getVisibility() == 0) {
                            float x2 = x - childAt.getX();
                            float y2 = y - childAt.getY();
                            bl5 bl5Var = dl5Var.x;
                            if (bl5Var == null) {
                                contains = false;
                            } else {
                                contains = bl5Var.c.contains(x2, y2);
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
        il5 il5Var = this.W0;
        il5Var.d = true;
        int i = il5Var.e;
        if (i != -1 && il5Var.f != null) {
            il5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(il5Var.f.id);
            il5Var.f();
            GroupCallMessagesController.getInstance(il5Var.e).subscribeToCallMessages(il5Var.f.id, il5Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        il5 il5Var = this.W0;
        il5Var.d = false;
        int i = il5Var.e;
        if (i != -1 && il5Var.f != null) {
            GroupCallMessagesController.getInstance(i).unsubscribeFromCallMessages(il5Var.f.id, il5Var);
        }
    }

    public void setBlurRoot(View view) {
        this.a1 = view;
    }

    public void setClickCellDelegate(al5 al5Var) {
        this.c1 = al5Var;
    }

    public void setDelegate(kl5 kl5Var) {
        this.b1 = kl5Var;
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
