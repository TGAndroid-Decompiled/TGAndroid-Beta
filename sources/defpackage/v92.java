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
public final class v92 extends o42 {
    public static final HashMap n0 = new HashMap();
    public h8c M;
    public ew N;
    public di6 O;
    public u92 P;
    public UndoView Q;
    public TextView R;
    public float S;
    public float T;
    public float U;
    public float V;
    public float W;
    public float a0;
    public s92 b0;
    public boolean c0;
    public ValueAnimator d0;
    public float e0;
    public Drawable f0;
    public ViewPropertyAnimator g0;
    public ChatAttachAlertPhotoLayout h0;
    public boolean i0;
    public int j0;
    public int k0;
    public boolean l0;
    public boolean m0;

    public static int c0(v92 v92Var) {
        return v92Var.getColumnWidth();
    }

    public static float d0(v92 v92Var) {
        return v92Var.getGroupHeightUnit();
    }

    public int getColumnWidth() {
        a52 a52Var = this.d;
        p00 p00Var = a52Var.i3;
        int i = p00Var.i - p00Var.h;
        if (i <= 0) {
            i = a52Var.j0 - (a52Var.w << 1);
        }
        return Math.max(1, i);
    }

    public float getGroupHeightUnit() {
        a52 a52Var = this.d;
        return Math.max(1, Math.max(a52Var.j0, a52Var.k0)) * 0.5f;
    }

    private Drawable getWallpaper() {
        wx1 wx1Var = this.d.C0;
        if (wx1Var != null) {
            return wx1Var.m();
        }
        return null;
    }

    private int getWallpaperTop() {
        int i;
        if (getWallpaper() == null) {
            return -1;
        }
        int currentItemTop = getCurrentItemTop();
        a52 a52Var = this.d;
        if (a52Var.m()) {
            i = 16;
        } else if (a52Var.o()) {
            i = 6;
        } else {
            i = 12;
        }
        if (currentItemTop < a52Var.N0()) {
            currentItemTop -= cn.M((1.0f - (currentItemTop / a52Var.N0())) * i);
        }
        return Math.max(0, currentItemTop);
    }

    private void setAnchor(int i) {
        if (i == Integer.MAX_VALUE) {
            this.k0 = Integer.MIN_VALUE;
            this.O.g1(0, 0);
            return;
        }
        if (i <= cn.M(7.0f)) {
            i = -2147483647;
        }
        this.k0 = i;
        requestLayout();
    }

    @Override
    public final void C() {
        a27 a27Var;
        this.b0 = null;
        UndoView undoView = this.Q;
        if (undoView != null) {
            undoView.d(0, false);
        }
        ArrayList arrayList = this.P.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((t92) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                s92 s92Var = (s92) obj2;
                if (s92Var.e && (a27Var = s92Var.b) != null) {
                    a27Var.R = false;
                }
            }
        }
    }

    @Override
    public final void D() {
        this.i0 = false;
        ViewPropertyAnimator viewPropertyAnimator = this.g0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93.j);
        this.g0 = interpolator;
        interpolator.start();
        if (getSelectedItemsCount() > 1) {
            f0();
        }
        this.P.i(this.h0, true);
    }

    @Override
    public final void J(int i) {
        try {
            this.d.s1.J(i);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        float f;
        int min;
        ew ewVar = this.N;
        this.l0 = true;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        a52 a52Var = this.d;
        layoutParams.topMargin = a52Var.N0();
        if (a52Var.l()) {
            i3 = (int) (i2 / 3.5f);
            this.j0 = i3;
        } else {
            i3 = (i2 / 5) << 1;
            this.j0 = i3;
        }
        int M = i3 - cn.M(52.0f);
        this.j0 = M;
        if (M < 0) {
            this.j0 = 0;
        }
        if (ewVar.getPaddingTop() != this.j0 || ewVar.getPaddingBottom() != this.f) {
            ewVar.y1(ewVar.getPaddingLeft(), this.j0, ewVar.getPaddingRight(), this.f);
            invalidate();
        }
        int i4 = this.k0;
        if (i4 != Integer.MIN_VALUE) {
            di6 di6Var = this.O;
            if (i4 == -2147483647) {
                min = -this.j0;
            } else {
                min = Math.min(0, (i4 - layoutParams.topMargin) - this.j0);
            }
            di6Var.g1(0, min);
        }
        TextView textView = this.R;
        if (a52Var.l()) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        textView.setTextSize(f);
        this.l0 = false;
    }

    @Override
    public final void O(int i) {
        a52 a52Var = this.d;
        if (i > 1) {
            a52Var.t2.S(0);
        } else {
            a52Var.t2.u(0);
        }
    }

    @Override
    public final void T(o42 o42Var) {
        u92 u92Var = this.P;
        this.i0 = true;
        if (o42Var instanceof ChatAttachAlertPhotoLayout) {
            this.h0 = (ChatAttachAlertPhotoLayout) o42Var;
            u92Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.h0;
            u92Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            u92Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            u92Var.c();
            u92Var.requestLayout();
            setAnchor(o42Var.getCurrentItemTop());
            postDelayed(new zq1(this, (byte) 27), 250L);
            u92Var.i(this.h0, false);
        } else {
            V();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.g0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(m93.f);
        this.g0 = interpolator;
        interpolator.start();
        this.d.E(true);
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public final boolean X() {
        return true;
    }

    @Override
    public final void b0(js jsVar) {
        jsVar.a(getWallpaperTop());
    }

    @Override
    public final void c(Editable editable) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.h0;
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
        a52 a52Var = this.d;
        if (a52Var.C0 == null || (wallpaper = getWallpaper()) == null) {
            return false;
        }
        int wallpaperTop = getWallpaperTop();
        canvas.save();
        canvas.clipRect(0, wallpaperTop, getWidth(), getHeight());
        wallpaper.setBounds(0, wallpaperTop, getWidth(), a52Var.k0 + wallpaperTop);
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
        a52 a52Var = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.A1.setIcon(2131232435);
            a52Var.s1.A1.setText(xo6.M0(2131753910, null));
            a52Var.s1.A1.setRightIcon(2131232074);
        }
    }

    public final void g0() {
        ArrayList arrayList = this.P.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((t92) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                s92 s92Var = (s92) obj2;
                RectF b = s92Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                s92Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = s92Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    s92Var.v.recycle();
                }
                s92Var.v = createBitmap;
                s92Var.w = 0.0f;
                s92Var.O.z.invalidate();
            }
        }
    }

    @Override
    public int getCurrentItemTop() {
        ew ewVar = this.N;
        if (ewVar.getChildCount() <= 0) {
            ewVar.setTopGlowOffset(ewVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = ewVar.getChildAt(0);
        eo9 eo9Var = (eo9) ewVar.J(childAt);
        int top = childAt.getTop();
        int M = cn.M(8.0f);
        if (top < cn.M(8.0f) || eo9Var == null || eo9Var.b() != 0) {
            top = M;
        }
        ewVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return cn.M(56.0f) + getListTopPadding();
    }

    @Override
    public v42 getHeaderSpec() {
        CharSequence charSequence;
        v42 headerSpec = super.getHeaderSpec();
        TextView textView = this.R;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        this.d.b0(headerSpec, true);
        return headerSpec;
    }

    @Override
    public RecyclerView getKeyboardList() {
        return this.N;
    }

    @Override
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    public float getPreviewScale() {
        if (!this.d.o()) {
            return 0.8f;
        }
        return 0.45f;
    }

    @Override
    public int getSelectedItemsCount() {
        p92 p92Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.P.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            t92 t92Var = (t92) arrayList2.get(i2);
            if (t92Var != null && (p92Var = t92Var.k) != null && (arrayList = (ArrayList) p92Var.f) != null) {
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
        u92 u92Var = this.P;
        super.onLayout(z, i, i2, i3, i4);
        if (this.k0 != Integer.MIN_VALUE && this.N.getChildCount() > 0) {
            this.k0 = Integer.MIN_VALUE;
        }
        boolean z2 = !this.d.o();
        if (this.m0 != z2) {
            this.m0 = z2;
            int size = u92Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                t92 t92Var = (t92) u92Var.b.get(i5);
                if (((ArrayList) t92Var.k.f).size() == 1) {
                    t92Var.b(t92Var.k, true);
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
        if (this.l0) {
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
