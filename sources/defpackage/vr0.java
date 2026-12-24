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
public abstract class vr0 extends LinearLayout implements bw5, tl9 {
    public final k0c a;
    public final FrameLayout b;
    public TLRPC.TL_replyKeyboardMarkup c;
    public sr0 d;
    public int e;
    public boolean f;
    public int h;
    public final ArrayList n;
    public final ScrollView r;
    public int s;
    public final GradientDrawable w;
    public int x;
    public final ul9 y;

    public vr0(Context context, k0c k0cVar) {
        super(context);
        this.n = new ArrayList();
        this.w = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.y = new ul9(this, a73.h, 320L);
        this.a = k0cVar;
        setOrientation(1);
        ScrollView scrollView = new ScrollView(context);
        this.r = scrollView;
        scrollView.setClipToPadding(false);
        addView(scrollView);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        scrollView.addView(frameLayout);
        e();
    }

    @Override
    public final void b(int i) {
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

    @Override
    public final void d(ul9 ul9Var) {
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            de6 de6Var = (de6) it.next();
            float c = de6Var.c();
            Object obj = de6Var.a;
            float V1 = bm.V1(0.7f, 1.0f, c);
            ((ur0) obj).setAlpha(c);
            ((ur0) obj).setScaleX(V1);
            ((ur0) obj).setScaleY(V1);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float T0 = bm.T0(this.s);
        if (T0 > 0.0f) {
            int p1 = p0c.p1(T0, p0c.u0(p0c.tf, this.a));
            int i = this.x;
            GradientDrawable gradientDrawable = this.w;
            if (i != p1) {
                gradientDrawable.setColors(new int[]{p1, p0c.p1(0.66f, p1), fp2.p(p1, 0)});
                this.x = p1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.s, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
        }
    }

    public final void e() {
        bm.y3(this.r, p0c.u0(p0c.tf, this.a));
        int i = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                ((tr0) arrayList.get(i)).a();
                i++;
            } else {
                invalidate();
                return;
            }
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
        int M = bm.M(this.h) * tL_replyKeyboardMarkup.rows.size();
        return nu9.y(4.0f, this.c.rows.size() - 1, bm.M(16.0f) + M);
    }

    public void setButtons(org.telegram.tgnet.TLRPC.TL_replyKeyboardMarkup r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vr0.setButtons(org.telegram.tgnet.TLRPC$TL_replyKeyboardMarkup):void");
    }

    public void setDelegate(sr0 sr0Var) {
        this.d = sr0Var;
    }

    public void setPanelHeight(int i) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        int max;
        this.e = i;
        if (this.f && (tL_replyKeyboardMarkup = this.c) != null && !tL_replyKeyboardMarkup.rows.isEmpty()) {
            if (!this.f) {
                max = 44;
            } else {
                max = (int) Math.max(44.0f, (((this.e - bm.M(16.0f)) - (bm.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / bm.p);
            }
            this.h = max;
            int M = bm.M(max);
            Iterator it = this.y.iterator();
            while (it.hasNext()) {
                de6 de6Var = (de6) it.next();
                int childCount = ((ur0) de6Var.a).getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ((ur0) de6Var.a).getChildAt(i2);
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
    public final void a() {
    }

    @Override
    public final void c(float f) {
    }
}
