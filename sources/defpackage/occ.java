package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class occ extends ScrollView {
    public final int[] a;
    public final Rect b;
    public boolean c;
    public final pcc d;

    public occ(pcc pccVar, Context context) {
        super(context);
        this.d = pccVar;
        this.a = new int[2];
        this.b = new Rect();
        this.c = true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.c = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        a aVar;
        boolean z;
        boolean z2;
        Integer num;
        float f;
        a aVar2;
        super.onScrollChanged(i, i2, i3, i4);
        pcc pccVar = this.d;
        TextView textView = pccVar.c;
        if (textView != null) {
            int[] iArr = this.a;
            textView.getLocationOnScreen(iArr);
            int measuredHeight = pccVar.c.getMeasuredHeight() + iArr[1];
            aVar = ((e) pccVar).actionBar;
            if (measuredHeight < aVar.getBottom()) {
                z = true;
            } else {
                z = false;
            }
            if (pccVar.c.getTag() == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z != z2) {
                TextView textView2 = pccVar.c;
                if (z) {
                    num = null;
                } else {
                    num = 1;
                }
                textView2.setTag(num);
                AnimatorSet animatorSet = pccVar.L;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    pccVar.L = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                pccVar.L = animatorSet2;
                m81 m81Var = pccVar.E;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float[] fArr = {f};
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m81Var, property, fArr);
                aVar2 = ((e) pccVar).actionBar;
                ara titleTextView = aVar2.getTitleTextView();
                if (z) {
                    f2 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(titleTextView, property, f2));
                pccVar.L.setDuration(150L);
                pccVar.L.addListener(new neb(this, (byte) 12));
                pccVar.L.start();
            }
        }
    }

    @Override
    public final void requestChildFocus(View view, View view2) {
        if (Build.VERSION.SDK_INT < 29 && view2 != null && !this.c) {
            scrollToDescendant(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override
    public final void requestLayout() {
        this.c = true;
        super.requestLayout();
    }

    @Override
    public final void scrollToDescendant(View view) {
        Rect rect = this.b;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        rect.bottom = gl.M(120.0f) + rect.bottom;
        int computeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        if (computeScrollDeltaToGetChildRectOnScreen < 0) {
            computeScrollDeltaToGetChildRectOnScreen -= (getMeasuredHeight() - view.getMeasuredHeight()) / 2;
        }
        if (computeScrollDeltaToGetChildRectOnScreen != 0) {
            smoothScrollBy(0, computeScrollDeltaToGetChildRectOnScreen);
        }
    }
}
