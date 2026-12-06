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
public abstract class rr0 extends LinearLayout implements ot5, wh9 {
    public final nvb a;
    public final FrameLayout b;
    public TLRPC.TL_replyKeyboardMarkup c;
    public or0 d;
    public int e;
    public boolean f;
    public int h;
    public final ArrayList n;
    public final ScrollView r;
    public int s;
    public final GradientDrawable w;
    public int x;
    public final xh9 y;

    public rr0(Context context, nvb nvbVar) {
        super(context);
        this.n = new ArrayList();
        this.w = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.y = new xh9(this, n63.h, 320L);
        this.a = nvbVar;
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

    public final void d() {
        ul.w3(this.r, svb.w0(svb.zf, this.a));
        int i = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                ((pr0) arrayList.get(i)).a();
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
        float R0 = ul.R0(this.s);
        if (R0 > 0.0f) {
            int r1 = svb.r1(R0, svb.w0(svb.zf, this.a));
            int i = this.x;
            GradientDrawable gradientDrawable = this.w;
            if (i != r1) {
                gradientDrawable.setColors(new int[]{r1, svb.r1(0.66f, r1), qo2.o(r1, 0)});
                this.x = r1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.s, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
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
        int M = ul.M(this.h) * tL_replyKeyboardMarkup.rows.size();
        return to9.y(4.0f, this.c.rows.size() - 1, ul.M(16.0f) + M);
    }

    @Override
    public final void h(xh9 xh9Var) {
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            mb6 mb6Var = (mb6) it.next();
            float c = mb6Var.c();
            Object obj = mb6Var.a;
            float T1 = ul.T1(0.7f, 1.0f, c);
            ((qr0) obj).setAlpha(c);
            ((qr0) obj).setScaleX(T1);
            ((qr0) obj).setScaleY(T1);
        }
    }

    public void setButtons(org.telegram.tgnet.TLRPC.TL_replyKeyboardMarkup r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr0.setButtons(org.telegram.tgnet.TLRPC$TL_replyKeyboardMarkup):void");
    }

    public void setDelegate(or0 or0Var) {
        this.d = or0Var;
    }

    public void setPanelHeight(int i) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        int max;
        this.e = i;
        if (this.f && (tL_replyKeyboardMarkup = this.c) != null && !tL_replyKeyboardMarkup.rows.isEmpty()) {
            if (!this.f) {
                max = 44;
            } else {
                max = (int) Math.max(44.0f, (((this.e - ul.M(16.0f)) - (ul.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / ul.p);
            }
            this.h = max;
            int M = ul.M(max);
            Iterator it = this.y.iterator();
            while (it.hasNext()) {
                mb6 mb6Var = (mb6) it.next();
                int childCount = ((qr0) mb6Var.a).getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ((qr0) mb6Var.a).getChildAt(i2);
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
