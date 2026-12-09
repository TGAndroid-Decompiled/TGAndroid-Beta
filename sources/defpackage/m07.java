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
public final class m07 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final boolean a;
    public final u07 b;

    public m07(u07 u07Var, boolean z) {
        this.b = u07Var;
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
        u07 u07Var = this.b;
        u07Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (u07Var.w0) {
            u07Var.x0 = true;
            return;
        }
        b27 b27Var = u07Var.r;
        int i3 = u07Var.R.getLayoutParams().height;
        u07.o(-1, u07Var.R);
        u07Var.u(u07Var.h());
        View decorView = u07Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(u07Var.getWindow().getAttributes().width, 1073741824), 0);
        u07.o(i3, u07Var.R);
        if ((u07Var.L.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) u07Var.L.getDrawable()).getBitmap()) != null) {
            i = u07Var.k(bitmap.getWidth(), bitmap.getHeight());
            ImageView imageView = u07Var.L;
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            imageView.setScaleType(scaleType);
        } else {
            i = 0;
        }
        int l = u07Var.l(u07Var.h());
        int size = u07Var.X.size();
        if (u07Var.n()) {
            i2 = DesugarCollections.unmodifiableList(b27Var.v).size() * u07Var.f0;
        } else {
            i2 = 0;
        }
        if (size > 0) {
            i2 += u07Var.h0;
        }
        int min = Math.min(i2, u07Var.g0);
        if (!u07Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (u07Var.J.getMeasuredHeight() - u07Var.K.getMeasuredHeight());
        if (i > 0 && max <= height) {
            u07Var.L.setVisibility(0);
            u07.o(i, u07Var.L);
        } else {
            if (u07Var.R.getMeasuredHeight() + u07Var.V.getLayoutParams().height >= u07Var.K.getMeasuredHeight()) {
                u07Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        }
        if (u07Var.h() && max <= height) {
            u07Var.S.setVisibility(0);
        } else {
            u07Var.S.setVisibility(8);
        }
        if (u07Var.S.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        u07Var.u(z);
        if (u07Var.S.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int l2 = u07Var.l(z2);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        u07Var.R.clearAnimation();
        u07Var.V.clearAnimation();
        u07Var.K.clearAnimation();
        LinearLayout linearLayout = u07Var.R;
        boolean z3 = this.a;
        if (z3) {
            u07Var.f(l2, linearLayout);
            u07Var.f(min, u07Var.V);
            u07Var.f(height, u07Var.K);
        } else {
            u07.o(l2, linearLayout);
            u07.o(min, u07Var.V);
            u07.o(height, u07Var.K);
        }
        u07.o(rect.height(), u07Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(b27Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = u07Var.X;
        if (isEmpty) {
            arrayList.clear();
            u07Var.W.notifyDataSetChanged();
        } else if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            u07Var.W.notifyDataSetChanged();
        } else {
            if (z3) {
                OverlayListView overlayListView = u07Var.V;
                t07 t07Var = u07Var.W;
                hashMap = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i4 = 0; i4 < overlayListView.getChildCount(); i4++) {
                    Object item = t07Var.getItem(firstVisiblePosition + i4);
                    View childAt = overlayListView.getChildAt(i4);
                    hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                hashMap = null;
            }
            if (z3) {
                Context context = u07Var.s;
                OverlayListView overlayListView2 = u07Var.V;
                t07 t07Var2 = u07Var.W;
                hashMap2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i5 = 0; i5 < overlayListView2.getChildCount(); i5++) {
                    Object item2 = t07Var2.getItem(firstVisiblePosition2 + i5);
                    View childAt2 = overlayListView2.getChildAt(i5);
                    Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(createBitmap));
                    hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
                }
            } else {
                hashMap2 = null;
            }
            ArrayList arrayList2 = u07Var.X;
            HashSet hashSet = new HashSet(unmodifiableList);
            hashSet.removeAll(arrayList2);
            u07Var.Y = hashSet;
            HashSet hashSet2 = new HashSet(u07Var.X);
            hashSet2.removeAll(unmodifiableList);
            u07Var.Z = hashSet2;
            u07Var.X.addAll(0, u07Var.Y);
            u07Var.X.removeAll(u07Var.Z);
            u07Var.W.notifyDataSetChanged();
            if (z3 && u07Var.v0) {
                if (u07Var.Z.size() + u07Var.Y.size() > 0) {
                    u07Var.V.setEnabled(false);
                    u07Var.V.requestLayout();
                    u07Var.w0 = true;
                    u07Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new o07(u07Var, hashMap, hashMap2));
                    return;
                }
            }
            u07Var.Y = null;
            u07Var.Z = null;
        }
    }
}
