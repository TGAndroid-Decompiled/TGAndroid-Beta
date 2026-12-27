package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class aea extends FrameLayout implements hrd {
    public final View a;
    public final ImageView b;
    public final f7 c;
    public final ad d;
    public final krd e;

    public aea(Context context, float f, krd krdVar) {
        super(context);
        this.e = krdVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(ord.Z(an.M(18.0f), ord.u0(ord.I5, krdVar)));
        addView(view, tzg.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232769);
        qsd.s(imageView, ord.K5, krdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tzg.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this, (byte) 4);
        this.c = f7Var;
        imageView2.setImageDrawable(f7Var);
        f7Var.f = an.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, tzg.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new pz8(this, (byte) 22));
        ad adVar = new ad(this, context);
        this.d = adVar;
        adVar.setTextSize(1, 16.0f);
        qsd.D(adVar, ord.J5, krdVar);
        qsd.X(adVar, ord.L5, krdVar);
        adVar.setBackgroundDrawable(null);
        adVar.setPadding(0, 0, 0, 0);
        adVar.setMaxLines(1);
        adVar.setLines(1);
        adVar.setSingleLine(true);
        adVar.setGravity(tzg.y() | 16);
        adVar.setImeOptions(268435459);
        qsd.l(adVar, 30, ord.vi, krdVar);
        adVar.setCursorSize(an.M(20.0f));
        adVar.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(adVar, tzg.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        adVar.addTextChangedListener(new is6(this, (byte) 12));
        adVar.setOnEditorActionListener(new t6(this, (byte) 24));
    }

    public abstract void a(String str);

    public ao2 getProgressDrawable() {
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
                ord.B1(ord.u0(ord.I5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
