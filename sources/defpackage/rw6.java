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
public final class rw6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final boolean a;
    public final zw6 b;

    public rw6(zw6 zw6Var, boolean z) {
        this.b = zw6Var;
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
        zw6 zw6Var = this.b;
        zw6Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (zw6Var.w0) {
            zw6Var.x0 = true;
            return;
        }
        gy6 gy6Var = zw6Var.r;
        int i3 = zw6Var.R.getLayoutParams().height;
        zw6.o(-1, zw6Var.R);
        zw6Var.u(zw6Var.h());
        View decorView = zw6Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(zw6Var.getWindow().getAttributes().width, 1073741824), 0);
        zw6.o(i3, zw6Var.R);
        if ((zw6Var.L.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) zw6Var.L.getDrawable()).getBitmap()) != null) {
            i = zw6Var.k(bitmap.getWidth(), bitmap.getHeight());
            ImageView imageView = zw6Var.L;
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            imageView.setScaleType(scaleType);
        } else {
            i = 0;
        }
        int l = zw6Var.l(zw6Var.h());
        int size = zw6Var.X.size();
        if (zw6Var.n()) {
            i2 = DesugarCollections.unmodifiableList(gy6Var.v).size() * zw6Var.f0;
        } else {
            i2 = 0;
        }
        if (size > 0) {
            i2 += zw6Var.h0;
        }
        int min = Math.min(i2, zw6Var.g0);
        if (!zw6Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (zw6Var.J.getMeasuredHeight() - zw6Var.K.getMeasuredHeight());
        if (i > 0 && max <= height) {
            zw6Var.L.setVisibility(0);
            zw6.o(i, zw6Var.L);
        } else {
            if (zw6Var.R.getMeasuredHeight() + zw6Var.V.getLayoutParams().height >= zw6Var.K.getMeasuredHeight()) {
                zw6Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        }
        if (zw6Var.h() && max <= height) {
            zw6Var.S.setVisibility(0);
        } else {
            zw6Var.S.setVisibility(8);
        }
        if (zw6Var.S.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        zw6Var.u(z);
        if (zw6Var.S.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int l2 = zw6Var.l(z2);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        zw6Var.R.clearAnimation();
        zw6Var.V.clearAnimation();
        zw6Var.K.clearAnimation();
        LinearLayout linearLayout = zw6Var.R;
        boolean z3 = this.a;
        if (z3) {
            zw6Var.f(l2, linearLayout);
            zw6Var.f(min, zw6Var.V);
            zw6Var.f(height, zw6Var.K);
        } else {
            zw6.o(l2, linearLayout);
            zw6.o(min, zw6Var.V);
            zw6.o(height, zw6Var.K);
        }
        zw6.o(rect.height(), zw6Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(gy6Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = zw6Var.X;
        if (isEmpty) {
            arrayList.clear();
            zw6Var.W.notifyDataSetChanged();
        } else if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            zw6Var.W.notifyDataSetChanged();
        } else {
            if (z3) {
                OverlayListView overlayListView = zw6Var.V;
                yw6 yw6Var = zw6Var.W;
                hashMap = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i4 = 0; i4 < overlayListView.getChildCount(); i4++) {
                    Object item = yw6Var.getItem(firstVisiblePosition + i4);
                    View childAt = overlayListView.getChildAt(i4);
                    hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                hashMap = null;
            }
            if (z3) {
                Context context = zw6Var.s;
                OverlayListView overlayListView2 = zw6Var.V;
                yw6 yw6Var2 = zw6Var.W;
                hashMap2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i5 = 0; i5 < overlayListView2.getChildCount(); i5++) {
                    Object item2 = yw6Var2.getItem(firstVisiblePosition2 + i5);
                    View childAt2 = overlayListView2.getChildAt(i5);
                    Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(createBitmap));
                    hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
                }
            } else {
                hashMap2 = null;
            }
            ArrayList arrayList2 = zw6Var.X;
            HashSet hashSet = new HashSet(unmodifiableList);
            hashSet.removeAll(arrayList2);
            zw6Var.Y = hashSet;
            HashSet hashSet2 = new HashSet(zw6Var.X);
            hashSet2.removeAll(unmodifiableList);
            zw6Var.Z = hashSet2;
            zw6Var.X.addAll(0, zw6Var.Y);
            zw6Var.X.removeAll(zw6Var.Z);
            zw6Var.W.notifyDataSetChanged();
            if (z3 && zw6Var.v0) {
                if (zw6Var.Z.size() + zw6Var.Y.size() > 0) {
                    zw6Var.V.setEnabled(false);
                    zw6Var.V.requestLayout();
                    zw6Var.w0 = true;
                    zw6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new tw6(zw6Var, hashMap, hashMap2));
                    return;
                }
            }
            zw6Var.Y = null;
            zw6Var.Z = null;
        }
    }
}
