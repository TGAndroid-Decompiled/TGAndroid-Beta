package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class tca extends FrameLayout implements c6c {
    public final View a;
    public final ImageView b;
    public final f7 c;
    public final uu0 d;
    public final f6c e;

    public tca(Context context, float f, f6c f6cVar) {
        super(context);
        this.e = f6cVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(j6c.Y(cm.M(18.0f), j6c.u0(j6c.I5, f6cVar)));
        addView(view, zdf.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232768);
        m7c.s(imageView, j6c.K5, f6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, zdf.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this, (byte) 4);
        this.c = f7Var;
        imageView2.setImageDrawable(f7Var);
        f7Var.f = cm.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, zdf.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new b19(this, (byte) 20));
        uu0 uu0Var = new uu0(this, context);
        this.d = uu0Var;
        uu0Var.setTextSize(1, 16.0f);
        m7c.D(uu0Var, j6c.J5, f6cVar);
        m7c.X(uu0Var, j6c.L5, f6cVar);
        uu0Var.setBackgroundDrawable(null);
        uu0Var.setPadding(0, 0, 0, 0);
        uu0Var.setMaxLines(1);
        uu0Var.setLines(1);
        uu0Var.setSingleLine(true);
        uu0Var.setGravity(zdf.y() | 16);
        uu0Var.setImeOptions(268435459);
        m7c.l(uu0Var, 30, j6c.vi, f6cVar);
        uu0Var.setCursorSize(cm.M(20.0f));
        uu0Var.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(uu0Var, zdf.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        uu0Var.addTextChangedListener(new xr6(this, (byte) 10));
        uu0Var.setOnEditorActionListener(new t6(this, (byte) 23));
    }

    public abstract void a(String str);

    public fn2 getProgressDrawable() {
        return this.c;
    }

    public View getSearchBackground() {
        return this.a;
    }

    public EditTextBoldCursor getSearchEditText() {
        return this.d;
    }

    public void setHint(String str) {
        this.d.setHint(str);
    }

    @Override
    public final void updateColors() {
        View view = this.a;
        if (view != null) {
            try {
                j6c.A1(j6c.u0(j6c.I5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
