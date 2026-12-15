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
public final class u07 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final boolean a;
    public final c17 b;

    public u07(c17 c17Var, boolean z) {
        this.b = c17Var;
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
        c17 c17Var = this.b;
        c17Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (c17Var.w0) {
            c17Var.x0 = true;
            return;
        }
        j27 j27Var = c17Var.r;
        int i3 = c17Var.R.getLayoutParams().height;
        c17.o(-1, c17Var.R);
        c17Var.u(c17Var.h());
        View decorView = c17Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(c17Var.getWindow().getAttributes().width, 1073741824), 0);
        c17.o(i3, c17Var.R);
        if ((c17Var.L.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) c17Var.L.getDrawable()).getBitmap()) != null) {
            i = c17Var.k(bitmap.getWidth(), bitmap.getHeight());
            ImageView imageView = c17Var.L;
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            imageView.setScaleType(scaleType);
        } else {
            i = 0;
        }
        int l = c17Var.l(c17Var.h());
        int size = c17Var.X.size();
        if (c17Var.n()) {
            i2 = DesugarCollections.unmodifiableList(j27Var.v).size() * c17Var.f0;
        } else {
            i2 = 0;
        }
        if (size > 0) {
            i2 += c17Var.h0;
        }
        int min = Math.min(i2, c17Var.g0);
        if (!c17Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (c17Var.J.getMeasuredHeight() - c17Var.K.getMeasuredHeight());
        if (i > 0 && max <= height) {
            c17Var.L.setVisibility(0);
            c17.o(i, c17Var.L);
        } else {
            if (c17Var.R.getMeasuredHeight() + c17Var.V.getLayoutParams().height >= c17Var.K.getMeasuredHeight()) {
                c17Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        }
        if (c17Var.h() && max <= height) {
            c17Var.S.setVisibility(0);
        } else {
            c17Var.S.setVisibility(8);
        }
        if (c17Var.S.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        c17Var.u(z);
        if (c17Var.S.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int l2 = c17Var.l(z2);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        c17Var.R.clearAnimation();
        c17Var.V.clearAnimation();
        c17Var.K.clearAnimation();
        LinearLayout linearLayout = c17Var.R;
        boolean z3 = this.a;
        if (z3) {
            c17Var.f(l2, linearLayout);
            c17Var.f(min, c17Var.V);
            c17Var.f(height, c17Var.K);
        } else {
            c17.o(l2, linearLayout);
            c17.o(min, c17Var.V);
            c17.o(height, c17Var.K);
        }
        c17.o(rect.height(), c17Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(j27Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = c17Var.X;
        if (isEmpty) {
            arrayList.clear();
            c17Var.W.notifyDataSetChanged();
        } else if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            c17Var.W.notifyDataSetChanged();
        } else {
            if (z3) {
                OverlayListView overlayListView = c17Var.V;
                b17 b17Var = c17Var.W;
                hashMap = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i4 = 0; i4 < overlayListView.getChildCount(); i4++) {
                    Object item = b17Var.getItem(firstVisiblePosition + i4);
                    View childAt = overlayListView.getChildAt(i4);
                    hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                hashMap = null;
            }
            if (z3) {
                Context context = c17Var.s;
                OverlayListView overlayListView2 = c17Var.V;
                b17 b17Var2 = c17Var.W;
                hashMap2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i5 = 0; i5 < overlayListView2.getChildCount(); i5++) {
                    Object item2 = b17Var2.getItem(firstVisiblePosition2 + i5);
                    View childAt2 = overlayListView2.getChildAt(i5);
                    Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(createBitmap));
                    hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
                }
            } else {
                hashMap2 = null;
            }
            ArrayList arrayList2 = c17Var.X;
            HashSet hashSet = new HashSet(unmodifiableList);
            hashSet.removeAll(arrayList2);
            c17Var.Y = hashSet;
            HashSet hashSet2 = new HashSet(c17Var.X);
            hashSet2.removeAll(unmodifiableList);
            c17Var.Z = hashSet2;
            c17Var.X.addAll(0, c17Var.Y);
            c17Var.X.removeAll(c17Var.Z);
            c17Var.W.notifyDataSetChanged();
            if (z3 && c17Var.v0) {
                if (c17Var.Z.size() + c17Var.Y.size() > 0) {
                    c17Var.V.setEnabled(false);
                    c17Var.V.requestLayout();
                    c17Var.w0 = true;
                    c17Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new w07(c17Var, hashMap, hashMap2));
                    return;
                }
            }
            c17Var.Y = null;
            c17Var.Z = null;
        }
    }
}
