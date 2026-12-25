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
public final class t92 extends m42 {
    public static final HashMap n0 = new HashMap();
    public z6c M;
    public ew N;
    public bi6 O;
    public s92 P;
    public UndoView Q;
    public TextView R;
    public float S;
    public float T;
    public float U;
    public float V;
    public float W;
    public float a0;
    public q92 b0;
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

    public static int c0(t92 t92Var) {
        return t92Var.getColumnWidth();
    }

    public static float d0(t92 t92Var) {
        return t92Var.getGroupHeightUnit();
    }

    public int getColumnWidth() {
        y42 y42Var = this.d;
        p00 p00Var = y42Var.i3;
        int i = p00Var.i - p00Var.h;
        if (i <= 0) {
            i = y42Var.j0 - (y42Var.w << 1);
        }
        return Math.max(1, i);
    }

    public float getGroupHeightUnit() {
        y42 y42Var = this.d;
        return Math.max(1, Math.max(y42Var.j0, y42Var.k0)) * 0.5f;
    }

    private Drawable getWallpaper() {
        ux1 ux1Var = this.d.C0;
        if (ux1Var != null) {
            return ux1Var.m();
        }
        return null;
    }

    private int getWallpaperTop() {
        int i;
        if (getWallpaper() == null) {
            return -1;
        }
        int currentItemTop = getCurrentItemTop();
        y42 y42Var = this.d;
        if (y42Var.m()) {
            i = 16;
        } else if (y42Var.o()) {
            i = 6;
        } else {
            i = 12;
        }
        if (currentItemTop < y42Var.N0()) {
            currentItemTop -= cn.M((1.0f - (currentItemTop / y42Var.N0())) * i);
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
        l17 l17Var;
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
            ArrayList arrayList2 = ((r92) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                q92 q92Var = (q92) obj2;
                if (q92Var.e && (l17Var = q92Var.b) != null) {
                    l17Var.R = false;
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
        ViewPropertyAnimator interpolator = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93.j);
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
        y42 y42Var = this.d;
        layoutParams.topMargin = y42Var.N0();
        if (y42Var.l()) {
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
            bi6 bi6Var = this.O;
            if (i4 == -2147483647) {
                min = -this.j0;
            } else {
                min = Math.min(0, (i4 - layoutParams.topMargin) - this.j0);
            }
            bi6Var.g1(0, min);
        }
        TextView textView = this.R;
        if (y42Var.l()) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        textView.setTextSize(f);
        this.l0 = false;
    }

    @Override
    public final void O(int i) {
        y42 y42Var = this.d;
        if (i > 1) {
            y42Var.t2.S(0);
        } else {
            y42Var.t2.u(0);
        }
    }

    @Override
    public final void T(m42 m42Var) {
        s92 s92Var = this.P;
        this.i0 = true;
        if (m42Var instanceof ChatAttachAlertPhotoLayout) {
            this.h0 = (ChatAttachAlertPhotoLayout) m42Var;
            s92Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.h0;
            s92Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            s92Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            s92Var.c();
            s92Var.requestLayout();
            setAnchor(m42Var.getCurrentItemTop());
            postDelayed(new xq1(this, (byte) 28), 250L);
            s92Var.i(this.h0, false);
        } else {
            V();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.g0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(k93.f);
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
        y42 y42Var = this.d;
        if (y42Var.C0 == null || (wallpaper = getWallpaper()) == null) {
            return false;
        }
        int wallpaperTop = getWallpaperTop();
        canvas.save();
        canvas.clipRect(0, wallpaperTop, getWidth(), getHeight());
        wallpaper.setBounds(0, wallpaperTop, getWidth(), y42Var.k0 + wallpaperTop);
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
        y42 y42Var = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.A1.setIcon(2131232435);
            y42Var.s1.A1.setText(uo6.M0(2131753910, null));
            y42Var.s1.A1.setRightIcon(2131232074);
        }
    }

    public final void g0() {
        ArrayList arrayList = this.P.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((r92) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                q92 q92Var = (q92) obj2;
                RectF b = q92Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                q92Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = q92Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    q92Var.v.recycle();
                }
                q92Var.v = createBitmap;
                q92Var.w = 0.0f;
                q92Var.O.z.invalidate();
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
        en9 en9Var = (en9) ewVar.J(childAt);
        int top = childAt.getTop();
        int M = cn.M(8.0f);
        if (top < cn.M(8.0f) || en9Var == null || en9Var.b() != 0) {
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
    public t42 getHeaderSpec() {
        CharSequence charSequence;
        t42 headerSpec = super.getHeaderSpec();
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
        n92 n92Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.P.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            r92 r92Var = (r92) arrayList2.get(i2);
            if (r92Var != null && (n92Var = r92Var.k) != null && (arrayList = (ArrayList) n92Var.f) != null) {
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
        s92 s92Var = this.P;
        super.onLayout(z, i, i2, i3, i4);
        if (this.k0 != Integer.MIN_VALUE && this.N.getChildCount() > 0) {
            this.k0 = Integer.MIN_VALUE;
        }
        boolean z2 = !this.d.o();
        if (this.m0 != z2) {
            this.m0 = z2;
            int size = s92Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                r92 r92Var = (r92) s92Var.b.get(i5);
                if (((ArrayList) r92Var.k.f).size() == 1) {
                    r92Var.b(r92Var.k, true);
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
