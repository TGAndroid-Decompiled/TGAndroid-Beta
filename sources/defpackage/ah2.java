package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class ah2 extends FrameLayout implements fwb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final iwb d;
    public int e;

    public ah2(Context context, iwb iwbVar) {
        super(context);
        int i;
        this.d = iwbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232454);
        Drawable background = frameLayout.getBackground();
        int i2 = nwb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lxb.x(frameLayout, background, i2, iwbVar, mode);
        addView(frameLayout, k1f.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231249);
        imageView.setColorFilter(new PorterDuffColorFilter(a(nwb.vf), mode));
        imageView.setPadding(0, bm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, k1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, bm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        if (nwb.i1(iwbVar)) {
            i = nwb.Fa;
        } else {
            i = nwb.wf;
        }
        lxb.X(textView, i, iwbVar);
        textView.setTypeface(bm.o());
        addView(textView, k1f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (nwb.i1(iwbVar)) {
            int i3 = nwb.Ea;
            lxb.B(frameLayout, nwb.b0(0, a(i3)), lxb.M(i3), iwbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        iwb iwbVar = this.d;
        if (iwbVar != null) {
            num = Integer.valueOf(iwbVar.j(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return nwb.x0(null, i, false);
    }

    public FrameLayout getBackgroundLayout() {
        return this.c;
    }

    public ImageView getImageView() {
        return this.b;
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(40.0f), 1073741824));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override
    public final void updateColors() {
        try {
            int a = a(nwb.vf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
