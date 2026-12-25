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
public final class lk9 extends FrameLayout implements w6c {
    public final Paint a;
    private Path b;
    public final RectF c;
    public final float d;
    public final yg0 e;
    public final ImageView f;
    public final TextView h;
    public final View n;
    public float r;
    public final Drawable s;
    public int w;
    public pl9 x;

    public lk9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
        this.d = cn.M(32.0f);
        View view = new View(context);
        this.n = view;
        addView(view, eff.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        Drawable mutate = context.getDrawable(2131232341).mutate();
        this.s = mutate;
        imageView.setImageDrawable(mutate);
        addView(imageView, eff.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.e = yg0Var;
        addView(yg0Var, eff.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setImportantForAccessibility(2);
        textView.setTextColor(d7c.v0(null, d7c.h8, false));
        textView.setTypeface(cn.o());
        addView(textView, eff.i(-1.0f, -2.0f, 8388627, 40.0f, 0.0f, 8.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(1.0f));
        setWillNotDraw(false);
        setOutlineProgress(this.r);
    }

    public final void a(int i, TLRPC.ReactionCount reactionCount) {
        int i2 = reactionCount.count;
        this.w = i2;
        this.h.setText(uo6.S(null, i2));
        pl9 d = pl9.d(reactionCount.reaction);
        this.x = d;
        String str = d.f;
        ImageView imageView = this.f;
        yg0 yg0Var = this.e;
        if (str != null) {
            ArrayList arrayList = i57.e0(i).h;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                if (tL_availableReaction.reaction.equals(this.x.f)) {
                    yg0Var.o(tz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", fw3.f(tL_availableReaction.static_icon, d7c.U6, 1.0f, null), tL_availableReaction);
                    yg0Var.setVisibility(0);
                    imageView.setVisibility(8);
                    return;
                }
            }
            return;
        }
        yg0Var.setAnimatedEmojiDrawable(new rn(0, i, this.x.g));
        yg0Var.setVisibility(0);
        imageView.setVisibility(8);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.nk));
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
        pl9 pl9Var = this.x;
        int i = this.w;
        if (pl9Var != null) {
            accessibilityNodeInfo.setText(uo6.G(i, "AccDescrNumberOfPeopleReactions", pl9Var));
        } else {
            accessibilityNodeInfo.setText(uo6.G(i, "ReactionsCount", new Object[0]));
        }
    }

    public void setCounter(int i) {
        this.w = i;
        this.h.setText(uo6.S(null, i));
        this.f.setVisibility(0);
        this.e.setVisibility(8);
    }

    public void setOutlineProgress(float f) {
        this.r = f;
        int i = d7c.lk;
        int v0 = d7c.v0(null, i, false);
        int p = mr2.p(d7c.v0(null, i, false), 16);
        int i2 = d7c.ok;
        int f2 = mr2.f(f, d7c.v0(null, d7c.nk, false), d7c.v0(null, i2, false));
        this.a.setColor(mr2.f(f, p, v0));
        this.h.setTextColor(f2);
        this.s.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.MULTIPLY));
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        float f3 = this.d;
        View view = this.n;
        if (i3 == 0) {
            int i4 = (int) f3;
            int p2 = mr2.p(d7c.v0(null, i2, false), 76);
            f8c.R(view, d7c.h0(i4, i4, i4, i4, 0, p2, p2), null, f8c.g(i2, 76), null);
        } else if (f == 0.0f) {
            int i5 = (int) f3;
            int p3 = mr2.p(v0, 76);
            f8c.R(view, d7c.h0(i5, i5, i5, i5, 0, p3, p3), null, f8c.g(i, 76), null);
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
                int v0 = d7c.v0(null, d7c.lk, false);
                int p = mr2.p(v0, 16);
                int f = mr2.f(this.r, d7c.v0(null, d7c.nk, false), d7c.v0(null, d7c.ok, false));
                paint.setColor(mr2.f(this.r, p, v0));
                if (textView.getCurrentTextColor() != f) {
                    textView.setTextColor(f);
                    drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
                }
                invalidate();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }
}
