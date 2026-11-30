package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
public final class i62 extends k12 {
    public static final HashMap V = new HashMap();
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public f62 K;
    public boolean L;
    public ValueAnimator M;
    public float N;
    public Drawable O;
    public ViewPropertyAnimator P;
    public ChatAttachAlertPhotoLayout Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public kqb n;
    public fu r;
    public a66 s;
    public h62 w;
    public UndoView x;
    public TextView y;

    @Override
    public final void C(int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i62.C(int, int):void");
    }

    @Override
    public final void E(int i) {
        s12 s12Var = this.b;
        if (i > 1) {
            s12Var.X2.S(0);
        } else {
            s12Var.X2.u(0);
        }
    }

    @Override
    public final void H(k12 k12Var) {
        h62 h62Var = this.w;
        this.R = true;
        if (k12Var instanceof ChatAttachAlertPhotoLayout) {
            this.Q = (ChatAttachAlertPhotoLayout) k12Var;
            h62Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.Q;
            h62Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            h62Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            h62Var.c();
            h62Var.requestLayout();
            this.s.g1(0, 0);
            this.r.post(new gy1(this, k12Var, (byte) 21));
            postDelayed(new io1(this, (byte) 24), 250L);
            h62Var.i(this.Q, false);
        } else {
            J();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.P;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.y.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43.f);
        this.P = interpolator;
        interpolator.start();
    }

    @Override
    public final void J() {
        this.r.B0(0);
    }

    @Override
    public final boolean M() {
        return true;
    }

    public final void O() {
        ArrayList arrayList = this.w.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((g62) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                f62 f62Var = (f62) obj2;
                RectF b = f62Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                f62Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = f62Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    f62Var.v.recycle();
                }
                f62Var.v = createBitmap;
                f62Var.w = 0.0f;
                f62Var.O.z.invalidate();
            }
        }
    }

    @Override
    public final void a(Editable editable) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.Q;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.a(editable);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Drawable l;
        int i;
        av1 av1Var = this.b.s1;
        boolean z = false;
        if (av1Var != null && (l = av1Var.l()) != null) {
            int currentItemTop = getCurrentItemTop();
            if (gl.P1()) {
                i = 16;
            } else {
                Point point = gl.q;
                if (point.x > point.y) {
                    i = 6;
                } else {
                    i = 12;
                }
            }
            if (currentItemTop < a.getCurrentActionBarHeight()) {
                currentItemTop -= gl.M((1.0f - (currentItemTop / a.getCurrentActionBarHeight())) * i);
            }
            int max = Math.max(0, currentItemTop);
            canvas.save();
            canvas.clipRect(0, max, getWidth(), getHeight());
            l.setBounds(0, max, getWidth(), gl.q.y + max);
            l.draw(canvas);
            z = true;
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    @Override
    public int getCurrentItemTop() {
        fu fuVar = this.r;
        if (fuVar.getChildCount() <= 0) {
            fuVar.setTopGlowOffset(fuVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = fuVar.getChildAt(0);
        v89 v89Var = (v89) fuVar.H(childAt);
        int top = childAt.getTop();
        int M = gl.M(8.0f);
        if (top < gl.M(8.0f) || v89Var == null || v89Var.b() != 0) {
            top = M;
        }
        fuVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    public float getPreviewScale() {
        Point point = gl.q;
        if (point.y > point.x) {
            return 0.8f;
        }
        return 0.45f;
    }

    @Override
    public int getSelectedItemsCount() {
        c62 c62Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.w.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            g62 g62Var = (g62) arrayList2.get(i2);
            if (g62Var != null && (c62Var = g62Var.k) != null && (arrayList = (ArrayList) c62Var.f) != null) {
                i = arrayList.size() + i;
            }
        }
        return i;
    }

    @Override
    public final int j() {
        return 1;
    }

    @Override
    public final boolean k() {
        this.b.K1(false);
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        h62 h62Var = this.w;
        super.onLayout(z, i, i2, i3, i4);
        Point point = gl.q;
        if (point.y > point.x) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.U != z2) {
            this.U = z2;
            int size = h62Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                g62 g62Var = (g62) h62Var.b.get(i5);
                if (((ArrayList) g62Var.k.f).size() == 1) {
                    g62Var.b(g62Var.k, true);
                }
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void u() {
        rp6 rp6Var;
        this.K = null;
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, false);
        }
        ArrayList arrayList = this.w.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((g62) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                f62 f62Var = (f62) obj2;
                if (f62Var.e && (rp6Var = f62Var.b) != null) {
                    rp6Var.R = false;
                }
            }
        }
    }

    @Override
    public final void v() {
        s12 s12Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        this.R = false;
        ViewPropertyAnimator viewPropertyAnimator = this.P;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.y.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43.j);
        this.P = interpolator;
        interpolator.start();
        if (getSelectedItemsCount() > 1 && (chatAttachAlertPhotoLayout = (s12Var = this.b).d2) != null) {
            chatAttachAlertPhotoLayout.d1.setIcon(2131232428);
            s12Var.d2.d1.setText(sc6.M0(2131753942, null));
            s12Var.d2.d1.setRightIcon(2131232067);
        }
        this.w.i(this.Q, true);
    }

    @Override
    public final void x(int i) {
        try {
            this.b.d2.x(i);
        } catch (Exception unused) {
        }
    }
}
