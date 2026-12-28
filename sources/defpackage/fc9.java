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
public final class fc9 extends FrameLayout implements tie {
    public final Paint a;
    private Path b;
    public final RectF c;
    public final float d;
    public final cg0 e;
    public final ImageView f;
    public final TextView h;
    public final View n;
    public float r;
    public final Drawable s;
    public int w;
    public id9 x;

    public fc9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
        this.d = nm.M(32.0f);
        View view = new View(context);
        this.n = view;
        addView(view, nqh.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        Drawable mutate = context.getDrawable(2131232341).mutate();
        this.s = mutate;
        imageView.setImageDrawable(mutate);
        addView(imageView, nqh.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        addView(cg0Var, nqh.i(24.0f, 24.0f, 8388627, 8.0f, 0.0f, 8.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setImportantForAccessibility(2);
        textView.setTextColor(aje.v0(null, aje.h8, false));
        textView.setTypeface(nm.o());
        addView(textView, nqh.i(-1.0f, -2.0f, 8388627, 40.0f, 0.0f, 8.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(1.0f));
        setWillNotDraw(false);
        setOutlineProgress(this.r);
    }

    public final void a(int i, TLRPC.ReactionCount reactionCount) {
        int i2 = reactionCount.count;
        this.w = i2;
        this.h.setText(ki6.S(null, i2));
        id9 e = id9.e(reactionCount.reaction);
        this.x = e;
        String str = e.f;
        ImageView imageView = this.f;
        cg0 cg0Var = this.e;
        if (str != null) {
            ArrayList arrayList = sy6.e0(i).h;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                dqb dqbVar = (dqb) obj;
                if (dqbVar.reaction.equals(this.x.f)) {
                    cg0Var.o(yt5.b(dqbVar.center_icon), "40_40_lastreactframe", "webp", at3.f(dqbVar.static_icon, aje.U6, 1.0f, null), dqbVar);
                    cg0Var.setVisibility(0);
                    imageView.setVisibility(8);
                    return;
                }
            }
            return;
        }
        cg0Var.setAnimatedEmojiDrawable(new cn(0, i, this.x.g));
        cg0Var.setVisibility(0);
        imageView.setVisibility(8);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.nk));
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
        id9 id9Var = this.x;
        int i = this.w;
        if (id9Var != null) {
            accessibilityNodeInfo.setText(ki6.G(i, "AccDescrNumberOfPeopleReactions", id9Var));
        } else {
            accessibilityNodeInfo.setText(ki6.G(i, "ReactionsCount", new Object[0]));
        }
    }

    public void setCounter(int i) {
        this.w = i;
        this.h.setText(ki6.S(null, i));
        this.f.setVisibility(0);
        this.e.setVisibility(8);
    }

    public void setOutlineProgress(float f) {
        this.r = f;
        int i = aje.lk;
        int v0 = aje.v0(null, i, false);
        int p = ro2.p(aje.v0(null, i, false), 16);
        int i2 = aje.ok;
        int f2 = ro2.f(f, aje.v0(null, aje.nk, false), aje.v0(null, i2, false));
        this.a.setColor(ro2.f(f, p, v0));
        this.h.setTextColor(f2);
        this.s.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.MULTIPLY));
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        float f3 = this.d;
        View view = this.n;
        if (i3 == 0) {
            int i4 = (int) f3;
            int p2 = ro2.p(aje.v0(null, i2, false), 76);
            cke.R(view, aje.h0(i4, i4, i4, i4, 0, p2, p2), null, cke.g(i2, 76), null);
        } else if (f == 0.0f) {
            int i5 = (int) f3;
            int p3 = ro2.p(v0, 76);
            cke.R(view, aje.h0(i5, i5, i5, i5, 0, p3, p3), null, cke.g(i, 76), null);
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
                int v0 = aje.v0(null, aje.lk, false);
                int p = ro2.p(v0, 16);
                int f = ro2.f(this.r, aje.v0(null, aje.nk, false), aje.v0(null, aje.ok, false));
                paint.setColor(ro2.f(this.r, p, v0));
                if (textView.getCurrentTextColor() != f) {
                    textView.setTextColor(f);
                    drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
                }
                invalidate();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }
}
