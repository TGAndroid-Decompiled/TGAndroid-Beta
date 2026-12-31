package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class d0a extends FrameLayout implements tue {
    public final View a;
    public final ImageView b;
    public final f7 c;
    public final yc d;
    public final wue e;

    public d0a(Context context, float f, wue wueVar) {
        super(context);
        this.e = wueVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(ave.Z(pm.M(18.0f), ave.u0(ave.I5, wueVar)));
        addView(view, g2i.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232769);
        bwe.s(imageView, ave.K5, wueVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, g2i.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this, (byte) 4);
        this.c = f7Var;
        imageView2.setImageDrawable(f7Var);
        f7Var.f = pm.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, g2i.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new bo8(this, (byte) 22));
        yc ycVar = new yc(this, context);
        this.d = ycVar;
        ycVar.setTextSize(1, 16.0f);
        bwe.D(ycVar, ave.J5, wueVar);
        bwe.X(ycVar, ave.L5, wueVar);
        ycVar.setBackgroundDrawable(null);
        ycVar.setPadding(0, 0, 0, 0);
        ycVar.setMaxLines(1);
        ycVar.setLines(1);
        ycVar.setSingleLine(true);
        ycVar.setGravity(g2i.y() | 16);
        ycVar.setImeOptions(268435459);
        bwe.l(ycVar, 30, ave.vi, wueVar);
        ycVar.setCursorSize(pm.M(20.0f));
        ycVar.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(ycVar, g2i.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        ycVar.addTextChangedListener(new ez4(this, (byte) 22));
        ycVar.setOnEditorActionListener(new u6(this, (byte) 24));
    }

    public abstract void a(String str);

    public zj2 getProgressDrawable() {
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
                ave.B1(ave.u0(ave.I5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
