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
public final class bz6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final boolean a;
    public final jz6 b;

    public bz6(jz6 jz6Var, boolean z) {
        this.b = jz6Var;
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
        jz6 jz6Var = this.b;
        jz6Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (jz6Var.w0) {
            jz6Var.x0 = true;
            return;
        }
        r07 r07Var = jz6Var.r;
        int i3 = jz6Var.R.getLayoutParams().height;
        jz6.o(-1, jz6Var.R);
        jz6Var.u(jz6Var.h());
        View decorView = jz6Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(jz6Var.getWindow().getAttributes().width, 1073741824), 0);
        jz6.o(i3, jz6Var.R);
        if ((jz6Var.L.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) jz6Var.L.getDrawable()).getBitmap()) != null) {
            i = jz6Var.k(bitmap.getWidth(), bitmap.getHeight());
            ImageView imageView = jz6Var.L;
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            imageView.setScaleType(scaleType);
        } else {
            i = 0;
        }
        int l = jz6Var.l(jz6Var.h());
        int size = jz6Var.X.size();
        if (jz6Var.n()) {
            i2 = DesugarCollections.unmodifiableList(r07Var.v).size() * jz6Var.f0;
        } else {
            i2 = 0;
        }
        if (size > 0) {
            i2 += jz6Var.h0;
        }
        int min = Math.min(i2, jz6Var.g0);
        if (!jz6Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (jz6Var.J.getMeasuredHeight() - jz6Var.K.getMeasuredHeight());
        if (i > 0 && max <= height) {
            jz6Var.L.setVisibility(0);
            jz6.o(i, jz6Var.L);
        } else {
            if (jz6Var.R.getMeasuredHeight() + jz6Var.V.getLayoutParams().height >= jz6Var.K.getMeasuredHeight()) {
                jz6Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        }
        if (jz6Var.h() && max <= height) {
            jz6Var.S.setVisibility(0);
        } else {
            jz6Var.S.setVisibility(8);
        }
        if (jz6Var.S.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        jz6Var.u(z);
        if (jz6Var.S.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int l2 = jz6Var.l(z2);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        jz6Var.R.clearAnimation();
        jz6Var.V.clearAnimation();
        jz6Var.K.clearAnimation();
        LinearLayout linearLayout = jz6Var.R;
        boolean z3 = this.a;
        if (z3) {
            jz6Var.f(l2, linearLayout);
            jz6Var.f(min, jz6Var.V);
            jz6Var.f(height, jz6Var.K);
        } else {
            jz6.o(l2, linearLayout);
            jz6.o(min, jz6Var.V);
            jz6.o(height, jz6Var.K);
        }
        jz6.o(rect.height(), jz6Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(r07Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = jz6Var.X;
        if (isEmpty) {
            arrayList.clear();
            jz6Var.W.notifyDataSetChanged();
        } else if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            jz6Var.W.notifyDataSetChanged();
        } else {
            if (z3) {
                OverlayListView overlayListView = jz6Var.V;
                iz6 iz6Var = jz6Var.W;
                hashMap = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i4 = 0; i4 < overlayListView.getChildCount(); i4++) {
                    Object item = iz6Var.getItem(firstVisiblePosition + i4);
                    View childAt = overlayListView.getChildAt(i4);
                    hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                hashMap = null;
            }
            if (z3) {
                Context context = jz6Var.s;
                OverlayListView overlayListView2 = jz6Var.V;
                iz6 iz6Var2 = jz6Var.W;
                hashMap2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i5 = 0; i5 < overlayListView2.getChildCount(); i5++) {
                    Object item2 = iz6Var2.getItem(firstVisiblePosition2 + i5);
                    View childAt2 = overlayListView2.getChildAt(i5);
                    Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(createBitmap));
                    hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
                }
            } else {
                hashMap2 = null;
            }
            ArrayList arrayList2 = jz6Var.X;
            HashSet hashSet = new HashSet(unmodifiableList);
            hashSet.removeAll(arrayList2);
            jz6Var.Y = hashSet;
            HashSet hashSet2 = new HashSet(jz6Var.X);
            hashSet2.removeAll(unmodifiableList);
            jz6Var.Z = hashSet2;
            jz6Var.X.addAll(0, jz6Var.Y);
            jz6Var.X.removeAll(jz6Var.Z);
            jz6Var.W.notifyDataSetChanged();
            if (z3 && jz6Var.v0) {
                if (jz6Var.Z.size() + jz6Var.Y.size() > 0) {
                    jz6Var.V.setEnabled(false);
                    jz6Var.V.requestLayout();
                    jz6Var.w0 = true;
                    jz6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new dz6(jz6Var, hashMap, hashMap2));
                    return;
                }
            }
            jz6Var.Y = null;
            jz6Var.Z = null;
        }
    }
}
