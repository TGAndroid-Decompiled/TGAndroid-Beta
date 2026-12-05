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
public abstract class mr0 extends LinearLayout implements ht5, lh9 {
    public final hvb a;
    public final FrameLayout b;
    public TLRPC.TL_replyKeyboardMarkup c;
    public jr0 d;
    public int e;
    public boolean f;
    public int h;
    public final ArrayList n;
    public final ScrollView r;
    public int s;
    public final GradientDrawable w;
    public int x;
    public final mh9 y;

    public mr0(Context context, hvb hvbVar) {
        super(context);
        this.n = new ArrayList();
        this.w = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.y = new mh9(this, j63.h, 320L);
        this.a = hvbVar;
        setOrientation(1);
        ScrollView scrollView = new ScrollView(context);
        this.r = scrollView;
        scrollView.setClipToPadding(false);
        addView(scrollView);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        scrollView.addView(frameLayout);
        c();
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

    public final void c() {
        pl.w3(this.r, lvb.v0(lvb.zf, this.a));
        int i = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                ((kr0) arrayList.get(i)).a();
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
        float R0 = pl.R0(this.s);
        if (R0 > 0.0f) {
            int p1 = lvb.p1(R0, lvb.v0(lvb.zf, this.a));
            int i = this.x;
            GradientDrawable gradientDrawable = this.w;
            if (i != p1) {
                gradientDrawable.setColors(new int[]{p1, lvb.p1(0.66f, p1), mo2.o(p1, 0)});
                this.x = p1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.s, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
        }
    }

    @Override
    public final void e(mh9 mh9Var) {
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            hb6 hb6Var = (hb6) it.next();
            float c = hb6Var.c();
            Object obj = hb6Var.a;
            float T1 = pl.T1(0.7f, 1.0f, c);
            ((lr0) obj).setAlpha(c);
            ((lr0) obj).setScaleX(T1);
            ((lr0) obj).setScaleY(T1);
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
        int M = pl.M(this.h) * tL_replyKeyboardMarkup.rows.size();
        return io9.y(4.0f, this.c.rows.size() - 1, pl.M(16.0f) + M);
    }

    public void setButtons(org.telegram.tgnet.TLRPC.TL_replyKeyboardMarkup r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr0.setButtons(org.telegram.tgnet.TLRPC$TL_replyKeyboardMarkup):void");
    }

    public void setDelegate(jr0 jr0Var) {
        this.d = jr0Var;
    }

    public void setPanelHeight(int i) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        int max;
        this.e = i;
        if (this.f && (tL_replyKeyboardMarkup = this.c) != null && !tL_replyKeyboardMarkup.rows.isEmpty()) {
            if (!this.f) {
                max = 44;
            } else {
                max = (int) Math.max(44.0f, (((this.e - pl.M(16.0f)) - (pl.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / pl.p);
            }
            this.h = max;
            int M = pl.M(max);
            Iterator it = this.y.iterator();
            while (it.hasNext()) {
                hb6 hb6Var = (hb6) it.next();
                int childCount = ((lr0) hb6Var.a).getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ((lr0) hb6Var.a).getChildAt(i2);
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
    public final void b(float f) {
    }

    @Override
    public final void d() {
    }
}
