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
public final class h89 extends FrameLayout implements vsb {
    public final Paint a;
    private Path b;
    public final RectF c;
    public final float d;
    public final ne0 e;
    public final ImageView f;
    public final TextView h;
    public final View n;
    public float r;
    public final Drawable s;
    public int w;
    public m99 x;

    public h89(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
        this.d = gl.M(32.0f);
        View view = new View(context);
        this.n = view;
        addView(view, uxe.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        Drawable mutate = context.getDrawable(2131232334).mutate();
        this.s = mutate;
        imageView.setImageDrawable(mutate);
        addView(imageView, uxe.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        ne0 ne0Var = new ne0(context);
        this.e = ne0Var;
        addView(ne0Var, uxe.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setImportantForAccessibility(2);
        textView.setTextColor(ctb.w0(null, ctb.n8, false));
        textView.setTypeface(gl.o());
        addView(textView, uxe.i(-1.0f, -2.0f, 8388627, 40.0f, 0.0f, 8.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(1.0f));
        setWillNotDraw(false);
        setOutlineProgress(this.r);
    }

    public final void a(int i, TLRPC.ReactionCount reactionCount) {
        int i2 = reactionCount.count;
        this.w = i2;
        this.h.setText(ve6.S(null, i2));
        m99 d = m99.d(reactionCount.reaction);
        this.x = d;
        String str = d.f;
        ImageView imageView = this.f;
        ne0 ne0Var = this.e;
        if (str != null) {
            ArrayList arrayList = ov6.d0(i).h;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                if (tL_availableReaction.reaction.equals(this.x.f)) {
                    ne0Var.o(jq5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", sq3.f(tL_availableReaction.static_icon, ctb.a7, 1.0f, null), tL_availableReaction);
                    ne0Var.setVisibility(0);
                    imageView.setVisibility(8);
                    return;
                }
            }
            return;
        }
        ne0Var.setAnimatedEmojiDrawable(new vl(0, i, this.x.g));
        ne0Var.setVisibility(0);
        imageView.setVisibility(8);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.vk));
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
        m99 m99Var = this.x;
        int i = this.w;
        if (m99Var != null) {
            accessibilityNodeInfo.setText(ve6.G(i, "AccDescrNumberOfPeopleReactions", m99Var));
        } else {
            accessibilityNodeInfo.setText(ve6.G(i, "ReactionsCount", new Object[0]));
        }
    }

    public void setCounter(int i) {
        this.w = i;
        this.h.setText(ve6.S(null, i));
        this.f.setVisibility(0);
        this.e.setVisibility(8);
    }

    public void setOutlineProgress(float f) {
        this.r = f;
        int i = ctb.tk;
        int w0 = ctb.w0(null, i, false);
        int o = yn2.o(ctb.w0(null, i, false), 16);
        int i2 = ctb.wk;
        int f2 = yn2.f(f, ctb.w0(null, ctb.vk, false), ctb.w0(null, i2, false));
        this.a.setColor(yn2.f(f, o, w0));
        this.h.setTextColor(f2);
        this.s.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.MULTIPLY));
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        float f3 = this.d;
        View view = this.n;
        if (i3 == 0) {
            int i4 = (int) f3;
            int o2 = yn2.o(ctb.w0(null, i2, false), 76);
            aub.R(view, ctb.i0(i4, i4, i4, i4, 0, o2, o2), null, aub.g(i2, 76), null);
        } else if (f == 0.0f) {
            int i5 = (int) f3;
            int o3 = yn2.o(w0, 76);
            aub.R(view, ctb.i0(i5, i5, i5, i5, 0, o3, o3), null, aub.g(i, 76), null);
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
                int w0 = ctb.w0(null, ctb.tk, false);
                int o = yn2.o(w0, 16);
                int f = yn2.f(this.r, ctb.w0(null, ctb.vk, false), ctb.w0(null, ctb.wk, false));
                paint.setColor(yn2.f(this.r, o, w0));
                if (textView.getCurrentTextColor() != f) {
                    textView.setTextColor(f);
                    drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
                }
                invalidate();
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }
}
