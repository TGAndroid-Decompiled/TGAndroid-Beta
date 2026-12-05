package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class t2a extends FrameLayout implements evb {
    public final View a;
    public final ImageView b;
    public final e7 c;
    public final wt0 d;
    public final hvb e;

    public t2a(Context context, float f, hvb hvbVar) {
        super(context);
        this.e = hvbVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(lvb.b0(pl.M(18.0f), lvb.v0(lvb.O5, hvbVar)));
        addView(view, j0f.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232761);
        jwb.s(imageView, lvb.Q5, hvbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, j0f.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        e7 e7Var = new e7(this, (byte) 3);
        this.c = e7Var;
        imageView2.setImageDrawable(e7Var);
        e7Var.f = pl.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, j0f.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new au8(this, (byte) 17));
        wt0 wt0Var = new wt0(this, context);
        this.d = wt0Var;
        wt0Var.setTextSize(1, 16.0f);
        jwb.D(wt0Var, lvb.P5, hvbVar);
        jwb.X(wt0Var, lvb.R5, hvbVar);
        wt0Var.setBackgroundDrawable(null);
        wt0Var.setPadding(0, 0, 0, 0);
        wt0Var.setMaxLines(1);
        wt0Var.setLines(1);
        wt0Var.setSingleLine(true);
        wt0Var.setGravity(j0f.y() | 16);
        wt0Var.setImeOptions(268435459);
        jwb.l(wt0Var, 30, lvb.Di, hvbVar);
        wt0Var.setCursorSize(pl.M(20.0f));
        wt0Var.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(wt0Var, j0f.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        wt0Var.addTextChangedListener(new am6(this, (byte) 8));
        wt0Var.setOnEditorActionListener(new s6(this, (byte) 21));
    }

    public abstract void a(String str);

    public hl2 getProgressDrawable() {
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
                lvb.A1(lvb.v0(lvb.O5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                ef4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
