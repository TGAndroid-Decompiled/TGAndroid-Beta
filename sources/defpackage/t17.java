package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageButton;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import java.util.HashMap;
public abstract class t17 extends kg9 {
    public o27 v;
    public final ImageButton w;
    public final MediaRouteVolumeSlider x;
    public final b27 y;

    public t17(b27 b27Var, View view, ImageButton imageButton, MediaRouteVolumeSlider mediaRouteVolumeSlider) {
        super(view);
        int color;
        int color2;
        this.y = b27Var;
        this.w = imageButton;
        this.x = mediaRouteVolumeSlider;
        Context context = b27Var.H;
        Drawable a = ypg.a(context, 2131232009);
        if (csh.h(context)) {
            a.setTint(context.getColor(2131099765));
        }
        imageButton.setImageDrawable(a);
        if (csh.h(context)) {
            color = context.getColor(2131099757);
            color2 = context.getColor(2131099755);
        } else {
            color = context.getColor(2131099756);
            color2 = context.getColor(2131099754);
        }
        mediaRouteVolumeSlider.a(color, color2);
    }

    public final void t(o27 o27Var) {
        boolean z;
        this.v = o27Var;
        int i = o27Var.p;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        ImageButton imageButton = this.w;
        imageButton.setActivated(z);
        imageButton.setOnClickListener(new g6(this, (byte) 11));
        o27 o27Var2 = this.v;
        MediaRouteVolumeSlider mediaRouteVolumeSlider = this.x;
        mediaRouteVolumeSlider.setTag(o27Var2);
        mediaRouteVolumeSlider.setMax(o27Var.q);
        mediaRouteVolumeSlider.setProgress(i);
        mediaRouteVolumeSlider.setOnSeekBarChangeListener(this.y.O);
    }

    public final void u(boolean z) {
        ImageButton imageButton = this.w;
        if (imageButton.isActivated() == z) {
            return;
        }
        imageButton.setActivated(z);
        HashMap hashMap = this.y.R;
        if (z) {
            hashMap.put(this.v.c, Integer.valueOf(this.x.getProgress()));
        } else {
            hashMap.remove(this.v.c);
        }
    }
}
