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
public final class s67 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final boolean a;
    public final a77 b;

    public s67(a77 a77Var, boolean z) {
        this.b = a77Var;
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
        a77 a77Var = this.b;
        a77Var.N.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (a77Var.z0) {
            a77Var.A0 = true;
            return;
        }
        h87 h87Var = a77Var.r;
        int i3 = a77Var.U.getLayoutParams().height;
        a77.o(-1, a77Var.U);
        a77Var.u(a77Var.h());
        View decorView = a77Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(a77Var.getWindow().getAttributes().width, 1073741824), 0);
        a77.o(i3, a77Var.U);
        if ((a77Var.O.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) a77Var.O.getDrawable()).getBitmap()) != null) {
            i = a77Var.k(bitmap.getWidth(), bitmap.getHeight());
            ImageView imageView = a77Var.O;
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            imageView.setScaleType(scaleType);
        } else {
            i = 0;
        }
        int l = a77Var.l(a77Var.h());
        int size = a77Var.a0.size();
        if (a77Var.n()) {
            i2 = DesugarCollections.unmodifiableList(h87Var.v).size() * a77Var.i0;
        } else {
            i2 = 0;
        }
        if (size > 0) {
            i2 += a77Var.k0;
        }
        int min = Math.min(i2, a77Var.j0);
        if (!a77Var.y0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (a77Var.M.getMeasuredHeight() - a77Var.N.getMeasuredHeight());
        if (i > 0 && max <= height) {
            a77Var.O.setVisibility(0);
            a77.o(i, a77Var.O);
        } else {
            if (a77Var.U.getMeasuredHeight() + a77Var.Y.getLayoutParams().height >= a77Var.N.getMeasuredHeight()) {
                a77Var.O.setVisibility(8);
            }
            max = min + l;
            i = 0;
        }
        if (a77Var.h() && max <= height) {
            a77Var.V.setVisibility(0);
        } else {
            a77Var.V.setVisibility(8);
        }
        if (a77Var.V.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        a77Var.u(z);
        if (a77Var.V.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int l2 = a77Var.l(z2);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        a77Var.U.clearAnimation();
        a77Var.Y.clearAnimation();
        a77Var.N.clearAnimation();
        LinearLayout linearLayout = a77Var.U;
        boolean z3 = this.a;
        if (z3) {
            a77Var.f(l2, linearLayout);
            a77Var.f(min, a77Var.Y);
            a77Var.f(height, a77Var.N);
        } else {
            a77.o(l2, linearLayout);
            a77.o(min, a77Var.Y);
            a77.o(height, a77Var.N);
        }
        a77.o(rect.height(), a77Var.L);
        List unmodifiableList = DesugarCollections.unmodifiableList(h87Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = a77Var.a0;
        if (isEmpty) {
            arrayList.clear();
            a77Var.Z.notifyDataSetChanged();
        } else if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            a77Var.Z.notifyDataSetChanged();
        } else {
            if (z3) {
                OverlayListView overlayListView = a77Var.Y;
                z67 z67Var = a77Var.Z;
                hashMap = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i4 = 0; i4 < overlayListView.getChildCount(); i4++) {
                    Object item = z67Var.getItem(firstVisiblePosition + i4);
                    View childAt = overlayListView.getChildAt(i4);
                    hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                hashMap = null;
            }
            if (z3) {
                Context context = a77Var.s;
                OverlayListView overlayListView2 = a77Var.Y;
                z67 z67Var2 = a77Var.Z;
                hashMap2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i5 = 0; i5 < overlayListView2.getChildCount(); i5++) {
                    Object item2 = z67Var2.getItem(firstVisiblePosition2 + i5);
                    View childAt2 = overlayListView2.getChildAt(i5);
                    Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(createBitmap));
                    hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
                }
            } else {
                hashMap2 = null;
            }
            ArrayList arrayList2 = a77Var.a0;
            HashSet hashSet = new HashSet(unmodifiableList);
            hashSet.removeAll(arrayList2);
            a77Var.b0 = hashSet;
            HashSet hashSet2 = new HashSet(a77Var.a0);
            hashSet2.removeAll(unmodifiableList);
            a77Var.c0 = hashSet2;
            a77Var.a0.addAll(0, a77Var.b0);
            a77Var.a0.removeAll(a77Var.c0);
            a77Var.Z.notifyDataSetChanged();
            if (z3 && a77Var.y0) {
                if (a77Var.c0.size() + a77Var.b0.size() > 0) {
                    a77Var.Y.setEnabled(false);
                    a77Var.Y.requestLayout();
                    a77Var.z0 = true;
                    a77Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new u67(a77Var, hashMap, hashMap2));
                    return;
                }
            }
            a77Var.b0 = null;
            a77Var.c0 = null;
        }
    }
}
