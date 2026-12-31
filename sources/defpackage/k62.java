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
public final class k62 extends g12 {
    public static final HashMap n0 = new HashMap();
    public wue M;
    public pv N;
    public l86 O;
    public j62 P;
    public UndoView Q;
    public TextView R;
    public float S;
    public float T;
    public float U;
    public float V;
    public float W;
    public float a0;
    public h62 b0;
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

    public static int c0(k62 k62Var) {
        return k62Var.getColumnWidth();
    }

    public static float d0(k62 k62Var) {
        return k62Var.getGroupHeightUnit();
    }

    public int getColumnWidth() {
        s12 s12Var = this.d;
        uz uzVar = s12Var.i3;
        int i = uzVar.i - uzVar.h;
        if (i <= 0) {
            i = s12Var.j0 - (s12Var.w << 1);
        }
        return Math.max(1, i);
    }

    public float getGroupHeightUnit() {
        s12 s12Var = this.d;
        return Math.max(1, Math.max(s12Var.j0, s12Var.k0)) * 0.5f;
    }

    private Drawable getWallpaper() {
        uu1 uu1Var = this.d.C0;
        if (uu1Var != null) {
            return uu1Var.m();
        }
        return null;
    }

    private int getWallpaperTop() {
        int i;
        if (getWallpaper() == null) {
            return -1;
        }
        int currentItemTop = getCurrentItemTop();
        s12 s12Var = this.d;
        if (s12Var.m()) {
            i = 16;
        } else if (s12Var.o()) {
            i = 6;
        } else {
            i = 12;
        }
        if (currentItemTop < s12Var.N0()) {
            currentItemTop -= pm.M((1.0f - (currentItemTop / s12Var.N0())) * i);
        }
        return Math.max(0, currentItemTop);
    }

    private void setAnchor(int i) {
        if (i == Integer.MAX_VALUE) {
            this.k0 = Integer.MIN_VALUE;
            this.O.g1(0, 0);
            return;
        }
        if (i <= pm.M(7.0f)) {
            i = -2147483647;
        }
        this.k0 = i;
        requestLayout();
    }

    @Override
    public final void B() {
        ds6 ds6Var;
        this.b0 = null;
        UndoView undoView = this.Q;
        if (undoView != null) {
            undoView.d(false, 0);
        }
        ArrayList arrayList = this.P.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((i62) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                h62 h62Var = (h62) obj2;
                if (h62Var.e && (ds6Var = h62Var.b) != null) {
                    ds6Var.R = false;
                }
            }
        }
    }

    @Override
    public final void C() {
        this.i0 = false;
        ViewPropertyAnimator viewPropertyAnimator = this.g0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43.j);
        this.g0 = interpolator;
        interpolator.start();
        if (getSelectedItemsCount() > 1) {
            f0();
        }
        this.P.i(this.h0, true);
    }

    @Override
    public final void I(int i) {
        try {
            this.d.s1.I(i);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void L(int i, int i2) {
        int i3;
        float f;
        int min;
        pv pvVar = this.N;
        this.l0 = true;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        s12 s12Var = this.d;
        layoutParams.topMargin = s12Var.N0();
        if (s12Var.l()) {
            i3 = (int) (i2 / 3.5f);
            this.j0 = i3;
        } else {
            i3 = (i2 / 5) << 1;
            this.j0 = i3;
        }
        int M = i3 - pm.M(52.0f);
        this.j0 = M;
        if (M < 0) {
            this.j0 = 0;
        }
        if (pvVar.getPaddingTop() != this.j0 || pvVar.getPaddingBottom() != this.f) {
            pvVar.y1(pvVar.getPaddingLeft(), this.j0, pvVar.getPaddingRight(), this.f);
            invalidate();
        }
        int i4 = this.k0;
        if (i4 != Integer.MIN_VALUE) {
            l86 l86Var = this.O;
            if (i4 == -2147483647) {
                min = -this.j0;
            } else {
                min = Math.min(0, (i4 - layoutParams.topMargin) - this.j0);
            }
            l86Var.g1(0, min);
        }
        TextView textView = this.R;
        if (s12Var.l()) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        textView.setTextSize(f);
        this.l0 = false;
    }

    @Override
    public final void N(int i) {
        s12 s12Var = this.d;
        if (i > 1) {
            s12Var.t2.T(0);
        } else {
            s12Var.t2.u(0);
        }
    }

    @Override
    public final void T(g12 g12Var) {
        j62 j62Var = this.P;
        this.i0 = true;
        if (g12Var instanceof ChatAttachAlertPhotoLayout) {
            this.h0 = (ChatAttachAlertPhotoLayout) g12Var;
            j62Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.h0;
            j62Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            j62Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            j62Var.c();
            j62Var.requestLayout();
            setAnchor(g12Var.getCurrentItemTop());
            postDelayed(new ro1(this, (byte) 28), 250L);
            j62Var.i(this.h0, false);
        } else {
            V();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.g0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43.f);
        this.g0 = interpolator;
        interpolator.start();
        this.d.D(true);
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
    public final void b0(wr wrVar) {
        wrVar.a(getWallpaperTop());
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
        s12 s12Var = this.d;
        if (s12Var.C0 == null || (wallpaper = getWallpaper()) == null) {
            return false;
        }
        int wallpaperTop = getWallpaperTop();
        canvas.save();
        canvas.clipRect(0, wallpaperTop, getWidth(), getHeight());
        wallpaper.setBounds(0, wallpaperTop, getWidth(), s12Var.k0 + wallpaperTop);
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
        s12 s12Var = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.A1.setIcon(2131232435);
            s12Var.s1.A1.setText(rf6.M0(2131753910, null));
            s12Var.s1.A1.setRightIcon(2131232074);
        }
    }

    public final void g0() {
        ArrayList arrayList = this.P.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((i62) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                h62 h62Var = (h62) obj2;
                RectF b = h62Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                h62Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = h62Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    h62Var.v.recycle();
                }
                h62Var.v = createBitmap;
                h62Var.w = 0.0f;
                h62Var.O.z.invalidate();
            }
        }
    }

    @Override
    public int getCurrentItemTop() {
        pv pvVar = this.N;
        if (pvVar.getChildCount() <= 0) {
            pvVar.setTopGlowOffset(pvVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = pvVar.getChildAt(0);
        bb9 bb9Var = (bb9) pvVar.J(childAt);
        int top = childAt.getTop();
        int M = pm.M(8.0f);
        if (top < pm.M(8.0f) || bb9Var == null || bb9Var.b() != 0) {
            top = M;
        }
        pvVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return pm.M(56.0f) + getListTopPadding();
    }

    @Override
    public n12 getHeaderSpec() {
        CharSequence charSequence;
        n12 headerSpec = super.getHeaderSpec();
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
        e62 e62Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.P.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i62 i62Var = (i62) arrayList2.get(i2);
            if (i62Var != null && (e62Var = i62Var.k) != null && (arrayList = (ArrayList) e62Var.f) != null) {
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
        j62 j62Var = this.P;
        super.onLayout(z, i, i2, i3, i4);
        if (this.k0 != Integer.MIN_VALUE && this.N.getChildCount() > 0) {
            this.k0 = Integer.MIN_VALUE;
        }
        boolean z2 = !this.d.o();
        if (this.m0 != z2) {
            this.m0 = z2;
            int size = j62Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                i62 i62Var = (i62) j62Var.b.get(i5);
                if (((ArrayList) i62Var.k.f).size() == 1) {
                    i62Var.b(i62Var.k, true);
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
