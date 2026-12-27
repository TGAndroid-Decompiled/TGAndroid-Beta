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
import org.telegram.tgnet.TLRPC;
public final class fl9 extends FrameLayout implements hrd {
    public final Paint a;
    private Path b;
    public final RectF c;
    public final float d;
    public final vg0 e;
    public final ImageView f;
    public final TextView h;
    public final View n;
    public float r;
    public final Drawable s;
    public int w;
    public jm9 x;

    public fl9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
        this.d = an.M(32.0f);
        View view = new View(context);
        this.n = view;
        addView(view, tzg.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        Drawable mutate = context.getDrawable(2131232341).mutate();
        this.s = mutate;
        imageView.setImageDrawable(mutate);
        addView(imageView, tzg.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        addView(vg0Var, tzg.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setImportantForAccessibility(2);
        textView.setTextColor(ord.v0(null, ord.h8, false));
        textView.setTypeface(an.o());
        addView(textView, tzg.i(-1.0f, -2.0f, 8388627, 40.0f, 0.0f, 8.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(1.0f));
        setWillNotDraw(false);
        setOutlineProgress(this.r);
    }

    public final void a(int i, TLRPC.ReactionCount reactionCount) {
        int i2 = reactionCount.count;
        this.w = i2;
        this.h.setText(qo6.S(null, i2));
        jm9 d = jm9.d(reactionCount.reaction);
        this.x = d;
        String str = d.f;
        ImageView imageView = this.f;
        vg0 vg0Var = this.e;
        if (str != null) {
            ArrayList arrayList = q57.e0(i).h;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                if (tL_availableReaction.reaction.equals(this.x.f)) {
                    vg0Var.o(oz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", bw3.f(tL_availableReaction.static_icon, ord.U6, 1.0f, null), tL_availableReaction);
                    vg0Var.setVisibility(0);
                    imageView.setVisibility(8);
                    return;
                }
            }
            return;
        }
        vg0Var.setAnimatedEmojiDrawable(new pn(0, i, this.x.g));
        vg0Var.setVisibility(0);
        imageView.setVisibility(8);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.nk));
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
        jm9 jm9Var = this.x;
        int i = this.w;
        if (jm9Var != null) {
            accessibilityNodeInfo.setText(qo6.G(i, "AccDescrNumberOfPeopleReactions", jm9Var));
        } else {
            accessibilityNodeInfo.setText(qo6.G(i, "ReactionsCount", new Object[0]));
        }
    }

    public void setCounter(int i) {
        this.w = i;
        this.h.setText(qo6.S(null, i));
        this.f.setVisibility(0);
        this.e.setVisibility(8);
    }

    public void setOutlineProgress(float f) {
        this.r = f;
        int i = ord.lk;
        int v0 = ord.v0(null, i, false);
        int p = gr2.p(ord.v0(null, i, false), 16);
        int i2 = ord.ok;
        int f2 = gr2.f(f, ord.v0(null, ord.nk, false), ord.v0(null, i2, false));
        this.a.setColor(gr2.f(f, p, v0));
        this.h.setTextColor(f2);
        this.s.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.MULTIPLY));
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        float f3 = this.d;
        View view = this.n;
        if (i3 == 0) {
            int i4 = (int) f3;
            int p2 = gr2.p(ord.v0(null, i2, false), 76);
            qsd.R(view, ord.h0(i4, i4, i4, i4, 0, p2, p2), null, qsd.g(i2, 76), null);
        } else if (f == 0.0f) {
            int i5 = (int) f3;
            int p3 = gr2.p(v0, 76);
            qsd.R(view, ord.h0(i5, i5, i5, i5, 0, p3, p3), null, qsd.g(i, 76), null);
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
                int v0 = ord.v0(null, ord.lk, false);
                int p = gr2.p(v0, 16);
                int f = gr2.f(this.r, ord.v0(null, ord.nk, false), ord.v0(null, ord.ok, false));
                paint.setColor(gr2.f(this.r, p, v0));
                if (textView.getCurrentTextColor() != f) {
                    textView.setTextColor(f);
                    drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
                }
                invalidate();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
