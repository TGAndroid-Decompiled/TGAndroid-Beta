package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.mediarouter.app.OverlayListView;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
public final class o77 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final boolean a;
    public final w77 b;

    public o77(w77 w77Var, boolean z) {
        this.b = w77Var;
        this.a = z;
    }

    @Override
    public final void onGlobalLayout() {
        int i;
        int i2;
        boolean z;
        boolean z2;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        ImageView.ScaleType scaleType;
        w77 w77Var = this.b;
        w77Var.N.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (w77Var.z0) {
            w77Var.A0 = true;
            return;
        }
        e97 e97Var = w77Var.r;
        int i3 = w77Var.U.getLayoutParams().height;
        w77.o(-1, w77Var.U);
        w77Var.u(w77Var.h());
        View decorView = w77Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(w77Var.getWindow().getAttributes().width, 1073741824), 0);
        w77.o(i3, w77Var.U);
        if ((w77Var.O.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) w77Var.O.getDrawable()).getBitmap()) != null) {
            i = w77Var.k(bitmap.getWidth(), bitmap.getHeight());
            ImageView imageView = w77Var.O;
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            imageView.setScaleType(scaleType);
        } else {
            i = 0;
        }
        int l = w77Var.l(w77Var.h());
        int size = w77Var.a0.size();
        if (w77Var.n()) {
            i2 = DesugarCollections.unmodifiableList(e97Var.v).size() * w77Var.i0;
        } else {
            i2 = 0;
        }
        if (size > 0) {
            i2 += w77Var.k0;
        }
        int min = Math.min(i2, w77Var.j0);
        if (!w77Var.y0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (w77Var.M.getMeasuredHeight() - w77Var.N.getMeasuredHeight());
        if (i > 0 && max <= height) {
            w77Var.O.setVisibility(0);
            w77.o(i, w77Var.O);
        } else {
            if (w77Var.U.getMeasuredHeight() + w77Var.Y.getLayoutParams().height >= w77Var.N.getMeasuredHeight()) {
                w77Var.O.setVisibility(8);
            }
            max = min + l;
            i = 0;
        }
        if (w77Var.h() && max <= height) {
            w77Var.V.setVisibility(0);
        } else {
            w77Var.V.setVisibility(8);
        }
        if (w77Var.V.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        w77Var.u(z);
        if (w77Var.V.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int l2 = w77Var.l(z2);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        w77Var.U.clearAnimation();
        w77Var.Y.clearAnimation();
        w77Var.N.clearAnimation();
        LinearLayout linearLayout = w77Var.U;
        boolean z3 = this.a;
        if (z3) {
            w77Var.f(l2, linearLayout);
            w77Var.f(min, w77Var.Y);
            w77Var.f(height, w77Var.N);
        } else {
            w77.o(l2, linearLayout);
            w77.o(min, w77Var.Y);
            w77.o(height, w77Var.N);
        }
        w77.o(rect.height(), w77Var.L);
        List unmodifiableList = DesugarCollections.unmodifiableList(e97Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = w77Var.a0;
        if (isEmpty) {
            arrayList.clear();
            w77Var.Z.notifyDataSetChanged();
        } else if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            w77Var.Z.notifyDataSetChanged();
        } else {
            if (z3) {
                OverlayListView overlayListView = w77Var.Y;
                v77 v77Var = w77Var.Z;
                hashMap = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i4 = 0; i4 < overlayListView.getChildCount(); i4++) {
                    Object item = v77Var.getItem(firstVisiblePosition + i4);
                    View childAt = overlayListView.getChildAt(i4);
                    hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                hashMap = null;
            }
            if (z3) {
                Context context = w77Var.s;
                OverlayListView overlayListView2 = w77Var.Y;
                v77 v77Var2 = w77Var.Z;
                hashMap2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i5 = 0; i5 < overlayListView2.getChildCount(); i5++) {
                    Object item2 = v77Var2.getItem(firstVisiblePosition2 + i5);
                    View childAt2 = overlayListView2.getChildAt(i5);
                    Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(createBitmap));
                    hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
                }
            } else {
                hashMap2 = null;
            }
            ArrayList arrayList2 = w77Var.a0;
            HashSet hashSet = new HashSet(unmodifiableList);
            hashSet.removeAll(arrayList2);
            w77Var.b0 = hashSet;
            HashSet hashSet2 = new HashSet(w77Var.a0);
            hashSet2.removeAll(unmodifiableList);
            w77Var.c0 = hashSet2;
            w77Var.a0.addAll(0, w77Var.b0);
            w77Var.a0.removeAll(w77Var.c0);
            w77Var.Z.notifyDataSetChanged();
            if (z3 && w77Var.y0) {
                if (w77Var.c0.size() + w77Var.b0.size() > 0) {
                    w77Var.Y.setEnabled(false);
                    w77Var.Y.requestLayout();
                    w77Var.z0 = true;
                    w77Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new q77(w77Var, hashMap, hashMap2));
                    return;
                }
            }
            w77Var.b0 = null;
            w77Var.c0 = null;
        }
    }
}
