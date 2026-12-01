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
public final class c72 extends x12 {
    public static final HashMap k0 = new HashMap();
    public atb J;
    public eu K;
    public a86 L;
    public b72 M;
    public UndoView N;
    public TextView O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public z62 V;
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

    public static int c0(c72 c72Var) {
        return c72Var.getColumnWidth();
    }

    public static float d0(c72 c72Var) {
        return c72Var.getGroupHeightUnit();
    }

    public int getColumnWidth() {
        j22 j22Var = this.d;
        ky kyVar = j22Var.f3;
        int i = kyVar.i - kyVar.h;
        if (i <= 0) {
            i = j22Var.g0 - (j22Var.w << 1);
        }
        return Math.max(1, i);
    }

    public float getGroupHeightUnit() {
        j22 j22Var = this.d;
        return Math.max(1, Math.max(j22Var.g0, j22Var.h0)) * 0.5f;
    }

    private Drawable getWallpaper() {
        mv1 mv1Var = this.d.z0;
        if (mv1Var != null) {
            return mv1Var.l();
        }
        return null;
    }

    private int getWallpaperTop() {
        int i;
        if (getWallpaper() == null) {
            return -1;
        }
        int currentItemTop = getCurrentItemTop();
        j22 j22Var = this.d;
        if (j22Var.m()) {
            i = 16;
        } else if (j22Var.o()) {
            i = 6;
        } else {
            i = 12;
        }
        if (currentItemTop < j22Var.N0()) {
            currentItemTop -= gl.M((1.0f - (currentItemTop / j22Var.N0())) * i);
        }
        return Math.max(0, currentItemTop);
    }

    private void setAnchor(int i) {
        if (i == Integer.MAX_VALUE) {
            this.h0 = Integer.MIN_VALUE;
            this.L.g1(0, 0);
            return;
        }
        if (i <= gl.M(7.0f)) {
            i = -2147483647;
        }
        this.h0 = i;
        requestLayout();
    }

    @Override
    public final void B() {
        rr6 rr6Var;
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
            ArrayList arrayList2 = ((a72) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                z62 z62Var = (z62) obj2;
                if (z62Var.e && (rr6Var = z62Var.b) != null) {
                    rr6Var.R = false;
                }
            }
        }
    }

    @Override
    public final void C() {
        this.f0 = false;
        ViewPropertyAnimator viewPropertyAnimator = this.d0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53.j);
        this.d0 = interpolator;
        interpolator.start();
        if (getSelectedItemsCount() > 1) {
            f0();
        }
        this.M.i(this.e0, true);
    }

    @Override
    public final void J(int i) {
        try {
            this.d.p1.J(i);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        float f;
        int min;
        eu euVar = this.K;
        this.i0 = true;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        j22 j22Var = this.d;
        layoutParams.topMargin = j22Var.N0();
        if (j22Var.l()) {
            i3 = (int) (i2 / 3.5f);
            this.g0 = i3;
        } else {
            i3 = (i2 / 5) << 1;
            this.g0 = i3;
        }
        int M = i3 - gl.M(52.0f);
        this.g0 = M;
        if (M < 0) {
            this.g0 = 0;
        }
        if (euVar.getPaddingTop() != this.g0 || euVar.getPaddingBottom() != this.f) {
            euVar.w1(euVar.getPaddingLeft(), this.g0, euVar.getPaddingRight(), this.f);
            invalidate();
        }
        int i4 = this.h0;
        if (i4 != Integer.MIN_VALUE) {
            a86 a86Var = this.L;
            if (i4 == -2147483647) {
                min = -this.g0;
            } else {
                min = Math.min(0, (i4 - layoutParams.topMargin) - this.g0);
            }
            a86Var.g1(0, min);
        }
        TextView textView = this.O;
        if (j22Var.l()) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        textView.setTextSize(f);
        this.i0 = false;
    }

    @Override
    public final void P(int i) {
        j22 j22Var = this.d;
        if (i > 1) {
            j22Var.q2.S(0);
        } else {
            j22Var.q2.u(0);
        }
    }

    @Override
    public final void T(x12 x12Var) {
        b72 b72Var = this.M;
        this.f0 = true;
        if (x12Var instanceof ChatAttachAlertPhotoLayout) {
            this.e0 = (ChatAttachAlertPhotoLayout) x12Var;
            b72Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e0;
            b72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            b72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            b72Var.c();
            b72Var.requestLayout();
            setAnchor(x12Var.getCurrentItemTop());
            postDelayed(new no1(this, (byte) 26), 250L);
            b72Var.i(this.e0, false);
        } else {
            V();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.d0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53.f);
        this.d0 = interpolator;
        interpolator.start();
        this.d.F(true);
    }

    @Override
    public final void V() {
        this.K.C0(0);
    }

    @Override
    public final boolean X() {
        return true;
    }

    @Override
    public final void b0(hq hqVar) {
        hqVar.a(getWallpaperTop());
    }

    @Override
    public final void c(Editable editable) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e0;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.c(editable);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e0 = e0(canvas);
        super.dispatchDraw(canvas);
        if (e0) {
            canvas.restore();
        }
    }

    public final boolean e0(Canvas canvas) {
        Drawable wallpaper;
        j22 j22Var = this.d;
        if (j22Var.z0 == null || (wallpaper = getWallpaper()) == null) {
            return false;
        }
        int wallpaperTop = getWallpaperTop();
        canvas.save();
        canvas.clipRect(0, wallpaperTop, getWidth(), getHeight());
        wallpaper.setBounds(0, wallpaperTop, getWidth(), j22Var.h0 + wallpaperTop);
        wallpaper.draw(canvas);
        return true;
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        boolean e0 = e0(canvas);
        super.f(canvas, rectF);
        if (e0) {
            canvas.restore();
        }
    }

    public final void f0() {
        j22 j22Var = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.r1.setIcon(2131232428);
            j22Var.p1.r1.setText(ue6.M0(2131753942, null));
            j22Var.p1.r1.setRightIcon(2131232067);
        }
    }

    public final void g0() {
        ArrayList arrayList = this.M.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((a72) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                z62 z62Var = (z62) obj2;
                RectF b = z62Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                z62Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = z62Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    z62Var.v.recycle();
                }
                z62Var.v = createBitmap;
                z62Var.w = 0.0f;
                z62Var.O.z.invalidate();
            }
        }
    }

    @Override
    public int getCurrentItemTop() {
        eu euVar = this.K;
        if (euVar.getChildCount() <= 0) {
            euVar.setTopGlowOffset(euVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = euVar.getChildAt(0);
        eb9 eb9Var = (eb9) euVar.H(childAt);
        int top = childAt.getTop();
        int M = gl.M(8.0f);
        if (top < gl.M(8.0f) || eb9Var == null || eb9Var.b() != 0) {
            top = M;
        }
        euVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override
    public e22 getHeaderSpec() {
        CharSequence charSequence;
        e22 headerSpec = super.getHeaderSpec();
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
        w62 w62Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.M.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            a72 a72Var = (a72) arrayList2.get(i2);
            if (a72Var != null && (w62Var = a72Var.k) != null && (arrayList = (ArrayList) w62Var.f) != null) {
                i = arrayList.size() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        b72 b72Var = this.M;
        super.onLayout(z, i, i2, i3, i4);
        if (this.h0 != Integer.MIN_VALUE && this.K.getChildCount() > 0) {
            this.h0 = Integer.MIN_VALUE;
        }
        boolean z2 = !this.d.o();
        if (this.j0 != z2) {
            this.j0 = z2;
            int size = b72Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                a72 a72Var = (a72) b72Var.b.get(i5);
                if (((ArrayList) a72Var.k.f).size() == 1) {
                    a72Var.b(a72Var.k, true);
                }
            }
        }
    }

    @Override
    public final int q() {
        return 1;
    }

    @Override
    public final boolean r() {
        this.d.s1(false);
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.i0) {
            return;
        }
        super.requestLayout();
    }
}
