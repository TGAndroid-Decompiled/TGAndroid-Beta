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
public final class d27 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final boolean a;
    public final l27 b;

    public d27(l27 l27Var, boolean z) {
        this.b = l27Var;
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
        l27 l27Var = this.b;
        l27Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (l27Var.w0) {
            l27Var.x0 = true;
            return;
        }
        s37 s37Var = l27Var.r;
        int i3 = l27Var.R.getLayoutParams().height;
        l27.o(-1, l27Var.R);
        l27Var.u(l27Var.h());
        View decorView = l27Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(l27Var.getWindow().getAttributes().width, 1073741824), 0);
        l27.o(i3, l27Var.R);
        if ((l27Var.L.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) l27Var.L.getDrawable()).getBitmap()) != null) {
            i = l27Var.k(bitmap.getWidth(), bitmap.getHeight());
            ImageView imageView = l27Var.L;
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            imageView.setScaleType(scaleType);
        } else {
            i = 0;
        }
        int l = l27Var.l(l27Var.h());
        int size = l27Var.X.size();
        if (l27Var.n()) {
            i2 = DesugarCollections.unmodifiableList(s37Var.v).size() * l27Var.f0;
        } else {
            i2 = 0;
        }
        if (size > 0) {
            i2 += l27Var.h0;
        }
        int min = Math.min(i2, l27Var.g0);
        if (!l27Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (l27Var.J.getMeasuredHeight() - l27Var.K.getMeasuredHeight());
        if (i > 0 && max <= height) {
            l27Var.L.setVisibility(0);
            l27.o(i, l27Var.L);
        } else {
            if (l27Var.R.getMeasuredHeight() + l27Var.V.getLayoutParams().height >= l27Var.K.getMeasuredHeight()) {
                l27Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        }
        if (l27Var.h() && max <= height) {
            l27Var.S.setVisibility(0);
        } else {
            l27Var.S.setVisibility(8);
        }
        if (l27Var.S.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        l27Var.u(z);
        if (l27Var.S.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int l2 = l27Var.l(z2);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        l27Var.R.clearAnimation();
        l27Var.V.clearAnimation();
        l27Var.K.clearAnimation();
        LinearLayout linearLayout = l27Var.R;
        boolean z3 = this.a;
        if (z3) {
            l27Var.f(l2, linearLayout);
            l27Var.f(min, l27Var.V);
            l27Var.f(height, l27Var.K);
        } else {
            l27.o(l2, linearLayout);
            l27.o(min, l27Var.V);
            l27.o(height, l27Var.K);
        }
        l27.o(rect.height(), l27Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(s37Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = l27Var.X;
        if (isEmpty) {
            arrayList.clear();
            l27Var.W.notifyDataSetChanged();
        } else if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            l27Var.W.notifyDataSetChanged();
        } else {
            if (z3) {
                OverlayListView overlayListView = l27Var.V;
                k27 k27Var = l27Var.W;
                hashMap = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i4 = 0; i4 < overlayListView.getChildCount(); i4++) {
                    Object item = k27Var.getItem(firstVisiblePosition + i4);
                    View childAt = overlayListView.getChildAt(i4);
                    hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                hashMap = null;
            }
            if (z3) {
                Context context = l27Var.s;
                OverlayListView overlayListView2 = l27Var.V;
                k27 k27Var2 = l27Var.W;
                hashMap2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i5 = 0; i5 < overlayListView2.getChildCount(); i5++) {
                    Object item2 = k27Var2.getItem(firstVisiblePosition2 + i5);
                    View childAt2 = overlayListView2.getChildAt(i5);
                    Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(createBitmap));
                    hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
                }
            } else {
                hashMap2 = null;
            }
            ArrayList arrayList2 = l27Var.X;
            HashSet hashSet = new HashSet(unmodifiableList);
            hashSet.removeAll(arrayList2);
            l27Var.Y = hashSet;
            HashSet hashSet2 = new HashSet(l27Var.X);
            hashSet2.removeAll(unmodifiableList);
            l27Var.Z = hashSet2;
            l27Var.X.addAll(0, l27Var.Y);
            l27Var.X.removeAll(l27Var.Z);
            l27Var.W.notifyDataSetChanged();
            if (z3 && l27Var.v0) {
                if (l27Var.Z.size() + l27Var.Y.size() > 0) {
                    l27Var.V.setEnabled(false);
                    l27Var.V.requestLayout();
                    l27Var.w0 = true;
                    l27Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new f27(l27Var, hashMap, hashMap2));
                    return;
                }
            }
            l27Var.Y = null;
            l27Var.Z = null;
        }
    }
}
