package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class e3a extends FrameLayout implements kvb {
    public final View a;
    public final ImageView b;
    public final f7 c;
    public final bu0 d;
    public final nvb e;

    public e3a(Context context, float f, nvb nvbVar) {
        super(context);
        this.e = nvbVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(svb.b0(ul.M(18.0f), svb.w0(svb.O5, nvbVar)));
        addView(view, n0f.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232761);
        qwb.s(imageView, svb.Q5, nvbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, n0f.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this, (byte) 3);
        this.c = f7Var;
        imageView2.setImageDrawable(f7Var);
        f7Var.f = ul.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, n0f.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new gu8(this, (byte) 17));
        bu0 bu0Var = new bu0(this, context);
        this.d = bu0Var;
        bu0Var.setTextSize(1, 16.0f);
        qwb.D(bu0Var, svb.P5, nvbVar);
        qwb.X(bu0Var, svb.R5, nvbVar);
        bu0Var.setBackgroundDrawable(null);
        bu0Var.setPadding(0, 0, 0, 0);
        bu0Var.setMaxLines(1);
        bu0Var.setLines(1);
        bu0Var.setSingleLine(true);
        bu0Var.setGravity(n0f.y() | 16);
        bu0Var.setImeOptions(268435459);
        qwb.l(bu0Var, 30, svb.Bi, nvbVar);
        bu0Var.setCursorSize(ul.M(20.0f));
        bu0Var.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(bu0Var, n0f.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        bu0Var.addTextChangedListener(new fm6(this, (byte) 8));
        bu0Var.setOnEditorActionListener(new t6(this, (byte) 21));
    }

    public abstract void a(String str);

    public ml2 getProgressDrawable() {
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
                svb.C1(svb.w0(svb.O5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
