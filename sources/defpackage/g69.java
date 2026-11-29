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
public final class g69 extends FrameLayout implements tqb {
    public final Paint a;
    private Path b;
    public final RectF c;
    public final float d;
    public final df0 e;
    public final ImageView f;
    public final TextView h;
    public final View n;
    public float r;
    public final Drawable s;
    public int w;
    public l79 x;

    public g69(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
        this.d = hm.L(32.0f);
        View view = new View(context);
        this.n = view;
        addView(view, dve.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        Drawable mutate = context.getDrawable(2131232332).mutate();
        this.s = mutate;
        imageView.setImageDrawable(mutate);
        addView(imageView, dve.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        df0 df0Var = new df0(context);
        this.e = df0Var;
        addView(df0Var, dve.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setImportantForAccessibility(2);
        textView.setTextColor(brb.w0(null, brb.n8, false));
        textView.setTypeface(hm.o());
        addView(textView, dve.i(-1.0f, -2.0f, 8388627, 40.0f, 0.0f, 8.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(1.0f));
        setWillNotDraw(false);
        setOutlineProgress(this.r);
    }

    public final void a(int i, TLRPC.ReactionCount reactionCount) {
        int i2 = reactionCount.count;
        this.w = i2;
        this.h.setText(nd6.S(null, i2));
        l79 d = l79.d(reactionCount.reaction);
        this.x = d;
        String str = d.f;
        ImageView imageView = this.f;
        df0 df0Var = this.e;
        if (str != null) {
            ArrayList arrayList = iu6.d0(i).h;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                if (tL_availableReaction.reaction.equals(this.x.f)) {
                    df0Var.o(ep5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", sq3.f(tL_availableReaction.static_icon, brb.a7, 1.0f, null), tL_availableReaction);
                    df0Var.setVisibility(0);
                    imageView.setVisibility(8);
                    return;
                }
            }
            return;
        }
        df0Var.setAnimatedEmojiDrawable(new wm(0, i, this.x.g));
        df0Var.setVisibility(0);
        imageView.setVisibility(8);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.vk));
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
        l79 l79Var = this.x;
        int i = this.w;
        if (l79Var != null) {
            accessibilityNodeInfo.setText(nd6.G(i, "AccDescrNumberOfPeopleReactions", l79Var));
        } else {
            accessibilityNodeInfo.setText(nd6.G(i, "ReactionsCount", new Object[0]));
        }
    }

    public void setCounter(int i) {
        this.w = i;
        this.h.setText(nd6.S(null, i));
        this.f.setVisibility(0);
        this.e.setVisibility(8);
    }

    public void setOutlineProgress(float f) {
        this.r = f;
        int i = brb.tk;
        int w0 = brb.w0(null, i, false);
        int p = co2.p(brb.w0(null, i, false), 16);
        int i2 = brb.wk;
        int f2 = co2.f(f, brb.w0(null, brb.vk, false), brb.w0(null, i2, false));
        this.a.setColor(co2.f(f, p, w0));
        this.h.setTextColor(f2);
        this.s.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.MULTIPLY));
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        float f3 = this.d;
        View view = this.n;
        if (i3 == 0) {
            int i4 = (int) f3;
            int p2 = co2.p(brb.w0(null, i2, false), 76);
            asb.R(view, brb.i0(i4, i4, i4, i4, 0, p2, p2), null, asb.g(i2, 76), null);
        } else if (f == 0.0f) {
            int i5 = (int) f3;
            int p3 = co2.p(w0, 76);
            asb.R(view, brb.i0(i5, i5, i5, i5, 0, p3, p3), null, asb.g(i, 76), null);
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
                int w0 = brb.w0(null, brb.tk, false);
                int p = co2.p(w0, 16);
                int f = co2.f(this.r, brb.w0(null, brb.vk, false), brb.w0(null, brb.wk, false));
                paint.setColor(co2.f(this.r, p, w0));
                if (textView.getCurrentTextColor() != f) {
                    textView.setTextColor(f);
                    drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
                }
                invalidate();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }
}
