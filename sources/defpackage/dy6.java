package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
import java.util.HashSet;
public final class dy6 extends ArrayAdapter {
    public final float a;
    public final ey6 b;

    public dy6(ey6 ey6Var, Context context, ArrayList arrayList) {
        super(context, 0, arrayList);
        this.b = ey6Var;
        this.a = hze.c(context);
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        int i2;
        int i3 = 0;
        ey6 ey6Var = this.b;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(2131492931, viewGroup, false);
        } else {
            ey6.o(ey6Var.f0, (LinearLayout) view.findViewById(2131296736));
            View findViewById = view.findViewById(2131296577);
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            int i4 = ey6Var.e0;
            layoutParams.width = i4;
            layoutParams.height = i4;
            findViewById.setLayoutParams(layoutParams);
        }
        mz6 mz6Var = (mz6) getItem(i);
        if (mz6Var != null) {
            boolean z = mz6Var.g;
            TextView textView = (TextView) view.findViewById(2131296566);
            textView.setEnabled(z);
            textView.setText(mz6Var.d);
            MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) view.findViewById(2131296578);
            Context context = viewGroup.getContext();
            OverlayListView overlayListView = ey6Var.V;
            int b = hze.b(context);
            int i5 = 255;
            if (Color.alpha(b) != 255) {
                b = yn2.k(b, ((Integer) overlayListView.getTag()).intValue());
            }
            mediaRouteVolumeSlider.a(b, b);
            mediaRouteVolumeSlider.setTag(mz6Var);
            ey6Var.i0.put(mz6Var, mediaRouteVolumeSlider);
            mediaRouteVolumeSlider.b(!z);
            mediaRouteVolumeSlider.setEnabled(z);
            if (z) {
                if (ey6Var.P) {
                    if (mz6Var.e() && !oz6.g()) {
                        i2 = 0;
                    } else {
                        i2 = mz6Var.o;
                    }
                    if (i2 == 1) {
                        mediaRouteVolumeSlider.setMax(mz6Var.q);
                        mediaRouteVolumeSlider.setProgress(mz6Var.p);
                        mediaRouteVolumeSlider.setOnSeekBarChangeListener(ey6Var.c0);
                    }
                }
                mediaRouteVolumeSlider.setMax(100);
                mediaRouteVolumeSlider.setProgress(100);
                mediaRouteVolumeSlider.setEnabled(false);
            }
            ImageView imageView = (ImageView) view.findViewById(2131296577);
            if (!z) {
                i5 = (int) (this.a * 255.0f);
            }
            imageView.setAlpha(i5);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(2131296736);
            if (ey6Var.a0.contains(mz6Var)) {
                i3 = 4;
            }
            linearLayout.setVisibility(i3);
            HashSet hashSet = ey6Var.Y;
            if (hashSet != null && hashSet.contains(mz6Var)) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                alphaAnimation.setDuration(0L);
                alphaAnimation.setFillEnabled(true);
                alphaAnimation.setFillAfter(true);
                view.clearAnimation();
                view.startAnimation(alphaAnimation);
            }
        }
        return view;
    }

    @Override
    public final boolean isEnabled(int i) {
        return false;
    }
}
