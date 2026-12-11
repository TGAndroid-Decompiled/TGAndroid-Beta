package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class r3a extends FrameLayout implements bwb {
    public final View a;
    public final ImageView b;
    public final f7 c;
    public final gu0 d;
    public final ewb e;

    public r3a(Context context, float f, ewb ewbVar) {
        super(context);
        this.e = ewbVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(jwb.b0(am.M(18.0f), jwb.w0(jwb.O5, ewbVar)));
        addView(view, b1f.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232764);
        hxb.s(imageView, jwb.Q5, ewbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, b1f.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this, (byte) 4);
        this.c = f7Var;
        imageView2.setImageDrawable(f7Var);
        f7Var.f = am.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, b1f.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new mt8(this, (byte) 20));
        gu0 gu0Var = new gu0(this, context);
        this.d = gu0Var;
        gu0Var.setTextSize(1, 16.0f);
        hxb.D(gu0Var, jwb.P5, ewbVar);
        hxb.X(gu0Var, jwb.R5, ewbVar);
        gu0Var.setBackgroundDrawable(null);
        gu0Var.setPadding(0, 0, 0, 0);
        gu0Var.setMaxLines(1);
        gu0Var.setLines(1);
        gu0Var.setSingleLine(true);
        gu0Var.setGravity(b1f.y() | 16);
        gu0Var.setImeOptions(268435459);
        hxb.l(gu0Var, 30, jwb.Bi, ewbVar);
        gu0Var.setCursorSize(am.M(20.0f));
        gu0Var.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(gu0Var, b1f.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        gu0Var.addTextChangedListener(new rl6(this, (byte) 10));
        gu0Var.setOnEditorActionListener(new t6(this, (byte) 23));
    }

    public abstract void a(String str);

    public ql2 getProgressDrawable() {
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
                jwb.C1(jwb.w0(jwb.O5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
