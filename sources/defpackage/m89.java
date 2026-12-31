package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public final class m89 extends FrameLayout implements tue {
    public final Paint a;
    private Path b;
    public final RectF c;
    public final float d;
    public final wf0 e;
    public final ImageView f;
    public final TextView h;
    public final View n;
    public float r;
    public final Drawable s;
    public int w;
    public p99 x;

    public m89(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
        this.d = pm.M(32.0f);
        View view = new View(context);
        this.n = view;
        addView(view, g2i.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        Drawable mutate = context.getDrawable(2131232341).mutate();
        this.s = mutate;
        imageView.setImageDrawable(mutate);
        addView(imageView, g2i.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        this.e = wf0Var;
        addView(wf0Var, g2i.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setImportantForAccessibility(2);
        textView.setTextColor(ave.v0(null, ave.h8, false));
        textView.setTypeface(pm.o());
        addView(textView, g2i.i(-1.0f, -2.0f, 8388627, 40.0f, 0.0f, 8.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(1.0f));
        setWillNotDraw(false);
        setOutlineProgress(this.r);
    }

    public final void a(int i, rqc rqcVar) {
        int i2 = rqcVar.count;
        this.w = i2;
        this.h.setText(rf6.S(null, i2));
        p99 e = p99.e(rqcVar.reaction);
        this.x = e;
        String str = e.f;
        ImageView imageView = this.f;
        wf0 wf0Var = this.e;
        if (str != null) {
            ArrayList arrayList = cw6.e0(i).h;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                blb blbVar = (blb) obj;
                if (blbVar.reaction.equals(this.x.f)) {
                    wf0Var.o(tq5.c(blbVar.center_icon), "40_40_lastreactframe", "webp", lr3.f(blbVar.static_icon, ave.U6, 1.0f, null), blbVar);
                    wf0Var.setVisibility(0);
                    imageView.setVisibility(8);
                    return;
                }
            }
            return;
        }
        wf0Var.setAnimatedEmojiDrawable(new en(0, i, this.x.g));
        wf0Var.setVisibility(0);
        imageView.setVisibility(8);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.nk));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        float f = this.d;
        canvas.drawRoundRect(rectF, f, f, this.a);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        accessibilityNodeInfo.setClickable(true);
        if (this.r > 0.5d) {
            accessibilityNodeInfo.setSelected(true);
        }
        p99 p99Var = this.x;
        int i = this.w;
        if (p99Var != null) {
            accessibilityNodeInfo.setText(rf6.G(i, "AccDescrNumberOfPeopleReactions", p99Var));
        } else {
            accessibilityNodeInfo.setText(rf6.G(i, "ReactionsCount", new Object[0]));
        }
    }

    public void setCounter(int i) {
        this.w = i;
        this.h.setText(rf6.S(null, i));
        this.f.setVisibility(0);
        this.e.setVisibility(8);
    }

    public void setOutlineProgress(float f) {
        this.r = f;
        int i = ave.lk;
        int v0 = ave.v0(null, i, false);
        int p = en2.p(ave.v0(null, i, false), 16);
        int i2 = ave.ok;
        int f2 = en2.f(f, ave.v0(null, ave.nk, false), ave.v0(null, i2, false));
        this.a.setColor(en2.f(f, p, v0));
        this.h.setTextColor(f2);
        this.s.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.MULTIPLY));
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        float f3 = this.d;
        View view = this.n;
        if (i3 == 0) {
            int i4 = (int) f3;
            int p2 = en2.p(ave.v0(null, i2, false), 76);
            bwe.R(view, ave.h0(i4, i4, i4, i4, 0, p2, p2), null, bwe.g(i2, 76), null);
        } else if (f == 0.0f) {
            int i5 = (int) f3;
            int p3 = en2.p(v0, 76);
            bwe.R(view, ave.h0(i5, i5, i5, i5, 0, p3, p3), null, bwe.g(i, 76), null);
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        TextView textView;
        Drawable drawable;
        Paint paint = this.a;
        if (paint != null && (textView = this.h) != null && (drawable = this.s) != null) {
            try {
                int v0 = ave.v0(null, ave.lk, false);
                int p = en2.p(v0, 16);
                int f = en2.f(this.r, ave.v0(null, ave.nk, false), ave.v0(null, ave.ok, false));
                paint.setColor(en2.f(this.r, p, v0));
                if (textView.getCurrentTextColor() != f) {
                    textView.setTextColor(f);
                    drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
                }
                invalidate();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
