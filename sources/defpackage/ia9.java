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
public final class ia9 extends FrameLayout implements evb {
    public final Paint a;
    private Path b;
    public final RectF c;
    public final float d;
    public final bf0 e;
    public final ImageView f;
    public final TextView h;
    public final View n;
    public float r;
    public final Drawable s;
    public int w;
    public nb9 x;

    public ia9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
        this.d = pl.M(32.0f);
        View view = new View(context);
        this.n = view;
        addView(view, j0f.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        Drawable mutate = context.getDrawable(2131232334).mutate();
        this.s = mutate;
        imageView.setImageDrawable(mutate);
        addView(imageView, j0f.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        bf0 bf0Var = new bf0(context);
        this.e = bf0Var;
        addView(bf0Var, j0f.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setImportantForAccessibility(2);
        textView.setTextColor(lvb.w0(null, lvb.n8, false));
        textView.setTypeface(pl.o());
        addView(textView, j0f.i(-1.0f, -2.0f, 8388627, 40.0f, 0.0f, 8.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(1.0f));
        setWillNotDraw(false);
        setOutlineProgress(this.r);
    }

    public final void a(int i, TLRPC.ReactionCount reactionCount) {
        int i2 = reactionCount.count;
        this.w = i2;
        this.h.setText(ag6.S(null, i2));
        nb9 d = nb9.d(reactionCount.reaction);
        this.x = d;
        String str = d.f;
        ImageView imageView = this.f;
        bf0 bf0Var = this.e;
        if (str != null) {
            ArrayList arrayList = sw6.d0(i).h;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                if (tL_availableReaction.reaction.equals(this.x.f)) {
                    bf0Var.o(lr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", nr3.f(tL_availableReaction.static_icon, lvb.a7, 1.0f, null), tL_availableReaction);
                    bf0Var.setVisibility(0);
                    imageView.setVisibility(8);
                    return;
                }
            }
            return;
        }
        bf0Var.setAnimatedEmojiDrawable(new em(0, i, this.x.g));
        bf0Var.setVisibility(0);
        imageView.setVisibility(8);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.vk));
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
        nb9 nb9Var = this.x;
        int i = this.w;
        if (nb9Var != null) {
            accessibilityNodeInfo.setText(ag6.G(i, "AccDescrNumberOfPeopleReactions", nb9Var));
        } else {
            accessibilityNodeInfo.setText(ag6.G(i, "ReactionsCount", new Object[0]));
        }
    }

    public void setCounter(int i) {
        this.w = i;
        this.h.setText(ag6.S(null, i));
        this.f.setVisibility(0);
        this.e.setVisibility(8);
    }

    public void setOutlineProgress(float f) {
        this.r = f;
        int i = lvb.tk;
        int w0 = lvb.w0(null, i, false);
        int o = mo2.o(lvb.w0(null, i, false), 16);
        int i2 = lvb.wk;
        int f2 = mo2.f(f, lvb.w0(null, lvb.vk, false), lvb.w0(null, i2, false));
        this.a.setColor(mo2.f(f, o, w0));
        this.h.setTextColor(f2);
        this.s.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.MULTIPLY));
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        float f3 = this.d;
        View view = this.n;
        if (i3 == 0) {
            int i4 = (int) f3;
            int o2 = mo2.o(lvb.w0(null, i2, false), 76);
            jwb.R(view, lvb.i0(i4, i4, i4, i4, 0, o2, o2), null, jwb.g(i2, 76), null);
        } else if (f == 0.0f) {
            int i5 = (int) f3;
            int o3 = mo2.o(w0, 76);
            jwb.R(view, lvb.i0(i5, i5, i5, i5, 0, o3, o3), null, jwb.g(i, 76), null);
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
                int w0 = lvb.w0(null, lvb.tk, false);
                int o = mo2.o(w0, 16);
                int f = mo2.f(this.r, lvb.w0(null, lvb.vk, false), lvb.w0(null, lvb.wk, false));
                paint.setColor(mo2.f(this.r, o, w0));
                if (textView.getCurrentTextColor() != f) {
                    textView.setTextColor(f);
                    drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
                }
                invalidate();
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }
}
