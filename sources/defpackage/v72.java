package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
public final class v72 extends p22 {
    public static final HashMap k0 = new HashMap();
    public cyb J;
    public cv K;
    public qb6 L;
    public u72 M;
    public UndoView N;
    public TextView O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public s72 V;
    public boolean W;
    public ValueAnimator a0;
    public float b0;
    public Drawable c0;
    public ViewPropertyAnimator d0;
    public ChatAttachAlertPhotoLayout e0;
    public boolean f0;
    public int g0;
    public int h0;
    public boolean i0;
    public boolean j0;

    public static int d0(v72 v72Var) {
        return v72Var.getColumnWidth();
    }

    public static float e0(v72 v72Var) {
        return v72Var.getGroupHeightUnit();
    }

    public int getColumnWidth() {
        b32 b32Var = this.d;
        iz izVar = b32Var.f3;
        int i = izVar.i - izVar.h;
        if (i <= 0) {
            i = b32Var.g0 - (b32Var.w << 1);
        }
        return Math.max(1, i);
    }

    public float getGroupHeightUnit() {
        b32 b32Var = this.d;
        return Math.max(1, Math.max(b32Var.g0, b32Var.h0)) * 0.5f;
    }

    private Drawable getWallpaper() {
        ew1 ew1Var = this.d.z0;
        if (ew1Var != null) {
            return ew1Var.m();
        }
        return null;
    }

    private int getWallpaperTop() {
        int i;
        if (getWallpaper() == null) {
            return -1;
        }
        int currentItemTop = getCurrentItemTop();
        b32 b32Var = this.d;
        if (b32Var.m()) {
            i = 16;
        } else if (b32Var.o()) {
            i = 6;
        } else {
            i = 12;
        }
        if (currentItemTop < b32Var.N0()) {
            currentItemTop -= bm.M((1.0f - (currentItemTop / b32Var.N0())) * i);
        }
        return Math.max(0, currentItemTop);
    }

    private void setAnchor(int i) {
        if (i == Integer.MAX_VALUE) {
            this.h0 = Integer.MIN_VALUE;
            this.L.g1(0, 0);
            return;
        }
        if (i <= bm.M(7.0f)) {
            i = -2147483647;
        }
        this.h0 = i;
        requestLayout();
    }

    @Override
    public final void C() {
        wu6 wu6Var;
        this.V = null;
        UndoView undoView = this.N;
        if (undoView != null) {
            undoView.d(0, false);
        }
        ArrayList arrayList = this.M.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((t72) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                s72 s72Var = (s72) obj2;
                if (s72Var.e && (wu6Var = s72Var.b) != null) {
                    wu6Var.R = false;
                }
            }
        }
    }

    @Override
    public final void D() {
        this.f0 = false;
        ViewPropertyAnimator viewPropertyAnimator = this.d0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73.j);
        this.d0 = interpolator;
        interpolator.start();
        if (getSelectedItemsCount() > 1) {
            g0();
        }
        this.M.i(this.e0, true);
    }

    @Override
    public final void K(int i) {
        try {
            this.d.p1.K(i);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void O(int i, int i2) {
        int i3;
        float f;
        int min;
        cv cvVar = this.K;
        this.i0 = true;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        b32 b32Var = this.d;
        layoutParams.topMargin = b32Var.N0();
        if (b32Var.l()) {
            i3 = (int) (i2 / 3.5f);
            this.g0 = i3;
        } else {
            i3 = (i2 / 5) << 1;
            this.g0 = i3;
        }
        int M = i3 - bm.M(52.0f);
        this.g0 = M;
        if (M < 0) {
            this.g0 = 0;
        }
        if (cvVar.getPaddingTop() != this.g0 || cvVar.getPaddingBottom() != this.f) {
            cvVar.x1(cvVar.getPaddingLeft(), this.g0, cvVar.getPaddingRight(), this.f);
            invalidate();
        }
        int i4 = this.h0;
        if (i4 != Integer.MIN_VALUE) {
            qb6 qb6Var = this.L;
            if (i4 == -2147483647) {
                min = -this.g0;
            } else {
                min = Math.min(0, (i4 - layoutParams.topMargin) - this.g0);
            }
            qb6Var.g1(0, min);
        }
        TextView textView = this.O;
        if (b32Var.l()) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        textView.setTextSize(f);
        this.i0 = false;
    }

    @Override
    public final void Q(int i) {
        b32 b32Var = this.d;
        if (i > 1) {
            b32Var.q2.S(0);
        } else {
            b32Var.q2.u(0);
        }
    }

    @Override
    public final void U(p22 p22Var) {
        u72 u72Var = this.M;
        this.f0 = true;
        if (p22Var instanceof ChatAttachAlertPhotoLayout) {
            this.e0 = (ChatAttachAlertPhotoLayout) p22Var;
            u72Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e0;
            u72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            u72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            u72Var.c();
            u72Var.requestLayout();
            setAnchor(p22Var.getCurrentItemTop());
            postDelayed(new hp1(this, (byte) 26), 250L);
            u72Var.i(this.e0, false);
        } else {
            W();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.d0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73.f);
        this.d0 = interpolator;
        interpolator.start();
        this.d.F(true);
    }

    @Override
    public final void W() {
        this.K.D0(0);
    }

    @Override
    public final boolean Y() {
        return true;
    }

    @Override
    public final void c(Editable editable) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e0;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.c(editable);
        }
    }

    @Override
    public final void c0(ir irVar) {
        irVar.a(getWallpaperTop());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean f0 = f0(canvas);
        super.dispatchDraw(canvas);
        if (f0) {
            canvas.restore();
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        boolean f0 = f0(canvas);
        super.f(canvas, rectF);
        if (f0) {
            canvas.restore();
        }
    }

    public final boolean f0(Canvas canvas) {
        Drawable wallpaper;
        b32 b32Var = this.d;
        if (b32Var.z0 == null || (wallpaper = getWallpaper()) == null) {
            return false;
        }
        int wallpaperTop = getWallpaperTop();
        canvas.save();
        canvas.clipRect(0, wallpaperTop, getWidth(), getHeight());
        wallpaper.setBounds(0, wallpaperTop, getWidth(), b32Var.h0 + wallpaperTop);
        wallpaper.draw(canvas);
        return true;
    }

    public final void g0() {
        b32 b32Var = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.D1.setIcon(2131232430);
            b32Var.p1.D1.setText(ki6.M0(2131753942, null));
            b32Var.p1.D1.setRightIcon(2131232069);
        }
    }

    @Override
    public int getCurrentItemTop() {
        cv cvVar = this.K;
        if (cvVar.getChildCount() <= 0) {
            cvVar.setTopGlowOffset(cvVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = cvVar.getChildAt(0);
        qf9 qf9Var = (qf9) cvVar.I(childAt);
        int top = childAt.getTop();
        int M = bm.M(8.0f);
        if (top < bm.M(8.0f) || qf9Var == null || qf9Var.b() != 0) {
            top = M;
        }
        cvVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override
    public w22 getHeaderSpec() {
        CharSequence charSequence;
        w22 headerSpec = super.getHeaderSpec();
        TextView textView = this.O;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        this.d.c0(headerSpec, true);
        return headerSpec;
    }

    @Override
    public RecyclerView getKeyboardList() {
        return this.K;
    }

    @Override
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    public float getPreviewScale() {
        if (!this.d.o()) {
            return 0.8f;
        }
        return 0.45f;
    }

    @Override
    public int getSelectedItemsCount() {
        p72 p72Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.M.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            t72 t72Var = (t72) arrayList2.get(i2);
            if (t72Var != null && (p72Var = t72Var.k) != null && (arrayList = (ArrayList) p72Var.f) != null) {
                i = arrayList.size() + i;
            }
        }
        return i;
    }

    public final void h0() {
        ArrayList arrayList = this.M.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((t72) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                s72 s72Var = (s72) obj2;
                RectF b = s72Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                s72Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = s72Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    s72Var.v.recycle();
                }
                s72Var.v = createBitmap;
                s72Var.w = 0.0f;
                s72Var.O.z.invalidate();
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        u72 u72Var = this.M;
        super.onLayout(z, i, i2, i3, i4);
        if (this.h0 != Integer.MIN_VALUE && this.K.getChildCount() > 0) {
            this.h0 = Integer.MIN_VALUE;
        }
        boolean z2 = !this.d.o();
        if (this.j0 != z2) {
            this.j0 = z2;
            int size = u72Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                t72 t72Var = (t72) u72Var.b.get(i5);
                if (((ArrayList) t72Var.k.f).size() == 1) {
                    t72Var.b(t72Var.k, true);
                }
            }
        }
    }

    @Override
    public final int r() {
        return 1;
    }

    @Override
    public final void requestLayout() {
        if (this.i0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        this.d.s1(false);
        return true;
    }
}
