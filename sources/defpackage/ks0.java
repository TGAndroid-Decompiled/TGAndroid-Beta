package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
public abstract class ks0 extends LinearLayout implements tv5, dj9 {
    public final wie a;
    public final FrameLayout b;
    public TLRPC.TL_replyKeyboardMarkup c;
    public hs0 d;
    public int e;
    public boolean f;
    public int h;
    public final ArrayList n;
    public final ScrollView r;
    public int s;
    public final GradientDrawable w;
    public int x;
    public final ej9 y;

    public ks0(Context context, wie wieVar) {
        super(context);
        this.n = new ArrayList();
        this.w = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.y = new ej9(this, h63.h, 320L);
        this.a = wieVar;
        setOrientation(1);
        ScrollView scrollView = new ScrollView(context);
        this.r = scrollView;
        scrollView.setClipToPadding(false);
        addView(scrollView);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        scrollView.addView(frameLayout);
        d();
    }

    @Override
    public final void a(int i) {
        if (this.s == i) {
            return;
        }
        this.s = i;
        ScrollView scrollView = this.r;
        if (scrollView.getPaddingBottom() != i) {
            scrollView.setPadding(0, 0, 0, i);
        }
        invalidate();
    }

    public final void d() {
        nm.z3(this.r, aje.u0(aje.tf, this.a));
        int i = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                ((is0) arrayList.get(i)).a();
                i++;
            } else {
                invalidate();
                return;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float T0 = nm.T0(this.s);
        if (T0 > 0.0f) {
            int q1 = aje.q1(T0, aje.u0(aje.tf, this.a));
            int i = this.x;
            GradientDrawable gradientDrawable = this.w;
            if (i != q1) {
                gradientDrawable.setColors(new int[]{q1, aje.q1(0.66f, q1), ro2.p(q1, 0)});
                this.x = q1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.s, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
        }
    }

    @Override
    public final void g(ej9 ej9Var) {
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            td6 td6Var = (td6) it.next();
            float c = td6Var.c();
            Object obj = td6Var.a;
            float V1 = nm.V1(0.7f, 1.0f, c);
            ((js0) obj).setAlpha(c);
            ((js0) obj).setScaleX(V1);
            ((js0) obj).setScaleY(V1);
        }
    }

    public int getKeyboardHeight() {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup = this.c;
        if (tL_replyKeyboardMarkup == null) {
            return 0;
        }
        if (this.f) {
            return this.e;
        }
        int M = nm.M(this.h) * tL_replyKeyboardMarkup.rows.size();
        return g59.x(4.0f, this.c.rows.size() - 1, nm.M(16.0f) + M);
    }

    public void setButtons(org.telegram.tgnet.TLRPC.TL_replyKeyboardMarkup r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ks0.setButtons(org.telegram.tgnet.TLRPC$TL_replyKeyboardMarkup):void");
    }

    public void setDelegate(hs0 hs0Var) {
        this.d = hs0Var;
    }

    public void setPanelHeight(int i) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        int max;
        this.e = i;
        if (this.f && (tL_replyKeyboardMarkup = this.c) != null && !tL_replyKeyboardMarkup.rows.isEmpty()) {
            if (!this.f) {
                max = 44;
            } else {
                max = (int) Math.max(44.0f, (((this.e - nm.M(16.0f)) - (nm.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / nm.p);
            }
            this.h = max;
            int M = nm.M(max);
            Iterator it = this.y.iterator();
            while (it.hasNext()) {
                td6 td6Var = (td6) it.next();
                int childCount = ((js0) td6Var.a).getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ((js0) td6Var.a).getChildAt(i2);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                    if (layoutParams.height != M) {
                        layoutParams.height = M;
                        childAt.setLayoutParams(layoutParams);
                    }
                }
            }
        }
    }

    @Override
    public final void b() {
    }

    @Override
    public final void c(float f) {
    }
}
