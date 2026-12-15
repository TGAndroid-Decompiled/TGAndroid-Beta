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
public final class pc9 extends FrameLayout implements oxb {
    public final Paint a;
    private Path b;
    public final RectF c;
    public final float d;
    public final mf0 e;
    public final ImageView f;
    public final TextView h;
    public final View n;
    public float r;
    public final Drawable s;
    public int w;
    public ud9 x;

    public pc9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
        this.d = bm.M(32.0f);
        View view = new View(context);
        this.n = view;
        addView(view, x2f.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        Drawable mutate = context.getDrawable(2131232336).mutate();
        this.s = mutate;
        imageView.setImageDrawable(mutate);
        addView(imageView, x2f.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        addView(mf0Var, x2f.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setImportantForAccessibility(2);
        textView.setTextColor(vxb.v0(null, vxb.h8, false));
        textView.setTypeface(bm.o());
        addView(textView, x2f.i(-1.0f, -2.0f, 8388627, 40.0f, 0.0f, 8.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(1.0f));
        setWillNotDraw(false);
        setOutlineProgress(this.r);
    }

    public final void a(int i, TLRPC.ReactionCount reactionCount) {
        int i2 = reactionCount.count;
        this.w = i2;
        this.h.setText(fi6.S(null, i2));
        ud9 d = ud9.d(reactionCount.reaction);
        this.x = d;
        String str = d.f;
        ImageView imageView = this.f;
        mf0 mf0Var = this.e;
        if (str != null) {
            ArrayList arrayList = my6.d0(i).h;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                if (tL_availableReaction.reaction.equals(this.x.f)) {
                    mf0Var.o(qt5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", is3.f(tL_availableReaction.static_icon, vxb.U6, 1.0f, null), tL_availableReaction);
                    mf0Var.setVisibility(0);
                    imageView.setVisibility(8);
                    return;
                }
            }
            return;
        }
        mf0Var.setAnimatedEmojiDrawable(new qm(0, i, this.x.g));
        mf0Var.setVisibility(0);
        imageView.setVisibility(8);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.nk));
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
        ud9 ud9Var = this.x;
        int i = this.w;
        if (ud9Var != null) {
            accessibilityNodeInfo.setText(fi6.G(i, "AccDescrNumberOfPeopleReactions", ud9Var));
        } else {
            accessibilityNodeInfo.setText(fi6.G(i, "ReactionsCount", new Object[0]));
        }
    }

    public void setCounter(int i) {
        this.w = i;
        this.h.setText(fi6.S(null, i));
        this.f.setVisibility(0);
        this.e.setVisibility(8);
    }

    public void setOutlineProgress(float f) {
        this.r = f;
        int i = vxb.lk;
        int v0 = vxb.v0(null, i, false);
        int o = hp2.o(vxb.v0(null, i, false), 16);
        int i2 = vxb.ok;
        int f2 = hp2.f(f, vxb.v0(null, vxb.nk, false), vxb.v0(null, i2, false));
        this.a.setColor(hp2.f(f, o, v0));
        this.h.setTextColor(f2);
        this.s.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.MULTIPLY));
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        float f3 = this.d;
        View view = this.n;
        if (i3 == 0) {
            int i4 = (int) f3;
            int o2 = hp2.o(vxb.v0(null, i2, false), 76);
            xyb.R(view, vxb.g0(i4, i4, i4, i4, 0, o2, o2), null, xyb.g(i2, 76), null);
        } else if (f == 0.0f) {
            int i5 = (int) f3;
            int o3 = hp2.o(v0, 76);
            xyb.R(view, vxb.g0(i5, i5, i5, i5, 0, o3, o3), null, xyb.g(i, 76), null);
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
                int v0 = vxb.v0(null, vxb.lk, false);
                int o = hp2.o(v0, 16);
                int f = hp2.f(this.r, vxb.v0(null, vxb.nk, false), vxb.v0(null, vxb.ok, false));
                paint.setColor(hp2.f(this.r, o, v0));
                if (textView.getCurrentTextColor() != f) {
                    textView.setTextColor(f);
                    drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
                }
                invalidate();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
